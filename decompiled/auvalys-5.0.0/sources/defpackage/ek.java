package defpackage;

import android.os.Handler;
import android.os.Looper;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class ek implements h13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ so6 Y;

    public /* synthetic */ ek(so6 so6Var, byte b) {
        this.X = b;
        this.Y = so6Var;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        so6 so6Var = this.Y;
        switch (b) {
            case 0:
                x64 x64VarA0 = ((x64) obj).a0();
                x64VarA0.getClass();
                so6Var.q(x64VarA0);
                break;
            case 1:
                so6Var.m72setPopupContentSizefhxjrPA((us3) obj);
                so6Var.r();
                break;
            default:
                f13 f13Var = (f13) obj;
                Handler handler = so6Var.getHandler();
                if ((handler != null ? handler.getLooper() : null) != Looper.myLooper()) {
                    Handler handler2 = so6Var.getHandler();
                    if (handler2 != null) {
                        handler2.post(new gg(f13Var, (byte) 5));
                        break;
                    }
                } else {
                    f13Var.a();
                    break;
                }
                break;
        }
        return dj9Var;
    }
}
