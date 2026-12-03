package defpackage;

import android.content.Context;
import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class yk3 {
    public final Context a;
    public final Object b;
    public final py8 c;
    public final Map d;
    public final ap2 e;
    public final zl1 f;
    public final zl1 g;
    public final zl1 h;
    public final ri0 i;
    public final ri0 j;
    public final ri0 k;
    public final h13 l;
    public final h13 m;
    public final h13 n;
    public final n68 o;
    public final zo7 p;
    public final nt6 q;
    public final in2 r;
    public final xk3 s;
    public final wk3 t;

    public yk3(Context context, Object obj, py8 py8Var, Map map, ap2 ap2Var, zl1 zl1Var, zl1 zl1Var2, zl1 zl1Var3, ri0 ri0Var, ri0 ri0Var2, ri0 ri0Var3, h13 h13Var, h13 h13Var2, h13 h13Var3, n68 n68Var, zo7 zo7Var, nt6 nt6Var, in2 in2Var, xk3 xk3Var, wk3 wk3Var) {
        this.a = context;
        this.b = obj;
        this.c = py8Var;
        this.d = map;
        this.e = ap2Var;
        this.f = zl1Var;
        this.g = zl1Var2;
        this.h = zl1Var3;
        this.i = ri0Var;
        this.j = ri0Var2;
        this.k = ri0Var3;
        this.l = h13Var;
        this.m = h13Var2;
        this.n = h13Var3;
        this.o = n68Var;
        this.p = zo7Var;
        this.q = nt6Var;
        this.r = in2Var;
        this.s = xk3Var;
        this.t = wk3Var;
    }

    public static vk3 a(yk3 yk3Var) {
        Context context = yk3Var.a;
        yk3Var.getClass();
        return new vk3(yk3Var, context);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yk3)) {
            return false;
        }
        yk3 yk3Var = (yk3) obj;
        return tt3.o0(this.a, yk3Var.a) && this.b.equals(yk3Var.b) && tt3.o0(this.c, yk3Var.c) && this.d.equals(yk3Var.d) && tt3.o0(this.e, yk3Var.e) && tt3.o0(this.f, yk3Var.f) && tt3.o0(this.g, yk3Var.g) && tt3.o0(this.h, yk3Var.h) && this.i == yk3Var.i && this.j == yk3Var.j && this.k == yk3Var.k && tt3.o0(this.l, yk3Var.l) && tt3.o0(this.m, yk3Var.m) && tt3.o0(this.n, yk3Var.n) && tt3.o0(this.o, yk3Var.o) && this.p == yk3Var.p && this.q == yk3Var.q && this.r.equals(yk3Var.r) && this.s.equals(yk3Var.s) && tt3.o0(this.t, yk3Var.t);
    }

    public final int hashCode() {
        int iHashCode = (this.b.hashCode() + (this.a.hashCode() * 31)) * 31;
        py8 py8Var = this.c;
        return this.t.hashCode() + ((this.s.hashCode() + ((this.r.a.hashCode() + ((this.q.hashCode() + ((this.p.hashCode() + ((this.o.hashCode() + ((this.n.hashCode() + ((this.m.hashCode() + ((this.l.hashCode() + ((this.k.hashCode() + ((this.j.hashCode() + ((this.i.hashCode() + ((this.h.hashCode() + ((this.g.hashCode() + ((this.f.hashCode() + ((this.e.hashCode() + ((this.d.hashCode() + ((iHashCode + (py8Var == null ? 0 : py8Var.hashCode())) * 29791)) * 961)) * 29791)) * 31)) * 31)) * 31)) * 31)) * 31)) * 961)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "ImageRequest(context=" + this.a + ", data=" + this.b + ", target=" + this.c + ", listener=null, memoryCacheKey=null, memoryCacheKeyExtras=" + this.d + ", diskCacheKey=null, fileSystem=" + this.e + ", fetcherFactory=null, decoderFactory=null, interceptorCoroutineContext=" + this.f + ", fetcherCoroutineContext=" + this.g + ", decoderCoroutineContext=" + this.h + ", memoryCachePolicy=" + this.i + ", diskCachePolicy=" + this.j + ", networkCachePolicy=" + this.k + ", placeholderMemoryCacheKey=null, placeholderFactory=" + this.l + ", errorFactory=" + this.m + ", fallbackFactory=" + this.n + ", sizeResolver=" + this.o + ", scale=" + this.p + ", precision=" + this.q + ", extras=" + this.r + ", defined=" + this.s + ", defaults=" + this.t + ")";
    }
}
