package defpackage;

import android.util.Pair;
import java.io.IOException;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class eg5 implements zf5, fa2 {
    public final gg5 X;
    public final /* synthetic */ hg5 Y;

    public eg5(hg5 hg5Var, gg5 gg5Var) {
        this.Y = hg5Var;
        this.X = gg5Var;
    }

    @Override // defpackage.fa2
    public final void M(int i, tf5 tf5Var) {
        Pair pairA = a(i, tf5Var);
        if (pairA != null) {
            this.Y.i.f(new dg5(this, pairA, (byte) 0));
        }
    }

    @Override // defpackage.fa2
    public final void S(int i, tf5 tf5Var, r24 r24Var) {
        Pair pairA = a(i, tf5Var);
        if (pairA != null) {
            this.Y.i.f(new g0((Object) this, (Object) pairA, (Object) r24Var, (byte) 24));
        }
    }

    @Override // defpackage.zf5
    public final void T(int i, tf5 tf5Var, qu4 qu4Var, uc5 uc5Var, int i2) {
        Pair pairA = a(i, tf5Var);
        if (pairA != null) {
            this.Y.i.f(new hb5((byte) 1, i2, this, pairA, qu4Var, uc5Var));
        }
    }

    public final Pair a(int i, tf5 tf5Var) {
        tf5 tf5VarA;
        gg5 gg5Var = this.X;
        tf5 tf5Var2 = null;
        if (tf5Var != null) {
            int i2 = 0;
            while (true) {
                if (i2 >= gg5Var.c.size()) {
                    tf5VarA = null;
                    break;
                }
                if (((tf5) gg5Var.c.get(i2)).d == tf5Var.d) {
                    Object obj = tf5Var.a;
                    Object obj2 = gg5Var.b;
                    int i3 = rm6.n;
                    tf5VarA = tf5Var.a(Pair.create(obj2, obj));
                    break;
                }
                i2++;
            }
            if (tf5VarA == null) {
                return null;
            }
            tf5Var2 = tf5VarA;
        }
        return Pair.create(Integer.valueOf(i + gg5Var.d), tf5Var2);
    }

    @Override // defpackage.fa2
    public final void b(int i, tf5 tf5Var, Exception exc) {
        Pair pairA = a(i, tf5Var);
        if (pairA != null) {
            this.Y.i.f(new g0((Object) this, (Object) pairA, (Object) exc, (byte) 22));
        }
    }

    @Override // defpackage.zf5
    public final void h(int i, tf5 tf5Var, uc5 uc5Var) {
        Pair pairA = a(i, tf5Var);
        if (pairA != null) {
            this.Y.i.f(new g0((Object) this, (Object) pairA, (Object) uc5Var, (byte) 23));
        }
    }

    @Override // defpackage.fa2
    public final void k(int i, tf5 tf5Var, int i2) {
        Pair pairA = a(i, tf5Var);
        if (pairA != null) {
            this.Y.i.f(new s12(this, pairA, i2, (byte) 2));
        }
    }

    @Override // defpackage.zf5
    public final void q(int i, tf5 tf5Var, qu4 qu4Var, uc5 uc5Var) {
        Pair pairA = a(i, tf5Var);
        if (pairA != null) {
            this.Y.i.f(new cg5(this, pairA, qu4Var, uc5Var, (byte) 0));
        }
    }

    @Override // defpackage.zf5
    public final void t(int i, tf5 tf5Var, qu4 qu4Var, uc5 uc5Var) {
        Pair pairA = a(i, tf5Var);
        if (pairA != null) {
            this.Y.i.f(new cg5(this, pairA, qu4Var, uc5Var, (byte) 1));
        }
    }

    @Override // defpackage.zf5
    public final void v(int i, tf5 tf5Var, qu4 qu4Var, uc5 uc5Var, IOException iOException, boolean z) {
        Pair pairA = a(i, tf5Var);
        if (pairA != null) {
            this.Y.i.f(new bb0((byte) 2, this, pairA, qu4Var, uc5Var, iOException, z));
        }
    }

    @Override // defpackage.fa2
    public final void x(int i, tf5 tf5Var) {
        Pair pairA = a(i, tf5Var);
        if (pairA != null) {
            this.Y.i.f(new dg5(this, pairA, (byte) 1));
        }
    }
}
