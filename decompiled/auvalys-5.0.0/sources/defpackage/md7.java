package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class md7 extends qm3 {
    public final transient im3 h0;
    public final transient nd7 i0;

    public md7(im3 im3Var, nd7 nd7Var) {
        this.h0 = im3Var;
        this.i0 = nd7Var;
    }

    @Override // defpackage.qm3, defpackage.zl3
    public final fm3 a() {
        return this.i0;
    }

    @Override // defpackage.zl3
    public final int b(int i, Object[] objArr) {
        return this.i0.b(i, objArr);
    }

    @Override // defpackage.zl3, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.h0.get(obj) != null;
    }

    @Override // defpackage.zl3
    public final boolean g() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    /* renamed from: h */
    public final jj9 iterator() {
        return this.i0.listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.h0.size();
    }
}
