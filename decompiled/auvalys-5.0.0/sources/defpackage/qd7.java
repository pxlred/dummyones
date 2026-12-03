package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class qd7 extends qm3 {
    public static final Object[] m0;
    public static final qd7 n0;
    public final transient Object[] h0;
    public final transient int i0;
    public final transient Object[] j0;
    public final transient int k0;
    public final transient int l0;

    static {
        Object[] objArr = new Object[0];
        m0 = objArr;
        n0 = new qd7(0, 0, 0, objArr, objArr);
    }

    public qd7(int i, int i2, int i3, Object[] objArr, Object[] objArr2) {
        this.h0 = objArr;
        this.i0 = i;
        this.j0 = objArr2;
        this.k0 = i2;
        this.l0 = i3;
    }

    @Override // defpackage.zl3
    public final int b(int i, Object[] objArr) {
        Object[] objArr2 = this.h0;
        int i2 = this.l0;
        System.arraycopy(objArr2, 0, objArr, i, i2);
        return i + i2;
    }

    @Override // defpackage.zl3
    public final Object[] c() {
        return this.h0;
    }

    @Override // defpackage.zl3, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (obj != null) {
            Object[] objArr = this.j0;
            if (objArr.length != 0) {
                int iB0 = kz7.B0(obj);
                while (true) {
                    int i = iB0 & this.k0;
                    Object obj2 = objArr[i];
                    if (obj2 == null) {
                        return false;
                    }
                    if (obj2.equals(obj)) {
                        return true;
                    }
                    iB0 = i + 1;
                }
            }
        }
        return false;
    }

    @Override // defpackage.zl3
    public final int e() {
        return this.l0;
    }

    @Override // defpackage.zl3
    public final int f() {
        return 0;
    }

    @Override // defpackage.zl3
    public final boolean g() {
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    /* renamed from: h */
    public final jj9 iterator() {
        return a().listIterator(0);
    }

    @Override // defpackage.qm3, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.i0;
    }

    @Override // defpackage.qm3
    public final fm3 l() {
        return fm3.i(this.l0, this.h0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.l0;
    }
}
