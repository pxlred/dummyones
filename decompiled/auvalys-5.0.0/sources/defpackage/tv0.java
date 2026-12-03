package defpackage;

import java.util.ArrayList;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class tv0 implements i23 {
    public final zl1 X;
    public final int Y;
    public final xf0 Z;

    public tv0(zl1 zl1Var, int i, xf0 xf0Var) {
        this.X = zl1Var;
        this.Y = i;
        this.Z = xf0Var;
    }

    @Override // defpackage.js2
    public Object a(ks2 ks2Var, ek1 ek1Var) {
        Object objG = r55.G(new m0((Object) ks2Var, (Object) this, (ek1) null, (byte) 15), ek1Var);
        return objG == jm1.X ? objG : dj9.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0015  */
    @Override // defpackage.i23
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final js2 b(zl1 zl1Var, int i, xf0 xf0Var) {
        zl1 zl1Var2 = this.X;
        zl1 zl1VarF0 = zl1Var.f0(zl1Var2);
        xf0 xf0Var2 = xf0.X;
        xf0 xf0Var3 = this.Z;
        int i2 = this.Y;
        if (xf0Var == xf0Var2) {
            if (i2 != -3) {
                if (i != -3) {
                    if (i2 != -2) {
                        if (i == -2) {
                            i = i2;
                        } else {
                            i += i2;
                            if (i < 0) {
                                i = Integer.MAX_VALUE;
                            }
                        }
                    }
                }
            }
            xf0Var = xf0Var3;
        }
        return (tt3.o0(zl1VarF0, zl1Var2) && i == i2 && xf0Var == xf0Var3) ? this : f(zl1VarF0, i, xf0Var);
    }

    public String d() {
        return null;
    }

    public abstract Object e(gw6 gw6Var, ek1 ek1Var);

    public abstract tv0 f(zl1 zl1Var, int i, xf0 xf0Var);

    public js2 h() {
        return null;
    }

    public rv0 j(im1 im1Var) {
        int i = this.Y;
        if (i == -3) {
            i = -2;
        }
        v13 k0Var = new k0((Object) this, (ek1) null, (byte) 24);
        gw6 gw6Var = new gw6(dt1.d0(im1Var, this.X), rr5.c(i, this.Z, null, 4));
        gw6Var.s0(lm1.Z, gw6Var, k0Var);
        return gw6Var;
    }

    public String toString() {
        ArrayList arrayList = new ArrayList(4);
        String strD = d();
        if (strD != null) {
            arrayList.add(strD);
        }
        de2 de2Var = de2.X;
        zl1 zl1Var = this.X;
        if (zl1Var != de2Var) {
            arrayList.add("context=" + zl1Var);
        }
        int i = this.Y;
        if (i != -3) {
            arrayList.add("capacity=" + i);
        }
        xf0 xf0Var = xf0.X;
        xf0 xf0Var2 = this.Z;
        if (xf0Var2 != xf0Var) {
            arrayList.add("onBufferOverflow=" + xf0Var2);
        }
        return getClass().getSimpleName() + '[' + i81.Q0(arrayList, ", ", null, null, null, 62) + ']';
    }
}
