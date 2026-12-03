package defpackage;

import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class v93 {
    public final List a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;
    public final int g;
    public final int h;
    public final int i;
    public final int j;
    public final int k;
    public final float l;
    public final int m;
    public final String n;
    public final aj0 o;

    public v93(List list, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, float f, int i11, String str, aj0 aj0Var) {
        this.a = list;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = i4;
        this.f = i5;
        this.g = i6;
        this.h = i7;
        this.i = i8;
        this.j = i9;
        this.k = i10;
        this.l = f;
        this.m = i11;
        this.n = str;
        this.o = aj0Var;
    }

    public static v93 a(i86 i86Var, boolean z, aj0 aj0Var) {
        boolean z2;
        bz bzVarC0;
        int i;
        int i2 = 4;
        try {
            if (z) {
                i86Var.O(4);
            } else {
                i86Var.O(21);
            }
            int iA = i86Var.A() & 3;
            int iA2 = i86Var.A();
            int i3 = i86Var.b;
            int i4 = 0;
            int i5 = 0;
            int i6 = 0;
            while (true) {
                z2 = true;
                if (i5 >= iA2) {
                    break;
                }
                i86Var.O(1);
                int iH = i86Var.H();
                for (int i7 = 0; i7 < iH; i7++) {
                    int iH2 = i86Var.H();
                    i6 += iH2 + 4;
                    i86Var.O(iH2);
                }
                i5++;
            }
            i86Var.N(i3);
            byte[] bArr = new byte[i6];
            aj0 aj0Var2 = aj0Var;
            int i8 = -1;
            int i9 = -1;
            int i10 = -1;
            int i11 = -1;
            int i12 = -1;
            int i13 = -1;
            int i14 = -1;
            int i15 = -1;
            int i16 = -1;
            int i17 = -1;
            float f = 1.0f;
            String strA = null;
            int i18 = 0;
            int i19 = 0;
            while (i18 < iA2) {
                int iA3 = i86Var.A() & 63;
                int iH3 = i86Var.H();
                int i20 = i4;
                aj0 aj0VarE0 = aj0Var2;
                while (i20 < iH3) {
                    boolean z3 = z2;
                    int iH4 = i86Var.H();
                    int i21 = iA;
                    System.arraycopy(oz.u, i4, bArr, i19, i2);
                    int i22 = i19 + 4;
                    System.arraycopy(i86Var.a, i86Var.b, bArr, i22, iH4);
                    if (iA3 == 32 && i20 == 0) {
                        aj0VarE0 = oz.E0(bArr, i22, i22 + iH4);
                    } else {
                        if (iA3 == 33 && i20 == 0) {
                            fs5 fs5VarD0 = oz.D0(bArr, i22, i22 + iH4, aj0VarE0);
                            i8 = fs5VarD0.a + 1;
                            i9 = fs5VarD0.h;
                            int i23 = fs5VarD0.i;
                            i11 = fs5VarD0.d + 8;
                            i12 = fs5VarD0.e + 8;
                            int i24 = fs5VarD0.l;
                            i10 = i23;
                            int i25 = fs5VarD0.m;
                            int i26 = fs5VarD0.n;
                            float f2 = fs5VarD0.j;
                            int i27 = fs5VarD0.k;
                            cs5 cs5Var = fs5VarD0.b;
                            if (cs5Var != null) {
                                i = i27;
                                strA = a71.a(cs5Var.a, cs5Var.c, cs5Var.d, cs5Var.f, cs5Var.b, cs5Var.e);
                            } else {
                                i = i27;
                            }
                            i17 = i;
                            f = f2;
                            i15 = i26;
                            i14 = i25;
                            i13 = i24;
                        } else if (iA3 == 39 && i20 == 0 && (bzVarC0 = oz.C0(bArr, i22, i22 + iH4)) != null && aj0VarE0 != null) {
                            i4 = 0;
                            i16 = bzVarC0.a == ((bs5) ((fm3) aj0VarE0.X).get(0)).b ? 4 : 5;
                        }
                        i4 = 0;
                    }
                    i19 = i22 + iH4;
                    i86Var.O(iH4);
                    i20++;
                    z2 = z3;
                    iA = i21;
                    i2 = 4;
                }
                i18++;
                aj0Var2 = aj0VarE0;
                i2 = 4;
            }
            return new v93(i6 == 0 ? Collections.EMPTY_LIST : Collections.singletonList(bArr), iA + 1, i8, i9, i10, i11, i12, i13, i14, i15, i16, f, i17, strA, aj0Var2);
        } catch (ArrayIndexOutOfBoundsException e) {
            throw m86.a(e, "Error parsing".concat(z ? "L-HEVC config" : "HEVC config"));
        }
    }
}
