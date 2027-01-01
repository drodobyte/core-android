package drodobyte.android.doc

import android.content.Context
import android.net.Uri
import androidx.documentfile.provider.DocumentFile
import drodobyte.core.util.Doc

internal class DocumentAdapter(private val context: Context, root: Uri) {

    val doc = LazyDir {
        DocumentFile.fromTreeUri(context, root)?.doc
            ?: DocumentDir("/", emptyList())
    } as Doc

    private val DocumentFile.doc: Doc
        get() = if (isFile) DocumentFile(path, { context }, uri)
        else DocumentDir(path, listFiles().map { it.doc })

    private val DocumentFile.path: String get() = "${parentFile?.path ?: ""}/${name ?: ""}"
}
