package defpackage;

import android.os.Looper;
import android.util.Log;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class sq0 {
    public final pq0 a;
    public final Object b;
    public final cj4 c;
    public final bq5 d;
    public qo0 e;
    public qo0 f;
    public dp0 g;
    public f30 h;
    public boolean i;
    public final LinkedHashMap j;

    public sq0(pq0 pq0Var) {
        pq0Var.getClass();
        this.a = pq0Var;
        this.b = new Object();
        this.c = new cj4((byte) 3);
        this.d = new bq5();
        dp0 dp0Var = dp0.X;
        this.g = dp0Var;
        this.j = new LinkedHashMap();
        c(dp0Var, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00f1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(qo0 qo0Var, p63 p63Var) {
        rq0 rq0Var;
        dp0 dp0Var;
        l63 l63Var = l63.c;
        l63 l63Var2 = l63.b;
        qo0 qo0Var2 = this.e;
        if (qo0Var != qo0Var2) {
            if (o32.P(3, "CXCP")) {
                Log.d("CXCP", "Ignored stale transition " + p63Var + " for " + qo0Var);
                return;
            }
            return;
        }
        boolean z = (qo0Var2 == null || qo0Var2 == this.f) ? false : true;
        dp0 dp0Var2 = this.g;
        f30 f30Var = this.h;
        dp0Var2.getClass();
        p63Var.getClass();
        dp0 dp0Var3 = dp0.Y;
        dp0 dp0Var4 = dp0.i0;
        dp0 dp0Var5 = dp0.h0;
        if (!z && (p63Var instanceof k63) && ((k63) p63Var).b == 13) {
            rq0Var = new rq0(dp0Var2, f30Var);
        } else {
            int iOrdinal = dp0Var2.ordinal();
            if (iOrdinal != 2) {
                n63 n63Var = n63.b;
                m63 m63Var = m63.b;
                if (iOrdinal != 3) {
                    if (iOrdinal != 4) {
                        if (iOrdinal != 5) {
                            if (iOrdinal == 6) {
                                rq0Var = (p63Var.equals(n63Var) || p63Var.equals(m63Var)) ? ah.C(p63Var, z, f30Var) : p63Var instanceof k63 ? ah.N((k63) p63Var) : null;
                            }
                        } else if (p63Var.equals(l63Var2)) {
                            rq0Var = new rq0(dp0Var4, null);
                        } else if (p63Var instanceof k63) {
                            rq0Var = ah.N((k63) p63Var);
                        } else if (p63Var.equals(n63Var) || p63Var.equals(m63Var)) {
                            rq0Var = ah.C(p63Var, z, f30Var);
                        }
                    } else if (p63Var.equals(m63Var)) {
                        rq0Var = ah.C(p63Var, z, f30Var);
                    } else if (p63Var.equals(l63Var)) {
                        rq0Var = new rq0(dp0Var5, null);
                    } else if (p63Var instanceof k63) {
                        if (z) {
                            k63 k63Var = (k63) p63Var;
                            rq0Var = k63Var.c ? ah.N(k63Var) : new rq0(dp0.Z, ah.P(((k63) p63Var).b));
                        }
                    }
                } else if (p63Var.equals(l63Var)) {
                    rq0Var = new rq0(dp0Var5, null);
                } else if (p63Var.equals(l63Var2)) {
                    rq0Var = new rq0(dp0Var4, null);
                } else if (p63Var instanceof k63) {
                    rq0Var = new rq0(dp0Var3, ah.N((k63) p63Var).b);
                } else if (p63Var.equals(n63Var) || p63Var.equals(m63Var)) {
                    rq0Var = ah.C(p63Var, z, f30Var);
                }
            } else if (p63Var.equals(l63Var)) {
                rq0Var = new rq0(dp0Var5, null);
            } else if (p63Var.equals(l63Var2)) {
                rq0Var = new rq0(dp0Var4, null);
            }
        }
        if (rq0Var == null) {
            if (o32.P(5, "CXCP")) {
                Log.w("CXCP", "Impermissible state transition: current camera internal state: " + this.g + ", received graph state: " + p63Var);
                return;
            }
            return;
        }
        dp0 dp0Var6 = rq0Var.a;
        if (dp0Var6 == dp0Var4 && ((dp0Var = this.g) == dp0.X || dp0Var == dp0Var3)) {
            c(dp0Var5, null);
        }
        this.g = dp0Var6;
        this.h = rq0Var.b;
        if (o32.P(3, "CXCP")) {
            Log.d("CXCP", "Updated current camera internal state: " + this.g + " to " + rq0Var);
        }
        c(this.g, this.h);
    }

    public final void b(qo0 qo0Var, p63 p63Var) {
        p63Var.getClass();
        synchronized (this.b) {
            if (this.i) {
                if (o32.P(5, "CXCP")) {
                    Log.w("CXCP", "Ignoring graph state update " + p63Var + " on removed camera.");
                }
                return;
            }
            if (o32.P(3, "CXCP")) {
                Log.d("CXCP", qo0Var + " state updated to " + p63Var);
            }
            a(qo0Var, p63Var);
            if (qo0Var.equals(this.e)) {
                this.a.a(p63Var);
            }
            if (p63Var.equals(m63.b) && qo0Var.equals(this.f)) {
                if (o32.P(3, "CXCP")) {
                    Log.d("CXCP", "Graph " + qo0Var + " is stopped and closed, clearing references.");
                }
                if (tt3.o0(this.e, qo0Var)) {
                    this.e = null;
                }
                this.f = null;
            }
        }
    }

    public final void c(dp0 dp0Var, f30 f30Var) {
        List listS1;
        int i = 2;
        ((bq5) this.c.X).g(new o4(dp0Var, (byte) 2));
        dp0Var.getClass();
        int iOrdinal = dp0Var.ordinal();
        if (iOrdinal == 2) {
            i = 5;
        } else if (iOrdinal == 3) {
            i = 1;
        } else if (iOrdinal == 4) {
            i = 4;
        } else if (iOrdinal != 5) {
            if (iOrdinal != 6) {
                w57.g("Unexpected CameraInternal state: ", dp0Var);
                return;
            }
            i = 3;
        }
        e30 e30Var = new e30(i, f30Var);
        bq5 bq5Var = this.d;
        bq5Var.getClass();
        if (tt3.o0(Looper.myLooper(), Looper.getMainLooper())) {
            bq5Var.i(e30Var);
        } else {
            bq5Var.g(e30Var);
        }
        synchronized (this.b) {
            listS1 = i81.s1(this.j.entrySet());
        }
        Iterator it = listS1.iterator();
        while (it.hasNext()) {
            ((Executor) ((Map.Entry) it.next()).getValue()).execute(new fb(r7.getKey(), (Object) e30Var, (byte) 16));
        }
    }
}
