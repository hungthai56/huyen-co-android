package vn.hungit.huyenco

import android.content.Context
import org.json.JSONArray
import org.json.JSONObject
import java.time.LocalDate
import java.util.UUID

internal data class BirthProfile(val id:String,val name:String,val day:Long,val hour:Int,val minute:Int,val male:Boolean)
internal data class SavedEvent(val id:String,val title:String,val day:Long,val note:String,val lead:Int)
internal class PersonalStore(context:Context){
    // Same preferences as reflection journal; restore all keys with a single editor commit.
    private val prefs=context.getSharedPreferences("huyen_co_reflections",Context.MODE_PRIVATE)
    private val keys=listOf("profiles","events","dream","oracle","favorites")
    private fun array(key:String)=JSONArray(prefs.getString(key,"[]")?:"[]")
    private fun objects(a:JSONArray)=(0 until a.length()).map{a.getJSONObject(it)}
    private fun dateValid(day:Long)=day in LocalDate.of(1976,1,1).toEpochDay()..LocalDate.of(2099,12,31).toEpochDay()
    private fun profile(o:JSONObject)=BirthProfile(o.getString("id"),o.getString("name"),o.getLong("day"),o.getInt("hour"),o.getInt("minute"),o.getBoolean("male")).also{
        require(it.id.length in 1..100&&it.name.length in 1..100&&dateValid(it.day)&&it.hour in 0..23&&it.minute in 0..59)
    }
    private fun event(o:JSONObject)=SavedEvent(o.getString("id"),o.getString("title"),o.getLong("day"),o.getString("note"),o.getInt("lead")).also{
        require(it.id.length in 1..100&&it.title.length in 1..100&&dateValid(it.day)&&it.note.length<=1000&&it.lead in -1..30)
    }
    private fun profileJson(p:BirthProfile)=JSONObject().put("id",p.id).put("name",p.name).put("day",p.day).put("hour",p.hour).put("minute",p.minute).put("male",p.male)
    private fun eventJson(e:SavedEvent)=JSONObject().put("id",e.id).put("title",e.title).put("day",e.day).put("note",e.note).put("lead",e.lead)
    fun profiles()=objects(array("profiles")).map(::profile)
    fun events()=objects(array("events")).map(::event).sortedBy{it.day}
    fun saveProfile(p:BirthProfile){val o=profileJson(p);profile(o);put("profiles",JSONArray((profiles().filter{it.id!=p.id}+p).map(::profileJson)))}
    fun removeProfile(id:String){put("profiles",JSONArray(profiles().filter{it.id!=id}.map(::profileJson)))}
    fun saveEvent(e:SavedEvent){val o=eventJson(e);event(o);put("events",JSONArray((events().filter{it.id!=e.id}+e).map(::eventJson)))}
    fun removeEvent(id:String){put("events",JSONArray(events().filter{it.id!=id}.map(::eventJson)))}
    data class Favorite(val book:SourceBook,val page:Int){
        val key get()=book.name+":"+page
    }
    fun favorites()=objects(array("favorites")).map{favorite(it)}
    private fun favorite(o:JSONObject)=Favorite(SourceBook.valueOf(o.getString("book")),o.getInt("page")).also{require(it.page in 1..it.book.pages)}
    fun toggleFavorite(book:SourceBook,page:Int){
        val f=Favorite(book,page);require(page in 1..book.pages)
        val old=favorites()
        val next=if(old.any{it.key==f.key})old.filter{it.key!=f.key}else old+f
        put("favorites",JSONArray(next.map{JSONObject().put("book",it.book.name).put("page",it.page)}))
    }
    private fun validate(key:String,a:JSONArray){
        require(a.length()<=if(key=="profiles")100 else 500){"Quá giới hạn dữ liệu"}
        val rows=objects(a)
        val ids=rows.map{o->
            when(key){
                "profiles"->profile(o).id
                "events"->event(o).id
                "favorites"->favorite(o).key
                else->{
                    val id=o.getString("id")
                    require(id.length in 1..100&&o.getString("title").length<=100&&o.getString("body").length<=4000)
                    LocalDate.parse(o.getString("date"))
                    if(key=="oracle")require(o.getInt("oracle") in 1..125)
                    id
                }
            }
        }
        require(ids.distinct().size==ids.size){"Mục trùng ID"}
    }
    private fun put(key:String,a:JSONArray){validate(key,a);check(prefs.edit().putString(key,a.toString()).commit()){"Không lưu được"}}
    fun export():String=JSONObject().put("schema",1).put("app","vn.hungit.huyenco").put("data",JSONObject().also{d->keys.forEach{k->d.put(k,array(k))}}).toString(2)
    fun inspect(raw:String):Map<String,Int>{
        val o=JSONObject(raw);require(o.getInt("schema")==1&&o.getString("app")=="vn.hungit.huyenco"){"Sai định dạng sao lưu"}
        val d=o.getJSONObject("data")
        return keys.associateWith{k->d.getJSONArray(k).also{validate(k,it)}.length()}
    }
    fun restore(raw:String){
        inspect(raw)
        val d=JSONObject(raw).getJSONObject("data")
        val editor=prefs.edit()
        keys.forEach{k->editor.putString(k,d.getJSONArray(k).toString())}
        check(editor.commit()){"Không khôi phục được"}
    }
    companion object{fun newId()=UUID.randomUUID().toString()}
}
