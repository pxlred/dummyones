package defpackage;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Objects;
import java.util.Set;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class uh4 {
    public final Object a = new Object();
    public final HashMap b = new HashMap();
    public final HashMap c = new HashMap();
    public final ArrayDeque d = new ArrayDeque();
    public wn0 e;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0046 A[Catch: all -> 0x001f, TryCatch #3 {all -> 0x001f, blocks: (B:4:0x0003, B:6:0x001d, B:10:0x0022, B:12:0x002f, B:13:0x0031, B:15:0x0034, B:45:0x0088, B:46:0x008b, B:51:0x009d, B:52:0x00a0, B:55:0x00a3, B:56:0x00a8, B:20:0x003a, B:21:0x003b, B:22:0x003c, B:23:0x0040, B:25:0x0046, B:27:0x005d, B:29:0x0067, B:30:0x0069, B:37:0x0075, B:39:0x0079, B:40:0x007d, B:41:0x0084, B:44:0x0087, B:31:0x006a, B:35:0x0072, B:34:0x0070, B:14:0x0032), top: B:65:0x0003, inners: #0, #1, #2 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(ph4 ph4Var, qc4 qc4Var, wn0 wn0Var) {
        Iterator it;
        boolean z;
        boolean z2;
        synchronized (this.a) {
            try {
                boolean z3 = true;
                d6.r(!qc4Var.g.isEmpty());
                this.e = wn0Var;
                bi4 bi4VarE = ph4Var.e();
                e(bi4VarE);
                th4 th4VarC = c(bi4VarE);
                if (th4VarC == null) {
                    return;
                }
                Set set = (Set) this.c.get(th4VarC);
                wn0 wn0Var2 = this.e;
                if (wn0Var2 != null) {
                    synchronized (wn0Var2.b) {
                        z2 = wn0Var2.e;
                    }
                    if (z2 != 2) {
                        it = set.iterator();
                        while (it.hasNext()) {
                            ph4 ph4Var2 = (ph4) this.b.get((t30) it.next());
                            ph4Var2.getClass();
                            if (!ph4Var2.equals(ph4Var) && !ph4Var2.h().isEmpty()) {
                                synchronized (ph4Var2.X) {
                                    qc4 qc4Var2 = ph4Var2.i0;
                                    z = qc4Var2 == null ? false : qc4Var2.e;
                                }
                                if (z || qc4Var.e) {
                                    throw new IllegalArgumentException("Multiple LifecycleCameras with use cases are registered to the same LifecycleOwner. Please unbind first.");
                                }
                                ph4Var2.u();
                            }
                        }
                    }
                } else {
                    it = set.iterator();
                    while (it.hasNext()) {
                    }
                }
                try {
                    ph4Var.c(qc4Var);
                    if (bi4VarE.g().i.compareTo(oh4.h0) < 0) {
                        z3 = false;
                    }
                    if (z3) {
                        g(bi4VarE);
                    }
                } catch (qr0 e) {
                    throw new IllegalArgumentException(e);
                }
            } finally {
            }
        }
    }

    public final ph4 b(bi4 bi4Var, wr0 wr0Var, ck7 ck7Var) {
        synchronized (this.a) {
            try {
                d6.q("LifecycleCamera already exists for the given LifecycleOwner and set of cameras", this.b.get(new t30(System.identityHashCode(bi4Var), wr0Var.h0)) == null);
                ph4 ph4Var = new ph4(bi4Var, wr0Var, ck7Var);
                if (((ArrayList) wr0Var.z()).isEmpty()) {
                    ph4Var.s();
                }
                if (bi4Var.g().i == oh4.X) {
                    return ph4Var;
                }
                f(ph4Var);
                return ph4Var;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final th4 c(bi4 bi4Var) {
        synchronized (this.a) {
            try {
                for (th4 th4Var : this.c.keySet()) {
                    if (bi4Var.equals(th4Var.Y)) {
                        return th4Var;
                    }
                }
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean d(bi4 bi4Var) {
        synchronized (this.a) {
            try {
                th4 th4VarC = c(bi4Var);
                if (th4VarC == null) {
                    return false;
                }
                Iterator it = ((Set) this.c.get(th4VarC)).iterator();
                while (it.hasNext()) {
                    ph4 ph4Var = (ph4) this.b.get((t30) it.next());
                    ph4Var.getClass();
                    if (!ph4Var.h().isEmpty()) {
                        return true;
                    }
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void e(bi4 bi4Var) {
        HashMap map;
        ka kaVar;
        th4 th4VarC = c(bi4Var);
        if (th4VarC == null) {
            return;
        }
        HashSet hashSet = new HashSet();
        Set set = (Set) this.c.get(th4VarC);
        Objects.requireNonNull(set);
        Iterator it = set.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            map = this.b;
            if (!zHasNext) {
                break;
            }
            t30 t30Var = (t30) it.next();
            ph4 ph4Var = (ph4) map.get(t30Var);
            if (ph4Var != null) {
                wr0 wr0Var = ph4Var.Z;
                if (wr0Var.X.X.l() || ((kaVar = wr0Var.Y) != null && kaVar.X.l())) {
                    hashSet.add(t30Var);
                }
            }
        }
        if (hashSet.isEmpty()) {
            return;
        }
        o32.e0("LifecycleCameraRepository", "Removing " + hashSet.size() + " stale LifecycleCamera(s).");
        Iterator it2 = hashSet.iterator();
        while (it2.hasNext()) {
            ph4 ph4Var2 = (ph4) map.get((t30) it2.next());
            Objects.requireNonNull(ph4Var2);
            l(ph4Var2);
        }
    }

    public final void f(ph4 ph4Var) {
        synchronized (this.a) {
            try {
                bi4 bi4VarE = ph4Var.e();
                t30 t30Var = new t30(System.identityHashCode(bi4VarE), ph4Var.Z.h0);
                th4 th4VarC = c(bi4VarE);
                Set hashSet = th4VarC != null ? (Set) this.c.get(th4VarC) : new HashSet();
                hashSet.add(t30Var);
                this.b.put(t30Var, ph4Var);
                if (th4VarC == null) {
                    th4 th4Var = new th4(bi4VarE, this);
                    this.c.put(th4Var, hashSet);
                    bi4VarE.g().a(th4Var);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:27:0x003a A[Catch: all -> 0x000b, TryCatch #1 {all -> 0x000b, blocks: (B:4:0x0003, B:6:0x0009, B:10:0x000d, B:12:0x0015, B:28:0x0047, B:29:0x004a, B:13:0x001b, B:15:0x001f, B:16:0x0021, B:18:0x0024, B:23:0x002a, B:24:0x002b, B:25:0x002c, B:27:0x003a, B:17:0x0022), top: B:35:0x0003, inners: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g(bi4 bi4Var) {
        bi4 bi4Var2;
        boolean z;
        synchronized (this.a) {
            try {
                if (d(bi4Var)) {
                    if (this.d.isEmpty()) {
                        this.d.push(bi4Var);
                    } else {
                        wn0 wn0Var = this.e;
                        if (wn0Var != null) {
                            synchronized (wn0Var.b) {
                                z = wn0Var.e;
                            }
                            if (z != 2) {
                                bi4Var2 = (bi4) this.d.peek();
                                if (!bi4Var.equals(bi4Var2)) {
                                    i(bi4Var2);
                                    this.d.remove(bi4Var);
                                    this.d.push(bi4Var);
                                }
                            }
                        } else {
                            bi4Var2 = (bi4) this.d.peek();
                            if (!bi4Var.equals(bi4Var2)) {
                            }
                        }
                    }
                    n(bi4Var);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void h(bi4 bi4Var) {
        synchronized (this.a) {
            try {
                this.d.remove(bi4Var);
                i(bi4Var);
                if (!this.d.isEmpty()) {
                    n((bi4) this.d.peek());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void i(bi4 bi4Var) {
        synchronized (this.a) {
            try {
                th4 th4VarC = c(bi4Var);
                if (th4VarC == null) {
                    return;
                }
                Iterator it = ((Set) this.c.get(th4VarC)).iterator();
                while (it.hasNext()) {
                    ph4 ph4Var = (ph4) this.b.get((t30) it.next());
                    ph4Var.getClass();
                    ph4Var.s();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void j(qc4 qc4Var, HashSet hashSet) {
        synchronized (this.a) {
            try {
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    t30 t30Var = (t30) it.next();
                    if (this.b.containsKey(t30Var)) {
                        ph4 ph4Var = (ph4) this.b.get(t30Var);
                        boolean zIsEmpty = ph4Var.h().isEmpty();
                        ph4Var.t(qc4Var);
                        if (!zIsEmpty && ph4Var.h().isEmpty()) {
                            h(ph4Var.e());
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void k(HashSet hashSet) {
        synchronized (this.a) {
            try {
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    ph4 ph4Var = (ph4) this.b.get((t30) it.next());
                    if (ph4Var != null) {
                        ph4Var.u();
                        h(ph4Var.e());
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void l(ph4 ph4Var) {
        synchronized (this.a) {
            try {
                bi4 bi4VarE = ph4Var.e();
                t30 t30Var = new t30(System.identityHashCode(bi4VarE), ph4Var.Z.h0);
                this.b.remove(t30Var);
                HashSet hashSet = new HashSet();
                for (th4 th4Var : this.c.keySet()) {
                    if (bi4VarE.equals(th4Var.Y)) {
                        Set set = (Set) this.c.get(th4Var);
                        set.remove(t30Var);
                        if (set.isEmpty()) {
                            hashSet.add(th4Var.Y);
                        }
                    }
                }
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    m((bi4) it.next());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void m(bi4 bi4Var) {
        synchronized (this.a) {
            try {
                th4 th4VarC = c(bi4Var);
                if (th4VarC == null) {
                    return;
                }
                h(bi4Var);
                Iterator it = ((Set) this.c.get(th4VarC)).iterator();
                while (it.hasNext()) {
                    this.b.remove((t30) it.next());
                }
                this.c.remove(th4VarC);
                th4VarC.Y.g().f(th4VarC);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void n(bi4 bi4Var) {
        synchronized (this.a) {
            try {
                Iterator it = ((Set) this.c.get(c(bi4Var))).iterator();
                while (it.hasNext()) {
                    ph4 ph4Var = (ph4) this.b.get((t30) it.next());
                    ph4Var.getClass();
                    if (!ph4Var.h().isEmpty()) {
                        ph4Var.v();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
