package defpackage;

import java.util.Collection;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class id7 extends im3 {
    public static final id7 m0 = new id7();
    public final transient Object h0;
    public final transient Object[] i0;
    public final transient boolean j0;
    public final transient int k0;
    public final transient id7 l0;

    public id7(int i, Object[] objArr) {
        this.i0 = objArr;
        this.k0 = i;
        this.j0 = false;
        int i2 = i >= 2 ? qm3.i(i) : 0;
        Object objJ = od7.j(objArr, i, i2, 0);
        if (objJ instanceof Object[]) {
            throw ((hm3) ((Object[]) objJ)[2]).a();
        }
        this.h0 = objJ;
        Object objJ2 = od7.j(objArr, i, i2, 1);
        if (objJ2 instanceof Object[]) {
            throw ((hm3) ((Object[]) objJ2)[2]).a();
        }
        this.l0 = new id7(objJ2, objArr, i, this);
    }

    @Override // defpackage.im3
    public final qm3 b() {
        boolean z = this.j0;
        return new ld7(this, this.i0, z ? 1 : 0, this.k0);
    }

    @Override // defpackage.im3
    public final qm3 c() {
        boolean z = this.j0;
        return new md7(this, new nd7(this.i0, z ? 1 : 0, this.k0));
    }

    @Override // defpackage.im3, java.util.Map
    public final Object get(Object obj) {
        Object objK = od7.k(this.h0, this.i0, this.k0, this.j0 ? 1 : 0, obj);
        if (objK == null) {
            return null;
        }
        return objK;
    }

    @Override // defpackage.im3
    /* renamed from: h */
    public final zl3 values() {
        return this.l0.keySet();
    }

    @Override // java.util.Map
    public final int size() {
        return this.k0;
    }

    @Override // defpackage.im3, java.util.Map
    public final Collection values() {
        return this.l0.keySet();
    }

    public id7() {
        this.h0 = null;
        this.i0 = new Object[0];
        this.j0 = false;
        this.k0 = 0;
        this.l0 = this;
    }

    public id7(Object obj, Object[] objArr, int i, id7 id7Var) {
        this.h0 = obj;
        this.i0 = objArr;
        this.j0 = true;
        this.k0 = i;
        this.l0 = id7Var;
    }
}
