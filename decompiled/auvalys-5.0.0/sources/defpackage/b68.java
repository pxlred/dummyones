package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class b68 extends qm3 {
    public final transient Object h0;

    public b68(Object obj) {
        obj.getClass();
        this.h0 = obj;
    }

    @Override // defpackage.qm3, defpackage.zl3
    public final fm3 a() {
        return fm3.n(this.h0);
    }

    @Override // defpackage.zl3
    public final int b(int i, Object[] objArr) {
        objArr[i] = this.h0;
        return i + 1;
    }

    @Override // defpackage.zl3, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.h0.equals(obj);
    }

    @Override // defpackage.zl3
    public final boolean g() {
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public final jj9 iterator() {
        return new l14(this.h0);
    }

    @Override // defpackage.qm3, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.h0.hashCode();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return 1;
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        return "[" + this.h0.toString() + ']';
    }
}
