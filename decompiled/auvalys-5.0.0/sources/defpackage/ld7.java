package defpackage;

import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ld7 extends qm3 {
    public final transient im3 h0;
    public final transient Object[] i0;
    public final transient boolean j0;
    public final transient int k0;

    /* JADX WARN: Multi-variable type inference failed */
    public ld7(im3 im3Var, Object[] objArr, int i, int i2) {
        this.h0 = im3Var;
        this.i0 = objArr;
        this.j0 = i;
        this.k0 = i2;
    }

    @Override // defpackage.zl3
    public final int b(int i, Object[] objArr) {
        return a().b(i, objArr);
    }

    @Override // defpackage.zl3, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        Object key = entry.getKey();
        Object value = entry.getValue();
        return value != null && value.equals(this.h0.get(key));
    }

    @Override // defpackage.zl3
    public final boolean g() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    /* renamed from: h */
    public final jj9 iterator() {
        return a().listIterator(0);
    }

    @Override // defpackage.qm3
    public final fm3 l() {
        return new kd7(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.k0;
    }
}
