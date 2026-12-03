package defpackage;

import java.io.EOFException;
import java.io.IOException;
import java.util.ArrayList;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class kt1 {
    public int a;
    public int b;
    public int c;
    public int d;
    public final Object e;
    public final Object f;
    public Object g;

    public kt1(int i) {
        double dSin;
        int i2 = i * 6;
        this.a = i;
        boolean z = true;
        if (i < 1) {
            qi0.n("Failed requirement.");
            throw null;
        }
        int i3 = (i * 12) + 1;
        this.b = i3;
        double d = 0.45d / i;
        double[] dArr = new double[i3];
        double d2 = 0.0d;
        int i4 = 0;
        while (i4 < i3) {
            double d3 = i4 - i2;
            double d4 = 2.0d * d * d3;
            if (Math.abs(d4) < 1.0E-12d) {
                dSin = 1.0d;
            } else {
                double d5 = d4 * 3.141592653589793d;
                dSin = Math.sin(d5) / d5;
            }
            boolean z2 = z;
            double d6 = i2 + 1;
            double dCos = ((Math.cos((d3 * 6.283185307179586d) / d6) * 0.08d) + (Math.cos((3.141592653589793d * d3) / d6) * 0.5d) + 0.42d) * dSin;
            dArr[i4] = dCos;
            d2 += dCos;
            i4++;
            z = z2;
            i3 = i3;
        }
        int i5 = this.b;
        float[] fArr = new float[i5];
        for (int i6 = 0; i6 < i5; i6++) {
            fArr[i6] = (float) (dArr[i6] / d2);
        }
        this.e = fArr;
        int i7 = this.b + 8192;
        this.f = new float[i7];
        this.g = new float[(i7 / this.a) + 1];
        this.c = i2;
    }

    public int a(int i) {
        int i2;
        int i3 = 0;
        if (i > 0) {
            int length = ((h93[]) this.g).length;
            while (true) {
                length--;
                i2 = this.b;
                if (length < i2 || i <= 0) {
                    break;
                }
                h93 h93Var = ((h93[]) this.g)[length];
                h93Var.getClass();
                int i4 = h93Var.c;
                i -= i4;
                this.d -= i4;
                this.c--;
                i3++;
            }
            h93[] h93VarArr = (h93[]) this.g;
            int i5 = i2 + 1;
            System.arraycopy(h93VarArr, i5, h93VarArr, i5 + i3, this.c);
            this.b += i3;
        }
        return i3;
    }

    public ci0 b(int i) throws IOException {
        if (i >= 0) {
            h93[] h93VarArr = nf3.a;
            if (i <= h93VarArr.length - 1) {
                return h93VarArr[i].a;
            }
        }
        int length = this.b + 1 + (i - nf3.a.length);
        if (length >= 0) {
            h93[] h93VarArr2 = (h93[]) this.g;
            if (length < h93VarArr2.length) {
                h93 h93Var = h93VarArr2[length];
                h93Var.getClass();
                return h93Var.a;
            }
        }
        throw new IOException("Header index too large " + (i + 1));
    }

    public void c(h93 h93Var) {
        ((ArrayList) this.e).add(h93Var);
        int i = h93Var.c;
        int i2 = this.a;
        if (i > i2) {
            h93[] h93VarArr = (h93[]) this.g;
            rt.F0(0, h93VarArr.length, null, h93VarArr);
            this.b = ((h93[]) this.g).length - 1;
            this.c = 0;
            this.d = 0;
            return;
        }
        a((this.d + i) - i2);
        int i3 = this.c + 1;
        h93[] h93VarArr2 = (h93[]) this.g;
        if (i3 > h93VarArr2.length) {
            h93[] h93VarArr3 = new h93[h93VarArr2.length * 2];
            System.arraycopy(h93VarArr2, 0, h93VarArr3, h93VarArr2.length, h93VarArr2.length);
            this.b = ((h93[]) this.g).length - 1;
            this.g = h93VarArr3;
            h93VarArr2 = h93VarArr3;
        }
        int i4 = this.b;
        this.b = i4 - 1;
        h93VarArr2[i4] = h93Var;
        this.c++;
        this.d += i;
    }

    public void d(float[] fArr, int i, v13 v13Var) {
        float[] fArr2 = (float[]) this.g;
        float[] fArr3 = (float[]) this.f;
        fArr.getClass();
        int i2 = this.a;
        boolean z = true;
        if (i2 == 1) {
            v13Var.l(fArr, Integer.valueOf(i));
            return;
        }
        int i3 = 0;
        while (i3 < i) {
            int iMin = Math.min(i - i3, fArr3.length - this.c);
            System.arraycopy(fArr, i3, fArr3, this.c, iMin);
            this.c += iMin;
            i3 += iMin;
            int i4 = 0;
            while (true) {
                int i5 = this.d;
                int i6 = this.b;
                if (i5 + i6 > this.c) {
                    break;
                }
                float f = 0.0f;
                int i7 = 0;
                while (i7 < i6) {
                    f += fArr3[i5] * ((float[]) this.e)[i7];
                    i5++;
                    i7++;
                    z = z;
                }
                fArr2[i4] = f;
                this.d += i2;
                i4++;
                z = z;
            }
            boolean z2 = z;
            if (i4 > 0) {
                v13Var.l(fArr2, Integer.valueOf(i4));
            }
            int i8 = this.c;
            int i9 = this.d;
            int i10 = i8 - i9;
            System.arraycopy(fArr3, i9, fArr3, 0, i10);
            this.c = i10;
            this.d = 0;
            z = z2;
        }
    }

    public ci0 e() throws EOFException {
        a77 a77Var = (a77) this.f;
        byte b = a77Var.readByte();
        byte[] bArr = zn9.a;
        int i = b & 255;
        int i2 = 0;
        boolean z = (b & 128) == 128;
        long jF = f(i, 127);
        if (!z) {
            return a77Var.m(jF);
        }
        tf0 tf0Var = new tf0();
        my5 my5Var = ch3.c;
        my5 my5Var2 = my5Var;
        int i3 = 0;
        for (long j = 0; j < jF; j++) {
            byte b2 = a77Var.readByte();
            byte[] bArr2 = zn9.a;
            i2 = (i2 << 8) | (b2 & 255);
            i3 += 8;
            while (i3 >= 8) {
                my5[] my5VarArr = (my5[]) my5Var2.h0;
                my5VarArr.getClass();
                my5Var2 = my5VarArr[(i2 >>> (i3 - 8)) & 255];
                my5Var2.getClass();
                if (((my5[]) my5Var2.h0) == null) {
                    tf0Var.n0(my5Var2.Y);
                    i3 -= my5Var2.Z;
                    my5Var2 = my5Var;
                } else {
                    i3 -= 8;
                }
            }
        }
        while (i3 > 0) {
            my5[] my5VarArr2 = (my5[]) my5Var2.h0;
            my5VarArr2.getClass();
            my5 my5Var3 = my5VarArr2[(i2 << (8 - i3)) & 255];
            my5Var3.getClass();
            int i4 = my5Var3.Z;
            if (((my5[]) my5Var3.h0) != null || i4 > i3) {
                break;
            }
            tf0Var.n0(my5Var3.Y);
            i3 -= i4;
            my5Var2 = my5Var;
        }
        return tf0Var.m(tf0Var.Y);
    }

    public int f(int i, int i2) throws EOFException {
        int i3 = i & i2;
        if (i3 < i2) {
            return i3;
        }
        int i4 = 0;
        while (true) {
            byte b = ((a77) this.f).readByte();
            byte[] bArr = zn9.a;
            int i5 = b & 255;
            if ((b & 128) == 0) {
                return i2 + (i5 << i4);
            }
            i2 += (b & 127) << i4;
            i4 += 7;
        }
    }

    public kt1(hg3 hg3Var) {
        this.a = 4096;
        this.e = new ArrayList();
        this.f = new a77(hg3Var);
        this.g = new h93[8];
        this.b = 7;
    }
}
