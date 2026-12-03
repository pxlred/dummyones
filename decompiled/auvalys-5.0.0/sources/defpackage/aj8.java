package defpackage;

import android.os.SystemClock;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class aj8 implements z85 {
    public final zw8 X;
    public boolean Y;
    public long Z;
    public long h0;
    public cg6 i0 = cg6.d;

    public aj8(zw8 zw8Var) {
        this.X = zw8Var;
    }

    public final void a(long j) {
        this.Z = j;
        if (this.Y) {
            this.X.getClass();
            this.h0 = SystemClock.elapsedRealtime();
        }
    }

    @Override // defpackage.z85
    public final void b(cg6 cg6Var) {
        if (this.Y) {
            a(o());
        }
        this.i0 = cg6Var;
    }

    public final void c() {
        if (this.Y) {
            return;
        }
        this.X.getClass();
        this.h0 = SystemClock.elapsedRealtime();
        this.Y = true;
    }

    @Override // defpackage.z85
    public final cg6 d() {
        return this.i0;
    }

    @Override // defpackage.z85
    public final long o() {
        long j = this.Z;
        if (!this.Y) {
            return j;
        }
        this.X.getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime() - this.h0;
        return (this.i0.a == 1.0f ? ao9.L(jElapsedRealtime) : jElapsedRealtime * r6.c) + j;
    }
}
