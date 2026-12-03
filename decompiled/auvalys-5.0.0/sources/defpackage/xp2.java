package defpackage;

import android.content.Context;
import android.opengl.EGL14;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLExt;
import android.opengl.EGLSurface;
import java.util.ArrayList;
import java.util.Objects;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class xp2 implements g43, j43 {
    public EGLSurface B;
    public final Context a;
    public final EGLDisplay d;
    public final EGLContext e;
    public final EGLSurface f;
    public final v81 g;
    public final ar9 h;
    public final Executor i;
    public final dr9 j;
    public final h89 l;
    public final xc2 m;
    public final xc2 n;
    public final i43 o;
    public final boolean p;
    public int q;
    public int r;
    public tx1 s;
    public boolean t;
    public d68 v;
    public r81 w;
    public boolean x;
    public boolean y;
    public ct8 z;
    public final ArrayList b = new ArrayList();
    public final ArrayList c = new ArrayList();
    public e43 u = new ww1();
    public final ConcurrentLinkedQueue k = new ConcurrentLinkedQueue();
    public long A = -9223372036854775807L;

    public xp2(Context context, EGLDisplay eGLDisplay, EGLContext eGLContext, EGLSurface eGLSurface, v81 v81Var, ar9 ar9Var, Executor executor, dr9 dr9Var, i43 i43Var, int i, boolean z) {
        this.a = context;
        this.d = eGLDisplay;
        this.e = eGLContext;
        this.f = eGLSurface;
        this.g = v81Var;
        this.h = ar9Var;
        this.i = executor;
        this.j = dr9Var;
        this.o = i43Var;
        this.p = z;
        this.l = new h89(v81.h(v81Var), i);
        this.m = new xc2(i);
        this.n = new xc2(i);
    }

    @Override // defpackage.g43
    public final void a() throws vq9 {
        this.h.h();
        tx1 tx1Var = this.s;
        if (tx1Var != null) {
            tx1Var.a();
            this.s = null;
        }
        try {
            try {
                this.l.b();
                k75.H(this.d, this.B);
                k75.r();
            } catch (k43 e) {
                throw new vq9(e);
            }
        } finally {
            this.B = null;
        }
    }

    @Override // defpackage.g43
    public final void b() {
        this.h.h();
        if (!this.k.isEmpty()) {
            w02.L(!this.p);
            this.t = true;
        } else {
            r81 r81Var = this.w;
            r81Var.getClass();
            r81Var.F();
            this.t = false;
        }
    }

    @Override // defpackage.g43
    public final void c(eq eqVar) {
        throw new UnsupportedOperationException();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.g43
    public final void d(z33 z33Var, h43 h43Var, final long j) {
        this.h.h();
        long j2 = this.A;
        Object[] objArr = 0;
        Executor executor = this.i;
        if (j2 == -9223372036854775807L) {
            final Object[] objArr2 = objArr == true ? 1 : 0;
            executor.execute(new Runnable(this) { // from class: wp2
                public final /* synthetic */ xp2 Y;

                {
                    this.Y = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b = objArr2;
                    long j3 = j;
                    xp2 xp2Var = this.Y;
                    switch (b) {
                        case 0:
                            xp2Var.j.e(j3, false);
                            break;
                        default:
                            xp2Var.j.e(j3, true);
                            break;
                    }
                }
            });
        }
        final byte b = 1;
        if (this.o != null) {
            w02.L(this.l.d() > 0);
            j(z33Var, h43Var, j, j * 1000);
            return;
        }
        if (this.p) {
            j(z33Var, h43Var, j, j * 1000);
        } else {
            ga9 ga9Var = new ga9(h43Var, j);
            ConcurrentLinkedQueue concurrentLinkedQueue = this.k;
            concurrentLinkedQueue.add(ga9Var);
            long j3 = this.A;
            if (j3 != -9223372036854775807L) {
                if (j == j3) {
                    this.A = -9223372036854775807L;
                    executor.execute(new Runnable(this) { // from class: wp2
                        public final /* synthetic */ xp2 Y;

                        {
                            this.Y = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b2 = b;
                            long j32 = j;
                            xp2 xp2Var = this.Y;
                            switch (b2) {
                                case 0:
                                    xp2Var.j.e(j32, false);
                                    break;
                                default:
                                    xp2Var.j.e(j32, true);
                                    break;
                            }
                        }
                    });
                    j(z33Var, h43Var, j, System.nanoTime());
                    concurrentLinkedQueue.clear();
                } else {
                    this.u.l(h43Var);
                }
            }
        }
        this.u.j();
    }

    @Override // defpackage.g43
    public final void e(h43 h43Var) {
        throw new UnsupportedOperationException();
    }

    @Override // defpackage.j43
    public final void f(long j) {
        this.h.f(new vy1((byte) 2, j, this), true);
    }

    @Override // defpackage.g43
    public final void flush() {
        this.h.h();
        this.k.clear();
        int i = 0;
        this.t = false;
        tx1 tx1Var = this.s;
        if (tx1Var != null) {
            tx1Var.flush();
        }
        this.u.y();
        i43 i43Var = this.o;
        if (i43Var != null) {
            return;
        }
        while (true) {
            if (i >= (i43Var == null ? 1 : this.l.d())) {
                return;
            }
            this.u.j();
            i++;
        }
    }

    @Override // defpackage.g43
    public final void g(Executor executor, bz1 bz1Var) {
        throw new UnsupportedOperationException();
    }

    @Override // defpackage.g43
    public final void h(e43 e43Var) {
        this.h.h();
        this.u = e43Var;
        int i = 0;
        while (true) {
            if (i >= (this.o == null ? 1 : this.l.d())) {
                return;
            }
            e43Var.j();
            i++;
        }
    }

    public final boolean i(z33 z33Var, int i, int i2) throws vq9 {
        boolean z = (this.q == i && this.r == i2 && this.v != null) ? false : true;
        ArrayList arrayList = this.b;
        if (z) {
            this.q = i;
            this.r = i2;
            d68 d68VarQ0 = mj7.q0(i, i2, arrayList);
            if (!Objects.equals(this.v, d68VarQ0)) {
                this.v = d68VarQ0;
                this.i.execute(new vp2(this, d68VarQ0, (byte) 3));
            }
        }
        this.v.getClass();
        ct8 ct8Var = this.z;
        tx1 tx1Var = null;
        i43 i43Var = this.o;
        if (ct8Var == null && i43Var == null) {
            w02.L(this.B == null);
            tx1 tx1Var2 = this.s;
            if (tx1Var2 != null) {
                tx1Var2.a();
                this.s = null;
            }
            r55.p0("FinalShaderWrapper", "Output surface and size not set, dropping frame.");
            return false;
        }
        int i3 = ct8Var == null ? this.v.a : ct8Var.b;
        int i4 = ct8Var == null ? this.v.b : ct8Var.c;
        v81 v81Var = this.g;
        if (ct8Var != null && this.B == null) {
            this.B = z33Var.x(this.d, ct8Var.a, v81Var.c, ct8Var.e);
        }
        if (i43Var != null) {
            this.l.c(z33Var, i3, i4);
        }
        tx1 tx1Var3 = this.s;
        if (tx1Var3 == null || !(this.y || z || this.x)) {
            tx1Var = tx1Var3;
        } else {
            tx1Var3.a();
            this.s = null;
        }
        if (tx1Var == null) {
            ct8 ct8Var2 = this.z;
            int i5 = ct8Var2 == null ? 0 : ct8Var2.d;
            cm3 cm3Var = new cm3(4);
            cm3Var.d(arrayList);
            if (i5 != 0) {
                float f = i5 % 360.0f;
                if (f < 0.0f) {
                    f += 360.0f;
                }
                cm3Var.c(new ap7(f));
            }
            cm3Var.c(av6.f(i3, i4, 0));
            tx1 tx1VarK = tx1.k(this.a, cm3Var.f(), this.c, v81Var, 0);
            d68 d68VarQ02 = mj7.q0(this.q, this.r, tx1VarK.i);
            ct8 ct8Var3 = this.z;
            if (ct8Var3 != null) {
                w02.L(d68VarQ02.a == ct8Var3.b);
                w02.L(d68VarQ02.b == ct8Var3.c);
            }
            this.s = tx1VarK;
            this.y = false;
            this.x = false;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0024  */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v7, types: [h43] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void j(z33 z33Var, h43 h43Var, long j, long j2) {
        h43 h43Var2;
        xp2 xp2Var;
        long j3;
        xp2 xp2Var2;
        try {
        } catch (k43 e) {
            e = e;
        } catch (vq9 e2) {
            e = e2;
        }
        if (j2 != -2) {
            try {
            } catch (k43 e3) {
                e = e3;
                xp2Var2 = this;
                this = h43Var;
                j3 = j;
                xp2Var2.i.execute(new um0(xp2Var2, e, j3, (byte) 2));
                xp2Var = xp2Var2;
                h43Var2 = this;
                xp2Var.u.l(h43Var2);
            } catch (vq9 e4) {
                e = e4;
                xp2Var2 = this;
                this = h43Var;
                j3 = j;
                xp2Var2.i.execute(new um0(xp2Var2, e, j3, (byte) 2));
                xp2Var = xp2Var2;
                h43Var2 = this;
                xp2Var.u.l(h43Var2);
            }
            if (i(z33Var, h43Var.c, h43Var.d)) {
                long j4 = this.A;
                if ((j4 != -9223372036854775807L) && j != j4) {
                    xp2Var2 = this;
                    this = h43Var;
                    j3 = j;
                    xp2Var2.u.l(this);
                    if (j2 != -2) {
                        return;
                    }
                    r81 r81Var = xp2Var2.w;
                    r81Var.getClass();
                    try {
                        ye7 ye7Var = (ye7) r81Var.h0;
                        if (ye7Var == null) {
                            return;
                        }
                        ye7Var.k(j3);
                        return;
                    } catch (k43 e5) {
                        e = e5;
                    } catch (vq9 e6) {
                        e = e6;
                    }
                } else if (this.z != null) {
                    xp2Var2 = this;
                    j3 = j;
                    try {
                        xp2Var2.k(h43Var, j3, j2);
                        h43Var2 = h43Var;
                        xp2Var = xp2Var2;
                    } catch (k43 | vq9 e7) {
                        e = e7;
                        this = h43Var;
                    }
                } else {
                    xp2 xp2Var3 = this;
                    h43 h43Var3 = h43Var;
                    i43 i43Var = xp2Var3.o;
                    xp2Var = xp2Var3;
                    h43Var2 = h43Var3;
                    if (i43Var != null) {
                        xp2Var3.l(h43Var3, j);
                        xp2Var = xp2Var3;
                        h43Var2 = h43Var3;
                    }
                }
                xp2Var2.i.execute(new um0(xp2Var2, e, j3, (byte) 2));
                xp2Var = xp2Var2;
                h43Var2 = this;
            }
        }
        xp2Var.u.l(h43Var2);
    }

    public final void k(h43 h43Var, long j, long j2) throws k43, vq9 {
        EGLSurface eGLSurface = this.B;
        eGLSurface.getClass();
        ct8 ct8Var = this.z;
        ct8Var.getClass();
        tx1 tx1Var = this.s;
        tx1Var.getClass();
        int i = ct8Var.b;
        int i2 = ct8Var.c;
        EGLDisplay eGLDisplay = this.d;
        k75.K(eGLDisplay, this.e, eGLSurface, i, i2);
        k75.v();
        tx1Var.i(h43Var.a, j);
        if (j2 == -3) {
            w02.L(j != -9223372036854775807L);
            j2 = 1000 * j;
        }
        EGLExt.eglPresentationTimeANDROID(eGLDisplay, eGLSurface, j2);
        EGL14.eglSwapBuffers(eGLDisplay, eGLSurface);
        r81 r81Var = this.w;
        r81Var.getClass();
        ye7 ye7Var = (ye7) r81Var.h0;
        if (ye7Var != null) {
            ye7Var.k(j);
        }
        et1.a();
    }

    public final void l(h43 h43Var, long j) throws vq9 {
        h43 h43VarF = this.l.f();
        this.m.a(j);
        k75.L(h43VarF.b, h43VarF.c, h43VarF.d);
        k75.v();
        tx1 tx1Var = this.s;
        tx1Var.getClass();
        tx1Var.i(h43Var.a, j);
        this.n.a(k75.B());
        i43 i43Var = this.o;
        i43Var.getClass();
        i43Var.a(this, h43VarF, j);
    }
}
