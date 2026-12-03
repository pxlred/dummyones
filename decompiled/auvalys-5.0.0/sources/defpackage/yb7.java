package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.EnumMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class yb7 extends vt8 implements v13 {
    public final /* synthetic */ char i0;
    public final /* synthetic */ short[] j0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public yb7(int i, short[] sArr, ek1 ek1Var) {
        super(2, ek1Var);
        this.i0 = i;
        this.j0 = sArr;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        return ((yb7) o((ek1) obj2, (im1) obj)).q(dj9.a);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        return new yb7(this.i0, this.j0, ek1Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:149:0x0346 A[EDGE_INSN: B:245:0x0346->B:149:0x0346 BREAK  A[LOOP:14: B:142:0x032c->B:148:0x0343], EDGE_INSN: B:246:0x0346->B:149:0x0346 BREAK  A[LOOP:14: B:142:0x032c->B:148:0x0343], EDGE_INSN: B:149:0x0346->B:150:0x034e BREAK  A[LOOP:15: B:152:0x0354->B:158:0x036d]] */
    @Override // defpackage.t90
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object q(Object obj) {
        short[] sArrCopyOf;
        short[] sArr;
        double[] dArrA;
        int i;
        Object obj2;
        short[] sArr2;
        r81 r81Var;
        l77 l77Var;
        EnumMap enumMap;
        double[] dArr;
        int i2;
        int i3;
        l77 l77Var2;
        double[] dArr2;
        int i4;
        EnumMap enumMap2;
        Object next;
        p48 p48Var;
        double[] dArr3;
        double[] dArr4;
        int i5;
        double[][] dArr5;
        x32.R(obj);
        char c = this.i0;
        uf7 uf7Var = new uf7(c);
        short[] sArr3 = this.j0;
        int length = sArr3.length;
        if (c == 16000) {
            sArrCopyOf = Arrays.copyOf(sArr3, length);
        } else {
            int i6 = uf7Var.b;
            long j = i6;
            long j2 = uf7Var.c;
            int i7 = (int) ((length * j) / j2);
            short[] sArr4 = new short[i7];
            int i8 = 0;
            while (i8 < i7) {
                long j3 = i8 * j2;
                int i9 = (int) (j3 / j);
                int i10 = (int) (j3 % j);
                double[][] dArr6 = uf7Var.d;
                if (dArr6 == null || (dArrA = dArr6[i10]) == null) {
                    sArr = sArr4;
                    dArrA = uf7Var.a(i10 / i6);
                } else {
                    sArr = sArr4;
                }
                double d = 0.0d;
                int i11 = 0;
                while (i11 < 48) {
                    int i12 = (i9 - 23) + i11;
                    if (i12 < 0 || i12 >= length) {
                        i = i7;
                    } else {
                        i = i7;
                        d = (sArr3[i12] * dArrA[i11]) + d;
                    }
                    i11++;
                    i7 = i;
                }
                sArr[i8] = (short) v62.B(k75.l0(d), -32768, 32767);
                i8++;
                i7 = i7;
                sArr4 = sArr;
            }
            sArrCopyOf = sArr4;
        }
        int i13 = 2048;
        short[] sArr5 = new short[2048];
        r81 r81Var2 = new r81((byte) 11);
        l77 l77Var3 = (l77) r81Var2.X;
        int i14 = l77Var3.a;
        double[] dArr7 = new double[i14];
        na6 na6Var = new na6(i14);
        EnumMap enumMap3 = (EnumMap) na6Var.f;
        double[] dArr8 = (double[]) na6Var.e;
        qr1 qr1Var = (qr1) na6Var.d;
        int length2 = sArrCopyOf.length;
        if (length2 >= 0) {
            Object obj3 = null;
            if (length2 <= sArrCopyOf.length) {
                int i15 = 0;
                int i16 = 0;
                int i17 = 0;
                while (i15 < length2) {
                    Object obj4 = obj3;
                    if (na6Var.b >= 1500) {
                        break;
                    }
                    int iMin = Math.min(128 - i16, length2 - i15);
                    int i18 = i15 + iMin;
                    while (i15 < i18) {
                        sArr5[i17] = sArrCopyOf[i15];
                        i17 = (i17 + 1) % i13;
                        i15++;
                    }
                    i16 += iMin;
                    if (i16 == 128) {
                        double[] dArr9 = (double[]) r81Var2.i0;
                        double[] dArr10 = (double[]) r81Var2.h0;
                        double[] dArr11 = (double[]) r81Var2.Z;
                        dArr = dArr8;
                        if (sArr5.length == i13) {
                            int length3 = dArr7.length;
                            int i19 = l77Var3.a;
                            if (length3 >= i19) {
                                int i20 = i17;
                                int i21 = 0;
                                while (true) {
                                    sArr2 = sArr5;
                                    if (i21 >= 2048) {
                                        break;
                                    }
                                    EnumMap enumMap4 = enumMap3;
                                    int i22 = i21;
                                    dArr11[i22] = sArr2[i20] * ((double[]) r81Var2.Y)[i22];
                                    int i23 = i20 + 1;
                                    i20 = i23 == 2048 ? 0 : i23;
                                    i21 = i22 + 1;
                                    sArr5 = sArr2;
                                    enumMap3 = enumMap4;
                                }
                                EnumMap enumMap5 = enumMap3;
                                double[] dArr12 = l77Var3.j;
                                double[] dArr13 = l77Var3.i;
                                int i24 = l77Var3.b;
                                r81Var = r81Var2;
                                if (dArr11.length < 2048 || dArr10.length < i19 || dArr9.length < i19) {
                                    qi0.n("Failed requirement.");
                                    return obj4;
                                }
                                for (int i25 = 0; i25 < i24; i25++) {
                                    int i26 = l77Var3.d[i25];
                                    int i27 = i25 * 2;
                                    dArr13[i26] = dArr11[i27];
                                    dArr12[i26] = dArr11[i27 + 1];
                                }
                                int i28 = 1;
                                while (i28 < i24) {
                                    int i29 = i28 * 2;
                                    int i30 = i24 / i29;
                                    double[] dArr14 = dArr9;
                                    int i31 = 0;
                                    while (i31 < i24) {
                                        int i32 = i31;
                                        int i33 = 0;
                                        while (i33 < i28) {
                                            int i34 = i28;
                                            int i35 = i33 * i30;
                                            double d2 = l77Var3.e[i35];
                                            double d3 = l77Var3.f[i35];
                                            int i36 = i32 + i33;
                                            int i37 = i36 + i34;
                                            double d4 = dArr13[i37];
                                            double d5 = dArr12[i37];
                                            double d6 = (d4 * d2) - (d5 * d3);
                                            double d7 = (d5 * d2) + (d4 * d3);
                                            dArr13[i37] = dArr13[i36] - d6;
                                            dArr12[i37] = dArr12[i36] - d7;
                                            dArr13[i36] = dArr13[i36] + d6;
                                            dArr12[i36] = dArr12[i36] + d7;
                                            i33++;
                                            i28 = i34;
                                        }
                                        i31 = i32 + i29;
                                    }
                                    i28 = i29;
                                    dArr9 = dArr14;
                                }
                                double[] dArr15 = dArr9;
                                if (i24 >= 0) {
                                    int i38 = 0;
                                    while (true) {
                                        int i39 = i38 == i24 ? 0 : i38;
                                        int i40 = i38 == 0 ? 0 : i24 - i38;
                                        double d8 = dArr13[i39];
                                        double d9 = dArr12[i39];
                                        double d10 = dArr13[i40];
                                        double d11 = dArr12[i40];
                                        double d12 = (d8 + d10) * 0.5d;
                                        double d13 = (d9 - d11) * 0.5d;
                                        double d14 = (d9 + d11) * 0.5d;
                                        double d15 = (d10 - d8) * 0.5d;
                                        double d16 = l77Var3.g[i38];
                                        double d17 = l77Var3.h[i38];
                                        dArr10[i38] = (d17 * d15) + (d16 * d14) + d12;
                                        dArr15[i38] = ((d16 * d15) + d13) - (d17 * d14);
                                        if (i38 == i24) {
                                            break;
                                        }
                                        i38++;
                                    }
                                }
                                for (int i41 = 0; i41 < i19; i41++) {
                                    double d18 = dArr10[i41];
                                    double d19 = dArr15[i41];
                                    double d20 = ((d19 * d19) + (d18 * d18)) * 7.62939453125E-6d;
                                    if (d20 < 1.0E-10d) {
                                        d20 = 1.0E-10d;
                                    }
                                    dArr7[i41] = d20;
                                }
                                int i42 = na6Var.b;
                                qr1 qr1Var2 = (qr1) na6Var.c;
                                byte b = qr1Var2.X;
                                double[][] dArr16 = (double[][]) qr1Var2.Y;
                                double[] dArr17 = dArr16[Math.floorMod(i42, (int) b)];
                                dArr17.getClass();
                                int i43 = na6Var.a;
                                System.arraycopy(dArr7, 0, dArr17, 0, i43);
                                na6Var.b++;
                                int i44 = i42 - 6;
                                double[] dArr18 = ((double[][]) qr1Var.Y)[Math.floorMod(i44, (int) qr1Var.X)];
                                rt.G0(dArr18);
                                int i45 = 0;
                                while (i45 < 4) {
                                    int i46 = na6.i[i45] + i44;
                                    if (i46 < 0 || i46 > i42) {
                                        i5 = i42;
                                        dArr5 = dArr16;
                                    } else {
                                        double[] dArr19 = dArr16[Math.floorMod(i46, (int) b)];
                                        i5 = i42;
                                        int i47 = i43 - 3;
                                        dArr5 = dArr16;
                                        if (i47 >= 0) {
                                            int i48 = 0;
                                            while (true) {
                                                double d21 = dArr19[i48];
                                                int i49 = i48 + 1;
                                                double d22 = dArr19[i49];
                                                if (d22 > d21) {
                                                    d21 = d22;
                                                }
                                                double d23 = dArr19[i48 + 2];
                                                if (d23 > d21) {
                                                    d21 = d23;
                                                }
                                                if (d21 > dArr18[i48]) {
                                                    dArr18[i48] = d21;
                                                }
                                                if (i48 == i47) {
                                                    break;
                                                }
                                                i48 = i49;
                                            }
                                        }
                                        for (int i50 = i43 - 2; i50 < i43; i50++) {
                                            double d24 = dArr19[i50];
                                            if (d24 > dArr18[i50]) {
                                                dArr18[i50] = d24;
                                            }
                                        }
                                    }
                                    i45++;
                                    i42 = i5;
                                    dArr16 = dArr5;
                                }
                                int i51 = i42;
                                double[][] dArr20 = dArr16;
                                int i52 = i51 - 45;
                                if (i52 >= 0) {
                                    double[][] dArr21 = (double[][]) na6Var.h;
                                    double[][] dArr22 = (double[][]) na6Var.g;
                                    double[] dArr23 = dArr20[Math.floorMod(i52, (int) b)];
                                    int i53 = i51 - 48;
                                    double[] dArr24 = i53 < -6 ? dArr : ((double[][]) qr1Var.Y)[Math.floorMod(i53, (int) qr1Var.X)];
                                    int i54 = 0;
                                    while (i54 < 7) {
                                        int[] iArr = na6.k;
                                        double[][] dArr25 = dArr21;
                                        int i55 = i53 - iArr[i54];
                                        if (i55 < -6) {
                                            dArr3 = dArr23;
                                            dArr4 = dArr;
                                        } else {
                                            dArr3 = dArr23;
                                            dArr4 = ((double[][]) qr1Var.Y)[Math.floorMod(i55, (int) qr1Var.X)];
                                        }
                                        dArr22[i54] = dArr4;
                                        int i56 = iArr[i54] + i53;
                                        dArr25[i54] = i56 < -6 ? dArr : ((double[][]) qr1Var.Y)[Math.floorMod(i56, (int) qr1Var.X)];
                                        i54++;
                                        dArr21 = dArr25;
                                        dArr23 = dArr3;
                                    }
                                    double[][] dArr26 = dArr21;
                                    double[] dArr27 = dArr23;
                                    int i57 = 7;
                                    int i58 = 10;
                                    while (i58 < 1015) {
                                        double d25 = dArr27[i58];
                                        if (d25 >= 0.015625d) {
                                            int i59 = i58 - 1;
                                            if (d25 >= dArr24[i59]) {
                                                int i60 = 0;
                                                while (true) {
                                                    if (i60 < 4) {
                                                        int i61 = na6.j[i60];
                                                        if (d25 <= dArr24[i59 - i61] || d25 <= dArr24[i59 + i61]) {
                                                            break;
                                                        }
                                                        i60++;
                                                    } else {
                                                        for (int i62 = 0; i62 < i57; i62++) {
                                                            double[] dArr28 = dArr22[i62];
                                                            dArr28.getClass();
                                                            if (d25 > dArr28[i59]) {
                                                                double[] dArr29 = dArr26[i62];
                                                                dArr29.getClass();
                                                                if (d25 > dArr29[i59]) {
                                                                }
                                                            }
                                                        }
                                                        double d26 = dArr27[i58];
                                                        if (d26 < 0.015625d) {
                                                            d26 = 0.015625d;
                                                        }
                                                        i3 = i58;
                                                        double dLog = (Math.log(d26) * 1477.3d) + 6144.0d;
                                                        double d27 = dArr27[i59];
                                                        if (d27 < 0.015625d) {
                                                            d27 = 0.015625d;
                                                        }
                                                        double dLog2 = (Math.log(d27) * 1477.3d) + 6144.0d;
                                                        double d28 = dArr27[i3 + 1];
                                                        double dLog3 = (Math.log(d28 >= 0.015625d ? d28 : 0.015625d) * 1477.3d) + 6144.0d;
                                                        double d29 = ((2.0d * dLog) - dLog2) - dLog3;
                                                        if (d29 <= 0.0d) {
                                                            l77Var2 = l77Var3;
                                                            dArr2 = dArr24;
                                                            i4 = i17;
                                                        } else {
                                                            i4 = i17;
                                                            double d30 = (((dLog3 - dLog2) * 32.0d) / d29) + (i3 * 64);
                                                            double d31 = (16000.0d * d30) / 131072.0d;
                                                            p48.Z.getClass();
                                                            if (d31 == 5500.0d) {
                                                                p48Var = p48.h0;
                                                                l77Var2 = l77Var3;
                                                                dArr2 = dArr24;
                                                            } else {
                                                                Iterator it = p48.j0.iterator();
                                                                while (true) {
                                                                    if (!it.hasNext()) {
                                                                        l77Var2 = l77Var3;
                                                                        dArr2 = dArr24;
                                                                        next = obj4;
                                                                        break;
                                                                    }
                                                                    next = it.next();
                                                                    p48 p48Var2 = (p48) next;
                                                                    l77Var2 = l77Var3;
                                                                    dArr2 = dArr24;
                                                                    if (d31 >= p48Var2.X && d31 < p48Var2.Y) {
                                                                        break;
                                                                    }
                                                                    l77Var3 = l77Var2;
                                                                    dArr24 = dArr2;
                                                                }
                                                                p48Var = (p48) next;
                                                            }
                                                            if (p48Var == null) {
                                                                break;
                                                            }
                                                            r48 r48Var = new r48(i52, v62.B((int) dLog, 0, 65535), v62.B((int) d30, 0, 65535));
                                                            enumMap2 = enumMap5;
                                                            Object arrayList = enumMap2.get(p48Var);
                                                            if (arrayList == null) {
                                                                arrayList = new ArrayList();
                                                                enumMap2.put((EnumMap) p48Var, (p48) arrayList);
                                                            }
                                                            ((List) arrayList).add(r48Var);
                                                        }
                                                    }
                                                }
                                                i3 = i58;
                                                l77Var2 = l77Var3;
                                                dArr2 = dArr24;
                                                i4 = i17;
                                                enumMap2 = enumMap5;
                                            } else {
                                                i3 = i58;
                                                l77Var2 = l77Var3;
                                                dArr2 = dArr24;
                                                i4 = i17;
                                                enumMap2 = enumMap5;
                                            }
                                        }
                                        i58 = i3 + 1;
                                        enumMap5 = enumMap2;
                                        i17 = i4;
                                        l77Var3 = l77Var2;
                                        dArr24 = dArr2;
                                        i57 = 7;
                                    }
                                }
                                l77Var = l77Var3;
                                i2 = i17;
                                enumMap = enumMap5;
                                i16 = 0;
                            }
                        }
                        qi0.n("Failed requirement.");
                        return obj4;
                    }
                    sArr2 = sArr5;
                    r81Var = r81Var2;
                    l77Var = l77Var3;
                    enumMap = enumMap3;
                    dArr = dArr8;
                    i2 = i17;
                    enumMap3 = enumMap;
                    i15 = i18;
                    obj3 = obj4;
                    dArr8 = dArr;
                    i17 = i2;
                    r81Var2 = r81Var;
                    sArr5 = sArr2;
                    l77Var3 = l77Var;
                    i13 = 2048;
                }
                EnumMap enumMap6 = enumMap3;
                int i63 = na6Var.b * 128;
                EnumMap enumMap7 = new EnumMap(p48.class);
                for (Map.Entry entry : enumMap6.entrySet()) {
                    p48 p48Var3 = (p48) entry.getKey();
                    List list = (List) entry.getValue();
                    list.getClass();
                    if (!list.isEmpty()) {
                        enumMap7.put((EnumMap) p48Var3, (p48) i81.s1(list));
                    }
                }
                return new i00(i63, enumMap7);
            }
            obj2 = null;
        } else {
            obj2 = null;
        }
        qi0.m(u06.j(length2, sArrCopyOf.length, "range 0 + ", " is outside an array of "));
        return obj2;
    }
}
