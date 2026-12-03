package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class h98 implements Set, s44 {
    public final t98 X;
    public final /* synthetic */ byte Y;

    public h98(t98 t98Var, byte b) {
        this.Y = b;
        this.X = t98Var;
    }

    private final boolean a(Collection collection) {
        tb6 tb6Var;
        int i;
        z88 z88VarH;
        boolean zC;
        Set setX1 = i81.x1(collection);
        t98 t98Var = this.X;
        boolean z = false;
        do {
            synchronized (sd0.q) {
                s98 s98Var = (s98) g98.g(t98Var.X, t98Var);
                tb6Var = s98Var.c;
                i = s98Var.d;
            }
            tb6Var.getClass();
            vb6 vb6VarB = tb6Var.b();
            Object it = t98Var.Y.iterator();
            while (((s1) it).hasNext()) {
                Map.Entry entry = (Map.Entry) ((xj8) it).next();
                if (!setX1.contains(entry.getKey())) {
                    vb6VarB.remove(entry.getKey());
                    z = true;
                }
            }
            tb6 tb6VarB = vb6VarB.b();
            if (tt3.o0(tb6VarB, tb6Var)) {
                break;
            }
            s98 s98Var2 = t98Var.X;
            synchronized (g98.c) {
                z88VarH = g98.h();
                zC = t98.c((s98) g98.w(s98Var2, t98Var, z88VarH), i, tb6VarB);
            }
            g98.l(z88VarH, t98Var);
        } while (!zC);
        return z;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean add(Object obj) {
        switch (this.Y) {
            case 0:
                sd0.u0();
                throw null;
            case 1:
                sd0.u0();
                throw null;
            default:
                sd0.u0();
                throw null;
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean addAll(Collection collection) {
        switch (this.Y) {
            case 0:
                sd0.u0();
                throw null;
            case 1:
                sd0.u0();
                throw null;
            default:
                sd0.u0();
                throw null;
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final void clear() {
        this.X.clear();
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean contains(Object obj) {
        byte b = this.Y;
        t98 t98Var = this.X;
        switch (b) {
            case 0:
                if (!(obj instanceof Map.Entry) || ((obj instanceof o44) && !(obj instanceof q44))) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                return tt3.o0(t98Var.get(entry.getKey()), entry.getValue());
            case 1:
                return t98Var.containsKey(obj);
            default:
                return t98Var.containsValue(obj);
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean containsAll(Collection collection) {
        byte b = this.Y;
        t98 t98Var = this.X;
        switch (b) {
            case 0:
                Collection collection2 = collection;
                if (!(collection2 instanceof Collection) || !collection2.isEmpty()) {
                    Iterator it = collection2.iterator();
                    while (it.hasNext()) {
                        if (!contains((Map.Entry) it.next())) {
                            break;
                        }
                    }
                }
                break;
            case 1:
                Collection collection3 = collection;
                if (!(collection3 instanceof Collection) || !collection3.isEmpty()) {
                    Iterator it2 = collection3.iterator();
                    while (it2.hasNext()) {
                        if (!t98Var.containsKey(it2.next())) {
                            break;
                        }
                    }
                }
                break;
            default:
                Collection collection4 = collection;
                if (!(collection4 instanceof Collection) || !collection4.isEmpty()) {
                    Iterator it3 = collection4.iterator();
                    while (it3.hasNext()) {
                        if (!t98Var.containsValue(it3.next())) {
                            break;
                        }
                    }
                }
                break;
        }
        return true;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean isEmpty() {
        return this.X.isEmpty();
    }

    @Override // java.util.Set, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        byte b = this.Y;
        t98 t98Var = this.X;
        switch (b) {
            case 0:
                return new xj8(t98Var, ((rm3) t98Var.d().c.entrySet()).iterator(), (byte) 0);
            case 1:
                return new xj8(t98Var, ((rm3) t98Var.d().c.entrySet()).iterator(), (byte) 1);
            default:
                return new xj8(t98Var, ((rm3) t98Var.d().c.entrySet()).iterator(), (byte) 2);
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean remove(Object obj) {
        Object next;
        byte b = this.Y;
        t98 t98Var = this.X;
        switch (b) {
            case 0:
                if (obj instanceof Map.Entry) {
                    if ((!(obj instanceof o44) || (obj instanceof q44)) && t98Var.remove(((Map.Entry) obj).getKey()) != null) {
                        break;
                    }
                }
                break;
            case 1:
                if (t98Var.remove(obj) != null) {
                    break;
                }
                break;
            default:
                Object it = t98Var.Y.iterator();
                while (true) {
                    if (((s1) it).hasNext()) {
                        next = ((xj8) it).next();
                        if (tt3.o0(((Map.Entry) next).getValue(), obj)) {
                        }
                    } else {
                        next = null;
                    }
                }
                Map.Entry entry = (Map.Entry) next;
                if (entry != null) {
                    t98Var.remove(entry.getKey());
                    break;
                }
                break;
        }
        return true;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean removeAll(Collection collection) {
        tb6 tb6Var;
        int i;
        z88 z88VarH;
        boolean zC;
        boolean z = false;
        switch (this.Y) {
            case 0:
                Iterator it = collection.iterator();
                while (true) {
                    boolean z2 = false;
                    while (it.hasNext()) {
                        if (this.X.remove(((Map.Entry) it.next()).getKey()) != null || z2) {
                            z2 = true;
                        }
                    }
                    return z2;
                    break;
                }
            case 1:
                Iterator it2 = collection.iterator();
                while (true) {
                    boolean z3 = false;
                    while (it2.hasNext()) {
                        if (this.X.remove(it2.next()) != null || z3) {
                            z3 = true;
                        }
                    }
                    return z3;
                    break;
                }
                break;
            default:
                Set setX1 = i81.x1(collection);
                t98 t98Var = this.X;
                do {
                    synchronized (sd0.q) {
                        s98 s98Var = (s98) g98.g(t98Var.X, t98Var);
                        tb6Var = s98Var.c;
                        i = s98Var.d;
                    }
                    tb6Var.getClass();
                    vb6 vb6VarB = tb6Var.b();
                    Object it3 = t98Var.Y.iterator();
                    while (((s1) it3).hasNext()) {
                        Map.Entry entry = (Map.Entry) ((xj8) it3).next();
                        if (setX1.contains(entry.getValue())) {
                            vb6VarB.remove(entry.getKey());
                            z = true;
                        }
                    }
                    tb6 tb6VarB = vb6VarB.b();
                    if (!tt3.o0(tb6VarB, tb6Var)) {
                        s98 s98Var2 = t98Var.X;
                        synchronized (g98.c) {
                            z88VarH = g98.h();
                            zC = t98.c((s98) g98.w(s98Var2, t98Var, z88VarH), i, tb6VarB);
                        }
                        g98.l(z88VarH, t98Var);
                    }
                    return z;
                } while (!zC);
                return z;
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean retainAll(Collection collection) {
        tb6 tb6Var;
        int i;
        z88 z88VarH;
        boolean zC;
        tb6 tb6Var2;
        int i2;
        z88 z88VarH2;
        boolean zC2;
        boolean z = false;
        switch (this.Y) {
            case 0:
                Collection<Map.Entry> collection2 = collection;
                int iG0 = r65.g0(j81.r0(collection2, 10));
                if (iG0 < 16) {
                    iG0 = 16;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap(iG0);
                for (Map.Entry entry : collection2) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
                t98 t98Var = this.X;
                do {
                    synchronized (sd0.q) {
                        s98 s98Var = (s98) g98.g(t98Var.X, t98Var);
                        tb6Var = s98Var.c;
                        i = s98Var.d;
                    }
                    tb6Var.getClass();
                    vb6 vb6VarB = tb6Var.b();
                    Object it = t98Var.Y.iterator();
                    while (((s1) it).hasNext()) {
                        Map.Entry entry2 = (Map.Entry) ((xj8) it).next();
                        if (!linkedHashMap.containsKey(entry2.getKey()) || !tt3.o0(linkedHashMap.get(entry2.getKey()), entry2.getValue())) {
                            vb6VarB.remove(entry2.getKey());
                            z = true;
                        }
                    }
                    tb6 tb6VarB = vb6VarB.b();
                    if (!tt3.o0(tb6VarB, tb6Var)) {
                        s98 s98Var2 = t98Var.X;
                        synchronized (g98.c) {
                            z88VarH = g98.h();
                            zC = t98.c((s98) g98.w(s98Var2, t98Var, z88VarH), i, tb6VarB);
                        }
                        g98.l(z88VarH, t98Var);
                    }
                    return z;
                } while (!zC);
                return z;
            case 1:
                return a(collection);
            default:
                Set setX1 = i81.x1(collection);
                t98 t98Var2 = this.X;
                do {
                    synchronized (sd0.q) {
                        s98 s98Var3 = (s98) g98.g(t98Var2.X, t98Var2);
                        tb6Var2 = s98Var3.c;
                        i2 = s98Var3.d;
                    }
                    tb6Var2.getClass();
                    vb6 vb6VarB2 = tb6Var2.b();
                    Object it2 = t98Var2.Y.iterator();
                    while (((s1) it2).hasNext()) {
                        Map.Entry entry3 = (Map.Entry) ((xj8) it2).next();
                        if (!setX1.contains(entry3.getValue())) {
                            vb6VarB2.remove(entry3.getKey());
                            z = true;
                        }
                    }
                    tb6 tb6VarB2 = vb6VarB2.b();
                    if (!tt3.o0(tb6VarB2, tb6Var2)) {
                        s98 s98Var4 = t98Var2.X;
                        synchronized (g98.c) {
                            z88VarH2 = g98.h();
                            zC2 = t98.c((s98) g98.w(s98Var4, t98Var2, z88VarH2), i2, tb6VarB2);
                        }
                        g98.l(z88VarH2, t98Var2);
                    }
                    return z;
                } while (!zC2);
                return z;
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final int size() {
        return this.X.size();
    }

    @Override // java.util.Set, java.util.Collection
    public final Object[] toArray() {
        return l6a.C(this);
    }

    @Override // java.util.Set, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        return l6a.D(this, objArr);
    }
}
