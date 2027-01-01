package drodobyte.android.doc

import android.content.Context
import android.net.Uri
import drodobyte.core.util.Doc
import drodobyte.core.util.Doc.Dir
import drodobyte.core.util.Doc.File

internal class DocumentFile(
    override val path: String,
    val context: () -> Context,
    val uri: Uri,
) : File {
    override val stream by lazy { context().contentResolver.openInputStream(uri)!! }
}

internal class DocumentDir(
    override val path: String,
    override val docs: List<Doc>
) : Dir

internal class LazyDir(val doc: () -> Doc) : Dir {
    val lazy by lazy { doc() as Dir }
    override val path get() = lazy.path
    override val docs get() = lazy.docs
}

internal class LazyFile(val doc: () -> Doc) : File {
    val lazy by lazy { doc() as File }
    override val path get() = lazy.path
    override val stream get() = lazy.stream
}
