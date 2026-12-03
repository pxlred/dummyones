package defpackage;

import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class a77 implements lg0 {
    public final zd8 X;
    public final tf0 Y;
    public boolean Z;

    public a77(zd8 zd8Var) {
        zd8Var.getClass();
        this.X = zd8Var;
        this.Y = new tf0();
    }

    @Override // defpackage.lg0
    public final InputStream A0() {
        return new sf0(this, (byte) 1);
    }

    @Override // defpackage.lg0
    public final void B0(tf0 tf0Var, long j) throws EOFException {
        tf0 tf0Var2 = this.Y;
        try {
            v0(j);
            tf0Var2.B0(tf0Var, j);
        } catch (EOFException e) {
            tf0Var.k0(tf0Var2);
            throw e;
        }
    }

    @Override // defpackage.lg0
    public final String D(long j) throws EOFException {
        if (j < 0) {
            qi0.m(um2.i("limit < 0: ", j));
            return null;
        }
        long j2 = j == Long.MAX_VALUE ? Long.MAX_VALUE : j + 1;
        long j3 = j((byte) 10, 0L, j2);
        tf0 tf0Var = this.Y;
        if (j3 != -1) {
            return b.b(tf0Var, j3);
        }
        if (j2 < Long.MAX_VALUE && Z(j2) && tf0Var.p(j2 - 1) == 13 && Z(j2 + 1) && tf0Var.p(j2) == 10) {
            return b.b(tf0Var, j2);
        }
        tf0 tf0Var2 = new tf0();
        tf0Var.j(tf0Var2, 0L, Math.min(32L, tf0Var.Y));
        throw new EOFException("\\n not found: limit=" + Math.min(tf0Var.Y, j) + " content=" + tf0Var2.m(tf0Var2.Y).e() + (char) 8230);
    }

    @Override // defpackage.lg0
    public final long J(kg0 kg0Var) {
        tf0 tf0Var;
        long j = 0;
        while (true) {
            zd8 zd8Var = this.X;
            tf0Var = this.Y;
            if (zd8Var.M(tf0Var, 8192L) == -1) {
                break;
            }
            long jD = tf0Var.d();
            if (jD > 0) {
                j += jD;
                kg0Var.m0(tf0Var, jD);
            }
        }
        long j2 = tf0Var.Y;
        if (j2 <= 0) {
            return j;
        }
        long j3 = j + j2;
        kg0Var.m0(tf0Var, j2);
        return j3;
    }

    @Override // defpackage.zd8
    public final long M(tf0 tf0Var, long j) {
        tf0Var.getClass();
        if (j < 0) {
            qi0.m(um2.i("byteCount < 0: ", j));
            return 0L;
        }
        if (this.Z) {
            qi0.p("closed");
            return 0L;
        }
        tf0 tf0Var2 = this.Y;
        if (tf0Var2.Y == 0) {
            if (j == 0) {
                return 0L;
            }
            if (this.X.M(tf0Var2, 8192L) == -1) {
                return -1L;
            }
        }
        return tf0Var2.M(tf0Var, Math.min(j, tf0Var2.Y));
    }

    @Override // defpackage.lg0
    public final String U(Charset charset) {
        zd8 zd8Var = this.X;
        tf0 tf0Var = this.Y;
        tf0Var.k0(zd8Var);
        return tf0Var.K(tf0Var.Y, charset);
    }

    @Override // defpackage.lg0
    public final boolean Z(long j) {
        tf0 tf0Var;
        if (j < 0) {
            qi0.m(um2.i("byteCount < 0: ", j));
            return false;
        }
        if (this.Z) {
            qi0.p("closed");
            return false;
        }
        do {
            tf0Var = this.Y;
            if (tf0Var.Y >= j) {
                return true;
            }
        } while (this.X.M(tf0Var, 8192L) != -1);
        return false;
    }

    @Override // defpackage.lg0
    public final tf0 c() {
        return this.Y;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable, java.nio.channels.Channel
    public final void close() throws IOException {
        if (this.Z) {
            return;
        }
        this.Z = true;
        this.X.close();
        tf0 tf0Var = this.Y;
        tf0Var.skip(tf0Var.Y);
    }

    public final boolean d() {
        if (this.Z) {
            qi0.p("closed");
            return false;
        }
        tf0 tf0Var = this.Y;
        return tf0Var.l() && this.X.M(tf0Var, 8192L) == -1;
    }

    @Override // defpackage.lg0
    public final String d0() {
        return D(Long.MAX_VALUE);
    }

    @Override // defpackage.zd8
    public final oa9 f() {
        return this.X.f();
    }

    @Override // java.nio.channels.Channel
    public final boolean isOpen() {
        return !this.Z;
    }

    public final long j(byte b, long j, long j2) {
        if (this.Z) {
            qi0.p("closed");
            return 0L;
        }
        if (0 > j2) {
            qi0.m(um2.i("fromIndex=0 toIndex=", j2));
            return 0L;
        }
        long jMax = 0;
        while (jMax < j2) {
            tf0 tf0Var = this.Y;
            byte b2 = b;
            long j3 = j2;
            long jS = tf0Var.s(b2, jMax, j3);
            if (jS != -1) {
                return jS;
            }
            long j4 = tf0Var.Y;
            if (j4 >= j3 || this.X.M(tf0Var, 8192L) == -1) {
                break;
            }
            jMax = Math.max(jMax, j4);
            b = b2;
            j2 = j3;
        }
        return -1L;
    }

    public final int l() throws EOFException {
        v0(4L);
        int i = this.Y.readInt();
        return ((i & 255) << 24) | (((-16777216) & i) >>> 24) | ((16711680 & i) >>> 8) | ((65280 & i) << 8);
    }

    @Override // defpackage.lg0
    public final ci0 m(long j) throws EOFException {
        v0(j);
        return this.Y.m(j);
    }

    public final long p() throws EOFException {
        v0(8L);
        long j = this.Y.readLong();
        return ((j & 255) << 56) | (((-72057594037927936L) & j) >>> 56) | ((71776119061217280L & j) >>> 40) | ((280375465082880L & j) >>> 24) | ((1095216660480L & j) >>> 8) | ((4278190080L & j) << 8) | ((16711680 & j) << 24) | ((65280 & j) << 40);
    }

    @Override // defpackage.lg0
    public final a77 peek() {
        return new a77(new sa6(this));
    }

    @Override // defpackage.lg0
    public final byte[] r() {
        zd8 zd8Var = this.X;
        tf0 tf0Var = this.Y;
        tf0Var.k0(zd8Var);
        return tf0Var.E(tf0Var.Y);
    }

    @Override // java.nio.channels.ReadableByteChannel
    public final int read(ByteBuffer byteBuffer) {
        byteBuffer.getClass();
        tf0 tf0Var = this.Y;
        if (tf0Var.Y == 0 && this.X.M(tf0Var, 8192L) == -1) {
            return -1;
        }
        return tf0Var.read(byteBuffer);
    }

    @Override // defpackage.lg0
    public final byte readByte() throws EOFException {
        v0(1L);
        return this.Y.readByte();
    }

    @Override // defpackage.lg0
    public final void readFully(byte[] bArr) throws EOFException {
        tf0 tf0Var = this.Y;
        bArr.getClass();
        try {
            v0(bArr.length);
            tf0Var.readFully(bArr);
        } catch (EOFException e) {
            int i = 0;
            while (true) {
                long j = tf0Var.Y;
                if (j <= 0) {
                    throw e;
                }
                int i2 = tf0Var.read(bArr, i, (int) j);
                if (i2 == -1) {
                    throw new AssertionError();
                }
                i += i2;
            }
        }
    }

    @Override // defpackage.lg0
    public final int readInt() throws EOFException {
        v0(4L);
        return this.Y.readInt();
    }

    @Override // defpackage.lg0
    public final long readLong() throws EOFException {
        v0(8L);
        return this.Y.readLong();
    }

    @Override // defpackage.lg0
    public final short readShort() throws EOFException {
        v0(2L);
        return this.Y.readShort();
    }

    public final short s() throws EOFException {
        v0(2L);
        return this.Y.H();
    }

    @Override // defpackage.lg0
    public final void skip(long j) throws EOFException {
        if (this.Z) {
            qi0.p("closed");
            return;
        }
        while (j > 0) {
            tf0 tf0Var = this.Y;
            if (tf0Var.Y == 0 && this.X.M(tf0Var, 8192L) == -1) {
                throw new EOFException();
            }
            long jMin = Math.min(j, tf0Var.Y);
            tf0Var.skip(jMin);
            j -= jMin;
        }
    }

    public final String toString() {
        return "buffer(" + this.X + ')';
    }

    @Override // defpackage.lg0
    public final int v(i26 i26Var) {
        i26Var.getClass();
        if (this.Z) {
            qi0.p("closed");
            return 0;
        }
        while (true) {
            tf0 tf0Var = this.Y;
            int iC = b.c(tf0Var, i26Var, true);
            if (iC != -2) {
                if (iC != -1) {
                    tf0Var.skip(i26Var.X[iC].d());
                    return iC;
                }
            } else if (this.X.M(tf0Var, 8192L) == -1) {
                break;
            }
        }
        return -1;
    }

    @Override // defpackage.lg0
    public final void v0(long j) throws EOFException {
        if (!Z(j)) {
            throw new EOFException();
        }
    }

    public final String w(long j) throws EOFException {
        v0(j);
        return this.Y.K(j, cx0.a);
    }

    @Override // defpackage.lg0
    public final long y0() throws EOFException {
        tf0 tf0Var;
        byte bP;
        v0(1L);
        int i = 0;
        while (true) {
            int i2 = i + 1;
            boolean Z = Z(i2);
            tf0Var = this.Y;
            if (!Z) {
                break;
            }
            bP = tf0Var.p(i);
            if ((bP < 48 || bP > 57) && ((bP < 97 || bP > 102) && (bP < 65 || bP > 70))) {
                break;
            }
            i = i2;
        }
        if (i == 0) {
            y76.q(16);
            String string = Integer.toString(bP, 16);
            string.getClass();
            throw new NumberFormatException("Expected leading [0-9a-fA-F] character but was 0x".concat(string));
        }
        return tf0Var.y0();
    }

    @Override // defpackage.lg0
    public final String z() {
        long j = j((byte) 10, 0L, Long.MAX_VALUE);
        tf0 tf0Var = this.Y;
        if (j != -1) {
            return b.b(tf0Var, j);
        }
        long j2 = tf0Var.Y;
        if (j2 != 0) {
            return w(j2);
        }
        return null;
    }
}
