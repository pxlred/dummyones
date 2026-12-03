package defpackage;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ni3 extends n72 {
    public static final ju1 h = new ju1((byte) 23);
    public final li3 g;

    public ni3(li3 li3Var) {
        this.g = li3Var;
    }

    public static int A0(byte[] bArr, int i, int i2) {
        int iB0 = B0(i, bArr);
        if (i2 == 0 || i2 == 3) {
            return iB0;
        }
        while (iB0 < bArr.length - 1) {
            if ((iB0 - i) % 2 == 0 && bArr[iB0 + 1] == 0) {
                return iB0;
            }
            iB0 = B0(iB0 + 1, bArr);
        }
        return bArr.length;
    }

    public static int B0(int i, byte[] bArr) {
        while (i < bArr.length) {
            if (bArr[i] == 0) {
                return i;
            }
            i++;
        }
        return bArr.length;
    }

    public static int C0(int i, i86 i86Var) {
        byte[] bArr = i86Var.a;
        int i2 = i86Var.b;
        int i3 = i2;
        while (true) {
            int i4 = i3 + 1;
            if (i4 >= i2 + i) {
                return i;
            }
            if ((bArr[i3] & 255) == 255 && bArr[i4] == 0) {
                System.arraycopy(bArr, i3 + 2, bArr, i4, (i - (i3 - i2)) - 2);
                i--;
            }
            i3 = i4;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x007a A[PHI: r3
      0x007a: PHI (r3v16 int) = (r3v5 int), (r3v19 int) binds: [B:42:0x0087, B:33:0x0077] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean D0(i86 i86Var, int i, int i2, boolean z) {
        int iD;
        long jD;
        int iH;
        int i3;
        int i4 = i86Var.b;
        while (true) {
            try {
                boolean z2 = true;
                if (i86Var.a() < i2) {
                    i86Var.N(i4);
                    return true;
                }
                if (i >= 3) {
                    iD = i86Var.m();
                    jD = i86Var.C();
                    iH = i86Var.H();
                } else {
                    iD = i86Var.D();
                    jD = i86Var.D();
                    iH = 0;
                }
                if (iD == 0 && jD == 0 && iH == 0) {
                    i86Var.N(i4);
                    return true;
                }
                if (i == 4 && !z) {
                    if ((8421504 & jD) != 0) {
                        i86Var.N(i4);
                        return false;
                    }
                    jD = (((jD >> 24) & 255) << 21) | (jD & 255) | (((jD >> 8) & 255) << 7) | (((jD >> 16) & 255) << 14);
                }
                if (i == 4) {
                    i3 = (iH & 64) != 0 ? 1 : 0;
                    if ((iH & 1) == 0) {
                        z2 = false;
                    }
                } else if (i == 3) {
                    i3 = (iH & 32) != 0 ? 1 : 0;
                    if ((iH & 128) == 0) {
                    }
                } else {
                    i3 = 0;
                    z2 = false;
                }
                if (z2) {
                    i3 += 4;
                }
                if (jD < i3) {
                    i86Var.N(i4);
                    return false;
                }
                if (i86Var.a() < jD) {
                    i86Var.N(i4);
                    return false;
                }
                i86Var.O((int) jD);
            } catch (Throwable th) {
                i86Var.N(i4);
                throw th;
            }
        }
    }

    public static xp j0(i86 i86Var, int i, int i2) {
        int iB0;
        String strConcat;
        int iA = i86Var.A();
        Charset charsetY0 = y0(iA);
        int i3 = i - 1;
        byte[] bArr = new byte[i3];
        i86Var.k(bArr, 0, i3);
        if (i2 == 2) {
            strConcat = "image/" + s38.d1(new String(bArr, 0, 3, StandardCharsets.ISO_8859_1));
            if ("image/jpg".equals(strConcat)) {
                strConcat = "image/jpeg";
            }
            iB0 = 2;
        } else {
            iB0 = B0(0, bArr);
            String strD1 = s38.d1(new String(bArr, 0, iB0, StandardCharsets.ISO_8859_1));
            strConcat = strD1.indexOf(47) == -1 ? "image/".concat(strD1) : strD1;
        }
        int i4 = bArr[iB0 + 1] & 255;
        int i5 = iB0 + 2;
        int iA0 = A0(bArr, i5, iA);
        String str = new String(bArr, i5, iA0 - i5, charsetY0);
        int iX0 = x0(iA) + iA0;
        return new xp(strConcat, str, i4, i3 <= iX0 ? ao9.b : Arrays.copyOfRange(bArr, iX0, i3));
    }

    public static kw0 k0(i86 i86Var, int i, int i2, boolean z, int i3, li3 li3Var) throws Throwable {
        int i4 = i86Var.b;
        int iB0 = B0(i4, i86Var.a);
        String str = new String(i86Var.a, i4, iB0 - i4, StandardCharsets.ISO_8859_1);
        i86Var.N(iB0 + 1);
        int iM = i86Var.m();
        int iM2 = i86Var.m();
        long jC = i86Var.C();
        if (jC == 4294967295L) {
            jC = -1;
        }
        long jC2 = i86Var.C();
        long j = jC2 == 4294967295L ? -1L : jC2;
        ArrayList arrayList = new ArrayList();
        int i5 = i4 + i;
        while (i86Var.b < i5) {
            oi3 oi3VarN0 = n0(i2, i86Var, z, i3, li3Var);
            if (oi3VarN0 != null) {
                arrayList.add(oi3VarN0);
            }
        }
        return new kw0(str, iM, iM2, jC, j, (oi3[]) arrayList.toArray(new oi3[0]));
    }

    public static lw0 l0(i86 i86Var, int i, int i2, boolean z, int i3, li3 li3Var) throws Throwable {
        int i4 = i86Var.b;
        int iB0 = B0(i4, i86Var.a);
        String str = new String(i86Var.a, i4, iB0 - i4, StandardCharsets.ISO_8859_1);
        i86Var.N(iB0 + 1);
        int iA = i86Var.A();
        boolean z2 = (iA & 2) != 0;
        boolean z3 = (iA & 1) != 0;
        int iA2 = i86Var.A();
        String[] strArr = new String[iA2];
        for (int i5 = 0; i5 < iA2; i5++) {
            int i6 = i86Var.b;
            int iB02 = B0(i6, i86Var.a);
            strArr[i5] = new String(i86Var.a, i6, iB02 - i6, StandardCharsets.ISO_8859_1);
            i86Var.N(iB02 + 1);
        }
        ArrayList arrayList = new ArrayList();
        int i7 = i4 + i;
        while (i86Var.b < i7) {
            oi3 oi3VarN0 = n0(i2, i86Var, z, i3, li3Var);
            if (oi3VarN0 != null) {
                arrayList.add(oi3VarN0);
            }
        }
        return new lw0(str, z2, z3, strArr, (oi3[]) arrayList.toArray(new oi3[0]));
    }

    public static jb1 m0(int i, i86 i86Var) {
        if (i < 4) {
            return null;
        }
        int iA = i86Var.A();
        Charset charsetY0 = y0(iA);
        byte[] bArr = new byte[3];
        i86Var.k(bArr, 0, 3);
        String str = new String(bArr, 0, 3);
        int i2 = i - 4;
        byte[] bArr2 = new byte[i2];
        i86Var.k(bArr2, 0, i2);
        int iA0 = A0(bArr2, 0, iA);
        String str2 = new String(bArr2, 0, iA0, charsetY0);
        int iX0 = x0(iA) + iA0;
        return new jb1(str, str2, r0(bArr2, iX0, A0(bArr2, iX0, iA), charsetY0));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:165:0x01f9  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x021c  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x022f A[Catch: all -> 0x0216, Exception -> 0x0218, OutOfMemoryError -> 0x021a, TRY_LEAVE, TryCatch #8 {Exception -> 0x0218, OutOfMemoryError -> 0x021a, all -> 0x0216, blocks: (B:171:0x0211, B:184:0x022a, B:185:0x022f), top: B:199:0x01ff }] */
    /* JADX WARN: Removed duplicated region for block: B:192:0x0251  */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v2, types: [oi3] */
    /* JADX WARN: Type inference failed for: r12v4 */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r1v2, types: [int] */
    /* JADX WARN: Type inference failed for: r1v21 */
    /* JADX WARN: Type inference failed for: r1v26 */
    /* JADX WARN: Type inference failed for: r1v27 */
    /* JADX WARN: Type inference failed for: r1v28, types: [i86] */
    /* JADX WARN: Type inference failed for: r1v29 */
    /* JADX WARN: Type inference failed for: r1v31 */
    /* JADX WARN: Type inference failed for: r1v35 */
    /* JADX WARN: Type inference failed for: r1v36 */
    /* JADX WARN: Type inference failed for: r1v37 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static oi3 n0(int i, i86 i86Var, boolean z, int i2, li3 li3Var) throws Throwable {
        int iE;
        int i3;
        ?? r1;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        int i4;
        int i5;
        int i6;
        i86 i86Var2;
        Throwable th;
        i86 i86Var3;
        ?? r12;
        i86 i86Var4;
        ji5 ob0Var;
        int i7 = i;
        int iA = i86Var.A();
        int iA2 = i86Var.A();
        int iA3 = i86Var.A();
        int iA4 = i7 >= 3 ? i86Var.A() : 0;
        if (i7 == 4) {
            iE = i86Var.E();
            if (!z) {
                iE = (((iE >> 24) & 255) << 21) | (iE & 255) | (((iE >> 8) & 255) << 7) | (((iE >> 16) & 255) << 14);
            }
        } else {
            iE = i7 == 3 ? i86Var.E() : i86Var.D();
        }
        int iC0 = iE;
        int iH = i7 >= 3 ? i86Var.H() : 0;
        if (iA == 0 && iA2 == 0 && iA3 == 0 && iA4 == 0 && iC0 == 0 && iH == 0) {
            i86Var.N(i86Var.c);
            return null;
        }
        int i8 = i86Var.b + iC0;
        if (i8 > i86Var.c) {
            r55.p0("Id3Decoder", "Frame size exceeds remaining tag data");
            i86Var.N(i86Var.c);
            return null;
        }
        if (li3Var != null) {
            boolean zG = li3Var.g(i7, iA, iA2, iA3, iA4);
            i7 = i7;
            r1 = iA;
            i3 = iA2;
            if (!zG) {
                i86Var.N(i8);
                return null;
            }
        } else {
            i3 = iA2;
            r1 = iA;
        }
        if (i7 == 3) {
            z2 = (iH & 128) != 0;
            z5 = (iH & 64) != 0;
            z6 = false;
            z4 = (iH & 32) != 0;
            z3 = z2;
        } else if (i7 == 4) {
            boolean z7 = (iH & 64) != 0;
            boolean z8 = (iH & 8) != 0;
            z5 = (iH & 4) != 0;
            z6 = (iH & 2) != 0;
            z3 = (iH & 1) != 0;
            boolean z9 = z8;
            z4 = z7;
            z2 = z9;
        } else {
            z2 = false;
            z3 = false;
            z4 = false;
            z5 = false;
            z6 = false;
        }
        if (z2 || z5) {
            r55.p0("Id3Decoder", "Skipping unsupported compressed or encrypted frame");
            i86Var.N(i8);
            return null;
        }
        if (z4) {
            iC0--;
            i86Var.O(1);
        }
        if (z3) {
            iC0 -= 4;
            i86Var.O(4);
        }
        if (z6) {
            iC0 = C0(iC0, i86Var);
        }
        try {
            try {
            } catch (Throwable th2) {
                th = th2;
                i86Var3 = i86Var;
            }
        } catch (Exception e) {
            e = e;
            int i9 = iC0;
            iC0 = i3;
            i3 = i9;
            i4 = r1;
            i5 = iA3;
            i6 = iA4;
            i86Var2 = i86Var;
            th = null;
            i86Var2.N(i8);
            r12 = th;
            if (r12 == 0) {
            }
            return r12;
        } catch (OutOfMemoryError e2) {
            e = e2;
            int i92 = iC0;
            iC0 = i3;
            i3 = i92;
            i4 = r1;
            i5 = iA3;
            i6 = iA4;
            i86Var2 = i86Var;
            th = null;
            i86Var2.N(i8);
            r12 = th;
            if (r12 == 0) {
            }
            return r12;
        }
        if (r1 == 84 && i3 == 88 && iA3 == 88 && (i7 == 2 || iA4 == 88)) {
            ob0Var = u0(iC0, i86Var);
        } else if (r1 == 84) {
            ob0Var = s0(iC0, i86Var, z0(i7, r1, i3, iA3, iA4));
        } else if (r1 == 87 && i3 == 88 && iA3 == 88 && (i7 == 2 || iA4 == 88)) {
            ob0Var = w0(iC0, i86Var);
        } else if (r1 == 87) {
            ob0Var = v0(iC0, i86Var, z0(i7, r1, i3, iA3, iA4));
        } else {
            if (r1 != 80 || i3 != 82 || iA3 != 73 || iA4 != 86) {
                th = null;
                try {
                } catch (Exception e3) {
                    e = e3;
                    int i10 = iC0;
                    iC0 = i3;
                    i3 = i10;
                    i4 = r1;
                    i5 = iA3;
                    i6 = iA4;
                    i86Var2 = i86Var;
                    i86Var2.N(i8);
                    r12 = th;
                    if (r12 == 0) {
                    }
                    return r12;
                } catch (OutOfMemoryError e4) {
                    e = e4;
                    int i102 = iC0;
                    iC0 = i3;
                    i3 = i102;
                    i4 = r1;
                    i5 = iA3;
                    i6 = iA4;
                    i86Var2 = i86Var;
                    i86Var2.N(i8);
                    r12 = th;
                    if (r12 == 0) {
                    }
                    return r12;
                }
                if (r1 != 71 || i3 != 69 || iA3 != 79 || (iA4 != 66 && i7 != 2)) {
                    if (i7 == 2) {
                        if (r1 == 80 && i3 == 73 && iA3 == 67) {
                            ob0Var = j0(i86Var, iC0, i7);
                        }
                        if (r1 != 67 && i3 == 79 && iA3 == 77 && (iA4 == 77 || i7 == 2)) {
                            ob0Var = m0(iC0, i86Var);
                        } else if (r1 != 67 && i3 == 72 && iA3 == 65 && iA4 == 80) {
                            int i11 = iC0;
                            iC0 = i3;
                            i3 = i11;
                            i4 = r1;
                            i5 = iA3;
                            i6 = iA4;
                            try {
                                ob0Var = k0(i86Var, i3, i7, z, i2, li3Var);
                                i7 = i;
                                r1 = i86Var;
                                r1.N(i8);
                                r12 = ob0Var;
                                e = th;
                            } catch (Exception e5) {
                                e = e5;
                                i7 = i;
                                i86Var2 = i86Var;
                                i86Var2.N(i8);
                                r12 = th;
                                if (r12 == 0) {
                                }
                                return r12;
                            } catch (OutOfMemoryError e6) {
                                e = e6;
                                i7 = i;
                                i86Var2 = i86Var;
                                i86Var2.N(i8);
                                r12 = th;
                                if (r12 == 0) {
                                }
                                return r12;
                            } catch (Throwable th3) {
                                th = th3;
                                i86Var3 = i86Var;
                                i86Var3.N(i8);
                                throw th;
                            }
                        } else {
                            int i12 = iC0;
                            iC0 = i3;
                            i3 = i12;
                            i4 = r1;
                            i5 = iA3;
                            i6 = iA4;
                            try {
                                if (i4 != 67 && iC0 == 84 && i5 == 79 && i6 == 67) {
                                    i7 = i;
                                    i86 i86Var5 = i86Var;
                                    ob0Var = l0(i86Var5, i3, i7, z, i2, li3Var);
                                    r1 = i86Var5;
                                } else {
                                    i7 = i;
                                    i86Var4 = i86Var;
                                    if (i4 != 77 && iC0 == 76 && i5 == 76 && i6 == 84) {
                                        ob0Var = p0(i3, i86Var4);
                                        r1 = i86Var4;
                                    } else {
                                        String strZ0 = z0(i7, i4, iC0, i5, i6);
                                        byte[] bArr = new byte[i3];
                                        i86Var4.k(bArr, 0, i3);
                                        ob0Var = new ob0(strZ0, bArr);
                                        r1 = i86Var4;
                                    }
                                }
                                r1.N(i8);
                                r12 = ob0Var;
                                e = th;
                            } catch (Exception e7) {
                                e = e7;
                                i86Var2 = r1;
                                i86Var2.N(i8);
                                r12 = th;
                                if (r12 == 0) {
                                }
                                return r12;
                            } catch (OutOfMemoryError e8) {
                                e = e8;
                                i86Var2 = r1;
                                i86Var2.N(i8);
                                r12 = th;
                                if (r12 == 0) {
                                }
                                return r12;
                            } catch (Throwable th4) {
                                th = th4;
                                i86Var3 = r1;
                                i86Var3.N(i8);
                                throw th;
                            }
                        }
                    } else if (r1 == 65 && i3 == 80 && iA3 == 73 && iA4 == 67) {
                        ob0Var = j0(i86Var, iC0, i7);
                    } else {
                        if (r1 != 67) {
                        }
                        if (r1 != 67) {
                            int i122 = iC0;
                            iC0 = i3;
                            i3 = i122;
                            i4 = r1;
                            i5 = iA3;
                            i6 = iA4;
                            if (i4 != 67) {
                                i7 = i;
                                i86Var4 = i86Var;
                                if (i4 != 77) {
                                    String strZ02 = z0(i7, i4, iC0, i5, i6);
                                    byte[] bArr2 = new byte[i3];
                                    i86Var4.k(bArr2, 0, i3);
                                    ob0Var = new ob0(strZ02, bArr2);
                                    r1 = i86Var4;
                                    r1.N(i8);
                                    r12 = ob0Var;
                                    e = th;
                                }
                            }
                        }
                    }
                    if (r12 == 0) {
                        r55.q0("Id3Decoder", "Failed to decode frame: id=" + z0(i7, i4, iC0, i5, i6) + ", frameSize=" + i3, e);
                    }
                    return r12;
                }
                ob0Var = o0(iC0, i86Var);
                int i13 = iC0;
                iC0 = i3;
                i3 = i13;
                i4 = r1;
                i5 = iA3;
                i6 = iA4;
                r1 = i86Var;
                r1.N(i8);
                r12 = ob0Var;
                e = th;
                if (r12 == 0) {
                }
                return r12;
            }
            ob0Var = q0(iC0, i86Var);
        }
        int i14 = iC0;
        iC0 = i3;
        i3 = i14;
        i4 = r1;
        i5 = iA3;
        i6 = iA4;
        r1 = i86Var;
        th = null;
        r1.N(i8);
        r12 = ob0Var;
        e = th;
        if (r12 == 0) {
        }
        return r12;
    }

    public static u33 o0(int i, i86 i86Var) {
        int iA = i86Var.A();
        Charset charsetY0 = y0(iA);
        int i2 = i - 1;
        byte[] bArr = new byte[i2];
        i86Var.k(bArr, 0, i2);
        int iB0 = B0(0, bArr);
        String strK = tj5.k(new String(bArr, 0, iB0, StandardCharsets.ISO_8859_1));
        int i3 = iB0 + 1;
        int iA0 = A0(bArr, i3, iA);
        String strR0 = r0(bArr, i3, iA0, charsetY0);
        int iX0 = x0(iA) + iA0;
        int iA02 = A0(bArr, iX0, iA);
        String strR02 = r0(bArr, iX0, iA02, charsetY0);
        int iX02 = x0(iA) + iA02;
        return new u33(strK, strR0, strR02, i2 <= iX02 ? ao9.b : Arrays.copyOfRange(bArr, iX02, i2));
    }

    public static bl5 p0(int i, i86 i86Var) {
        int iH = i86Var.H();
        int iD = i86Var.D();
        int iD2 = i86Var.D();
        int iA = i86Var.A();
        int iA2 = i86Var.A();
        bv0 bv0Var = new bv0();
        bv0Var.l(i86Var);
        int i2 = ((i - 10) * 8) / (iA + iA2);
        int[] iArr = new int[i2];
        int[] iArr2 = new int[i2];
        for (int i3 = 0; i3 < i2; i3++) {
            int iG = bv0Var.g(iA);
            int iG2 = bv0Var.g(iA2);
            iArr[i3] = iG;
            iArr2[i3] = iG2;
        }
        return new bl5(iH, iD, iD2, iArr, iArr2);
    }

    public static wv6 q0(int i, i86 i86Var) {
        byte[] bArr = new byte[i];
        i86Var.k(bArr, 0, i);
        int iB0 = B0(0, bArr);
        String str = new String(bArr, 0, iB0, StandardCharsets.ISO_8859_1);
        int i2 = iB0 + 1;
        return new wv6(str, i <= i2 ? ao9.b : Arrays.copyOfRange(bArr, i2, i));
    }

    public static String r0(byte[] bArr, int i, int i2, Charset charset) {
        return (i2 <= i || i2 > bArr.length) ? "" : new String(bArr, i, i2 - i, charset);
    }

    public static p69 s0(int i, i86 i86Var, String str) {
        if (i < 1) {
            return null;
        }
        int iA = i86Var.A();
        int i2 = i - 1;
        byte[] bArr = new byte[i2];
        i86Var.k(bArr, 0, i2);
        return new p69(str, null, t0(bArr, iA, 0));
    }

    public static jd7 t0(byte[] bArr, int i, int i2) {
        if (i2 >= bArr.length) {
            return fm3.n("");
        }
        cm3 cm3VarJ = fm3.j();
        int iA0 = A0(bArr, i2, i);
        while (i2 < iA0) {
            cm3VarJ.c(new String(bArr, i2, iA0 - i2, y0(i)));
            i2 = x0(i) + iA0;
            iA0 = A0(bArr, i2, i);
        }
        jd7 jd7VarF = cm3VarJ.f();
        return jd7VarF.isEmpty() ? fm3.n("") : jd7VarF;
    }

    public static p69 u0(int i, i86 i86Var) {
        if (i < 1) {
            return null;
        }
        int iA = i86Var.A();
        int i2 = i - 1;
        byte[] bArr = new byte[i2];
        i86Var.k(bArr, 0, i2);
        int iA0 = A0(bArr, 0, iA);
        return new p69("TXXX", new String(bArr, 0, iA0, y0(iA)), t0(bArr, iA, x0(iA) + iA0));
    }

    public static hl9 v0(int i, i86 i86Var, String str) {
        byte[] bArr = new byte[i];
        i86Var.k(bArr, 0, i);
        return new hl9(str, null, new String(bArr, 0, B0(0, bArr), StandardCharsets.ISO_8859_1));
    }

    public static hl9 w0(int i, i86 i86Var) {
        if (i < 1) {
            return null;
        }
        int iA = i86Var.A();
        int i2 = i - 1;
        byte[] bArr = new byte[i2];
        i86Var.k(bArr, 0, i2);
        int iA0 = A0(bArr, 0, iA);
        String str = new String(bArr, 0, iA0, y0(iA));
        int iX0 = x0(iA) + iA0;
        return new hl9("WXXX", str, r0(bArr, iX0, B0(iX0, bArr), StandardCharsets.ISO_8859_1));
    }

    public static int x0(int i) {
        return (i == 0 || i == 3) ? 1 : 2;
    }

    public static Charset y0(int i) {
        return i != 1 ? i != 2 ? i != 3 ? StandardCharsets.ISO_8859_1 : StandardCharsets.UTF_8 : StandardCharsets.UTF_16BE : StandardCharsets.UTF_16;
    }

    public static String z0(int i, int i2, int i3, int i4, int i5) {
        return i == 2 ? String.format(Locale.US, "%c%c%c", Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4)) : String.format(Locale.US, "%c%c%c%c", Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf(i5));
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x009b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x009c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final li5 i0(int i, byte[] bArr) throws Throwable {
        mi3 mi3Var;
        ArrayList arrayList = new ArrayList();
        i86 i86Var = new i86(i, bArr);
        boolean z = false;
        if (i86Var.a() < 10) {
            r55.p0("Id3Decoder", "Data too short to be an ID3 tag");
        } else {
            int iD = i86Var.D();
            if (iD == 4801587) {
                int iA = i86Var.A();
                i86Var.O(1);
                int iA2 = i86Var.A();
                int iZ = i86Var.z();
                if (iA == 2) {
                    if ((iA2 & 64) != 0) {
                        r55.p0("Id3Decoder", "Skipped ID3 tag with majorVersion=2 and undefined compression scheme");
                    }
                    mi3Var = new mi3(iA, iZ, iA >= 4 && (iA2 & 128) != 0);
                } else {
                    if (iA == 3) {
                        if ((iA2 & 64) != 0) {
                            int iM = i86Var.m();
                            i86Var.O(iM);
                            iZ -= iM + 4;
                        }
                    } else if (iA == 4) {
                        if ((iA2 & 64) != 0) {
                            int iZ2 = i86Var.z();
                            i86Var.O(iZ2 - 4);
                            iZ -= iZ2;
                        }
                        if ((iA2 & 16) != 0) {
                            iZ -= 10;
                        }
                    } else {
                        wl1.z("Skipped ID3 tag with unsupported majorVersion=", iA, "Id3Decoder");
                    }
                    if (iA >= 4) {
                        mi3Var = new mi3(iA, iZ, iA >= 4 && (iA2 & 128) != 0);
                    }
                }
                if (mi3Var != null) {
                    return null;
                }
                short s = mi3Var.a;
                int i2 = i86Var.b;
                int i3 = s == 2 ? 6 : 10;
                int iC0 = mi3Var.c;
                if (mi3Var.b) {
                    iC0 = C0(iC0, i86Var);
                }
                i86Var.M(i2 + iC0);
                if (!D0(i86Var, s, i3, false)) {
                    if (s != 4 || !D0(i86Var, 4, i3, true)) {
                        wl1.z("Failed to validate ID3 tag with majorVersion=", s, "Id3Decoder");
                        return null;
                    }
                    z = true;
                }
                while (i86Var.a() >= i3) {
                    oi3 oi3VarN0 = n0(s, i86Var, z, i3, this.g);
                    if (oi3VarN0 != null) {
                        arrayList.add(oi3VarN0);
                    }
                }
                return new li5(arrayList);
            }
            r55.p0("Id3Decoder", "Unexpected first three bytes of ID3 tag header: 0x".concat(String.format("%06X", Integer.valueOf(iD))));
        }
        mi3Var = null;
        if (mi3Var != null) {
        }
    }

    @Override // defpackage.n72
    public final li5 w(oi5 oi5Var, ByteBuffer byteBuffer) {
        return i0(byteBuffer.limit(), byteBuffer.array());
    }
}
