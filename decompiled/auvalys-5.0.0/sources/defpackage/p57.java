package defpackage;

import java.util.Arrays;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class p57 implements o57 {
    public final String X;
    public final xx9 Y;
    public final n57 Z;
    public final n6a h0;
    public final n6a i0;
    public final n6a j0;
    public final float[] k0;
    public final float[] l0;

    public p57(String str, xx9 xx9Var, n57 n57Var, n6a n6aVar, n6a n6aVar2, n6a n6aVar3, v13 v13Var) {
        xx9Var.getClass();
        n6aVar.getClass();
        n6aVar2.getClass();
        n6aVar3.getClass();
        this.X = str;
        this.Y = xx9Var;
        this.Z = n57Var;
        this.h0 = n6aVar;
        this.i0 = n6aVar2;
        this.j0 = n6aVar3;
        i91.a("RGB");
        n6a n6aVar4 = r57.a;
        float f = n6aVar.a;
        float f2 = n6aVar2.a;
        float f3 = n6aVar3.a;
        float f4 = n6aVar.b;
        float f5 = n6aVar2.b;
        float f6 = n6aVar3.b;
        float[] fArr = {f, f2, f3, f4, f5, f6, (1.0f - f) - f4, (1.0f - f2) - f5, (1.0f - f3) - f6};
        n6a n6aVar5 = xx9Var.b;
        float[] fArrO = a52.O(fArr);
        float f7 = n6aVar5.a;
        float f8 = n6aVar5.c;
        float f9 = (f7 * f8) / n6aVar5.b;
        float fA = n6aVar5.a();
        float[] fArrW = a52.w((fArrO[2] * fA) + (fArrO[1] * f8) + (fArrO[0] * f9), (fArrO[5] * fA) + (fArrO[4] * f8) + (fArrO[3] * f9), (fArrO[8] * fA) + (fArrO[7] * f8) + (fArrO[6] * f9), fArr);
        this.k0 = fArrW;
        this.l0 = a52.O(fArrW);
    }

    @Override // defpackage.o57
    public final n57 B() {
        return this.Z;
    }

    @Override // defpackage.o57
    public final float[] e() {
        return this.k0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o57)) {
            return false;
        }
        o57 o57Var = (o57) obj;
        if (!this.X.equals(o57Var.getName()) || !tt3.o0(this.Y, o57Var.v()) || !this.Z.equals(o57Var.B())) {
            return false;
        }
        if (!(obj instanceof p57)) {
            return Arrays.equals(this.k0, o57Var.e()) && Arrays.equals(this.l0, o57Var.o());
        }
        p57 p57Var = (p57) obj;
        return tt3.o0(this.h0, p57Var.h0) && tt3.o0(this.i0, p57Var.i0) && tt3.o0(this.j0, p57Var.j0);
    }

    @Override // defpackage.g91
    public final String getName() {
        return this.X;
    }

    public final int hashCode() {
        return this.j0.hashCode() + ((this.i0.hashCode() + ((this.h0.hashCode() + ((this.Z.hashCode() + ((this.Y.hashCode() + (this.X.hashCode() * 31)) * 31)) * 31)) * 31)) * 31);
    }

    @Override // defpackage.o57
    public final float[] o() {
        return this.l0;
    }

    @Override // defpackage.o57
    public final l57 t(float f, float f2, float f3, float f4) {
        return new l57(f, f2, f3, f4, this);
    }

    public final String toString() {
        return this.X;
    }

    @Override // defpackage.zx9
    public final xx9 v() {
        return this.Y;
    }
}
