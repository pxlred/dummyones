package defpackage;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class s48 implements c00 {
    public long b;
    public long c;
    public zz d;
    public zz e;
    public ByteBuffer f;
    public ByteBuffer g;
    public ByteBuffer h;
    public long i;
    public long j;
    public boolean k;

    @Override // defpackage.c00
    public final boolean c() {
        return this.k && this.i >= this.j && !this.h.hasRemaining();
    }

    @Override // defpackage.c00
    public final boolean d() {
        return (this.d.equals(zz.e) || this.b == -9223372036854775807L) ? false : true;
    }

    @Override // defpackage.c00
    public final ByteBuffer e() {
        if (this.k && !this.h.hasRemaining()) {
            long j = this.i;
            long j2 = this.j;
            if (j < j2) {
                long j3 = (j2 - j) * this.d.d;
                w02.L(j3 >= 0);
                if (this.g.capacity() == 0) {
                    this.g = ByteBuffer.allocateDirect(this.d.d * 4096).order(ByteOrder.nativeOrder());
                }
                this.g.clear();
                if (j3 < this.g.capacity()) {
                    this.g.limit((int) j3);
                }
                this.i += this.g.remaining() / this.d.d;
                return this.g;
            }
        }
        ByteBuffer byteBuffer = this.h;
        this.h = c00.a;
        return byteBuffer;
    }

    @Override // defpackage.c00
    public final void f(a00 a00Var) {
        zz zzVar = this.e;
        this.d = zzVar;
        long j = this.c;
        this.b = j;
        this.j = ao9.n(zzVar.a, j);
        this.i = 0L;
        ByteBuffer byteBuffer = c00.a;
        this.g = byteBuffer;
        this.f = byteBuffer;
        this.h = byteBuffer;
        this.k = false;
        w02.L(!d() || a00Var.a == 0);
    }

    @Override // defpackage.c00
    public final void g(ByteBuffer byteBuffer) {
        if (byteBuffer.hasRemaining()) {
            this.i += byteBuffer.remaining() / this.d.d;
            int iRemaining = byteBuffer.remaining();
            if (this.f.capacity() < iRemaining) {
                this.f = ByteBuffer.allocateDirect(iRemaining).order(ByteOrder.nativeOrder());
            } else {
                this.f.clear();
            }
            this.f.put(byteBuffer).flip();
            this.h = this.f;
        }
    }

    @Override // defpackage.c00
    public final zz h(zz zzVar) throws b00 {
        if (!ao9.E(zzVar.c)) {
            throw new b00(zzVar);
        }
        this.e = zzVar;
        return zzVar;
    }

    @Override // defpackage.c00
    public final void i() {
        this.k = true;
    }

    @Override // defpackage.c00
    public final void reset() {
        zz zzVar = zz.e;
        this.e = zzVar;
        this.d = zzVar;
        this.j = 0L;
        this.b = -9223372036854775807L;
        this.c = -9223372036854775807L;
        this.i = 0L;
        ByteBuffer byteBuffer = c00.a;
        this.g = byteBuffer;
        this.f = byteBuffer;
        this.k = false;
    }
}
