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
import drodobyte.core.util.Doc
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

fun ComponentActivity.requestDirSelection(result: (doc: Doc) -> Unit) =
    registerForActivityResult(ActivityResultContracts.OpenDocumentTree()) { uri ->
        uri?.let {
            contentResolver.takePersistableUriPermission(
                it,
                Intent.FLAG_GRANT_READ_URI_PERMISSION or Intent.FLAG_GRANT_WRITE_URI_PERMISSION
            )
            result(doc(it))
        }
    }

private fun Context.doc(uri: Uri) = LazyDir { DocumentAdapter(this, uri).doc }
