package defpackage;

import android.os.Handler;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class vf1 extends ga0 {
    public final HashMap h = new HashMap();
    public Handler i;
    public wu1 j;

    @Override // defpackage.ga0
    public final void d() {
        for (uf1 uf1Var : this.h.values()) {
            uf1Var.a.c(uf1Var.b);
        }
    }

    @Override // defpackage.ga0
    public final void f() {
        for (uf1 uf1Var : this.h.values()) {
            uf1Var.a.e(uf1Var.b);
        }
    }

    @Override // defpackage.ga0
    public void j() {
        Iterator it = this.h.values().iterator();
        while (it.hasNext()) {
            ((uf1) it.next()).a.j();
        }
    }

    @Override // defpackage.ga0
    public void q() {
        HashMap map = this.h;
        for (uf1 uf1Var : map.values()) {
            ga0 ga0Var = uf1Var.a;
            tf1 tf1Var = uf1Var.c;
            ga0Var.p(uf1Var.b);
            ga0Var.s(tf1Var);
            ga0Var.r(tf1Var);
        }
        map.clear();
    }

    public abstract tf5 u(Object obj, tf5 tf5Var);

    public abstract void x(Object obj, ga0 ga0Var, la9 la9Var);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [sf1, uf5] */
    public final void y(final Integer num, ga0 ga0Var) {
        HashMap map = this.h;
        w02.A(!map.containsKey(num));
        ?? r1 = new uf5() { // from class: sf1
            @Override // defpackage.uf5
            public final void a(ga0 ga0Var2, la9 la9Var) {
                this.a.x(num, ga0Var2, la9Var);
            }
        };
        tf1 tf1Var = new tf1(this, num);
        map.put(num, new uf1(ga0Var, r1, tf1Var));
        Handler handler = this.i;
        handler.getClass();
        ga0Var.getClass();
        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) ga0Var.c.h0;
        yf5 yf5Var = new yf5();
        yf5Var.a = handler;
        yf5Var.b = tf1Var;
        copyOnWriteArrayList.add(yf5Var);
        Handler handler2 = this.i;
        handler2.getClass();
        CopyOnWriteArrayList copyOnWriteArrayList2 = ga0Var.d.c;
        da2 da2Var = new da2();
        da2Var.a = handler2;
        da2Var.b = tf1Var;
        copyOnWriteArrayList2.add(da2Var);
        wu1 wu1Var = this.j;
        wh6 wh6Var = this.g;
        wh6Var.getClass();
        ga0Var.l(r1, wu1Var, wh6Var);
        if (this.b.isEmpty()) {
            ga0Var.c(r1);
        }
    }

    public long v(long j, Object obj) {
        return j;
    }

    public int w(int i, Object obj) {
        return i;
    }
}
