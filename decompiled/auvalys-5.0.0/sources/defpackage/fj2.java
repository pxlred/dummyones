package defpackage;

import java.io.IOException;
import java.net.ProtocolException;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class fj2 implements c68 {
    public final c68 X;
    public final long Y;
    public boolean Z;
    public long h0;
    public boolean i0;
    public final /* synthetic */ fl j0;

    public fj2(fl flVar, c68 c68Var, long j) {
        c68Var.getClass();
        this.j0 = flVar;
        this.X = c68Var;
        this.Y = j;
    }

    @Override // defpackage.c68, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        if (this.i0) {
            return;
        }
        this.i0 = true;
        long j = this.Y;
        if (j != -1 && this.h0 != j) {
            throw new ProtocolException("unexpected end of stream");
        }
        try {
            d();
            j(null);
        } catch (IOException e) {
            throw j(e);
        }
    }

    public final void d() {
        this.X.close();
    }

    @Override // defpackage.c68
    public final oa9 f() {
        return this.X.f();
    }

    @Override // defpackage.c68, java.io.Flushable
    public final void flush() throws IOException {
        try {
            l();
        } catch (IOException e) {
            throw j(e);
        }
    }

    public final IOException j(IOException iOException) {
        if (this.Z) {
            return iOException;
        }
        this.Z = true;
        return this.j0.a(false, true, iOException);
    }

    public final void l() {
        this.X.flush();
    }

    @Override // defpackage.c68
    public final void m0(tf0 tf0Var, long j) throws IOException {
        tf0Var.getClass();
        if (this.i0) {
            qi0.p("closed");
            return;
        }
        long j2 = this.Y;
        if (j2 != -1 && this.h0 + j > j2) {
            StringBuilder sbM = um2.m(j2, "expected ", " bytes but received ");
            sbM.append(this.h0 + j);
            throw new ProtocolException(sbM.toString());
        }
        try {
            this.X.m0(tf0Var, j);
            this.h0 += j;
        } catch (IOException e) {
            throw j(e);
        }
    }

    public final String toString() {
        return fj2.class.getSimpleName() + '(' + this.X + ')';
    }
}
