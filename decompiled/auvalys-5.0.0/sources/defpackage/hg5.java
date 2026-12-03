package defpackage;

import android.os.Handler;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class hg5 {
    public final wh6 a;
    public final ol2 e;
    public final ku1 h;
    public final dx8 i;
    public boolean k;
    public wu1 l;
    public w38 j = new v38();
    public final IdentityHashMap c = new IdentityHashMap();
    public final HashMap d = new HashMap();
    public final ArrayList b = new ArrayList();
    public final HashMap f = new HashMap();
    public final HashSet g = new HashSet();

    public hg5(ol2 ol2Var, ku1 ku1Var, dx8 dx8Var, wh6 wh6Var) {
        this.a = wh6Var;
        this.e = ol2Var;
        this.h = ku1Var;
        this.i = dx8Var;
    }

    public final la9 a(int i, ArrayList arrayList, w38 w38Var) {
        if (!arrayList.isEmpty()) {
            this.j = w38Var;
            for (int i2 = i; i2 < arrayList.size() + i; i2++) {
                gg5 gg5Var = (gg5) arrayList.get(i2 - i);
                ArrayList arrayList2 = this.b;
                if (i2 > 0) {
                    gg5 gg5Var2 = (gg5) arrayList2.get(i2 - 1);
                    gg5Var.d = gg5Var2.a.o.e.o() + gg5Var2.d;
                    gg5Var.e = false;
                    gg5Var.c.clear();
                } else {
                    gg5Var.d = 0;
                    gg5Var.e = false;
                    gg5Var.c.clear();
                }
                int iO = gg5Var.a.o.e.o();
                for (int i3 = i2; i3 < arrayList2.size(); i3++) {
                    ((gg5) arrayList2.get(i3)).d += iO;
                }
                arrayList2.add(i2, gg5Var);
                this.d.put(gg5Var.b, gg5Var);
                if (this.k) {
                    e(gg5Var);
                    if (this.c.isEmpty()) {
                        this.g.add(gg5Var);
                    } else {
                        fg5 fg5Var = (fg5) this.f.get(gg5Var);
                        if (fg5Var != null) {
                            fg5Var.a.c(fg5Var.b);
                        }
                    }
                }
            }
        }
        return b();
    }

    public final la9 b() {
        ArrayList arrayList = this.b;
        if (arrayList.isEmpty()) {
            return la9.a;
        }
        int iO = 0;
        for (int i = 0; i < arrayList.size(); i++) {
            gg5 gg5Var = (gg5) arrayList.get(i);
            gg5Var.d = iO;
            iO += gg5Var.a.o.e.o();
        }
        return new rm6(arrayList, this.j);
    }

    public final void c() {
        Iterator it = this.g.iterator();
        while (it.hasNext()) {
            gg5 gg5Var = (gg5) it.next();
            if (gg5Var.c.isEmpty()) {
                fg5 fg5Var = (fg5) this.f.get(gg5Var);
                if (fg5Var != null) {
                    fg5Var.a.c(fg5Var.b);
                }
                it.remove();
            }
        }
    }

    public final void d(gg5 gg5Var) {
        if (gg5Var.e && gg5Var.c.isEmpty()) {
            fg5 fg5Var = (fg5) this.f.remove(gg5Var);
            fg5Var.getClass();
            eg5 eg5Var = fg5Var.c;
            ga0 ga0Var = fg5Var.a;
            ga0Var.p(fg5Var.b);
            ga0Var.s(eg5Var);
            ga0Var.r(eg5Var);
            this.g.remove(gg5Var);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [bg5, uf5] */
    public final void e(gg5 gg5Var) {
        a75 a75Var = gg5Var.a;
        ?? r1 = new uf5() { // from class: bg5
            @Override // defpackage.uf5
            public final void a(ga0 ga0Var, la9 la9Var) {
                dx8 dx8Var = this.a.e.l0;
                dx8Var.g(2);
                dx8Var.h(22);
            }
        };
        eg5 eg5Var = new eg5(this, gg5Var);
        this.f.put(gg5Var, new fg5(a75Var, r1, eg5Var));
        Handler handler = new Handler(ao9.t(), null);
        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) a75Var.c.h0;
        yf5 yf5Var = new yf5();
        yf5Var.a = handler;
        yf5Var.b = eg5Var;
        copyOnWriteArrayList.add(yf5Var);
        Handler handler2 = new Handler(ao9.t(), null);
        CopyOnWriteArrayList copyOnWriteArrayList2 = a75Var.d.c;
        da2 da2Var = new da2();
        da2Var.a = handler2;
        da2Var.b = eg5Var;
        copyOnWriteArrayList2.add(da2Var);
        a75Var.l(r1, this.l, this.a);
    }

    public final void f(gd5 gd5Var) {
        IdentityHashMap identityHashMap = this.c;
        gg5 gg5Var = (gg5) identityHashMap.remove(gd5Var);
        gg5Var.getClass();
        gg5Var.a.o(gd5Var);
        gg5Var.c.remove(((x65) gd5Var).X);
        if (!identityHashMap.isEmpty()) {
            c();
        }
        d(gg5Var);
    }

    public final void g(int i, int i2) {
        for (int i3 = i2 - 1; i3 >= i; i3--) {
            ArrayList arrayList = this.b;
            gg5 gg5Var = (gg5) arrayList.remove(i3);
            this.d.remove(gg5Var.b);
            int i4 = -gg5Var.a.o.e.o();
            for (int i5 = i3; i5 < arrayList.size(); i5++) {
                ((gg5) arrayList.get(i5)).d += i4;
            }
            gg5Var.e = true;
            if (this.k) {
                d(gg5Var);
            }
        }
    }
}
