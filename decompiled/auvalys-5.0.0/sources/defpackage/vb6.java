package defpackage;

import java.util.AbstractMap;
import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public class vb6 extends AbstractMap implements Map, r44 {
    public tb6 X;
    public r24 Y = new r24(12);
    public uf9 Z;
    public Object h0;
    public int i0;
    public int j0;

    public vb6(tb6 tb6Var) {
        this.X = tb6Var;
        this.Z = tb6Var.X;
        this.j0 = tb6Var.Y;
    }

    /* renamed from: a */
    public tb6 b() {
        uf9 uf9Var = this.Z;
        tb6 tb6Var = this.X;
        if (uf9Var != tb6Var.X) {
            this.Y = new r24((byte) 12);
            tb6Var = new tb6(this.Z, this.j0);
        }
        this.X = tb6Var;
        return tb6Var;
    }

    public /* bridge */ tb6 b() {
        return b();
    }

    public final void c(int i) {
        this.j0 = i;
        this.i0++;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        this.Z = uf9.e;
        c(0);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        return this.Z.d(obj != null ? obj.hashCode() : 0, 0, obj);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        return new xb6(this, (byte) 0);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object get(Object obj) {
        return this.Z.g(obj != null ? obj.hashCode() : 0, 0, obj);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set keySet() {
        return new xb6(this, (byte) 1);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object put(Object obj, Object obj2) {
        this.h0 = null;
        this.Z = this.Z.l(obj != null ? obj.hashCode() : 0, obj, obj2, 0, this);
        return this.h0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void putAll(Map map) {
        tb6 tb6VarB = null;
        tb6 tb6Var = map instanceof tb6 ? (tb6) map : null;
        if (tb6Var == null) {
            vb6 vb6Var = map instanceof vb6 ? (vb6) map : null;
            if (vb6Var != null) {
                tb6VarB = vb6Var.b();
            }
        } else {
            tb6VarB = tb6Var;
        }
        if (tb6VarB == null) {
            super.putAll(map);
            return;
        }
        q02 q02Var = new q02();
        q02Var.a = 0;
        int i = this.j0;
        this.Z = this.Z.m(tb6VarB.X, 0, q02Var, this);
        int i2 = (tb6VarB.Y + i) - q02Var.a;
        if (i != i2) {
            c(i2);
        }
    }

    @Override // java.util.Map
    public final boolean remove(Object obj, Object obj2) {
        int i = this.j0;
        uf9 uf9VarO = this.Z.o(obj != null ? obj.hashCode() : 0, obj, obj2, 0, this);
        if (uf9VarO == null) {
            uf9VarO = uf9.e;
        }
        this.Z = uf9VarO;
        return i != this.j0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.j0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Collection values() {
        return new c65(this, (byte) 1);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object remove(Object obj) {
        this.h0 = null;
        uf9 uf9VarN = this.Z.n(obj != null ? obj.hashCode() : 0, obj, 0, this);
        if (uf9VarN == null) {
            uf9VarN = uf9.e;
        }
        this.Z = uf9VarN;
        return this.h0;
    }
}
