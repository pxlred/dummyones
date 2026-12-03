package defpackage;

import android.os.SystemClock;
import android.view.WindowManager;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class gw3 implements f13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ my3 Y;

    public /* synthetic */ gw3(my3 my3Var, byte b) {
        this.X = b;
        this.Y = my3Var;
    }

    @Override // defpackage.f13
    public final Object a() {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        my3 my3Var = this.Y;
        switch (b) {
            case 0:
                sw3.g0 = false;
                try {
                    WindowManager windowManager = sw3.e;
                    if (windowManager != null) {
                        windowManager.removeViewImmediate(my3Var);
                    }
                } catch (Throwable unused) {
                }
                if (sw3.m == my3Var) {
                    sw3.m = null;
                }
                if (sw3.r) {
                    sw3.t();
                }
                nh6 nh6Var = sw3.y;
                sw3.w(nh6Var != null ? nh6Var.a() : null);
                sw3.f();
                break;
            default:
                if (sw3.m == my3Var) {
                    sw3.o = true;
                    my3 my3Var2 = sw3.k;
                    if (my3Var2 != null) {
                        my3Var2.invalidate();
                    }
                    ji8.a(sw3.u, 1.0f);
                    sw3.x = SystemClock.uptimeMillis() + 140;
                    sw3.v(0);
                    sw3.i();
                    break;
                }
                break;
        }
        return dj9Var;
    }
}
