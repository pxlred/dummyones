package defpackage;

import android.os.Looper;
import java.util.Objects;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class kb5 implements lb5, ee5 {
    public final /* synthetic */ jh6 X;

    public /* synthetic */ kb5(jh6 jh6Var) {
        this.X = jh6Var;
    }

    @Override // defpackage.lb5
    public void c(db5 db5Var) {
        boolean z;
        boolean z2;
        y95 y95Var = db5Var.a;
        if (db5Var.Q0()) {
            jh6 jh6Var = db5Var.y;
            jh6 jh6Var2 = this.X;
            if (Objects.equals(jh6Var, jh6Var2)) {
                return;
            }
            db5Var.y = jh6Var2;
            jh6 jh6Var3 = db5Var.z;
            jh6 jh6VarW0 = db5Var.W0(db5Var.x, jh6Var2);
            db5Var.z = jh6VarW0;
            if (jh6VarW0.equals(jh6Var3)) {
                z = false;
                z2 = false;
            } else {
                jd7 jd7Var = db5Var.u;
                jd7 jd7Var2 = db5Var.v;
                jd7 jd7VarU1 = db5.u1(db5Var.t, db5Var.s, db5Var.w, db5Var.z, db5Var.I);
                db5Var.u = jd7VarU1;
                db5Var.v = db5.t1(jd7VarU1, db5Var.s, db5Var.I, db5Var.w, db5Var.z, db5Var.g1());
                z = !db5Var.u.equals(jd7Var);
                z2 = !db5Var.v.equals(jd7Var2);
                db5Var.i.g(13, new ga5(db5Var, (byte) 2));
            }
            if (z2) {
                y95Var.getClass();
                w02.L(Looper.myLooper() == y95Var.e.getLooper());
                y95Var.d.getClass();
            }
            if (z) {
                y95Var.getClass();
                w02.L(Looper.myLooper() == y95Var.e.getLooper());
                y95Var.d.q();
            }
        }
    }

    @Override // defpackage.ee5
    public void d(ld5 ld5Var, int i) {
        ld5Var.h(i, this.X);
    }
}
