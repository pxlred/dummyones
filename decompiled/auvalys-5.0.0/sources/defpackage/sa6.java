package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class sa6 implements zd8 {
    public final lg0 X;
    public final tf0 Y;
    public pt7 Z;
    public int h0;
    public boolean i0;
    public long j0;

    public sa6(lg0 lg0Var) {
        this.X = lg0Var;
        tf0 tf0VarC = lg0Var.c();
        this.Y = tf0VarC;
        pt7 pt7Var = tf0VarC.X;
        this.Z = pt7Var;
        this.h0 = pt7Var != null ? pt7Var.b : -1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x001e, code lost:
    
        if (r3 == r5.b) goto L15;
     */
    @Override // defpackage.zd8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long M(tf0 tf0Var, long j) {
        pt7 pt7Var;
        tf0Var.getClass();
        if (j < 0) {
            qi0.m(um2.i("byteCount < 0: ", j));
            return 0L;
        }
        if (this.i0) {
            qi0.p("closed");
            return 0L;
        }
        pt7 pt7Var2 = this.Z;
        tf0 tf0Var2 = this.Y;
        if (pt7Var2 != null) {
            pt7 pt7Var3 = tf0Var2.X;
            if (pt7Var2 == pt7Var3) {
                int i = this.h0;
                pt7Var3.getClass();
            }
            qi0.p("Peek source is invalid because upstream source was used");
            return 0L;
        }
        if (j == 0) {
            return 0L;
        }
        if (!this.X.Z(this.j0 + 1)) {
            return -1L;
        }
        if (this.Z == null && (pt7Var = tf0Var2.X) != null) {
            this.Z = pt7Var;
            this.h0 = pt7Var.b;
        }
        long jMin = Math.min(j, tf0Var2.Y - this.j0);
        this.Y.j(tf0Var, this.j0, jMin);
        this.j0 += jMin;
        return jMin;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.i0 = true;
    }

    @Override // defpackage.zd8
    public final oa9 f() {
        return this.X.f();
    }
}
