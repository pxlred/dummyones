package defpackage;

import java.io.IOException;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class sf3 extends of3 {
    public boolean h0;

    @Override // defpackage.of3, defpackage.zd8
    public final long M(tf0 tf0Var, long j) throws IOException {
        tf0Var.getClass();
        if (j < 0) {
            qi0.m(um2.i("byteCount < 0: ", j));
            return 0L;
        }
        if (this.Y) {
            qi0.p("closed");
            return 0L;
        }
        if (this.h0) {
            return -1L;
        }
        long jM = super.M(tf0Var, j);
        if (jM != -1) {
            return jM;
        }
        this.h0 = true;
        d();
        return -1L;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.Y) {
            return;
        }
        if (!this.h0) {
            d();
        }
        this.Y = true;
    }
}
