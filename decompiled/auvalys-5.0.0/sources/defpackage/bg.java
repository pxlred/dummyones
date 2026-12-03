package defpackage;

import android.content.ClipData;
import android.os.Build;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class bg implements e31 {
    public final xd5 a;

    public bg(xd5 xd5Var) {
        this.a = xd5Var;
    }

    public final void a(x21 x21Var) {
        xd5 xd5Var = this.a;
        if (x21Var != null) {
            xd5Var.n().setPrimaryClip(x21Var.a);
        } else if (Build.VERSION.SDK_INT >= 28) {
            xd5Var.n().clearPrimaryClip();
        } else {
            xd5Var.n().setPrimaryClip(ClipData.newPlainText("", ""));
        }
    }
}
