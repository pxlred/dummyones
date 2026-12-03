package defpackage;

import java.nio.ByteOrder;
import java.util.Collections;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class vq2 {
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;
    public final int g;
    public final int h;
    public final int i;
    public final long j;
    public final xd5 k;
    public final li5 l;

    public vq2(int i, byte[] bArr) {
        bv0 bv0Var = new bv0(bArr.length, bArr);
        bv0Var.m(i * 8);
        this.a = bv0Var.g(16);
        this.b = bv0Var.g(16);
        this.c = bv0Var.g(24);
        this.d = bv0Var.g(24);
        int iG = bv0Var.g(20);
        this.e = iG;
        this.f = d(iG);
        this.g = bv0Var.g(3) + 1;
        int iG2 = bv0Var.g(5) + 1;
        this.h = iG2;
        this.i = a(iG2);
        this.j = bv0Var.i(36);
        this.k = null;
        this.l = null;
    }

    public static int a(int i) {
        if (i == 8) {
            return 1;
        }
        if (i == 12) {
            return 2;
        }
        if (i == 16) {
            return 4;
        }
        if (i == 20) {
            return 5;
        }
        if (i != 24) {
            return i != 32 ? -1 : 7;
        }
        return 6;
    }

    public static int d(int i) {
        switch (i) {
            case 8000:
                return 4;
            case 16000:
                return 5;
            case 22050:
                return 6;
            case 24000:
                return 7;
            case 32000:
                return 8;
            case 44100:
                return 9;
            case 48000:
                return 10;
            case 88200:
                return 1;
            case 96000:
                return 11;
            case 176400:
                return 2;
            case 192000:
                return 3;
            default:
                return -1;
        }
    }

    public final long b() {
        long j = this.j;
        if (j == 0) {
            return -9223372036854775807L;
        }
        return (j * 1000000) / this.e;
    }

    public final jx2 c(byte[] bArr, li5 li5Var) {
        bArr[4] = -128;
        int i = this.d;
        if (i <= 0) {
            i = -1;
        }
        li5 li5Var2 = this.l;
        if (li5Var2 != null) {
            li5Var = li5Var2.b(li5Var);
        }
        ix2 ix2Var = new ix2();
        ix2Var.n = tj5.k("audio/flac");
        ix2Var.o = i;
        ix2Var.F = this.g;
        ix2Var.G = this.e;
        String str = ao9.a;
        ix2Var.H = ao9.x(this.h, ByteOrder.LITTLE_ENDIAN);
        ix2Var.q = Collections.singletonList(bArr);
        ix2Var.k = li5Var;
        return new jx2(ix2Var);
    }

    public vq2(int i, int i2, int i3, int i4, int i5, int i6, int i7, long j, xd5 xd5Var, li5 li5Var) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
        this.e = i5;
        this.f = d(i5);
        this.g = i6;
        this.h = i7;
        this.i = a(i7);
        this.j = j;
        this.k = xd5Var;
        this.l = li5Var;
    }
}
