package defpackage;

import java.io.IOException;
import java.net.ProtocolException;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class qf3 extends of3 {
    public final zg3 h0;
    public long i0;
    public boolean j0;
    public final /* synthetic */ tf3 k0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qf3(tf3 tf3Var, zg3 zg3Var) {
        super(tf3Var);
        zg3Var.getClass();
        this.k0 = tf3Var;
        this.h0 = zg3Var;
        this.i0 = -1L;
        this.j0 = true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0078, code lost:
    
        if (r11.j0 == false) goto L27;
     */
    @Override // defpackage.of3, defpackage.zd8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long M(tf0 tf0Var, long j) throws IOException {
        tf3 tf3Var = this.k0;
        lg0 lg0Var = tf3Var.c;
        tf0Var.getClass();
        if (j < 0) {
            qi0.m(um2.i("byteCount < 0: ", j));
            return 0L;
        }
        if (this.Y) {
            qi0.p("closed");
            return 0L;
        }
        if (this.j0) {
            long j2 = this.i0;
            if (j2 == 0 || j2 == -1) {
                if (j2 != -1) {
                    lg0Var.d0();
                }
                try {
                    this.i0 = lg0Var.y0();
                    String string = rp8.D0(lg0Var.d0()).toString();
                    if (this.i0 < 0 || (string.length() > 0 && !zp8.N(string, ";", false))) {
                        throw new ProtocolException("expected chunk size and optional extensions but was \"" + this.i0 + string + '\"');
                    }
                    if (this.i0 == 0) {
                        this.j0 = false;
                        tf3Var.g = tf3Var.f.F();
                        sy5 sy5Var = tf3Var.a;
                        sy5Var.getClass();
                        t tVar = sy5Var.n0;
                        i93 i93Var = tf3Var.g;
                        i93Var.getClass();
                        xg3.b(tVar, this.h0, i93Var);
                        d();
                    }
                } catch (NumberFormatException e) {
                    throw new ProtocolException(e.getMessage());
                }
            }
            long jM = super.M(tf0Var, Math.min(j, this.i0));
            if (jM != -1) {
                this.i0 -= jM;
                return jM;
            }
            tf3Var.b.k();
            ProtocolException protocolException = new ProtocolException("unexpected end of stream");
            d();
            throw protocolException;
        }
        return -1L;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        boolean zU;
        if (this.Y) {
            return;
        }
        if (this.j0) {
            byte[] bArr = zn9.a;
            TimeUnit.MILLISECONDS.getClass();
            try {
                zU = zn9.u(this, 100);
            } catch (IOException unused) {
                zU = false;
            }
            if (!zU) {
                this.k0.b.k();
                d();
            }
        }
        this.Y = true;
    }
}
