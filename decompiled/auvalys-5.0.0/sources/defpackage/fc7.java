package defpackage;

import android.util.Log;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class fc7 extends ag1 {
    public final am a;
    public final z44 b;
    public final Object c;
    public t14 d;
    public Throwable e;
    public final ArrayList f;
    public List g;
    public uq5 h;
    public final dr5 i;
    public final ArrayList j;
    public final ArrayList k;
    public final tq5 l;
    public final ya4 m;
    public final tq5 n;
    public final tq5 o;
    public ArrayList p;
    public uq5 q;
    public dt0 r;
    public final sj8 s;
    public boolean t;
    public final sj8 u;
    public final z44 v;
    public final v14 w;
    public final zl1 x;
    public final ww6 y;
    public static final sj8 z = k75.k(cc6.h0);
    public static final AtomicReference A = new AtomicReference(Boolean.FALSE);

    public fc7(zl1 zl1Var) {
        am amVar = new am(new ac7(this, (byte) 0));
        this.a = amVar;
        this.b = new z44(new ac7(this, (byte) 1));
        this.c = new Object();
        this.f = new ArrayList();
        this.h = new uq5();
        this.i = new dr5(new fg1[16]);
        this.j = new ArrayList();
        this.k = new ArrayList();
        this.l = new tq5();
        this.m = new ya4((byte) 9);
        this.n = new tq5();
        this.o = new tq5();
        this.s = k75.k(null);
        this.u = k75.k(cc7.Z);
        this.v = new z44((byte) 16);
        v14 v14Var = new v14((t14) zl1Var.k0(u02.t0));
        v14Var.n0(new xn6(this, (byte) 16));
        this.w = v14Var;
        this.x = zl1Var.f0(amVar).f0(v14Var);
        this.y = new ww6((byte) 10);
    }

    public static final void G(ArrayList arrayList, fc7 fc7Var, fg1 fg1Var) {
        arrayList.clear();
        synchronized (fc7Var.c) {
            Iterator it = fc7Var.k.iterator();
            if (it.hasNext()) {
                ((pn5) it.next()).getClass();
                throw null;
            }
        }
    }

    public static void w(yq5 yq5Var) {
        try {
            if (yq5Var.w() instanceof a98) {
                throw new IllegalStateException("Unsupported concurrent change during composition. A state object was modified by composition as well as being modified outside composition.");
            }
        } finally {
            yq5Var.c();
        }
    }

    public final boolean A() {
        return this.i.Z != 0 || z() || B() || this.l.e != 0;
    }

    public final boolean B() {
        return !this.t && (((ny) ((r81) this.b.Z).Z).get() & 134217727) > 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean C() {
        boolean z2;
        synchronized (this.c) {
            if (this.h.h() || this.i.Z != 0 || z()) {
                z2 = true;
            } else if (!B()) {
                z2 = false;
            }
        }
        return z2;
    }

    public final List D() {
        List list = this.g;
        if (list != null) {
            return list;
        }
        ArrayList arrayList = this.f;
        List arrayList2 = arrayList.isEmpty() ? ge2.X : new ArrayList(arrayList);
        this.g = arrayList2;
        return arrayList2;
    }

    public final void E() {
        ct0 ct0VarY;
        synchronized (this.c) {
            ct0VarY = y();
            if (((cc7) this.u.getValue()).compareTo(cc7.Y) <= 0) {
                Throwable th = this.e;
                CancellationException cancellationException = new CancellationException("Recomposer shutdown; frame clock awaiter will never resume");
                cancellationException.initCause(th);
                throw cancellationException;
            }
        }
        if (ct0VarY != null) {
            ((dt0) ct0VarY).u(dj9.a);
        }
    }

    public final void F(fg1 fg1Var) {
        synchronized (this.c) {
            ArrayList arrayList = this.k;
            if (arrayList.size() > 0) {
                ((pn5) arrayList.get(0)).getClass();
                throw null;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:53:0x0139, code lost:
    
        r3 = r11.size();
        r4 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x013e, code lost:
    
        if (r4 >= r3) goto L115;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0148, code lost:
    
        if (((defpackage.g76) r11.get(r4)).Y == null) goto L116;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x014a, code lost:
    
        r4 = r4 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x014d, code lost:
    
        r3 = new java.util.ArrayList(r11.size());
        r4 = r11.size();
        r9 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x015b, code lost:
    
        if (r9 >= r4) goto L117;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x015d, code lost:
    
        r12 = (defpackage.g76) r11.get(r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0165, code lost:
    
        if (r12.Y != null) goto L118;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x0167, code lost:
    
        r12 = (defpackage.pn5) r12.X;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x016e, code lost:
    
        r9 = r9 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x0171, code lost:
    
        r4 = r18.c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x0173, code lost:
    
        monitor-enter(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0174, code lost:
    
        defpackage.n81.v0(r18.k, r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x0179, code lost:
    
        monitor-exit(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x017a, code lost:
    
        r3 = new java.util.ArrayList(r11.size());
        r4 = r11.size();
        r9 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x0188, code lost:
    
        if (r9 >= r4) goto L120;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x018a, code lost:
    
        r12 = r11.get(r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x0193, code lost:
    
        if (((defpackage.g76) r12).Y == null) goto L122;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x0195, code lost:
    
        r3.add(r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x0198, code lost:
    
        r9 = r9 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x019b, code lost:
    
        r11 = r3;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final List H(List list, uq5 uq5Var) {
        yq5 yq5VarC;
        ArrayList arrayList;
        HashMap map = new HashMap(list.size());
        int size = list.size();
        for (int i = 0; i < size; i++) {
            Object obj = list.get(i);
            ((pn5) obj).getClass();
            Object arrayList2 = map.get(null);
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
                map.put(null, arrayList2);
            }
            ((ArrayList) arrayList2).add(obj);
        }
        for (Map.Entry entry : map.entrySet()) {
            fg1 fg1Var = (fg1) entry.getKey();
            List list2 = (List) entry.getValue();
            if (fg1Var.z0.G) {
                pf1.a("Check failed");
            }
            xn6 xn6Var = new xn6(fg1Var, (byte) 15);
            y97 y97Var = new y97(fg1Var, uq5Var, (byte) 4);
            z88 z88VarH = g98.h();
            yq5 yq5Var = z88VarH instanceof yq5 ? (yq5) z88VarH : null;
            if (yq5Var == null || (yq5VarC = yq5Var.C(xn6Var, y97Var)) == null) {
                qi0.p("Cannot create a mutable snapshot of an read-only snapshot");
                return null;
            }
            try {
                z88 z88VarJ = yq5VarC.j();
                try {
                    synchronized (this.c) {
                        try {
                            arrayList = new ArrayList(list2.size());
                            int size2 = list2.size();
                            for (int i2 = 0; i2 < size2; i2++) {
                                pn5 pn5Var = (pn5) list2.get(i2);
                                tq5 tq5Var = this.l;
                                pn5Var.getClass();
                                Object objA = yo5.a(tq5Var);
                                arrayList.add(new g76(pn5Var, objA));
                            }
                            int size3 = arrayList.size();
                            int i3 = 0;
                            while (true) {
                                if (i3 >= size3) {
                                    break;
                                }
                                g76 g76Var = (g76) arrayList.get(i3);
                                if (g76Var.Y == null) {
                                    ya4 ya4Var = this.m;
                                    ((pn5) g76Var.X).getClass();
                                    if (((tq5) ya4Var.X).b(null)) {
                                        ArrayList arrayList3 = new ArrayList(arrayList.size());
                                        int size4 = arrayList.size();
                                        for (int i4 = 0; i4 < size4; i4++) {
                                            g76 g76Var2 = (g76) arrayList.get(i4);
                                            if (g76Var2.Y == null) {
                                                ya4 ya4Var2 = this.m;
                                                ((pn5) g76Var2.X).getClass();
                                                tq5 tq5Var2 = (tq5) ya4Var2.X;
                                                if (tq5Var2.i()) {
                                                    ((tq5) ya4Var2.Y).a();
                                                }
                                            }
                                            arrayList3.add(g76Var2);
                                        }
                                        arrayList = arrayList3;
                                    }
                                }
                                i3++;
                            }
                        } finally {
                        }
                    }
                    int size5 = arrayList.size();
                    int i5 = 0;
                    while (true) {
                        if (i5 >= size5) {
                            break;
                        }
                        if (((g76) arrayList.get(i5)).Y != null) {
                            break;
                        }
                        i5++;
                    }
                    fg1Var.r(arrayList);
                    z88.q(z88VarJ);
                } catch (Throwable th) {
                    z88.q(z88VarJ);
                    throw th;
                }
            } finally {
                w(yq5VarC);
            }
        }
        return i81.s1(map.keySet());
    }

    public final fg1 I(fg1 fg1Var, uq5 uq5Var) {
        yq5 yq5VarC;
        if (fg1Var.z0.G || fg1Var.A0 == 3) {
            return null;
        }
        uq5 uq5Var2 = this.q;
        if (uq5Var2 == null || !uq5Var2.c(fg1Var)) {
            xn6 xn6Var = new xn6(fg1Var, (byte) 15);
            y97 y97Var = new y97(fg1Var, uq5Var, (byte) 4);
            z88 z88VarH = g98.h();
            yq5 yq5Var = z88VarH instanceof yq5 ? (yq5) z88VarH : null;
            if (yq5Var == null || (yq5VarC = yq5Var.C(xn6Var, y97Var)) == null) {
                qi0.p("Cannot create a mutable snapshot of an read-only snapshot");
            } else {
                try {
                    z88 z88VarJ = yq5VarC.j();
                    if (uq5Var != null) {
                        try {
                            if (uq5Var.h()) {
                                sf6 sf6Var = new sf6(uq5Var, fg1Var, (byte) 18);
                                b33 b33Var = fg1Var.z0;
                                if (b33Var.G) {
                                    pf1.a("Preparing a composition while composing is not supported");
                                }
                                b33Var.G = true;
                                try {
                                    sf6Var.a();
                                    b33Var.G = false;
                                } catch (Throwable th) {
                                    b33Var.G = false;
                                    throw th;
                                }
                            }
                        } catch (Throwable th2) {
                            z88.q(z88VarJ);
                            throw th2;
                        }
                    }
                    boolean zW = fg1Var.w();
                    z88.q(z88VarJ);
                    if (zW) {
                        return fg1Var;
                    }
                } finally {
                    w(yq5VarC);
                }
            }
        }
        return null;
    }

    public final void J(Throwable th, fg1 fg1Var) throws Throwable {
        if (!((Boolean) A.get()).booleanValue() || (th instanceof xe1)) {
            synchronized (this.c) {
                Log.e("ComposeInternal", "Error was captured in composition.", th);
                bc7 bc7Var = (bc7) this.s.getValue();
                if (bc7Var != null) {
                    throw bc7Var.a;
                }
                sj8 sj8Var = this.s;
                bc7 bc7Var2 = new bc7(th);
                sj8Var.getClass();
                sj8Var.n(null, bc7Var2);
            }
            throw th;
        }
        synchronized (this.c) {
            Log.e("ComposeInternal", "Error was captured in composition while live edit was enabled.", th);
            this.j.clear();
            this.i.g();
            this.h = new uq5();
            this.k.clear();
            this.l.a();
            this.n.a();
            sj8 sj8Var2 = this.s;
            bc7 bc7Var3 = new bc7(th);
            sj8Var2.getClass();
            sj8Var2.n(null, bc7Var3);
            if (fg1Var != null) {
                while (fg1Var != null) {
                    L(fg1Var);
                    ag1 ag1Var = fg1Var.X;
                    zf1 zf1VarH = ag1Var != null ? ag1Var.h() : null;
                    fg1Var = zf1VarH instanceof fg1 ? (fg1) zf1VarH : null;
                }
            }
            if (y() != null) {
                pf1.a("expected to go to inactive state due to composition error");
            }
        }
    }

    public final boolean K() {
        boolean zA;
        synchronized (this.c) {
            if (this.h.g()) {
                return A();
            }
            List listD = D();
            mp7 mp7Var = new mp7(this.h);
            this.h = new uq5();
            try {
                int size = listD.size();
                for (int i = 0; i < size; i++) {
                    ((fg1) listD.get(i)).x(mp7Var);
                    if (((cc7) this.u.getValue()).compareTo(cc7.Y) <= 0) {
                        break;
                    }
                }
                synchronized (this.c) {
                    if (y() != null) {
                        throw new IllegalStateException("called outside of runRecomposeAndApplyChanges");
                    }
                    zA = A();
                }
                return zA;
            } catch (Throwable th) {
                synchronized (this.c) {
                    uq5 uq5Var = this.h;
                    int i2 = uq5Var.d;
                    Iterator<E> it = mp7Var.iterator();
                    while (it.hasNext()) {
                        uq5Var.k(it.next());
                    }
                    throw th;
                }
            }
        }
    }

    public final void L(fg1 fg1Var) {
        ArrayList arrayList = this.p;
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.p = arrayList;
        }
        if (!arrayList.contains(fg1Var)) {
            arrayList.add(fg1Var);
        }
        if (this.f.remove(fg1Var)) {
            this.g = null;
        }
    }

    @Override // defpackage.ag1
    public final void a(fg1 fg1Var, v13 v13Var) throws Throwable {
        cc7 cc7Var;
        boolean zContains;
        yq5 yq5VarC;
        boolean z2 = fg1Var.z0.G;
        synchronized (this.c) {
            cc7 cc7Var2 = (cc7) this.u.getValue();
            cc7Var = cc7.Y;
            zContains = cc7Var2.compareTo(cc7Var) > 0 ? true ^ D().contains(fg1Var) : true;
        }
        try {
            xn6 xn6Var = new xn6(fg1Var, (byte) 15);
            y97 y97Var = new y97(fg1Var, null, (byte) 4);
            z88 z88VarH = g98.h();
            yq5 yq5Var = z88VarH instanceof yq5 ? (yq5) z88VarH : null;
            if (yq5Var == null || (yq5VarC = yq5Var.C(xn6Var, y97Var)) == null) {
                throw new IllegalStateException("Cannot create a mutable snapshot of an read-only snapshot");
            }
            try {
                z88 z88VarJ = yq5VarC.j();
                try {
                    fg1Var.j(v13Var);
                    synchronized (this.c) {
                        if (((cc7) this.u.getValue()).compareTo(cc7Var) > 0 && !D().contains(fg1Var)) {
                            this.f.add(fg1Var);
                            this.g = null;
                        }
                    }
                    if (!z2) {
                        g98.h().m();
                    }
                    try {
                        F(fg1Var);
                        try {
                            fg1Var.d();
                            fg1Var.f();
                            if (z2) {
                                return;
                            }
                            g98.h().m();
                        } catch (Throwable th) {
                            J(th, null);
                        }
                    } catch (Throwable th2) {
                        J(th2, fg1Var);
                    }
                } finally {
                    z88.q(z88VarJ);
                }
            } finally {
                w(yq5VarC);
            }
        } catch (Throwable th3) {
            if (zContains) {
                synchronized (this.c) {
                }
            }
            J(th3, fg1Var);
        }
    }

    @Override // defpackage.ag1
    public final uq5 b(fg1 fg1Var, t38 t38Var, v13 v13Var) {
        z44 z44Var = this.v;
        try {
            t38 t38Var2 = fg1Var.t0;
            fg1Var.t0 = t38Var;
            try {
                a(fg1Var, v13Var);
                uq5 uq5Var = (uq5) z44Var.s();
                if (uq5Var == null) {
                    uq5Var = lp7.a;
                    uq5Var.getClass();
                }
                return uq5Var;
            } finally {
                fg1Var.t0 = t38Var2;
            }
        } finally {
            z44Var.N(null);
        }
    }

    @Override // defpackage.ag1
    public final zl1 j() {
        return this.x;
    }

    @Override // defpackage.ag1
    public final void l(fg1 fg1Var) {
        ct0 ct0VarY;
        synchronized (this.c) {
            if (this.i.h(fg1Var)) {
                ct0VarY = null;
            } else {
                this.i.b(fg1Var);
                ct0VarY = y();
            }
        }
        if (ct0VarY != null) {
            ((dt0) ct0VarY).u(dj9.a);
        }
    }

    @Override // defpackage.ag1
    public final on5 m(pn5 pn5Var) {
        on5 on5Var;
        synchronized (this.c) {
            on5Var = (on5) this.n.k(pn5Var);
        }
        return on5Var;
    }

    @Override // defpackage.ag1
    public final uq5 n(fg1 fg1Var, t38 t38Var, uq5 uq5Var) {
        z44 z44Var = this.v;
        try {
            K();
            fg1Var.x(new mp7(uq5Var));
            t38 t38Var2 = fg1Var.t0;
            fg1Var.t0 = t38Var;
            try {
                fg1 fg1VarI = I(fg1Var, null);
                if (fg1VarI != null) {
                    F(fg1Var);
                    fg1VarI.d();
                    fg1VarI.f();
                }
                uq5 uq5Var2 = (uq5) z44Var.s();
                if (uq5Var2 == null) {
                    uq5Var2 = lp7.a;
                    uq5Var2.getClass();
                }
                return uq5Var2;
            } finally {
                fg1Var.t0 = t38Var2;
            }
        } finally {
            z44Var.N(null);
        }
    }

    @Override // defpackage.ag1
    public final void q(zb7 zb7Var) {
        z44 z44Var = this.v;
        uq5 uq5Var = (uq5) z44Var.s();
        if (uq5Var == null) {
            uq5 uq5Var2 = lp7.a;
            uq5Var = new uq5();
            z44Var.N(uq5Var);
        }
        uq5Var.a(zb7Var);
    }

    @Override // defpackage.ag1
    public final void r(fg1 fg1Var) {
        synchronized (this.c) {
            try {
                uq5 uq5Var = this.q;
                if (uq5Var == null) {
                    uq5 uq5Var2 = lp7.a;
                    uq5Var = new uq5();
                    this.q = uq5Var;
                }
                uq5Var.a(fg1Var);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.ag1
    public final et0 s(il1 il1Var) {
        z44 z44Var = this.b;
        r81 r81Var = (r81) z44Var.Z;
        iv5 iv5Var = new iv5();
        iv5Var.a = il1Var;
        return r81Var.g(iv5Var, (ra4) z44Var.h0);
    }

    @Override // defpackage.ag1
    public final void v(fg1 fg1Var) {
        synchronized (this.c) {
            if (this.f.remove(fg1Var)) {
                this.g = null;
            }
            this.i.j(fg1Var);
            this.j.remove(fg1Var);
        }
    }

    public final void x() {
        synchronized (this.c) {
            if (((cc7) this.u.getValue()).compareTo(cc7.i0) >= 0) {
                sj8 sj8Var = this.u;
                cc7 cc7Var = cc7.Y;
                sj8Var.getClass();
                sj8Var.n(null, cc7Var);
            }
        }
        this.w.j(null);
    }

    public final ct0 y() {
        sj8 sj8Var = this.u;
        int iCompareTo = ((cc7) sj8Var.getValue()).compareTo(cc7.Y);
        sj8 sj8Var2 = this.s;
        ArrayList arrayList = this.k;
        ArrayList arrayList2 = this.j;
        dr5 dr5Var = this.i;
        if (iCompareTo > 0) {
            Object value = sj8Var2.getValue();
            cc7 cc7Var = cc7.j0;
            cc7 cc7Var2 = cc7.Z;
            if (value == null) {
                if (this.d == null) {
                    this.h = new uq5();
                    dr5Var.g();
                    if (z() || B()) {
                        cc7Var2 = cc7.h0;
                    }
                } else {
                    cc7Var2 = (dr5Var.Z == 0 && !this.h.h() && arrayList2.isEmpty() && arrayList.isEmpty() && !z() && !B() && this.l.e == 0) ? cc7.i0 : cc7Var;
                }
            }
            sj8Var.n(null, cc7Var2);
            if (cc7Var2 != cc7Var) {
                return null;
            }
            dt0 dt0Var = this.r;
            this.r = null;
            return dt0Var;
        }
        List listD = D();
        int size = listD.size();
        for (int i = 0; i < size; i++) {
        }
        this.f.clear();
        this.g = ge2.X;
        this.h = new uq5();
        dr5Var.g();
        arrayList2.clear();
        arrayList.clear();
        this.p = null;
        dt0 dt0Var2 = this.r;
        if (dt0Var2 != null) {
            dt0Var2.D(null);
        }
        this.r = null;
        sj8Var2.m(null);
        return null;
    }

    public final boolean z() {
        return !this.t && (((ny) ((r81) this.a.Z).Z).get() & 134217727) > 0;
    }
}
