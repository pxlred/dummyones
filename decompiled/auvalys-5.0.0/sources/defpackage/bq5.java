package defpackage;

import android.os.Looper;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public class bq5 {
    public static final Object k = new Object();
    public final Object a;
    public final bn7 b;
    public int c;
    public boolean d;
    public volatile Object e;
    public volatile Object f;
    public int g;
    public boolean h;
    public boolean i;
    public final og j;

    public bq5() {
        this.a = new Object();
        this.b = new bn7();
        this.c = 0;
        Object obj = k;
        this.f = obj;
        this.j = new og(this, (byte) 4);
        this.e = obj;
        this.g = -1;
    }

    public static void a(String str) {
        ts.p().getClass();
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            return;
        }
        qi0.p(u06.n("Cannot invoke ", str, " on a background thread"));
    }

    public final void b(mn4 mn4Var) {
        if (this.h) {
            this.i = true;
            return;
        }
        this.h = true;
        do {
            this.i = false;
            if (mn4Var != null) {
                if (mn4Var.b) {
                    int i = mn4Var.c;
                    int i2 = this.g;
                    if (i < i2) {
                        mn4Var.c = i2;
                        mn4Var.a.a(this.e);
                    }
                }
                mn4Var = null;
            } else {
                bn7 bn7Var = this.b;
                bn7Var.getClass();
                zm7 zm7Var = new zm7(bn7Var);
                bn7Var.Z.put(zm7Var, Boolean.FALSE);
                while (zm7Var.hasNext()) {
                    mn4 mn4Var2 = (mn4) ((Map.Entry) zm7Var.next()).getValue();
                    if (mn4Var2.b) {
                        int i3 = mn4Var2.c;
                        int i4 = this.g;
                        if (i3 < i4) {
                            mn4Var2.c = i4;
                            mn4Var2.a.a(this.e);
                        }
                    }
                    if (this.i) {
                        break;
                    }
                }
            }
        } while (this.i);
        this.h = false;
    }

    public Object c() {
        Object obj = this.e;
        if (obj != k) {
            return obj;
        }
        return null;
    }

    public final void d(rx5 rx5Var) {
        Object obj;
        a("observeForever");
        mn4 mn4Var = new mn4(this, rx5Var);
        bn7 bn7Var = this.b;
        ym7 ym7Var = bn7Var.X;
        while (ym7Var != null && !ym7Var.X.equals(rx5Var)) {
            ym7Var = ym7Var.Z;
        }
        if (ym7Var != null) {
            obj = ym7Var.Y;
        } else {
            ym7 ym7Var2 = new ym7(rx5Var, mn4Var);
            bn7Var.h0++;
            ym7 ym7Var3 = bn7Var.Y;
            if (ym7Var3 == null) {
                bn7Var.X = ym7Var2;
                bn7Var.Y = ym7Var2;
            } else {
                ym7Var3.Z = ym7Var2;
                ym7Var2.h0 = ym7Var3;
                bn7Var.Y = ym7Var2;
            }
            obj = null;
        }
        if (((mn4) obj) != null) {
            return;
        }
        mn4Var.a(true);
    }

    public final void g(Object obj) {
        boolean z;
        synchronized (this.a) {
            z = this.f == k;
            this.f = obj;
        }
        if (z) {
            ts tsVarP = ts.p();
            og ogVar = this.j;
            zx1 zx1Var = tsVarP.a;
            if (zx1Var.c == null) {
                synchronized (zx1Var.a) {
                    try {
                        if (zx1Var.c == null) {
                            zx1Var.c = zx1.p(Looper.getMainLooper());
                        }
                    } finally {
                    }
                }
            }
            zx1Var.c.post(ogVar);
        }
    }

    public final void h(rx5 rx5Var) {
        a("removeObserver");
        bn7 bn7Var = this.b;
        WeakHashMap weakHashMap = bn7Var.Z;
        ym7 ym7Var = bn7Var.X;
        while (ym7Var != null && !ym7Var.X.equals(rx5Var)) {
            ym7Var = ym7Var.Z;
        }
        Object obj = null;
        if (ym7Var != null) {
            bn7Var.h0--;
            if (!weakHashMap.isEmpty()) {
                Iterator it = weakHashMap.keySet().iterator();
                while (it.hasNext()) {
                    ((an7) it.next()).a(ym7Var);
                }
            }
            ym7 ym7Var2 = ym7Var.h0;
            ym7 ym7Var3 = ym7Var.Z;
            if (ym7Var2 != null) {
                ym7Var2.Z = ym7Var3;
            } else {
                bn7Var.X = ym7Var3;
            }
            ym7 ym7Var4 = ym7Var.Z;
            if (ym7Var4 != null) {
                ym7Var4.h0 = ym7Var2;
            } else {
                bn7Var.Y = ym7Var2;
            }
            ym7Var.Z = null;
            ym7Var.h0 = null;
            obj = ym7Var.Y;
        }
        mn4 mn4Var = (mn4) obj;
        if (mn4Var == null) {
            return;
        }
        mn4Var.a(false);
    }

    public final void i(Object obj) {
        a("setValue");
        this.g++;
        this.e = obj;
        b(null);
    }

    public void e() {
    }

    public void f() {
    }

    public bq5(Object obj) {
        this.a = new Object();
        this.b = new bn7();
        this.c = 0;
        this.f = k;
        this.j = new og(this, (byte) 4);
        this.e = obj;
        this.g = 0;
    }
}
