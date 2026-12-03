package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class tf9 extends y1 {
    public int Z;
    public Object[] h0;
    public boolean i0;

    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r5v3 */
    public tf9(Object[] objArr, int i, int i2, int i3) {
        super(i, i2);
        this.Z = i3;
        Object[] objArr2 = new Object[i3];
        this.h0 = objArr2;
        ?? r5 = i == i2 ? 1 : 0;
        this.i0 = r5;
        objArr2[0] = objArr;
        b(i - r5, 1);
    }

    public final Object a() {
        int i = this.X & 31;
        Object obj = this.h0[this.Z - 1];
        obj.getClass();
        return ((Object[]) obj)[i];
    }

    public final void b(int i, int i2) {
        int i3 = (this.Z - i2) * 5;
        while (i2 < this.Z) {
            Object[] objArr = this.h0;
            Object obj = objArr[i2 - 1];
            obj.getClass();
            objArr[i2] = ((Object[]) obj)[sp8.p(i, i3)];
            i3 -= 5;
            i2++;
        }
    }

    public final void c(int i) {
        int i2 = 0;
        while (sp8.p(this.X, i2) == i) {
            i2 += 5;
        }
        if (i2 > 0) {
            b(this.X, ((this.Z - 1) - (i2 / 5)) + 1);
        }
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            ju1.p();
            return null;
        }
        Object objA = a();
        int i = this.X + 1;
        this.X = i;
        if (i == this.Y) {
            this.i0 = true;
            return objA;
        }
        c(0);
        return objA;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            ju1.p();
            return null;
        }
        this.X--;
        if (this.i0) {
            this.i0 = false;
            return a();
        }
        c(31);
        return a();
    }
}
