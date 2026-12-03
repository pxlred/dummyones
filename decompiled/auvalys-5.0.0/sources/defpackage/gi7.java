package defpackage;

import java.util.Arrays;
import java.util.Iterator;
import java.util.RandomAccess;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class gi7 extends x1 implements RandomAccess {
    public final Object[] X;
    public final int Y;
    public int Z;
    public int h0;

    public gi7(int i, Object[] objArr) {
        this.X = objArr;
        if (i < 0) {
            qi0.m(u06.k(i, "ring buffer filled size should not be negative but it is "));
            throw null;
        }
        if (i <= objArr.length) {
            this.Y = objArr.length;
            this.h0 = i;
        } else {
            qi0.l(objArr.length, um2.n("ring buffer filled size: ", i, " cannot be larger than the buffer size: "));
            throw null;
        }
    }

    @Override // defpackage.u0
    public final int a() {
        return this.h0;
    }

    public final void b(int i) {
        if (i < 0) {
            qi0.m(u06.k(i, "n shouldn't be negative but it is "));
            return;
        }
        if (i > this.h0) {
            qi0.l(this.h0, um2.n("n shouldn't be greater than the buffer size: n = ", i, ", size = "));
            return;
        }
        if (i > 0) {
            int i2 = this.Z;
            int i3 = this.Y;
            int i4 = (i2 + i) % i3;
            Object[] objArr = this.X;
            if (i2 > i4) {
                Arrays.fill(objArr, i2, i3, (Object) null);
                Arrays.fill(objArr, 0, i4, (Object) null);
            } else {
                Arrays.fill(objArr, i2, i4, (Object) null);
            }
            this.Z = i4;
            this.h0 -= i;
        }
    }

    @Override // java.util.List
    public final Object get(int i) {
        int i2 = this.h0;
        if (i < 0 || i >= i2) {
            ju1.m(u06.j(i, i2, "index: ", ", size: "));
            return null;
        }
        return this.X[(this.Z + i) % this.Y];
    }

    @Override // defpackage.x1, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return new fi7(this);
    }

    @Override // defpackage.u0, java.util.Collection, java.util.List
    public final Object[] toArray(Object[] objArr) {
        Object[] objArr2;
        objArr.getClass();
        int length = objArr.length;
        int i = this.h0;
        if (length < i) {
            objArr = Arrays.copyOf(objArr, i);
        }
        int i2 = this.h0;
        int i3 = this.Z;
        int i4 = 0;
        int i5 = 0;
        while (true) {
            objArr2 = this.X;
            if (i5 >= i2 || i3 >= this.Y) {
                break;
            }
            objArr[i5] = objArr2[i3];
            i5++;
            i3++;
        }
        while (i5 < i2) {
            objArr[i5] = objArr2[i4];
            i5++;
            i4++;
        }
        if (i2 < objArr.length) {
            objArr[i2] = null;
        }
        return objArr;
    }

    @Override // defpackage.u0, java.util.Collection, java.util.List
    public final Object[] toArray() {
        return toArray(new Object[a()]);
    }
}
