package defpackage;

import android.content.Context;
import android.media.metrics.LogSessionId;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class zv1 {
    public final Context a;
    public final yf1 b;
    public final td9 c;
    public final yw d;
    public final zh0 e;
    public final cr9 f;
    public final x61 g;
    public final fm3 h;
    public final int i;
    public final tc7 j;
    public final w30 k;
    public final dx8 l;
    public final qi0 m;
    public final zw8 n;
    public final LogSessionId o;
    public final boolean p;
    public final sr5 q;
    public final String r;
    public final jm2 s = new jm2();
    public final or1 t = new or1((Object) this, (byte) 3);
    public ce9 u;

    public zv1(Context context, yf1 yf1Var, td9 td9Var, yw ywVar, zh0 zh0Var, cr9 cr9Var, x61 x61Var, fm3 fm3Var, int i, tc7 tc7Var, w30 w30Var, dx8 dx8Var, qi0 qi0Var, zw8 zw8Var, LogSessionId logSessionId, boolean z, sr5 sr5Var, String str) {
        this.a = context;
        this.b = yf1Var;
        this.c = td9Var;
        this.d = ywVar;
        this.e = zh0Var;
        this.f = cr9Var;
        this.g = x61Var;
        this.h = fm3Var;
        this.i = i;
        this.j = tc7Var;
        this.k = w30Var;
        this.l = dx8Var;
        this.m = qi0Var;
        this.n = zw8Var;
        this.o = logSessionId;
        this.q = sr5Var;
        this.r = str;
        this.p = z;
    }

    public final void a() {
        ce9 ce9Var = this.u;
        if (ce9Var != null) {
            synchronized (ce9Var.t) {
                try {
                    if (ce9Var.D) {
                        return;
                    }
                    ce9Var.d();
                    ce9Var.j.d(null, 4, 1, 0).b();
                    ce9Var.g.getClass();
                    ce9Var.p.b();
                    ce9Var.p.d();
                    RuntimeException runtimeException = ce9Var.A;
                    if (runtimeException != null) {
                        throw runtimeException;
                    }
                } finally {
                }
            }
        }
    }

    public final int b(bz bzVar) {
        int i;
        ce9 ce9Var = this.u;
        if (ce9Var == null) {
            return 0;
        }
        synchronized (ce9Var.r) {
            try {
                i = ce9Var.B;
                if (i == 2) {
                    bzVar.a = ce9Var.C;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return i;
    }
}
