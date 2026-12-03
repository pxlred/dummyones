package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class fc6 extends y1 {
    public final Object[] Z;
    public final tf9 h0;

    public fc6(int i, int i2, int i3, Object[] objArr, Object[] objArr2) {
        super(i, i2);
        this.Z = objArr2;
        int i4 = (i2 - 1) & (-32);
        this.h0 = new tf9(objArr, i > i4 ? i4 : i, i4, i3);
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            ju1.p();
            return null;
        }
        tf9 tf9Var = this.h0;
        if (tf9Var.hasNext()) {
            this.X++;
            return tf9Var.next();
        }
        int i = this.X;
        this.X = i + 1;
        return this.Z[i - tf9Var.Y];
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            ju1.p();
            return null;
        }
        int i = this.X;
        tf9 tf9Var = this.h0;
        int i2 = tf9Var.Y;
        if (i <= i2) {
            this.X = i - 1;
            return tf9Var.previous();
        }
        int i3 = i - 1;
        this.X = i3;
        return this.Z[i3 - i2];
    }
}
