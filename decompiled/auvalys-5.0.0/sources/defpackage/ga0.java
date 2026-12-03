package defpackage;

import android.os.Looper;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class ga0 {
    public final ArrayList a = new ArrayList(1);
    public final HashSet b = new HashSet(1);
    public final yy2 c = new yy2(new CopyOnWriteArrayList(), 0, (tf5) null);
    public final ea2 d = new ea2(new CopyOnWriteArrayList(), 0, null);
    public Looper e;
    public la9 f;
    public wh6 g;

    public boolean a(fc5 fc5Var) {
        return false;
    }

    public abstract gd5 b(tf5 tf5Var, be beVar, long j);

    public final void c(uf5 uf5Var) {
        HashSet hashSet = this.b;
        boolean zIsEmpty = hashSet.isEmpty();
        hashSet.remove(uf5Var);
        if (zIsEmpty || !hashSet.isEmpty()) {
            return;
        }
        d();
    }

    public final void e(uf5 uf5Var) {
        this.e.getClass();
        HashSet hashSet = this.b;
        boolean zIsEmpty = hashSet.isEmpty();
        hashSet.add(uf5Var);
        if (zIsEmpty) {
            f();
        }
    }

    public la9 g() {
        return null;
    }

    public abstract fc5 h();

    public boolean i() {
        return true;
    }

    public void k(la9 la9Var) {
        n(la9Var);
    }

    public final void l(uf5 uf5Var, wu1 wu1Var, wh6 wh6Var) {
        Looper looperMyLooper = Looper.myLooper();
        Looper looper = this.e;
        w02.A(looper == null || looper == looperMyLooper);
        this.g = wh6Var;
        la9 la9Var = this.f;
        this.a.add(uf5Var);
        if (this.e == null) {
            this.e = looperMyLooper;
            this.b.add(uf5Var);
            m(wu1Var);
        } else if (la9Var != null) {
            e(uf5Var);
            uf5Var.a(this, la9Var);
        }
    }

    public abstract void m(wu1 wu1Var);

    public final void n(la9 la9Var) {
        this.f = la9Var;
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((uf5) obj).a(this, la9Var);
        }
    }

    public void o(gd5 gd5Var) {
        lz6 lz6Var = (lz6) gd5Var;
        if (lz6Var.C0) {
            for (hn7 hn7Var : lz6Var.z0) {
                hn7Var.i();
                ba2 ba2Var = hn7Var.h;
                if (ba2Var != null) {
                    ba2Var.c(hn7Var.e);
                    hn7Var.h = null;
                    hn7Var.g = null;
                }
            }
        }
        eq eqVar = lz6Var.q0;
        ee7 ee7Var = (ee7) eqVar.Y;
        su4 su4Var = (su4) eqVar.Z;
        if (su4Var != null) {
            su4Var.a(true);
        }
        ee7Var.execute(new og(lz6Var, (byte) 5));
        ee7Var.Y.accept(ee7Var.X);
        lz6Var.v0.removeCallbacksAndMessages(null);
        lz6Var.w0 = null;
        lz6Var.V0 = true;
    }

    public final void p(uf5 uf5Var) {
        ArrayList arrayList = this.a;
        arrayList.remove(uf5Var);
        if (!arrayList.isEmpty()) {
            c(uf5Var);
            return;
        }
        this.e = null;
        this.f = null;
        this.g = null;
        this.b.clear();
        q();
    }

    public final void r(fa2 fa2Var) {
        CopyOnWriteArrayList copyOnWriteArrayList = this.d.c;
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            da2 da2Var = (da2) it.next();
            if (da2Var.b == fa2Var) {
                copyOnWriteArrayList.remove(da2Var);
            }
        }
    }

    public final void s(zf5 zf5Var) {
        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) this.c.h0;
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            yf5 yf5Var = (yf5) it.next();
            if (yf5Var.b == zf5Var) {
                copyOnWriteArrayList.remove(yf5Var);
            }
        }
    }

    public void d() {
    }

    public void f() {
    }

    public void j() {
    }

    public void q() {
    }

    public void t(fc5 fc5Var) {
    }
}
