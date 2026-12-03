package defpackage;

import android.webkit.ValueCallback;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class cy4 implements ValueCallback {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dt0 b;

    public /* synthetic */ cy4(dt0 dt0Var, byte b) {
        this.a = b;
        this.b = dt0Var;
    }

    @Override // android.webkit.ValueCallback
    public final void onReceiveValue(Object obj) {
        byte b = this.a;
        dt0 dt0Var = this.b;
        switch (b) {
            case 0:
                String str = (String) obj;
                if (dt0Var.p() instanceof mw5) {
                    dt0Var.u(str);
                    break;
                }
                break;
            default:
                String str2 = (String) obj;
                if (str2 == null) {
                    str2 = "";
                }
                dt0Var.u(str2);
                break;
        }
    }
}
