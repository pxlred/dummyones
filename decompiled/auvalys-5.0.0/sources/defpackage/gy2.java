package defpackage;

import android.util.Log;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class gy2 implements AutoCloseable, cf7 {
    public final ey2 X;
    public final LinkedHashMap Z;
    public final LinkedHashSet h0;
    public final LinkedHashSet i0;
    public final boolean j0;
    public final g36 Y = new g36(j36.b);
    public final Object k0 = new Object();
    public final ArrayList l0 = new ArrayList();

    public gy2(sn8 sn8Var, ey2 ey2Var) {
        Object next;
        this.X = ey2Var;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        a65 a65Var = sn8Var.j0;
        LinkedHashMap linkedHashMap = new LinkedHashMap(r65.g0(a65Var.m0));
        Iterator it = a65Var.entrySet().iterator();
        if (!it.hasNext()) {
            this.Z = linkedHashMap;
            this.h0 = linkedHashSet;
            this.i0 = linkedHashSet2.isEmpty() ? null : linkedHashSet2;
            if (!linkedHashSet.isEmpty()) {
                Iterator it2 = linkedHashSet.iterator();
                while (it2.hasNext()) {
                    ArrayList arrayList = ((ir0) it2.next()).b;
                    if (!arrayList.isEmpty()) {
                        int size = arrayList.size();
                        int i = 0;
                        while (i < size) {
                            Object obj = arrayList.get(i);
                            i++;
                            ((rn8) obj).getClass();
                        }
                    }
                }
            }
            this.j0 = false;
            return;
        }
        Map.Entry entry = (Map.Entry) it.next();
        entry.getKey();
        int i2 = ((tn8) entry.getKey()).a;
        if (sn8Var.d(i2) == null) {
            qi0.p("Required value was null.");
            throw null;
        }
        Iterator it3 = sn8Var.Z.entrySet().iterator();
        while (true) {
            if (!it3.hasNext()) {
                next = null;
                break;
            } else {
                next = it3.next();
                if (((ir0) ((Map.Entry) next).getValue()).a == i2) {
                    break;
                }
            }
        }
        Map.Entry entry2 = (Map.Entry) next;
        (entry2 != null ? (hr0) entry2.getKey() : null).getClass();
        throw null;
    }

    public static void f0(uy2 uy2Var, int i) throws Exception {
        int size = uy2Var.f.size();
        for (int i2 = 0; i2 < size; i2++) {
            sy2 sy2Var = (sy2) uy2Var.f.get(i2);
            if (sy2Var.d() == 0) {
                sy2Var.a(new n36(i));
            }
        }
    }

    @Override // defpackage.cf7
    public final void N(km0 km0Var, long j, int i, int i2) {
        Object next;
        Map map = (Map) this.Z.get(new tn8(i));
        if (map == null) {
            return;
        }
        if (this.j0) {
            Iterator it = this.h0.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                } else {
                    next = it.next();
                    if (((ir0) next).a == i) {
                        break;
                    }
                }
            }
            ir0 ir0Var = (ir0) next;
            if (ir0Var != null) {
                ArrayList arrayList = ir0Var.b;
                if (!arrayList.isEmpty()) {
                    int size = arrayList.size();
                    int i3 = 0;
                    while (i3 < size) {
                        Object obj = arrayList.get(i3);
                        i3++;
                        int i4 = ((rn8) obj).a;
                    }
                }
            }
        }
        LinkedHashSet linkedHashSet = this.i0;
        if (linkedHashSet != null && linkedHashSet.contains(new tn8(i))) {
            Object obj2 = map.get(new h36(i2));
            if (obj2 != null) {
                ((g36) obj2).d(j);
                return;
            } else {
                qi0.p("Required value was null.");
                return;
            }
        }
        if (!map.containsKey(new h36(i2))) {
            qi0.p("Check failed.");
            return;
        }
        Iterator it2 = map.values().iterator();
        while (it2.hasNext()) {
            ((g36) it2.next()).d(j);
        }
    }

    @Override // defpackage.cf7
    public final void b0(ef7 ef7Var) {
        ef7Var.getClass();
        this.X.j(ef7Var);
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        List listS1;
        this.X.close();
        this.Y.close();
        Iterator it = this.Z.values().iterator();
        while (it.hasNext()) {
            Iterator it2 = ((Map) it.next()).values().iterator();
            while (it2.hasNext()) {
                ((g36) it2.next()).close();
            }
        }
        synchronized (this.k0) {
            listS1 = i81.s1(this.l0);
            this.l0.clear();
        }
        Iterator it3 = listS1.iterator();
        while (it3.hasNext()) {
            f0((uy2) it3.next(), 11);
        }
    }

    public final uy2 g0(long j) {
        ArrayList arrayList = this.l0;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            uy2 uy2Var = (uy2) arrayList.get(i);
            if (uy2Var.a == j) {
                return uy2Var;
            }
        }
        return null;
    }

    public final void h0(uy2 uy2Var, List list, long j, km0 km0Var) throws Throwable {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            sy2 sy2Var = (sy2) list.get(i);
            int iD = sy2Var.d();
            int i2 = sy2Var.c;
            if (iD == 0) {
                Object obj = this.Z.get(new tn8(i2));
                if (obj == null) {
                    qi0.p("Required value was null.");
                    return;
                }
                Object obj2 = ((Map) obj).get(new h36(sy2Var.d));
                if (obj2 == null) {
                    qi0.p("Required value was null.");
                    return;
                }
                g36 g36Var = (g36) obj2;
                g36Var.l(uy2Var.a, j, j, sy2Var);
                if (!km0Var.i().keySet().contains(new tn8(i2))) {
                    g36Var.d(uy2Var.a);
                }
            }
        }
    }

    @Override // defpackage.cf7
    public final void l(km0 km0Var, long j, ki kiVar) throws Exception {
        uy2 uy2VarG0;
        if (this.j0) {
            synchronized (this.k0) {
                uy2VarG0 = g0(j);
                if (uy2VarG0 != null) {
                    this.l0.remove(uy2VarG0);
                } else {
                    uy2VarG0 = null;
                }
            }
            if (uy2VarG0 != null) {
                Log.w("CXCP", "onComplete received for frame " + ny2.a(j) + " before onReadoutStarted. Failing " + uy2VarG0.f.size() + " pending readout output(s).");
                f0(uy2VarG0, 10);
            }
        }
        this.Y.j(j, kiVar);
    }

    @Override // defpackage.cf7
    public final void p(km0 km0Var, long j, nf7 nf7Var) throws Exception {
        uy2 uy2VarG0;
        this.Y.j(j, new n36(10));
        if (nf7Var.B()) {
            return;
        }
        if (this.j0) {
            synchronized (this.k0) {
                uy2VarG0 = g0(j);
                if (uy2VarG0 != null) {
                    this.l0.remove(uy2VarG0);
                } else {
                    uy2VarG0 = null;
                }
            }
            if (uy2VarG0 != null) {
                f0(uy2VarG0, 10);
            }
        }
        for (tn8 tn8Var : km0Var.i().keySet()) {
            int i = tn8Var.a;
            Map map = (Map) this.Z.get(tn8Var);
            if (map != null) {
                Iterator it = map.values().iterator();
                while (it.hasNext()) {
                    ((g36) it.next()).d(j);
                }
            }
        }
    }

    @Override // defpackage.cf7
    public final void w(km0 km0Var, long j, long j2) throws Throwable {
        uy2 uy2VarG0;
        km0Var.getClass();
        if (this.j0) {
            synchronized (this.k0) {
                uy2VarG0 = g0(j);
                if (uy2VarG0 != null) {
                    this.l0.remove(uy2VarG0);
                } else {
                    uy2VarG0 = null;
                }
            }
            if (uy2VarG0 != null) {
                h0(uy2VarG0, uy2VarG0.f, j2, km0Var);
                return;
            }
            Log.w("CXCP", "Received onReadoutStarted for frame " + ny2.a(j) + ", but no matching frameState was found.");
        }
    }

    @Override // defpackage.cf7
    public final void y(km0 km0Var, long j, long j2) throws Exception {
        km0Var.getClass();
        uy2 uy2Var = new uy2(km0Var, j, j2, this.h0);
        this.Y.l(j, j2, j, uy2Var.d);
        h0(uy2Var, uy2Var.e, j2, km0Var);
        if (this.j0 && !uy2Var.f.isEmpty()) {
            synchronized (this.k0) {
                this.l0.add(uy2Var);
            }
        }
        ly2 ly2Var = new ly2(uy2Var);
        if (!km0Var.k0) {
            this.X.j(km0Var.g());
        }
        ly2Var.d();
    }
}
