package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.util.Range;
import android.util.Size;
import android.util.SparseArray;
import java.util.ArrayList;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class eb2 implements jr8 {
    public static final byte[] l0 = {0, 7, 8, 15};
    public static final byte[] m0 = {0, 119, -120, -1};
    public static final byte[] n0 = {0, 17, 34, 51, 68, 85, 102, 119, -120, -103, -86, -69, -52, -35, -18, -1};
    public Object X;
    public Object Y;
    public Object Z;
    public Object h0;
    public Object i0;
    public Object j0;
    public Object k0;

    public static byte[] b(int i, int i2, bv0 bv0Var) {
        byte[] bArr = new byte[i];
        for (int i3 = 0; i3 < i; i3++) {
            bArr[i3] = (byte) bv0Var.g(i2);
        }
        return bArr;
    }

    public static int[] c() {
        int[] iArr = new int[16];
        iArr[0] = 0;
        for (int i = 1; i < 16; i++) {
            if (i < 8) {
                iArr[i] = e(255, (i & 1) != 0 ? 255 : 0, (i & 2) != 0 ? 255 : 0, (i & 4) != 0 ? 255 : 0);
            } else {
                iArr[i] = e(255, (i & 1) != 0 ? 127 : 0, (i & 2) != 0 ? 127 : 0, (i & 4) == 0 ? 0 : 127);
            }
        }
        return iArr;
    }

    public static int[] d() {
        int[] iArr = new int[256];
        iArr[0] = 0;
        for (int i = 0; i < 256; i++) {
            if (i < 8) {
                iArr[i] = e(63, (i & 1) != 0 ? 255 : 0, (i & 2) != 0 ? 255 : 0, (i & 4) == 0 ? 0 : 255);
            } else {
                int i2 = i & 136;
                if (i2 == 0) {
                    iArr[i] = e(255, ((i & 1) != 0 ? 85 : 0) + ((i & 16) != 0 ? 170 : 0), ((i & 2) != 0 ? 85 : 0) + ((i & 32) != 0 ? 170 : 0), ((i & 4) == 0 ? 0 : 85) + ((i & 64) == 0 ? 0 : 170));
                } else if (i2 == 8) {
                    iArr[i] = e(127, ((i & 1) != 0 ? 85 : 0) + ((i & 16) != 0 ? 170 : 0), ((i & 2) != 0 ? 85 : 0) + ((i & 32) != 0 ? 170 : 0), ((i & 4) == 0 ? 0 : 85) + ((i & 64) == 0 ? 0 : 170));
                } else if (i2 == 128) {
                    iArr[i] = e(255, ((i & 1) != 0 ? 43 : 0) + 127 + ((i & 16) != 0 ? 85 : 0), ((i & 2) != 0 ? 43 : 0) + 127 + ((i & 32) != 0 ? 85 : 0), ((i & 4) == 0 ? 0 : 43) + 127 + ((i & 64) == 0 ? 0 : 85));
                } else if (i2 == 136) {
                    iArr[i] = e(255, ((i & 1) != 0 ? 43 : 0) + ((i & 16) != 0 ? 85 : 0), ((i & 2) != 0 ? 43 : 0) + ((i & 32) != 0 ? 85 : 0), ((i & 4) == 0 ? 0 : 43) + ((i & 64) == 0 ? 0 : 85));
                }
            }
        }
        return iArr;
    }

    public static int e(int i, int i2, int i3, int i4) {
        return (i << 24) | (i2 << 16) | (i3 << 8) | i4;
    }

    /* JADX WARN: Removed duplicated region for block: B:111:0x01d5 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:115:0x01f5  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0203 A[LOOP:3: B:87:0x0156->B:119:0x0203, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:133:0x01ff A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void f(byte[] bArr, int[] iArr, int i, int i2, int i3, Paint paint, Canvas canvas) {
        char c;
        char c2;
        boolean z;
        int iG;
        int iG2;
        int i4;
        byte[] bArr2;
        boolean z2;
        int iG3;
        int iG4;
        int iG5;
        int i5;
        int i6;
        int i7;
        boolean z3;
        int iG6;
        int i8;
        Paint paint2 = paint;
        bv0 bv0Var = new bv0(bArr.length, bArr);
        int i9 = i2;
        int i10 = i3;
        byte[] bArrB = null;
        byte[] bArrB2 = null;
        byte[] bArrB3 = null;
        while (bv0Var.b() != 0) {
            int i11 = 8;
            int iG7 = bv0Var.g(8);
            if (iG7 != 240) {
                int i12 = 3;
                int i13 = 2;
                int i14 = 4;
                switch (iG7) {
                    case 16:
                        byte[] bArr3 = i == 3 ? bArrB == null ? m0 : bArrB : i == 2 ? bArrB3 == null ? l0 : bArrB3 : null;
                        boolean z4 = false;
                        while (true) {
                            int iG8 = bv0Var.g(2);
                            if (iG8 != 0) {
                                z = z4;
                                iG = iG8;
                                iG2 = 1;
                            } else if (bv0Var.f()) {
                                int iG9 = bv0Var.g(3) + 3;
                                z = z4;
                                iG = bv0Var.g(2);
                                iG2 = iG9;
                            } else {
                                if (bv0Var.f()) {
                                    z = z4;
                                    iG2 = 1;
                                    c = '\b';
                                    c2 = 4;
                                } else {
                                    int iG10 = bv0Var.g(2);
                                    if (iG10 == 0) {
                                        c = '\b';
                                        c2 = 4;
                                        z = true;
                                    } else if (iG10 == 1) {
                                        c = '\b';
                                        c2 = 4;
                                        z = z4;
                                        iG2 = 2;
                                    } else if (iG10 == 2) {
                                        c = '\b';
                                        c2 = 4;
                                        iG2 = bv0Var.g(4) + 12;
                                        iG = bv0Var.g(2);
                                        z = z4;
                                        if (iG2 == 0) {
                                            i4 = i9;
                                            i9 = i4 + iG2;
                                            if (!z) {
                                            }
                                        }
                                    } else if (iG10 != 3) {
                                        z = z4;
                                        c = '\b';
                                        c2 = 4;
                                    } else {
                                        c = '\b';
                                        int iG11 = bv0Var.g(8) + 29;
                                        iG = bv0Var.g(2);
                                        z = z4;
                                        iG2 = iG11;
                                        c2 = 4;
                                        if (iG2 == 0 || paint2 == null) {
                                            i4 = i9;
                                        } else {
                                            if (bArr3 != 0) {
                                                iG = bArr3[iG];
                                            }
                                            paint2.setColor(iArr[iG]);
                                            i4 = i9;
                                            canvas.drawRect(i9, i10, i9 + iG2, i10 + 1, paint2);
                                        }
                                        i9 = i4 + iG2;
                                        if (!z) {
                                            bv0Var.c();
                                            break;
                                        } else {
                                            paint2 = paint;
                                            z4 = z;
                                        }
                                    }
                                    iG = 0;
                                    iG2 = 0;
                                    if (iG2 == 0) {
                                    }
                                }
                                iG = 0;
                                if (iG2 == 0) {
                                }
                            }
                            c = '\b';
                            c2 = 4;
                            if (iG2 == 0) {
                            }
                        }
                    case 17:
                        if (i == 3) {
                            bArr2 = bArrB2 == null ? n0 : bArrB2;
                        } else {
                            bArr2 = null;
                        }
                        boolean z5 = false;
                        while (true) {
                            int iG12 = bv0Var.g(i14);
                            if (iG12 != 0) {
                                z2 = z5;
                                iG5 = iG12;
                                iG3 = 1;
                            } else if (bv0Var.f()) {
                                if (bv0Var.f()) {
                                    int iG13 = bv0Var.g(i13);
                                    if (iG13 == 0) {
                                        z2 = z5;
                                        iG3 = 1;
                                    } else if (iG13 != 1) {
                                        if (iG13 == i13) {
                                            iG3 = bv0Var.g(i14) + 9;
                                            iG4 = bv0Var.g(i14);
                                        } else if (iG13 != i12) {
                                            z2 = z5;
                                            iG3 = 0;
                                        } else {
                                            iG3 = bv0Var.g(i11) + 25;
                                            iG4 = bv0Var.g(i14);
                                        }
                                        iG5 = iG4;
                                    } else {
                                        z2 = z5;
                                        iG3 = i13;
                                    }
                                    iG5 = 0;
                                } else {
                                    iG3 = bv0Var.g(i13) + 4;
                                    iG5 = bv0Var.g(i14);
                                }
                                z2 = z5;
                            } else {
                                int iG14 = bv0Var.g(i12);
                                if (iG14 != 0) {
                                    iG3 = iG14 + 2;
                                    z2 = z5;
                                    iG5 = 0;
                                } else {
                                    z2 = true;
                                    iG3 = 0;
                                    iG5 = 0;
                                }
                            }
                            if (iG3 == 0 || paint2 == null) {
                                i5 = i9;
                                i6 = i12;
                                i7 = i13;
                            } else {
                                if (bArr2 != 0) {
                                    iG5 = bArr2[iG5];
                                }
                                paint2.setColor(iArr[iG5]);
                                i6 = i12;
                                i7 = 2;
                                i5 = i9;
                                canvas.drawRect(i9, i10, i9 + iG3, i10 + 1, paint2);
                            }
                            i9 = i5 + iG3;
                            if (z2) {
                                bv0Var.c();
                                break;
                            } else {
                                z5 = z2;
                                i12 = i6;
                                i13 = i7;
                                i14 = 4;
                                i11 = 8;
                            }
                        }
                    case 18:
                        boolean z6 = false;
                        while (true) {
                            int iG15 = bv0Var.g(8);
                            if (iG15 != 0) {
                                z3 = z6;
                                iG6 = 1;
                            } else if (bv0Var.f()) {
                                z3 = z6;
                                iG6 = bv0Var.g(7);
                                iG15 = bv0Var.g(8);
                            } else {
                                int iG16 = bv0Var.g(7);
                                if (iG16 != 0) {
                                    z3 = z6;
                                    iG6 = iG16;
                                    iG15 = 0;
                                } else {
                                    z3 = true;
                                    iG15 = 0;
                                    iG6 = 0;
                                }
                            }
                            if (iG6 == 0 || paint2 == null) {
                                i8 = i9;
                            } else {
                                paint2.setColor(iArr[iG15]);
                                i8 = i9;
                                canvas.drawRect(i9, i10, i9 + iG6, i10 + 1, paint2);
                            }
                            i9 = i8 + iG6;
                            if (z3) {
                                break;
                            } else {
                                z6 = z3;
                            }
                        }
                        break;
                    default:
                        switch (iG7) {
                            case 32:
                                bArrB3 = b(4, 4, bv0Var);
                                break;
                            case 33:
                                bArrB = b(4, 8, bv0Var);
                                break;
                            case 34:
                                bArrB2 = b(16, 8, bv0Var);
                                break;
                        }
                }
            } else {
                i10 += 2;
                i9 = i2;
            }
            paint2 = paint;
        }
    }

    public static ya2 g(bv0 bv0Var, int i) {
        int iG;
        int i2;
        int iG2;
        int iG3;
        int iG4;
        int i3 = 8;
        int iG5 = bv0Var.g(8);
        bv0Var.o(8);
        int i4 = 2;
        int i5 = i - 2;
        int i6 = 0;
        int[] iArr = {0, -1, -16777216, -8421505};
        int[] iArrC = c();
        int[] iArrD = d();
        while (i5 > 0) {
            int iG6 = bv0Var.g(i3);
            int iG7 = bv0Var.g(i3);
            int[] iArr2 = (iG7 & 128) != 0 ? iArr : (iG7 & 64) != 0 ? iArrC : iArrD;
            if ((iG7 & 1) != 0) {
                iG3 = bv0Var.g(i3);
                iG4 = bv0Var.g(i3);
                iG = bv0Var.g(i3);
                iG2 = bv0Var.g(i3);
                i2 = i5 - 6;
            } else {
                int iG8 = bv0Var.g(6) << i4;
                int iG9 = bv0Var.g(4) << 4;
                iG = bv0Var.g(4) << 4;
                i2 = i5 - 4;
                iG2 = bv0Var.g(i4) << 6;
                iG3 = iG8;
                iG4 = iG9;
            }
            if (iG3 == 0) {
                iG4 = i6;
                iG = iG4;
                iG2 = 255;
            }
            double d = iG3;
            double d2 = iG4 - 128;
            double d3 = iG - 128;
            iArr2[iG6] = e((byte) (255 - (iG2 & 255)), ao9.h((int) ((1.402d * d2) + d), 0, 255), ao9.h((int) ((d - (0.34414d * d3)) - (d2 * 0.71414d)), 0, 255), ao9.h((int) ((d3 * 1.772d) + d), 0, 255));
            i5 = i2;
            i6 = 0;
            iG5 = iG5;
            iArrD = iArrD;
            i3 = 8;
            i4 = 2;
        }
        return new ya2(iG5, iArr, iArrC, iArrD);
    }

    public static za2 h(bv0 bv0Var) {
        byte[] bArr;
        int iG = bv0Var.g(16);
        bv0Var.o(4);
        int iG2 = bv0Var.g(2);
        boolean zF = bv0Var.f();
        bv0Var.o(1);
        byte[] bArr2 = ao9.b;
        if (iG2 != 1) {
            if (iG2 == 0) {
                int iG3 = bv0Var.g(16);
                int iG4 = bv0Var.g(16);
                if (iG3 > 0) {
                    bArr2 = new byte[iG3];
                    bv0Var.j(iG3, bArr2);
                }
                if (iG4 > 0) {
                    bArr = new byte[iG4];
                    bv0Var.j(iG4, bArr);
                }
            }
            return new za2(iG, zF, bArr2, bArr);
        }
        bv0Var.o(bv0Var.g(8) * 16);
        bArr = bArr2;
        return new za2(iG, zF, bArr2, bArr);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0078  */
    @Override // defpackage.jr8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void E(byte[] bArr, int i, int i2, ir8 ir8Var, ui1 ui1Var) {
        nq1 nq1Var;
        SparseArray sparseArray;
        int i3;
        int i4;
        ArrayList arrayList;
        Paint paint;
        int i5;
        int i6;
        SparseArray sparseArray2;
        int i7;
        bb2 bb2Var;
        int i8;
        int i9;
        int[] iArr;
        int i10;
        int[] iArr2;
        SparseArray sparseArray3;
        int i11;
        Paint paint2;
        int i12;
        bb2 bb2Var2;
        int i13;
        int iG;
        int i14;
        int i15;
        eb2 eb2Var = this;
        bv0 bv0Var = new bv0(i + i2, bArr);
        bv0Var.m(i);
        Paint paint3 = (Paint) eb2Var.Y;
        Canvas canvas = (Canvas) eb2Var.Z;
        db2 db2Var = (db2) eb2Var.j0;
        SparseArray sparseArray4 = db2Var.f;
        SparseArray sparseArray5 = db2Var.g;
        int i16 = db2Var.b;
        SparseArray sparseArray6 = db2Var.c;
        SparseArray sparseArray7 = db2Var.d;
        SparseArray sparseArray8 = db2Var.e;
        int i17 = db2Var.a;
        while (bv0Var.b() >= 48 && bv0Var.g(8) == 15) {
            int iG2 = bv0Var.g(8);
            int iG3 = bv0Var.g(16);
            int iG4 = bv0Var.g(16);
            int iD = bv0Var.d() + iG4;
            if (iG4 * 8 > bv0Var.b()) {
                r55.p0("DvbParser", "Data field length exceeds limit");
                bv0Var.o(bv0Var.b());
                sparseArray3 = sparseArray5;
                i11 = i16;
                paint2 = paint3;
                i12 = i17;
            } else {
                switch (iG2) {
                    case 16:
                        sparseArray3 = sparseArray5;
                        i11 = i16;
                        paint2 = paint3;
                        if (iG3 == i17) {
                            my5 my5Var = db2Var.i;
                            int i18 = 8;
                            bv0Var.g(8);
                            int iG5 = bv0Var.g(4);
                            int iG6 = bv0Var.g(2);
                            bv0Var.o(2);
                            int i19 = iG4 - 2;
                            SparseArray sparseArray9 = new SparseArray();
                            while (i19 > 0) {
                                int iG7 = bv0Var.g(i18);
                                bv0Var.o(i18);
                                sparseArray9.put(iG7, new ab2(bv0Var.g(16), bv0Var.g(16)));
                                i17 = i17;
                                i19 -= 6;
                                i18 = 8;
                            }
                            i12 = i17;
                            my5 my5Var2 = new my5((byte) 3, iG5, iG6, sparseArray9);
                            if (iG6 != 0) {
                                db2Var.i = my5Var2;
                                sparseArray6.clear();
                                sparseArray7.clear();
                                sparseArray8.clear();
                                break;
                            } else if (my5Var != null && my5Var.Y != iG5) {
                                db2Var.i = my5Var2;
                                break;
                            }
                        } else {
                            i12 = i17;
                            break;
                        }
                        break;
                    case 17:
                        my5 my5Var3 = db2Var.i;
                        if (iG3 != i17 || my5Var3 == null) {
                            sparseArray3 = sparseArray5;
                            i11 = i16;
                            paint2 = paint3;
                        } else {
                            int iG8 = bv0Var.g(8);
                            bv0Var.o(4);
                            boolean zF = bv0Var.f();
                            bv0Var.o(3);
                            int iG9 = bv0Var.g(16);
                            int iG10 = bv0Var.g(16);
                            bv0Var.g(3);
                            int iG11 = bv0Var.g(3);
                            int i20 = 2;
                            bv0Var.o(2);
                            int iG12 = bv0Var.g(8);
                            int iG13 = bv0Var.g(8);
                            int iG14 = bv0Var.g(4);
                            int iG15 = bv0Var.g(2);
                            bv0Var.o(2);
                            int i21 = iG4 - 10;
                            SparseArray sparseArray10 = new SparseArray();
                            while (i21 > 0) {
                                int i22 = i16;
                                int i23 = i21;
                                int iG16 = bv0Var.g(16);
                                int iG17 = bv0Var.g(i20);
                                bv0Var.g(i20);
                                Paint paint4 = paint3;
                                int iG18 = bv0Var.g(12);
                                SparseArray sparseArray11 = sparseArray5;
                                bv0Var.o(4);
                                int iG19 = bv0Var.g(12);
                                int i24 = i23 - 6;
                                if (iG17 == 1 || iG17 == 2) {
                                    bv0Var.g(8);
                                    bv0Var.g(8);
                                    i24 = i23 - 8;
                                }
                                sparseArray10.put(iG16, new cb2(iG18, iG19));
                                i21 = i24;
                                i16 = i22;
                                paint3 = paint4;
                                sparseArray5 = sparseArray11;
                                i20 = 2;
                            }
                            sparseArray3 = sparseArray5;
                            i11 = i16;
                            paint2 = paint3;
                            bb2 bb2Var3 = new bb2(iG8, zF, iG9, iG10, iG11, iG12, iG13, iG14, iG15, sparseArray10);
                            if (my5Var3.Z == 0 && (bb2Var2 = (bb2) sparseArray6.get(iG8)) != null) {
                                SparseArray sparseArray12 = bb2Var2.j;
                                for (int i25 = 0; i25 < sparseArray12.size(); i25++) {
                                    bb2Var3.j.put(sparseArray12.keyAt(i25), (cb2) sparseArray12.valueAt(i25));
                                }
                            }
                            sparseArray6.put(bb2Var3.a, bb2Var3);
                        }
                        i12 = i17;
                        break;
                    case 18:
                        if (iG3 == i17) {
                            ya2 ya2VarG = g(bv0Var, iG4);
                            sparseArray7.put(ya2VarG.a, ya2VarG);
                        } else if (iG3 == i16) {
                            ya2 ya2VarG2 = g(bv0Var, iG4);
                            sparseArray4.put(ya2VarG2.a, ya2VarG2);
                        }
                        sparseArray3 = sparseArray5;
                        i11 = i16;
                        paint2 = paint3;
                        i12 = i17;
                        break;
                    case 19:
                        if (iG3 == i17) {
                            za2 za2VarH = h(bv0Var);
                            sparseArray8.put(za2VarH.a, za2VarH);
                        } else if (iG3 == i16) {
                            za2 za2VarH2 = h(bv0Var);
                            sparseArray5.put(za2VarH2.a, za2VarH2);
                        }
                        sparseArray3 = sparseArray5;
                        i11 = i16;
                        paint2 = paint3;
                        i12 = i17;
                        break;
                    case 20:
                        if (iG3 == i17) {
                            bv0Var.o(4);
                            boolean zF2 = bv0Var.f();
                            bv0Var.o(3);
                            int iG20 = bv0Var.g(16);
                            int iG21 = bv0Var.g(16);
                            if (zF2) {
                                int iG22 = bv0Var.g(16);
                                int iG23 = bv0Var.g(16);
                                int iG24 = bv0Var.g(16);
                                i13 = iG23;
                                iG = bv0Var.g(16);
                                i15 = iG24;
                                i14 = iG22;
                            } else {
                                i13 = iG20;
                                iG = iG21;
                                i14 = 0;
                                i15 = 0;
                            }
                            db2Var.h = new i90(iG20, iG21, i14, i13, i15, iG);
                        }
                        sparseArray3 = sparseArray5;
                        i11 = i16;
                        paint2 = paint3;
                        i12 = i17;
                        break;
                }
                bv0Var.p(iD - bv0Var.d());
            }
            i17 = i12;
            i16 = i11;
            paint3 = paint2;
            sparseArray5 = sparseArray3;
        }
        SparseArray sparseArray13 = sparseArray5;
        Paint paint5 = paint3;
        my5 my5Var4 = db2Var.i;
        if (my5Var4 == null) {
            xt2 xt2Var = fm3.Y;
            nq1Var = new nq1(-9223372036854775807L, -9223372036854775807L, jd7.i0);
        } else {
            i90 i90Var = db2Var.h;
            if (i90Var == null) {
                i90Var = (i90) eb2Var.h0;
            }
            int i26 = i90Var.b;
            int i27 = i90Var.a;
            Bitmap bitmap = (Bitmap) eb2Var.k0;
            if (bitmap == null || i27 + 1 != bitmap.getWidth() || i26 + 1 != ((Bitmap) eb2Var.k0).getHeight()) {
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i27 + 1, i26 + 1, Bitmap.Config.ARGB_8888);
                eb2Var.k0 = bitmapCreateBitmap;
                canvas.setBitmap(bitmapCreateBitmap);
            }
            ArrayList arrayList2 = new ArrayList();
            SparseArray sparseArray14 = (SparseArray) my5Var4.h0;
            int i28 = 0;
            while (i28 < sparseArray14.size()) {
                canvas.save();
                ab2 ab2Var = (ab2) sparseArray14.valueAt(i28);
                bb2 bb2Var4 = (bb2) sparseArray6.get(sparseArray14.keyAt(i28));
                int i29 = ab2Var.a + i90Var.c;
                int i30 = ab2Var.b + i90Var.e;
                int i31 = bb2Var4.c;
                int i32 = bb2Var4.f;
                SparseArray sparseArray15 = sparseArray14;
                int i33 = bb2Var4.d;
                int i34 = i26;
                int i35 = i29 + i31;
                int i36 = i27;
                SparseArray sparseArray16 = sparseArray6;
                int i37 = i30 + i33;
                int i38 = i28;
                canvas.clipRect(i29, i30, Math.min(i35, i90Var.d), Math.min(i37, i90Var.f));
                ya2 ya2Var = (ya2) sparseArray7.get(i32);
                if (ya2Var == null && (ya2Var = (ya2) sparseArray4.get(i32)) == null) {
                    ya2Var = (ya2) eb2Var.i0;
                }
                int[] iArr3 = ya2Var.b;
                int[] iArr4 = ya2Var.c;
                int[] iArr5 = ya2Var.d;
                i90 i90Var2 = i90Var;
                SparseArray sparseArray17 = bb2Var4.j;
                SparseArray sparseArray18 = sparseArray4;
                int i39 = 0;
                while (i39 < sparseArray17.size()) {
                    int iKeyAt = sparseArray17.keyAt(i39);
                    SparseArray sparseArray19 = sparseArray17;
                    cb2 cb2Var = (cb2) sparseArray17.valueAt(i39);
                    za2 za2Var = (za2) sparseArray8.get(iKeyAt);
                    int i40 = i39;
                    SparseArray sparseArray20 = sparseArray13;
                    if (za2Var == null) {
                        za2Var = (za2) sparseArray20.get(iKeyAt);
                    }
                    za2 za2Var2 = za2Var;
                    if (za2Var2 != null) {
                        sparseArray13 = sparseArray20;
                        Paint paint6 = za2Var2.b ? null : (Paint) eb2Var.X;
                        bb2 bb2Var5 = bb2Var4;
                        int i41 = bb2Var5.e;
                        int i42 = cb2Var.a + i29;
                        int i43 = cb2Var.b + i30;
                        if (i41 == 3) {
                            sparseArray2 = sparseArray8;
                            i10 = i30;
                            iArr2 = iArr5;
                        } else if (i41 == 2) {
                            sparseArray2 = sparseArray8;
                            i10 = i30;
                            iArr2 = iArr4;
                        } else {
                            sparseArray2 = sparseArray8;
                            i10 = i30;
                            iArr2 = iArr3;
                        }
                        i8 = i29;
                        i9 = i31;
                        bb2Var = bb2Var5;
                        iArr = iArr4;
                        i6 = i33;
                        i7 = i10;
                        f(za2Var2.c, iArr2, i41, i42, i43, paint6, canvas);
                        f(za2Var2.d, iArr2, i41, i42, i43 + 1, paint6, canvas);
                    } else {
                        i6 = i33;
                        sparseArray13 = sparseArray20;
                        sparseArray2 = sparseArray8;
                        i7 = i30;
                        bb2Var = bb2Var4;
                        i8 = i29;
                        i9 = i31;
                        iArr = iArr4;
                    }
                    eb2Var = this;
                    i29 = i8;
                    i30 = i7;
                    bb2Var4 = bb2Var;
                    i39 = i40 + 1;
                    i33 = i6;
                    sparseArray17 = sparseArray19;
                    iArr4 = iArr;
                    sparseArray8 = sparseArray2;
                    i31 = i9;
                }
                int i44 = i33;
                SparseArray sparseArray21 = sparseArray8;
                int i45 = i30;
                bb2 bb2Var6 = bb2Var4;
                int i46 = i29;
                int i47 = i31;
                int[] iArr6 = iArr4;
                if (bb2Var6.b) {
                    int i48 = bb2Var6.e;
                    if (i48 == 3) {
                        i5 = iArr5[bb2Var6.g];
                        paint = paint5;
                    } else {
                        i5 = i48 == 2 ? iArr6[bb2Var6.h] : iArr3[bb2Var6.i];
                        paint = paint5;
                    }
                    paint.setColor(i5);
                    sparseArray = sparseArray7;
                    i3 = i34;
                    i4 = i36;
                    arrayList = arrayList2;
                    canvas.drawRect(i46, i45, i35, i37, paint);
                } else {
                    sparseArray = sparseArray7;
                    i3 = i34;
                    i4 = i36;
                    arrayList = arrayList2;
                    paint = paint5;
                }
                Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap((Bitmap) this.k0, i46, i45, i47, i44);
                float f = i4;
                float f2 = i46 / f;
                float f3 = i45;
                float f4 = i3;
                arrayList.add(new kq1(null, null, null, bitmapCreateBitmap2, f3 / f4, 0, 0, f2, 0, Integer.MIN_VALUE, -3.4028235E38f, i47 / f, i44 / f4, false, -16777216, Integer.MIN_VALUE, 0.0f, 0));
                canvas.drawColor(0, PorterDuff.Mode.CLEAR);
                canvas.restore();
                eb2Var = this;
                paint5 = paint;
                sparseArray7 = sparseArray;
                i26 = i3;
                i27 = i4;
                arrayList2 = arrayList;
                sparseArray14 = sparseArray15;
                sparseArray6 = sparseArray16;
                sparseArray4 = sparseArray18;
                sparseArray8 = sparseArray21;
                i28 = i38 + 1;
                i90Var = i90Var2;
            }
            nq1Var = new nq1(-9223372036854775807L, -9223372036854775807L, arrayList2);
        }
        ui1Var.accept(nq1Var);
    }

    public z30 a() {
        String strConcat = ((Size) this.X) == null ? " resolution" : "";
        if (((Size) this.Y) == null) {
            strConcat = strConcat.concat(" originalConfiguredResolution");
        }
        if (((sb2) this.Z) == null) {
            strConcat = strConcat.concat(" dynamicRange");
        }
        if (((Integer) this.h0) == null) {
            strConcat = strConcat.concat(" sessionType");
        }
        if (((Range) this.i0) == null) {
            strConcat = strConcat.concat(" expectedFrameRateRange");
        }
        if (((Boolean) this.k0) == null) {
            strConcat = strConcat.concat(" zslDisabled");
        }
        if (strConcat.isEmpty()) {
            return new z30((Size) this.X, (Size) this.Y, (sb2) this.Z, ((Integer) this.h0).intValue(), (Range) this.i0, (wg1) this.j0, ((Boolean) this.k0).booleanValue());
        }
        qi0.p("Missing required properties:".concat(strConcat));
        return null;
    }

    @Override // defpackage.jr8
    public void reset() {
        db2 db2Var = (db2) this.j0;
        db2Var.c.clear();
        db2Var.d.clear();
        db2Var.e.clear();
        db2Var.f.clear();
        db2Var.g.clear();
        db2Var.h = null;
        db2Var.i = null;
    }
}
