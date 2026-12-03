package defpackage;

import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class to9 extends ro9 {
    public final String X;
    public final List Y;
    public final int Z;
    public final nf0 h0;
    public final float i0;
    public final nf0 j0;
    public final float k0;
    public final float l0;
    public final int m0;
    public final int n0;
    public final float o0;
    public final float p0;
    public final float q0;
    public final float r0;

    public to9(String str, List list, int i, nf0 nf0Var, float f, nf0 nf0Var2, float f2, float f3, int i2, int i3, float f4, float f5, float f6, float f7) {
        this.X = str;
        this.Y = list;
        this.Z = i;
        this.h0 = nf0Var;
        this.i0 = f;
        this.j0 = nf0Var2;
        this.k0 = f2;
        this.l0 = f3;
        this.m0 = i2;
        this.n0 = i3;
        this.o0 = f4;
        this.p0 = f5;
        this.q0 = f6;
        this.r0 = f7;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && to9.class == obj.getClass()) {
            to9 to9Var = (to9) obj;
            return tt3.o0(this.X, to9Var.X) && tt3.o0(this.h0, to9Var.h0) && this.i0 == to9Var.i0 && tt3.o0(this.j0, to9Var.j0) && this.k0 == to9Var.k0 && this.l0 == to9Var.l0 && this.m0 == to9Var.m0 && this.n0 == to9Var.n0 && this.o0 == to9Var.o0 && this.p0 == to9Var.p0 && this.q0 == to9Var.q0 && this.r0 == to9Var.r0 && this.Z == to9Var.Z && tt3.o0(this.Y, to9Var.Y);
        }
        return false;
    }

    public final int hashCode() {
        int iF = fo0.f(this.X.hashCode() * 31, 31, this.Y);
        nf0 nf0Var = this.h0;
        int iB = yf9.b(this.i0, (iF + (nf0Var != null ? nf0Var.hashCode() : 0)) * 31, 31);
        nf0 nf0Var2 = this.j0;
        return Integer.hashCode(this.Z) + yf9.b(this.r0, yf9.b(this.q0, yf9.b(this.p0, yf9.b(this.o0, fo0.d(this.n0, fo0.d(this.m0, yf9.b(this.l0, yf9.b(this.k0, (iB + (nf0Var2 != null ? nf0Var2.hashCode() : 0)) * 31, 31), 31), 31), 31), 31), 31), 31), 31);
    }
}
