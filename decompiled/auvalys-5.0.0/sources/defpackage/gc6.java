package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class gc6 extends y1 {
    public final ec6 Z;
    public int h0;
    public tf9 i0;
    public int j0;

    public gc6(ec6 ec6Var, int i) {
        super(i, ec6Var.l0);
        this.Z = ec6Var;
        this.h0 = ec6Var.f();
        this.j0 = -1;
        b();
    }

    public final void a() {
        if (this.h0 == this.Z.f()) {
            return;
        }
        qi0.i();
    }

    @Override // defpackage.y1, java.util.ListIterator
    public final void add(Object obj) {
        a();
        int i = this.X;
        ec6 ec6Var = this.Z;
        ec6Var.add(i, obj);
        this.X++;
        this.Y = ec6Var.a();
        this.h0 = ec6Var.f();
        this.j0 = -1;
        b();
    }

    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v6 */
    public final void b() {
        ec6 ec6Var = this.Z;
        Object[] objArr = ec6Var.j0;
        if (objArr == null) {
            this.i0 = null;
            return;
        }
        int i = (ec6Var.l0 - 1) & (-32);
        int i2 = this.X;
        if (i2 > i) {
            i2 = i;
        }
        int i3 = (ec6Var.h0 / 5) + 1;
        tf9 tf9Var = this.i0;
        if (tf9Var == null) {
            this.i0 = new tf9(objArr, i2, i, i3);
            return;
        }
        tf9Var.X = i2;
        tf9Var.Y = i;
        tf9Var.Z = i3;
        Object[] objArr2 = tf9Var.h0;
        if (objArr2.length < i3) {
            objArr2 = new Object[i3];
            tf9Var.h0 = objArr2;
        }
        objArr2[0] = objArr;
        ?? r0 = i2 == i ? 1 : 0;
        tf9Var.i0 = r0;
        tf9Var.b(i2 - r0, 1);
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        a();
        if (!hasNext()) {
            ju1.p();
            return null;
        }
        int i = this.X;
        this.j0 = i;
        tf9 tf9Var = this.i0;
        ec6 ec6Var = this.Z;
        if (tf9Var == null) {
            Object[] objArr = ec6Var.k0;
            this.X = i + 1;
            return objArr[i];
        }
        if (tf9Var.hasNext()) {
            this.X++;
            return tf9Var.next();
        }
        Object[] objArr2 = ec6Var.k0;
        int i2 = this.X;
        this.X = i2 + 1;
        return objArr2[i2 - tf9Var.Y];
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        a();
        if (!hasPrevious()) {
            ju1.p();
            return null;
        }
        int i = this.X;
        this.j0 = i - 1;
        tf9 tf9Var = this.i0;
        ec6 ec6Var = this.Z;
        if (tf9Var == null) {
            Object[] objArr = ec6Var.k0;
            int i2 = i - 1;
            this.X = i2;
            return objArr[i2];
        }
        int i3 = tf9Var.Y;
        if (i <= i3) {
            this.X = i - 1;
            return tf9Var.previous();
        }
        Object[] objArr2 = ec6Var.k0;
        int i4 = i - 1;
        this.X = i4;
        return objArr2[i4 - i3];
    }

    @Override // defpackage.y1, java.util.ListIterator, java.util.Iterator
    public final void remove() {
        a();
        int i = this.j0;
        if (i == -1) {
            w57.m();
            return;
        }
        ec6 ec6Var = this.Z;
        ec6Var.b(i);
        int i2 = this.j0;
        if (i2 < this.X) {
            this.X = i2;
        }
        this.Y = ec6Var.a();
        this.h0 = ec6Var.f();
        this.j0 = -1;
        b();
    }

    @Override // defpackage.y1, java.util.ListIterator
    public final void set(Object obj) {
        a();
        int i = this.j0;
        if (i == -1) {
            w57.m();
            return;
        }
        ec6 ec6Var = this.Z;
        ec6Var.set(i, obj);
        this.h0 = ec6Var.f();
        b();
    }
}
