package defpackage;

import android.content.Context;
import android.os.Build;
import android.os.Looper;
import androidx.media3.effect.DefaultVideoFrameProcessor$Factory$Builder;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class xd9 {
    public static final jd7 u;
    public final Context a;
    public String b;
    public String c;
    public td9 d;
    public final fm3 e;
    public final fm3 f;
    public final fm3 g;
    public final boolean h;
    public long i;
    public int j;
    public mu2 k;
    public yw l;
    public final zh0 m;
    public final cr9 n;
    public x61 o;
    public sr5 p;
    public Looper q;
    public final qi0 r;
    public final zw8 s;
    public final ii t;

    static {
        xt2 xt2Var = fm3.Y;
        Object[] objArr = {0, 90, 180, 270};
        m52.l(4, objArr);
        u = fm3.i(4, objArr);
    }

    public xd9(Context context) {
        Context applicationContext = context.getApplicationContext();
        this.a = applicationContext;
        this.i = zd9.A;
        this.j = -1;
        xt2 xt2Var = fm3.Y;
        jd7 jd7Var = jd7.i0;
        this.e = jd7Var;
        this.f = jd7Var;
        this.m = new zh0((byte) 27);
        this.n = new DefaultVideoFrameProcessor$Factory$Builder().build();
        this.o = new uv1(new uv1(applicationContext));
        this.p = new dx1();
        Looper looperT = ao9.t();
        this.q = looperT;
        this.r = qi0.Z;
        this.s = zw8.a;
        this.k = new mu2(looperT);
        if (Build.VERSION.SDK_INT >= 35) {
            this.h = true;
            this.t = new ii(context, (short) 0);
        }
        this.g = u;
    }

    public final zd9 a() {
        n86 n86VarA;
        td9 td9Var = this.d;
        if (td9Var == null) {
            n86VarA = new n86((byte) 2);
            n86VarA.b = -1;
        } else {
            n86VarA = td9Var.a();
        }
        String str = this.b;
        if (str != null) {
            n86VarA.r(str);
        }
        String str2 = this.c;
        if (str2 != null) {
            n86VarA.s(str2);
        }
        td9 td9VarB = n86VarA.b();
        this.d = td9VarB;
        String str3 = td9VarB.b;
        if (str3 != null) {
            w02.M(this.p.c(tj5.f(str3)).contains(str3), "Unsupported sample MIME type %s", str3);
        }
        String str4 = this.d.c;
        if (str4 != null) {
            w02.M(this.p.c(tj5.f(str4)).contains(str4), "Unsupported sample MIME type %s", str4);
        }
        return new zd9(this.a, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.p, this.q, this.r, this.s, this.t);
    }

    public xd9(zd9 zd9Var) {
        this.a = zd9Var.a;
        td9 td9Var = zd9Var.b;
        this.b = td9Var.b;
        this.c = td9Var.c;
        this.d = td9Var;
        this.e = zd9Var.c;
        this.f = zd9Var.d;
        this.g = zd9Var.e;
        this.h = zd9Var.f;
        this.i = zd9Var.g;
        this.j = zd9Var.h;
        this.k = zd9Var.i;
        this.l = zd9Var.j;
        this.m = zd9Var.k;
        this.n = zd9Var.l;
        this.o = zd9Var.m;
        this.p = zd9Var.n;
        this.q = zd9Var.o;
        this.r = zd9Var.p;
        this.s = zd9Var.q;
        this.t = zd9Var.t;
        int i = zd9.B;
    }
}
