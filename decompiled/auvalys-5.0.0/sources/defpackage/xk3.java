package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class xk3 {
    public final zl1 a;
    public final zl1 b;
    public final zl1 c;
    public final ri0 d;
    public final ri0 e;
    public final ri0 f;
    public final n68 g;
    public final zo7 h;
    public final nt6 i;

    public xk3(zl1 zl1Var, zl1 zl1Var2, zl1 zl1Var3, ri0 ri0Var, ri0 ri0Var2, ri0 ri0Var3, n68 n68Var, zo7 zo7Var, nt6 nt6Var) {
        this.a = zl1Var;
        this.b = zl1Var2;
        this.c = zl1Var3;
        this.d = ri0Var;
        this.e = ri0Var2;
        this.f = ri0Var3;
        this.g = n68Var;
        this.h = zo7Var;
        this.i = nt6Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xk3)) {
            return false;
        }
        xk3 xk3Var = (xk3) obj;
        return tt3.o0(this.a, xk3Var.a) && tt3.o0(this.b, xk3Var.b) && tt3.o0(this.c, xk3Var.c) && this.d == xk3Var.d && this.e == xk3Var.e && this.f == xk3Var.f && tt3.o0(this.g, xk3Var.g) && this.h == xk3Var.h && this.i == xk3Var.i;
    }

    public final int hashCode() {
        zl1 zl1Var = this.a;
        int iHashCode = (zl1Var == null ? 0 : zl1Var.hashCode()) * 31;
        zl1 zl1Var2 = this.b;
        int iHashCode2 = (iHashCode + (zl1Var2 == null ? 0 : zl1Var2.hashCode())) * 31;
        zl1 zl1Var3 = this.c;
        int iHashCode3 = (iHashCode2 + (zl1Var3 == null ? 0 : zl1Var3.hashCode())) * 31;
        ri0 ri0Var = this.d;
        int iHashCode4 = (iHashCode3 + (ri0Var == null ? 0 : ri0Var.hashCode())) * 31;
        ri0 ri0Var2 = this.e;
        int iHashCode5 = (iHashCode4 + (ri0Var2 == null ? 0 : ri0Var2.hashCode())) * 31;
        ri0 ri0Var3 = this.f;
        int iHashCode6 = (iHashCode5 + (ri0Var3 == null ? 0 : ri0Var3.hashCode())) * 31;
        jk jkVar = jk.r0;
        int iHashCode7 = (jkVar.hashCode() + ((jkVar.hashCode() + ((jkVar.hashCode() + iHashCode6) * 31)) * 31)) * 31;
        n68 n68Var = this.g;
        int iHashCode8 = (iHashCode7 + (n68Var == null ? 0 : n68Var.hashCode())) * 31;
        zo7 zo7Var = this.h;
        int iHashCode9 = (iHashCode8 + (zo7Var == null ? 0 : zo7Var.hashCode())) * 31;
        nt6 nt6Var = this.i;
        return iHashCode9 + (nt6Var != null ? nt6Var.hashCode() : 0);
    }

    public final String toString() {
        jk jkVar = jk.r0;
        return "Defined(fileSystem=null, interceptorCoroutineContext=" + this.a + ", fetcherCoroutineContext=" + this.b + ", decoderCoroutineContext=" + this.c + ", memoryCachePolicy=" + this.d + ", diskCachePolicy=" + this.e + ", networkCachePolicy=" + this.f + ", placeholderFactory=" + jkVar + ", errorFactory=" + jkVar + ", fallbackFactory=" + jkVar + ", sizeResolver=" + this.g + ", scale=" + this.h + ", precision=" + this.i + ")";
    }
}
