package defpackage;

import android.window.OnBackInvokedCallback;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class rp implements OnBackInvokedCallback {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ rp(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public final void onBackInvoked() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                f13 f13Var = (f13) obj;
                if (f13Var != null) {
                    f13Var.a();
                    break;
                }
                break;
            default:
                ((lz5) obj).a();
                break;
        }
    }
}
