package defpackage;

import java.io.EOFException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.channels.ByteChannel;
import java.nio.charset.Charset;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class tf0 implements lg0, kg0, Cloneable, ByteChannel {
    public pt7 X;
    public long Y;

    @Override // defpackage.lg0
    public final InputStream A0() {
        return new sf0(this, (byte) 0);
    }

    public final void B(rf0 rf0Var) {
        rf0Var.getClass();
        byte[] bArr = b.a;
        if (rf0Var.X != null) {
            qi0.p("already attached to a buffer");
        } else {
            rf0Var.X = this;
            rf0Var.Y = true;
        }
    }

    @Override // defpackage.lg0
    public final void B0(tf0 tf0Var, long j) {
        long j2 = this.Y;
        if (j2 >= j) {
            tf0Var.m0(this, j);
        } else {
            tf0Var.m0(this, j2);
            throw new EOFException();
        }
    }

    public final void C0(int i) {
        pt7 pt7VarF0 = f0(2);
        byte[] bArr = pt7VarF0.a;
        int i2 = pt7VarF0.c;
        bArr[i2] = (byte) ((i >>> 8) & 255);
        bArr[i2 + 1] = (byte) (i & 255);
        pt7VarF0.c = i2 + 2;
        this.Y += 2;
    }

    @Override // defpackage.lg0
    public final String D(long j) throws EOFException {
        if (j < 0) {
            qi0.m(um2.i("limit < 0: ", j));
            return null;
        }
        long j2 = j != Long.MAX_VALUE ? j + 1 : Long.MAX_VALUE;
        long jS = s((byte) 10, 0L, j2);
        if (jS != -1) {
            return b.b(this, jS);
        }
        if (j2 < this.Y && p(j2 - 1) == 13 && p(j2) == 10) {
            return b.b(this, j2);
        }
        tf0 tf0Var = new tf0();
        j(tf0Var, 0L, Math.min(32L, this.Y));
        throw new EOFException("\\n not found: limit=" + Math.min(this.Y, j) + " content=" + tf0Var.m(tf0Var.Y).e() + (char) 8230);
    }

    public final void D0(int i, int i2, String str) {
        char cCharAt;
        str.getClass();
        if (i < 0) {
            qi0.m(u06.k(i, "beginIndex < 0: "));
            return;
        }
        if (i2 < i) {
            qi0.m(u06.j(i2, i, "endIndex < beginIndex: ", " < "));
            return;
        }
        if (i2 > str.length()) {
            qi0.l(str.length(), um2.n("endIndex > string.length: ", i2, " > "));
            return;
        }
        while (i < i2) {
            char cCharAt2 = str.charAt(i);
            if (cCharAt2 < 128) {
                pt7 pt7VarF0 = f0(1);
                byte[] bArr = pt7VarF0.a;
                int i3 = pt7VarF0.c - i;
                int iMin = Math.min(i2, 8192 - i3);
                int i4 = i + 1;
                bArr[i + i3] = (byte) cCharAt2;
                while (true) {
                    i = i4;
                    if (i >= iMin || (cCharAt = str.charAt(i)) >= 128) {
                        break;
                    }
                    i4 = i + 1;
                    bArr[i + i3] = (byte) cCharAt;
                }
                int i5 = pt7VarF0.c;
                int i6 = (i3 + i) - i5;
                pt7VarF0.c = i5 + i6;
                this.Y += i6;
            } else {
                if (cCharAt2 < 2048) {
                    pt7 pt7VarF02 = f0(2);
                    byte[] bArr2 = pt7VarF02.a;
                    int i7 = pt7VarF02.c;
                    bArr2[i7] = (byte) ((cCharAt2 >> 6) | 192);
                    bArr2[i7 + 1] = (byte) ((cCharAt2 & '?') | 128);
                    pt7VarF02.c = i7 + 2;
                    this.Y += 2;
                } else if (55296 <= cCharAt2 && cCharAt2 < 56320) {
                    int i8 = i + 1;
                    char cCharAt3 = i8 < i2 ? str.charAt(i8) : (char) 0;
                    if (56320 > cCharAt3 || cCharAt3 >= 57344) {
                        n0(63);
                        i = i8;
                    } else {
                        int i9 = (((cCharAt2 & 1023) << 10) | (cCharAt3 & 1023)) + 65536;
                        pt7 pt7VarF03 = f0(4);
                        byte[] bArr3 = pt7VarF03.a;
                        int i10 = pt7VarF03.c;
                        bArr3[i10] = (byte) ((i9 >> 18) | 240);
                        bArr3[i10 + 1] = (byte) (((i9 >> 12) & 63) | 128);
                        bArr3[i10 + 2] = (byte) (((i9 >> 6) & 63) | 128);
                        bArr3[i10 + 3] = (byte) ((i9 & 63) | 128);
                        pt7VarF03.c = i10 + 4;
                        this.Y += 4;
                        i += 2;
                    }
                } else if (56320 > cCharAt2 || cCharAt2 >= 57344) {
                    pt7 pt7VarF04 = f0(3);
                    byte[] bArr4 = pt7VarF04.a;
                    int i11 = pt7VarF04.c;
                    bArr4[i11] = (byte) ((cCharAt2 >> '\f') | 224);
                    bArr4[i11 + 1] = (byte) ((63 & (cCharAt2 >> 6)) | 128);
                    bArr4[i11 + 2] = (byte) ((cCharAt2 & '?') | 128);
                    pt7VarF04.c = i11 + 3;
                    this.Y += 3;
                } else {
                    n0(63);
                }
                i++;
            }
        }
    }

    public final byte[] E(long j) throws EOFException {
        if (j < 0 || j > 2147483647L) {
            qi0.m(um2.i("byteCount: ", j));
            return null;
        }
        if (this.Y < j) {
            throw new EOFException();
        }
        byte[] bArr = new byte[(int) j];
        readFully(bArr);
        return bArr;
    }

    public final void E0(String str) {
        str.getClass();
        D0(0, str.length(), str);
    }

    public final void F0(int i) {
        if (i < 128) {
            n0(i);
            return;
        }
        if (i < 2048) {
            pt7 pt7VarF0 = f0(2);
            byte[] bArr = pt7VarF0.a;
            int i2 = pt7VarF0.c;
            bArr[i2] = (byte) ((i >> 6) | 192);
            bArr[i2 + 1] = (byte) ((i & 63) | 128);
            pt7VarF0.c = i2 + 2;
            this.Y += 2;
            return;
        }
        if (55296 <= i && i < 57344) {
            n0(63);
            return;
        }
        if (i < 65536) {
            pt7 pt7VarF02 = f0(3);
            byte[] bArr2 = pt7VarF02.a;
            int i3 = pt7VarF02.c;
            bArr2[i3] = (byte) ((i >> 12) | 224);
            bArr2[i3 + 1] = (byte) (((i >> 6) & 63) | 128);
            bArr2[i3 + 2] = (byte) ((i & 63) | 128);
            pt7VarF02.c = i3 + 3;
            this.Y += 3;
            return;
        }
        if (i > 1114111) {
            qi0.n("Unexpected code point: 0x".concat(rr5.r0(i)));
            return;
        }
        pt7 pt7VarF03 = f0(4);
        byte[] bArr3 = pt7VarF03.a;
        int i4 = pt7VarF03.c;
        bArr3[i4] = (byte) ((i >> 18) | 240);
        bArr3[i4 + 1] = (byte) (((i >> 12) & 63) | 128);
        bArr3[i4 + 2] = (byte) (((i >> 6) & 63) | 128);
        bArr3[i4 + 3] = (byte) ((i & 63) | 128);
        pt7VarF03.c = i4 + 4;
        this.Y += 4;
    }

    public final short H() throws EOFException {
        short s = readShort();
        return (short) (((s & 255) << 8) | ((65280 & s) >>> 8));
    }

    @Override // defpackage.lg0
    public final long J(kg0 kg0Var) {
        long j = this.Y;
        if (j > 0) {
            kg0Var.m0(this, j);
        }
        return j;
    }

    public final String K(long j, Charset charset) throws EOFException {
        charset.getClass();
        if (j < 0 || j > 2147483647L) {
            qi0.m(um2.i("byteCount: ", j));
            return null;
        }
        if (this.Y < j) {
            throw new EOFException();
        }
        if (j == 0) {
            return "";
        }
        pt7 pt7Var = this.X;
        pt7Var.getClass();
        int i = pt7Var.b;
        if (i + j > pt7Var.c) {
            return new String(E(j), charset);
        }
        int i2 = (int) j;
        String str = new String(pt7Var.a, i, i2, charset);
        int i3 = pt7Var.b + i2;
        pt7Var.b = i3;
        this.Y -= j;
        if (i3 == pt7Var.c) {
            this.X = pt7Var.a();
            st7.a(pt7Var);
        }
        return str;
    }

    @Override // defpackage.zd8
    public final long M(tf0 tf0Var, long j) {
        tf0Var.getClass();
        if (j < 0) {
            qi0.m(um2.i("byteCount < 0: ", j));
            return 0L;
        }
        long j2 = this.Y;
        if (j2 == 0) {
            return -1L;
        }
        if (j > j2) {
            j = j2;
        }
        tf0Var.m0(this, j);
        return j;
    }

    public final String N() {
        return K(this.Y, cx0.a);
    }

    @Override // defpackage.kg0
    public final /* bridge */ /* synthetic */ kg0 Q(String str) {
        E0(str);
        return this;
    }

    @Override // defpackage.lg0
    public final String U(Charset charset) {
        charset.getClass();
        return K(this.Y, charset);
    }

    @Override // defpackage.kg0
    public final /* bridge */ /* synthetic */ kg0 V(ci0 ci0Var) {
        h0(ci0Var);
        return this;
    }

    @Override // defpackage.kg0
    public final /* bridge */ /* synthetic */ kg0 W(long j) {
        o0(j);
        return this;
    }

    @Override // defpackage.lg0
    public final boolean Z(long j) {
        return this.Y >= j;
    }

    public final ci0 b0(int i) {
        if (i == 0) {
            return ci0.h0;
        }
        rr5.z(this.Y, 0L, i);
        pt7 pt7Var = this.X;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        while (i3 < i) {
            pt7Var.getClass();
            int i5 = pt7Var.c;
            int i6 = pt7Var.b;
            if (i5 == i6) {
                throw new AssertionError("s.limit == s.pos");
            }
            i3 += i5 - i6;
            i4++;
            pt7Var = pt7Var.f;
        }
        byte[][] bArr = new byte[i4][];
        int[] iArr = new int[i4 * 2];
        pt7 pt7Var2 = this.X;
        int i7 = 0;
        while (i2 < i) {
            pt7Var2.getClass();
            bArr[i7] = pt7Var2.a;
            i2 += pt7Var2.c - pt7Var2.b;
            iArr[i7] = Math.min(i2, i);
            iArr[i7 + i4] = pt7Var2.b;
            pt7Var2.d = true;
            i7++;
            pt7Var2 = pt7Var2.f;
        }
        return new tt7(bArr, iArr);
    }

    public final Object clone() {
        tf0 tf0Var = new tf0();
        if (this.Y == 0) {
            return tf0Var;
        }
        pt7 pt7Var = this.X;
        pt7Var.getClass();
        pt7 pt7VarC = pt7Var.c();
        tf0Var.X = pt7VarC;
        pt7VarC.g = pt7VarC;
        pt7VarC.f = pt7VarC;
        for (pt7 pt7Var2 = pt7Var.f; pt7Var2 != pt7Var; pt7Var2 = pt7Var2.f) {
            pt7 pt7Var3 = pt7VarC.g;
            pt7Var3.getClass();
            pt7Var2.getClass();
            pt7Var3.b(pt7Var2.c());
        }
        tf0Var.Y = this.Y;
        return tf0Var;
    }

    public final long d() {
        long j = this.Y;
        if (j == 0) {
            return 0L;
        }
        pt7 pt7Var = this.X;
        pt7Var.getClass();
        pt7 pt7Var2 = pt7Var.g;
        pt7Var2.getClass();
        return (pt7Var2.c >= 8192 || !pt7Var2.e) ? j : j - (r2 - pt7Var2.b);
    }

    @Override // defpackage.lg0
    public final String d0() {
        return D(Long.MAX_VALUE);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tf0)) {
            return false;
        }
        long j = this.Y;
        tf0 tf0Var = (tf0) obj;
        if (j != tf0Var.Y) {
            return false;
        }
        if (j == 0) {
            return true;
        }
        pt7 pt7Var = this.X;
        pt7Var.getClass();
        pt7 pt7Var2 = tf0Var.X;
        pt7Var2.getClass();
        int i = pt7Var.b;
        int i2 = pt7Var2.b;
        long j2 = 0;
        while (j2 < this.Y) {
            long jMin = Math.min(pt7Var.c - i, pt7Var2.c - i2);
            long j3 = 0;
            while (j3 < jMin) {
                int i3 = i + 1;
                int i4 = i2 + 1;
                if (pt7Var.a[i] != pt7Var2.a[i2]) {
                    return false;
                }
                j3++;
                i = i3;
                i2 = i4;
            }
            if (i == pt7Var.c) {
                pt7Var = pt7Var.f;
                pt7Var.getClass();
                i = pt7Var.b;
            }
            if (i2 == pt7Var2.c) {
                pt7Var2 = pt7Var2.f;
                pt7Var2.getClass();
                i2 = pt7Var2.b;
            }
            j2 += jMin;
        }
        return true;
    }

    @Override // defpackage.zd8
    public final oa9 f() {
        return oa9.d;
    }

    public final pt7 f0(int i) {
        if (i < 1 || i > 8192) {
            qi0.n("unexpected capacity");
            return null;
        }
        pt7 pt7Var = this.X;
        if (pt7Var == null) {
            pt7 pt7VarB = st7.b();
            this.X = pt7VarB;
            pt7VarB.g = pt7VarB;
            pt7VarB.f = pt7VarB;
            return pt7VarB;
        }
        pt7 pt7Var2 = pt7Var.g;
        pt7Var2.getClass();
        if (pt7Var2.c + i <= 8192 && pt7Var2.e) {
            return pt7Var2;
        }
        pt7 pt7VarB2 = st7.b();
        pt7Var2.b(pt7VarB2);
        return pt7VarB2;
    }

    public final void g0(int i, byte[] bArr) {
        bArr.getClass();
        long j = i;
        rr5.z(bArr.length, 0L, j);
        int i2 = 0;
        while (i2 < i) {
            pt7 pt7VarF0 = f0(1);
            int iMin = Math.min(i - i2, 8192 - pt7VarF0.c);
            int i3 = i2 + iMin;
            rt.w0(pt7VarF0.c, i2, i3, bArr, pt7VarF0.a);
            pt7VarF0.c += iMin;
            i2 = i3;
        }
        this.Y += j;
    }

    public final void h0(ci0 ci0Var) {
        ci0Var.getClass();
        ci0Var.r(this, ci0Var.d());
    }

    public final int hashCode() {
        pt7 pt7Var = this.X;
        if (pt7Var == null) {
            return 0;
        }
        int i = 1;
        do {
            int i2 = pt7Var.c;
            for (int i3 = pt7Var.b; i3 < i2; i3++) {
                i = (i * 31) + pt7Var.a[i3];
            }
            pt7Var = pt7Var.f;
            pt7Var.getClass();
        } while (pt7Var != this.X);
        return i;
    }

    @Override // java.nio.channels.Channel
    public final boolean isOpen() {
        return true;
    }

    public final void j(tf0 tf0Var, long j, long j2) {
        tf0Var.getClass();
        long j3 = j;
        rr5.z(this.Y, j3, j2);
        if (j2 == 0) {
            return;
        }
        tf0Var.Y += j2;
        pt7 pt7Var = this.X;
        while (true) {
            pt7Var.getClass();
            long j4 = pt7Var.c - pt7Var.b;
            if (j3 < j4) {
                break;
            }
            j3 -= j4;
            pt7Var = pt7Var.f;
        }
        long j5 = j2;
        while (j5 > 0) {
            pt7Var.getClass();
            pt7 pt7VarC = pt7Var.c();
            int i = pt7VarC.b + ((int) j3);
            pt7VarC.b = i;
            pt7VarC.c = Math.min(i + ((int) j5), pt7VarC.c);
            pt7 pt7Var2 = tf0Var.X;
            if (pt7Var2 == null) {
                pt7VarC.g = pt7VarC;
                pt7VarC.f = pt7VarC;
                tf0Var.X = pt7VarC;
            } else {
                pt7 pt7Var3 = pt7Var2.g;
                pt7Var3.getClass();
                pt7Var3.b(pt7VarC);
            }
            j5 -= pt7VarC.c - pt7VarC.b;
            pt7Var = pt7Var.f;
            j3 = 0;
        }
    }

    public final long k0(zd8 zd8Var) {
        zd8Var.getClass();
        long j = 0;
        while (true) {
            long jM = zd8Var.M(this, 8192L);
            if (jM == -1) {
                return j;
            }
            j += jM;
        }
    }

    public final boolean l() {
        return this.Y == 0;
    }

    @Override // defpackage.lg0
    public final ci0 m(long j) throws EOFException {
        if (j < 0 || j > 2147483647L) {
            qi0.m(um2.i("byteCount: ", j));
            return null;
        }
        if (this.Y < j) {
            throw new EOFException();
        }
        if (j < 4096) {
            return new ci0(E(j));
        }
        ci0 ci0VarB0 = b0((int) j);
        skip(j);
        return ci0VarB0;
    }

    @Override // defpackage.c68
    public final void m0(tf0 tf0Var, long j) {
        pt7 pt7VarB;
        tf0Var.getClass();
        if (tf0Var == this) {
            qi0.n("source == this");
            return;
        }
        rr5.z(tf0Var.Y, 0L, j);
        while (j > 0) {
            pt7 pt7Var = tf0Var.X;
            pt7Var.getClass();
            int i = pt7Var.c;
            pt7 pt7Var2 = tf0Var.X;
            pt7Var2.getClass();
            long j2 = i - pt7Var2.b;
            int i2 = 0;
            if (j < j2) {
                pt7 pt7Var3 = this.X;
                pt7 pt7Var4 = pt7Var3 != null ? pt7Var3.g : null;
                if (pt7Var4 != null && pt7Var4.e) {
                    if ((pt7Var4.c + j) - (pt7Var4.d ? 0 : pt7Var4.b) <= 8192) {
                        pt7 pt7Var5 = tf0Var.X;
                        pt7Var5.getClass();
                        pt7Var5.d(pt7Var4, (int) j);
                        tf0Var.Y -= j;
                        this.Y += j;
                        return;
                    }
                }
                pt7 pt7Var6 = tf0Var.X;
                pt7Var6.getClass();
                int i3 = (int) j;
                if (i3 <= 0 || i3 > pt7Var6.c - pt7Var6.b) {
                    qi0.n("byteCount out of range");
                    return;
                }
                if (i3 >= 1024) {
                    pt7VarB = pt7Var6.c();
                } else {
                    pt7VarB = st7.b();
                    byte[] bArr = pt7Var6.a;
                    byte[] bArr2 = pt7VarB.a;
                    int i4 = pt7Var6.b;
                    rt.w0(0, i4, i4 + i3, bArr, bArr2);
                }
                pt7VarB.c = pt7VarB.b + i3;
                pt7Var6.b += i3;
                pt7 pt7Var7 = pt7Var6.g;
                pt7Var7.getClass();
                pt7Var7.b(pt7VarB);
                tf0Var.X = pt7VarB;
            }
            pt7 pt7Var8 = tf0Var.X;
            pt7Var8.getClass();
            long j3 = pt7Var8.c - pt7Var8.b;
            tf0Var.X = pt7Var8.a();
            pt7 pt7Var9 = this.X;
            if (pt7Var9 == null) {
                this.X = pt7Var8;
                pt7Var8.g = pt7Var8;
                pt7Var8.f = pt7Var8;
            } else {
                pt7 pt7Var10 = pt7Var9.g;
                pt7Var10.getClass();
                pt7Var10.b(pt7Var8);
                pt7 pt7Var11 = pt7Var8.g;
                if (pt7Var11 == pt7Var8) {
                    qi0.p("cannot compact");
                    return;
                }
                pt7Var11.getClass();
                if (pt7Var11.e) {
                    int i5 = pt7Var8.c - pt7Var8.b;
                    pt7 pt7Var12 = pt7Var8.g;
                    pt7Var12.getClass();
                    int i6 = 8192 - pt7Var12.c;
                    pt7 pt7Var13 = pt7Var8.g;
                    pt7Var13.getClass();
                    if (!pt7Var13.d) {
                        pt7 pt7Var14 = pt7Var8.g;
                        pt7Var14.getClass();
                        i2 = pt7Var14.b;
                    }
                    if (i5 <= i6 + i2) {
                        pt7 pt7Var15 = pt7Var8.g;
                        pt7Var15.getClass();
                        pt7Var8.d(pt7Var15, i5);
                        pt7Var8.a();
                        st7.a(pt7Var8);
                    }
                }
            }
            tf0Var.Y -= j3;
            this.Y += j3;
            j -= j3;
        }
    }

    public final void n0(int i) {
        pt7 pt7VarF0 = f0(1);
        byte[] bArr = pt7VarF0.a;
        int i2 = pt7VarF0.c;
        pt7VarF0.c = i2 + 1;
        bArr[i2] = (byte) i;
        this.Y++;
    }

    public final void o0(long j) {
        if (j == 0) {
            n0(48);
            return;
        }
        long j2 = (j >>> 1) | j;
        long j3 = j2 | (j2 >>> 2);
        long j4 = j3 | (j3 >>> 4);
        long j5 = j4 | (j4 >>> 8);
        long j6 = j5 | (j5 >>> 16);
        long j7 = j6 | (j6 >>> 32);
        long j8 = j7 - ((j7 >>> 1) & 6148914691236517205L);
        long j9 = ((j8 >>> 2) & 3689348814741910323L) + (j8 & 3689348814741910323L);
        long j10 = ((j9 >>> 4) + j9) & 1085102592571150095L;
        long j11 = j10 + (j10 >>> 8);
        long j12 = j11 + (j11 >>> 16);
        int i = (int) ((((j12 & 63) + ((j12 >>> 32) & 63)) + 3) / 4);
        pt7 pt7VarF0 = f0(i);
        byte[] bArr = pt7VarF0.a;
        int i2 = pt7VarF0.c;
        for (int i3 = (i2 + i) - 1; i3 >= i2; i3--) {
            bArr[i3] = b.a[(int) (15 & j)];
            j >>>= 4;
        }
        pt7VarF0.c += i;
        this.Y += i;
    }

    public final byte p(long j) {
        rr5.z(this.Y, j, 1L);
        pt7 pt7Var = this.X;
        pt7Var.getClass();
        long j2 = this.Y;
        if (j2 - j < j) {
            while (j2 > j) {
                pt7Var = pt7Var.g;
                pt7Var.getClass();
                j2 -= pt7Var.c - pt7Var.b;
            }
            return pt7Var.a[(int) ((pt7Var.b + j) - j2)];
        }
        long j3 = 0;
        while (true) {
            int i = pt7Var.c;
            int i2 = pt7Var.b;
            long j4 = (i - i2) + j3;
            if (j4 > j) {
                return pt7Var.a[(int) ((i2 + j) - j3)];
            }
            pt7Var = pt7Var.f;
            pt7Var.getClass();
            j3 = j4;
        }
    }

    @Override // defpackage.lg0
    public final a77 peek() {
        return new a77(new sa6(this));
    }

    @Override // defpackage.lg0
    public final byte[] r() {
        return E(this.Y);
    }

    public final int read(byte[] bArr, int i, int i2) {
        bArr.getClass();
        rr5.z(bArr.length, i, i2);
        pt7 pt7Var = this.X;
        if (pt7Var == null) {
            return -1;
        }
        int iMin = Math.min(i2, pt7Var.c - pt7Var.b);
        byte[] bArr2 = pt7Var.a;
        int i3 = pt7Var.b;
        rt.w0(i, i3, i3 + iMin, bArr2, bArr);
        int i4 = pt7Var.b + iMin;
        pt7Var.b = i4;
        this.Y -= iMin;
        if (i4 == pt7Var.c) {
            this.X = pt7Var.a();
            st7.a(pt7Var);
        }
        return iMin;
    }

    @Override // defpackage.lg0
    public final byte readByte() throws EOFException {
        if (this.Y == 0) {
            throw new EOFException();
        }
        pt7 pt7Var = this.X;
        pt7Var.getClass();
        int i = pt7Var.b;
        int i2 = pt7Var.c;
        int i3 = i + 1;
        byte b = pt7Var.a[i];
        this.Y--;
        if (i3 != i2) {
            pt7Var.b = i3;
            return b;
        }
        this.X = pt7Var.a();
        st7.a(pt7Var);
        return b;
    }

    @Override // defpackage.lg0
    public final void readFully(byte[] bArr) {
        bArr.getClass();
        int i = 0;
        while (i < bArr.length) {
            int i2 = read(bArr, i, bArr.length - i);
            if (i2 == -1) {
                throw new EOFException();
            }
            i += i2;
        }
    }

    @Override // defpackage.lg0
    public final int readInt() {
        if (this.Y < 4) {
            throw new EOFException();
        }
        pt7 pt7Var = this.X;
        pt7Var.getClass();
        int i = pt7Var.b;
        int i2 = pt7Var.c;
        if (i2 - i < 4) {
            return (readByte() & 255) | ((readByte() & 255) << 24) | ((readByte() & 255) << 16) | ((readByte() & 255) << 8);
        }
        byte[] bArr = pt7Var.a;
        int i3 = i + 3;
        int i4 = ((bArr[i + 1] & 255) << 16) | ((bArr[i] & 255) << 24) | ((bArr[i + 2] & 255) << 8);
        int i5 = i + 4;
        int i6 = (bArr[i3] & 255) | i4;
        this.Y -= 4;
        if (i5 != i2) {
            pt7Var.b = i5;
            return i6;
        }
        this.X = pt7Var.a();
        st7.a(pt7Var);
        return i6;
    }

    @Override // defpackage.lg0
    public final long readLong() {
        if (this.Y < 8) {
            throw new EOFException();
        }
        pt7 pt7Var = this.X;
        pt7Var.getClass();
        int i = pt7Var.b;
        int i2 = pt7Var.c;
        if (i2 - i < 8) {
            return ((readInt() & 4294967295L) << 32) | (4294967295L & readInt());
        }
        byte[] bArr = pt7Var.a;
        int i3 = i + 7;
        long j = ((bArr[i] & 255) << 56) | ((bArr[i + 1] & 255) << 48) | ((bArr[i + 2] & 255) << 40) | ((bArr[i + 3] & 255) << 32) | ((bArr[i + 4] & 255) << 24) | ((bArr[i + 5] & 255) << 16) | ((bArr[i + 6] & 255) << 8);
        int i4 = i + 8;
        long j2 = j | (bArr[i3] & 255);
        this.Y -= 8;
        if (i4 != i2) {
            pt7Var.b = i4;
            return j2;
        }
        this.X = pt7Var.a();
        st7.a(pt7Var);
        return j2;
    }

    @Override // defpackage.lg0
    public final short readShort() throws EOFException {
        if (this.Y < 2) {
            throw new EOFException();
        }
        pt7 pt7Var = this.X;
        pt7Var.getClass();
        int i = pt7Var.b;
        int i2 = pt7Var.c;
        if (i2 - i < 2) {
            return (short) ((readByte() & 255) | ((readByte() & 255) << 8));
        }
        byte[] bArr = pt7Var.a;
        int i3 = i + 1;
        int i4 = (bArr[i] & 255) << 8;
        int i5 = i + 2;
        int i6 = (bArr[i3] & 255) | i4;
        this.Y -= 2;
        if (i5 == i2) {
            this.X = pt7Var.a();
            st7.a(pt7Var);
        } else {
            pt7Var.b = i5;
        }
        return (short) i6;
    }

    public final long s(byte b, long j, long j2) {
        pt7 pt7Var;
        long j3 = 0;
        if (0 > j || j > j2) {
            StringBuilder sb = new StringBuilder("size=");
            sb.append(this.Y);
            u06.B(sb, " fromIndex=", j, " toIndex=");
            sb.append(j2);
            throw new IllegalArgumentException(sb.toString().toString());
        }
        long j4 = this.Y;
        if (j2 > j4) {
            j2 = j4;
        }
        if (j == j2 || (pt7Var = this.X) == null) {
            return -1L;
        }
        if (j4 - j < j) {
            while (j4 > j) {
                pt7Var = pt7Var.g;
                pt7Var.getClass();
                j4 -= pt7Var.c - pt7Var.b;
            }
            while (j4 < j2) {
                byte[] bArr = pt7Var.a;
                int iMin = (int) Math.min(pt7Var.c, (pt7Var.b + j2) - j4);
                for (int i = (int) ((pt7Var.b + j) - j4); i < iMin; i++) {
                    if (bArr[i] == b) {
                        return (i - pt7Var.b) + j4;
                    }
                }
                j4 += pt7Var.c - pt7Var.b;
                pt7Var = pt7Var.f;
                pt7Var.getClass();
                j = j4;
            }
            return -1L;
        }
        while (true) {
            long j5 = (pt7Var.c - pt7Var.b) + j3;
            if (j5 > j) {
                break;
            }
            pt7Var = pt7Var.f;
            pt7Var.getClass();
            j3 = j5;
        }
        while (j3 < j2) {
            byte[] bArr2 = pt7Var.a;
            int iMin2 = (int) Math.min(pt7Var.c, (pt7Var.b + j2) - j3);
            for (int i2 = (int) ((pt7Var.b + j) - j3); i2 < iMin2; i2++) {
                if (bArr2[i2] == b) {
                    return (i2 - pt7Var.b) + j3;
                }
            }
            j3 += pt7Var.c - pt7Var.b;
            pt7Var = pt7Var.f;
            pt7Var.getClass();
            j = j3;
        }
        return -1L;
    }

    @Override // defpackage.lg0
    public final void skip(long j) {
        while (j > 0) {
            pt7 pt7Var = this.X;
            if (pt7Var == null) {
                throw new EOFException();
            }
            int iMin = (int) Math.min(j, pt7Var.c - pt7Var.b);
            long j2 = iMin;
            this.Y -= j2;
            j -= j2;
            int i = pt7Var.b + iMin;
            pt7Var.b = i;
            if (i == pt7Var.c) {
                this.X = pt7Var.a();
                st7.a(pt7Var);
            }
        }
    }

    public final String toString() {
        long j = this.Y;
        if (j <= 2147483647L) {
            return b0((int) j).toString();
        }
        throw new IllegalStateException(("size > Int.MAX_VALUE: " + this.Y).toString());
    }

    @Override // defpackage.lg0
    public final int v(i26 i26Var) {
        i26Var.getClass();
        int iC = b.c(this, i26Var, false);
        if (iC == -1) {
            return -1;
        }
        skip(i26Var.X[iC].d());
        return iC;
    }

    @Override // defpackage.lg0
    public final void v0(long j) throws EOFException {
        if (this.Y < j) {
            throw new EOFException();
        }
    }

    public final long w(ci0 ci0Var) {
        int i;
        int i2;
        ci0Var.getClass();
        pt7 pt7Var = this.X;
        if (pt7Var == null) {
            return -1L;
        }
        long j = this.Y;
        long j2 = 0;
        if (j < 0) {
            while (j > 0) {
                pt7Var = pt7Var.g;
                pt7Var.getClass();
                j -= pt7Var.c - pt7Var.b;
            }
            if (ci0Var.d() == 2) {
                byte bI = ci0Var.i(0);
                byte bI2 = ci0Var.i(1);
                while (j < this.Y) {
                    byte[] bArr = pt7Var.a;
                    i = (int) ((pt7Var.b + j2) - j);
                    int i3 = pt7Var.c;
                    while (i < i3) {
                        byte b = bArr[i];
                        if (b == bI || b == bI2) {
                            i2 = pt7Var.b;
                        } else {
                            i++;
                        }
                    }
                    j2 = (pt7Var.c - pt7Var.b) + j;
                    pt7Var = pt7Var.f;
                    pt7Var.getClass();
                    j = j2;
                }
                return -1L;
            }
            byte[] bArrH = ci0Var.h();
            while (j < this.Y) {
                byte[] bArr2 = pt7Var.a;
                i = (int) ((pt7Var.b + j2) - j);
                int i4 = pt7Var.c;
                while (i < i4) {
                    byte b2 = bArr2[i];
                    for (byte b3 : bArrH) {
                        if (b2 == b3) {
                            i2 = pt7Var.b;
                        }
                    }
                    i++;
                }
                j2 = (pt7Var.c - pt7Var.b) + j;
                pt7Var = pt7Var.f;
                pt7Var.getClass();
                j = j2;
            }
            return -1L;
        }
        j = 0;
        while (true) {
            long j3 = (pt7Var.c - pt7Var.b) + j;
            if (j3 > 0) {
                break;
            }
            pt7Var = pt7Var.f;
            pt7Var.getClass();
            j = j3;
        }
        if (ci0Var.d() == 2) {
            byte bI3 = ci0Var.i(0);
            byte bI4 = ci0Var.i(1);
            while (j < this.Y) {
                byte[] bArr3 = pt7Var.a;
                i = (int) ((pt7Var.b + j2) - j);
                int i5 = pt7Var.c;
                while (i < i5) {
                    byte b4 = bArr3[i];
                    if (b4 == bI3 || b4 == bI4) {
                        i2 = pt7Var.b;
                    } else {
                        i++;
                    }
                }
                j2 = (pt7Var.c - pt7Var.b) + j;
                pt7Var = pt7Var.f;
                pt7Var.getClass();
                j = j2;
            }
            return -1L;
        }
        byte[] bArrH2 = ci0Var.h();
        while (j < this.Y) {
            byte[] bArr4 = pt7Var.a;
            i = (int) ((pt7Var.b + j2) - j);
            int i6 = pt7Var.c;
            while (i < i6) {
                byte b5 = bArr4[i];
                for (byte b6 : bArrH2) {
                    if (b5 == b6) {
                        i2 = pt7Var.b;
                    }
                }
                i++;
            }
            j2 = (pt7Var.c - pt7Var.b) + j;
            pt7Var = pt7Var.f;
            pt7Var.getClass();
            j = j2;
        }
        return -1L;
        return (i - i2) + j;
    }

    @Override // java.nio.channels.WritableByteChannel
    public final int write(ByteBuffer byteBuffer) {
        byteBuffer.getClass();
        int iRemaining = byteBuffer.remaining();
        int i = iRemaining;
        while (i > 0) {
            pt7 pt7VarF0 = f0(1);
            int iMin = Math.min(i, 8192 - pt7VarF0.c);
            byteBuffer.get(pt7VarF0.a, pt7VarF0.c, iMin);
            i -= iMin;
            pt7VarF0.c += iMin;
        }
        this.Y += iRemaining;
        return iRemaining;
    }

    @Override // defpackage.kg0
    public final /* bridge */ /* synthetic */ kg0 writeByte(int i) {
        n0(i);
        return this;
    }

    @Override // defpackage.kg0
    public final /* bridge */ /* synthetic */ kg0 writeInt(int i) {
        x0(i);
        return this;
    }

    @Override // defpackage.kg0
    public final /* bridge */ /* synthetic */ kg0 writeShort(int i) {
        C0(i);
        return this;
    }

    public final void x0(int i) {
        pt7 pt7VarF0 = f0(4);
        byte[] bArr = pt7VarF0.a;
        int i2 = pt7VarF0.c;
        bArr[i2] = (byte) ((i >>> 24) & 255);
        bArr[i2 + 1] = (byte) ((i >>> 16) & 255);
        bArr[i2 + 2] = (byte) ((i >>> 8) & 255);
        bArr[i2 + 3] = (byte) (i & 255);
        pt7VarF0.c = i2 + 4;
        this.Y += 4;
    }

    public final boolean y(long j, ci0 ci0Var) {
        pt7 pt7Var;
        long j2;
        long j3;
        long j4 = j;
        ci0Var.getClass();
        int iD = ci0Var.d();
        if (iD >= 0 && j4 >= 0) {
            long j5 = iD;
            if (j4 + j5 <= this.Y && iD <= ci0Var.d()) {
                if (iD == 0) {
                    return true;
                }
                byte[] bArr = b.a;
                long j6 = j4 + 1;
                rr5.z(ci0Var.d(), 0L, j5);
                if (iD <= 0) {
                    qi0.n("byteCount == 0");
                    return false;
                }
                if (j4 < 0) {
                    qi0.m(um2.i("fromIndex < 0: ", j4));
                    return false;
                }
                if (j4 > j6) {
                    StringBuilder sbM = um2.m(j4, "fromIndex > toIndex: ", " > ");
                    sbM.append(j6);
                    throw new IllegalArgumentException(sbM.toString().toString());
                }
                long j7 = this.Y;
                if (j6 > j7) {
                    j6 = j7;
                }
                if (j4 == j6 || (pt7Var = this.X) == null) {
                    j3 = -1;
                    j2 = -1;
                } else if (j7 - j4 < j4) {
                    while (j7 > j4) {
                        pt7Var = pt7Var.g;
                        pt7Var.getClass();
                        j7 -= pt7Var.c - pt7Var.b;
                    }
                    j2 = -1;
                    byte[] bArrH = ci0Var.h();
                    byte b = bArrH[0];
                    long jMin = Math.min(j6, (this.Y - j5) + 1);
                    loop1: while (j7 < jMin) {
                        byte[] bArr2 = pt7Var.a;
                        int iMin = (int) Math.min(pt7Var.c, (pt7Var.b + jMin) - j7);
                        for (int i = (int) ((pt7Var.b + j4) - j7); i < iMin; i++) {
                            if (bArr2[i] == b && b.a(pt7Var, i + 1, bArrH, 1, iD)) {
                                j3 = (i - pt7Var.b) + j7;
                                break loop1;
                            }
                        }
                        j7 += pt7Var.c - pt7Var.b;
                        pt7Var = pt7Var.f;
                        pt7Var.getClass();
                        j4 = j7;
                    }
                    j3 = j2;
                } else {
                    j2 = -1;
                    long j8 = 0;
                    while (true) {
                        long j9 = j8 + (pt7Var.c - pt7Var.b);
                        if (j9 > j4) {
                            break;
                        }
                        pt7Var = pt7Var.f;
                        pt7Var.getClass();
                        j8 = j9;
                    }
                    byte[] bArrH2 = ci0Var.h();
                    byte b2 = bArrH2[0];
                    long jMin2 = Math.min(j6, (this.Y - j5) + 1);
                    loop4: while (j8 < jMin2) {
                        byte[] bArr3 = pt7Var.a;
                        int iMin2 = (int) Math.min(pt7Var.c, (pt7Var.b + jMin2) - j8);
                        for (int i2 = (int) ((pt7Var.b + j4) - j8); i2 < iMin2; i2++) {
                            if (bArr3[i2] == b2 && b.a(pt7Var, i2 + 1, bArrH2, 1, iD)) {
                                j3 = (i2 - pt7Var.b) + j8;
                                break loop4;
                            }
                        }
                        j8 += pt7Var.c - pt7Var.b;
                        pt7Var = pt7Var.f;
                        pt7Var.getClass();
                        j4 = j8;
                    }
                    j3 = j2;
                }
                return j3 != j2;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00a2 A[EDGE_INSN: B:44:0x00a2->B:38:0x00a2 BREAK  A[LOOP:0: B:5:0x000c->B:46:?], SYNTHETIC] */
    @Override // defpackage.lg0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long y0() throws EOFException {
        int i;
        if (this.Y == 0) {
            throw new EOFException();
        }
        int i2 = 0;
        boolean z = false;
        long j = 0;
        do {
            pt7 pt7Var = this.X;
            pt7Var.getClass();
            byte[] bArr = pt7Var.a;
            int i3 = pt7Var.b;
            int i4 = pt7Var.c;
            while (i3 < i4) {
                byte b = bArr[i3];
                if (b >= 48 && b <= 57) {
                    i = b - 48;
                } else if (b >= 97 && b <= 102) {
                    i = b - 87;
                } else if (b < 65 || b > 70) {
                    z = true;
                    if (i2 == 0) {
                        char[] cArr = ah.a;
                        throw new NumberFormatException("Expected leading [0-9a-fA-F] character but was 0x".concat(new String(new char[]{cArr[(b >> 4) & 15], cArr[b & 15]})));
                    }
                    if (i3 != i4) {
                        this.X = pt7Var.a();
                        st7.a(pt7Var);
                    } else {
                        pt7Var.b = i3;
                    }
                    if (!z) {
                        break;
                    }
                } else {
                    i = b - 55;
                }
                if (((-1152921504606846976L) & j) != 0) {
                    tf0 tf0Var = new tf0();
                    tf0Var.o0(j);
                    tf0Var.n0(b);
                    throw new NumberFormatException("Number too large: ".concat(tf0Var.N()));
                }
                j = (j << 4) | i;
                i3++;
                i2++;
            }
            if (i3 != i4) {
            }
            if (!z) {
            }
        } while (this.X != null);
        this.Y -= i2;
        return j;
    }

    @Override // defpackage.lg0
    public final String z() {
        long jS = s((byte) 10, 0L, Long.MAX_VALUE);
        if (jS != -1) {
            return b.b(this, jS);
        }
        long j = this.Y;
        if (j != 0) {
            return K(j, cx0.a);
        }
        return null;
    }

    @Override // defpackage.lg0
    public final tf0 c() {
        return this;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable, java.nio.channels.Channel, defpackage.c68
    public final void close() {
    }

    @Override // defpackage.kg0, defpackage.c68, java.io.Flushable
    public final void flush() {
    }

    @Override // defpackage.kg0
    public final kg0 o() {
        return this;
    }

    @Override // defpackage.kg0
    public final kg0 write(byte[] bArr) {
        g0(bArr.length, bArr);
        return this;
    }

    @Override // java.nio.channels.ReadableByteChannel
    public final int read(ByteBuffer byteBuffer) {
        byteBuffer.getClass();
        pt7 pt7Var = this.X;
        if (pt7Var == null) {
            return -1;
        }
        int iMin = Math.min(byteBuffer.remaining(), pt7Var.c - pt7Var.b);
        byteBuffer.put(pt7Var.a, pt7Var.b, iMin);
        int i = pt7Var.b + iMin;
        pt7Var.b = i;
        this.Y -= iMin;
        if (i == pt7Var.c) {
            this.X = pt7Var.a();
            st7.a(pt7Var);
        }
        return iMin;
    }
}
