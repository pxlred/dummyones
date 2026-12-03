package defpackage;

import java.io.IOException;
import java.net.ProtocolException;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class rf3 extends of3 {
    public long h0;
    public final /* synthetic */ tf3 i0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rf3(tf3 tf3Var, long j) {
        super(tf3Var);
        this.i0 = tf3Var;
        this.h0 = j;
        if (j == 0) {
            d();
        }
    }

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
        long j2 = this.h0;
        if (j2 == 0) {
            return -1L;
        }
        long jM = super.M(tf0Var, Math.min(j2, j));
        if (jM == -1) {
            this.i0.b.k();
            ProtocolException protocolException = new ProtocolException("unexpected end of stream");
            d();
            throw protocolException;
        }
        long j3 = this.h0 - jM;
        this.h0 = j3;
        if (j3 == 0) {
            d();
        }
        return jM;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        boolean zU;
        if (this.Y) {
            return;
        }
        if (this.h0 != 0) {
            byte[] bArr = zn9.a;
            TimeUnit.MILLISECONDS.getClass();
            try {
                zU = zn9.u(this, 100);
            } catch (IOException unused) {
                zU = false;
            }
            if (!zU) {
                this.i0.b.k();
                d();
            }
        }
        this.Y = true;
    }
}
