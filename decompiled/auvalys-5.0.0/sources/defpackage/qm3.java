package defpackage;

import java.util.Arrays;
import java.util.Collection;
import java.util.Objects;
import java.util.Set;
import java.util.SortedSet;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class qm3 extends zl3 implements Set {
    public static final /* synthetic */ int Z = 0;
    public transient fm3 Y;

    public static int i(int i) {
        int iMax = Math.max(i, 2);
        if (iMax >= 751619276) {
            w02.z("collection too large", iMax < 1073741824);
            return 1073741824;
        }
        int iHighestOneBit = Integer.highestOneBit(iMax - 1) << 1;
        while (iHighestOneBit * 0.7d < iMax) {
            iHighestOneBit <<= 1;
        }
        return iHighestOneBit;
    }

    public static qm3 j(int i, Object... objArr) {
        if (i == 0) {
            return qd7.n0;
        }
        if (i == 1) {
            Object obj = objArr[0];
            Objects.requireNonNull(obj);
            return new b68(obj);
        }
        int i2 = i(i);
        Object[] objArr2 = new Object[i2];
        int i3 = i2 - 1;
        int i4 = 0;
        int i5 = 0;
        for (int i6 = 0; i6 < i; i6++) {
            Object obj2 = objArr[i6];
            if (obj2 == null) {
                w57.e(u06.k(i6, "at index "));
                return null;
            }
            int iHashCode = obj2.hashCode();
            int iA0 = kz7.A0(iHashCode);
            while (true) {
                int i7 = iA0 & i3;
                Object obj3 = objArr2[i7];
                if (obj3 == null) {
                    objArr[i5] = obj2;
                    objArr2[i7] = obj2;
                    i4 += iHashCode;
                    i5++;
                    break;
                }
                if (obj3.equals(obj2)) {
                    break;
                }
                iA0++;
            }
        }
        Arrays.fill(objArr, i5, i, (Object) null);
        if (i5 == 1) {
            Object obj4 = objArr[0];
            Objects.requireNonNull(obj4);
            return new b68(obj4);
        }
        if (i(i5) < i2 / 2) {
            return j(i5, objArr);
        }
        int length = objArr.length;
        if (i5 < (length >> 1) + (length >> 2)) {
            objArr = Arrays.copyOf(objArr, i5);
        }
        return new qd7(i4, i3, i5, objArr, objArr2);
    }

    public static qm3 k(Collection collection) {
        if ((collection instanceof qm3) && !(collection instanceof SortedSet)) {
            qm3 qm3Var = (qm3) collection;
            if (!qm3Var.g()) {
                return qm3Var;
            }
        }
        Object[] array = collection.toArray();
        return j(array.length, array);
    }

    public static qm3 n(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object... objArr) {
        w02.z("the total number of elements must fit in an int", objArr.length <= 2147483641);
        int length = objArr.length + 6;
        Object[] objArr2 = new Object[length];
        objArr2[0] = obj;
        objArr2[1] = obj2;
        objArr2[2] = obj3;
        objArr2[3] = obj4;
        objArr2[4] = obj5;
        objArr2[5] = obj6;
        System.arraycopy(objArr, 0, objArr2, 6, objArr.length);
        return j(length, objArr2);
    }

    @Override // defpackage.zl3
    public fm3 a() {
        fm3 fm3Var = this.Y;
        if (fm3Var != null) {
            return fm3Var;
        }
        fm3 fm3VarL = l();
        this.Y = fm3VarL;
        return fm3VarL;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof qm3) && m() && ((qm3) obj).m() && hashCode() != obj.hashCode()) {
            return false;
        }
        return w02.P(this, obj);
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        return w02.h0(this);
    }

    public fm3 l() {
        Object[] array = toArray(zl3.X);
        xt2 xt2Var = fm3.Y;
        return fm3.i(array.length, array);
    }

    public boolean m() {
        return this instanceof qd7;
    }
}
