package defpackage;

import android.content.Context;
import android.os.Handler;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class cy9 implements lh6 {
    @Override // defpackage.lh6
    public final void D(int i, mh6 mh6Var, mh6 mh6Var2) {
        mh6Var.getClass();
        mh6Var2.getClass();
        if (i == 1) {
            fy9.e();
            Context context = fy9.e;
            if (context != null) {
                Handler handler = vy9.a;
                vy9.c(context);
            }
        }
    }

    @Override // defpackage.lh6
    public final void U(boolean z) {
        Context context = fy9.e;
        if (context == null) {
            return;
        }
        fy9.e();
        fy9.c(context, fy9.d);
        Handler handler = vy9.a;
        vy9.a(context, false);
        fy9.f();
    }

    @Override // defpackage.lh6
    public final void p(int i, fc5 fc5Var) {
        Handler handler = fy9.a;
        kg kgVar = fy9.i;
        handler.removeCallbacks(kgVar);
        handler.postDelayed(kgVar, 1000L);
    }

    @Override // defpackage.lh6
    public final void s(int i) {
        Context context;
        if ((i == 1 || i == 4) && (context = fy9.e) != null) {
            fy9.e();
            Handler handler = vy9.a;
            vy9.a(context, false);
            fy9.f();
        }
    }
}
