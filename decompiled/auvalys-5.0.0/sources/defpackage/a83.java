package defpackage;

import java.io.EOFException;
import java.io.IOException;
import java.util.zip.CRC32;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class a83 implements zd8 {
    public byte X;
    public final a77 Y;
    public final Inflater Z;
    public final xp3 h0;
    public final CRC32 i0;

    public a83(zd8 zd8Var) {
        zd8Var.getClass();
        a77 a77Var = new a77(zd8Var);
        this.Y = a77Var;
        Inflater inflater = new Inflater(true);
        this.Z = inflater;
        this.h0 = new xp3(a77Var, inflater);
        this.i0 = new CRC32();
    }

    public static void d(int i, int i2, String str) throws IOException {
        if (i2 == i) {
            return;
        }
        throw new IOException(str + ": actual 0x" + rp8.k0(rr5.r0(i2), 8, '0') + " != expected 0x" + rp8.k0(rr5.r0(i), 8, '0'));
    }

    @Override // defpackage.zd8
    public final long M(tf0 tf0Var, long j) throws DataFormatException, IOException {
        byte b;
        tf0 tf0Var2;
        a83 a83Var = this;
        a77 a77Var = a83Var.Y;
        tf0 tf0Var3 = a77Var.Y;
        tf0Var.getClass();
        if (j < 0) {
            qi0.m(um2.i("byteCount < 0: ", j));
            return 0L;
        }
        if (j == 0) {
            return 0L;
        }
        byte b2 = a83Var.X;
        CRC32 crc32 = a83Var.i0;
        if (b2 == 0) {
            a77Var.v0(10L);
            byte bP = tf0Var3.p(3L);
            boolean z = ((bP >> 1) & 1) == 1;
            if (z) {
                a83Var.j(tf0Var3, 0L, 10L);
            }
            d(8075, a77Var.readShort(), "ID1ID2");
            a77Var.skip(8L);
            if (((bP >> 2) & 1) == 1) {
                a77Var.v0(2L);
                if (z) {
                    j(tf0Var3, 0L, 2L);
                }
                long jH = tf0Var3.H() & 65535;
                a77Var.v0(jH);
                if (z) {
                    j(tf0Var3, 0L, jH);
                }
                tf0Var2 = tf0Var3;
                a77Var.skip(jH);
            } else {
                tf0Var2 = tf0Var3;
            }
            if (((bP >> 3) & 1) == 1) {
                long j2 = a77Var.j((byte) 0, 0L, Long.MAX_VALUE);
                if (j2 == -1) {
                    throw new EOFException();
                }
                if (z) {
                    j(tf0Var2, 0L, j2 + 1);
                }
                a77Var.skip(j2 + 1);
            }
            if (((bP >> 4) & 1) == 1) {
                long j3 = a77Var.j((byte) 0, 0L, Long.MAX_VALUE);
                if (j3 == -1) {
                    throw new EOFException();
                }
                if (z) {
                    a83Var = this;
                    a83Var.j(tf0Var2, 0L, j3 + 1);
                } else {
                    a83Var = this;
                }
                a77Var.skip(j3 + 1);
            } else {
                a83Var = this;
            }
            if (z) {
                d(a77Var.s(), (short) crc32.getValue(), "FHCRC");
                crc32.reset();
            }
            a83Var.X = (byte) 1;
            b2 = 1;
        }
        if (b2 == 1) {
            long j4 = tf0Var.Y;
            long jM = a83Var.h0.M(tf0Var, j);
            if (jM != -1) {
                a83Var.j(tf0Var, j4, jM);
                return jM;
            }
            b = 2;
            a83Var.X = (byte) 2;
            b2 = 2;
        } else {
            b = 2;
        }
        if (b2 == b) {
            d(a77Var.l(), (int) crc32.getValue(), "CRC");
            d(a77Var.l(), (int) a83Var.Z.getBytesWritten(), "ISIZE");
            a83Var.X = (byte) 3;
            if (!a77Var.d()) {
                ju1.q("gzip finished without exhausting source");
                return 0L;
            }
        }
        return -1L;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.h0.close();
    }

    @Override // defpackage.zd8
    public final oa9 f() {
        return this.Y.X.f();
    }

    public final void j(tf0 tf0Var, long j, long j2) {
        pt7 pt7Var = tf0Var.X;
        pt7Var.getClass();
        while (true) {
            long j3 = pt7Var.c - pt7Var.b;
            if (j < j3) {
                break;
            }
            j -= j3;
            pt7Var = pt7Var.f;
            pt7Var.getClass();
        }
        while (j2 > 0) {
            int iMin = (int) Math.min(pt7Var.c - r6, j2);
            this.i0.update(pt7Var.a, (int) (pt7Var.b + j), iMin);
            j2 -= iMin;
            pt7Var = pt7Var.f;
            pt7Var.getClass();
            j = 0;
        }
    }
}
