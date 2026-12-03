package defpackage;

import java.io.EOFException;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class b {
    public static final byte[] a;
    public static final long[] b;

    static {
        byte[] bytes = "0123456789abcdef".getBytes(cx0.a);
        bytes.getClass();
        a = bytes;
        b = new long[]{-1, 9, 99, 999, 9999, 99999, 999999, 9999999, 99999999, 999999999, 9999999999L, 99999999999L, 999999999999L, 9999999999999L, 99999999999999L, 999999999999999L, 9999999999999999L, 99999999999999999L, 999999999999999999L, Long.MAX_VALUE};
    }

    public static final boolean a(pt7 pt7Var, int i, byte[] bArr, int i2, int i3) {
        int i4 = pt7Var.c;
        byte[] bArr2 = pt7Var.a;
        while (i2 < i3) {
            if (i == i4) {
                pt7Var = pt7Var.f;
                pt7Var.getClass();
                byte[] bArr3 = pt7Var.a;
                bArr2 = bArr3;
                i = pt7Var.b;
                i4 = pt7Var.c;
            }
            if (bArr2[i] != bArr[i2]) {
                return false;
            }
            i++;
            i2++;
        }
        return true;
    }

    public static final String b(tf0 tf0Var, long j) throws EOFException {
        if (j > 0) {
            long j2 = j - 1;
            if (tf0Var.p(j2) == 13) {
                String strK = tf0Var.K(j2, cx0.a);
                tf0Var.skip(2L);
                return strK;
            }
        }
        String strK2 = tf0Var.K(j, cx0.a);
        tf0Var.skip(1L);
        return strK2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0057, code lost:
    
        if (r18 == false) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0059, code lost:
    
        return -2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0079, code lost:
    
        return r9;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final int c(tf0 tf0Var, i26 i26Var, boolean z) {
        int i;
        int i2;
        int i3;
        pt7 pt7Var;
        int i4;
        pt7 pt7Var2 = tf0Var.X;
        if (pt7Var2 != null) {
            byte[] bArr = pt7Var2.a;
            int i5 = pt7Var2.b;
            int i6 = pt7Var2.c;
            int[] iArr = i26Var.Y;
            pt7 pt7Var3 = pt7Var2;
            int i7 = -1;
            int i8 = 0;
            loop0: while (true) {
                int i9 = i8 + 1;
                int i10 = iArr[i8];
                int i11 = i8 + 2;
                int i12 = iArr[i9];
                if (i12 != -1) {
                    i7 = i12;
                }
                if (pt7Var3 == null) {
                    break;
                }
                if (i10 >= 0) {
                    int i13 = i5 + 1;
                    int i14 = bArr[i5] & 255;
                    int i15 = i11 + i10;
                    while (i11 != i15) {
                        if (i14 == iArr[i11]) {
                            i = iArr[i11 + i10];
                            if (i13 == i6) {
                                pt7Var3 = pt7Var3.f;
                                pt7Var3.getClass();
                                int i16 = pt7Var3.b;
                                byte[] bArr2 = pt7Var3.a;
                                i2 = pt7Var3.c;
                                if (pt7Var3 == pt7Var2) {
                                    i3 = i16;
                                    bArr = bArr2;
                                    pt7Var3 = null;
                                } else {
                                    i3 = i16;
                                    bArr = bArr2;
                                }
                            } else {
                                i2 = i6;
                                i3 = i13;
                            }
                            if (i >= 0) {
                                return i;
                            }
                            int i17 = i2;
                            i8 = -i;
                            i5 = i3;
                            i6 = i17;
                        } else {
                            i11++;
                        }
                    }
                    break loop0;
                }
                int i18 = (i10 * (-1)) + i11;
                while (true) {
                    int i19 = i5 + 1;
                    int i20 = i11 + 1;
                    if ((bArr[i5] & 255) != iArr[i11]) {
                        break loop0;
                    }
                    boolean z2 = i20 == i18;
                    if (i19 == i6) {
                        pt7Var3.getClass();
                        pt7 pt7Var4 = pt7Var3.f;
                        pt7Var4.getClass();
                        i3 = pt7Var4.b;
                        byte[] bArr3 = pt7Var4.a;
                        i4 = pt7Var4.c;
                        if (pt7Var4 != pt7Var2) {
                            pt7Var = pt7Var4;
                            bArr = bArr3;
                        } else {
                            if (!z2) {
                                break loop0;
                            }
                            bArr = bArr3;
                            pt7Var = null;
                        }
                    } else {
                        pt7Var = pt7Var3;
                        i4 = i6;
                        i3 = i19;
                    }
                    if (z2) {
                        i = iArr[i20];
                        int i21 = i4;
                        pt7Var3 = pt7Var;
                        i2 = i21;
                        break;
                    }
                    i5 = i3;
                    i6 = i4;
                    pt7Var3 = pt7Var;
                    i11 = i20;
                }
            }
        } else {
            return z ? -2 : -1;
        }
    }
}
