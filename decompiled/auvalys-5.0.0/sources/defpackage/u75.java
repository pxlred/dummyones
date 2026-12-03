package defpackage;

import java.util.ArrayList;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class u75 {
    public final int[] A;
    public final byte[] B;
    public final byte[] C;
    public final byte[] D;
    public int F;
    public boolean G;
    public final int a;
    public final int b;
    public final byte[] c;
    public final gk5 d;
    public final int e;
    public int g;
    public int h;
    public int i;
    public final byte[] j;
    public int k;
    public int l;
    public byte[] p;
    public byte[] q;
    public byte[] r;
    public byte[] s;
    public final float[] t;
    public final float[] u;
    public boolean v;
    public final byte[] w;
    public final byte[] x;
    public final int[] y;
    public final int[] z;
    public final ArrayList f = new ArrayList();
    public final et m = new et();
    public int n = -1;
    public int o = -1;
    public final int[] E = new int[5];

    public u75(int i, int i2, byte[] bArr, gk5 gk5Var) {
        this.a = i;
        this.b = i2;
        this.c = bArr;
        this.d = gk5Var;
        int i3 = i * i2;
        this.e = i3;
        this.j = new byte[i3];
        this.p = new byte[i3];
        this.q = new byte[i3];
        this.r = new byte[i3];
        this.s = new byte[i3];
        this.t = new float[i3];
        this.u = new float[i3];
        this.w = new byte[i3];
        this.x = new byte[i3];
        this.y = new int[i3];
        this.z = new int[i3];
        this.A = new int[i3];
        this.B = new byte[i3];
        this.C = new byte[i3];
        this.D = new byte[i3];
    }

    public final void a(int i, byte[] bArr) {
        if (this.G) {
            qi0.p("finished");
            return;
        }
        if (bArr.length != this.e) {
            qi0.n("wrong size");
            return;
        }
        ArrayList arrayList = this.f;
        if (!arrayList.isEmpty() && i <= ((s75) i81.R0(arrayList)).a) {
            qi0.n("frames must come in order");
            return;
        }
        arrayList.add(new s75(i, bArr));
        this.h++;
        while (true) {
            int i2 = this.i;
            if (i2 + 8 >= this.h) {
                return;
            }
            this.i = i2 + 1;
            e(i2);
        }
    }

    public final void b(int i, byte[] bArr) {
        for (int i2 = 0; i2 < this.e; i2++) {
            if ((bArr[i2] & 255) >= 128) {
                byte[] bArr2 = this.j;
                bArr2[i2] = (byte) (bArr2[i2] + i);
            }
        }
    }

    public final s75 c(int i) {
        Object obj = this.f.get(i - this.g);
        obj.getClass();
        return (s75) obj;
    }

    public final void d(int i, byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, float f) {
        et etVar;
        byte[] bArr5;
        byte[] bArr6;
        byte[] bArr7;
        int i2;
        int i3;
        int[] iArr;
        float fA;
        byte[] bArr8 = r75.a;
        byte[] bArr9 = this.w;
        r75.d(bArr, bArr3, f, bArr9);
        byte[] bArr10 = this.x;
        r75.d(bArr2, bArr4, f, bArr10);
        while (true) {
            etVar = this.m;
            if (etVar.isEmpty() || ((t75) etVar.first()).a >= i) {
                break;
            } else {
                etVar.removeFirst();
            }
        }
        t75 t75Var = (t75) etVar.f();
        t75 t75Var2 = null;
        if (t75Var != null) {
            if (t75Var.a != i) {
                t75Var = null;
            }
            if (t75Var != null) {
                etVar.removeFirst();
                t75Var2 = t75Var;
            }
        }
        int[] iArr2 = this.A;
        int i4 = this.b;
        int i5 = this.a;
        int[] iArr3 = this.y;
        int i6 = this.e;
        if (t75Var2 != null) {
            for (int i7 = 0; i7 < i6; i7++) {
                iArr3[i7] = (t75Var2.b[i7] & 255) << 4;
            }
            byte[] bArr11 = r75.a;
            r75.a(i5, i4, 1, iArr3, iArr2);
        }
        int iM0 = k75.m0(191.25f);
        int iM02 = k75.m0(127.5f);
        boolean z = this.v;
        float[] fArr = this.u;
        float[] fArr2 = this.t;
        if (!z) {
            this.v = true;
            byte[] bArr12 = this.c;
            if (bArr12 == null) {
                bArr12 = bArr9;
            }
            int i8 = 0;
            while (i8 < i6) {
                byte[] bArr13 = bArr9;
                float f2 = bArr12[i8] & 255;
                float f3 = bArr13[i8] & 255;
                int i9 = bArr10[i8] & 255;
                fArr2[i8] = ((i9 < iM0 || f3 <= f2) && (i9 > iM02 || f3 >= f2)) ? f2 : f3;
                fArr[i8] = t75Var2 != null ? iArr3[i8] / 16.0f : 0.0f;
                i8++;
                bArr9 = bArr13;
            }
        }
        byte[] bArr14 = bArr9;
        int[] iArr4 = this.z;
        if (t75Var2 != null) {
            for (int i10 = 0; i10 < i6; i10++) {
                iArr4[i10] = Math.abs(iArr3[i10] - k75.m0(fArr[i10] * 16.0f));
            }
            byte[] bArr15 = r75.a;
            r75.a(i5, i4, 2, iArr4, iArr2);
        }
        int i11 = 0;
        while (true) {
            bArr5 = this.B;
            if (i11 >= i6) {
                break;
            }
            if (t75Var2 == null) {
                iArr = iArr4;
                fA = 1.0f;
            } else {
                iArr = iArr4;
                fA = v62.A(((iArr4[i11] / 16.0f) - 4.0f) / 10.0f, 0.0f, 1.0f);
            }
            float f4 = fArr2[i11];
            int i12 = i11;
            float f5 = bArr14[i11] & 255;
            int i13 = bArr10[i12] & 255;
            float fB = wl1.b(((i13 < iM0 || f5 <= f4) && (i13 > iM02 || f5 >= f4)) ? f4 : f5, f4, (1.0f - fA) * 0.3f, wl1.b(f5, f4, fA, f4));
            fArr2[i12] = fB;
            if (t75Var2 != null && fA > 0.0f) {
                float f6 = fArr[i12];
                fArr[i12] = (((iArr3[i12] / 16.0f) - f6) * fA) + f6;
            }
            bArr5[i12] = (byte) v62.B(k75.m0(fB), 0, 255);
            i11 = i12 + 1;
            iArr4 = iArr;
        }
        byte[] bArr16 = r75.a;
        int i14 = 0;
        while (true) {
            bArr6 = this.C;
            if (i14 >= i4) {
                break;
            }
            int i15 = 0;
            int iMax = Math.max(0, i14 - 1);
            int i16 = i14 + 1;
            int iMin = Math.min(i4 - 1, i16);
            int i17 = 0;
            while (i17 < i5) {
                int iMax2 = Math.max(i15, i17 - 1);
                int i18 = i17 + 1;
                int iMin2 = Math.min(i5 - 1, i18);
                if (iMax <= iMin) {
                    int i19 = iMax;
                    i3 = 255;
                    while (true) {
                        int i20 = i19 * i5;
                        if (iMax2 <= iMin2) {
                            int i21 = iMax2;
                            while (true) {
                                bArr7 = bArr6;
                                i2 = iMax;
                                int i22 = bArr5[i20 + i21] & 255;
                                if (i22 < i3) {
                                    i3 = i22;
                                }
                                if (i21 == iMin2) {
                                    break;
                                }
                                i21++;
                                iMax = i2;
                                bArr6 = bArr7;
                            }
                        } else {
                            bArr7 = bArr6;
                            i2 = iMax;
                        }
                        if (i19 != iMin) {
                            i19++;
                            iMax = i2;
                            bArr6 = bArr7;
                        }
                    }
                } else {
                    bArr7 = bArr6;
                    i2 = iMax;
                    i3 = 255;
                }
                bArr7[(i14 * i5) + i17] = (byte) i3;
                iMax = i2;
                i17 = i18;
                bArr6 = bArr7;
                i15 = 0;
            }
            i14 = i16;
        }
        byte[] bArr17 = r75.a;
        byte[] bArr18 = this.D;
        int length = bArr18.length;
        for (int i23 = 0; i23 < length; i23++) {
            bArr18[i23] = r75.a[bArr6[i23] & 255];
        }
        this.d.l(Integer.valueOf(i), bArr18);
        this.F = i + 1;
    }

    public final void e(int i) {
        int i2;
        int i3;
        int[] iArr;
        int iMax = Math.max(0, i - 8);
        int iMin = Math.min(this.h, i + 9);
        while (true) {
            int i4 = this.l;
            if (i4 >= iMin) {
                break;
            }
            this.l = i4 + 1;
            b(1, c(i4).b);
        }
        while (true) {
            i2 = this.k;
            if (i2 >= iMax) {
                break;
            }
            this.k = i2 + 1;
            b(-1, c(i2).b);
        }
        int i5 = this.l - i2;
        int i6 = 0;
        while (true) {
            i3 = this.e;
            if (i6 >= i3) {
                break;
            }
            this.s[i6] = (byte) (((i5 / 2) + ((this.j[i6] & 255) * 255)) / i5);
            i6++;
        }
        byte[][] bArr = new byte[5][];
        for (int i7 = 0; i7 < 5; i7++) {
            bArr[i7] = c(v62.B((i - 2) + i7, this.g, this.h - 1)).b;
        }
        for (int i8 = 0; i8 < i3; i8++) {
            byte b = bArr[0][i8];
            int i9 = 1;
            while (true) {
                if (i9 >= 5) {
                    this.r[i8] = b;
                    break;
                }
                if (bArr[i9][i8] != b) {
                    int i10 = 0;
                    while (true) {
                        iArr = this.E;
                        if (i10 >= 5) {
                            break;
                        }
                        int i11 = bArr[i10][i8] & 255;
                        int i12 = i10;
                        while (i12 > 0) {
                            int i13 = iArr[i12 - 1];
                            if (i13 > i11) {
                                iArr[i12] = i13;
                                i12--;
                            }
                        }
                        iArr[i12] = i11;
                        i10++;
                    }
                    this.r[i8] = (byte) iArr[2];
                } else {
                    i9++;
                }
            }
        }
        int i14 = c(i).a;
        int i15 = this.o;
        if (i15 >= 0) {
            float f = i14 - i15;
            while (true) {
                int i16 = this.F;
                if (i16 >= i14) {
                    break;
                } else {
                    d(i16, this.p, this.q, this.r, this.s, (i16 - this.o) / f);
                }
            }
        } else {
            while (true) {
                int i17 = this.F;
                if (i17 >= i14) {
                    break;
                }
                byte[] bArr2 = this.r;
                byte[] bArr3 = this.s;
                d(i17, bArr2, bArr3, bArr2, bArr3, 0.0f);
            }
        }
        this.o = i14;
        byte[] bArr4 = this.r;
        this.r = this.p;
        this.p = bArr4;
        byte[] bArr5 = this.s;
        this.s = this.q;
        this.q = bArr5;
        while (true) {
            int i18 = this.g;
            if (i18 >= this.k || i18 >= i - 1) {
                return;
            }
            this.f.remove(0);
            this.g++;
        }
    }
}
