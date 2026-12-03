package defpackage;

import android.os.Bundle;
import android.os.Handler;
import android.view.KeyEvent;
import android.view.inputmethod.CompletionInfo;
import android.view.inputmethod.CorrectionInfo;
import android.view.inputmethod.ExtractedText;
import android.view.inputmethod.ExtractedTextRequest;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputContentInfo;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public class ex5 implements InputConnection {
    public final x41 a;
    public kc7 b;

    public ex5(kc7 kc7Var, x41 x41Var) {
        this.a = x41Var;
        this.b = kc7Var;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean beginBatchEdit() {
        kc7 kc7Var = this.b;
        if (kc7Var != null) {
            return kc7Var.beginBatchEdit();
        }
        return false;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean clearMetaKeyStates(int i) {
        kc7 kc7Var = this.b;
        if (kc7Var != null) {
            return kc7Var.clearMetaKeyStates(i);
        }
        return false;
    }

    @Override // android.view.inputmethod.InputConnection
    public final void closeConnection() {
        kc7 kc7Var = this.b;
        if (kc7Var != null) {
            if (kc7Var != null) {
                kc7Var.closeConnection();
                this.b = null;
            }
            this.a.b(this);
        }
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean commitCompletion(CompletionInfo completionInfo) {
        kc7 kc7Var = this.b;
        if (kc7Var != null) {
            return kc7Var.commitCompletion(completionInfo);
        }
        return false;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean commitContent(InputContentInfo inputContentInfo, int i, Bundle bundle) {
        kc7 kc7Var = this.b;
        if (kc7Var != null) {
            return kc7Var.commitContent(inputContentInfo, i, bundle);
        }
        return false;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean commitCorrection(CorrectionInfo correctionInfo) {
        kc7 kc7Var = this.b;
        if (kc7Var != null) {
            return kc7Var.commitCorrection(correctionInfo);
        }
        return false;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean commitText(CharSequence charSequence, int i) {
        kc7 kc7Var = this.b;
        if (kc7Var != null) {
            return kc7Var.commitText(charSequence, i);
        }
        return false;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean deleteSurroundingText(int i, int i2) {
        kc7 kc7Var = this.b;
        if (kc7Var != null) {
            return kc7Var.deleteSurroundingText(i, i2);
        }
        return false;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean deleteSurroundingTextInCodePoints(int i, int i2) {
        kc7 kc7Var = this.b;
        if (kc7Var != null) {
            return kc7Var.deleteSurroundingTextInCodePoints(i, i2);
        }
        return false;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean endBatchEdit() {
        kc7 kc7Var = this.b;
        if (kc7Var != null) {
            return kc7Var.b();
        }
        return false;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean finishComposingText() {
        kc7 kc7Var = this.b;
        if (kc7Var != null) {
            return kc7Var.finishComposingText();
        }
        return false;
    }

    @Override // android.view.inputmethod.InputConnection
    public final int getCursorCapsMode(int i) {
        kc7 kc7Var = this.b;
        if (kc7Var != null) {
            return kc7Var.getCursorCapsMode(i);
        }
        return 0;
    }

    @Override // android.view.inputmethod.InputConnection
    public final ExtractedText getExtractedText(ExtractedTextRequest extractedTextRequest, int i) {
        kc7 kc7Var = this.b;
        if (kc7Var != null) {
            return kc7Var.getExtractedText(extractedTextRequest, i);
        }
        return null;
    }

    @Override // android.view.inputmethod.InputConnection
    public final Handler getHandler() {
        return null;
    }

    @Override // android.view.inputmethod.InputConnection
    public final CharSequence getSelectedText(int i) {
        kc7 kc7Var = this.b;
        if (kc7Var != null) {
            return kc7Var.getSelectedText(i);
        }
        return null;
    }

    @Override // android.view.inputmethod.InputConnection
    public final CharSequence getTextAfterCursor(int i, int i2) {
        kc7 kc7Var = this.b;
        if (kc7Var != null) {
            return kc7Var.getTextAfterCursor(i, i2);
        }
        return null;
    }

    @Override // android.view.inputmethod.InputConnection
    public final CharSequence getTextBeforeCursor(int i, int i2) {
        kc7 kc7Var = this.b;
        if (kc7Var != null) {
            return kc7Var.getTextBeforeCursor(i, i2);
        }
        return null;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean performContextMenuAction(int i) {
        kc7 kc7Var = this.b;
        if (kc7Var != null) {
            return kc7Var.performContextMenuAction(i);
        }
        return false;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean performEditorAction(int i) {
        kc7 kc7Var = this.b;
        if (kc7Var != null) {
            return kc7Var.performEditorAction(i);
        }
        return false;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean performPrivateCommand(String str, Bundle bundle) {
        kc7 kc7Var = this.b;
        if (kc7Var != null) {
            return kc7Var.performPrivateCommand(str, bundle);
        }
        return false;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean reportFullscreenMode(boolean z) {
        return false;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean requestCursorUpdates(int i) {
        kc7 kc7Var = this.b;
        if (kc7Var != null) {
            return kc7Var.requestCursorUpdates(i);
        }
        return false;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean sendKeyEvent(KeyEvent keyEvent) {
        kc7 kc7Var = this.b;
        if (kc7Var != null) {
            return kc7Var.sendKeyEvent(keyEvent);
        }
        return false;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean setComposingRegion(int i, int i2) {
        kc7 kc7Var = this.b;
        if (kc7Var != null) {
            return kc7Var.setComposingRegion(i, i2);
        }
        return false;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean setComposingText(CharSequence charSequence, int i) {
        kc7 kc7Var = this.b;
        if (kc7Var != null) {
            return kc7Var.setComposingText(charSequence, i);
        }
        return false;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean setSelection(int i, int i2) {
        kc7 kc7Var = this.b;
        if (kc7Var != null) {
            return kc7Var.setSelection(i, i2);
        }
        return false;
    }
}
