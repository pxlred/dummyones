package defpackage;

import android.graphics.Bitmap;
import android.graphics.Rect;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.zip.Inflater;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class yv9 implements jr8 {
    public static final nq1 i0;
    public final i86 X = new i86();
    public final i86 Y = new i86();
    public final xv9 Z;
    public Inflater h0;

    static {
        xt2 xt2Var = fm3.Y;
        i0 = new nq1(-9223372036854775807L, -9223372036854775807L, jd7.i0);
    }

    public yv9(List list) throws NumberFormatException {
        int i;
        xv9 xv9Var = new xv9();
        this.Z = xv9Var;
        String strTrim = new String((byte[]) list.get(0), StandardCharsets.UTF_8).trim();
        String str = ao9.a;
        for (String str2 : strTrim.split("\\r?\\n", -1)) {
            if (str2.startsWith("palette: ")) {
                String[] strArrSplit = str2.substring(9).split(",", -1);
                xv9Var.f = new int[strArrSplit.length];
                for (int i2 = 0; i2 < strArrSplit.length; i2++) {
                    int[] iArr = xv9Var.f;
                    try {
                        i = Integer.parseInt(strArrSplit[i2].trim(), 16);
                    } catch (RuntimeException e) {
                        r55.q0("VobsubParser", "Parsing color failed", e);
                        i = 0;
                    }
                    iArr[i2] = i;
                }
            } else if (str2.startsWith("size: ")) {
                String[] strArrSplit2 = str2.substring(6).trim().split("x", -1);
                if (strArrSplit2.length != 2) {
                    r55.p0("VobsubParser", "Ignoring malformed IDX size line: '" + str2 + "'");
                } else {
                    try {
                        xv9Var.g = Integer.parseInt(strArrSplit2[0]);
                        xv9Var.h = Integer.parseInt(strArrSplit2[1]);
                        xv9Var.d = true;
                    } catch (RuntimeException e2) {
                        r55.q0("VobsubParser", "Parsing IDX failed", e2);
                    }
                }
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:40:0x00b9. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0282  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0288  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0268  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x026f  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x027c  */
    @Override // defpackage.jr8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void E(byte[] bArr, int i, int i2, ir8 ir8Var, ui1 ui1Var) {
        nq1 nq1Var;
        boolean z;
        long j;
        boolean z2;
        boolean z3;
        kq1 kq1Var;
        long j2;
        long j3;
        jd7 jd7VarN;
        Rect rect;
        i86 i86Var = this.X;
        i86Var.L(i + i2, bArr);
        i86Var.N(i);
        Inflater inflater = this.h0;
        if (inflater == null) {
            inflater = new Inflater();
            this.h0 = inflater;
        }
        i86 i86Var2 = this.Y;
        if (ao9.J(i86Var, i86Var2, inflater)) {
            i86Var.L(i86Var2.c, i86Var2.a);
        }
        xv9 xv9Var = this.Z;
        long j4 = -9223372036854775807L;
        xv9Var.b = -9223372036854775807L;
        xv9Var.c = -9223372036854775807L;
        boolean z4 = false;
        xv9Var.e = false;
        xv9Var.i = null;
        xv9Var.j = -1;
        xv9Var.k = -1;
        int iA = i86Var.a();
        if (iA < 2 || i86Var.H() != iA) {
            nq1Var = i0;
        } else {
            if (xv9Var.f == null) {
                r55.p0("VobsubParser", "Skipping SPU (no palette)");
            } else if (xv9Var.d) {
                int i3 = i86Var.b - 2;
                i86Var.N(i86Var.H() + i3);
                while (true) {
                    if (i86Var.a() < 4) {
                        j = j4;
                        z2 = z4;
                        z = z2;
                    } else {
                        int i4 = i86Var.b;
                        int iH = i86Var.H() * 10000;
                        int iH2 = i86Var.H() + i3;
                        z = (iH2 == i4 || iH2 >= i86Var.c) ? z4 : true;
                        int i5 = z ? iH2 : i86Var.c;
                        j = j4;
                        boolean z5 = true;
                        while (i86Var.b < i5 && z5) {
                            long j5 = iH;
                            int[] iArr = xv9Var.a;
                            boolean z6 = z4;
                            int iA2 = i86Var.A();
                            if (iA2 != 255) {
                                switch (iA2) {
                                    case 0:
                                        z3 = true;
                                        break;
                                    case 1:
                                        xv9Var.b = j5;
                                        z3 = true;
                                        break;
                                    case 2:
                                        xv9Var.c = j5;
                                        z3 = true;
                                        break;
                                    case 3:
                                        if (i86Var.a() >= 2) {
                                            int iA3 = i86Var.A();
                                            int iA4 = i86Var.A();
                                            iArr[3] = xv9.a(iA3 >> 4, xv9Var.f);
                                            iArr[2] = xv9.a(iA3 & 15, xv9Var.f);
                                            iArr[1] = xv9.a(iA4 >> 4, xv9Var.f);
                                            iArr[z6 ? 1 : 0] = xv9.a(iA4 & 15, xv9Var.f);
                                            xv9Var.e = true;
                                            z3 = true;
                                            break;
                                        } else {
                                            r55.p0("VobsubParser", "Incomplete color command");
                                            z3 = z6 ? 1 : 0;
                                            break;
                                        }
                                    case 4:
                                        if (i86Var.a() >= 2) {
                                            if (xv9Var.e) {
                                                int iA5 = i86Var.A();
                                                int iA6 = i86Var.A();
                                                iArr[3] = xv9.c(iArr[3], iA5 >> 4);
                                                iArr[2] = xv9.c(iArr[2], iA5 & 15);
                                                iArr[1] = xv9.c(iArr[1], iA6 >> 4);
                                                iArr[z6 ? 1 : 0] = xv9.c(iArr[z6 ? 1 : 0], iA6 & 15);
                                                z3 = true;
                                                break;
                                            } else {
                                                r55.p0("VobsubParser", "Ignoring alpha command before color command");
                                            }
                                        } else {
                                            r55.p0("VobsubParser", "Incomplete alpha command");
                                        }
                                        z3 = z6 ? 1 : 0;
                                        break;
                                    case 5:
                                        if (i86Var.a() >= 6) {
                                            int iA7 = i86Var.A();
                                            int iA8 = i86Var.A();
                                            int i6 = (iA7 << 4) | (iA8 >> 4);
                                            int iA9 = ((iA8 & 15) << 8) | i86Var.A();
                                            int iA10 = i86Var.A();
                                            int iA11 = i86Var.A();
                                            xv9Var.i = new Rect(i6, (iA10 << 4) | (iA11 >> 4), iA9 + 1, (((iA11 & 15) << 8) | i86Var.A()) + 1);
                                            z3 = true;
                                            break;
                                        } else {
                                            r55.p0("VobsubParser", "Incomplete area command");
                                            z3 = z6 ? 1 : 0;
                                            break;
                                        }
                                    case 6:
                                        if (i86Var.a() >= 4) {
                                            xv9Var.j = i86Var.H();
                                            xv9Var.k = i86Var.H();
                                            z3 = true;
                                            break;
                                        } else {
                                            r55.p0("VobsubParser", "Incomplete offsets command");
                                            z3 = z6 ? 1 : 0;
                                            break;
                                        }
                                    default:
                                        wl1.z("Unrecognized command: ", iA2, "VobsubParser");
                                        z3 = z6 ? 1 : 0;
                                        break;
                                }
                            } else {
                                z3 = z6 ? 1 : 0;
                            }
                            z4 = z6 ? 1 : 0;
                            z5 = z3;
                        }
                        z2 = z4;
                        if (z) {
                            i86Var.N(iH2);
                        }
                    }
                    if (z) {
                        j4 = j;
                        z4 = z2;
                    } else {
                        if (xv9Var.f != null || !xv9Var.d || !xv9Var.e || (rect = xv9Var.i) == null || xv9Var.j == -1 || xv9Var.k == -1 || rect.width() < 2 || xv9Var.i.height() < 2) {
                            kq1Var = null;
                        } else {
                            Rect rect2 = xv9Var.i;
                            int[] iArr2 = new int[rect2.height() * rect2.width()];
                            bv0 bv0Var = new bv0();
                            i86Var.N(xv9Var.j);
                            bv0Var.l(i86Var);
                            xv9Var.b(bv0Var, true, rect2, iArr2);
                            i86Var.N(xv9Var.k);
                            bv0Var.l(i86Var);
                            xv9Var.b(bv0Var, z2, rect2, iArr2);
                            kq1Var = new kq1(null, null, null, Bitmap.createBitmap(iArr2, rect2.width(), rect2.height(), Bitmap.Config.ARGB_8888), rect2.top / xv9Var.h, 0, 0, rect2.left / xv9Var.g, 0, Integer.MIN_VALUE, -3.4028235E38f, rect2.width() / xv9Var.g, rect2.height() / xv9Var.h, false, -16777216, Integer.MIN_VALUE, 0.0f, 0);
                        }
                        j2 = xv9Var.c;
                        if (j2 == j) {
                            long j6 = xv9Var.b;
                            if (j6 != j && j2 > j6) {
                                j2 -= j6;
                            }
                            j3 = j2;
                        } else {
                            j3 = j;
                        }
                        if (kq1Var == null) {
                            jd7VarN = fm3.n(kq1Var);
                        } else {
                            xt2 xt2Var = fm3.Y;
                            jd7VarN = jd7.i0;
                        }
                        nq1Var = new nq1(xv9Var.b, j3, jd7VarN);
                    }
                }
            } else {
                r55.p0("VobsubParser", "Skipping SPU (no plane)");
            }
            j = -9223372036854775807L;
            z2 = false;
            if (xv9Var.f != null) {
                kq1Var = null;
                j2 = xv9Var.c;
                if (j2 == j) {
                }
                if (kq1Var == null) {
                }
                nq1Var = new nq1(xv9Var.b, j3, jd7VarN);
            }
        }
        ui1Var.accept(nq1Var);
    }
}
