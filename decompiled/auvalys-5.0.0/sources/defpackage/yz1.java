package defpackage;

import java.io.IOException;
import java.util.zip.Deflater;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class yz1 implements c68 {
    public final /* synthetic */ byte X = 1;
    public boolean Y;
    public final Object Z;
    public final Object h0;

    public yz1(tf3 tf3Var) {
        this.h0 = tf3Var;
        this.Z = new wx2(tf3Var.d.f());
    }

    @Override // defpackage.c68, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws Throwable {
        byte b = this.X;
        Object obj = this.Z;
        Object obj2 = this.h0;
        switch (b) {
            case 0:
                Deflater deflater = (Deflater) obj2;
                if (this.Y) {
                    return;
                }
                try {
                    deflater.finish();
                    d(false);
                    th = null;
                } catch (Throwable th) {
                    th = th;
                }
                try {
                    deflater.end();
                } catch (Throwable th2) {
                    if (th == null) {
                        th = th2;
                    }
                }
                try {
                    ((z67) obj).close();
                } catch (Throwable th3) {
                    if (th == null) {
                        th = th3;
                    }
                }
                this.Y = true;
                if (th != null) {
                    throw th;
                }
                return;
            case 1:
                try {
                    ((c68) obj).close();
                    return;
                } catch (IOException e) {
                    this.Y = true;
                    ((x41) obj2).b(e);
                    return;
                }
            default:
                tf3 tf3Var = (tf3) obj2;
                if (this.Y) {
                    return;
                }
                this.Y = true;
                wx2 wx2Var = (wx2) obj;
                oa9 oa9Var = wx2Var.e;
                wx2Var.e = oa9.d;
                oa9Var.a();
                oa9Var.b();
                tf3Var.e = (byte) 3;
                return;
        }
    }

    public void d(boolean z) throws IOException {
        pt7 pt7VarF0;
        int iDeflate;
        Deflater deflater = (Deflater) this.h0;
        z67 z67Var = (z67) this.Z;
        tf0 tf0Var = z67Var.Y;
        while (true) {
            pt7VarF0 = tf0Var.f0(1);
            byte[] bArr = pt7VarF0.a;
            int i = pt7VarF0.c;
            if (z) {
                try {
                    iDeflate = deflater.deflate(bArr, i, 8192 - i, 2);
                } catch (IllegalStateException e) {
                    throw new IOException("Deflater already closed", e);
                } catch (NullPointerException e2) {
                    throw new IOException("Deflater already closed", e2);
                }
            } else {
                iDeflate = deflater.deflate(bArr, i, 8192 - i);
            }
            if (iDeflate > 0) {
                pt7VarF0.c += iDeflate;
                tf0Var.Y += iDeflate;
                z67Var.d();
            } else if (deflater.needsInput()) {
                break;
            }
        }
        if (pt7VarF0.b == pt7VarF0.c) {
            tf0Var.X = pt7VarF0.a();
            st7.a(pt7VarF0);
        }
    }

    @Override // defpackage.c68
    public final oa9 f() {
        byte b = this.X;
        Object obj = this.Z;
        switch (b) {
            case 0:
                return ((z67) obj).X.f();
            case 1:
                return ((c68) obj).f();
            default:
                return (wx2) obj;
        }
    }

    @Override // defpackage.c68, java.io.Flushable
    public final void flush() throws IOException {
        byte b = this.X;
        Object obj = this.Z;
        Object obj2 = this.h0;
        switch (b) {
            case 0:
                d(true);
                ((z67) obj).flush();
                break;
            case 1:
                try {
                    ((c68) obj).flush();
                    break;
                } catch (IOException e) {
                    this.Y = true;
                    ((x41) obj2).b(e);
                    return;
                }
            default:
                if (!this.Y) {
                    ((tf3) obj2).d.flush();
                    break;
                }
                break;
        }
    }

    @Override // defpackage.c68
    public final void m0(tf0 tf0Var, long j) throws IOException {
        byte b = this.X;
        Object obj = this.h0;
        switch (b) {
            case 0:
                Deflater deflater = (Deflater) obj;
                tf0Var.getClass();
                rr5.z(tf0Var.Y, 0L, j);
                long j2 = j;
                while (j2 > 0) {
                    pt7 pt7Var = tf0Var.X;
                    pt7Var.getClass();
                    int iMin = (int) Math.min(j2, pt7Var.c - pt7Var.b);
                    deflater.setInput(pt7Var.a, pt7Var.b, iMin);
                    d(false);
                    long j3 = iMin;
                    tf0Var.Y -= j3;
                    int i = pt7Var.b + iMin;
                    pt7Var.b = i;
                    if (i == pt7Var.c) {
                        tf0Var.X = pt7Var.a();
                        st7.a(pt7Var);
                    }
                    j2 -= j3;
                }
                deflater.setInput(s55.t, 0, 0);
                break;
            case 1:
                if (this.Y) {
                    tf0Var.skip(j);
                    break;
                } else {
                    try {
                        ((c68) this.Z).m0(tf0Var, j);
                        break;
                    } catch (IOException e) {
                        this.Y = true;
                        ((x41) obj).b(e);
                        return;
                    }
                }
            default:
                tf0Var.getClass();
                if (!this.Y) {
                    zn9.c(tf0Var.Y, 0L, j);
                    ((tf3) obj).d.m0(tf0Var, j);
                    break;
                } else {
                    qi0.p("closed");
                    break;
                }
        }
    }

    public String toString() {
        switch (this.X) {
            case 0:
                return "DeflaterSink(" + ((z67) this.Z) + ')';
            default:
                return super.toString();
        }
    }

    public yz1(tf0 tf0Var, Deflater deflater) {
        this.Z = new z67(tf0Var);
        this.h0 = deflater;
    }

    public yz1(c68 c68Var, x41 x41Var) {
        this.Z = c68Var;
        this.h0 = x41Var;
    }
}
