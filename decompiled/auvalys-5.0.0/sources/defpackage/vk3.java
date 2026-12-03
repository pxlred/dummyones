package defpackage;

import android.content.Context;
import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class vk3 {
    public final Context a;
    public wk3 b;
    public Object c;
    public py8 d;
    public final Map e;
    public zl1 f;
    public zl1 g;
    public zl1 h;
    public ri0 i;
    public ri0 j;
    public ri0 k;
    public n68 l;
    public zo7 m;
    public nt6 n;
    public Object o;

    public vk3(yk3 yk3Var, Context context) {
        this.a = context;
        this.b = yk3Var.t;
        this.c = yk3Var.b;
        this.d = yk3Var.c;
        this.e = yk3Var.d;
        xk3 xk3Var = yk3Var.s;
        this.f = xk3Var.a;
        this.g = xk3Var.b;
        this.h = xk3Var.c;
        this.i = xk3Var.d;
        this.j = xk3Var.e;
        this.k = xk3Var.f;
        this.l = xk3Var.g;
        this.m = xk3Var.h;
        this.n = xk3Var.i;
        this.o = yk3Var.r;
    }

    public final yk3 a() {
        in2 in2Var;
        Object obj = this.c;
        if (obj == null) {
            obj = cx5.a;
        }
        Object obj2 = obj;
        py8 py8Var = this.d;
        Boolean bool = Boolean.FALSE;
        Map mapR = this.e;
        if (tt3.o0(mapR, bool)) {
            mapR.getClass();
            mapR = s55.R(eh9.T(mapR));
        } else if (mapR == null) {
            throw new AssertionError();
        }
        Map map = mapR;
        map.getClass();
        wk3 wk3Var = this.b;
        ap2 ap2Var = wk3Var.a;
        ri0 ri0Var = this.i;
        if (ri0Var == null) {
            ri0Var = wk3Var.e;
        }
        ri0 ri0Var2 = ri0Var;
        ri0 ri0Var3 = this.j;
        if (ri0Var3 == null) {
            ri0Var3 = wk3Var.f;
        }
        ri0 ri0Var4 = ri0Var3;
        ri0 ri0Var5 = this.k;
        if (ri0Var5 == null) {
            ri0Var5 = wk3Var.g;
        }
        ri0 ri0Var6 = ri0Var5;
        zl1 zl1Var = this.f;
        if (zl1Var == null) {
            zl1Var = wk3Var.b;
        }
        zl1 zl1Var2 = zl1Var;
        zl1 zl1Var3 = this.g;
        if (zl1Var3 == null) {
            zl1Var3 = wk3Var.c;
        }
        zl1 zl1Var4 = zl1Var3;
        zl1 zl1Var5 = this.h;
        if (zl1Var5 == null) {
            zl1Var5 = wk3Var.d;
        }
        zl1 zl1Var6 = zl1Var5;
        jk jkVar = jk.r0;
        n68 n68Var = this.l;
        if (n68Var == null) {
            n68Var = wk3Var.k;
        }
        n68 n68Var2 = n68Var;
        zo7 zo7Var = this.m;
        if (zo7Var == null) {
            zo7Var = wk3Var.l;
        }
        zo7 zo7Var2 = zo7Var;
        nt6 nt6Var = this.n;
        if (nt6Var == null) {
            nt6Var = wk3Var.m;
        }
        nt6 nt6Var2 = nt6Var;
        Object obj3 = this.o;
        if (obj3 instanceof hn2) {
            in2Var = new in2(s55.R(((hn2) obj3).a));
        } else {
            if (!(obj3 instanceof in2)) {
                throw new AssertionError();
            }
            in2Var = (in2) obj3;
        }
        return new yk3(this.a, obj2, py8Var, map, ap2Var, zl1Var2, zl1Var4, zl1Var6, ri0Var2, ri0Var4, ri0Var6, jkVar, jkVar, jkVar, n68Var2, zo7Var2, nt6Var2, in2Var, new xk3(this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n), this.b);
    }

    public final hn2 b() {
        Object obj = this.o;
        if (obj instanceof hn2) {
            return (hn2) obj;
        }
        if (!(obj instanceof in2)) {
            throw new AssertionError();
        }
        hn2 hn2Var = new hn2((in2) obj);
        this.o = hn2Var;
        return hn2Var;
    }

    public final void c(int i) {
        t22.a(i);
        t22 t22Var = new t22(i);
        t22.a(i);
        this.l = new u77(new e68(t22Var, new t22(i)));
    }

    public vk3(Context context) {
        this.a = context;
        this.b = wk3.o;
        this.c = null;
        this.d = null;
        this.e = he2.X;
        this.f = null;
        this.g = null;
        this.h = null;
        this.i = null;
        this.j = null;
        this.k = null;
        this.l = null;
        this.m = null;
        this.n = null;
        this.o = in2.b;
    }
}
