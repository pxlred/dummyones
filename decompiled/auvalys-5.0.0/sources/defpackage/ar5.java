package defpackage;

import android.os.Handler;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ar5 {
    public int a;
    public boolean b;
    public Object c = new Object();
    public Object d = new ot();
    public Object e;
    public Object f;

    public void a(Executor executor, nx5 nx5Var) {
        ak8 ak8Var;
        synchronized (this.c) {
            ak8 ak8Var2 = (ak8) ((HashMap) this.e).remove(nx5Var);
            if (ak8Var2 != null) {
                ak8Var2.Z.set(false);
                ((CopyOnWriteArraySet) this.f).remove(ak8Var2);
            }
            ak8Var = new ak8((AtomicReference) this.d, executor, nx5Var);
            ((HashMap) this.e).put(nx5Var, ak8Var);
            ((CopyOnWriteArraySet) this.f).add(ak8Var);
        }
        ak8Var.a(0);
    }

    public boolean b(int i, int i2) {
        jl5 jl5Var = (jl5) ((lq5) this.d).g(this.a + i);
        jl5 jl5Var2 = (jl5) ((lq5) this.e).g(this.a + i2);
        return tt3.o0(jl5Var, jl5Var2) || jl5Var.getClass() == jl5Var2.getClass();
    }

    public mx7 c(Object obj) {
        mx7 mx7Var;
        synchronized (this.c) {
            try {
                int iD = d();
                mx7Var = new mx7(iD, obj);
                if (this.b) {
                    mx7Var.o();
                } else {
                    ((ot) this.d).put(Integer.valueOf(iD), mx7Var);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return mx7Var;
    }

    public int d() {
        int i;
        synchronized (this.c) {
            i = this.a;
            this.a = i + 1;
        }
        return i;
    }

    public void e() {
        ArrayList arrayList;
        synchronized (this.c) {
            try {
                this.b = true;
                arrayList = new ArrayList(((ot) this.d).values());
                ((ot) this.d).clear();
                if (((sa5) this.e) != null) {
                    Handler handler = (Handler) this.f;
                    handler.getClass();
                    handler.post((sa5) this.e);
                    this.e = null;
                    this.f = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((mx7) obj).o();
        }
    }

    public void f(int i, Object obj) {
        synchronized (this.c) {
            try {
                mx7 mx7Var = (mx7) ((ot) this.d).remove(Integer.valueOf(i));
                if (mx7Var != null) {
                    if (mx7Var.m0.getClass() == obj.getClass()) {
                        mx7Var.k(obj);
                    } else {
                        r55.p0("SequencedFutureManager", "Type mismatch, expected " + mx7Var.m0.getClass() + ", but was " + obj.getClass());
                    }
                }
                if (((sa5) this.e) != null && ((ot) this.d).isEmpty()) {
                    e();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
