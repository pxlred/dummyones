package defpackage;

import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class t98 implements yj8, Map, r44 {
    public s98 X;
    public final h98 Y;
    public final h98 Z;
    public final h98 h0;

    public t98() {
        tb6 tb6Var = tb6.Z;
        z88 z88VarH = g98.h();
        s98 s98Var = new s98(z88VarH.g(), tb6Var);
        if (!(z88VarH instanceof h53)) {
            s98Var.b = new s98(1L, tb6Var);
        }
        this.X = s98Var;
        this.Y = new h98(this, (byte) 0);
        this.Z = new h98(this, (byte) 1);
        this.h0 = new h98(this, (byte) 2);
    }

    public static boolean c(s98 s98Var, int i, tb6 tb6Var) {
        boolean z;
        synchronized (sd0.q) {
            int i2 = s98Var.d;
            if (i2 == i) {
                s98Var.c = tb6Var;
                z = true;
                s98Var.d = i2 + 1;
            } else {
                z = false;
            }
        }
        return z;
    }

    @Override // defpackage.yj8
    public final bk8 a() {
        return this.X;
    }

    @Override // java.util.Map
    public final void clear() {
        z88 z88VarH;
        tb6 tb6Var = ((s98) g98.g(this.X, this)).c;
        tb6 tb6Var2 = tb6.Z;
        if (tb6Var2 != tb6Var) {
            s98 s98Var = this.X;
            synchronized (g98.c) {
                z88VarH = g98.h();
                s98 s98Var2 = (s98) g98.w(s98Var, this, z88VarH);
                synchronized (sd0.q) {
                    s98Var2.c = tb6Var2;
                    s98Var2.d++;
                }
            }
            g98.l(z88VarH, this);
        }
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        return d().c.containsKey(obj);
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        return d().c.containsValue(obj);
    }

    public final s98 d() {
        return (s98) g98.s(this.X, this);
    }

    @Override // defpackage.yj8
    public final void e(bk8 bk8Var) {
        this.X = (s98) bk8Var;
    }

    @Override // java.util.Map
    public final Set entrySet() {
        return this.Y;
    }

    @Override // java.util.Map
    public final Object get(Object obj) {
        return d().c.get(obj);
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return d().c.isEmpty();
    }

    @Override // java.util.Map
    public final Set keySet() {
        return this.Z;
    }

    @Override // java.util.Map
    public final Object put(Object obj, Object obj2) {
        tb6 tb6Var;
        int i;
        Object objPut;
        z88 z88VarH;
        boolean zC;
        do {
            synchronized (sd0.q) {
                s98 s98Var = (s98) g98.g(this.X, this);
                tb6Var = s98Var.c;
                i = s98Var.d;
            }
            tb6Var.getClass();
            vb6 vb6VarB = tb6Var.b();
            objPut = vb6VarB.put(obj, obj2);
            tb6 tb6VarB = vb6VarB.b();
            if (tt3.o0(tb6VarB, tb6Var)) {
                break;
            }
            s98 s98Var2 = this.X;
            synchronized (g98.c) {
                z88VarH = g98.h();
                zC = c((s98) g98.w(s98Var2, this, z88VarH), i, tb6VarB);
            }
            g98.l(z88VarH, this);
        } while (!zC);
        return objPut;
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        tb6 tb6Var;
        int i;
        z88 z88VarH;
        boolean zC;
        do {
            synchronized (sd0.q) {
                s98 s98Var = (s98) g98.g(this.X, this);
                tb6Var = s98Var.c;
                i = s98Var.d;
            }
            tb6Var.getClass();
            vb6 vb6VarB = tb6Var.b();
            vb6VarB.putAll(map);
            tb6 tb6VarB = vb6VarB.b();
            if (tt3.o0(tb6VarB, tb6Var)) {
                return;
            }
            s98 s98Var2 = this.X;
            synchronized (g98.c) {
                z88VarH = g98.h();
                zC = c((s98) g98.w(s98Var2, this, z88VarH), i, tb6VarB);
            }
            g98.l(z88VarH, this);
        } while (!zC);
    }

    @Override // java.util.Map
    public final Object remove(Object obj) {
        tb6 tb6Var;
        int i;
        V vRemove;
        z88 z88VarH;
        boolean zC;
        do {
            synchronized (sd0.q) {
                s98 s98Var = (s98) g98.g(this.X, this);
                tb6Var = s98Var.c;
                i = s98Var.d;
            }
            tb6Var.getClass();
            vb6 vb6VarB = tb6Var.b();
            vRemove = vb6VarB.remove(obj);
            tb6 tb6VarB = vb6VarB.b();
            if (tt3.o0(tb6VarB, tb6Var)) {
                break;
            }
            s98 s98Var2 = this.X;
            synchronized (g98.c) {
                z88VarH = g98.h();
                zC = c((s98) g98.w(s98Var2, this, z88VarH), i, tb6VarB);
            }
            g98.l(z88VarH, this);
        } while (!zC);
        return vRemove;
    }

    @Override // java.util.Map
    public final int size() {
        tb6 tb6Var = d().c;
        tb6Var.getClass();
        return tb6Var.Y;
    }

    public final String toString() {
        return "SnapshotStateMap(value=" + ((s98) g98.g(this.X, this)).c + ")@" + hashCode();
    }

    @Override // java.util.Map
    public final Collection values() {
        return this.h0;
    }
}
