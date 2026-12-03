package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.util.logging.Logger;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class xx implements zd8 {
    public final /* synthetic */ byte X = 1;
    public final Object Y;
    public final Object Z;

    public xx(InputStream inputStream, oa9 oa9Var) {
        inputStream.getClass();
        this.Y = inputStream;
        this.Z = oa9Var;
    }

    @Override // defpackage.zd8
    public final long M(tf0 tf0Var, long j) throws IOException {
        byte b = this.X;
        Object obj = this.Y;
        Object obj2 = this.Z;
        tf0Var.getClass();
        switch (b) {
            case 0:
                jb8 jb8Var = (jb8) obj;
                xx xxVar = (xx) obj2;
                jb8Var.i();
                try {
                    long jM = xxVar.M(tf0Var, j);
                    if (jb8Var.j()) {
                        throw jb8Var.l(null);
                    }
                    return jM;
                } catch (IOException e) {
                    if (jb8Var.j()) {
                        throw jb8Var.l(e);
                    }
                    throw e;
                } finally {
                    jb8Var.j();
                }
            default:
                if (j == 0) {
                    return 0L;
                }
                if (j < 0) {
                    qi0.m(um2.i("byteCount < 0: ", j));
                    return 0L;
                }
                try {
                    ((oa9) obj2).f();
                    pt7 pt7VarF0 = tf0Var.f0(1);
                    int i = ((InputStream) obj).read(pt7VarF0.a, pt7VarF0.c, (int) Math.min(j, 8192 - pt7VarF0.c));
                    if (i == -1) {
                        if (pt7VarF0.b == pt7VarF0.c) {
                            tf0Var.X = pt7VarF0.a();
                            st7.a(pt7VarF0);
                        }
                        return -1L;
                    }
                    pt7VarF0.c += i;
                    long j2 = i;
                    tf0Var.Y += j2;
                    return j2;
                } catch (AssertionError e2) {
                    Logger logger = m6a.a;
                    if (e2.getCause() != null) {
                        String message = e2.getMessage();
                        if (message != null ? rp8.R(message, "getsockname failed", false) : false) {
                            throw new IOException(e2);
                        }
                    }
                    throw e2;
                }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        byte b = this.X;
        Object obj = this.Y;
        switch (b) {
            case 0:
                jb8 jb8Var = (jb8) obj;
                xx xxVar = (xx) this.Z;
                jb8Var.i();
                try {
                    xxVar.close();
                    if (jb8Var.j()) {
                        throw jb8Var.l(null);
                    }
                    return;
                } catch (IOException e) {
                    if (!jb8Var.j()) {
                        throw e;
                    }
                    throw jb8Var.l(e);
                } finally {
                    jb8Var.j();
                }
            default:
                ((InputStream) obj).close();
                return;
        }
    }

    @Override // defpackage.zd8
    public final oa9 f() {
        switch (this.X) {
            case 0:
                return (jb8) this.Y;
            default:
                return (oa9) this.Z;
        }
    }

    public final String toString() {
        switch (this.X) {
            case 0:
                return "AsyncTimeout.source(" + ((xx) this.Z) + ')';
            default:
                return "source(" + ((InputStream) this.Y) + ')';
        }
    }

    public xx(jb8 jb8Var, xx xxVar) {
        this.Y = jb8Var;
        this.Z = xxVar;
    }
}
