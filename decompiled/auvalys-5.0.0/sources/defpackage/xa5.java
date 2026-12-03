package defpackage;

import android.os.Handler;
import androidx.media3.session.MediaSessionService;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class xa5 implements ab5, rj0 {
    public final /* synthetic */ boolean X;
    public final /* synthetic */ Object Y;
    public final /* synthetic */ Object Z;

    public /* synthetic */ xa5(Object obj, Object obj2, boolean z) {
        this.Y = obj;
        this.Z = obj2;
        this.X = z;
    }

    @Override // defpackage.ab5
    public void d(ph3 ph3Var, int i) {
        ph3Var.g(((db5) this.Y).c, i, ((ty) this.Z).d(), this.X);
    }

    @Override // defpackage.rj0
    public Object o(qj0 qj0Var) {
        fm3 fm3VarN0;
        ed5 ed5Var = (ed5) this.Y;
        jc5 jc5Var = (jc5) this.Z;
        MediaSessionService mediaSessionService = ed5Var.X;
        if (!mediaSessionService.h(jc5Var) || !ed5Var.d(jc5Var)) {
            String str = ao9.a;
            mediaSessionService.stopForeground(1);
            if (ed5Var.o0 != null) {
                ed5Var.Z.cancel(1001);
                ed5Var.n0++;
                ed5Var.o0 = null;
            }
            qj0Var.a(null);
            return "notificationRemoved";
        }
        int i = ed5Var.n0 + 1;
        ed5Var.n0 = i;
        y95 y95VarB = ed5Var.b(jc5Var);
        y95VarB.getClass();
        y95VarB.a1();
        x95 x95Var = y95VarB.c;
        if (x95Var.Q0()) {
            fm3VarN0 = x95Var.N0();
        } else {
            xt2 xt2Var = fm3.Y;
            fm3VarN0 = jd7.i0;
        }
        ao9.P(new Handler(jc5Var.a().S0()), new bb0(ed5Var, jc5Var, fm3VarN0, new vk2((Object) ed5Var, i, (Object) jc5Var, (byte) 3), this.X, qj0Var));
        return "notificationUpdated";
    }
}
