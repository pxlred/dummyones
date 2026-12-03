package defpackage;

import android.content.Context;
import android.net.Uri;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class gv4 implements go2 {
    public final Context a;

    public gv4(Context context) {
        context.getClass();
        this.a = context.getApplicationContext();
    }

    @Override // defpackage.go2
    public final ho2 a(Object obj, j26 j26Var, p77 p77Var) {
        String str;
        el9 el9Var = (el9) obj;
        el9Var.getClass();
        j26Var.getClass();
        if (!tt3.o0(el9Var.c, "content") || !tt3.o0(el9Var.d, "media") || (str = el9Var.e) == null || !rp8.R(str, "/audio/media/", false)) {
            return null;
        }
        Context context = this.a;
        context.getClass();
        Uri uri = Uri.parse(el9Var.a);
        uri.getClass();
        return new hv4(context, uri, j26Var);
    }
}
