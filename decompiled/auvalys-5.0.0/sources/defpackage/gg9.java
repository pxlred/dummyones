package defpackage;

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class gg9 extends s90 {
    public int i;
    public int j;
    public boolean k;
    public int l;
    public byte[] m;
    public int n;
    public long o;

    @Override // defpackage.s90
    public final zz a(zz zzVar) throws b00 {
        if (!ao9.E(zzVar.c)) {
            throw new b00(zzVar);
        }
        this.k = true;
        return (this.i == 0 && this.j == 0) ? zz.e : zzVar;
    }

    @Override // defpackage.s90, defpackage.c00
    public final boolean c() {
        return super.c() && this.n == 0;
    }

    @Override // defpackage.s90, defpackage.c00
    public final ByteBuffer e() {
        int i;
        if (super.c() && (i = this.n) > 0) {
            n(i).put(this.m, 0, this.n).flip();
            this.n = 0;
        }
        return super.e();
    }

    @Override // defpackage.c00
    public final void g(ByteBuffer byteBuffer) {
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit();
        int i = iLimit - iPosition;
        if (i == 0) {
            return;
        }
        int iMin = Math.min(i, this.l);
        this.o += iMin / this.b.d;
        this.l -= iMin;
        byteBuffer.position(iPosition + iMin);
        if (this.l > 0) {
            return;
        }
        int i2 = i - iMin;
        int length = (this.n + i2) - this.m.length;
        ByteBuffer byteBufferN = n(length);
        int iH = ao9.h(length, 0, this.n);
        byteBufferN.put(this.m, 0, iH);
        int iH2 = ao9.h(length - iH, 0, i2);
        byteBuffer.limit(byteBuffer.position() + iH2);
        byteBufferN.put(byteBuffer);
        byteBuffer.limit(iLimit);
        int i3 = i2 - iH2;
        int i4 = this.n - iH;
        this.n = i4;
        byte[] bArr = this.m;
        System.arraycopy(bArr, iH, bArr, 0, i4);
        byteBuffer.get(this.m, this.n, i3);
        this.n += i3;
        byteBufferN.flip();
    }

    @Override // defpackage.c00
    public final long j(long j) {
        return Math.max(0L, j - ao9.Q(this.b.a, this.j + this.i));
    }

    @Override // defpackage.s90
    public final void k(a00 a00Var) {
        if (this.k) {
            this.k = false;
            int i = this.j;
            int i2 = this.b.d;
            this.m = new byte[i * i2];
            this.l = this.i * i2;
        }
        this.n = 0;
    }

    @Override // defpackage.s90
    public final void l() {
        if (this.k) {
            if (this.n > 0) {
                this.o += r0 / this.b.d;
            }
            this.n = 0;
        }
    }

    @Override // defpackage.s90
    public final void m() {
        this.m = ao9.b;
    }
}
