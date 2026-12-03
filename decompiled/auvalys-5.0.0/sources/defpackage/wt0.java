package defpackage;

import android.util.Log;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class wt0 implements cf7, a63 {
    public final long X;
    public final oy Y;
    public e63 Z;

    public wt0(long j) {
        this.X = j;
        if (j > 0) {
            this.Y = rw.v();
        } else {
            qi0.n("Failed requirement.");
            throw null;
        }
    }

    @Override // defpackage.a63
    public final void a() {
        long j;
        oy oyVar = this.Y;
        do {
            j = oyVar.a;
        } while (!oy.b.compareAndSet(oyVar, j, j != -1 ? 0L : -1L));
        e63 e63Var = this.Z;
        e63Var.getClass();
        e63Var.H(false);
        e63 e63Var2 = this.Z;
        e63Var2.getClass();
        Log.w("CXCP", "Capture processing has been disabled for " + e63Var2 + " until " + this.X + " frames have been completed.");
    }

    @Override // defpackage.a63
    public final void b() {
        this.Y.a = -1L;
        e63 e63Var = this.Z;
        e63Var.getClass();
        e63Var.H(false);
    }

    @Override // defpackage.cf7
    public final void l(km0 km0Var, long j, ki kiVar) {
        long j2;
        long j3;
        oy oyVar = this.Y;
        do {
            j2 = oyVar.a;
            j3 = j2 != -1 ? 1 + j2 : -1L;
        } while (!oy.b.compareAndSet(oyVar, j2, j3));
        if (j3 == this.X) {
            Log.w("CXCP", "Capture processing is now enabled for " + this.Z + " after " + j3 + " frames.");
            e63 e63Var = this.Z;
            e63Var.getClass();
            e63Var.H(true);
        }
    }

    @Override // defpackage.a63
    public final void c() {
    }
}
