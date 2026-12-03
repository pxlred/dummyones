package defpackage;

import android.os.Build;
import android.os.SystemClock;
import android.util.Log;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class nk0 {
    public static final long F;
    public static final long G;
    public static final /* synthetic */ int H = 0;
    public nu0 A;
    public Map B;
    public yi8 C;
    public yi8 D;
    public yi8 E;
    public final oo0 a;
    public final jo0 b;
    public final im1 c;
    public final x89 d;
    public final hp8 e;
    public final hx8 f;
    public final jm0 g;
    public final dm0 h;
    public final mm0 i;
    public final wk0 j;
    public final sn8 k;
    public final mr0 l;
    public final bt8 m;
    public final hu0 n;
    public final r81 o;
    public final g63 p;
    public final bk0 q;
    public final Object r;
    public boolean s;
    public k75 t;
    public gr0 u;
    public ao0 v;
    public ua9 w;
    public yi8 x;
    public final ed1 y;
    public uv9 z;

    static {
        ww1 ww1Var = ta2.Y;
        xa2 xa2Var = xa2.MILLISECONDS;
        F = o32.b0(700, xa2Var);
        G = o32.b0(200, xa2Var);
    }

    public nk0(oo0 oo0Var, jo0 jo0Var, im1 im1Var, x89 x89Var, hp8 hp8Var, hx8 hx8Var, jm0 jm0Var, dm0 dm0Var, mm0 mm0Var, wk0 wk0Var, tg1 tg1Var, sn8 sn8Var, mr0 mr0Var, bt8 bt8Var, hu0 hu0Var, r81 r81Var, g63 g63Var, bk0 bk0Var) {
        im1Var.getClass();
        x89Var.getClass();
        hp8Var.getClass();
        hx8Var.getClass();
        jm0Var.getClass();
        dm0Var.getClass();
        mm0Var.getClass();
        wk0Var.getClass();
        tg1Var.getClass();
        mr0Var.getClass();
        hu0Var.getClass();
        this.a = oo0Var;
        this.b = jo0Var;
        this.c = im1Var;
        this.d = x89Var;
        this.e = hp8Var;
        this.f = hx8Var;
        this.g = jm0Var;
        this.h = dm0Var;
        this.i = mm0Var;
        this.j = wk0Var;
        this.k = sn8Var;
        this.l = mr0Var;
        this.m = bt8Var;
        this.n = hu0Var;
        this.o = r81Var;
        this.p = g63Var;
        this.q = bk0Var;
        this.r = new Object();
        this.s = true;
        this.t = tn0.Q;
        this.u = new er0(jo0Var.a);
        this.y = new ed1();
        ek1 ek1Var = null;
        this.D = rr5.Y(im1Var, null, null, new lk0(this, ek1Var, (byte) 0), 3);
        this.E = rr5.Y(im1Var, null, null, new lk0(this, ek1Var, (byte) 1), 3);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(fk1 fk1Var) {
        mk0 mk0Var;
        if (fk1Var instanceof mk0) {
            mk0Var = (mk0) fk1Var;
            int i = mk0Var.j0;
            if ((i & Integer.MIN_VALUE) != 0) {
                mk0Var.j0 = i - Integer.MIN_VALUE;
            } else {
                mk0Var = new mk0(this, fk1Var);
            }
        }
        Object obj = mk0Var.h0;
        jm1 jm1Var = jm1.X;
        int i2 = mk0Var.j0;
        if (i2 == 0) {
            x32.R(obj);
            Log.d("CXCP", this + "#awaitClosed");
            synchronized (this.r) {
                if (this.t.equals(tn0.L)) {
                    Log.d("CXCP", this + "#awaitClosed: Controller is already closed.");
                    return Boolean.TRUE;
                }
                if (!this.t.equals(tn0.M)) {
                    Log.w("CXCP", this + "#awaitClosed: Controller isn't closing!");
                    return Boolean.FALSE;
                }
                ed1 ed1Var = this.y;
                mk0Var.j0 = 1;
                if (ed1Var.g(mk0Var) == jm1Var) {
                    return jm1Var;
                }
            }
        } else {
            if (i2 != 1) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            x32.R(obj);
        }
        return Boolean.TRUE;
    }

    public final void b(nu0 nu0Var, uv9 uv9Var) {
        ek1 ek1Var;
        mm0 mm0Var = this.i;
        oo0 oo0Var = this.a;
        mm0Var.getClass();
        synchronized (mm0Var.b) {
            mm0Var.e.remove(oo0Var);
            ek1Var = null;
            if (mm0Var.e.isEmpty() && mm0Var.d.isEmpty()) {
                rr5.Y(mm0Var.a.a, null, null, new hr((Object) mm0Var, ek1Var, (byte) 2), 3);
            }
        }
        yi8 yi8VarY = rr5.Y(this.c, null, null, new c7((Object) nu0Var, (Object) uv9Var, ek1Var, (byte) 6), 3);
        if (this.t.equals(tn0.M)) {
            yi8VarY.n0(new jk0(this, (byte) 1));
        }
    }

    public final boolean c() {
        return this.t.equals(tn0.M) || this.t.equals(tn0.L);
    }

    public final void d(gr0 gr0Var) {
        synchronized (this.r) {
            try {
                if (c()) {
                    return;
                }
                if ((gr0Var instanceof cr0) || (gr0Var instanceof er0)) {
                    this.u = gr0Var;
                } else if (gr0Var instanceof dr0) {
                    this.f.getClass();
                    this.w = new ua9(SystemClock.elapsedRealtimeNanos());
                }
                g();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void e() {
        if (c()) {
            Log.i("CXCP", "Ignoring start(): " + this + " is already closed");
            return;
        }
        k75 k75Var = this.t;
        tn0 tn0Var = tn0.P;
        if (k75Var.equals(tn0Var)) {
            Log.w("CXCP", "Ignoring start(): " + this + " is already started");
            return;
        }
        mm0 mm0Var = this.i;
        oo0 oo0Var = this.a;
        mm0Var.getClass();
        synchronized (mm0Var.b) {
            mm0Var.e.add(oo0Var);
        }
        ek1 ek1Var = null;
        this.v = null;
        String str = this.b.a;
        Set setZ0 = kz7.z0(new vo0(str));
        dm0 dm0Var = this.h;
        List listS1 = i81.s1(kz7.n0(setZ0, new vo0(str)));
        g63 g63Var = this.p;
        jk0 jk0Var = new jk0(this, (byte) 0);
        dm0Var.getClass();
        str.getClass();
        uv9 uv9Var = new uv9(str, g63Var, dm0Var.e);
        if (((hg0) dm0Var.f.e).b(new sf7(uv9Var, listS1, g63Var, jk0Var)) instanceof hw0) {
            Log.e("CXCP", "Camera open request failed for " + vo0.b(str) + "!");
            g63Var.a(new k63(12, false));
            uv9Var = null;
        }
        if (uv9Var == null) {
            Log.e("CXCP", "Failed to start " + this + ": Open request submission failed");
            return;
        }
        if (this.z != null) {
            qi0.p("Check failed.");
            return;
        }
        if (this.A != null) {
            qi0.p("Check failed.");
            return;
        }
        this.z = uv9Var;
        nu0 nu0Var = new nu0(this.p, this.n, this.o, this.l, this.f, this.b.n, null, this.k, this.e, this.d, this.c);
        this.A = nu0Var;
        Map map = this.B;
        if (map != null) {
            nu0Var.j(map);
        }
        this.t = tn0Var;
        Log.d("CXCP", "Started " + this);
        yi8 yi8Var = this.C;
        if (yi8Var != null) {
            yi8Var.j(null);
        }
        this.C = rr5.Y(this.c, null, null, new lk0(this, ek1Var, (byte) 2), 3);
    }

    public final void f() {
        if (c()) {
            Log.w("CXCP", "Ignoring stop(): " + this + " is already closed");
            return;
        }
        k75 k75Var = this.t;
        tn0 tn0Var = tn0.R;
        if (k75Var.equals(tn0Var) || this.t.equals(tn0.Q)) {
            Log.w("CXCP", "Ignoring stop(): " + this + " already stopping or stopped");
            return;
        }
        uv9 uv9Var = this.z;
        nu0 nu0Var = this.A;
        this.z = null;
        this.A = null;
        this.t = tn0Var;
        Log.d("CXCP", "Stopping " + this);
        b(nu0Var, uv9Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0028  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g() {
        long jB0;
        this.f.getClass();
        long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
        k75 k75Var = this.t;
        ao0 ao0Var = this.v;
        gr0 gr0Var = this.u;
        ua9 ua9Var = this.w;
        gr0Var.getClass();
        boolean z = true;
        boolean z2 = (gr0Var instanceof cr0) && (ao0Var == null || ao0Var.a != 3);
        if (ua9Var == null) {
            z = false;
        } else {
            long j = ua9Var.a;
            ww1 ww1Var = ta2.Y;
            if (ta2.c(o32.c0(jElapsedRealtimeNanos - j, xa2.NANOSECONDS), G) > 0) {
            }
        }
        if (k75Var.equals(tn0.N)) {
            if (!z2 && !z) {
                int i = Build.VERSION.SDK_INT;
                if (29 > i || i >= 33) {
                    return;
                } else {
                    Log.d("CXCP", "Quirk for multi-resume activated: Kicking off restart.");
                }
            }
        } else {
            if (!k75Var.equals(tn0.O) || !z2) {
                return;
            }
            if (ao0Var != null && ao0Var.a == 9) {
                return;
            }
            if (ao0Var != null && ao0Var.a == 8) {
                return;
            }
        }
        if (this.b.n.f) {
            jB0 = F;
        } else {
            ww1 ww1Var2 = ta2.Y;
            jB0 = o32.b0(0, xa2.MILLISECONDS);
        }
        long j2 = jB0;
        yi8 yi8Var = this.x;
        ek1 ek1Var = null;
        if (yi8Var != null) {
            yi8Var.j(null);
        }
        this.x = rr5.Y(this.c, null, null, new se(j2, (Object) this, ek1Var, (byte) 2), 3);
    }

    public final String toString() {
        return "Camera2CameraController(" + this.a + ")";
    }
}
