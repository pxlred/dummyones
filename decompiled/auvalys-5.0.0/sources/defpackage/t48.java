package defpackage;

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class t48 extends s90 {
    public final float i;
    public final short j;
    public final byte k;
    public final int l;
    public final int m;
    public int n;
    public boolean o;
    public boolean p;
    public long q;
    public int r;
    public byte[] s;
    public int t;
    public int u;
    public byte[] v;

    /* JADX WARN: Multi-variable type inference failed */
    public t48(long j, float f, int i, short s) {
        boolean z = false;
        this.r = 0;
        this.t = 0;
        this.u = 0;
        if (f >= 0.0f && f <= 1.0f) {
            z = true;
        }
        w02.A(z);
        this.l = (int) j;
        this.i = f;
        this.m = 2000000;
        this.k = i;
        this.j = s;
        byte[] bArr = ao9.b;
        this.s = bArr;
        this.v = bArr;
    }

    @Override // defpackage.s90, defpackage.c00
    public final boolean d() {
        return super.d() && this.o;
    }

    @Override // defpackage.c00
    public final void g(ByteBuffer byteBuffer) {
        int iLimit;
        int iPosition;
        while (byteBuffer.hasRemaining() && !this.g.hasRemaining()) {
            boolean z = this.p;
            short s = this.j;
            if (!z) {
                int iLimit2 = byteBuffer.limit();
                byteBuffer.limit(Math.min(iLimit2, byteBuffer.position() + this.s.length));
                int iLimit3 = byteBuffer.limit() - 1;
                while (true) {
                    if (iLimit3 < byteBuffer.position()) {
                        iPosition = byteBuffer.position();
                        break;
                    }
                    if (Math.abs((byteBuffer.get(iLimit3) << 8) | (byteBuffer.get(iLimit3 - 1) & 255)) > s) {
                        int i = this.n;
                        iPosition = ((iLimit3 / i) * i) + i;
                        break;
                    }
                    iLimit3 -= 2;
                }
                if (iPosition == byteBuffer.position()) {
                    this.p = true;
                } else {
                    byteBuffer.limit(Math.min(iPosition, byteBuffer.capacity()));
                    n(byteBuffer.remaining()).put(byteBuffer).flip();
                }
                byteBuffer.limit(iLimit2);
            } else {
                if (!z) {
                    w57.m();
                    return;
                }
                w02.L(this.t < this.s.length);
                int iLimit4 = byteBuffer.limit();
                int iPosition2 = byteBuffer.position() + 1;
                while (true) {
                    if (iPosition2 >= byteBuffer.limit()) {
                        iLimit = byteBuffer.limit();
                        break;
                    }
                    if (Math.abs((byteBuffer.get(iPosition2) << 8) | (byteBuffer.get(iPosition2 - 1) & 255)) > s) {
                        int i2 = this.n;
                        iLimit = (iPosition2 / i2) * i2;
                        break;
                    }
                    iPosition2 += 2;
                }
                int iPosition3 = iLimit - byteBuffer.position();
                int length = this.t;
                int i3 = this.u;
                int length2 = length + i3;
                byte[] bArr = this.s;
                if (length2 < bArr.length) {
                    length = bArr.length;
                } else {
                    length2 = i3 - (bArr.length - length);
                }
                int i4 = length - length2;
                boolean z2 = iLimit < iLimit4;
                int iMin = Math.min(iPosition3, i4);
                byteBuffer.limit(byteBuffer.position() + iMin);
                byteBuffer.get(this.s, length2, iMin);
                int i5 = this.u + iMin;
                this.u = i5;
                w02.L(i5 <= this.s.length);
                boolean z3 = z2 && iPosition3 < i4;
                p(z3);
                if (z3) {
                    this.p = false;
                    this.r = 0;
                }
                byteBuffer.limit(iLimit4);
            }
        }
    }

    @Override // defpackage.s90
    public final void k(a00 a00Var) {
        if (d()) {
            int i = this.b.b * 2;
            this.n = i;
            int i2 = ((((int) ((this.l * r6.a) / 1000000)) / 2) / i) * i * 2;
            if (this.s.length != i2) {
                this.s = new byte[i2];
                this.v = new byte[i2];
            }
        }
        this.p = false;
        this.q = 0L;
        this.r = 0;
        this.t = 0;
        this.u = 0;
    }

    @Override // defpackage.s90
    public final void l() {
        if (this.u > 0) {
            p(true);
            this.r = 0;
        }
    }

    @Override // defpackage.s90
    public final void m() {
        this.o = false;
        byte[] bArr = ao9.b;
        this.s = bArr;
        this.v = bArr;
    }

    public final int o(int i) {
        int length = ((((int) ((this.m * this.b.a) / 1000000)) - this.r) * this.n) - (this.s.length / 2);
        w02.L(length >= 0);
        int iMin = (int) Math.min((i * this.i) + 0.5f, length);
        int i2 = this.n;
        return (iMin / i2) * i2;
    }

    public final void p(boolean z) {
        int length;
        int iO;
        int i = this.u;
        byte[] bArr = this.s;
        if (i == bArr.length || z) {
            if (this.r == 0) {
                if (z) {
                    q(i, 3);
                    length = i;
                } else {
                    w02.L(i >= bArr.length / 2);
                    length = this.s.length / 2;
                    q(length, 0);
                }
                iO = length;
            } else if (z) {
                int length2 = i - (bArr.length / 2);
                int length3 = (bArr.length / 2) + length2;
                int iO2 = o(length2) + (this.s.length / 2);
                q(iO2, 2);
                iO = iO2;
                length = length3;
            } else {
                length = i - (bArr.length / 2);
                iO = o(length);
                q(iO, 1);
            }
            w02.J(length, "bytesConsumed is not aligned to frame size: %s", length % this.n == 0);
            w02.L(i >= iO);
            this.u -= length;
            int i2 = this.t + length;
            this.t = i2;
            this.t = i2 % this.s.length;
            this.r = (iO / this.n) + this.r;
            this.q += (length - iO) / r2;
        }
    }

    public final void q(int i, int i2) {
        if (i == 0) {
            return;
        }
        w02.A(this.u >= i);
        int i3 = this.t;
        if (i2 == 2) {
            int i4 = this.u;
            int i5 = i3 + i4;
            byte[] bArr = this.s;
            if (i5 <= bArr.length) {
                System.arraycopy(bArr, i5 - i, this.v, 0, i);
            } else {
                int length = i4 - (bArr.length - i3);
                byte[] bArr2 = this.v;
                if (length >= i) {
                    System.arraycopy(bArr, length - i, bArr2, 0, i);
                } else {
                    int i6 = i - length;
                    System.arraycopy(bArr, bArr.length - i6, bArr2, 0, i6);
                    System.arraycopy(this.s, 0, this.v, i6, length);
                }
            }
        } else {
            int i7 = i3 + i;
            byte[] bArr3 = this.s;
            int length2 = bArr3.length;
            byte[] bArr4 = this.v;
            if (i7 <= length2) {
                System.arraycopy(bArr3, i3, bArr4, 0, i);
            } else {
                int length3 = bArr3.length - i3;
                System.arraycopy(bArr3, i3, bArr4, 0, length3);
                System.arraycopy(this.s, 0, this.v, length3, i - length3);
            }
        }
        w02.y(i, "sizeToOutput is not aligned to frame size: %s", i % this.n == 0);
        w02.L(this.t < this.s.length);
        byte[] bArr5 = this.v;
        w02.y(i, "byteOutput size is not aligned to frame size %s", i % this.n == 0);
        if (i2 != 3) {
            for (int i8 = 0; i8 < i; i8 += 2) {
                int i9 = i8 + 1;
                int i10 = (bArr5[i9] << 8) | (bArr5[i8] & 255);
                int i11 = this.k;
                if (i2 == 0) {
                    i11 = ((((i8 * 1000) / (i - 1)) * (i11 - 100)) / 1000) + 100;
                } else if (i2 == 2) {
                    i11 += (((i8 * 1000) * (100 - i11)) / (i - 1)) / 1000;
                }
                int i12 = (i10 * i11) / 100;
                if (i12 >= 32767) {
                    bArr5[i8] = -1;
                    bArr5[i9] = 127;
                } else if (i12 <= -32768) {
                    bArr5[i8] = 0;
                    bArr5[i9] = -128;
                } else {
                    bArr5[i8] = (byte) (i12 & 255);
                    bArr5[i9] = (byte) (i12 >> 8);
                }
            }
        }
        n(i).put(bArr5, 0, i).flip();
    }

    public t48() {
        this(2000000L, 0.01f, 0, (short) 256);
    }
}
