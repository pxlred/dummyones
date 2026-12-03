package defpackage;

import java.util.HashMap;
import java.util.HashSet;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public class ad9 {
    public boolean A;
    public fm3 B;
    public int C;
    public boolean D;
    public boolean E;
    public boolean F;
    public boolean G;
    public HashMap H;
    public HashSet I;
    public int e;
    public int f;
    public int g;
    public int h;
    public fm3 m;
    public fm3 n;
    public fm3 o;
    public int p;
    public fm3 q;
    public fm3 r;
    public int s;
    public int t;
    public int u;
    public fm3 v;
    public zc9 w;
    public boolean x;
    public fm3 y;
    public int z;
    public int a = Integer.MAX_VALUE;
    public int b = Integer.MAX_VALUE;
    public int c = Integer.MAX_VALUE;
    public int d = Integer.MAX_VALUE;
    public int i = Integer.MAX_VALUE;
    public int j = Integer.MAX_VALUE;
    public boolean k = true;
    public boolean l = true;

    public ad9() {
        xt2 xt2Var = fm3.Y;
        jd7 jd7Var = jd7.i0;
        this.m = jd7Var;
        this.n = jd7Var;
        this.o = jd7Var;
        this.p = 0;
        this.q = jd7Var;
        this.r = jd7Var;
        this.s = 0;
        this.t = Integer.MAX_VALUE;
        this.u = Integer.MAX_VALUE;
        this.v = jd7Var;
        this.w = zc9.d;
        this.x = false;
        this.y = jd7Var;
        this.z = 0;
        this.A = true;
        this.B = jd7Var;
        this.C = 0;
        this.D = false;
        this.E = false;
        this.F = false;
        this.G = false;
        this.H = new HashMap();
        this.I = new HashSet();
    }

    public static jd7 e(String[] strArr) {
        cm3 cm3VarJ = fm3.j();
        for (String str : strArr) {
            str.getClass();
            cm3VarJ.c(ao9.M(str));
        }
        return cm3VarJ.f();
    }

    public void a(xc9 xc9Var) {
        this.H.put(xc9Var.a, xc9Var);
    }

    public bd9 b() {
        return new bd9(this);
    }

    public ad9 c() {
        this.H.clear();
        return this;
    }

    public final void d(bd9 bd9Var) {
        this.a = bd9Var.a;
        this.b = bd9Var.b;
        this.c = bd9Var.c;
        this.d = bd9Var.d;
        this.e = bd9Var.e;
        this.f = bd9Var.f;
        this.g = bd9Var.g;
        this.h = bd9Var.h;
        this.i = bd9Var.i;
        this.j = bd9Var.j;
        this.k = bd9Var.k;
        this.l = bd9Var.l;
        this.n = bd9Var.n;
        this.m = bd9Var.m;
        this.o = bd9Var.o;
        this.p = bd9Var.p;
        this.q = bd9Var.q;
        this.s = bd9Var.s;
        this.r = bd9Var.r;
        this.t = bd9Var.t;
        this.u = bd9Var.u;
        this.v = bd9Var.v;
        this.w = bd9Var.w;
        this.x = bd9Var.x;
        this.y = bd9Var.y;
        this.z = bd9Var.A;
        this.A = bd9Var.B;
        this.B = bd9Var.z;
        this.C = bd9Var.C;
        this.D = bd9Var.D;
        this.E = bd9Var.E;
        this.F = bd9Var.F;
        this.G = bd9Var.G;
        this.I = new HashSet(bd9Var.I);
        this.H = new HashMap(bd9Var.H);
    }
}
