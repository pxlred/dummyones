package defpackage;

import java.io.Serializable;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class xa1 implements zl1, Serializable {
    public final zl1 X;
    public final xl1 Y;

    public xa1(xl1 xl1Var, zl1 zl1Var) {
        zl1Var.getClass();
        this.X = zl1Var;
        this.Y = xl1Var;
    }

    @Override // defpackage.zl1
    public final Object E(v13 v13Var, Object obj) {
        return v13Var.l(this.X.E(v13Var, obj), this.Y);
    }

    @Override // defpackage.zl1
    public final zl1 K(yl1 yl1Var) {
        yl1Var.getClass();
        xl1 xl1Var = this.Y;
        xl1 xl1VarK0 = xl1Var.k0(yl1Var);
        zl1 zl1Var = this.X;
        if (xl1VarK0 != null) {
            return zl1Var;
        }
        zl1 zl1VarK = zl1Var.K(yl1Var);
        return zl1VarK == zl1Var ? this : zl1VarK == de2.X ? xl1Var : new xa1(xl1Var, zl1VarK);
    }

    public final boolean equals(Object obj) {
        boolean zO0;
        if (this == obj) {
            return true;
        }
        if (obj instanceof xa1) {
            xa1 xa1Var = (xa1) obj;
            int i = 2;
            xa1 xa1Var2 = xa1Var;
            int i2 = 2;
            while (true) {
                zl1 zl1Var = xa1Var2.X;
                xa1Var2 = zl1Var instanceof xa1 ? (xa1) zl1Var : null;
                if (xa1Var2 == null) {
                    break;
                }
                i2++;
            }
            xa1 xa1Var3 = this;
            while (true) {
                zl1 zl1Var2 = xa1Var3.X;
                xa1Var3 = zl1Var2 instanceof xa1 ? (xa1) zl1Var2 : null;
                if (xa1Var3 == null) {
                    break;
                }
                i++;
            }
            if (i2 == i) {
                while (true) {
                    xl1 xl1Var = this.Y;
                    if (!tt3.o0(xa1Var.k0(xl1Var.getKey()), xl1Var)) {
                        zO0 = false;
                        break;
                    }
                    zl1 zl1Var3 = this.X;
                    if (!(zl1Var3 instanceof xa1)) {
                        zl1Var3.getClass();
                        xl1 xl1Var2 = (xl1) zl1Var3;
                        zO0 = tt3.o0(xa1Var.k0(xl1Var2.getKey()), xl1Var2);
                        break;
                    }
                    this = (xa1) zl1Var3;
                }
                if (zO0) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // defpackage.zl1
    public final zl1 f0(zl1 zl1Var) {
        zl1Var.getClass();
        return zl1Var == de2.X ? this : (zl1) zl1Var.E(new ne1((byte) 12), this);
    }

    public final int hashCode() {
        return this.Y.hashCode() + this.X.hashCode();
    }

    @Override // defpackage.zl1
    public final xl1 k0(yl1 yl1Var) {
        yl1Var.getClass();
        while (true) {
            xl1 xl1VarK0 = this.Y.k0(yl1Var);
            if (xl1VarK0 != null) {
                return xl1VarK0;
            }
            zl1 zl1Var = this.X;
            if (!(zl1Var instanceof xa1)) {
                return zl1Var.k0(yl1Var);
            }
            this = (xa1) zl1Var;
        }
    }

    public final String toString() {
        return "[" + ((String) E(new wa1((byte) 0), "")) + ']';
    }
}
