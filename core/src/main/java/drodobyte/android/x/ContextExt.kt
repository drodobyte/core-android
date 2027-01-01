package drodobyte.android.x

import android.content.Context
import android.content.Intent
import android.net.Uri
import androidx.activity.ComponentActivity
import androidx.activity.OnBackPressedCallback
import androidx.activity.result.contract.ActivityResultContracts
import androidx.fragment.app.FragmentActivity
import drodobyte.android.doc.DocumentAdapter
import drodobyte.android.doc.LazyDir
import drodobyte.android.doc.LazyFile
import drodobyte.core.util.Doc.Dir
import drodobyte.core.util.Doc.File
import io.reactivex.Observable

fun FragmentActivity.onBackPressed(action: () -> Unit) {
    onBackPressedDispatcher.addCallback(
        this, object : OnBackPressedCallback(true) {
            override fun handleOnBackPressed() {
                action()
            }
        }
    )
}

fun FragmentActivity.backPressObservable() =
    Observable.create<Any> {
        onBackPressed {
            it.onNext(Any())
        }
    }

fun ComponentActivity.requestDirSelection(result: (dir: Dir) -> Unit) =
    registerForActivityResult(ActivityResultContracts.OpenDocumentTree()) { uri ->
        uri?.let {
            contentResolver.takePersistableUriPermission(
                it,
                Intent.FLAG_GRANT_READ_URI_PERMISSION or Intent.FLAG_GRANT_WRITE_URI_PERMISSION
            )
            result(dir(it))
        }
    }

fun ComponentActivity.requestFileSelection(result: (file: File) -> Unit) =
    registerForActivityResult(ActivityResultContracts.OpenDocument()) { uri ->
        uri?.let {
            contentResolver.takePersistableUriPermission(
                it,
                Intent.FLAG_GRANT_READ_URI_PERMISSION or Intent.FLAG_GRANT_WRITE_URI_PERMISSION
            )
            result(file(it))
        }
    }

private fun Context.dir(uri: Uri) = LazyDir { DocumentAdapter(this, uri).doc }
private fun Context.file(uri: Uri) = LazyFile { DocumentAdapter(this, uri).doc }
