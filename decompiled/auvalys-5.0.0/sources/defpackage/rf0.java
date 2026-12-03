package defpackage;

import java.io.Closeable;
import java.util.Arrays;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class rf0 implements Closeable {
    public tf0 X;
    public boolean Y;
    public pt7 Z;
    public byte[] i0;
    public long h0 = -1;
    public int j0 = -1;
    public int k0 = -1;

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.X == null) {
            qi0.p("not attached to a buffer");
            return;
        }
        this.X = null;
        this.Z = null;
        this.h0 = -1L;
        this.i0 = null;
        this.j0 = -1;
        this.k0 = -1;
    }

    public final void d(long j) {
        tf0 tf0Var = this.X;
        if (tf0Var == null) {
            qi0.p("not attached to a buffer");
            return;
        }
        if (!this.Y) {
            qi0.p("resizeBuffer() only permitted for read/write buffers");
            return;
        }
        long j2 = tf0Var.Y;
        if (j <= j2) {
            if (j < 0) {
                qi0.m(um2.i("newSize < 0: ", j));
                return;
            }
            long j3 = j2 - j;
            while (true) {
                if (j3 <= 0) {
                    break;
                }
                pt7 pt7Var = tf0Var.X;
                pt7Var.getClass();
                pt7 pt7Var2 = pt7Var.g;
                pt7Var2.getClass();
                int i = pt7Var2.c;
                long j4 = i - pt7Var2.b;
                if (j4 > j3) {
                    pt7Var2.c = i - ((int) j3);
                    break;
                } else {
                    tf0Var.X = pt7Var2.a();
                    st7.a(pt7Var2);
                    j3 -= j4;
                }
            }
            this.Z = null;
            this.h0 = j;
            this.i0 = null;
            this.j0 = -1;
            this.k0 = -1;
        } else if (j > j2) {
            long j5 = j - j2;
            int i2 = 1;
            boolean z = true;
            for (long j6 = 0; j5 > j6; j6 = 0) {
                pt7 pt7VarF0 = tf0Var.f0(i2);
                int iMin = (int) Math.min(j5, 8192 - pt7VarF0.c);
                int i3 = pt7VarF0.c + iMin;
                pt7VarF0.c = i3;
                j5 -= iMin;
                if (z) {
                    this.Z = pt7VarF0;
                    this.h0 = j2;
                    this.i0 = pt7VarF0.a;
                    this.j0 = i3 - iMin;
                    this.k0 = i3;
                    z = false;
                }
                i2 = 1;
            }
        }
        tf0Var.Y = j;
    }

    public final int j(long j) {
        tf0 tf0Var = this.X;
        if (tf0Var == null) {
            qi0.p("not attached to a buffer");
            return 0;
        }
        if (j >= -1) {
            long j2 = tf0Var.Y;
            if (j <= j2) {
                if (j == -1 || j == j2) {
                    this.Z = null;
                    this.h0 = j;
                    this.i0 = null;
                    this.j0 = -1;
                    this.k0 = -1;
                    return -1;
                }
                pt7 pt7Var = tf0Var.X;
                pt7 pt7Var2 = this.Z;
                long j3 = 0;
                if (pt7Var2 != null) {
                    long j4 = this.h0 - (this.j0 - pt7Var2.b);
                    if (j4 > j) {
                        pt7Var2 = pt7Var;
                        pt7Var = pt7Var2;
                        j2 = j4;
                    } else {
                        j3 = j4;
                    }
                } else {
                    pt7Var2 = pt7Var;
                }
                if (j2 - j > j - j3) {
                    while (true) {
                        pt7Var2.getClass();
                        long j5 = (pt7Var2.c - pt7Var2.b) + j3;
                        if (j < j5) {
                            break;
                        }
                        pt7Var2 = pt7Var2.f;
                        j3 = j5;
                    }
                } else {
                    while (j2 > j) {
                        pt7Var.getClass();
                        pt7Var = pt7Var.g;
                        pt7Var.getClass();
                        j2 -= pt7Var.c - pt7Var.b;
                    }
                    pt7Var2 = pt7Var;
                    j3 = j2;
                }
                if (this.Y) {
                    pt7Var2.getClass();
                    if (pt7Var2.d) {
                        byte[] bArr = pt7Var2.a;
                        pt7 pt7Var3 = new pt7(Arrays.copyOf(bArr, bArr.length), pt7Var2.b, pt7Var2.c, false, true);
                        if (tf0Var.X == pt7Var2) {
                            tf0Var.X = pt7Var3;
                        }
                        pt7Var2.b(pt7Var3);
                        pt7 pt7Var4 = pt7Var3.g;
                        pt7Var4.getClass();
                        pt7Var4.a();
                        pt7Var2 = pt7Var3;
                    }
                }
                this.Z = pt7Var2;
                this.h0 = j;
                pt7Var2.getClass();
                this.i0 = pt7Var2.a;
                int i = pt7Var2.b + ((int) (j - j3));
                this.j0 = i;
                int i2 = pt7Var2.c;
                this.k0 = i2;
                return i2 - i;
            }
        }
        StringBuilder sbM = um2.m(j, "offset=", " > size=");
        sbM.append(tf0Var.Y);
        throw new ArrayIndexOutOfBoundsException(sbM.toString());
    }
}
