package defpackage;

import android.os.Build;
import android.util.Log;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class g63 {
    public final oo0 a;
    public final e63 b;
    public final List c;
    public final sj8 d;

    public g63(x89 x89Var, oo0 oo0Var, jo0 jo0Var, yk4 yk4Var, List list, jm0 jm0Var) {
        x89Var.getClass();
        yk4Var.getClass();
        list.getClass();
        jm0Var.getClass();
        this.a = oo0Var;
        this.c = jo0Var.k;
        Map map = jo0Var.i;
        Map map2 = jo0Var.l;
        ki5 ki5Var = up0.c;
        Object obj = map.get(ki5Var);
        Boolean bool = Boolean.TRUE;
        if (tt3.o0(obj, bool) || tt3.o0(map2.get(ki5Var), bool)) {
            Log.i("CXCP", ki5Var + " is set to true, ignoring GraphState3A parameters.");
        }
        lo0 lo0Var = jo0Var.n;
        jm0Var.b.getClass();
        bz bzVar = lo0Var.b;
        Set set = (Set) jm0.c.get(Build.MANUFACTURER);
        int iMax = Math.max((set == null || !set.contains(Build.DEVICE) || Build.VERSION.SDK_INT >= 34) ? 0 : Math.max(0, 10), bzVar.a);
        wt0 wt0Var = iMax != 0 ? new wt0(iMax) : null;
        e63 e63Var = new e63(oo0Var, map, map2, i81.b1(list, r55.a0(wt0Var)), rt.J0(new Object[]{yk4Var, wt0Var}), x89Var.a, x89Var.e);
        this.b = e63Var;
        if (wt0Var != null) {
            if (wt0Var.Z != null) {
                qi0.p("GraphLoop has already been set!");
                throw null;
            }
            wt0Var.Z = e63Var;
            e63Var.H(false);
            Log.w("CXCP", "Capture processing has been disabled for " + e63Var + " until " + wt0Var.X + " frames have been completed.");
        }
        this.d = k75.k(m63.b);
    }

    public final void a(k63 k63Var) {
        sj8 sj8Var;
        Object value;
        p63 p63Var;
        Log.d("CXCP", this + " onGraphError(" + k63Var + ")");
        do {
            sj8Var = this.d;
            value = sj8Var.getValue();
            p63Var = (p63) value;
        } while (!sj8Var.l(value, ((p63Var instanceof n63) || (p63Var instanceof m63)) ? m63.b : k63Var));
        for (q63 q63Var : this.c) {
            q63Var.getClass();
            q63Var.a.b(q63Var.a(), k63Var);
        }
    }

    public final void b(cd9 cd9Var) {
        Log.d("CXCP", this + " onGraphStarted");
        l63 l63Var = l63.b;
        this.d.m(l63Var);
        this.b.K(cd9Var);
        for (q63 q63Var : this.c) {
            q63Var.a.b(q63Var.a(), l63Var);
        }
    }

    public final void c() {
        Log.d("CXCP", this + " onGraphStopped");
        sj8 sj8Var = this.d;
        m63 m63Var = m63.b;
        sj8Var.m(m63Var);
        this.b.K(null);
        for (q63 q63Var : this.c) {
            q63Var.a.b(q63Var.a(), m63Var);
        }
    }

    public final void d(ef7 ef7Var) {
        e63 e63Var = this.b;
        synchronized (e63Var.m0) {
            try {
                ef7 ef7Var2 = e63Var.p0;
                e63Var.p0 = ef7Var;
                if (ef7Var2 != null || ef7Var != null) {
                    r81 r81Var = e63Var.l0;
                    if (ef7Var != null) {
                        r81Var.O(new u53(ef7Var));
                    } else {
                        r81Var.O(q53.d);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (ef7Var == null) {
            int size = e63Var.i0.size();
            for (int i = 0; i < size; i++) {
                ((a63) e63Var.i0.get(i)).c();
            }
        }
    }

    public final void e(LinkedHashMap linkedHashMap) {
        e63 e63Var = this.b;
        synchronized (e63Var.m0) {
            e63Var.l0.O(new t53(e63Var.q0, linkedHashMap));
        }
    }

    public final String toString() {
        return "GraphProcessor(cameraGraph: " + this.a + ")";
    }
}
