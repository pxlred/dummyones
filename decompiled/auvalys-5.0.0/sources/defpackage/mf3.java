package defpackage;

import java.io.EOFException;
import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class mf3 {
    public final tf0 a;
    public boolean c;
    public int g;
    public int h;
    public int b = Integer.MAX_VALUE;
    public int d = 4096;
    public h93[] e = new h93[8];
    public int f = 7;

    public mf3(tf0 tf0Var) {
        this.a = tf0Var;
    }

    public final void a(int i) {
        int i2;
        if (i > 0) {
            int length = this.e.length - 1;
            int i3 = 0;
            while (true) {
                i2 = this.f;
                if (length < i2 || i <= 0) {
                    break;
                }
                h93 h93Var = this.e[length];
                h93Var.getClass();
                i -= h93Var.c;
                int i4 = this.h;
                h93 h93Var2 = this.e[length];
                h93Var2.getClass();
                this.h = i4 - h93Var2.c;
                this.g--;
                i3++;
                length--;
            }
            h93[] h93VarArr = this.e;
            int i5 = i2 + 1;
            System.arraycopy(h93VarArr, i5, h93VarArr, i5 + i3, this.g);
            h93[] h93VarArr2 = this.e;
            int i6 = this.f + 1;
            Arrays.fill(h93VarArr2, i6, i6 + i3, (Object) null);
            this.f += i3;
        }
    }

    public final void b(h93 h93Var) {
        int i = h93Var.c;
        int i2 = this.d;
        if (i > i2) {
            h93[] h93VarArr = this.e;
            rt.F0(0, h93VarArr.length, null, h93VarArr);
            this.f = this.e.length - 1;
            this.g = 0;
            this.h = 0;
            return;
        }
        a((this.h + i) - i2);
        int i3 = this.g + 1;
        h93[] h93VarArr2 = this.e;
        if (i3 > h93VarArr2.length) {
            h93[] h93VarArr3 = new h93[h93VarArr2.length * 2];
            System.arraycopy(h93VarArr2, 0, h93VarArr3, h93VarArr2.length, h93VarArr2.length);
            this.f = this.e.length - 1;
            this.e = h93VarArr3;
            h93VarArr2 = h93VarArr3;
        }
        int i4 = this.f;
        this.f = i4 - 1;
        h93VarArr2[i4] = h93Var;
        this.g++;
        this.h += i;
    }

    public final void c(ci0 ci0Var) throws EOFException {
        ci0Var.getClass();
        int[] iArr = ch3.a;
        int iD = ci0Var.d();
        long j = 0;
        long j2 = 0;
        for (int i = 0; i < iD; i++) {
            byte bI = ci0Var.i(i);
            byte[] bArr = zn9.a;
            j2 += ch3.b[bI & 255];
        }
        int i2 = (int) ((j2 + 7) >> 3);
        int iD2 = ci0Var.d();
        tf0 tf0Var = this.a;
        if (i2 >= iD2) {
            e(ci0Var.d(), 127, 0);
            tf0Var.h0(ci0Var);
            return;
        }
        tf0 tf0Var2 = new tf0();
        int[] iArr2 = ch3.a;
        int iD3 = ci0Var.d();
        int i3 = 0;
        for (int i4 = 0; i4 < iD3; i4++) {
            byte bI2 = ci0Var.i(i4);
            byte[] bArr2 = zn9.a;
            int i5 = bI2 & 255;
            int i6 = ch3.a[i5];
            byte b = ch3.b[i5];
            j = (j << b) | i6;
            i3 += b;
            while (i3 >= 8) {
                i3 -= 8;
                tf0Var2.n0((int) (j >> i3));
            }
        }
        if (i3 > 0) {
            tf0Var2.n0((int) ((j << (8 - i3)) | (255 >>> i3)));
        }
        ci0 ci0VarM = tf0Var2.m(tf0Var2.Y);
        e(ci0VarM.d(), 127, 128);
        tf0Var.h0(ci0VarM);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0069  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d(ArrayList arrayList) throws EOFException {
        int length;
        int length2;
        if (this.c) {
            int i = this.b;
            if (i < this.d) {
                e(i, 31, 32);
            }
            this.c = false;
            this.b = Integer.MAX_VALUE;
            e(this.d, 31, 32);
        }
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            h93 h93Var = (h93) arrayList.get(i2);
            ci0 ci0VarP = h93Var.a.p();
            ci0 ci0Var = h93Var.b;
            Integer num = (Integer) nf3.b.get(ci0VarP);
            if (num != null) {
                int iIntValue = num.intValue();
                length2 = iIntValue + 1;
                if (2 > length2 || length2 >= 8) {
                    length = length2;
                    length2 = -1;
                } else {
                    h93[] h93VarArr = nf3.a;
                    if (tt3.o0(h93VarArr[iIntValue].b, ci0Var)) {
                        length = length2;
                    } else if (tt3.o0(h93VarArr[length2].b, ci0Var)) {
                        length2 = iIntValue + 2;
                        length = length2;
                    }
                }
            } else {
                length = -1;
                length2 = -1;
            }
            if (length2 == -1) {
                int i3 = this.f + 1;
                int length3 = this.e.length;
                while (true) {
                    if (i3 >= length3) {
                        break;
                    }
                    h93 h93Var2 = this.e[i3];
                    h93Var2.getClass();
                    if (tt3.o0(h93Var2.a, ci0VarP)) {
                        h93 h93Var3 = this.e[i3];
                        h93Var3.getClass();
                        if (tt3.o0(h93Var3.b, ci0Var)) {
                            length2 = nf3.a.length + (i3 - this.f);
                            break;
                        } else if (length == -1) {
                            length = (i3 - this.f) + nf3.a.length;
                        }
                    }
                    i3++;
                }
            }
            if (length2 != -1) {
                e(length2, 127, 128);
            } else if (length == -1) {
                this.a.n0(64);
                c(ci0VarP);
                c(ci0Var);
                b(h93Var);
            } else {
                ci0 ci0Var2 = h93.d;
                ci0VarP.getClass();
                ci0Var2.getClass();
                if (!ci0VarP.m(0, ci0Var2, ci0Var2.d()) || tt3.o0(h93.i, ci0VarP)) {
                    e(length, 63, 64);
                    c(ci0Var);
                    b(h93Var);
                } else {
                    e(length, 15, 0);
                    c(ci0Var);
                }
            }
        }
    }

    public final void e(int i, int i2, int i3) {
        tf0 tf0Var = this.a;
        if (i < i2) {
            tf0Var.n0(i | i3);
            return;
        }
        tf0Var.n0(i3 | i2);
        int i4 = i - i2;
        while (i4 >= 128) {
            tf0Var.n0(128 | (i4 & 127));
            i4 >>>= 7;
        }
        tf0Var.n0(i4);
    }
}
