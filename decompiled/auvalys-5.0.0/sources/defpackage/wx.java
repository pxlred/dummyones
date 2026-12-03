package defpackage;

import java.io.IOException;
import java.io.OutputStream;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class wx implements c68 {
    public final /* synthetic */ byte X;
    public final Object Y;
    public final Object Z;

    public /* synthetic */ wx(Object obj, Object obj2, byte b) {
        this.X = b;
        this.Y = obj;
        this.Z = obj2;
    }

    @Override // defpackage.c68, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        byte b = this.X;
        Object obj = this.Y;
        switch (b) {
            case 0:
                jb8 jb8Var = (jb8) obj;
                wx wxVar = (wx) this.Z;
                jb8Var.i();
                try {
                    wxVar.close();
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
                ((OutputStream) obj).close();
                return;
        }
    }

    @Override // defpackage.c68
    public final oa9 f() {
        switch (this.X) {
            case 0:
                return (jb8) this.Y;
            default:
                return (oa9) this.Z;
        }
    }

    @Override // defpackage.c68, java.io.Flushable
    public final void flush() throws IOException {
        byte b = this.X;
        Object obj = this.Y;
        switch (b) {
            case 0:
                jb8 jb8Var = (jb8) obj;
                wx wxVar = (wx) this.Z;
                jb8Var.i();
                try {
                    wxVar.flush();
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
                ((OutputStream) obj).flush();
                return;
        }
    }

    @Override // defpackage.c68
    public final void m0(tf0 tf0Var, long j) throws IOException {
        long j2;
        byte b = this.X;
        Object obj = this.Y;
        Object obj2 = this.Z;
        tf0Var.getClass();
        switch (b) {
            case 0:
                rr5.z(tf0Var.Y, 0L, j);
                for (long j3 = j; j3 > 0; j3 -= j2) {
                    pt7 pt7Var = tf0Var.X;
                    pt7Var.getClass();
                    j2 = 0;
                    while (true) {
                        if (j2 < 65536) {
                            j2 += pt7Var.c - pt7Var.b;
                            if (j2 >= j3) {
                                j2 = j3;
                            } else {
                                pt7Var = pt7Var.f;
                                pt7Var.getClass();
                            }
                        }
                    }
                    jb8 jb8Var = (jb8) obj;
                    wx wxVar = (wx) obj2;
                    jb8Var.i();
                    try {
                        wxVar.m0(tf0Var, j2);
                        if (jb8Var.j()) {
                            throw jb8Var.l(null);
                        }
                    } catch (IOException e) {
                        if (!jb8Var.j()) {
                            throw e;
                        }
                        throw jb8Var.l(e);
                    } finally {
                        jb8Var.j();
                    }
                }
                return;
            default:
                rr5.z(tf0Var.Y, 0L, j);
                long j4 = j;
                while (j4 > 0) {
                    ((oa9) obj2).f();
                    pt7 pt7Var2 = tf0Var.X;
                    pt7Var2.getClass();
                    int iMin = (int) Math.min(j4, pt7Var2.c - pt7Var2.b);
                    ((OutputStream) obj).write(pt7Var2.a, pt7Var2.b, iMin);
                    int i = pt7Var2.b + iMin;
                    pt7Var2.b = i;
                    long j5 = iMin;
                    j4 -= j5;
                    tf0Var.Y -= j5;
                    if (i == pt7Var2.c) {
                        tf0Var.X = pt7Var2.a();
                        st7.a(pt7Var2);
                    }
                }
                return;
        }
    }

    public final String toString() {
        switch (this.X) {
            case 0:
                return "AsyncTimeout.sink(" + ((wx) this.Z) + ')';
            default:
                return "sink(" + ((OutputStream) this.Y) + ')';
        }
    }
}
