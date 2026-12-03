package defpackage;

import java.util.Arrays;
import java.util.HashMap;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class eu5 extends yq5 {
    public final yq5 o;
    public boolean p;

    public eu5(long j, d98 d98Var, h13 h13Var, h13 h13Var2, yq5 yq5Var) {
        super(j, d98Var, h13Var, h13Var2);
        this.o = yq5Var;
        yq5Var.k();
    }

    @Override // defpackage.yq5, defpackage.z88
    public final void c() {
        if (this.c) {
            return;
        }
        super.c();
        if (this.p) {
            return;
        }
        this.p = true;
        this.o.l();
    }

    @Override // defpackage.yq5
    public final o42 w() {
        eu5 eu5Var;
        yq5 yq5Var = this.o;
        if (yq5Var.m || yq5Var.c) {
            return new a98(this);
        }
        uq5 uq5Var = this.h;
        long j = this.b;
        HashMap mapM = uq5Var != null ? g98.m(yq5Var.g(), this, this.o.d()) : null;
        Object obj = g98.c;
        synchronized (obj) {
            try {
                g98.v(this);
                if (uq5Var == null || uq5Var.d == 0) {
                    eu5Var = this;
                    eu5Var.a();
                } else {
                    eu5Var = this;
                    o42 o42VarZ = eu5Var.z(this.o.g(), uq5Var, mapM, this.o.d());
                    if (!o42VarZ.equals(b98.g)) {
                        return o42VarZ;
                    }
                    uq5 uq5VarX = eu5Var.o.x();
                    if (uq5VarX != null) {
                        uq5VarX.j(uq5Var);
                    } else {
                        eu5Var.o.B(uq5Var);
                        eu5Var.h = null;
                    }
                }
                if (tt3.t0(eu5Var.o.g(), j) < 0) {
                    eu5Var.o.v();
                }
                yq5 yq5Var2 = eu5Var.o;
                yq5Var2.r(yq5Var2.d().b(j).a(eu5Var.j));
                eu5Var.o.A(j);
                yq5 yq5Var3 = eu5Var.o;
                int i = eu5Var.d;
                eu5Var.d = -1;
                if (i >= 0) {
                    int[] iArr = yq5Var3.k;
                    iArr.getClass();
                    int length = iArr.length;
                    int[] iArrCopyOf = Arrays.copyOf(iArr, length + 1);
                    iArrCopyOf[length] = i;
                    yq5Var3.k = iArrCopyOf;
                } else {
                    yq5Var3.getClass();
                }
                yq5 yq5Var4 = eu5Var.o;
                d98 d98Var = eu5Var.j;
                yq5Var4.getClass();
                synchronized (obj) {
                    yq5Var4.j = yq5Var4.j.e(d98Var);
                    yq5 yq5Var5 = eu5Var.o;
                    int[] iArr2 = eu5Var.k;
                    yq5Var5.getClass();
                    if (iArr2.length != 0) {
                        int[] iArr3 = yq5Var5.k;
                        if (iArr3.length != 0) {
                            int length2 = iArr3.length;
                            int length3 = iArr2.length;
                            int[] iArrCopyOf2 = Arrays.copyOf(iArr3, length2 + length3);
                            System.arraycopy(iArr2, 0, iArrCopyOf2, length2, length3);
                            iArr2 = iArrCopyOf2;
                        }
                        yq5Var5.k = iArr2;
                    }
                }
                eu5Var.m = true;
                if (!eu5Var.p) {
                    eu5Var.p = true;
                    eu5Var.o.l();
                }
                return b98.g;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
