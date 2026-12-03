package defpackage;

import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import java.io.IOException;
import java.lang.reflect.Field;
import java.nio.charset.Charset;
import java.security.AccessController;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class hi5 implements op7 {
    public static final int[] n = new int[0];
    public static final Unsafe o;
    public final int[] a;
    public final Object[] b;
    public final int c;
    public final int d;
    public final q2 e;
    public final boolean f;
    public final int[] g;
    public final int h;
    public final int i;
    public final gv5 j;
    public final mk4 k;
    public final hj9 l;
    public final g65 m;

    static {
        Unsafe unsafe;
        try {
            unsafe = (Unsafe) AccessController.doPrivileged(new m1((byte) 1));
        } catch (Throwable unused) {
            unsafe = null;
        }
        o = unsafe;
    }

    public hi5(int[] iArr, Object[] objArr, int i, int i2, q2 q2Var, int[] iArr2, int i3, int i4, gv5 gv5Var, mk4 mk4Var, hj9 hj9Var, sm2 sm2Var, g65 g65Var) {
        this.a = iArr;
        this.b = objArr;
        this.c = i;
        this.d = i2;
        this.f = q2Var instanceof l33;
        this.g = iArr2;
        this.h = i3;
        this.i = i4;
        this.j = gv5Var;
        this.k = mk4Var;
        this.l = hj9Var;
        this.e = q2Var;
        this.m = g65Var;
    }

    public static Field F(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException unused) {
            Field[] declaredFields = cls.getDeclaredFields();
            for (Field field : declaredFields) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            throw new RuntimeException("Field " + str + " for " + cls.getName() + " not found. Known fields are " + Arrays.toString(declaredFields));
        }
    }

    public static int I(int i) {
        return (i & 267386880) >>> 20;
    }

    public static boolean p(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof l33) {
            return ((l33) obj).g();
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:124:0x026b  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0272  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0288  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x028b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static hi5 w(o67 o67Var, gv5 gv5Var, mk4 mk4Var, hj9 hj9Var, sm2 sm2Var, g65 g65Var) {
        int i;
        int iCharAt;
        int i2;
        int i3;
        int i4;
        int[] iArr;
        int i5;
        int i6;
        int i7;
        int i8;
        char cCharAt;
        int i9;
        char cCharAt2;
        int i10;
        char cCharAt3;
        int i11;
        char cCharAt4;
        int i12;
        char cCharAt5;
        int i13;
        char cCharAt6;
        int i14;
        char cCharAt7;
        int i15;
        char cCharAt8;
        int i16;
        int i17;
        int i18;
        int[] iArr2;
        int i19;
        int i20;
        Object[] objArr;
        int iObjectFieldOffset;
        int i21;
        int i22;
        int i23;
        int iObjectFieldOffset2;
        int iObjectFieldOffset3;
        Field fieldF;
        char cCharAt9;
        int i24;
        int i25;
        int i26;
        Object obj;
        Field fieldF2;
        Object obj2;
        Field fieldF3;
        int i27;
        char cCharAt10;
        int i28;
        int i29;
        char cCharAt11;
        int i30;
        char cCharAt12;
        int i31;
        char cCharAt13;
        if (!(o67Var instanceof o67)) {
            df5.b();
            return null;
        }
        String str = o67Var.b;
        int length = str.length();
        char c = 55296;
        if (str.charAt(0) >= 55296) {
            int i32 = 1;
            while (true) {
                i = i32 + 1;
                if (str.charAt(i32) < 55296) {
                    break;
                }
                i32 = i;
            }
        } else {
            i = 1;
        }
        int i33 = i + 1;
        int iCharAt2 = str.charAt(i);
        if (iCharAt2 >= 55296) {
            int i34 = iCharAt2 & 8191;
            int i35 = 13;
            while (true) {
                i31 = i33 + 1;
                cCharAt13 = str.charAt(i33);
                if (cCharAt13 < 55296) {
                    break;
                }
                i34 |= (cCharAt13 & 8191) << i35;
                i35 += 13;
                i33 = i31;
            }
            iCharAt2 = i34 | (cCharAt13 << i35);
            i33 = i31;
        }
        if (iCharAt2 == 0) {
            i3 = 0;
            i6 = 0;
            iCharAt = 0;
            i2 = 0;
            i5 = 0;
            i7 = 0;
            iArr = n;
            i4 = 0;
        } else {
            int i36 = i33 + 1;
            int iCharAt3 = str.charAt(i33);
            if (iCharAt3 >= 55296) {
                int i37 = iCharAt3 & 8191;
                int i38 = 13;
                while (true) {
                    i15 = i36 + 1;
                    cCharAt8 = str.charAt(i36);
                    if (cCharAt8 < 55296) {
                        break;
                    }
                    i37 |= (cCharAt8 & 8191) << i38;
                    i38 += 13;
                    i36 = i15;
                }
                iCharAt3 = i37 | (cCharAt8 << i38);
                i36 = i15;
            }
            int i39 = i36 + 1;
            int iCharAt4 = str.charAt(i36);
            if (iCharAt4 >= 55296) {
                int i40 = iCharAt4 & 8191;
                int i41 = 13;
                while (true) {
                    i14 = i39 + 1;
                    cCharAt7 = str.charAt(i39);
                    if (cCharAt7 < 55296) {
                        break;
                    }
                    i40 |= (cCharAt7 & 8191) << i41;
                    i41 += 13;
                    i39 = i14;
                }
                iCharAt4 = i40 | (cCharAt7 << i41);
                i39 = i14;
            }
            int i42 = i39 + 1;
            int iCharAt5 = str.charAt(i39);
            if (iCharAt5 >= 55296) {
                int i43 = iCharAt5 & 8191;
                int i44 = 13;
                while (true) {
                    i13 = i42 + 1;
                    cCharAt6 = str.charAt(i42);
                    if (cCharAt6 < 55296) {
                        break;
                    }
                    i43 |= (cCharAt6 & 8191) << i44;
                    i44 += 13;
                    i42 = i13;
                }
                iCharAt5 = i43 | (cCharAt6 << i44);
                i42 = i13;
            }
            int i45 = i42 + 1;
            int iCharAt6 = str.charAt(i42);
            if (iCharAt6 >= 55296) {
                int i46 = iCharAt6 & 8191;
                int i47 = 13;
                while (true) {
                    i12 = i45 + 1;
                    cCharAt5 = str.charAt(i45);
                    if (cCharAt5 < 55296) {
                        break;
                    }
                    i46 |= (cCharAt5 & 8191) << i47;
                    i47 += 13;
                    i45 = i12;
                }
                iCharAt6 = i46 | (cCharAt5 << i47);
                i45 = i12;
            }
            int i48 = i45 + 1;
            iCharAt = str.charAt(i45);
            if (iCharAt >= 55296) {
                int i49 = iCharAt & 8191;
                int i50 = 13;
                while (true) {
                    i11 = i48 + 1;
                    cCharAt4 = str.charAt(i48);
                    if (cCharAt4 < 55296) {
                        break;
                    }
                    i49 |= (cCharAt4 & 8191) << i50;
                    i50 += 13;
                    i48 = i11;
                }
                iCharAt = i49 | (cCharAt4 << i50);
                i48 = i11;
            }
            int i51 = i48 + 1;
            int iCharAt7 = str.charAt(i48);
            if (iCharAt7 >= 55296) {
                int i52 = iCharAt7 & 8191;
                int i53 = 13;
                while (true) {
                    i10 = i51 + 1;
                    cCharAt3 = str.charAt(i51);
                    if (cCharAt3 < 55296) {
                        break;
                    }
                    i52 |= (cCharAt3 & 8191) << i53;
                    i53 += 13;
                    i51 = i10;
                }
                iCharAt7 = i52 | (cCharAt3 << i53);
                i51 = i10;
            }
            int i54 = i51 + 1;
            int iCharAt8 = str.charAt(i51);
            if (iCharAt8 >= 55296) {
                int i55 = iCharAt8 & 8191;
                int i56 = 13;
                while (true) {
                    i9 = i54 + 1;
                    cCharAt2 = str.charAt(i54);
                    if (cCharAt2 < 55296) {
                        break;
                    }
                    i55 |= (cCharAt2 & 8191) << i56;
                    i56 += 13;
                    i54 = i9;
                }
                iCharAt8 = i55 | (cCharAt2 << i56);
                i54 = i9;
            }
            int i57 = i54 + 1;
            int iCharAt9 = str.charAt(i54);
            if (iCharAt9 >= 55296) {
                int i58 = iCharAt9 & 8191;
                int i59 = 13;
                while (true) {
                    i8 = i57 + 1;
                    cCharAt = str.charAt(i57);
                    if (cCharAt < 55296) {
                        break;
                    }
                    i58 |= (cCharAt & 8191) << i59;
                    i59 += 13;
                    i57 = i8;
                }
                iCharAt9 = i58 | (cCharAt << i59);
                i57 = i8;
            }
            int[] iArr3 = new int[iCharAt9 + iCharAt7 + iCharAt8];
            int i60 = (iCharAt3 * 2) + iCharAt4;
            int i61 = iCharAt7;
            i2 = iCharAt5;
            i3 = i61;
            i4 = iCharAt3;
            i33 = i57;
            iArr = iArr3;
            i5 = iCharAt6;
            i6 = i60;
            i7 = iCharAt9;
        }
        Object[] objArr2 = o67Var.c;
        Class<?> cls = o67Var.a.getClass();
        int[] iArr4 = new int[iCharAt * 3];
        Object[] objArr3 = new Object[iCharAt * 2];
        int i62 = i7 + i3;
        int i63 = i62;
        int i64 = i7;
        int i65 = 0;
        int i66 = 0;
        while (i33 < length) {
            int i67 = i33 + 1;
            int iCharAt10 = str.charAt(i33);
            if (iCharAt10 >= c) {
                int i68 = iCharAt10 & 8191;
                int i69 = i67;
                int i70 = 13;
                while (true) {
                    i30 = i69 + 1;
                    cCharAt12 = str.charAt(i69);
                    if (cCharAt12 < c) {
                        break;
                    }
                    i68 |= (cCharAt12 & 8191) << i70;
                    i70 += 13;
                    i69 = i30;
                }
                iCharAt10 = i68 | (cCharAt12 << i70);
                i16 = i30;
            } else {
                i16 = i67;
            }
            int i71 = i16 + 1;
            int iCharAt11 = str.charAt(i16);
            if (iCharAt11 >= c) {
                int i72 = iCharAt11 & 8191;
                int i73 = i71;
                int i74 = 13;
                while (true) {
                    i29 = i73 + 1;
                    cCharAt11 = str.charAt(i73);
                    i17 = length;
                    if (cCharAt11 < 55296) {
                        break;
                    }
                    i72 |= (cCharAt11 & 8191) << i74;
                    i74 += 13;
                    i73 = i29;
                    length = i17;
                }
                iCharAt11 = i72 | (cCharAt11 << i74);
                i18 = i29;
            } else {
                i17 = length;
                i18 = i71;
            }
            int i75 = iCharAt11 & 255;
            int i76 = iCharAt10;
            if ((iCharAt11 & 1024) != 0) {
                iArr[i65] = i66;
                i65++;
            }
            int i77 = i4;
            Unsafe unsafe = o;
            if (i75 >= 51) {
                int i78 = i18 + 1;
                int iCharAt12 = str.charAt(i18);
                if (iCharAt12 >= 55296) {
                    int i79 = iCharAt12 & 8191;
                    int i80 = i78;
                    int i81 = 13;
                    while (true) {
                        i27 = i80 + 1;
                        cCharAt10 = str.charAt(i80);
                        i28 = i79;
                        if (cCharAt10 < 55296) {
                            break;
                        }
                        i79 = i28 | ((cCharAt10 & 8191) << i81);
                        i81 += 13;
                        i80 = i27;
                    }
                    iCharAt12 = i28 | (cCharAt10 << i81);
                    i25 = i27;
                } else {
                    i25 = i78;
                }
                int i82 = iCharAt12;
                int i83 = i75 - 51;
                int i84 = i25;
                if (i83 == 9 || i83 == 17) {
                    i26 = i6 + 1;
                    objArr3[((i66 / 3) * 2) + 1] = objArr2[i6];
                } else {
                    if (i83 == 12 && (wl1.a(o67Var.a(), 1) || (iCharAt11 & 2048) != 0)) {
                        i26 = i6 + 1;
                        objArr3[((i66 / 3) * 2) + 1] = objArr2[i6];
                    }
                    int i85 = i82 * 2;
                    obj = objArr2[i85];
                    if (obj instanceof Field) {
                        fieldF2 = F(cls, (String) obj);
                        objArr2[i85] = fieldF2;
                    } else {
                        fieldF2 = (Field) obj;
                    }
                    iArr2 = iArr4;
                    i19 = i62;
                    iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldF2);
                    int i86 = i85 + 1;
                    obj2 = objArr2[i86];
                    if (obj2 instanceof Field) {
                        fieldF3 = F(cls, (String) obj2);
                        objArr2[i86] = fieldF3;
                    } else {
                        fieldF3 = (Field) obj2;
                    }
                    iObjectFieldOffset3 = (int) unsafe.objectFieldOffset(fieldF3);
                    objArr = objArr3;
                    i21 = i84;
                    i23 = 0;
                }
                i6 = i26;
                int i852 = i82 * 2;
                obj = objArr2[i852];
                if (obj instanceof Field) {
                }
                iArr2 = iArr4;
                i19 = i62;
                iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldF2);
                int i862 = i852 + 1;
                obj2 = objArr2[i862];
                if (obj2 instanceof Field) {
                }
                iObjectFieldOffset3 = (int) unsafe.objectFieldOffset(fieldF3);
                objArr = objArr3;
                i21 = i84;
                i23 = 0;
            } else {
                iArr2 = iArr4;
                i19 = i62;
                int i87 = i6 + 1;
                Field fieldF4 = F(cls, (String) objArr2[i6]);
                if (i75 == 9 || i75 == 17) {
                    i20 = i87;
                    objArr3[((i66 / 3) * 2) + 1] = fieldF4.getType();
                } else {
                    if (i75 == 27 || i75 == 49) {
                        i24 = i6 + 2;
                        objArr3[((i66 / 3) * 2) + 1] = objArr2[i87];
                    } else if (i75 == 12 || i75 == 30 || i75 == 44) {
                        i20 = i87;
                        if (o67Var.a() == 1 || (iCharAt11 & 2048) != 0) {
                            i24 = i6 + 2;
                            objArr3[((i66 / 3) * 2) + 1] = objArr2[i20];
                        }
                    } else if (i75 == 50) {
                        int i88 = i64 + 1;
                        iArr[i64] = i66;
                        int i89 = (i66 / 3) * 2;
                        i20 = i6 + 2;
                        objArr3[i89] = objArr2[i87];
                        if ((iCharAt11 & 2048) != 0) {
                            objArr3[i89 + 1] = objArr2[i20];
                            i20 = i6 + 3;
                        }
                        i64 = i88;
                    } else {
                        i20 = i87;
                    }
                    i20 = i24;
                }
                int iObjectFieldOffset4 = (int) unsafe.objectFieldOffset(fieldF4);
                if ((iCharAt11 & 4096) == 0 || i75 > 17) {
                    objArr = objArr3;
                    iObjectFieldOffset = 1048575;
                    i21 = i18;
                    i22 = 0;
                } else {
                    int i90 = i18 + 1;
                    int iCharAt13 = str.charAt(i18);
                    if (iCharAt13 >= 55296) {
                        int i91 = iCharAt13 & 8191;
                        int i92 = 13;
                        while (true) {
                            i21 = i90 + 1;
                            cCharAt9 = str.charAt(i90);
                            if (cCharAt9 < 55296) {
                                break;
                            }
                            i91 |= (cCharAt9 & 8191) << i92;
                            i92 += 13;
                            i90 = i21;
                        }
                        iCharAt13 = i91 | (cCharAt9 << i92);
                    } else {
                        i21 = i90;
                    }
                    int i93 = (iCharAt13 / 32) + (i77 * 2);
                    Object obj3 = objArr2[i93];
                    if (obj3 instanceof Field) {
                        fieldF = (Field) obj3;
                    } else {
                        fieldF = F(cls, (String) obj3);
                        objArr2[i93] = fieldF;
                    }
                    objArr = objArr3;
                    iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldF);
                    i22 = iCharAt13 % 32;
                }
                if (i75 < 18 || i75 > 49) {
                    int i94 = iObjectFieldOffset;
                    i23 = i22;
                    iObjectFieldOffset2 = iObjectFieldOffset4;
                    iObjectFieldOffset3 = i94;
                } else {
                    iArr[i63] = iObjectFieldOffset4;
                    int i95 = iObjectFieldOffset;
                    i23 = i22;
                    iObjectFieldOffset2 = iObjectFieldOffset4;
                    iObjectFieldOffset3 = i95;
                    i63++;
                }
                i6 = i20;
            }
            int i96 = i66 + 1;
            iArr2[i66] = i76;
            int i97 = i66 + 2;
            String str2 = str;
            iArr2[i96] = ((iCharAt11 & 512) != 0 ? 536870912 : 0) | ((iCharAt11 & 256) != 0 ? 268435456 : 0) | ((iCharAt11 & 2048) != 0 ? Integer.MIN_VALUE : 0) | (i75 << 20) | iObjectFieldOffset2;
            i66 += 3;
            iArr2[i97] = (i23 << 20) | iObjectFieldOffset3;
            objArr3 = objArr;
            str = str2;
            i33 = i21;
            length = i17;
            i4 = i77;
            iArr4 = iArr2;
            i62 = i19;
            c = 55296;
        }
        return new hi5(iArr4, objArr3, i2, i5, o67Var.a, iArr, i7, i62, gv5Var, mk4Var, hj9Var, sm2Var, g65Var);
    }

    public static long x(int i) {
        return i & 1048575;
    }

    public static int y(long j, Object obj) {
        return ((Integer) sj9.h(j, obj)).intValue();
    }

    public static long z(long j, Object obj) {
        return ((Long) sj9.h(j, obj)).longValue();
    }

    public final int A(int i) {
        if (i < this.c || i > this.d) {
            return -1;
        }
        int[] iArr = this.a;
        int length = (iArr.length / 3) - 1;
        int i2 = 0;
        while (i2 <= length) {
            int i3 = (length + i2) >>> 1;
            int i4 = i3 * 3;
            int i5 = iArr[i4];
            if (i == i5) {
                return i4;
            }
            if (i < i5) {
                length = i3 - 1;
            } else {
                i2 = i3 + 1;
            }
        }
        return -1;
    }

    public final void B(Object obj, long j, h21 h21Var, op7 op7Var, qm2 qm2Var) throws bu3 {
        int iZ;
        this.k.getClass();
        ct3 ct3VarA = mk4.a(j, obj);
        d71 d71Var = (d71) h21Var.i0;
        int i = h21Var.Y;
        if ((i & 7) != 3) {
            throw cu3.b();
        }
        do {
            l33 l33VarI = op7Var.i();
            h21Var.l(l33VarI, op7Var, qm2Var);
            op7Var.b(l33VarI);
            ((vz6) ct3VarA).add(l33VarI);
            if (d71Var.d() || h21Var.h0 != 0) {
                return;
            } else {
                iZ = d71Var.z();
            }
        } while (iZ == i);
        h21Var.h0 = iZ;
    }

    public final void C(Object obj, int i, h21 h21Var, op7 op7Var, qm2 qm2Var) throws cu3 {
        int iZ;
        this.k.getClass();
        ct3 ct3VarA = mk4.a(i & 1048575, obj);
        d71 d71Var = (d71) h21Var.i0;
        int i2 = h21Var.Y;
        if ((i2 & 7) != 2) {
            throw cu3.b();
        }
        do {
            l33 l33VarI = op7Var.i();
            h21Var.m(l33VarI, op7Var, qm2Var);
            op7Var.b(l33VarI);
            ((vz6) ct3VarA).add(l33VarI);
            if (d71Var.d() || h21Var.h0 != 0) {
                return;
            } else {
                iZ = d71Var.z();
            }
        } while (iZ == i2);
        h21Var.h0 = iZ;
    }

    public final void D(int i, h21 h21Var, Object obj) throws bu3 {
        if ((536870912 & i) != 0) {
            h21Var.G(2);
            sj9.o(obj, i & 1048575, ((d71) h21Var.i0).y());
        } else if (!this.f) {
            sj9.o(obj, i & 1048575, h21Var.o());
        } else {
            h21Var.G(2);
            sj9.o(obj, i & 1048575, ((d71) h21Var.i0).x());
        }
    }

    public final void E(int i, h21 h21Var, Object obj) throws bu3 {
        boolean z = (536870912 & i) != 0;
        mk4 mk4Var = this.k;
        if (z) {
            mk4Var.getClass();
            h21Var.C(mk4.a(i & 1048575, obj), true);
        } else {
            mk4Var.getClass();
            h21Var.C(mk4.a(i & 1048575, obj), false);
        }
    }

    public final void G(int i, Object obj) {
        int i2 = this.a[i + 2];
        long j = 1048575 & i2;
        if (j == 1048575) {
            return;
        }
        sj9.m((1 << (i2 >>> 20)) | sj9.f(j, obj), j, obj);
    }

    public final void H(int i, int i2, Object obj) {
        sj9.m(i, this.a[i2 + 2] & 1048575, obj);
    }

    public final int J(int i) {
        return this.a[i + 1];
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0025  */
    @Override // defpackage.op7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj, Object obj2) {
        Object obj3;
        if (!p(obj)) {
            w57.g("Mutating immutable message: ", obj);
            return;
        }
        obj2.getClass();
        int i = 0;
        while (true) {
            int[] iArr = this.a;
            if (i >= iArr.length) {
                pp7.k(this.l, obj, obj2);
                return;
            }
            int iJ = J(i);
            long j = 1048575 & iJ;
            int i2 = iArr[i];
            switch (I(iJ)) {
                case 0:
                    if (!n(i, obj2)) {
                        obj3 = obj;
                        break;
                    } else {
                        df1 df1Var = sj9.c;
                        obj3 = obj;
                        df1Var.o(obj3, j, df1Var.h(j, obj2));
                        G(i, obj3);
                        break;
                    }
                case 1:
                    if (n(i, obj2)) {
                        df1 df1Var2 = sj9.c;
                        df1Var2.p(obj, j, df1Var2.i(j, obj2));
                        G(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 2:
                    if (n(i, obj2)) {
                        sj9.n(obj, j, sj9.g(j, obj2));
                        G(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 3:
                    if (n(i, obj2)) {
                        sj9.n(obj, j, sj9.g(j, obj2));
                        G(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 4:
                    if (n(i, obj2)) {
                        sj9.m(sj9.f(j, obj2), j, obj);
                        G(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 5:
                    if (n(i, obj2)) {
                        sj9.n(obj, j, sj9.g(j, obj2));
                        G(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 6:
                    if (n(i, obj2)) {
                        sj9.m(sj9.f(j, obj2), j, obj);
                        G(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 7:
                    if (n(i, obj2)) {
                        df1 df1Var3 = sj9.c;
                        df1Var3.m(obj, j, df1Var3.g(j, obj2));
                        G(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 8:
                    if (n(i, obj2)) {
                        sj9.o(obj, j, sj9.h(j, obj2));
                        G(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 9:
                    s(obj, obj2, i);
                    obj3 = obj;
                    break;
                case DictionaryEntry.BASE_FORM /* 10 */:
                    if (n(i, obj2)) {
                        sj9.o(obj, j, sj9.h(j, obj2));
                        G(i, obj);
                    }
                    obj3 = obj;
                    break;
                case DictionaryEntry.READING /* 11 */:
                    if (n(i, obj2)) {
                        sj9.m(sj9.f(j, obj2), j, obj);
                        G(i, obj);
                    }
                    obj3 = obj;
                    break;
                case DictionaryEntry.PRONUNCIATION /* 12 */:
                    if (n(i, obj2)) {
                        sj9.m(sj9.f(j, obj2), j, obj);
                        G(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 13:
                    if (n(i, obj2)) {
                        sj9.m(sj9.f(j, obj2), j, obj);
                        G(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 14:
                    if (n(i, obj2)) {
                        sj9.n(obj, j, sj9.g(j, obj2));
                        G(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 15:
                    if (n(i, obj2)) {
                        sj9.m(sj9.f(j, obj2), j, obj);
                        G(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 16:
                    if (n(i, obj2)) {
                        sj9.n(obj, j, sj9.g(j, obj2));
                        G(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 17:
                    s(obj, obj2, i);
                    obj3 = obj;
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    this.k.getClass();
                    ct3 ct3VarC = (ct3) sj9.h(j, obj);
                    ct3 ct3Var = (ct3) sj9.h(j, obj2);
                    int i3 = ((vz6) ct3VarC).Z;
                    int i4 = ((vz6) ct3Var).Z;
                    if (i3 > 0 && i4 > 0) {
                        if (!((vz6) ct3VarC).X) {
                            ct3VarC = ((vz6) ct3VarC).c(i4 + i3);
                        }
                        ((vz6) ct3VarC).addAll(ct3Var);
                    }
                    if (i3 > 0) {
                        ct3Var = ct3VarC;
                    }
                    sj9.o(obj, j, ct3Var);
                    obj3 = obj;
                    break;
                case 50:
                    Class cls = pp7.a;
                    Object objH = sj9.h(j, obj);
                    Object objH2 = sj9.h(j, obj2);
                    this.m.getClass();
                    sj9.o(obj, j, g65.a(objH, objH2));
                    obj3 = obj;
                    break;
                case 51:
                case 52:
                case 53:
                case 54:
                case 55:
                case 56:
                case 57:
                case 58:
                case 59:
                    if (q(i2, i, obj2)) {
                        sj9.o(obj, j, sj9.h(j, obj2));
                        H(i2, i, obj);
                    }
                    obj3 = obj;
                    break;
                case 60:
                    t(obj, obj2, i);
                    obj3 = obj;
                    break;
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                    if (q(i2, i, obj2)) {
                        sj9.o(obj, j, sj9.h(j, obj2));
                        H(i2, i, obj);
                    }
                    obj3 = obj;
                    break;
                case 68:
                    t(obj, obj2, i);
                    obj3 = obj;
                    break;
            }
            i += 3;
            obj = obj3;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x007c  */
    @Override // defpackage.op7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(Object obj) {
        if (p(obj)) {
            if (obj instanceof l33) {
                l33 l33Var = (l33) obj;
                l33Var.k(Integer.MAX_VALUE);
                l33Var.memoizedHashCode = 0;
                l33Var.h();
            }
            int[] iArr = this.a;
            int length = iArr.length;
            for (int i = 0; i < length; i += 3) {
                int iJ = J(i);
                long j = 1048575 & iJ;
                int I = I(iJ);
                Unsafe unsafe = o;
                if (I != 9) {
                    if (I != 60 && I != 68) {
                        switch (I) {
                            case 18:
                            case 19:
                            case 20:
                            case 21:
                            case 22:
                            case 23:
                            case 24:
                            case 25:
                            case 26:
                            case 27:
                            case 28:
                            case 29:
                            case 30:
                            case 31:
                            case 32:
                            case 33:
                            case 34:
                            case 35:
                            case 36:
                            case 37:
                            case 38:
                            case 39:
                            case 40:
                            case 41:
                            case 42:
                            case 43:
                            case 44:
                            case 45:
                            case 46:
                            case 47:
                            case 48:
                            case 49:
                                this.k.getClass();
                                vz6 vz6Var = (vz6) ((ct3) sj9.h(j, obj));
                                if (vz6Var.X) {
                                    vz6Var.X = false;
                                    break;
                                } else {
                                    break;
                                }
                            case 50:
                                Object object = unsafe.getObject(obj, j);
                                if (object != null) {
                                    this.m.getClass();
                                    ((f65) object).X = false;
                                    unsafe.putObject(obj, j, object);
                                    break;
                                } else {
                                    break;
                                }
                        }
                    } else if (q(iArr[i], i, obj)) {
                        m(i).b(unsafe.getObject(obj, j));
                    }
                } else if (n(i, obj)) {
                    m(i).b(unsafe.getObject(obj, j));
                }
            }
            this.l.getClass();
            gj9 gj9Var = ((l33) obj).unknownFields;
            if (gj9Var.e) {
                gj9Var.e = false;
            }
        }
    }

    @Override // defpackage.op7
    public final boolean c(Object obj) {
        int i;
        int i2;
        int i3;
        int i4 = 1048575;
        int i5 = 0;
        int i6 = 0;
        while (i6 < this.h) {
            int i7 = this.g[i6];
            int[] iArr = this.a;
            int i8 = iArr[i7];
            int iJ = J(i7);
            int i9 = iArr[i7 + 2];
            int i10 = i9 & 1048575;
            int i11 = 1 << (i9 >>> 20);
            if (i10 != i4) {
                if (i10 != 1048575) {
                    i5 = o.getInt(obj, i10);
                }
                i2 = i7;
                i3 = i5;
                i = i10;
            } else {
                int i12 = i5;
                i = i4;
                i2 = i7;
                i3 = i12;
            }
            if ((268435456 & iJ) == 0 || o(obj, i2, i, i3, i11)) {
                int I = I(iJ);
                if (I != 9 && I != 17) {
                    if (I != 27) {
                        if (I == 60 || I == 68) {
                            if (!q(i8, i2, obj) || m(i2).c(sj9.h(iJ & 1048575, obj))) {
                                i6++;
                                i4 = i;
                                i5 = i3;
                            }
                        } else if (I != 49) {
                            if (I != 50) {
                                continue;
                            } else {
                                Object objH = sj9.h(iJ & 1048575, obj);
                                this.m.getClass();
                                f65 f65Var = (f65) objH;
                                if (f65Var.isEmpty()) {
                                    continue;
                                } else {
                                    if (((f1a) ((e65) this.b[(i2 / 3) * 2]).a.Z).X != g1a.m0) {
                                        continue;
                                    } else {
                                        op7 op7VarA = null;
                                        for (Object obj2 : f65Var.values()) {
                                            if (op7VarA == null) {
                                                op7VarA = uz6.c.a(obj2.getClass());
                                            }
                                            if (!op7VarA.c(obj2)) {
                                            }
                                        }
                                    }
                                }
                            }
                            i6++;
                            i4 = i;
                            i5 = i3;
                        }
                    }
                    List list = (List) sj9.h(iJ & 1048575, obj);
                    if (list.isEmpty()) {
                        continue;
                    } else {
                        op7 op7VarM = m(i2);
                        for (int i13 = 0; i13 < list.size(); i13++) {
                            if (op7VarM.c(list.get(i13))) {
                            }
                        }
                    }
                    i6++;
                    i4 = i;
                    i5 = i3;
                } else if (!o(obj, i2, i, i3, i11) || m(i2).c(sj9.h(iJ & 1048575, obj))) {
                    i6++;
                    i4 = i;
                    i5 = i3;
                }
            }
            return false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x003b  */
    @Override // defpackage.op7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean d(l33 l33Var, l33 l33Var2) {
        int[] iArr = this.a;
        int length = iArr.length;
        int i = 0;
        while (true) {
            boolean zL = true;
            if (i < length) {
                int iJ = J(i);
                long j = iJ & 1048575;
                switch (I(iJ)) {
                    case 0:
                        if (j(l33Var, l33Var2, i)) {
                            df1 df1Var = sj9.c;
                            if (Double.doubleToLongBits(df1Var.h(j, l33Var)) != Double.doubleToLongBits(df1Var.h(j, l33Var2))) {
                                zL = false;
                                break;
                            }
                        }
                        break;
                    case 1:
                        if (j(l33Var, l33Var2, i)) {
                            df1 df1Var2 = sj9.c;
                            if (Float.floatToIntBits(df1Var2.i(j, l33Var)) != Float.floatToIntBits(df1Var2.i(j, l33Var2))) {
                            }
                        }
                        break;
                    case 2:
                        if (!j(l33Var, l33Var2, i) || sj9.g(j, l33Var) != sj9.g(j, l33Var2)) {
                        }
                        break;
                    case 3:
                        if (!j(l33Var, l33Var2, i) || sj9.g(j, l33Var) != sj9.g(j, l33Var2)) {
                        }
                        break;
                    case 4:
                        if (!j(l33Var, l33Var2, i) || sj9.f(j, l33Var) != sj9.f(j, l33Var2)) {
                        }
                        break;
                    case 5:
                        if (!j(l33Var, l33Var2, i) || sj9.g(j, l33Var) != sj9.g(j, l33Var2)) {
                        }
                        break;
                    case 6:
                        if (!j(l33Var, l33Var2, i) || sj9.f(j, l33Var) != sj9.f(j, l33Var2)) {
                        }
                        break;
                    case 7:
                        if (j(l33Var, l33Var2, i)) {
                            df1 df1Var3 = sj9.c;
                            if (df1Var3.g(j, l33Var) != df1Var3.g(j, l33Var2)) {
                            }
                        }
                        break;
                    case 8:
                        if (!j(l33Var, l33Var2, i) || !pp7.l(sj9.h(j, l33Var), sj9.h(j, l33Var2))) {
                        }
                        break;
                    case 9:
                        if (!j(l33Var, l33Var2, i) || !pp7.l(sj9.h(j, l33Var), sj9.h(j, l33Var2))) {
                        }
                        break;
                    case DictionaryEntry.BASE_FORM /* 10 */:
                        if (!j(l33Var, l33Var2, i) || !pp7.l(sj9.h(j, l33Var), sj9.h(j, l33Var2))) {
                        }
                        break;
                    case DictionaryEntry.READING /* 11 */:
                        if (!j(l33Var, l33Var2, i) || sj9.f(j, l33Var) != sj9.f(j, l33Var2)) {
                        }
                        break;
                    case DictionaryEntry.PRONUNCIATION /* 12 */:
                        if (!j(l33Var, l33Var2, i) || sj9.f(j, l33Var) != sj9.f(j, l33Var2)) {
                        }
                        break;
                    case 13:
                        if (!j(l33Var, l33Var2, i) || sj9.f(j, l33Var) != sj9.f(j, l33Var2)) {
                        }
                        break;
                    case 14:
                        if (!j(l33Var, l33Var2, i) || sj9.g(j, l33Var) != sj9.g(j, l33Var2)) {
                        }
                        break;
                    case 15:
                        if (!j(l33Var, l33Var2, i) || sj9.f(j, l33Var) != sj9.f(j, l33Var2)) {
                        }
                        break;
                    case 16:
                        if (!j(l33Var, l33Var2, i) || sj9.g(j, l33Var) != sj9.g(j, l33Var2)) {
                        }
                        break;
                    case 17:
                        if (!j(l33Var, l33Var2, i) || !pp7.l(sj9.h(j, l33Var), sj9.h(j, l33Var2))) {
                        }
                        break;
                    case 18:
                    case 19:
                    case 20:
                    case 21:
                    case 22:
                    case 23:
                    case 24:
                    case 25:
                    case 26:
                    case 27:
                    case 28:
                    case 29:
                    case 30:
                    case 31:
                    case 32:
                    case 33:
                    case 34:
                    case 35:
                    case 36:
                    case 37:
                    case 38:
                    case 39:
                    case 40:
                    case 41:
                    case 42:
                    case 43:
                    case 44:
                    case 45:
                    case 46:
                    case 47:
                    case 48:
                    case 49:
                        zL = pp7.l(sj9.h(j, l33Var), sj9.h(j, l33Var2));
                        break;
                    case 50:
                        zL = pp7.l(sj9.h(j, l33Var), sj9.h(j, l33Var2));
                        break;
                    case 51:
                    case 52:
                    case 53:
                    case 54:
                    case 55:
                    case 56:
                    case 57:
                    case 58:
                    case 59:
                    case 60:
                    case 61:
                    case 62:
                    case 63:
                    case 64:
                    case 65:
                    case 66:
                    case 67:
                    case 68:
                        long j2 = iArr[i + 2] & 1048575;
                        if (sj9.f(j2, l33Var) != sj9.f(j2, l33Var2) || !pp7.l(sj9.h(j, l33Var), sj9.h(j, l33Var2))) {
                        }
                        break;
                }
                if (zL) {
                    i += 3;
                }
            } else {
                this.l.getClass();
                if (l33Var.unknownFields.equals(l33Var2.unknownFields)) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x00d7 A[PHI: r3
      0x00d7: PHI (r3v32 int) = (r3v10 int), (r3v33 int) binds: [B:83:0x01f0, B:41:0x00d5] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // defpackage.op7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int e(l33 l33Var) {
        int i;
        int iB;
        int i2;
        int[] iArr = this.a;
        int length = iArr.length;
        int i3 = 0;
        for (int i4 = 0; i4 < length; i4 += 3) {
            int iJ = J(i4);
            int i5 = iArr[i4];
            long j = 1048575 & iJ;
            int i6 = 1237;
            int iHashCode = 37;
            switch (I(iJ)) {
                case 0:
                    i = i3 * 53;
                    iB = dt3.b(Double.doubleToLongBits(sj9.c.h(j, l33Var)));
                    i3 = iB + i;
                    break;
                case 1:
                    i = i3 * 53;
                    iB = Float.floatToIntBits(sj9.c.i(j, l33Var));
                    i3 = iB + i;
                    break;
                case 2:
                    i = i3 * 53;
                    iB = dt3.b(sj9.g(j, l33Var));
                    i3 = iB + i;
                    break;
                case 3:
                    i = i3 * 53;
                    iB = dt3.b(sj9.g(j, l33Var));
                    i3 = iB + i;
                    break;
                case 4:
                    i = i3 * 53;
                    iB = sj9.f(j, l33Var);
                    i3 = iB + i;
                    break;
                case 5:
                    i = i3 * 53;
                    iB = dt3.b(sj9.g(j, l33Var));
                    i3 = iB + i;
                    break;
                case 6:
                    i = i3 * 53;
                    iB = sj9.f(j, l33Var);
                    i3 = iB + i;
                    break;
                case 7:
                    i2 = i3 * 53;
                    boolean zG = sj9.c.g(j, l33Var);
                    Charset charset = dt3.a;
                    if (zG) {
                        i6 = 1231;
                    }
                    i3 = i6 + i2;
                    break;
                case 8:
                    i = i3 * 53;
                    iB = ((String) sj9.h(j, l33Var)).hashCode();
                    i3 = iB + i;
                    break;
                case 9:
                    Object objH = sj9.h(j, l33Var);
                    if (objH != null) {
                        iHashCode = objH.hashCode();
                    }
                    i3 = (i3 * 53) + iHashCode;
                    break;
                case DictionaryEntry.BASE_FORM /* 10 */:
                    i = i3 * 53;
                    iB = sj9.h(j, l33Var).hashCode();
                    i3 = iB + i;
                    break;
                case DictionaryEntry.READING /* 11 */:
                    i = i3 * 53;
                    iB = sj9.f(j, l33Var);
                    i3 = iB + i;
                    break;
                case DictionaryEntry.PRONUNCIATION /* 12 */:
                    i = i3 * 53;
                    iB = sj9.f(j, l33Var);
                    i3 = iB + i;
                    break;
                case 13:
                    i = i3 * 53;
                    iB = sj9.f(j, l33Var);
                    i3 = iB + i;
                    break;
                case 14:
                    i = i3 * 53;
                    iB = dt3.b(sj9.g(j, l33Var));
                    i3 = iB + i;
                    break;
                case 15:
                    i = i3 * 53;
                    iB = sj9.f(j, l33Var);
                    i3 = iB + i;
                    break;
                case 16:
                    i = i3 * 53;
                    iB = dt3.b(sj9.g(j, l33Var));
                    i3 = iB + i;
                    break;
                case 17:
                    Object objH2 = sj9.h(j, l33Var);
                    if (objH2 != null) {
                        iHashCode = objH2.hashCode();
                    }
                    i3 = (i3 * 53) + iHashCode;
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    i = i3 * 53;
                    iB = sj9.h(j, l33Var).hashCode();
                    i3 = iB + i;
                    break;
                case 50:
                    i = i3 * 53;
                    iB = sj9.h(j, l33Var).hashCode();
                    i3 = iB + i;
                    break;
                case 51:
                    if (q(i5, i4, l33Var)) {
                        i = i3 * 53;
                        iB = dt3.b(Double.doubleToLongBits(((Double) sj9.h(j, l33Var)).doubleValue()));
                        i3 = iB + i;
                        break;
                    } else {
                        break;
                    }
                case 52:
                    if (q(i5, i4, l33Var)) {
                        i = i3 * 53;
                        iB = Float.floatToIntBits(((Float) sj9.h(j, l33Var)).floatValue());
                        i3 = iB + i;
                        break;
                    } else {
                        break;
                    }
                case 53:
                    if (q(i5, i4, l33Var)) {
                        i = i3 * 53;
                        iB = dt3.b(z(j, l33Var));
                        i3 = iB + i;
                        break;
                    } else {
                        break;
                    }
                case 54:
                    if (q(i5, i4, l33Var)) {
                        i = i3 * 53;
                        iB = dt3.b(z(j, l33Var));
                        i3 = iB + i;
                        break;
                    } else {
                        break;
                    }
                case 55:
                    if (q(i5, i4, l33Var)) {
                        i = i3 * 53;
                        iB = y(j, l33Var);
                        i3 = iB + i;
                        break;
                    } else {
                        break;
                    }
                case 56:
                    if (q(i5, i4, l33Var)) {
                        i = i3 * 53;
                        iB = dt3.b(z(j, l33Var));
                        i3 = iB + i;
                        break;
                    } else {
                        break;
                    }
                case 57:
                    if (q(i5, i4, l33Var)) {
                        i = i3 * 53;
                        iB = y(j, l33Var);
                        i3 = iB + i;
                        break;
                    } else {
                        break;
                    }
                case 58:
                    if (q(i5, i4, l33Var)) {
                        i2 = i3 * 53;
                        boolean zBooleanValue = ((Boolean) sj9.h(j, l33Var)).booleanValue();
                        Charset charset2 = dt3.a;
                        if (zBooleanValue) {
                        }
                        i3 = i6 + i2;
                        break;
                    } else {
                        break;
                    }
                    break;
                case 59:
                    if (q(i5, i4, l33Var)) {
                        i = i3 * 53;
                        iB = ((String) sj9.h(j, l33Var)).hashCode();
                        i3 = iB + i;
                        break;
                    } else {
                        break;
                    }
                case 60:
                    if (q(i5, i4, l33Var)) {
                        i = i3 * 53;
                        iB = sj9.h(j, l33Var).hashCode();
                        i3 = iB + i;
                        break;
                    } else {
                        break;
                    }
                case 61:
                    if (q(i5, i4, l33Var)) {
                        i = i3 * 53;
                        iB = sj9.h(j, l33Var).hashCode();
                        i3 = iB + i;
                        break;
                    } else {
                        break;
                    }
                case 62:
                    if (q(i5, i4, l33Var)) {
                        i = i3 * 53;
                        iB = y(j, l33Var);
                        i3 = iB + i;
                        break;
                    } else {
                        break;
                    }
                case 63:
                    if (q(i5, i4, l33Var)) {
                        i = i3 * 53;
                        iB = y(j, l33Var);
                        i3 = iB + i;
                        break;
                    } else {
                        break;
                    }
                case 64:
                    if (q(i5, i4, l33Var)) {
                        i = i3 * 53;
                        iB = y(j, l33Var);
                        i3 = iB + i;
                        break;
                    } else {
                        break;
                    }
                case 65:
                    if (q(i5, i4, l33Var)) {
                        i = i3 * 53;
                        iB = dt3.b(z(j, l33Var));
                        i3 = iB + i;
                        break;
                    } else {
                        break;
                    }
                case 66:
                    if (q(i5, i4, l33Var)) {
                        i = i3 * 53;
                        iB = y(j, l33Var);
                        i3 = iB + i;
                        break;
                    } else {
                        break;
                    }
                case 67:
                    if (q(i5, i4, l33Var)) {
                        i = i3 * 53;
                        iB = dt3.b(z(j, l33Var));
                        i3 = iB + i;
                        break;
                    } else {
                        break;
                    }
                case 68:
                    if (q(i5, i4, l33Var)) {
                        i = i3 * 53;
                        iB = sj9.h(j, l33Var).hashCode();
                        i3 = iB + i;
                        break;
                    } else {
                        break;
                    }
            }
        }
        this.l.getClass();
        return l33Var.unknownFields.hashCode() + (i3 * 53);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // defpackage.op7
    public final void f(Object obj, n85 n85Var) throws IOException {
        int i;
        int i2;
        int i3;
        boolean z;
        hi5 hi5Var = this;
        n85Var.getClass();
        f71 f71Var = (f71) n85Var.Y;
        int[] iArr = hi5Var.a;
        int length = iArr.length;
        int i4 = 1048575;
        int i5 = 1048575;
        int i6 = 0;
        int i7 = 0;
        while (i6 < length) {
            int iJ = hi5Var.J(i6);
            int i8 = iArr[i6];
            int I = I(iJ);
            Unsafe unsafe = o;
            if (I <= 17) {
                int i9 = iArr[i6 + 2];
                i = 1;
                int i10 = i9 & i4;
                if (i10 != i5) {
                    i7 = i10 == i4 ? 0 : unsafe.getInt(obj, i10);
                    i5 = i10;
                }
                int i11 = 1 << (i9 >>> 20);
                i2 = iJ;
                i3 = i11;
            } else {
                i = 1;
                i2 = iJ;
                i3 = 0;
            }
            long j = i2 & i4;
            switch (I) {
                case 0:
                    if (hi5Var.o(obj, i6, i5, i7, i3)) {
                        f71Var.t(i8, Double.doubleToRawLongBits(sj9.c.h(j, obj)));
                        break;
                    } else {
                        break;
                    }
                case 1:
                    if (hi5Var.o(obj, i6, i5, i7, i3)) {
                        f71Var.r(i8, Float.floatToRawIntBits(sj9.c.i(j, obj)));
                    }
                    hi5Var = this;
                    break;
                case 2:
                    if (hi5Var.o(obj, i6, i5, i7, i3)) {
                        f71Var.E(i8, unsafe.getLong(obj, j));
                    }
                    hi5Var = this;
                    break;
                case 3:
                    if (hi5Var.o(obj, i6, i5, i7, i3)) {
                        f71Var.E(i8, unsafe.getLong(obj, j));
                    }
                    hi5Var = this;
                    break;
                case 4:
                    if (hi5Var.o(obj, i6, i5, i7, i3)) {
                        f71Var.v(i8, unsafe.getInt(obj, j));
                    }
                    hi5Var = this;
                    break;
                case 5:
                    if (hi5Var.o(obj, i6, i5, i7, i3)) {
                        f71Var.t(i8, unsafe.getLong(obj, j));
                    }
                    hi5Var = this;
                    break;
                case 6:
                    if (hi5Var.o(obj, i6, i5, i7, i3)) {
                        f71Var.r(i8, unsafe.getInt(obj, j));
                    }
                    hi5Var = this;
                    break;
                case 7:
                    if (hi5Var.o(obj, i6, i5, i7, i3)) {
                        f71Var.o(i8, sj9.c.g(j, obj));
                    }
                    hi5Var = this;
                    break;
                case 8:
                    if (hi5Var.o(obj, i6, i5, i7, i3)) {
                        Object object = unsafe.getObject(obj, j);
                        if (object instanceof String) {
                            f71Var.z(i8, (String) object);
                        } else {
                            f71Var.p(i8, (bi0) object);
                        }
                    }
                    hi5Var = this;
                    break;
                case 9:
                    if (hi5Var.o(obj, i6, i5, i7, i3)) {
                        f71Var.y(i8, (q2) unsafe.getObject(obj, j), hi5Var.m(i6));
                        break;
                    } else {
                        break;
                    }
                case DictionaryEntry.BASE_FORM /* 10 */:
                    if (hi5Var.o(obj, i6, i5, i7, i3)) {
                        f71Var.p(i8, (bi0) unsafe.getObject(obj, j));
                    }
                    hi5Var = this;
                    break;
                case DictionaryEntry.READING /* 11 */:
                    if (hi5Var.o(obj, i6, i5, i7, i3)) {
                        f71Var.C(i8, unsafe.getInt(obj, j));
                    }
                    hi5Var = this;
                    break;
                case DictionaryEntry.PRONUNCIATION /* 12 */:
                    if (hi5Var.o(obj, i6, i5, i7, i3)) {
                        f71Var.v(i8, unsafe.getInt(obj, j));
                    }
                    hi5Var = this;
                    break;
                case 13:
                    if (hi5Var.o(obj, i6, i5, i7, i3)) {
                        f71Var.r(i8, unsafe.getInt(obj, j));
                    }
                    hi5Var = this;
                    break;
                case 14:
                    if (hi5Var.o(obj, i6, i5, i7, i3)) {
                        f71Var.t(i8, unsafe.getLong(obj, j));
                    }
                    hi5Var = this;
                    break;
                case 15:
                    if (hi5Var.o(obj, i6, i5, i7, i3)) {
                        int i12 = unsafe.getInt(obj, j);
                        f71Var.C(i8, (i12 >> 31) ^ (i12 << 1));
                    }
                    hi5Var = this;
                    break;
                case 16:
                    if (hi5Var.o(obj, i6, i5, i7, i3)) {
                        long j2 = unsafe.getLong(obj, j);
                        f71Var.E(i8, (j2 >> 63) ^ (j2 << 1));
                    }
                    hi5Var = this;
                    break;
                case 17:
                    if (hi5Var.o(obj, i6, i5, i7, i3)) {
                        n85Var.K(i8, unsafe.getObject(obj, j), hi5Var.m(i6));
                        break;
                    } else {
                        break;
                    }
                case 18:
                    pp7.n(iArr[i6], (List) unsafe.getObject(obj, j), n85Var, false);
                    break;
                case 19:
                    pp7.r(iArr[i6], (List) unsafe.getObject(obj, j), n85Var, false);
                    break;
                case 20:
                    pp7.t(iArr[i6], (List) unsafe.getObject(obj, j), n85Var, false);
                    break;
                case 21:
                    pp7.z(iArr[i6], (List) unsafe.getObject(obj, j), n85Var, false);
                    break;
                case 22:
                    pp7.s(iArr[i6], (List) unsafe.getObject(obj, j), n85Var, false);
                    break;
                case 23:
                    pp7.q(iArr[i6], (List) unsafe.getObject(obj, j), n85Var, false);
                    break;
                case 24:
                    pp7.p(iArr[i6], (List) unsafe.getObject(obj, j), n85Var, false);
                    break;
                case 25:
                    pp7.m(iArr[i6], (List) unsafe.getObject(obj, j), n85Var, false);
                    break;
                case 26:
                    int i13 = iArr[i6];
                    List list = (List) unsafe.getObject(obj, j);
                    Class cls = pp7.a;
                    if (list != null && !list.isEmpty()) {
                        for (int i14 = 0; i14 < list.size(); i14++) {
                            f71Var.z(i13, (String) list.get(i14));
                        }
                    }
                    break;
                case 27:
                    int i15 = iArr[i6];
                    List list2 = (List) unsafe.getObject(obj, j);
                    op7 op7VarM = hi5Var.m(i6);
                    Class cls2 = pp7.a;
                    if (list2 != null && !list2.isEmpty()) {
                        for (int i16 = 0; i16 < list2.size(); i16++) {
                            f71Var.y(i15, (q2) list2.get(i16), op7VarM);
                        }
                    }
                    break;
                case 28:
                    int i17 = iArr[i6];
                    List list3 = (List) unsafe.getObject(obj, j);
                    Class cls3 = pp7.a;
                    if (list3 != null && !list3.isEmpty()) {
                        for (int i18 = 0; i18 < list3.size(); i18++) {
                            f71Var.p(i17, (bi0) list3.get(i18));
                        }
                    }
                    break;
                case 29:
                    z = false;
                    pp7.y(iArr[i6], (List) unsafe.getObject(obj, j), n85Var, false);
                    break;
                case 30:
                    z = false;
                    pp7.o(iArr[i6], (List) unsafe.getObject(obj, j), n85Var, false);
                    break;
                case 31:
                    z = false;
                    pp7.u(iArr[i6], (List) unsafe.getObject(obj, j), n85Var, false);
                    break;
                case 32:
                    z = false;
                    pp7.v(iArr[i6], (List) unsafe.getObject(obj, j), n85Var, false);
                    break;
                case 33:
                    z = false;
                    pp7.w(iArr[i6], (List) unsafe.getObject(obj, j), n85Var, false);
                    break;
                case 34:
                    z = false;
                    pp7.x(iArr[i6], (List) unsafe.getObject(obj, j), n85Var, false);
                    break;
                case 35:
                    pp7.n(iArr[i6], (List) unsafe.getObject(obj, j), n85Var, i == true ? 1 : 0);
                    break;
                case 36:
                    pp7.r(iArr[i6], (List) unsafe.getObject(obj, j), n85Var, i == true ? 1 : 0);
                    break;
                case 37:
                    pp7.t(iArr[i6], (List) unsafe.getObject(obj, j), n85Var, i == true ? 1 : 0);
                    break;
                case 38:
                    pp7.z(iArr[i6], (List) unsafe.getObject(obj, j), n85Var, i == true ? 1 : 0);
                    break;
                case 39:
                    pp7.s(iArr[i6], (List) unsafe.getObject(obj, j), n85Var, i == true ? 1 : 0);
                    break;
                case 40:
                    pp7.q(iArr[i6], (List) unsafe.getObject(obj, j), n85Var, i == true ? 1 : 0);
                    break;
                case 41:
                    pp7.p(iArr[i6], (List) unsafe.getObject(obj, j), n85Var, i == true ? 1 : 0);
                    break;
                case 42:
                    pp7.m(iArr[i6], (List) unsafe.getObject(obj, j), n85Var, i == true ? 1 : 0);
                    break;
                case 43:
                    pp7.y(iArr[i6], (List) unsafe.getObject(obj, j), n85Var, i == true ? 1 : 0);
                    break;
                case 44:
                    pp7.o(iArr[i6], (List) unsafe.getObject(obj, j), n85Var, i == true ? 1 : 0);
                    break;
                case 45:
                    pp7.u(iArr[i6], (List) unsafe.getObject(obj, j), n85Var, i == true ? 1 : 0);
                    break;
                case 46:
                    pp7.v(iArr[i6], (List) unsafe.getObject(obj, j), n85Var, i == true ? 1 : 0);
                    break;
                case 47:
                    pp7.w(iArr[i6], (List) unsafe.getObject(obj, j), n85Var, i == true ? 1 : 0);
                    break;
                case 48:
                    pp7.x(iArr[i6], (List) unsafe.getObject(obj, j), n85Var, true);
                    break;
                case 49:
                    int i19 = iArr[i6];
                    List list4 = (List) unsafe.getObject(obj, j);
                    op7 op7VarM2 = hi5Var.m(i6);
                    Class cls4 = pp7.a;
                    if (list4 != null && !list4.isEmpty()) {
                        for (int i20 = 0; i20 < list4.size(); i20++) {
                            n85Var.K(i19, list4.get(i20), op7VarM2);
                        }
                    }
                    break;
                case 50:
                    Object object2 = unsafe.getObject(obj, j);
                    if (object2 != null) {
                        int i21 = 2;
                        Object obj2 = hi5Var.b[(i6 / 3) * 2];
                        hi5Var.m.getClass();
                        z44 z44Var = ((e65) obj2).a;
                        for (Map.Entry entry : ((f65) object2).entrySet()) {
                            f71Var.B(i8, i21);
                            f71Var.D(e65.a(z44Var, entry.getKey(), entry.getValue()));
                            Object key = entry.getKey();
                            Object value = entry.getValue();
                            io2.b(f71Var, (f1a) z44Var.Y, i, key);
                            i21 = 2;
                            io2.b(f71Var, (f1a) z44Var.Z, 2, value);
                            i = 1;
                        }
                    }
                    break;
                case 51:
                    if (hi5Var.q(i8, i6, obj)) {
                        f71Var.t(i8, Double.doubleToRawLongBits(((Double) sj9.h(j, obj)).doubleValue()));
                    }
                    break;
                case 52:
                    if (hi5Var.q(i8, i6, obj)) {
                        f71Var.r(i8, Float.floatToRawIntBits(((Float) sj9.h(j, obj)).floatValue()));
                    }
                    break;
                case 53:
                    if (hi5Var.q(i8, i6, obj)) {
                        f71Var.E(i8, z(j, obj));
                    }
                    break;
                case 54:
                    if (hi5Var.q(i8, i6, obj)) {
                        f71Var.E(i8, z(j, obj));
                    }
                    break;
                case 55:
                    if (hi5Var.q(i8, i6, obj)) {
                        f71Var.v(i8, y(j, obj));
                    }
                    break;
                case 56:
                    if (hi5Var.q(i8, i6, obj)) {
                        f71Var.t(i8, z(j, obj));
                    }
                    break;
                case 57:
                    if (hi5Var.q(i8, i6, obj)) {
                        f71Var.r(i8, y(j, obj));
                    }
                    break;
                case 58:
                    if (hi5Var.q(i8, i6, obj)) {
                        f71Var.o(i8, ((Boolean) sj9.h(j, obj)).booleanValue());
                    }
                    break;
                case 59:
                    if (hi5Var.q(i8, i6, obj)) {
                        Object object3 = unsafe.getObject(obj, j);
                        if (object3 instanceof String) {
                            f71Var.z(i8, (String) object3);
                        } else {
                            f71Var.p(i8, (bi0) object3);
                        }
                    }
                    break;
                case 60:
                    if (hi5Var.q(i8, i6, obj)) {
                        f71Var.y(i8, (q2) unsafe.getObject(obj, j), hi5Var.m(i6));
                    }
                    break;
                case 61:
                    if (hi5Var.q(i8, i6, obj)) {
                        f71Var.p(i8, (bi0) unsafe.getObject(obj, j));
                    }
                    break;
                case 62:
                    if (hi5Var.q(i8, i6, obj)) {
                        f71Var.C(i8, y(j, obj));
                    }
                    break;
                case 63:
                    if (hi5Var.q(i8, i6, obj)) {
                        f71Var.v(i8, y(j, obj));
                    }
                    break;
                case 64:
                    if (hi5Var.q(i8, i6, obj)) {
                        f71Var.r(i8, y(j, obj));
                    }
                    break;
                case 65:
                    if (hi5Var.q(i8, i6, obj)) {
                        f71Var.t(i8, z(j, obj));
                    }
                    break;
                case 66:
                    if (hi5Var.q(i8, i6, obj)) {
                        int iY = y(j, obj);
                        f71Var.C(i8, (iY >> 31) ^ (iY << 1));
                    }
                    break;
                case 67:
                    if (hi5Var.q(i8, i6, obj)) {
                        long jZ = z(j, obj);
                        f71Var.E(i8, (jZ << (i == true ? 1L : 0L)) ^ (jZ >> 63));
                    }
                    break;
                case 68:
                    if (hi5Var.q(i8, i6, obj)) {
                        n85Var.K(i8, unsafe.getObject(obj, j), hi5Var.m(i6));
                    }
                    break;
            }
            i6 += 3;
            i4 = 1048575;
        }
        hi5Var.l.getClass();
        ((l33) obj).unknownFields.d(n85Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:88:0x01ce  */
    @Override // defpackage.op7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int g(l33 l33Var) {
        int i;
        int iH;
        int iH2;
        int iH3;
        int iJ;
        int iH4;
        int iJ2;
        int iH5;
        int iH6;
        int iH7;
        int iA;
        int i2;
        int iF;
        int iH8;
        int iA2;
        int iC;
        int size;
        int i3;
        int iH9;
        int iH10;
        int iH11;
        int size2;
        int iH12;
        int i4;
        int iA3;
        int iH13;
        int iH14;
        int iJ3;
        int iH15;
        int iJ4;
        int i5;
        hi5 hi5Var = this;
        l33 l33Var2 = l33Var;
        int i6 = 0;
        int i7 = 0;
        int iF2 = 0;
        int i8 = 1048575;
        while (true) {
            int[] iArr = hi5Var.a;
            if (i6 >= iArr.length) {
                hi5Var.l.getClass();
                return l33Var2.unknownFields.b() + iF2;
            }
            int iJ5 = hi5Var.J(i6);
            int I = I(iJ5);
            int i9 = iArr[i6];
            int i10 = iArr[i6 + 2];
            int i11 = i10 & 1048575;
            Unsafe unsafe = o;
            if (I <= 17) {
                if (i11 != i8) {
                    i7 = i11 == 1048575 ? 0 : unsafe.getInt(l33Var2, i11);
                    i8 = i11;
                }
                i = 1 << (i10 >>> 20);
            } else {
                i = 0;
            }
            long j = iJ5 & 1048575;
            if (I >= jo2.Y.X) {
                byte b = jo2.Z.X;
            }
            switch (I) {
                case 0:
                    if (hi5Var.o(l33Var2, i6, i8, i7, i)) {
                        iH = f71.h(i9);
                        iC = iH + 8;
                        iF2 += iC;
                        break;
                    } else {
                        break;
                    }
                case 1:
                    if (hi5Var.o(l33Var2, i6, i8, i7, i)) {
                        iH2 = f71.h(i9);
                        iH6 = iH2 + 4;
                        iF2 += iH6;
                    }
                    hi5Var = this;
                    l33Var2 = l33Var;
                    break;
                case 2:
                    if (hi5Var.o(l33Var2, i6, i8, i7, i)) {
                        long j2 = unsafe.getLong(l33Var2, j);
                        iH3 = f71.h(i9);
                        iJ = f71.j(j2);
                        iF2 += iJ + iH3;
                    }
                    hi5Var = this;
                    break;
                case 3:
                    if (hi5Var.o(l33Var2, i6, i8, i7, i)) {
                        long j3 = unsafe.getLong(l33Var2, j);
                        iH3 = f71.h(i9);
                        iJ = f71.j(j3);
                        iF2 += iJ + iH3;
                    }
                    hi5Var = this;
                    break;
                case 4:
                    if (hi5Var.o(l33Var2, i6, i8, i7, i)) {
                        int i12 = unsafe.getInt(l33Var2, j);
                        iH4 = f71.h(i9);
                        iJ2 = f71.j(i12);
                        iF = iJ2 + iH4;
                        iF2 += iF;
                    }
                    hi5Var = this;
                    break;
                case 5:
                    if (hi5Var.o(l33Var2, i6, i8, i7, i)) {
                        iH5 = f71.h(i9);
                        iH6 = iH5 + 8;
                        iF2 += iH6;
                    }
                    hi5Var = this;
                    l33Var2 = l33Var;
                    break;
                case 6:
                    if (hi5Var.o(l33Var2, i6, i8, i7, i)) {
                        iH2 = f71.h(i9);
                        iH6 = iH2 + 4;
                        iF2 += iH6;
                    }
                    hi5Var = this;
                    l33Var2 = l33Var;
                    break;
                case 7:
                    if (hi5Var.o(l33Var2, i6, i8, i7, i)) {
                        iH6 = f71.h(i9) + 1;
                        iF2 += iH6;
                    }
                    hi5Var = this;
                    l33Var2 = l33Var;
                    break;
                case 8:
                    if (hi5Var.o(l33Var2, i6, i8, i7, i)) {
                        Object object = unsafe.getObject(l33Var2, j);
                        iF2 = (object instanceof bi0 ? f71.f(i9, (bi0) object) : f71.g((String) object) + f71.h(i9)) + iF2;
                    }
                    hi5Var = this;
                    break;
                case 9:
                    if (hi5Var.o(l33Var2, i6, i8, i7, i)) {
                        Object object2 = unsafe.getObject(l33Var2, j);
                        op7 op7VarM = hi5Var.m(i6);
                        Class cls = pp7.a;
                        iH7 = f71.h(i9);
                        iA = ((q2) object2).a(op7VarM);
                        i2 = f71.i(iA);
                        i5 = i2 + iA + iH7;
                        iF2 += i5;
                        break;
                    } else {
                        break;
                    }
                case DictionaryEntry.BASE_FORM /* 10 */:
                    if (hi5Var.o(l33Var2, i6, i8, i7, i)) {
                        iF = f71.f(i9, (bi0) unsafe.getObject(l33Var2, j));
                        iF2 += iF;
                    }
                    hi5Var = this;
                    break;
                case DictionaryEntry.READING /* 11 */:
                    if (hi5Var.o(l33Var2, i6, i8, i7, i)) {
                        int i13 = unsafe.getInt(l33Var2, j);
                        iH4 = f71.h(i9);
                        iJ2 = f71.i(i13);
                        iF = iJ2 + iH4;
                        iF2 += iF;
                    }
                    hi5Var = this;
                    break;
                case DictionaryEntry.PRONUNCIATION /* 12 */:
                    if (hi5Var.o(l33Var2, i6, i8, i7, i)) {
                        int i14 = unsafe.getInt(l33Var2, j);
                        iH4 = f71.h(i9);
                        iJ2 = f71.j(i14);
                        iF = iJ2 + iH4;
                        iF2 += iF;
                    }
                    hi5Var = this;
                    break;
                case 13:
                    if (hi5Var.o(l33Var2, i6, i8, i7, i)) {
                        iH2 = f71.h(i9);
                        iH6 = iH2 + 4;
                        iF2 += iH6;
                    }
                    hi5Var = this;
                    l33Var2 = l33Var;
                    break;
                case 14:
                    if (hi5Var.o(l33Var2, i6, i8, i7, i)) {
                        iH5 = f71.h(i9);
                        iH6 = iH5 + 8;
                        iF2 += iH6;
                    }
                    hi5Var = this;
                    l33Var2 = l33Var;
                    break;
                case 15:
                    if (hi5Var.o(l33Var2, i6, i8, i7, i)) {
                        int i15 = unsafe.getInt(l33Var2, j);
                        iH4 = f71.h(i9);
                        iJ2 = f71.i((i15 >> 31) ^ (i15 << 1));
                        iF = iJ2 + iH4;
                        iF2 += iF;
                    }
                    hi5Var = this;
                    break;
                case 16:
                    if (hi5Var.o(l33Var2, i6, i8, i7, i)) {
                        long j4 = unsafe.getLong(l33Var2, j);
                        iH3 = f71.h(i9);
                        iJ = f71.j((j4 << 1) ^ (j4 >> 63));
                        iF2 += iJ + iH3;
                    }
                    hi5Var = this;
                    break;
                case 17:
                    if (hi5Var.o(l33Var2, i6, i8, i7, i)) {
                        q2 q2Var = (q2) unsafe.getObject(l33Var2, j);
                        op7 op7VarM2 = hi5Var.m(i6);
                        iH8 = f71.h(i9) * 2;
                        iA2 = q2Var.a(op7VarM2);
                        iC = iA2 + iH8;
                        iF2 += iC;
                        break;
                    } else {
                        break;
                    }
                case 18:
                    iC = pp7.c(i9, (List) unsafe.getObject(l33Var2, j));
                    iF2 += iC;
                    break;
                case 19:
                    iC = pp7.b(i9, (List) unsafe.getObject(l33Var2, j));
                    iF2 += iC;
                    break;
                case 20:
                    List list = (List) unsafe.getObject(l33Var2, j);
                    Class cls2 = pp7.a;
                    iH10 = list.size() == 0 ? 0 : (f71.h(i9) * list.size()) + pp7.e(list);
                    iF2 += iH10;
                    break;
                case 21:
                    List list2 = (List) unsafe.getObject(l33Var2, j);
                    Class cls3 = pp7.a;
                    size = list2.size();
                    if (size != 0) {
                        i3 = pp7.i(list2);
                        iH9 = f71.h(i9);
                        iH10 = (iH9 * size) + i3;
                        iF2 += iH10;
                        break;
                    }
                    iF2 += iH10;
                case 22:
                    List list3 = (List) unsafe.getObject(l33Var2, j);
                    Class cls4 = pp7.a;
                    size = list3.size();
                    if (size != 0) {
                        i3 = pp7.d(list3);
                        iH9 = f71.h(i9);
                        iH10 = (iH9 * size) + i3;
                        iF2 += iH10;
                        break;
                    }
                    iF2 += iH10;
                case 23:
                    iC = pp7.c(i9, (List) unsafe.getObject(l33Var2, j));
                    iF2 += iC;
                    break;
                case 24:
                    iC = pp7.b(i9, (List) unsafe.getObject(l33Var2, j));
                    iF2 += iC;
                    break;
                case 25:
                    List list4 = (List) unsafe.getObject(l33Var2, j);
                    Class cls5 = pp7.a;
                    int size3 = list4.size();
                    iF2 += size3 == 0 ? 0 : (f71.h(i9) + 1) * size3;
                    break;
                case 26:
                    List list5 = (List) unsafe.getObject(l33Var2, j);
                    Class cls6 = pp7.a;
                    int size4 = list5.size();
                    if (size4 != 0) {
                        iH10 = f71.h(i9) * size4;
                        for (int i16 = 0; i16 < size4; i16++) {
                            Object obj = list5.get(i16);
                            if (obj instanceof bi0) {
                                int size5 = ((bi0) obj).size();
                                iH10 = f71.i(size5) + size5 + iH10;
                            } else {
                                iH10 = f71.g((String) obj) + iH10;
                            }
                        }
                    }
                    iF2 += iH10;
                    break;
                case 27:
                    List list6 = (List) unsafe.getObject(l33Var2, j);
                    op7 op7VarM3 = hi5Var.m(i6);
                    Class cls7 = pp7.a;
                    int size6 = list6.size();
                    if (size6 == 0) {
                        iH11 = 0;
                    } else {
                        iH11 = f71.h(i9) * size6;
                        for (int i17 = 0; i17 < size6; i17++) {
                            int iA4 = ((q2) list6.get(i17)).a(op7VarM3);
                            iH11 += f71.i(iA4) + iA4;
                        }
                    }
                    iF2 += iH11;
                    break;
                case 28:
                    List list7 = (List) unsafe.getObject(l33Var2, j);
                    Class cls8 = pp7.a;
                    int size7 = list7.size();
                    if (size7 != 0) {
                        iH10 = f71.h(i9) * size7;
                        for (int i18 = 0; i18 < list7.size(); i18++) {
                            int size8 = ((bi0) list7.get(i18)).size();
                            iH10 += f71.i(size8) + size8;
                        }
                    }
                    iF2 += iH10;
                    break;
                case 29:
                    List list8 = (List) unsafe.getObject(l33Var2, j);
                    Class cls9 = pp7.a;
                    size = list8.size();
                    if (size != 0) {
                        i3 = pp7.h(list8);
                        iH9 = f71.h(i9);
                        iH10 = (iH9 * size) + i3;
                        iF2 += iH10;
                        break;
                    }
                    iF2 += iH10;
                case 30:
                    List list9 = (List) unsafe.getObject(l33Var2, j);
                    Class cls10 = pp7.a;
                    size = list9.size();
                    if (size != 0) {
                        i3 = pp7.a(list9);
                        iH9 = f71.h(i9);
                        iH10 = (iH9 * size) + i3;
                        iF2 += iH10;
                        break;
                    }
                    iF2 += iH10;
                case 31:
                    iC = pp7.b(i9, (List) unsafe.getObject(l33Var2, j));
                    iF2 += iC;
                    break;
                case 32:
                    iC = pp7.c(i9, (List) unsafe.getObject(l33Var2, j));
                    iF2 += iC;
                    break;
                case 33:
                    List list10 = (List) unsafe.getObject(l33Var2, j);
                    Class cls11 = pp7.a;
                    size = list10.size();
                    if (size != 0) {
                        i3 = pp7.f(list10);
                        iH9 = f71.h(i9);
                        iH10 = (iH9 * size) + i3;
                        iF2 += iH10;
                        break;
                    }
                    iF2 += iH10;
                case 34:
                    List list11 = (List) unsafe.getObject(l33Var2, j);
                    Class cls12 = pp7.a;
                    size = list11.size();
                    if (size != 0) {
                        i3 = pp7.g(list11);
                        iH9 = f71.h(i9);
                        iH10 = (iH9 * size) + i3;
                        iF2 += iH10;
                        break;
                    }
                    iF2 += iH10;
                case 35:
                    List list12 = (List) unsafe.getObject(l33Var2, j);
                    Class cls13 = pp7.a;
                    size2 = list12.size() * 8;
                    if (size2 > 0) {
                        iH12 = f71.h(i9);
                        i4 = f71.i(size2);
                        iF2 += i4 + iH12 + size2;
                        break;
                    } else {
                        break;
                    }
                case 36:
                    List list13 = (List) unsafe.getObject(l33Var2, j);
                    Class cls14 = pp7.a;
                    size2 = list13.size() * 4;
                    if (size2 > 0) {
                        iH12 = f71.h(i9);
                        i4 = f71.i(size2);
                        iF2 += i4 + iH12 + size2;
                        break;
                    } else {
                        break;
                    }
                case 37:
                    size2 = pp7.e((List) unsafe.getObject(l33Var2, j));
                    if (size2 > 0) {
                        iH12 = f71.h(i9);
                        i4 = f71.i(size2);
                        iF2 += i4 + iH12 + size2;
                        break;
                    } else {
                        break;
                    }
                case 38:
                    size2 = pp7.i((List) unsafe.getObject(l33Var2, j));
                    if (size2 > 0) {
                        iH12 = f71.h(i9);
                        i4 = f71.i(size2);
                        iF2 += i4 + iH12 + size2;
                        break;
                    } else {
                        break;
                    }
                case 39:
                    size2 = pp7.d((List) unsafe.getObject(l33Var2, j));
                    if (size2 > 0) {
                        iH12 = f71.h(i9);
                        i4 = f71.i(size2);
                        iF2 += i4 + iH12 + size2;
                        break;
                    } else {
                        break;
                    }
                case 40:
                    List list14 = (List) unsafe.getObject(l33Var2, j);
                    Class cls15 = pp7.a;
                    size2 = list14.size() * 8;
                    if (size2 > 0) {
                        iH12 = f71.h(i9);
                        i4 = f71.i(size2);
                        iF2 += i4 + iH12 + size2;
                        break;
                    } else {
                        break;
                    }
                case 41:
                    List list15 = (List) unsafe.getObject(l33Var2, j);
                    Class cls16 = pp7.a;
                    size2 = list15.size() * 4;
                    if (size2 > 0) {
                        iH12 = f71.h(i9);
                        i4 = f71.i(size2);
                        iF2 += i4 + iH12 + size2;
                        break;
                    } else {
                        break;
                    }
                case 42:
                    List list16 = (List) unsafe.getObject(l33Var2, j);
                    Class cls17 = pp7.a;
                    size2 = list16.size();
                    if (size2 > 0) {
                        iH12 = f71.h(i9);
                        i4 = f71.i(size2);
                        iF2 += i4 + iH12 + size2;
                        break;
                    } else {
                        break;
                    }
                case 43:
                    size2 = pp7.h((List) unsafe.getObject(l33Var2, j));
                    if (size2 > 0) {
                        iH12 = f71.h(i9);
                        i4 = f71.i(size2);
                        iF2 += i4 + iH12 + size2;
                        break;
                    } else {
                        break;
                    }
                case 44:
                    size2 = pp7.a((List) unsafe.getObject(l33Var2, j));
                    if (size2 > 0) {
                        iH12 = f71.h(i9);
                        i4 = f71.i(size2);
                        iF2 += i4 + iH12 + size2;
                        break;
                    } else {
                        break;
                    }
                case 45:
                    List list17 = (List) unsafe.getObject(l33Var2, j);
                    Class cls18 = pp7.a;
                    size2 = list17.size() * 4;
                    if (size2 > 0) {
                        iH12 = f71.h(i9);
                        i4 = f71.i(size2);
                        iF2 += i4 + iH12 + size2;
                        break;
                    } else {
                        break;
                    }
                case 46:
                    List list18 = (List) unsafe.getObject(l33Var2, j);
                    Class cls19 = pp7.a;
                    size2 = list18.size() * 8;
                    if (size2 > 0) {
                        iH12 = f71.h(i9);
                        i4 = f71.i(size2);
                        iF2 += i4 + iH12 + size2;
                        break;
                    } else {
                        break;
                    }
                case 47:
                    size2 = pp7.f((List) unsafe.getObject(l33Var2, j));
                    if (size2 > 0) {
                        iH12 = f71.h(i9);
                        i4 = f71.i(size2);
                        iF2 += i4 + iH12 + size2;
                        break;
                    } else {
                        break;
                    }
                case 48:
                    size2 = pp7.g((List) unsafe.getObject(l33Var2, j));
                    if (size2 > 0) {
                        iH12 = f71.h(i9);
                        i4 = f71.i(size2);
                        iF2 += i4 + iH12 + size2;
                        break;
                    } else {
                        break;
                    }
                case 49:
                    List list19 = (List) unsafe.getObject(l33Var2, j);
                    op7 op7VarM4 = hi5Var.m(i6);
                    Class cls20 = pp7.a;
                    int size9 = list19.size();
                    if (size9 == 0) {
                        iA3 = 0;
                    } else {
                        iA3 = 0;
                        for (int i19 = 0; i19 < size9; i19++) {
                            iA3 += ((q2) list19.get(i19)).a(op7VarM4) + (f71.h(i9) * 2);
                        }
                    }
                    iF2 += iA3;
                    break;
                case 50:
                    Object object3 = unsafe.getObject(l33Var2, j);
                    Object obj2 = hi5Var.b[(i6 / 3) * 2];
                    hi5Var.m.getClass();
                    f65 f65Var = (f65) object3;
                    e65 e65Var = (e65) obj2;
                    if (!f65Var.isEmpty()) {
                        iH10 = 0;
                        for (Map.Entry entry : f65Var.entrySet()) {
                            Object key = entry.getKey();
                            Object value = entry.getValue();
                            e65Var.getClass();
                            int iH16 = f71.h(i9);
                            int iA5 = e65.a(e65Var.a, key, value);
                            iH10 += f71.i(iA5) + iA5 + iH16;
                        }
                    }
                    iF2 += iH10;
                    break;
                case 51:
                    if (hi5Var.q(i9, i6, l33Var2)) {
                        iH = f71.h(i9);
                        iC = iH + 8;
                        iF2 += iC;
                        break;
                    } else {
                        break;
                    }
                case 52:
                    if (hi5Var.q(i9, i6, l33Var2)) {
                        iH13 = f71.h(i9);
                        iC = iH13 + 4;
                        iF2 += iC;
                        break;
                    } else {
                        break;
                    }
                case 53:
                    if (hi5Var.q(i9, i6, l33Var2)) {
                        long jZ = z(j, l33Var2);
                        iH14 = f71.h(i9);
                        iJ3 = f71.j(jZ);
                        i5 = iJ3 + iH14;
                        iF2 += i5;
                        break;
                    } else {
                        break;
                    }
                case 54:
                    if (hi5Var.q(i9, i6, l33Var2)) {
                        long jZ2 = z(j, l33Var2);
                        iH14 = f71.h(i9);
                        iJ3 = f71.j(jZ2);
                        i5 = iJ3 + iH14;
                        iF2 += i5;
                        break;
                    } else {
                        break;
                    }
                case 55:
                    if (hi5Var.q(i9, i6, l33Var2)) {
                        int iY = y(j, l33Var2);
                        iH15 = f71.h(i9);
                        iJ4 = f71.j(iY);
                        iC = iJ4 + iH15;
                        iF2 += iC;
                        break;
                    } else {
                        break;
                    }
                case 56:
                    if (hi5Var.q(i9, i6, l33Var2)) {
                        iH = f71.h(i9);
                        iC = iH + 8;
                        iF2 += iC;
                        break;
                    } else {
                        break;
                    }
                case 57:
                    if (hi5Var.q(i9, i6, l33Var2)) {
                        iH13 = f71.h(i9);
                        iC = iH13 + 4;
                        iF2 += iC;
                        break;
                    } else {
                        break;
                    }
                case 58:
                    if (hi5Var.q(i9, i6, l33Var2)) {
                        iC = f71.h(i9) + 1;
                        iF2 += iC;
                        break;
                    } else {
                        break;
                    }
                case 59:
                    if (hi5Var.q(i9, i6, l33Var2)) {
                        Object object4 = unsafe.getObject(l33Var2, j);
                        iF2 = (object4 instanceof bi0 ? f71.f(i9, (bi0) object4) : f71.g((String) object4) + f71.h(i9)) + iF2;
                        break;
                    } else {
                        break;
                    }
                case 60:
                    if (hi5Var.q(i9, i6, l33Var2)) {
                        Object object5 = unsafe.getObject(l33Var2, j);
                        op7 op7VarM5 = hi5Var.m(i6);
                        Class cls21 = pp7.a;
                        iH7 = f71.h(i9);
                        iA = ((q2) object5).a(op7VarM5);
                        i2 = f71.i(iA);
                        i5 = i2 + iA + iH7;
                        iF2 += i5;
                        break;
                    } else {
                        break;
                    }
                case 61:
                    if (hi5Var.q(i9, i6, l33Var2)) {
                        iC = f71.f(i9, (bi0) unsafe.getObject(l33Var2, j));
                        iF2 += iC;
                        break;
                    } else {
                        break;
                    }
                case 62:
                    if (hi5Var.q(i9, i6, l33Var2)) {
                        int iY2 = y(j, l33Var2);
                        iH15 = f71.h(i9);
                        iJ4 = f71.i(iY2);
                        iC = iJ4 + iH15;
                        iF2 += iC;
                        break;
                    } else {
                        break;
                    }
                case 63:
                    if (hi5Var.q(i9, i6, l33Var2)) {
                        int iY3 = y(j, l33Var2);
                        iH15 = f71.h(i9);
                        iJ4 = f71.j(iY3);
                        iC = iJ4 + iH15;
                        iF2 += iC;
                        break;
                    } else {
                        break;
                    }
                case 64:
                    if (hi5Var.q(i9, i6, l33Var2)) {
                        iH13 = f71.h(i9);
                        iC = iH13 + 4;
                        iF2 += iC;
                        break;
                    } else {
                        break;
                    }
                case 65:
                    if (hi5Var.q(i9, i6, l33Var2)) {
                        iH = f71.h(i9);
                        iC = iH + 8;
                        iF2 += iC;
                        break;
                    } else {
                        break;
                    }
                case 66:
                    if (hi5Var.q(i9, i6, l33Var2)) {
                        int iY4 = y(j, l33Var2);
                        iH15 = f71.h(i9);
                        iJ4 = f71.i((iY4 >> 31) ^ (iY4 << 1));
                        iC = iJ4 + iH15;
                        iF2 += iC;
                        break;
                    } else {
                        break;
                    }
                case 67:
                    if (hi5Var.q(i9, i6, l33Var2)) {
                        long jZ3 = z(j, l33Var2);
                        iH14 = f71.h(i9);
                        iJ3 = f71.j((jZ3 << 1) ^ (jZ3 >> 63));
                        i5 = iJ3 + iH14;
                        iF2 += i5;
                        break;
                    } else {
                        break;
                    }
                case 68:
                    if (hi5Var.q(i9, i6, l33Var2)) {
                        q2 q2Var2 = (q2) unsafe.getObject(l33Var2, j);
                        op7 op7VarM6 = hi5Var.m(i6);
                        iH8 = f71.h(i9) * 2;
                        iA2 = q2Var2.a(op7VarM6);
                        iC = iA2 + iH8;
                        iF2 += iC;
                        break;
                    } else {
                        break;
                    }
            }
            i6 += 3;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:160:0x082a A[Catch: all -> 0x0500, TryCatch #0 {all -> 0x0500, blocks: (B:158:0x0825, B:160:0x082a, B:161:0x082f, B:114:0x04fb, B:117:0x0503, B:118:0x051b, B:119:0x0533, B:120:0x054b, B:121:0x0563, B:122:0x057b, B:123:0x0593, B:124:0x05ab, B:125:0x05c3, B:126:0x05eb, B:127:0x060b, B:128:0x062b, B:129:0x064c, B:130:0x066d, B:131:0x0690, B:132:0x06b0, B:133:0x06c9, B:134:0x06f1, B:135:0x0702, B:136:0x0724, B:137:0x0745, B:138:0x0766, B:139:0x0786, B:140:0x07a6, B:141:0x07c5, B:142:0x07e7, B:148:0x0809), top: B:179:0x0825 }] */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0850 A[LOOP:3: B:170:0x084e->B:171:0x0850, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:173:0x085a  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x0835 A[SYNTHETIC] */
    @Override // defpackage.op7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void h(Object obj, h21 h21Var, qm2 qm2Var) throws Throwable {
        hi5 hi5Var;
        int[] iArr;
        int i;
        int i2;
        h21 h21Var2;
        qm2 qm2Var2;
        int I;
        Unsafe unsafe;
        mk4 mk4Var;
        hi5 hi5Var2 = this;
        Object obj2 = obj;
        h21 h21Var3 = h21Var;
        qm2 qm2Var3 = qm2Var;
        qm2Var3.getClass();
        if (!p(obj2)) {
            w57.g("Mutating immutable message: ", obj2);
            return;
        }
        hj9 hj9Var = hi5Var2.l;
        int[] iArr2 = hi5Var2.g;
        int i3 = hi5Var2.i;
        int i4 = hi5Var2.h;
        gj9 gj9VarA = null;
        while (true) {
            try {
                int iF = h21Var3.f();
                int iA = hi5Var2.A(iF);
                if (iA >= 0) {
                    int iJ = hi5Var2.J(iA);
                    try {
                        try {
                            I = I(iJ);
                            unsafe = o;
                            mk4Var = hi5Var2.k;
                        } catch (bu3 unused) {
                            hi5Var = hi5Var2;
                            iArr = iArr2;
                            i2 = i3;
                        }
                        switch (I) {
                            case 0:
                                iArr = iArr2;
                                i2 = i3;
                                hi5Var = hi5Var2;
                                h21Var2 = h21Var3;
                                qm2Var2 = qm2Var3;
                                long jX = x(iJ);
                                h21Var2.G(1);
                                try {
                                    try {
                                        sj9.c.o(obj, jX, ((d71) h21Var2.i0).m());
                                        obj2 = obj;
                                        hi5Var.G(iA, obj2);
                                    } catch (bu3 unused2) {
                                        obj2 = obj;
                                        try {
                                            hj9Var.getClass();
                                            if (gj9VarA == null) {
                                            }
                                            if (!hj9.b(0, h21Var2, gj9VarA)) {
                                            }
                                            h21Var3 = h21Var2;
                                            qm2Var3 = qm2Var2;
                                            iArr2 = iArr;
                                            i3 = i2;
                                            hi5Var2 = hi5Var;
                                        } catch (Throwable th) {
                                            th = th;
                                            i = i2;
                                            while (i4 < i) {
                                                hi5Var.k(obj2, gj9VarA, iArr[i4]);
                                                i4++;
                                            }
                                            if (gj9VarA != null) {
                                                hj9Var.getClass();
                                                ((l33) obj2).unknownFields = gj9VarA;
                                            }
                                            throw th;
                                        }
                                    } catch (Throwable th2) {
                                        th = th2;
                                        obj2 = obj;
                                        i = i2;
                                        while (i4 < i) {
                                        }
                                        if (gj9VarA != null) {
                                        }
                                        throw th;
                                    }
                                } catch (bu3 unused3) {
                                    obj2 = obj;
                                } catch (Throwable th3) {
                                    th = th3;
                                    obj2 = obj;
                                }
                                h21Var3 = h21Var2;
                                qm2Var3 = qm2Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                hi5Var2 = hi5Var;
                                break;
                            case 1:
                                iArr = iArr2;
                                i2 = i3;
                                hi5Var = hi5Var2;
                                h21Var2 = h21Var3;
                                qm2Var2 = qm2Var3;
                                long jX2 = x(iJ);
                                h21Var2.G(5);
                                sj9.c.p(obj2, jX2, ((d71) h21Var2.i0).q());
                                hi5Var.G(iA, obj2);
                                h21Var3 = h21Var2;
                                qm2Var3 = qm2Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                hi5Var2 = hi5Var;
                            case 2:
                                iArr = iArr2;
                                i2 = i3;
                                hi5Var = hi5Var2;
                                h21Var2 = h21Var3;
                                qm2Var2 = qm2Var3;
                                long jX3 = x(iJ);
                                h21Var2.G(0);
                                sj9.n(obj2, jX3, ((d71) h21Var2.i0).s());
                                hi5Var.G(iA, obj2);
                                h21Var3 = h21Var2;
                                qm2Var3 = qm2Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                hi5Var2 = hi5Var;
                            case 3:
                                iArr = iArr2;
                                i2 = i3;
                                hi5Var = hi5Var2;
                                h21Var2 = h21Var3;
                                qm2Var2 = qm2Var3;
                                long jX4 = x(iJ);
                                h21Var2.G(0);
                                sj9.n(obj2, jX4, ((d71) h21Var2.i0).B());
                                hi5Var.G(iA, obj2);
                                h21Var3 = h21Var2;
                                qm2Var3 = qm2Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                hi5Var2 = hi5Var;
                            case 4:
                                iArr = iArr2;
                                i2 = i3;
                                hi5Var = hi5Var2;
                                h21Var2 = h21Var3;
                                qm2Var2 = qm2Var3;
                                long jX5 = x(iJ);
                                h21Var2.G(0);
                                sj9.m(((d71) h21Var2.i0).r(), jX5, obj2);
                                hi5Var.G(iA, obj2);
                                h21Var3 = h21Var2;
                                qm2Var3 = qm2Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                hi5Var2 = hi5Var;
                            case 5:
                                iArr = iArr2;
                                i2 = i3;
                                hi5Var = hi5Var2;
                                h21Var2 = h21Var3;
                                qm2Var2 = qm2Var3;
                                long jX6 = x(iJ);
                                h21Var2.G(1);
                                sj9.n(obj2, jX6, ((d71) h21Var2.i0).p());
                                hi5Var.G(iA, obj2);
                                h21Var3 = h21Var2;
                                qm2Var3 = qm2Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                hi5Var2 = hi5Var;
                            case 6:
                                iArr = iArr2;
                                i2 = i3;
                                hi5Var = hi5Var2;
                                h21Var2 = h21Var3;
                                qm2Var2 = qm2Var3;
                                long jX7 = x(iJ);
                                h21Var2.G(5);
                                sj9.m(((d71) h21Var2.i0).o(), jX7, obj2);
                                hi5Var.G(iA, obj2);
                                h21Var3 = h21Var2;
                                qm2Var3 = qm2Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                hi5Var2 = hi5Var;
                            case 7:
                                iArr = iArr2;
                                i2 = i3;
                                hi5Var = hi5Var2;
                                h21Var2 = h21Var3;
                                qm2Var2 = qm2Var3;
                                long jX8 = x(iJ);
                                h21Var2.G(0);
                                sj9.c.m(obj2, jX8, ((d71) h21Var2.i0).k());
                                hi5Var.G(iA, obj2);
                                h21Var3 = h21Var2;
                                qm2Var3 = qm2Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                hi5Var2 = hi5Var;
                            case 8:
                                iArr = iArr2;
                                i2 = i3;
                                hi5Var = hi5Var2;
                                h21Var2 = h21Var3;
                                qm2Var2 = qm2Var3;
                                hi5Var.D(iJ, h21Var2, obj2);
                                hi5Var.G(iA, obj2);
                                h21Var3 = h21Var2;
                                qm2Var3 = qm2Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                hi5Var2 = hi5Var;
                            case 9:
                                hi5Var = hi5Var2;
                                iArr = iArr2;
                                i2 = i3;
                                h21Var2 = h21Var3;
                                qm2Var2 = qm2Var3;
                                q2 q2Var = (q2) hi5Var.u(iA, obj2);
                                op7 op7VarM = hi5Var.m(iA);
                                h21Var2.G(2);
                                h21Var2.m(q2Var, op7VarM, qm2Var2);
                                unsafe.putObject(obj2, hi5Var.J(iA) & 1048575, q2Var);
                                hi5Var.G(iA, obj2);
                                h21Var3 = h21Var2;
                                qm2Var3 = qm2Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                hi5Var2 = hi5Var;
                            case DictionaryEntry.BASE_FORM /* 10 */:
                                iArr = iArr2;
                                i2 = i3;
                                hi5Var = hi5Var2;
                                h21Var2 = h21Var3;
                                qm2Var2 = qm2Var3;
                                sj9.o(obj2, x(iJ), h21Var2.o());
                                hi5Var.G(iA, obj2);
                                h21Var3 = h21Var2;
                                qm2Var3 = qm2Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                hi5Var2 = hi5Var;
                            case DictionaryEntry.READING /* 11 */:
                                iArr = iArr2;
                                i2 = i3;
                                hi5Var = hi5Var2;
                                h21Var2 = h21Var3;
                                qm2Var2 = qm2Var3;
                                long jX9 = x(iJ);
                                h21Var2.G(0);
                                sj9.m(((d71) h21Var2.i0).A(), jX9, obj2);
                                hi5Var.G(iA, obj2);
                                h21Var3 = h21Var2;
                                qm2Var3 = qm2Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                hi5Var2 = hi5Var;
                            case DictionaryEntry.PRONUNCIATION /* 12 */:
                                iArr = iArr2;
                                i2 = i3;
                                hi5Var = hi5Var2;
                                h21Var2 = h21Var3;
                                qm2Var2 = qm2Var3;
                                h21Var2.G(0);
                                int iN = ((d71) h21Var2.i0).n();
                                hi5Var.l(iA);
                                sj9.m(iN, x(iJ), obj2);
                                hi5Var.G(iA, obj2);
                                h21Var3 = h21Var2;
                                qm2Var3 = qm2Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                hi5Var2 = hi5Var;
                            case 13:
                                iArr = iArr2;
                                i2 = i3;
                                hi5Var = hi5Var2;
                                h21Var2 = h21Var3;
                                qm2Var2 = qm2Var3;
                                long jX10 = x(iJ);
                                h21Var2.G(5);
                                sj9.m(((d71) h21Var2.i0).t(), jX10, obj2);
                                hi5Var.G(iA, obj2);
                                h21Var3 = h21Var2;
                                qm2Var3 = qm2Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                hi5Var2 = hi5Var;
                            case 14:
                                iArr = iArr2;
                                i2 = i3;
                                hi5Var = hi5Var2;
                                h21Var2 = h21Var3;
                                qm2Var2 = qm2Var3;
                                long jX11 = x(iJ);
                                h21Var2.G(1);
                                sj9.n(obj2, jX11, ((d71) h21Var2.i0).u());
                                hi5Var.G(iA, obj2);
                                h21Var3 = h21Var2;
                                qm2Var3 = qm2Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                hi5Var2 = hi5Var;
                            case 15:
                                iArr = iArr2;
                                i2 = i3;
                                hi5Var = hi5Var2;
                                h21Var2 = h21Var3;
                                qm2Var2 = qm2Var3;
                                long jX12 = x(iJ);
                                h21Var2.G(0);
                                sj9.m(((d71) h21Var2.i0).v(), jX12, obj2);
                                hi5Var.G(iA, obj2);
                                h21Var3 = h21Var2;
                                qm2Var3 = qm2Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                hi5Var2 = hi5Var;
                            case 16:
                                iArr = iArr2;
                                i2 = i3;
                                hi5Var = hi5Var2;
                                h21Var2 = h21Var3;
                                qm2Var2 = qm2Var3;
                                long jX13 = x(iJ);
                                h21Var2.G(0);
                                sj9.n(obj2, jX13, ((d71) h21Var2.i0).w());
                                hi5Var.G(iA, obj2);
                                h21Var3 = h21Var2;
                                qm2Var3 = qm2Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                hi5Var2 = hi5Var;
                            case 17:
                                hi5Var = hi5Var2;
                                iArr = iArr2;
                                i2 = i3;
                                h21Var2 = h21Var3;
                                qm2Var2 = qm2Var3;
                                q2 q2Var2 = (q2) hi5Var.u(iA, obj2);
                                op7 op7VarM2 = hi5Var.m(iA);
                                h21Var2.G(3);
                                h21Var2.l(q2Var2, op7VarM2, qm2Var2);
                                unsafe.putObject(obj2, hi5Var.J(iA) & 1048575, q2Var2);
                                hi5Var.G(iA, obj2);
                                h21Var3 = h21Var2;
                                qm2Var3 = qm2Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                hi5Var2 = hi5Var;
                            case 18:
                                iArr = iArr2;
                                i2 = i3;
                                hi5Var = hi5Var2;
                                h21Var2 = h21Var3;
                                qm2Var2 = qm2Var3;
                                long jX14 = x(iJ);
                                mk4Var.getClass();
                                h21Var2.q(mk4.a(jX14, obj2));
                                h21Var3 = h21Var2;
                                qm2Var3 = qm2Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                hi5Var2 = hi5Var;
                            case 19:
                                iArr = iArr2;
                                i2 = i3;
                                hi5Var = hi5Var2;
                                h21Var2 = h21Var3;
                                qm2Var2 = qm2Var3;
                                long jX15 = x(iJ);
                                mk4Var.getClass();
                                h21Var2.v(mk4.a(jX15, obj2));
                                h21Var3 = h21Var2;
                                qm2Var3 = qm2Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                hi5Var2 = hi5Var;
                            case 20:
                                iArr = iArr2;
                                i2 = i3;
                                hi5Var = hi5Var2;
                                h21Var2 = h21Var3;
                                qm2Var2 = qm2Var3;
                                long jX16 = x(iJ);
                                mk4Var.getClass();
                                h21Var2.x(mk4.a(jX16, obj2));
                                h21Var3 = h21Var2;
                                qm2Var3 = qm2Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                hi5Var2 = hi5Var;
                            case 21:
                                iArr = iArr2;
                                i2 = i3;
                                hi5Var = hi5Var2;
                                h21Var2 = h21Var3;
                                qm2Var2 = qm2Var3;
                                long jX17 = x(iJ);
                                mk4Var.getClass();
                                h21Var2.E(mk4.a(jX17, obj2));
                                h21Var3 = h21Var2;
                                qm2Var3 = qm2Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                hi5Var2 = hi5Var;
                            case 22:
                                iArr = iArr2;
                                i2 = i3;
                                hi5Var = hi5Var2;
                                h21Var2 = h21Var3;
                                qm2Var2 = qm2Var3;
                                long jX18 = x(iJ);
                                mk4Var.getClass();
                                h21Var2.w(mk4.a(jX18, obj2));
                                h21Var3 = h21Var2;
                                qm2Var3 = qm2Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                hi5Var2 = hi5Var;
                            case 23:
                                iArr = iArr2;
                                i2 = i3;
                                hi5Var = hi5Var2;
                                h21Var2 = h21Var3;
                                qm2Var2 = qm2Var3;
                                long jX19 = x(iJ);
                                mk4Var.getClass();
                                h21Var2.u(mk4.a(jX19, obj2));
                                h21Var3 = h21Var2;
                                qm2Var3 = qm2Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                hi5Var2 = hi5Var;
                            case 24:
                                iArr = iArr2;
                                i2 = i3;
                                hi5Var = hi5Var2;
                                h21Var2 = h21Var3;
                                qm2Var2 = qm2Var3;
                                long jX20 = x(iJ);
                                mk4Var.getClass();
                                h21Var2.t(mk4.a(jX20, obj2));
                                h21Var3 = h21Var2;
                                qm2Var3 = qm2Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                hi5Var2 = hi5Var;
                            case 25:
                                iArr = iArr2;
                                i2 = i3;
                                hi5Var = hi5Var2;
                                h21Var2 = h21Var3;
                                qm2Var2 = qm2Var3;
                                long jX21 = x(iJ);
                                mk4Var.getClass();
                                h21Var2.n(mk4.a(jX21, obj2));
                                h21Var3 = h21Var2;
                                qm2Var3 = qm2Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                hi5Var2 = hi5Var;
                            case 26:
                                iArr = iArr2;
                                i2 = i3;
                                hi5Var = hi5Var2;
                                h21Var2 = h21Var3;
                                qm2Var2 = qm2Var3;
                                try {
                                    hi5Var.E(iJ, h21Var2, obj2);
                                } catch (bu3 unused4) {
                                    hj9Var.getClass();
                                    if (gj9VarA == null) {
                                        gj9VarA = hj9.a(obj2);
                                    }
                                    if (!hj9.b(0, h21Var2, gj9VarA)) {
                                        int i5 = i2;
                                        while (i4 < i5) {
                                            hi5Var.k(obj2, gj9VarA, iArr[i4]);
                                            i4++;
                                        }
                                        if (gj9VarA == null) {
                                            return;
                                        }
                                        ((l33) obj2).unknownFields = gj9VarA;
                                        return;
                                    }
                                    h21Var3 = h21Var2;
                                    qm2Var3 = qm2Var2;
                                    iArr2 = iArr;
                                    i3 = i2;
                                    hi5Var2 = hi5Var;
                                }
                                h21Var3 = h21Var2;
                                qm2Var3 = qm2Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                hi5Var2 = hi5Var;
                            case 27:
                                iArr = iArr2;
                                i2 = i3;
                                try {
                                    hi5Var2.C(obj2, iJ, h21Var3, hi5Var2.m(iA), qm2Var);
                                    h21Var2 = h21Var3;
                                    qm2Var2 = qm2Var;
                                    hi5Var = hi5Var2;
                                } catch (bu3 unused5) {
                                    h21Var2 = h21Var3;
                                    qm2Var2 = qm2Var;
                                    hi5Var = hi5Var2;
                                    hj9Var.getClass();
                                    if (gj9VarA == null) {
                                    }
                                    if (!hj9.b(0, h21Var2, gj9VarA)) {
                                    }
                                    h21Var3 = h21Var2;
                                    qm2Var3 = qm2Var2;
                                    iArr2 = iArr;
                                    i3 = i2;
                                    hi5Var2 = hi5Var;
                                }
                                h21Var3 = h21Var2;
                                qm2Var3 = qm2Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                hi5Var2 = hi5Var;
                                break;
                            case 28:
                                iArr = iArr2;
                                i2 = i3;
                                long jX22 = x(iJ);
                                mk4Var.getClass();
                                h21Var3.p(mk4.a(jX22, obj2));
                                qm2Var2 = qm2Var;
                                hi5Var = hi5Var2;
                                h21Var2 = h21Var3;
                                h21Var3 = h21Var2;
                                qm2Var3 = qm2Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                hi5Var2 = hi5Var;
                            case 29:
                                iArr = iArr2;
                                i2 = i3;
                                long jX23 = x(iJ);
                                mk4Var.getClass();
                                h21Var3.D(mk4.a(jX23, obj2));
                                qm2Var2 = qm2Var;
                                hi5Var = hi5Var2;
                                h21Var2 = h21Var3;
                                h21Var3 = h21Var2;
                                qm2Var3 = qm2Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                hi5Var2 = hi5Var;
                            case 30:
                                iArr = iArr2;
                                i2 = i3;
                                long jX24 = x(iJ);
                                mk4Var.getClass();
                                ct3 ct3VarA = mk4.a(jX24, obj2);
                                h21Var3.r(ct3VarA);
                                hi5Var2.l(iA);
                                pp7.j(obj2, iF, ct3VarA, gj9VarA, hj9Var);
                                qm2Var2 = qm2Var;
                                hi5Var = hi5Var2;
                                h21Var2 = h21Var3;
                                h21Var3 = h21Var2;
                                qm2Var3 = qm2Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                hi5Var2 = hi5Var;
                            case 31:
                                iArr = iArr2;
                                i2 = i3;
                                long jX25 = x(iJ);
                                mk4Var.getClass();
                                h21Var3.y(mk4.a(jX25, obj2));
                                qm2Var2 = qm2Var;
                                hi5Var = hi5Var2;
                                h21Var2 = h21Var3;
                                h21Var3 = h21Var2;
                                qm2Var3 = qm2Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                hi5Var2 = hi5Var;
                            case 32:
                                iArr = iArr2;
                                i2 = i3;
                                long jX26 = x(iJ);
                                mk4Var.getClass();
                                h21Var3.z(mk4.a(jX26, obj2));
                                qm2Var2 = qm2Var;
                                hi5Var = hi5Var2;
                                h21Var2 = h21Var3;
                                h21Var3 = h21Var2;
                                qm2Var3 = qm2Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                hi5Var2 = hi5Var;
                            case 33:
                                iArr = iArr2;
                                i2 = i3;
                                long jX27 = x(iJ);
                                mk4Var.getClass();
                                h21Var3.A(mk4.a(jX27, obj2));
                                qm2Var2 = qm2Var;
                                hi5Var = hi5Var2;
                                h21Var2 = h21Var3;
                                h21Var3 = h21Var2;
                                qm2Var3 = qm2Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                hi5Var2 = hi5Var;
                            case 34:
                                iArr = iArr2;
                                i2 = i3;
                                long jX28 = x(iJ);
                                mk4Var.getClass();
                                h21Var3.B(mk4.a(jX28, obj2));
                                qm2Var2 = qm2Var;
                                hi5Var = hi5Var2;
                                h21Var2 = h21Var3;
                                h21Var3 = h21Var2;
                                qm2Var3 = qm2Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                hi5Var2 = hi5Var;
                            case 35:
                                iArr = iArr2;
                                i2 = i3;
                                long jX29 = x(iJ);
                                mk4Var.getClass();
                                h21Var3.q(mk4.a(jX29, obj2));
                                qm2Var2 = qm2Var;
                                hi5Var = hi5Var2;
                                h21Var2 = h21Var3;
                                h21Var3 = h21Var2;
                                qm2Var3 = qm2Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                hi5Var2 = hi5Var;
                            case 36:
                                iArr = iArr2;
                                i2 = i3;
                                long jX30 = x(iJ);
                                mk4Var.getClass();
                                h21Var3.v(mk4.a(jX30, obj2));
                                qm2Var2 = qm2Var;
                                hi5Var = hi5Var2;
                                h21Var2 = h21Var3;
                                h21Var3 = h21Var2;
                                qm2Var3 = qm2Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                hi5Var2 = hi5Var;
                            case 37:
                                iArr = iArr2;
                                i2 = i3;
                                long jX31 = x(iJ);
                                mk4Var.getClass();
                                h21Var3.x(mk4.a(jX31, obj2));
                                qm2Var2 = qm2Var;
                                hi5Var = hi5Var2;
                                h21Var2 = h21Var3;
                                h21Var3 = h21Var2;
                                qm2Var3 = qm2Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                hi5Var2 = hi5Var;
                            case 38:
                                iArr = iArr2;
                                i2 = i3;
                                long jX32 = x(iJ);
                                mk4Var.getClass();
                                h21Var3.E(mk4.a(jX32, obj2));
                                qm2Var2 = qm2Var;
                                hi5Var = hi5Var2;
                                h21Var2 = h21Var3;
                                h21Var3 = h21Var2;
                                qm2Var3 = qm2Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                hi5Var2 = hi5Var;
                            case 39:
                                iArr = iArr2;
                                i2 = i3;
                                long jX33 = x(iJ);
                                mk4Var.getClass();
                                h21Var3.w(mk4.a(jX33, obj2));
                                qm2Var2 = qm2Var;
                                hi5Var = hi5Var2;
                                h21Var2 = h21Var3;
                                h21Var3 = h21Var2;
                                qm2Var3 = qm2Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                hi5Var2 = hi5Var;
                            case 40:
                                iArr = iArr2;
                                i2 = i3;
                                long jX34 = x(iJ);
                                mk4Var.getClass();
                                h21Var3.u(mk4.a(jX34, obj2));
                                qm2Var2 = qm2Var;
                                hi5Var = hi5Var2;
                                h21Var2 = h21Var3;
                                h21Var3 = h21Var2;
                                qm2Var3 = qm2Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                hi5Var2 = hi5Var;
                            case 41:
                                iArr = iArr2;
                                i2 = i3;
                                long jX35 = x(iJ);
                                mk4Var.getClass();
                                h21Var3.t(mk4.a(jX35, obj2));
                                qm2Var2 = qm2Var;
                                hi5Var = hi5Var2;
                                h21Var2 = h21Var3;
                                h21Var3 = h21Var2;
                                qm2Var3 = qm2Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                hi5Var2 = hi5Var;
                            case 42:
                                iArr = iArr2;
                                i2 = i3;
                                long jX36 = x(iJ);
                                mk4Var.getClass();
                                h21Var3.n(mk4.a(jX36, obj2));
                                qm2Var2 = qm2Var;
                                hi5Var = hi5Var2;
                                h21Var2 = h21Var3;
                                h21Var3 = h21Var2;
                                qm2Var3 = qm2Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                hi5Var2 = hi5Var;
                            case 43:
                                iArr = iArr2;
                                i2 = i3;
                                long jX37 = x(iJ);
                                mk4Var.getClass();
                                h21Var3.D(mk4.a(jX37, obj2));
                                qm2Var2 = qm2Var;
                                hi5Var = hi5Var2;
                                h21Var2 = h21Var3;
                                h21Var3 = h21Var2;
                                qm2Var3 = qm2Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                hi5Var2 = hi5Var;
                            case 44:
                                iArr = iArr2;
                                i2 = i3;
                                long jX38 = x(iJ);
                                mk4Var.getClass();
                                ct3 ct3VarA2 = mk4.a(jX38, obj2);
                                h21Var3.r(ct3VarA2);
                                hi5Var2.l(iA);
                                pp7.j(obj2, iF, ct3VarA2, gj9VarA, hj9Var);
                                qm2Var2 = qm2Var;
                                hi5Var = hi5Var2;
                                h21Var2 = h21Var3;
                                h21Var3 = h21Var2;
                                qm2Var3 = qm2Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                hi5Var2 = hi5Var;
                            case 45:
                                iArr = iArr2;
                                i2 = i3;
                                long jX39 = x(iJ);
                                mk4Var.getClass();
                                h21Var3.y(mk4.a(jX39, obj2));
                                qm2Var2 = qm2Var;
                                hi5Var = hi5Var2;
                                h21Var2 = h21Var3;
                                h21Var3 = h21Var2;
                                qm2Var3 = qm2Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                hi5Var2 = hi5Var;
                            case 46:
                                iArr = iArr2;
                                i2 = i3;
                                long jX40 = x(iJ);
                                mk4Var.getClass();
                                h21Var3.z(mk4.a(jX40, obj2));
                                qm2Var2 = qm2Var;
                                hi5Var = hi5Var2;
                                h21Var2 = h21Var3;
                                h21Var3 = h21Var2;
                                qm2Var3 = qm2Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                hi5Var2 = hi5Var;
                            case 47:
                                iArr = iArr2;
                                i2 = i3;
                                long jX41 = x(iJ);
                                mk4Var.getClass();
                                h21Var3.A(mk4.a(jX41, obj2));
                                qm2Var2 = qm2Var;
                                hi5Var = hi5Var2;
                                h21Var2 = h21Var3;
                                h21Var3 = h21Var2;
                                qm2Var3 = qm2Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                hi5Var2 = hi5Var;
                            case 48:
                                iArr = iArr2;
                                i2 = i3;
                                try {
                                    long jX42 = x(iJ);
                                    mk4Var.getClass();
                                    h21Var3.B(mk4.a(jX42, obj2));
                                    qm2Var2 = qm2Var;
                                    hi5Var = hi5Var2;
                                    h21Var2 = h21Var3;
                                } catch (bu3 unused6) {
                                    qm2Var2 = qm2Var;
                                    hi5Var = hi5Var2;
                                    h21Var2 = h21Var3;
                                    hj9Var.getClass();
                                    if (gj9VarA == null) {
                                    }
                                    if (!hj9.b(0, h21Var2, gj9VarA)) {
                                    }
                                    h21Var3 = h21Var2;
                                    qm2Var3 = qm2Var2;
                                    iArr2 = iArr;
                                    i3 = i2;
                                    hi5Var2 = hi5Var;
                                }
                                h21Var3 = h21Var2;
                                qm2Var3 = qm2Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                hi5Var2 = hi5Var;
                                break;
                            case 49:
                                iArr = iArr2;
                                i2 = i3;
                                obj2 = obj;
                                try {
                                    hi5Var2.B(obj2, x(iJ), h21Var, hi5Var2.m(iA), qm2Var);
                                    h21Var3 = h21Var;
                                    qm2Var2 = qm2Var;
                                    hi5Var = hi5Var2;
                                    h21Var2 = h21Var3;
                                } catch (bu3 unused7) {
                                    qm2Var2 = qm2Var;
                                    hi5Var = hi5Var2;
                                    h21Var2 = h21Var;
                                    hj9Var.getClass();
                                    if (gj9VarA == null) {
                                    }
                                    if (!hj9.b(0, h21Var2, gj9VarA)) {
                                    }
                                    h21Var3 = h21Var2;
                                    qm2Var3 = qm2Var2;
                                    iArr2 = iArr;
                                    i3 = i2;
                                    hi5Var2 = hi5Var;
                                }
                                h21Var3 = h21Var2;
                                qm2Var3 = qm2Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                hi5Var2 = hi5Var;
                                break;
                            case 50:
                                iArr = iArr2;
                                i2 = i3;
                                try {
                                    hi5Var2.r(obj2, iA, hi5Var2.b[(iA / 3) * 2], qm2Var3, h21Var3);
                                    obj2 = obj;
                                    h21Var2 = h21Var;
                                    qm2Var2 = qm2Var;
                                    hi5Var = hi5Var2;
                                } catch (bu3 unused8) {
                                    obj2 = obj;
                                    h21Var2 = h21Var;
                                    qm2Var2 = qm2Var;
                                    hi5Var = hi5Var2;
                                    hj9Var.getClass();
                                    if (gj9VarA == null) {
                                    }
                                    if (!hj9.b(0, h21Var2, gj9VarA)) {
                                    }
                                    h21Var3 = h21Var2;
                                    qm2Var3 = qm2Var2;
                                    iArr2 = iArr;
                                    i3 = i2;
                                    hi5Var2 = hi5Var;
                                } catch (Throwable th4) {
                                    th = th4;
                                    obj2 = obj;
                                    hi5Var = hi5Var2;
                                    i = i2;
                                    while (i4 < i) {
                                    }
                                    if (gj9VarA != null) {
                                    }
                                    throw th;
                                }
                                h21Var3 = h21Var2;
                                qm2Var3 = qm2Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                hi5Var2 = hi5Var;
                                break;
                            case 51:
                                iArr = iArr2;
                                i2 = i3;
                                long jX43 = x(iJ);
                                h21Var3.G(1);
                                sj9.o(obj2, jX43, Double.valueOf(((d71) h21Var3.i0).m()));
                                hi5Var2.H(iF, iA, obj2);
                                hi5Var = hi5Var2;
                                h21Var2 = h21Var3;
                                qm2Var2 = qm2Var3;
                                h21Var3 = h21Var2;
                                qm2Var3 = qm2Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                hi5Var2 = hi5Var;
                            case 52:
                                iArr = iArr2;
                                i2 = i3;
                                long jX44 = x(iJ);
                                h21Var3.G(5);
                                sj9.o(obj2, jX44, Float.valueOf(((d71) h21Var3.i0).q()));
                                hi5Var2.H(iF, iA, obj2);
                                hi5Var = hi5Var2;
                                h21Var2 = h21Var3;
                                qm2Var2 = qm2Var3;
                                h21Var3 = h21Var2;
                                qm2Var3 = qm2Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                hi5Var2 = hi5Var;
                            case 53:
                                iArr = iArr2;
                                i2 = i3;
                                long jX45 = x(iJ);
                                h21Var3.G(0);
                                sj9.o(obj2, jX45, Long.valueOf(((d71) h21Var3.i0).s()));
                                hi5Var2.H(iF, iA, obj2);
                                hi5Var = hi5Var2;
                                h21Var2 = h21Var3;
                                qm2Var2 = qm2Var3;
                                h21Var3 = h21Var2;
                                qm2Var3 = qm2Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                hi5Var2 = hi5Var;
                            case 54:
                                iArr = iArr2;
                                i2 = i3;
                                long jX46 = x(iJ);
                                h21Var3.G(0);
                                sj9.o(obj2, jX46, Long.valueOf(((d71) h21Var3.i0).B()));
                                hi5Var2.H(iF, iA, obj2);
                                hi5Var = hi5Var2;
                                h21Var2 = h21Var3;
                                qm2Var2 = qm2Var3;
                                h21Var3 = h21Var2;
                                qm2Var3 = qm2Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                hi5Var2 = hi5Var;
                            case 55:
                                iArr = iArr2;
                                i2 = i3;
                                long jX47 = x(iJ);
                                h21Var3.G(0);
                                sj9.o(obj2, jX47, Integer.valueOf(((d71) h21Var3.i0).r()));
                                hi5Var2.H(iF, iA, obj2);
                                hi5Var = hi5Var2;
                                h21Var2 = h21Var3;
                                qm2Var2 = qm2Var3;
                                h21Var3 = h21Var2;
                                qm2Var3 = qm2Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                hi5Var2 = hi5Var;
                            case 56:
                                iArr = iArr2;
                                i2 = i3;
                                long jX48 = x(iJ);
                                h21Var3.G(1);
                                sj9.o(obj2, jX48, Long.valueOf(((d71) h21Var3.i0).p()));
                                hi5Var2.H(iF, iA, obj2);
                                hi5Var = hi5Var2;
                                h21Var2 = h21Var3;
                                qm2Var2 = qm2Var3;
                                h21Var3 = h21Var2;
                                qm2Var3 = qm2Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                hi5Var2 = hi5Var;
                            case 57:
                                iArr = iArr2;
                                i2 = i3;
                                long jX49 = x(iJ);
                                h21Var3.G(5);
                                sj9.o(obj2, jX49, Integer.valueOf(((d71) h21Var3.i0).o()));
                                hi5Var2.H(iF, iA, obj2);
                                hi5Var = hi5Var2;
                                h21Var2 = h21Var3;
                                qm2Var2 = qm2Var3;
                                h21Var3 = h21Var2;
                                qm2Var3 = qm2Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                hi5Var2 = hi5Var;
                            case 58:
                                iArr = iArr2;
                                i2 = i3;
                                long jX50 = x(iJ);
                                h21Var3.G(0);
                                sj9.o(obj2, jX50, Boolean.valueOf(((d71) h21Var3.i0).k()));
                                hi5Var2.H(iF, iA, obj2);
                                hi5Var = hi5Var2;
                                h21Var2 = h21Var3;
                                qm2Var2 = qm2Var3;
                                h21Var3 = h21Var2;
                                qm2Var3 = qm2Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                hi5Var2 = hi5Var;
                            case 59:
                                iArr = iArr2;
                                i2 = i3;
                                hi5Var2.D(iJ, h21Var3, obj2);
                                hi5Var2.H(iF, iA, obj2);
                                hi5Var = hi5Var2;
                                h21Var2 = h21Var3;
                                qm2Var2 = qm2Var3;
                                h21Var3 = h21Var2;
                                qm2Var3 = qm2Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                hi5Var2 = hi5Var;
                            case 60:
                                iArr = iArr2;
                                i2 = i3;
                                q2 q2Var3 = (q2) hi5Var2.v(iF, iA, obj2);
                                op7 op7VarM3 = hi5Var2.m(iA);
                                h21Var3.G(2);
                                h21Var3.m(q2Var3, op7VarM3, qm2Var3);
                                unsafe.putObject(obj2, hi5Var2.J(iA) & 1048575, q2Var3);
                                hi5Var2.H(iF, iA, obj2);
                                hi5Var = hi5Var2;
                                h21Var2 = h21Var3;
                                qm2Var2 = qm2Var3;
                                h21Var3 = h21Var2;
                                qm2Var3 = qm2Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                hi5Var2 = hi5Var;
                            case 61:
                                iArr = iArr2;
                                i2 = i3;
                                sj9.o(obj2, x(iJ), h21Var3.o());
                                hi5Var2.H(iF, iA, obj2);
                                hi5Var = hi5Var2;
                                h21Var2 = h21Var3;
                                qm2Var2 = qm2Var3;
                                h21Var3 = h21Var2;
                                qm2Var3 = qm2Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                hi5Var2 = hi5Var;
                            case 62:
                                iArr = iArr2;
                                i2 = i3;
                                long jX51 = x(iJ);
                                h21Var3.G(0);
                                sj9.o(obj2, jX51, Integer.valueOf(((d71) h21Var3.i0).A()));
                                hi5Var2.H(iF, iA, obj2);
                                hi5Var = hi5Var2;
                                h21Var2 = h21Var3;
                                qm2Var2 = qm2Var3;
                                h21Var3 = h21Var2;
                                qm2Var3 = qm2Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                hi5Var2 = hi5Var;
                            case 63:
                                iArr = iArr2;
                                i2 = i3;
                                h21Var3.G(0);
                                int iN2 = ((d71) h21Var3.i0).n();
                                hi5Var2.l(iA);
                                sj9.o(obj2, x(iJ), Integer.valueOf(iN2));
                                hi5Var2.H(iF, iA, obj2);
                                hi5Var = hi5Var2;
                                h21Var2 = h21Var3;
                                qm2Var2 = qm2Var3;
                                h21Var3 = h21Var2;
                                qm2Var3 = qm2Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                hi5Var2 = hi5Var;
                            case 64:
                                iArr = iArr2;
                                i2 = i3;
                                long jX52 = x(iJ);
                                h21Var3.G(5);
                                sj9.o(obj2, jX52, Integer.valueOf(((d71) h21Var3.i0).t()));
                                hi5Var2.H(iF, iA, obj2);
                                hi5Var = hi5Var2;
                                h21Var2 = h21Var3;
                                qm2Var2 = qm2Var3;
                                h21Var3 = h21Var2;
                                qm2Var3 = qm2Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                hi5Var2 = hi5Var;
                            case 65:
                                iArr = iArr2;
                                i2 = i3;
                                long jX53 = x(iJ);
                                h21Var3.G(1);
                                sj9.o(obj2, jX53, Long.valueOf(((d71) h21Var3.i0).u()));
                                hi5Var2.H(iF, iA, obj2);
                                hi5Var = hi5Var2;
                                h21Var2 = h21Var3;
                                qm2Var2 = qm2Var3;
                                h21Var3 = h21Var2;
                                qm2Var3 = qm2Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                hi5Var2 = hi5Var;
                            case 66:
                                iArr = iArr2;
                                i2 = i3;
                                long jX54 = x(iJ);
                                h21Var3.G(0);
                                sj9.o(obj2, jX54, Integer.valueOf(((d71) h21Var3.i0).v()));
                                hi5Var2.H(iF, iA, obj2);
                                hi5Var = hi5Var2;
                                h21Var2 = h21Var3;
                                qm2Var2 = qm2Var3;
                                h21Var3 = h21Var2;
                                qm2Var3 = qm2Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                hi5Var2 = hi5Var;
                            case 67:
                                iArr = iArr2;
                                i2 = i3;
                                long jX55 = x(iJ);
                                h21Var3.G(0);
                                sj9.o(obj2, jX55, Long.valueOf(((d71) h21Var3.i0).w()));
                                hi5Var2.H(iF, iA, obj2);
                                hi5Var = hi5Var2;
                                h21Var2 = h21Var3;
                                qm2Var2 = qm2Var3;
                                h21Var3 = h21Var2;
                                qm2Var3 = qm2Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                hi5Var2 = hi5Var;
                            case 68:
                                try {
                                    q2 q2Var4 = (q2) hi5Var2.v(iF, iA, obj2);
                                    op7 op7VarM4 = hi5Var2.m(iA);
                                    h21Var3.G(3);
                                    h21Var3.l(q2Var4, op7VarM4, qm2Var3);
                                    iArr = iArr2;
                                    i2 = i3;
                                    try {
                                        try {
                                            unsafe.putObject(obj2, hi5Var2.J(iA) & 1048575, q2Var4);
                                            hi5Var2.H(iF, iA, obj2);
                                            hi5Var = hi5Var2;
                                            h21Var2 = h21Var3;
                                            qm2Var2 = qm2Var3;
                                        } catch (Throwable th5) {
                                            th = th5;
                                            hi5Var = hi5Var2;
                                            i = i2;
                                            while (i4 < i) {
                                            }
                                            if (gj9VarA != null) {
                                            }
                                            throw th;
                                        }
                                    } catch (bu3 unused9) {
                                        hi5Var = hi5Var2;
                                        h21Var2 = h21Var3;
                                        qm2Var2 = qm2Var3;
                                        hj9Var.getClass();
                                        if (gj9VarA == null) {
                                        }
                                        if (!hj9.b(0, h21Var2, gj9VarA)) {
                                        }
                                        h21Var3 = h21Var2;
                                        qm2Var3 = qm2Var2;
                                        iArr2 = iArr;
                                        i3 = i2;
                                        hi5Var2 = hi5Var;
                                    }
                                } catch (bu3 unused10) {
                                    iArr = iArr2;
                                    i2 = i3;
                                } catch (Throwable th6) {
                                    th = th6;
                                    iArr = iArr2;
                                    i2 = i3;
                                }
                                h21Var3 = h21Var2;
                                qm2Var3 = qm2Var2;
                                iArr2 = iArr;
                                i3 = i2;
                                hi5Var2 = hi5Var;
                                break;
                            default:
                                if (gj9VarA == null) {
                                    hj9Var.getClass();
                                    gj9VarA = hj9.a(obj2);
                                }
                                hj9Var.getClass();
                                if (hj9.b(0, h21Var3, gj9VarA)) {
                                    hi5Var = hi5Var2;
                                    iArr = iArr2;
                                    i2 = i3;
                                    h21Var2 = h21Var3;
                                    qm2Var2 = qm2Var3;
                                    h21Var3 = h21Var2;
                                    qm2Var3 = qm2Var2;
                                    iArr2 = iArr;
                                    i3 = i2;
                                    hi5Var2 = hi5Var;
                                } else {
                                    while (i4 < i3) {
                                        hi5Var2.k(obj2, gj9VarA, iArr2[i4]);
                                        i4++;
                                    }
                                    if (gj9VarA == null) {
                                        return;
                                    }
                                }
                                break;
                        }
                    } catch (Throwable th7) {
                        th = th7;
                        hi5Var = hi5Var2;
                        iArr = iArr2;
                        i2 = i3;
                    }
                } else if (iF == Integer.MAX_VALUE) {
                    while (i4 < i3) {
                        hi5Var2.k(obj2, gj9VarA, iArr2[i4]);
                        i4++;
                    }
                    if (gj9VarA == null) {
                        return;
                    } else {
                        hj9Var.getClass();
                    }
                } else {
                    hj9Var.getClass();
                    if (gj9VarA == null) {
                        gj9VarA = hj9.a(obj2);
                    }
                    if (!hj9.b(0, h21Var3, gj9VarA)) {
                        while (i4 < i3) {
                            hi5Var2.k(obj2, gj9VarA, iArr2[i4]);
                            i4++;
                        }
                        if (gj9VarA == null) {
                            return;
                        }
                    }
                }
            } catch (Throwable th8) {
                th = th8;
                hi5Var = hi5Var2;
                iArr = iArr2;
                i = i3;
            }
        }
    }

    @Override // defpackage.op7
    public final l33 i() {
        this.j.getClass();
        return ((l33) this.e).i();
    }

    public final boolean j(l33 l33Var, l33 l33Var2, int i) {
        return n(i, l33Var) == n(i, l33Var2);
    }

    public final void k(Object obj, Object obj2, int i) {
        int i2 = this.a[i];
        if (sj9.h(J(i) & 1048575, obj) == null) {
            return;
        }
        l(i);
    }

    public final void l(int i) {
        if (this.b[((i / 3) * 2) + 1] == null) {
            return;
        }
        df5.b();
    }

    public final op7 m(int i) {
        int i2 = (i / 3) * 2;
        Object[] objArr = this.b;
        op7 op7Var = (op7) objArr[i2];
        if (op7Var != null) {
            return op7Var;
        }
        op7 op7VarA = uz6.c.a((Class) objArr[i2 + 1]);
        objArr[i2] = op7VarA;
        return op7VarA;
    }

    /* JADX WARN: Removed duplicated region for block: B:69:0x00f0 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00f1 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean n(int i, Object obj) {
        int i2 = this.a[i + 2];
        long j = i2 & 1048575;
        if (j == 1048575) {
            int iJ = J(i);
            long j2 = iJ & 1048575;
            switch (I(iJ)) {
                case 0:
                    return Double.doubleToRawLongBits(sj9.c.h(j2, obj)) != 0;
                case 1:
                    if (Float.floatToRawIntBits(sj9.c.i(j2, obj)) != 0) {
                    }
                    break;
                case 2:
                    if (sj9.g(j2, obj) != 0) {
                    }
                    break;
                case 3:
                    if (sj9.g(j2, obj) != 0) {
                    }
                    break;
                case 4:
                    if (sj9.f(j2, obj) != 0) {
                    }
                    break;
                case 5:
                    if (sj9.g(j2, obj) != 0) {
                    }
                    break;
                case 6:
                    if (sj9.f(j2, obj) != 0) {
                    }
                    break;
                case 7:
                    return sj9.c.g(j2, obj);
                case 8:
                    Object objH = sj9.h(j2, obj);
                    if (objH instanceof String) {
                        return !((String) objH).isEmpty();
                    }
                    if (objH instanceof bi0) {
                        return !bi0.Z.equals(objH);
                    }
                    w57.a();
                    return false;
                case 9:
                    if (sj9.h(j2, obj) != null) {
                    }
                    break;
                case DictionaryEntry.BASE_FORM /* 10 */:
                    return !bi0.Z.equals(sj9.h(j2, obj));
                case DictionaryEntry.READING /* 11 */:
                    if (sj9.f(j2, obj) != 0) {
                    }
                    break;
                case DictionaryEntry.PRONUNCIATION /* 12 */:
                    if (sj9.f(j2, obj) != 0) {
                    }
                    break;
                case 13:
                    if (sj9.f(j2, obj) != 0) {
                    }
                    break;
                case 14:
                    if (sj9.g(j2, obj) != 0) {
                    }
                    break;
                case 15:
                    if (sj9.f(j2, obj) != 0) {
                    }
                    break;
                case 16:
                    if (sj9.g(j2, obj) != 0) {
                    }
                    break;
                case 17:
                    if (sj9.h(j2, obj) != null) {
                    }
                    break;
                default:
                    w57.a();
                    return false;
            }
        } else if (((1 << (i2 >>> 20)) & sj9.f(j, obj)) != 0) {
        }
    }

    public final boolean o(Object obj, int i, int i2, int i3, int i4) {
        return i2 == 1048575 ? n(i, obj) : (i3 & i4) != 0;
    }

    public final boolean q(int i, int i2, Object obj) {
        return sj9.f((long) (this.a[i2 + 2] & 1048575), obj) == i;
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x009d, code lost:
    
        r9.put(r2, r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00a0, code lost:
    
        r10.i(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00a3, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void r(Object obj, int i, Object obj2, qm2 qm2Var, h21 h21Var) throws bu3 {
        long J = J(i) & 1048575;
        Object objH = sj9.h(J, obj);
        g65 g65Var = this.m;
        if (objH == null) {
            g65Var.getClass();
            objH = f65.Y.b();
            sj9.o(obj, J, objH);
        } else {
            g65Var.getClass();
            if (!((f65) objH).X) {
                Object objB = f65.Y.b();
                g65.a(objB, objH);
                sj9.o(obj, J, objB);
                objH = objB;
            }
        }
        g65Var.getClass();
        f65 f65Var = (f65) objH;
        z44 z44Var = ((e65) obj2).a;
        h21Var.G(2);
        d71 d71Var = (d71) h21Var.i0;
        int iJ = d71Var.j(d71Var.A());
        Object obj3 = z44Var.h0;
        Object objS = "";
        Object objS2 = obj3;
        while (true) {
            try {
                int iF = h21Var.f();
                if (iF == Integer.MAX_VALUE || d71Var.d()) {
                    break;
                }
                if (iF == 1) {
                    objS = h21Var.s((f1a) z44Var.Y, null, null);
                } else if (iF != 2) {
                    try {
                        if (!h21Var.I()) {
                            throw new cu3("Unable to parse map entry.");
                        }
                    } catch (bu3 unused) {
                        if (!h21Var.I()) {
                            throw new cu3("Unable to parse map entry.");
                        }
                    }
                } else {
                    objS2 = h21Var.s((f1a) z44Var.Z, obj3.getClass(), qm2Var);
                }
            } catch (Throwable th) {
                d71Var.i(iJ);
                throw th;
            }
        }
    }

    public final void s(Object obj, Object obj2, int i) {
        if (n(i, obj2)) {
            long J = J(i) & 1048575;
            Unsafe unsafe = o;
            Object object = unsafe.getObject(obj2, J);
            if (object == null) {
                df5.k("Source subfield ", this.a[i], " is present but null: ", obj2);
                return;
            }
            op7 op7VarM = m(i);
            if (!n(i, obj)) {
                if (p(object)) {
                    l33 l33VarI = op7VarM.i();
                    op7VarM.a(l33VarI, object);
                    unsafe.putObject(obj, J, l33VarI);
                } else {
                    unsafe.putObject(obj, J, object);
                }
                G(i, obj);
                return;
            }
            Object object2 = unsafe.getObject(obj, J);
            if (!p(object2)) {
                l33 l33VarI2 = op7VarM.i();
                op7VarM.a(l33VarI2, object2);
                unsafe.putObject(obj, J, l33VarI2);
                object2 = l33VarI2;
            }
            op7VarM.a(object2, object);
        }
    }

    public final void t(Object obj, Object obj2, int i) {
        int[] iArr = this.a;
        int i2 = iArr[i];
        if (q(i2, i, obj2)) {
            long J = J(i) & 1048575;
            Unsafe unsafe = o;
            Object object = unsafe.getObject(obj2, J);
            if (object == null) {
                df5.k("Source subfield ", iArr[i], " is present but null: ", obj2);
                return;
            }
            op7 op7VarM = m(i);
            if (!q(i2, i, obj)) {
                if (p(object)) {
                    l33 l33VarI = op7VarM.i();
                    op7VarM.a(l33VarI, object);
                    unsafe.putObject(obj, J, l33VarI);
                } else {
                    unsafe.putObject(obj, J, object);
                }
                H(i2, i, obj);
                return;
            }
            Object object2 = unsafe.getObject(obj, J);
            if (!p(object2)) {
                l33 l33VarI2 = op7VarM.i();
                op7VarM.a(l33VarI2, object2);
                unsafe.putObject(obj, J, l33VarI2);
                object2 = l33VarI2;
            }
            op7VarM.a(object2, object);
        }
    }

    public final Object u(int i, Object obj) {
        op7 op7VarM = m(i);
        long J = J(i) & 1048575;
        if (!n(i, obj)) {
            return op7VarM.i();
        }
        Object object = o.getObject(obj, J);
        if (p(object)) {
            return object;
        }
        l33 l33VarI = op7VarM.i();
        if (object != null) {
            op7VarM.a(l33VarI, object);
        }
        return l33VarI;
    }

    public final Object v(int i, int i2, Object obj) {
        op7 op7VarM = m(i2);
        if (!q(i, i2, obj)) {
            return op7VarM.i();
        }
        Object object = o.getObject(obj, J(i2) & 1048575);
        if (p(object)) {
            return object;
        }
        l33 l33VarI = op7VarM.i();
        if (object != null) {
            op7VarM.a(l33VarI, object);
        }
        return l33VarI;
    }
}
