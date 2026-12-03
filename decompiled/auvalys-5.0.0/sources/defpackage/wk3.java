package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class wk3 {
    public static final wk3 o;
    public final ap2 a;
    public final zl1 b;
    public final zl1 c;
    public final zl1 d;
    public final ri0 e;
    public final ri0 f;
    public final ri0 g;
    public final h13 h;
    public final h13 i;
    public final h13 j;
    public final n68 k;
    public final zo7 l;
    public final nt6 m;
    public final in2 n;

    static {
        jk jkVar = jk.r0;
        m44 m44Var = ap2.X;
        px1 px1Var = w32.a;
        mw1 mw1Var = mw1.Z;
        u77 u77Var = n68.a;
        nt6 nt6Var = nt6.X;
        in2 in2Var = in2.b;
        de2 de2Var = de2.X;
        ri0 ri0Var = ri0.ENABLED;
        o = new wk3(m44Var, de2Var, mw1Var, mw1Var, ri0Var, ri0Var, ri0Var, jkVar, jkVar, jkVar, u77Var, zo7.Y, nt6Var, in2Var);
    }

    public wk3(ap2 ap2Var, zl1 zl1Var, zl1 zl1Var2, zl1 zl1Var3, ri0 ri0Var, ri0 ri0Var2, ri0 ri0Var3, h13 h13Var, h13 h13Var2, h13 h13Var3, n68 n68Var, zo7 zo7Var, nt6 nt6Var, in2 in2Var) {
        this.a = ap2Var;
        this.b = zl1Var;
        this.c = zl1Var2;
        this.d = zl1Var3;
        this.e = ri0Var;
        this.f = ri0Var2;
        this.g = ri0Var3;
        this.h = h13Var;
        this.i = h13Var2;
        this.j = h13Var3;
        this.k = n68Var;
        this.l = zo7Var;
        this.m = nt6Var;
        this.n = in2Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wk3)) {
            return false;
        }
        wk3 wk3Var = (wk3) obj;
        return tt3.o0(this.a, wk3Var.a) && tt3.o0(this.b, wk3Var.b) && tt3.o0(this.c, wk3Var.c) && tt3.o0(this.d, wk3Var.d) && this.e == wk3Var.e && this.f == wk3Var.f && this.g == wk3Var.g && tt3.o0(this.h, wk3Var.h) && tt3.o0(this.i, wk3Var.i) && tt3.o0(this.j, wk3Var.j) && tt3.o0(this.k, wk3Var.k) && this.l == wk3Var.l && this.m == wk3Var.m && tt3.o0(this.n, wk3Var.n);
    }

    public final int hashCode() {
        return this.n.a.hashCode() + ((this.m.hashCode() + ((this.l.hashCode() + ((this.k.hashCode() + ((this.j.hashCode() + ((this.i.hashCode() + ((this.h.hashCode() + ((this.g.hashCode() + ((this.f.hashCode() + ((this.e.hashCode() + ((this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "Defaults(fileSystem=" + this.a + ", interceptorCoroutineContext=" + this.b + ", fetcherCoroutineContext=" + this.c + ", decoderCoroutineContext=" + this.d + ", memoryCachePolicy=" + this.e + ", diskCachePolicy=" + this.f + ", networkCachePolicy=" + this.g + ", placeholderFactory=" + this.h + ", errorFactory=" + this.i + ", fallbackFactory=" + this.j + ", sizeResolver=" + this.k + ", scale=" + this.l + ", precision=" + this.m + ", extras=" + this.n + ")";
    }
}
