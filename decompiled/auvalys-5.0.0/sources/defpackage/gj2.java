package defpackage;

import java.io.IOException;
import java.net.ProtocolException;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class gj2 extends ux2 {
    public final long Y;
    public long Z;
    public boolean h0;
    public boolean i0;
    public boolean j0;
    public final /* synthetic */ fl k0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gj2(fl flVar, zd8 zd8Var, long j) {
        super(zd8Var);
        zd8Var.getClass();
        this.k0 = flVar;
        this.Y = j;
        this.h0 = true;
        if (j == 0) {
            d(null);
        }
    }

    @Override // defpackage.ux2, defpackage.zd8
    public final long M(tf0 tf0Var, long j) throws IOException {
        tf0Var.getClass();
        if (this.j0) {
            qi0.p("closed");
            return 0L;
        }
        try {
            long jM = this.X.M(tf0Var, j);
            if (this.h0) {
                this.h0 = false;
            }
            if (jM == -1) {
                d(null);
                return -1L;
            }
            long j2 = this.Z + jM;
            long j3 = this.Y;
            if (j3 == -1 || j2 <= j3) {
                this.Z = j2;
                if (j2 == j3) {
                    d(null);
                }
                return jM;
            }
            throw new ProtocolException("expected " + j3 + " bytes but received " + j2);
        } catch (IOException e) {
            throw d(e);
        }
    }

    @Override // defpackage.ux2, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        if (this.j0) {
            return;
        }
        this.j0 = true;
        try {
            super.close();
            d(null);
        } catch (IOException e) {
            throw d(e);
        }
    }

    public final IOException d(IOException iOException) {
        if (this.i0) {
            return iOException;
        }
        this.i0 = true;
        if (iOException == null && this.h0) {
            this.h0 = false;
        }
        return this.k0.a(true, false, iOException);
    }
}
