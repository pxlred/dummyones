package defpackage;

import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class hg3 implements zd8 {
    public final lg0 X;
    public int Y;
    public int Z;
    public int h0;
    public int i0;
    public int j0;

    public hg3(lg0 lg0Var) {
        this.X = lg0Var;
    }

    @Override // defpackage.zd8
    public final long M(tf0 tf0Var, long j) throws IOException {
        int i;
        int i2;
        tf0Var.getClass();
        do {
            int i3 = this.i0;
            lg0 lg0Var = this.X;
            if (i3 == 0) {
                lg0Var.skip(this.j0);
                this.j0 = 0;
                if ((this.Z & 4) == 0) {
                    i = this.h0;
                    int iT = zn9.t(lg0Var);
                    this.i0 = iT;
                    this.Y = iT;
                    int i4 = lg0Var.readByte() & 255;
                    this.Z = lg0Var.readByte() & 255;
                    Logger logger = ig3.h0;
                    if (logger.isLoggable(Level.FINE)) {
                        ci0 ci0Var = uf3.a;
                        logger.fine(uf3.a(true, this.h0, this.Y, i4, this.Z));
                    }
                    i2 = lg0Var.readInt() & Integer.MAX_VALUE;
                    this.h0 = i2;
                    if (i4 != 9) {
                        ju1.q(fo0.o(i4, " != TYPE_CONTINUATION"));
                        return 0L;
                    }
                }
            } else {
                long jM = lg0Var.M(tf0Var, Math.min(j, i3));
                if (jM != -1) {
                    this.i0 -= (int) jM;
                    return jM;
                }
            }
            return -1L;
        } while (i2 == i);
        ju1.q("TYPE_CONTINUATION streamId changed");
        return 0L;
    }

    @Override // defpackage.zd8
    public final oa9 f() {
        return this.X.f();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }
}
