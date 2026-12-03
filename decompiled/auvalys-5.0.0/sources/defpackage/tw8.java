package defpackage;

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class tw8 implements c00 {
    public final Object b;
    public final rd8 c = new rd8(true);

    public tw8(Object obj) {
        this.b = obj;
    }

    @Override // defpackage.c00
    public final boolean c() {
        boolean zC;
        synchronized (this.b) {
            zC = this.c.c();
        }
        return zC;
    }

    @Override // defpackage.c00
    public final boolean d() {
        boolean zD;
        synchronized (this.b) {
            zD = this.c.d();
        }
        return zD;
    }

    @Override // defpackage.c00
    public final ByteBuffer e() {
        ByteBuffer byteBufferE;
        synchronized (this.b) {
            byteBufferE = this.c.e();
        }
        return byteBufferE;
    }

    @Override // defpackage.c00
    public final void f(a00 a00Var) {
        synchronized (this.b) {
            this.c.f(a00Var);
        }
    }

    @Override // defpackage.c00
    public final void g(ByteBuffer byteBuffer) {
        synchronized (this.b) {
            this.c.g(byteBuffer);
        }
    }

    @Override // defpackage.c00
    public final zz h(zz zzVar) {
        zz zzVarH;
        synchronized (this.b) {
            zzVarH = this.c.h(zzVar);
        }
        return zzVarH;
    }

    @Override // defpackage.c00
    public final void i() {
        synchronized (this.b) {
            this.c.i();
        }
    }

    @Override // defpackage.c00
    public final long j(long j) {
        long jA;
        synchronized (this.b) {
            jA = this.c.a(j);
        }
        return jA;
    }

    @Override // defpackage.c00
    public final void reset() {
        synchronized (this.b) {
            this.c.reset();
        }
    }
}
