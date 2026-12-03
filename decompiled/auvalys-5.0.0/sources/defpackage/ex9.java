package defpackage;

import java.io.EOFException;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ex9 {
    public final long a;
    public final vl1 b;
    public final byte[] c = new byte[65536];
    public long d;
    public int e;
    public long f;

    public ex9(long j, vl1 vl1Var) {
        this.a = j;
        this.b = vl1Var;
    }

    public final int a() throws EOFException {
        int iIntValue;
        long j = this.f;
        long j2 = this.d;
        byte[] bArr = this.c;
        if (j < j2 || j >= j2 + this.e) {
            long j3 = this.a;
            if (j >= j3) {
                throw new EOFException(um2.i("end of file at ", j));
            }
            this.d = j;
            this.e = 0;
            while (true) {
                int i = this.e;
                if (i < bArr.length) {
                    long j4 = this.d;
                    long j5 = i;
                    long j6 = j4 + j5;
                    if (j6 < j3) {
                        int iMin = (int) Math.min(bArr.length - j5, (j3 - j4) - j5);
                        vl1 vl1Var = this.b;
                        byte b = vl1Var.X;
                        Object obj = vl1Var.Y;
                        switch (b) {
                            case 6:
                                iIntValue = ((Number) ((yy0) obj).Y.j(Long.valueOf(j6), bArr, Integer.valueOf(i), Integer.valueOf(iMin))).intValue();
                                break;
                            default:
                                iIntValue = ((zy0) obj).readAt(j6, bArr, i, iMin);
                                break;
                        }
                        if (iIntValue > 0) {
                            this.e += iIntValue;
                        }
                    }
                }
            }
            if (this.e == 0) {
                throw new EOFException(um2.i("nothing read at ", this.f));
            }
        }
        long j7 = this.f;
        int i2 = bArr[(int) (j7 - this.d)] & 255;
        this.f = j7 + 1;
        return i2;
    }

    public final byte[] b(long j) throws fx9 {
        if (j > 1048576) {
            throw new fx9(fo0.p(j, "element of ", " bytes"));
        }
        int i = (int) j;
        byte[] bArr = new byte[i];
        for (int i2 = 0; i2 < i; i2++) {
            bArr[i2] = (byte) a();
        }
        return bArr;
    }

    public final long c() throws fx9, EOFException {
        int iA = a();
        int iNumberOfLeadingZeros = Integer.numberOfLeadingZeros(iA);
        int i = iNumberOfLeadingZeros - 23;
        if (iA == 0 || i > 4) {
            throw new fx9(um2.i("bad element id at ", this.f - 1));
        }
        long jA = iA;
        for (int i2 = 0; i2 < iNumberOfLeadingZeros - 24; i2++) {
            jA = (jA << 8) | a();
        }
        return jA;
    }

    public final long d() throws fx9, EOFException {
        int iA = a();
        if (iA == 0) {
            throw new fx9(um2.i("bad element size at ", this.f - 1));
        }
        int iNumberOfLeadingZeros = Integer.numberOfLeadingZeros(iA);
        int i = 255 >> (iNumberOfLeadingZeros - 23);
        long j = iA & i;
        boolean z = j == ((long) i);
        int i2 = iNumberOfLeadingZeros - 24;
        for (int i3 = 0; i3 < i2; i3++) {
            int iA2 = a();
            if (iA2 != 255) {
                z = false;
            }
            j = (j << 8) | iA2;
        }
        if (z) {
            return -1L;
        }
        return j;
    }

    public final long e(long j) throws fx9 {
        if (j > 8) {
            throw new fx9(fo0.p(j, "integer of ", " bytes"));
        }
        long jA = 0;
        for (int i = 0; i < ((int) j); i++) {
            jA = (jA << 8) | a();
        }
        return jA;
    }
}
