package defpackage;

import java.io.Serializable;
import java.util.AbstractSet;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Objects;
import java.util.Set;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class vc1 extends AbstractSet implements Serializable {
    public transient Object X;
    public transient int[] Y;
    public transient Object[] Z;
    public transient int h0;
    public transient int i0;

    public static vc1 a(int i) {
        vc1 vc1Var = new vc1();
        w02.z("Expected size must be >= 0", i >= 0);
        vc1Var.h0 = i52.o(i, 1);
        return vc1Var;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean add(Object obj) {
        int iMin;
        char c = 31;
        if (c()) {
            w02.K("Arrays already allocated", c());
            int i = this.h0;
            int iMax = Math.max(i + 1, 2);
            int iHighestOneBit = Integer.highestOneBit(iMax);
            if (iMax > ((int) (1.0d * iHighestOneBit)) && (iHighestOneBit = iHighestOneBit << 1) <= 0) {
                iHighestOneBit = 1073741824;
            }
            int iMax2 = Math.max(4, iHighestOneBit);
            this.X = s38.y0(iMax2);
            this.h0 = s38.M0(this.h0, 32 - Integer.numberOfLeadingZeros(iMax2 - 1), 31);
            this.Y = new int[i];
            this.Z = new Object[i];
        }
        Set setB = b();
        if (setB != null) {
            return setB.add(obj);
        }
        int[] iArrF = f();
        Object[] objArrE = e();
        int i2 = this.i0;
        int i3 = i2 + 1;
        int iB0 = kz7.B0(obj);
        int iG = (1 << (this.h0 & 31)) - 1;
        int i4 = iB0 & iG;
        Object obj2 = this.X;
        Objects.requireNonNull(obj2);
        int iZ0 = s38.Z0(i4, obj2);
        if (iZ0 != 0) {
            int i5 = ~iG;
            int i6 = iB0 & i5;
            int i7 = 0;
            while (true) {
                int i8 = iZ0 - 1;
                int i9 = iArrF[i8];
                char c2 = c;
                if ((i9 & i5) == i6 && n62.v(obj, objArrE[i8])) {
                    return false;
                }
                int i10 = i9 & iG;
                i7++;
                if (i10 != 0) {
                    iZ0 = i10;
                    c = c2;
                } else {
                    if (i7 >= 9) {
                        LinkedHashSet linkedHashSet = new LinkedHashSet(1 << (this.h0 & 31), 1.0f);
                        int i11 = isEmpty() ? -1 : 0;
                        while (i11 >= 0) {
                            linkedHashSet.add(e()[i11]);
                            i11++;
                            if (i11 >= this.i0) {
                                i11 = -1;
                            }
                        }
                        this.X = linkedHashSet;
                        this.Y = null;
                        this.Z = null;
                        this.h0 += 32;
                        return linkedHashSet.add(obj);
                    }
                    if (i3 > iG) {
                        iG = g(iG, s38.N0(iG), iB0, i2);
                    } else {
                        iArrF[i8] = s38.M0(i9, i3, iG);
                    }
                }
            }
        } else if (i3 > iG) {
            iG = g(iG, s38.N0(iG), iB0, i2);
        } else {
            Object obj3 = this.X;
            Objects.requireNonNull(obj3);
            s38.a1(i4, i3, obj3);
        }
        int length = f().length;
        if (i3 > length && (iMin = Math.min(1073741823, (Math.max(1, length >>> 1) + length) | 1)) != length) {
            this.Y = Arrays.copyOf(f(), iMin);
            this.Z = Arrays.copyOf(e(), iMin);
        }
        f()[i2] = s38.M0(iB0, 0, iG);
        e()[i2] = obj;
        this.i0 = i3;
        this.h0 += 32;
        return true;
    }

    public final Set b() {
        Object obj = this.X;
        if (obj instanceof Set) {
            return (Set) obj;
        }
        return null;
    }

    public final boolean c() {
        return this.X == null;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        if (c()) {
            return;
        }
        this.h0 += 32;
        Set setB = b();
        if (setB != null) {
            this.h0 = i52.o(size(), 3);
            setB.clear();
            this.X = null;
            this.i0 = 0;
            return;
        }
        Arrays.fill(e(), 0, this.i0, (Object) null);
        Object obj = this.X;
        Objects.requireNonNull(obj);
        if (obj instanceof byte[]) {
            Arrays.fill((byte[]) obj, (byte) 0);
        } else if (obj instanceof short[]) {
            Arrays.fill((short[]) obj, (short) 0);
        } else {
            Arrays.fill((int[]) obj, 0);
        }
        Arrays.fill(f(), 0, this.i0, 0);
        this.i0 = 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (c()) {
            return false;
        }
        Set setB = b();
        if (setB != null) {
            return setB.contains(obj);
        }
        int iB0 = kz7.B0(obj);
        int i = (1 << (this.h0 & 31)) - 1;
        Object obj2 = this.X;
        Objects.requireNonNull(obj2);
        int iZ0 = s38.Z0(iB0 & i, obj2);
        if (iZ0 == 0) {
            return false;
        }
        int i2 = ~i;
        int i3 = iB0 & i2;
        do {
            int i4 = iZ0 - 1;
            int i5 = f()[i4];
            if ((i5 & i2) == i3 && n62.v(obj, e()[i4])) {
                return true;
            }
            iZ0 = i5 & i;
        } while (iZ0 != 0);
        return false;
    }

    public final Object[] e() {
        Object[] objArr = this.Z;
        Objects.requireNonNull(objArr);
        return objArr;
    }

    public final int[] f() {
        int[] iArr = this.Y;
        Objects.requireNonNull(iArr);
        return iArr;
    }

    public final int g(int i, int i2, int i3, int i4) {
        Object objY0 = s38.y0(i2);
        int i5 = i2 - 1;
        if (i4 != 0) {
            s38.a1(i3 & i5, i4 + 1, objY0);
        }
        Object obj = this.X;
        Objects.requireNonNull(obj);
        int[] iArrF = f();
        for (int i6 = 0; i6 <= i; i6++) {
            int iZ0 = s38.Z0(i6, obj);
            while (iZ0 != 0) {
                int i7 = iZ0 - 1;
                int i8 = iArrF[i7];
                int i9 = ((~i) & i8) | i6;
                int i10 = i9 & i5;
                int iZ02 = s38.Z0(i10, objY0);
                s38.a1(i10, iZ0, objY0);
                iArrF[i7] = s38.M0(i9, iZ02, i5);
                iZ0 = i8 & i;
            }
        }
        this.X = objY0;
        this.h0 = s38.M0(this.h0, 32 - Integer.numberOfLeadingZeros(i5), 31);
        return i5;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean isEmpty() {
        return size() == 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        Set setB = b();
        return setB != null ? setB.iterator() : new uc1(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        int i;
        int i2;
        if (!c()) {
            Set setB = b();
            if (setB != null) {
                return setB.remove(obj);
            }
            int i3 = (1 << (this.h0 & 31)) - 1;
            Object obj2 = this.X;
            Objects.requireNonNull(obj2);
            int iW0 = s38.W0(obj, null, i3, obj2, f(), e(), null);
            if (iW0 != -1) {
                Object obj3 = this.X;
                Objects.requireNonNull(obj3);
                int[] iArrF = f();
                Object[] objArrE = e();
                int size = size();
                int i4 = size - 1;
                if (iW0 < i4) {
                    Object obj4 = objArrE[i4];
                    objArrE[iW0] = obj4;
                    objArrE[i4] = null;
                    iArrF[iW0] = iArrF[i4];
                    iArrF[i4] = 0;
                    int iB0 = kz7.B0(obj4) & i3;
                    int iZ0 = s38.Z0(iB0, obj3);
                    if (iZ0 == size) {
                        s38.a1(iB0, iW0 + 1, obj3);
                    } else {
                        while (true) {
                            i = iZ0 - 1;
                            i2 = iArrF[i];
                            int i5 = i2 & i3;
                            if (i5 == size) {
                                break;
                            }
                            iZ0 = i5;
                        }
                        iArrF[i] = s38.M0(i2, iW0 + 1, i3);
                    }
                } else {
                    objArrE[iW0] = null;
                    iArrF[iW0] = 0;
                }
                this.i0--;
                this.h0 += 32;
                return true;
            }
        }
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        Set setB = b();
        return setB != null ? setB.size() : this.i0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final Object[] toArray(Object[] objArr) {
        if (c()) {
            if (objArr.length > 0) {
                objArr[0] = null;
            }
            return objArr;
        }
        Set setB = b();
        if (setB != null) {
            return setB.toArray(objArr);
        }
        Object[] objArrE = e();
        int i = this.i0;
        w02.I(0, i, objArrE.length);
        if (objArr.length < i) {
            if (objArr.length != 0) {
                objArr = Arrays.copyOf(objArr, 0);
            }
            objArr = Arrays.copyOf(objArr, i);
        } else if (objArr.length > i) {
            objArr[i] = null;
        }
        System.arraycopy(objArrE, 0, objArr, 0, i);
        return objArr;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final Object[] toArray() {
        if (c()) {
            return new Object[0];
        }
        Set setB = b();
        return setB != null ? setB.toArray() : Arrays.copyOf(e(), this.i0);
    }
}
