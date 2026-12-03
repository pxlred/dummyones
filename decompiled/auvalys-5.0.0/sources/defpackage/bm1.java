package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class bm1 extends b1 implements xl1 {
    public static final am1 Y = new am1(t.U0, new nj1(7));

    public bm1() {
        super(t.U0);
    }

    public void C0(zl1 zl1Var, Runnable runnable) {
        mw1.h0.C0(zl1Var, runnable);
    }

    public void D0(zl1 zl1Var, Runnable runnable) throws p32 {
        k75.o0(this, zl1Var, runnable);
    }

    public boolean E0(zl1 zl1Var) {
        return !(this instanceof wi9);
    }

    public bm1 F0(int i) {
        w02.G(i);
        return new ui4(this, i);
    }

    @Override // defpackage.b1, defpackage.zl1
    public final zl1 K(yl1 yl1Var) {
        yl1Var.getClass();
        if (yl1Var instanceof am1) {
            am1 am1Var = (am1) yl1Var;
            yl1 yl1Var2 = this.X;
            if ((yl1Var2 != am1Var && am1Var.Y != yl1Var2) || ((xl1) am1Var.X.b(this)) == null) {
                return this;
            }
        } else if (t.U0 != yl1Var) {
            return this;
        }
        return de2.X;
    }

    @Override // defpackage.b1, defpackage.zl1
    public final xl1 k0(yl1 yl1Var) {
        xl1 xl1Var;
        yl1Var.getClass();
        if (yl1Var instanceof am1) {
            am1 am1Var = (am1) yl1Var;
            yl1 yl1Var2 = this.X;
            if ((yl1Var2 == am1Var || am1Var.Y == yl1Var2) && (xl1Var = (xl1) am1Var.X.b(this)) != null) {
                return xl1Var;
            }
        } else if (t.U0 == yl1Var) {
            return this;
        }
        return null;
    }

    public String toString() {
        return getClass().getSimpleName() + '@' + dt1.a0(this);
    }
}
