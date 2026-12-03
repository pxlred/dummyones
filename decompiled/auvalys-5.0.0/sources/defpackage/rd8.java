package defpackage;

import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class rd8 implements c00 {
    public final boolean b;
    public int c;
    public float d = 1.0f;
    public float e = 1.0f;
    public zz f;
    public zz g;
    public zz h;
    public zz i;
    public boolean j;
    public qd8 k;
    public ByteBuffer l;
    public ByteBuffer m;
    public long n;
    public long o;
    public boolean p;

    public rd8(boolean z) {
        zz zzVar = zz.e;
        this.f = zzVar;
        this.g = zzVar;
        this.h = zzVar;
        this.i = zzVar;
        ByteBuffer byteBuffer = c00.a;
        this.l = byteBuffer;
        this.m = byteBuffer;
        this.c = -1;
        this.b = z;
    }

    public final long a(long j) {
        if (this.o < 1024) {
            return (long) (j / this.d);
        }
        long j2 = this.n;
        this.k.getClass();
        long jO = j2 - (r2.i.o() * (r2.j * r2.b));
        int i = this.i.a;
        int i2 = this.h.a;
        long j3 = this.o;
        return i == i2 ? ao9.S(j, j3, jO, RoundingMode.DOWN) : ao9.S(j, j3 * i2, jO * i, RoundingMode.DOWN);
    }

    @Override // defpackage.c00
    public final boolean c() {
        if (this.p) {
            qd8 qd8Var = this.k;
            if (qd8Var != null) {
                w02.L(qd8Var.k >= 0);
                if (qd8Var.i.o() * qd8Var.k * qd8Var.b == 0) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // defpackage.c00
    public final boolean d() {
        if (this.g.a != -1) {
            return this.b || Math.abs(this.d - 1.0f) >= 1.0E-4f || Math.abs(this.e - 1.0f) >= 1.0E-4f || this.g.a != this.f.a;
        }
        return false;
    }

    @Override // defpackage.c00
    public final ByteBuffer e() {
        qd8 qd8Var = this.k;
        if (qd8Var != null) {
            pd8 pd8Var = qd8Var.i;
            int i = qd8Var.b;
            w02.L(qd8Var.k >= 0);
            int iO = pd8Var.o() * qd8Var.k * i;
            if (iO > 0) {
                if (this.l.capacity() < iO) {
                    this.l = ByteBuffer.allocateDirect(iO).order(ByteOrder.nativeOrder());
                } else {
                    this.l.clear();
                }
                ByteBuffer byteBuffer = this.l;
                w02.L(qd8Var.k >= 0);
                int iMin = Math.min(byteBuffer.remaining() / (pd8Var.o() * i), qd8Var.k);
                pd8Var.c(iMin, byteBuffer);
                qd8Var.k -= iMin;
                System.arraycopy(pd8Var.e(), iMin * i, pd8Var.e(), 0, qd8Var.k * i);
                this.l.flip();
                this.o += iO;
                this.m = this.l;
            }
        }
        ByteBuffer byteBuffer2 = this.m;
        this.m = c00.a;
        return byteBuffer2;
    }

    @Override // defpackage.c00
    public final void f(a00 a00Var) {
        if (d()) {
            zz zzVar = this.f;
            this.h = zzVar;
            zz zzVar2 = this.g;
            this.i = zzVar2;
            if (this.j) {
                this.k = new qd8(zzVar.a, zzVar.b, this.d, this.e, zzVar2.a, zzVar.c == 4);
            } else {
                qd8 qd8Var = this.k;
                if (qd8Var != null) {
                    qd8Var.j = 0;
                    qd8Var.k = 0;
                    qd8Var.l = 0;
                    qd8Var.m = 0;
                    qd8Var.n = 0;
                    qd8Var.o = 0;
                    qd8Var.p = 0;
                    qd8Var.q = 0.0d;
                    qd8Var.i.flush();
                }
            }
        }
        this.m = c00.a;
        this.n = 0L;
        this.o = 0L;
        this.p = false;
    }

    @Override // defpackage.c00
    public final void g(ByteBuffer byteBuffer) {
        if (byteBuffer.hasRemaining()) {
            qd8 qd8Var = this.k;
            qd8Var.getClass();
            this.n += byteBuffer.remaining();
            int iRemaining = byteBuffer.remaining();
            int i = qd8Var.b;
            pd8 pd8Var = qd8Var.i;
            int iO = iRemaining / (pd8Var.o() * i);
            pd8Var.p(iO);
            pd8Var.b(iRemaining, byteBuffer);
            qd8Var.j += iO;
            qd8Var.b();
        }
    }

    @Override // defpackage.c00
    public final zz h(zz zzVar) throws b00 {
        int i = zzVar.c;
        if (i != 2 && i != 4) {
            throw new b00(zzVar);
        }
        int i2 = this.c;
        if (i2 == -1) {
            i2 = zzVar.a;
        }
        this.f = zzVar;
        zz zzVar2 = new zz(i2, zzVar.b, i);
        this.g = zzVar2;
        this.j = true;
        return zzVar2;
    }

    @Override // defpackage.c00
    public final void i() {
        qd8 qd8Var = this.k;
        if (qd8Var != null) {
            int i = qd8Var.j;
            float f = qd8Var.c;
            float f2 = qd8Var.d;
            double d = f / f2;
            int i2 = qd8Var.k + ((int) (((((((i - r6) / d) + qd8Var.o) + qd8Var.q) + qd8Var.l) / (qd8Var.e * f2)) + 0.5d));
            qd8Var.q = 0.0d;
            pd8 pd8Var = qd8Var.i;
            int i3 = qd8Var.h * 2;
            pd8Var.p(i3 + i);
            pd8Var.d(i * qd8Var.b, i3);
            qd8Var.j = i3 + qd8Var.j;
            qd8Var.b();
            if (qd8Var.k > i2) {
                qd8Var.k = Math.max(i2, 0);
            }
            qd8Var.j = 0;
            qd8Var.o = 0;
            qd8Var.l = 0;
        }
        this.p = true;
    }

    @Override // defpackage.c00
    public final long j(long j) {
        return a(j);
    }

    @Override // defpackage.c00
    public final void reset() {
        this.d = 1.0f;
        this.e = 1.0f;
        zz zzVar = zz.e;
        this.f = zzVar;
        this.g = zzVar;
        this.h = zzVar;
        this.i = zzVar;
        ByteBuffer byteBuffer = c00.a;
        this.l = byteBuffer;
        this.m = byteBuffer;
        this.c = -1;
        this.j = false;
        this.k = null;
        this.n = 0L;
        this.o = 0L;
        this.p = false;
    }
}
