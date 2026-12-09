package vn.hungit.huyenco

import android.content.Context
import android.graphics.Bitmap
import android.graphics.Color as AndroidColor
import android.graphics.pdf.PdfRenderer
import android.net.Uri
import android.os.ParcelFileDescriptor
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.io.File

enum class SourceBook(val title:String,val pages:Int){
    SO("Sách Coi Số",56),TUONG("Sách Coi Tướng",76),MONG("Sách Đoán Mộng",58),BOI("Sách Coi Bói",98)
}
object WeightSource {
    data class Entry(val total:Int,val printedPage:Int){
        val pdfPage get()=printedPage+2
        val label get()=ClassicEngine.display(total)
    }
    private val groups=listOf(22..24,25..29,30..35,36..41,42..47,48..53,54..60,61..67,68..71)
    val entries=groups.flatMapIndexed{i,range->range.map{Entry(it,i+9)}}
    fun find(total:Int)=entries.firstOrNull{it.total==total}
}
private object LocalSources{
    fun file(c:Context,b:SourceBook)=File(File(c.filesDir,"sources").apply{mkdirs()},b.name+".pdf")
    private fun <T> read(file:File,action:(PdfRenderer)->T):T{
        val fd=ParcelFileDescriptor.open(file,ParcelFileDescriptor.MODE_READ_ONLY)
        val renderer=try{PdfRenderer(fd)}catch(e:Exception){fd.close();throw e}
        return renderer.use(action)
    }
    suspend fun import(c:Context,b:SourceBook,uri:Uri)=withContext(Dispatchers.IO){
        val target=file(c,b)
        val tmp=File.createTempFile("source-", ".tmp",target.parentFile)
        try{
            c.contentResolver.openInputStream(uri)?.use{input->
                tmp.outputStream().use{out->
                    val buffer=ByteArray(32768);var total=0L
                    while(true){val n=input.read(buffer);if(n<0)break;total+=n;require(total<=100L*1024*1024){"PDF vượt 100 MB"};out.write(buffer,0,n)}
                }
            }?:error("Không mở được tài liệu")
            require(read(tmp){it.pageCount}==b.pages){"Số trang không khớp bản scan ${b.title} (${b.pages} trang)."}
            java.nio.file.Files.move(tmp.toPath(),target.toPath(),java.nio.file.StandardCopyOption.REPLACE_EXISTING)
        }finally{tmp.delete()}
    }
    suspend fun render(c:Context,b:SourceBook,p:Int):Bitmap=withContext(Dispatchers.IO){
        read(file(c,b)){r->r.openPage(p-1).use{page->
            val scale=minOf(1500f/page.width,2100f/page.height)
            Bitmap.createBitmap((page.width*scale).toInt().coerceAtLeast(1),(page.height*scale).toInt().coerceAtLeast(1),Bitmap.Config.ARGB_8888).also{
                it.eraseColor(AndroidColor.WHITE)
                page.render(it,null,null,PdfRenderer.Page.RENDER_MODE_FOR_DISPLAY)
            }
        }}
    }
}
@Composable internal fun SourceReader(book:SourceBook,startPage:Int){
    val context=LocalContext.current
    val scope=rememberCoroutineScope()
    var page by rememberSaveable(book,startPage){mutableIntStateOf(startPage.coerceIn(1,book.pages))}
    var revision by remember{mutableIntStateOf(0)}
    var busy by remember{mutableStateOf(false)}
    var error by remember{mutableStateOf("")}
    var bitmap by remember{mutableStateOf<Bitmap?>(null)}
    val imported=remember(book,revision){LocalSources.file(context,book).isFile}
    val picker=rememberLauncherForActivityResult(ActivityResultContracts.OpenDocument()){uri->
        if(uri!=null){busy=true;error="";scope.launch{
            try{LocalSources.import(context,book,uri);revision++}
            catch(e:Exception){error=e.message?:"Không thể nhập PDF"}
            finally{busy=false}
        }}
    }
    LaunchedEffect(book,page,revision){
        bitmap=null
        if(imported){
            try{bitmap=LocalSources.render(context,book,page)}
            catch(e:kotlinx.coroutines.CancellationException){throw e}
            catch(e:Exception){error=e.message?:"Không thể mở trang"}
        }
    }
    val store=remember(context){PersonalStore(context)}
    var bookmarkRevision by remember{mutableIntStateOf(0)}
    val bookmarked=remember(book,page,bookmarkRevision){runCatching{store.favorites().any{it.book==book&&it.page==page}}.getOrDefault(false)}
    Header(book.title,"Bản scan gốc · Huyền Mặc Đạo Nhân")
    OutlinedButton(onClick={runCatching{store.toggleFavorite(book,page)}.onSuccess{bookmarkRevision++;error=""}.onFailure{error=it.message?:"Không lưu được"}},modifier=Modifier.fillMaxWidth()){Text(if(bookmarked)"★ Bỏ đánh dấu trang "+page else "☆ Đánh dấu trang "+page)}
    Panel{
        if(!imported)Text("Nhập bản PDF bạn đã sở hữu để xem nguyên văn, giữ nguyên cách trình bày và lời đoán cổ. PDF chỉ lưu trên thiết bị, không tải lên máy chủ.")
        Text("Đúng bản scan: ${book.pages} trang PDF. Kiểm tra tên bìa sau khi nhập.",fontSize=12.sp,color=Muted)
        Button(enabled=!busy,onClick={picker.launch(arrayOf("application/pdf"))},modifier=Modifier.fillMaxWidth()){
            Text(if(busy)"Đang nhập…" else if(imported)"Thay tài liệu PDF" else "Chọn PDF gốc")
        }
        if(error.isNotEmpty())Text(error,color=MaterialTheme.colorScheme.error)
        if(imported){
            var remove by remember{mutableStateOf(false)}
            TextButton(enabled=!busy,onClick={remove=true}){Text("Xóa bản PDF lưu trên máy")}
            if(remove)AlertDialog(onDismissRequest={remove=false},title={Text("Xóa bản sao cục bộ?")},text={Text("Tệp gốc bên ngoài ứng dụng không bị xóa.")},confirmButton={TextButton(onClick={LocalSources.file(context,book).delete();revision++;remove=false}){Text("Xóa")}},dismissButton={TextButton(onClick={remove=false}){Text("Hủy")}})
        }
    }
    if(imported){
        var jump by rememberSaveable(page){mutableStateOf(page.toString())}
        Row(Modifier.fillMaxWidth(),horizontalArrangement=Arrangement.SpaceBetween){
            TextButton(enabled=page>1,onClick={page--}){Text("‹ Trước")}
            Text("Trang PDF $page/${book.pages}",modifier=Modifier.padding(top=12.dp),color=Gold)
            TextButton(enabled=page<book.pages,onClick={page++}){Text("Sau ›")}
        }
        Row(horizontalArrangement=Arrangement.spacedBy(8.dp)){
            OutlinedTextField(jump,{jump=it.filter{c->c.isDigit()}.take(3)},label={Text("Đến trang PDF")},modifier=Modifier.weight(1f),singleLine=true,keyboardOptions=androidx.compose.foundation.text.KeyboardOptions(keyboardType=androidx.compose.ui.text.input.KeyboardType.Number))
            Button(onClick={jump.toIntOrNull()?.takeIf{it in 1..book.pages}?.let{page=it}},modifier=Modifier.padding(top=8.dp)){Text("Đến")}
        }
        bitmap?.let{Image(it.asImageBitmap(),contentDescription="${book.title}, trang PDF $page",modifier=Modifier.fillMaxWidth())}
        if(bitmap==null && error.isEmpty())LinearProgressIndicator(Modifier.fillMaxWidth())
    }
}
@Composable internal fun WeightIndexScreen(open:(Int)->Unit){
    Header("Lời tổng đoán","50 mục cân xương · nguyên bản trang in 9–17")
    var filter by rememberSaveable{mutableStateOf("")}
    OutlinedTextField(filter,{filter=it},label={Text("Tìm số lượng, chỉ")},singleLine=true,modifier=Modifier.fillMaxWidth())
    WeightSource.entries.filter{filter.isBlank() || it.label.contains(filter,ignoreCase=true) || it.total.toString()==filter}.forEach{entry->
        OutlinedButton(onClick={open(entry.pdfPage)},modifier=Modifier.fillMaxWidth()){
            Text(entry.label);Spacer(Modifier.weight(1f));Text("Tr. ${entry.printedPage} ›",color=Muted,fontSize=12.sp)
        }
    }
}
