package defpackage;

import java.io.Serializable;
import java.nio.ByteBuffer;
import java.nio.ShortBuffer;
import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class wt1 implements pd8 {
    public int a;
    public int b;
    public int c;
    public final Serializable d;
    public Serializable e;
    public Object f;
    public Serializable g;
    public Object h;

    /* JADX WARN: Type inference failed for: r1v0, types: [java.io.Serializable, short[]] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.io.Serializable, short[]] */
    /* JADX WARN: Type inference failed for: r3v4, types: [java.io.Serializable, short[]] */
    public wt1(qd8 qd8Var) {
        this.h = qd8Var;
        int i = qd8Var.h;
        this.d = new short[i];
        int i2 = i * qd8Var.b;
        this.e = new short[i2];
        this.f = new short[i2];
        this.g = new short[i2];
    }

    @Override // defpackage.pd8
    public Object a() {
        return (short[]) this.e;
    }

    @Override // defpackage.pd8
    public void b(int i, ByteBuffer byteBuffer) {
        ShortBuffer shortBufferAsShortBuffer = byteBuffer.asShortBuffer();
        short[] sArr = (short[]) this.e;
        qd8 qd8Var = (qd8) this.h;
        shortBufferAsShortBuffer.get(sArr, qd8Var.j * qd8Var.b, i / 2);
        byteBuffer.position(byteBuffer.position() + i);
    }

    @Override // defpackage.pd8
    public void c(int i, ByteBuffer byteBuffer) {
        ShortBuffer shortBufferAsShortBuffer = byteBuffer.asShortBuffer();
        short[] sArr = (short[]) this.f;
        int i2 = ((qd8) this.h).b;
        shortBufferAsShortBuffer.put(sArr, 0, i * i2);
        byteBuffer.position((i * 2 * i2) + byteBuffer.position());
    }

    @Override // defpackage.pd8
    public void d(int i, int i2) {
        for (int i3 = 0; i3 < ((qd8) this.h).b * i2; i3++) {
            ((short[]) this.e)[i + i3] = 0;
        }
    }

    @Override // defpackage.pd8
    public Object e() {
        return (short[]) this.f;
    }

    @Override // defpackage.pd8
    public void f(int i, int i2) {
        short[] sArr = (short[]) this.e;
        qd8 qd8Var = (qd8) this.h;
        int i3 = qd8Var.h / i2;
        int i4 = qd8Var.b;
        int i5 = i2 * i4;
        int i6 = i * i4;
        for (int i7 = 0; i7 < i3; i7++) {
            int i8 = 0;
            for (int i9 = 0; i9 < i5; i9++) {
                i8 += sArr[fo0.e(i7, i5, i6, i9)];
            }
            ((short[]) this.d)[i7] = (short) (i8 / i5);
        }
    }

    @Override // defpackage.pd8
    public void flush() {
        this.c = 0;
        this.a = 0;
        this.b = 0;
    }

    @Override // defpackage.pd8
    public int g(int i, int i2, int i3) {
        return s((short[]) this.e, i, i2, i3);
    }

    @Override // defpackage.pd8
    public void h() {
        this.c = this.a;
    }

    @Override // defpackage.pd8
    public void i(long j, long j2, int i) {
        int i2 = 0;
        while (true) {
            qd8 qd8Var = (qd8) this.h;
            int i3 = qd8Var.b;
            if (i2 >= i3) {
                return;
            }
            short[] sArr = (short[]) this.f;
            int i4 = (qd8Var.k * i3) + i2;
            short[] sArr2 = (short[]) this.g;
            int i5 = (i * i3) + i2;
            short s = sArr2[i5];
            short s2 = sArr2[i5 + i3];
            long j3 = qd8Var.n * j;
            long j4 = (r1 + 1) * j2;
            long j5 = j4 - j3;
            long j6 = j4 - (qd8Var.m * j2);
            sArr[i4] = (short) ((((j6 - j5) * s2) + (s * j5)) / j6);
            i2++;
        }
    }

    @Override // defpackage.pd8
    public void j(int i) {
        this.f = r((short[]) this.f, ((qd8) this.h).k, i);
    }

    @Override // defpackage.pd8
    public boolean k() {
        int i = this.a;
        return i != 0 && ((qd8) this.h).p != 0 && this.b <= i * 3 && i * 2 > this.c * 3;
    }

    @Override // defpackage.pd8
    public Object l() {
        return (short[]) this.g;
    }

    @Override // defpackage.pd8
    public void m(int i, int i2, int i3, int i4, int i5) {
        short[] sArr = (short[]) this.f;
        short[] sArr2 = (short[]) this.e;
        for (int i6 = 0; i6 < i2; i6++) {
            int i7 = (i3 * i2) + i6;
            int i8 = (i5 * i2) + i6;
            int i9 = (i4 * i2) + i6;
            for (int i10 = 0; i10 < i; i10++) {
                sArr[i7] = (short) (((sArr2[i8] * i10) + ((i - i10) * sArr2[i9])) / i);
                i7 += i2;
                i9 += i2;
                i8 += i2;
            }
        }
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [java.io.Serializable, short[]] */
    @Override // defpackage.pd8
    public void n(int i) {
        this.g = r((short[]) this.g, ((qd8) this.h).l, i);
    }

    @Override // defpackage.pd8
    public int o() {
        return 2;
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [java.io.Serializable, short[]] */
    @Override // defpackage.pd8
    public void p(int i) {
        this.e = r((short[]) this.e, ((qd8) this.h).j, i);
    }

    @Override // defpackage.pd8
    public int q(int i, int i2) {
        return s((short[]) this.d, 0, i, i2);
    }

    public short[] r(short[] sArr, int i, int i2) {
        int length = sArr.length;
        int i3 = ((qd8) this.h).b;
        int i4 = length / i3;
        return i + i2 <= i4 ? sArr : Arrays.copyOf(sArr, (((i4 * 3) / 2) + i2) * i3);
    }

    public int s(short[] sArr, int i, int i2, int i3) {
        int i4 = i * ((qd8) this.h).b;
        int i5 = 255;
        int i6 = 1;
        int i7 = 0;
        int i8 = 0;
        while (i2 <= i3) {
            int iAbs = 0;
            for (int i9 = 0; i9 < i2; i9++) {
                iAbs += Math.abs(sArr[i4 + i9] - sArr[(i4 + i2) + i9]);
            }
            if (iAbs * i7 < i6 * i2) {
                i7 = i2;
                i6 = iAbs;
            }
            if (iAbs * i5 > i8 * i2) {
                i5 = i2;
                i8 = iAbs;
            }
            i2++;
        }
        this.a = i6 / i7;
        this.b = i8 / i5;
        return i7;
    }

    public wt1(byte[] bArr, String str, ArrayList arrayList, String str2, int i, int i2, int i3) {
        this.d = str;
        this.f = arrayList;
        this.e = str2;
        this.a = i2;
        this.b = i;
        this.c = i3;
    }
}
