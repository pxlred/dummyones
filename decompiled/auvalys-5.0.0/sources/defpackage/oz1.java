package defpackage;

import android.util.Log;
import android.util.Size;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class oz1 {
    public static final boolean k;
    public static final AtomicInteger l;
    public static final AtomicInteger m;
    public final Object a = new Object();
    public int b = 0;
    public boolean c = false;
    public qj0 d;
    public final tj0 e;
    public qj0 f;
    public final tj0 g;
    public final Size h;
    public final int i;
    public Class j;

    static {
        new Size(0, 0);
        k = o32.P(3, "DeferrableSurface");
        l = new AtomicInteger(0);
        m = new AtomicInteger(0);
    }

    public oz1(int i, Size size) {
        final byte b = 0;
        this.h = size;
        this.i = i;
        tj0 tj0VarT = sg0.T(new rj0(this) { // from class: mz1
            public final /* synthetic */ oz1 Y;

            {
                this.Y = this;
            }

            @Override // defpackage.rj0
            public final Object o(qj0 qj0Var) {
                byte b2 = b;
                oz1 oz1Var = this.Y;
                switch (b2) {
                    case 0:
                        synchronized (oz1Var.a) {
                            oz1Var.d = qj0Var;
                        }
                        return "DeferrableSurface-termination(" + oz1Var + ")";
                    default:
                        synchronized (oz1Var.a) {
                            oz1Var.f = qj0Var;
                        }
                        return "DeferrableSurface-close(" + oz1Var + ")";
                }
            }
        });
        this.e = tj0VarT;
        final byte b2 = 1;
        this.g = sg0.T(new rj0(this) { // from class: mz1
            public final /* synthetic */ oz1 Y;

            {
                this.Y = this;
            }

            @Override // defpackage.rj0
            public final Object o(qj0 qj0Var) {
                byte b22 = b2;
                oz1 oz1Var = this.Y;
                switch (b22) {
                    case 0:
                        synchronized (oz1Var.a) {
                            oz1Var.d = qj0Var;
                        }
                        return "DeferrableSurface-termination(" + oz1Var + ")";
                    default:
                        synchronized (oz1Var.a) {
                            oz1Var.f = qj0Var;
                        }
                        return "DeferrableSurface-close(" + oz1Var + ")";
                }
            }
        });
        if (o32.P(3, "DeferrableSurface")) {
            e(m.incrementAndGet(), l.get(), "Surface created");
            tj0VarT.Y.a(new fb((Object) this, (Object) Log.getStackTraceString(new Exception()), (byte) 25), a32.a());
        }
    }

    public void a() {
        qj0 qj0Var;
        synchronized (this.a) {
            try {
                if (this.c) {
                    qj0Var = null;
                } else {
                    this.c = true;
                    this.f.a(null);
                    if (this.b == 0) {
                        qj0Var = this.d;
                        this.d = null;
                    } else {
                        qj0Var = null;
                    }
                    if (o32.P(3, "DeferrableSurface")) {
                        o32.z("DeferrableSurface", "surface closed,  useCount=" + this.b + " closed=true " + this);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (qj0Var != null) {
            qj0Var.a(null);
        }
    }

    public final void b() {
        qj0 qj0Var;
        synchronized (this.a) {
            try {
                int i = this.b;
                if (i == 0) {
                    throw new IllegalStateException("Decrementing use count occurs more times than incrementing");
                }
                int i2 = i - 1;
                this.b = i2;
                if (i2 == 0 && this.c) {
                    qj0Var = this.d;
                    this.d = null;
                } else {
                    qj0Var = null;
                }
                if (o32.P(3, "DeferrableSurface")) {
                    o32.z("DeferrableSurface", "use count-1,  useCount=" + this.b + " closed=" + this.c + " " + this);
                    if (this.b == 0) {
                        e(m.get(), l.decrementAndGet(), "Surface no longer in use");
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (qj0Var != null) {
            qj0Var.a(null);
        }
    }

    public final tk4 c() {
        synchronized (this.a) {
            try {
                if (this.c) {
                    return new sl3(new nz1("DeferrableSurface already closed.", this), (byte) 1);
                }
                return f();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void d() {
        synchronized (this.a) {
            try {
                int i = this.b;
                if (i == 0 && this.c) {
                    throw new nz1("Cannot begin use on a closed surface.", this);
                }
                this.b = i + 1;
                if (o32.P(3, "DeferrableSurface")) {
                    if (this.b == 1) {
                        e(m.get(), l.incrementAndGet(), "New surface in use");
                    }
                    o32.z("DeferrableSurface", "use count+1, useCount=" + this.b + " " + this);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void e(int i, int i2, String str) {
        if (!k && o32.P(3, "DeferrableSurface")) {
            o32.z("DeferrableSurface", "DeferrableSurface usage statistics may be inaccurate since debug logging was not enabled at static initialization time. App restart may be required to enable accurate usage statistics.");
        }
        o32.z("DeferrableSurface", str + "[total_surfaces=" + i + ", used_surfaces=" + i2 + "](" + this + "}");
    }

    public tk4 f() {
        return sl3.Z;
    }
}
