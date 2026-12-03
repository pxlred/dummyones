package defpackage;

import java.util.Arrays;
import java.util.Objects;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class od7 extends im3 {
    public static final od7 k0 = new od7(0, null, new Object[0]);
    public final transient Object h0;
    public final transient Object[] i0;
    public final transient int j0;

    public od7(int i, Object obj, Object[] objArr) {
        this.h0 = obj;
        this.i0 = objArr;
        this.j0 = i;
    }

    public static od7 i(int i, Object[] objArr, yy2 yy2Var) {
        if (i == 0) {
            return k0;
        }
        if (i == 1) {
            Objects.requireNonNull(objArr[0]);
            Objects.requireNonNull(objArr[1]);
            return new od7(1, null, objArr);
        }
        w02.H(i, objArr.length >> 1);
        Object objJ = j(objArr, i, qm3.i(i), 0);
        if (objJ instanceof Object[]) {
            Object[] objArr2 = (Object[]) objJ;
            hm3 hm3Var = (hm3) objArr2[2];
            if (yy2Var == null) {
                throw hm3Var.a();
            }
            yy2Var.h0 = hm3Var;
            Object obj = objArr2[0];
            int iIntValue = ((Integer) objArr2[1]).intValue();
            objArr = Arrays.copyOf(objArr, iIntValue * 2);
            objJ = obj;
            i = iIntValue;
        }
        return new od7(i, objJ, objArr);
    }

    public static Object j(Object[] objArr, int i, int i2, int i3) {
        hm3 hm3Var = null;
        if (i == 1) {
            Objects.requireNonNull(objArr[i3]);
            Objects.requireNonNull(objArr[i3 ^ 1]);
            return null;
        }
        int i4 = i2 - 1;
        int i5 = 0;
        if (i2 <= 128) {
            byte[] bArr = new byte[i2];
            Arrays.fill(bArr, (byte) -1);
            int i6 = 0;
            while (i5 < i) {
                int i7 = (i5 * 2) + i3;
                int i8 = (i6 * 2) + i3;
                Object obj = objArr[i7];
                Objects.requireNonNull(obj);
                Object obj2 = objArr[i7 ^ 1];
                Objects.requireNonNull(obj2);
                int iA0 = kz7.A0(obj.hashCode());
                while (true) {
                    int i9 = iA0 & i4;
                    int i10 = bArr[i9] & 255;
                    if (i10 == 255) {
                        bArr[i9] = (byte) i8;
                        if (i6 < i5) {
                            objArr[i8] = obj;
                            objArr[i8 ^ 1] = obj2;
                        }
                        i6++;
                    } else {
                        if (obj.equals(objArr[i10])) {
                            int i11 = i10 ^ 1;
                            Object obj3 = objArr[i11];
                            Objects.requireNonNull(obj3);
                            hm3Var = new hm3(obj, obj2, obj3);
                            objArr[i11] = obj2;
                            break;
                        }
                        iA0 = i9 + 1;
                    }
                }
                i5++;
            }
            return i6 == i ? bArr : new Object[]{bArr, Integer.valueOf(i6), hm3Var};
        }
        if (i2 <= 32768) {
            short[] sArr = new short[i2];
            Arrays.fill(sArr, (short) -1);
            int i12 = 0;
            while (i5 < i) {
                int i13 = (i5 * 2) + i3;
                int i14 = (i12 * 2) + i3;
                Object obj4 = objArr[i13];
                Objects.requireNonNull(obj4);
                Object obj5 = objArr[i13 ^ 1];
                Objects.requireNonNull(obj5);
                int iA02 = kz7.A0(obj4.hashCode());
                while (true) {
                    int i15 = iA02 & i4;
                    int i16 = sArr[i15] & 65535;
                    if (i16 == 65535) {
                        sArr[i15] = (short) i14;
                        if (i12 < i5) {
                            objArr[i14] = obj4;
                            objArr[i14 ^ 1] = obj5;
                        }
                        i12++;
                    } else {
                        if (obj4.equals(objArr[i16])) {
                            int i17 = i16 ^ 1;
                            Object obj6 = objArr[i17];
                            Objects.requireNonNull(obj6);
                            hm3Var = new hm3(obj4, obj5, obj6);
                            objArr[i17] = obj5;
                            break;
                        }
                        iA02 = i15 + 1;
                    }
                }
                i5++;
            }
            return i12 == i ? sArr : new Object[]{sArr, Integer.valueOf(i12), hm3Var};
        }
        int[] iArr = new int[i2];
        Arrays.fill(iArr, -1);
        int i18 = 0;
        while (i5 < i) {
            int i19 = (i5 * 2) + i3;
            int i20 = (i18 * 2) + i3;
            Object obj7 = objArr[i19];
            Objects.requireNonNull(obj7);
            Object obj8 = objArr[i19 ^ 1];
            Objects.requireNonNull(obj8);
            int iA03 = kz7.A0(obj7.hashCode());
            while (true) {
                int i21 = iA03 & i4;
                int i22 = iArr[i21];
                if (i22 == -1) {
                    iArr[i21] = i20;
                    if (i18 < i5) {
                        objArr[i20] = obj7;
                        objArr[i20 ^ 1] = obj8;
                    }
                    i18++;
                } else {
                    if (obj7.equals(objArr[i22])) {
                        int i23 = i22 ^ 1;
                        Object obj9 = objArr[i23];
                        Objects.requireNonNull(obj9);
                        hm3Var = new hm3(obj7, obj8, obj9);
                        objArr[i23] = obj8;
                        break;
                    }
                    iA03 = i21 + 1;
                }
            }
            i5++;
        }
        return i18 == i ? iArr : new Object[]{iArr, Integer.valueOf(i18), hm3Var};
    }

    public static Object k(Object obj, Object[] objArr, int i, int i2, Object obj2) {
        if (obj2 == null) {
            return null;
        }
        if (i == 1) {
            Object obj3 = objArr[i2];
            Objects.requireNonNull(obj3);
            if (!obj3.equals(obj2)) {
                return null;
            }
            Object obj4 = objArr[i2 ^ 1];
            Objects.requireNonNull(obj4);
            return obj4;
        }
        if (obj == null) {
            return null;
        }
        if (obj instanceof byte[]) {
            byte[] bArr = (byte[]) obj;
            int length = bArr.length - 1;
            int iA0 = kz7.A0(obj2.hashCode());
            while (true) {
                int i3 = iA0 & length;
                int i4 = bArr[i3] & 255;
                if (i4 == 255) {
                    return null;
                }
                if (obj2.equals(objArr[i4])) {
                    return objArr[i4 ^ 1];
                }
                iA0 = i3 + 1;
            }
        } else if (obj instanceof short[]) {
            short[] sArr = (short[]) obj;
            int length2 = sArr.length - 1;
            int iA02 = kz7.A0(obj2.hashCode());
            while (true) {
                int i5 = iA02 & length2;
                int i6 = sArr[i5] & 65535;
                if (i6 == 65535) {
                    return null;
                }
                if (obj2.equals(objArr[i6])) {
                    return objArr[i6 ^ 1];
                }
                iA02 = i5 + 1;
            }
        } else {
            int[] iArr = (int[]) obj;
            int length3 = iArr.length - 1;
            int iA03 = kz7.A0(obj2.hashCode());
            while (true) {
                int i7 = iA03 & length3;
                int i8 = iArr[i7];
                if (i8 == -1) {
                    return null;
                }
                if (obj2.equals(objArr[i8])) {
                    return objArr[i8 ^ 1];
                }
                iA03 = i7 + 1;
            }
        }
    }

    @Override // defpackage.im3
    public final qm3 b() {
        return new ld7(this, this.i0, 0, this.j0);
    }

    @Override // defpackage.im3
    public final qm3 c() {
        return new md7(this, new nd7(this.i0, 0, this.j0));
    }

    @Override // defpackage.im3
    public final zl3 d() {
        return new nd7(this.i0, 1, this.j0);
    }

    @Override // defpackage.im3
    public final boolean f() {
        return false;
    }

    @Override // defpackage.im3, java.util.Map
    public final Object get(Object obj) {
        Object objK = k(this.h0, this.i0, this.j0, 0, obj);
        if (objK == null) {
            return null;
        }
        return objK;
    }

    @Override // java.util.Map
    public final int size() {
        return this.j0;
    }
}
