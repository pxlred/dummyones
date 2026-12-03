package defpackage;

import java.io.IOException;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class tf1 implements zf5, fa2 {
    public final Object X;
    public yy2 Y;
    public ea2 Z;
    public final /* synthetic */ vf1 h0;

    public tf1(vf1 vf1Var, Object obj) {
        this.h0 = vf1Var;
        this.Y = new yy2((CopyOnWriteArrayList) vf1Var.c.h0, 0, (tf5) null);
        this.Z = new ea2(vf1Var.d.c, 0, null);
        this.X = obj;
    }

    @Override // defpackage.fa2
    public final void M(int i, tf5 tf5Var) {
        if (a(i, tf5Var)) {
            this.Z.e();
        }
    }

    @Override // defpackage.fa2
    public final void S(int i, tf5 tf5Var, r24 r24Var) {
        if (a(i, tf5Var)) {
            this.Z.a(r24Var);
        }
    }

    @Override // defpackage.zf5
    public final void T(int i, tf5 tf5Var, qu4 qu4Var, uc5 uc5Var, int i2) {
        if (a(i, tf5Var)) {
            yy2 yy2Var = this.Y;
            yy2Var.j(new vf5(yy2Var, qu4Var, c(uc5Var, tf5Var), i2));
        }
    }

    public final boolean a(int i, tf5 tf5Var) {
        tf5 tf5VarU;
        Object obj = this.X;
        vf1 vf1Var = this.h0;
        if (tf5Var != null) {
            tf5VarU = vf1Var.u(obj, tf5Var);
            if (tf5VarU == null) {
                return false;
            }
        } else {
            tf5VarU = null;
        }
        int iW = vf1Var.w(i, obj);
        yy2 yy2Var = this.Y;
        if (yy2Var.Y != iW || !Objects.equals((tf5) yy2Var.Z, tf5VarU)) {
            this.Y = new yy2((CopyOnWriteArrayList) vf1Var.c.h0, iW, tf5VarU);
        }
        ea2 ea2Var = this.Z;
        if (ea2Var.a == iW && Objects.equals(ea2Var.b, tf5VarU)) {
            return true;
        }
        this.Z = new ea2(vf1Var.d.c, iW, tf5VarU);
        return true;
    }

    @Override // defpackage.fa2
    public final void b(int i, tf5 tf5Var, Exception exc) {
        if (a(i, tf5Var)) {
            this.Z.d(exc);
        }
    }

    public final uc5 c(uc5 uc5Var, tf5 tf5Var) {
        long j = uc5Var.d;
        vf1 vf1Var = this.h0;
        Object obj = this.X;
        long jV = vf1Var.v(j, obj);
        long j2 = uc5Var.e;
        long jV2 = vf1Var.v(j2, obj);
        return (jV == j && jV2 == j2) ? uc5Var : new uc5(uc5Var.a, uc5Var.b, uc5Var.c, jV, jV2);
    }

    @Override // defpackage.zf5
    public final void h(int i, tf5 tf5Var, uc5 uc5Var) {
        if (a(i, tf5Var)) {
            yy2 yy2Var = this.Y;
            yy2Var.j(new tc((Object) yy2Var, (Object) c(uc5Var, tf5Var), (byte) 29));
        }
    }

    @Override // defpackage.fa2
    public final void k(int i, tf5 tf5Var, int i2) {
        if (a(i, tf5Var)) {
            this.Z.c(i2);
        }
    }

    @Override // defpackage.zf5
    public final void q(int i, tf5 tf5Var, qu4 qu4Var, uc5 uc5Var) {
        if (a(i, tf5Var)) {
            yy2 yy2Var = this.Y;
            yy2Var.j(new wf5(yy2Var, qu4Var, c(uc5Var, tf5Var), (byte) 1));
        }
    }

    @Override // defpackage.zf5
    public final void t(int i, tf5 tf5Var, qu4 qu4Var, uc5 uc5Var) {
        if (a(i, tf5Var)) {
            yy2 yy2Var = this.Y;
            yy2Var.j(new wf5(yy2Var, qu4Var, c(uc5Var, tf5Var), (byte) 0));
        }
    }

    @Override // defpackage.zf5
    public final void v(int i, tf5 tf5Var, qu4 qu4Var, uc5 uc5Var, IOException iOException, boolean z) {
        if (a(i, tf5Var)) {
            yy2 yy2Var = this.Y;
            yy2Var.j(new xf5(yy2Var, qu4Var, c(uc5Var, tf5Var), iOException, z));
        }
    }

    @Override // defpackage.fa2
    public final void x(int i, tf5 tf5Var) {
        if (a(i, tf5Var)) {
            this.Z.b();
        }
    }
}
