package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class sf0 extends InputStream {
    public final /* synthetic */ byte X;
    public final /* synthetic */ lg0 Y;

    public /* synthetic */ sf0(lg0 lg0Var, byte b) {
        this.X = b;
        this.Y = lg0Var;
    }

    @Override // java.io.InputStream
    public final int available() throws IOException {
        byte b = this.X;
        lg0 lg0Var = this.Y;
        switch (b) {
            case 0:
                return (int) Math.min(((tf0) lg0Var).Y, 2147483647L);
            default:
                a77 a77Var = (a77) lg0Var;
                if (!a77Var.Z) {
                    return (int) Math.min(a77Var.Y.Y, 2147483647L);
                }
                ju1.q("closed");
                return 0;
        }
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        switch (this.X) {
            case 0:
                break;
            default:
                ((a77) this.Y).close();
                break;
        }
    }

    @Override // java.io.InputStream
    public final int read() throws IOException {
        byte b = this.X;
        lg0 lg0Var = this.Y;
        switch (b) {
            case 0:
                tf0 tf0Var = (tf0) lg0Var;
                if (tf0Var.Y > 0) {
                    return tf0Var.readByte() & 255;
                }
                return -1;
            default:
                a77 a77Var = (a77) lg0Var;
                tf0 tf0Var2 = a77Var.Y;
                if (a77Var.Z) {
                    ju1.q("closed");
                    return 0;
                }
                if (tf0Var2.Y == 0 && a77Var.X.M(tf0Var2, 8192L) == -1) {
                    return -1;
                }
                return tf0Var2.readByte() & 255;
        }
    }

    public final String toString() {
        byte b = this.X;
        lg0 lg0Var = this.Y;
        switch (b) {
            case 0:
                return ((tf0) lg0Var) + ".inputStream()";
            default:
                return ((a77) lg0Var) + ".inputStream()";
        }
    }

    @Override // java.io.InputStream
    public long transferTo(OutputStream outputStream) throws IOException {
        switch (this.X) {
            case 1:
                outputStream.getClass();
                a77 a77Var = (a77) this.Y;
                tf0 tf0Var = a77Var.Y;
                if (a77Var.Z) {
                    ju1.q("closed");
                    return 0L;
                }
                long j = 0;
                while (true) {
                    if (tf0Var.Y == 0 && a77Var.X.M(tf0Var, 8192L) == -1) {
                        return j;
                    }
                    long j2 = tf0Var.Y;
                    j += j2;
                    rr5.z(j2, 0L, j2);
                    pt7 pt7Var = tf0Var.X;
                    while (j2 > 0) {
                        pt7Var.getClass();
                        int iMin = (int) Math.min(j2, pt7Var.c - pt7Var.b);
                        outputStream.write(pt7Var.a, pt7Var.b, iMin);
                        int i = pt7Var.b + iMin;
                        pt7Var.b = i;
                        long j3 = iMin;
                        tf0Var.Y -= j3;
                        j2 -= j3;
                        if (i == pt7Var.c) {
                            pt7 pt7VarA = pt7Var.a();
                            tf0Var.X = pt7VarA;
                            st7.a(pt7Var);
                            pt7Var = pt7VarA;
                        }
                    }
                }
                break;
            default:
                return super.transferTo(outputStream);
        }
    }

    private final void d() {
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i, int i2) throws IOException {
        byte b = this.X;
        lg0 lg0Var = this.Y;
        bArr.getClass();
        switch (b) {
            case 0:
                return ((tf0) lg0Var).read(bArr, i, i2);
            default:
                a77 a77Var = (a77) lg0Var;
                tf0 tf0Var = a77Var.Y;
                if (!a77Var.Z) {
                    rr5.z(bArr.length, i, i2);
                    if (tf0Var.Y == 0 && a77Var.X.M(tf0Var, 8192L) == -1) {
                        return -1;
                    }
                    return tf0Var.read(bArr, i, i2);
                }
                ju1.q("closed");
                return 0;
        }
    }
}
