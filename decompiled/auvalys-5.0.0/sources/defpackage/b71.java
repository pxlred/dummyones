package defpackage;

import java.util.Arrays;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class b71 extends d71 {
    public final byte[] Z;
    public int h0;
    public int i0;
    public int j0;
    public final int k0;
    public int l0;
    public int m0 = Integer.MAX_VALUE;

    public b71(byte[] bArr, int i, int i2, boolean z) {
        this.Z = bArr;
        this.h0 = i2 + i;
        this.j0 = i;
        this.k0 = i;
    }

    @Override // defpackage.d71
    public final int A() {
        return G();
    }

    @Override // defpackage.d71
    public final long B() {
        return H();
    }

    @Override // defpackage.d71
    public final boolean C(int i) throws cu3 {
        int i2 = i & 7;
        int i3 = 0;
        if (i2 != 0) {
            if (i2 == 1) {
                K(8);
                return true;
            }
            if (i2 == 2) {
                K(G());
                return true;
            }
            if (i2 == 3) {
                D();
                a(((i >>> 3) << 3) | 4);
                return true;
            }
            if (i2 == 4) {
                return false;
            }
            if (i2 != 5) {
                throw cu3.b();
            }
            K(4);
            return true;
        }
        int i4 = this.h0 - this.j0;
        byte[] bArr = this.Z;
        if (i4 >= 10) {
            while (i3 < 10) {
                int i5 = this.j0;
                this.j0 = i5 + 1;
                if (bArr[i5] < 0) {
                    i3++;
                }
            }
            throw cu3.c();
        }
        while (i3 < 10) {
            int i6 = this.j0;
            if (i6 == this.h0) {
                throw cu3.e();
            }
            this.j0 = i6 + 1;
            if (bArr[i6] < 0) {
                i3++;
            }
        }
        throw cu3.c();
        return true;
    }

    public final int E() throws cu3 {
        int i = this.j0;
        if (this.h0 - i < 4) {
            throw cu3.e();
        }
        this.j0 = i + 4;
        byte[] bArr = this.Z;
        return ((bArr[i + 3] & 255) << 24) | (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16);
    }

    public final long F() throws cu3 {
        int i = this.j0;
        if (this.h0 - i < 8) {
            throw cu3.e();
        }
        this.j0 = i + 8;
        byte[] bArr = this.Z;
        return ((bArr[i + 1] & 255) << 8) | (bArr[i] & 255) | ((bArr[i + 2] & 255) << 16) | ((bArr[i + 3] & 255) << 24) | ((bArr[i + 4] & 255) << 32) | ((bArr[i + 5] & 255) << 40) | ((bArr[i + 6] & 255) << 48) | ((bArr[i + 7] & 255) << 56);
    }

    public final int G() {
        int i;
        int i2 = this.j0;
        int i3 = this.h0;
        if (i3 != i2) {
            int i4 = i2 + 1;
            byte[] bArr = this.Z;
            byte b = bArr[i2];
            if (b >= 0) {
                this.j0 = i4;
                return b;
            }
            if (i3 - i4 >= 9) {
                int i5 = i2 + 2;
                int i6 = (bArr[i4] << 7) ^ b;
                if (i6 < 0) {
                    i = i6 ^ (-128);
                } else {
                    int i7 = i2 + 3;
                    int i8 = (bArr[i5] << 14) ^ i6;
                    if (i8 >= 0) {
                        i = i8 ^ 16256;
                    } else {
                        int i9 = i2 + 4;
                        int i10 = i8 ^ (bArr[i7] << 21);
                        if (i10 < 0) {
                            i = (-2080896) ^ i10;
                        } else {
                            i7 = i2 + 5;
                            byte b2 = bArr[i9];
                            int i11 = (i10 ^ (b2 << 28)) ^ 266354560;
                            if (b2 < 0) {
                                i9 = i2 + 6;
                                if (bArr[i7] < 0) {
                                    i7 = i2 + 7;
                                    if (bArr[i9] < 0) {
                                        i9 = i2 + 8;
                                        if (bArr[i7] < 0) {
                                            i7 = i2 + 9;
                                            if (bArr[i9] < 0) {
                                                int i12 = i2 + 10;
                                                if (bArr[i7] >= 0) {
                                                    i5 = i12;
                                                    i = i11;
                                                }
                                            }
                                        }
                                    }
                                }
                                i = i11;
                            }
                            i = i11;
                        }
                        i5 = i9;
                    }
                    i5 = i7;
                }
                this.j0 = i5;
                return i;
            }
        }
        return (int) I();
    }

    public final long H() {
        long j;
        long j2;
        long j3;
        long j4;
        int i = this.j0;
        int i2 = this.h0;
        if (i2 != i) {
            int i3 = i + 1;
            byte[] bArr = this.Z;
            byte b = bArr[i];
            if (b >= 0) {
                this.j0 = i3;
                return b;
            }
            if (i2 - i3 >= 9) {
                int i4 = i + 2;
                int i5 = (bArr[i3] << 7) ^ b;
                if (i5 < 0) {
                    j = i5 ^ (-128);
                } else {
                    int i6 = i + 3;
                    int i7 = (bArr[i4] << 14) ^ i5;
                    if (i7 >= 0) {
                        j = i7 ^ 16256;
                        i4 = i6;
                    } else {
                        int i8 = i + 4;
                        int i9 = i7 ^ (bArr[i6] << 21);
                        if (i9 < 0) {
                            j4 = (-2080896) ^ i9;
                        } else {
                            long j5 = i9;
                            i4 = i + 5;
                            long j6 = j5 ^ (bArr[i8] << 28);
                            if (j6 >= 0) {
                                j3 = 266354560;
                            } else {
                                i8 = i + 6;
                                long j7 = j6 ^ (bArr[i4] << 35);
                                if (j7 < 0) {
                                    j2 = -34093383808L;
                                } else {
                                    i4 = i + 7;
                                    j6 = j7 ^ (bArr[i8] << 42);
                                    if (j6 >= 0) {
                                        j3 = 4363953127296L;
                                    } else {
                                        i8 = i + 8;
                                        j7 = j6 ^ (bArr[i4] << 49);
                                        if (j7 < 0) {
                                            j2 = -558586000294016L;
                                        } else {
                                            i4 = i + 9;
                                            long j8 = (j7 ^ (bArr[i8] << 56)) ^ 71499008037633920L;
                                            if (j8 < 0) {
                                                int i10 = i + 10;
                                                if (bArr[i4] >= 0) {
                                                    i4 = i10;
                                                }
                                            }
                                            j = j8;
                                        }
                                    }
                                }
                                j4 = j2 ^ j7;
                            }
                            j = j3 ^ j6;
                        }
                        i4 = i8;
                        j = j4;
                    }
                }
                this.j0 = i4;
                return j;
            }
        }
        return I();
    }

    public final long I() throws cu3 {
        long j = 0;
        for (int i = 0; i < 64; i += 7) {
            int i2 = this.j0;
            if (i2 == this.h0) {
                throw cu3.e();
            }
            this.j0 = i2 + 1;
            j |= (r3 & 127) << i;
            if ((this.Z[i2] & 128) == 0) {
                return j;
            }
        }
        throw cu3.c();
    }

    public final void J() {
        int i = this.h0 + this.i0;
        this.h0 = i;
        int i2 = i - this.k0;
        int i3 = this.m0;
        if (i2 <= i3) {
            this.i0 = 0;
            return;
        }
        int i4 = i2 - i3;
        this.i0 = i4;
        this.h0 = i - i4;
    }

    public final void K(int i) throws cu3 {
        if (i >= 0) {
            int i2 = this.h0;
            int i3 = this.j0;
            if (i <= i2 - i3) {
                this.j0 = i3 + i;
                return;
            }
        }
        if (i >= 0) {
            throw cu3.e();
        }
        throw cu3.d();
    }

    @Override // defpackage.d71
    public final void a(int i) throws cu3 {
        if (this.l0 != i) {
            throw new cu3("Protocol message end-group tag did not match expected tag.");
        }
    }

    @Override // defpackage.d71
    public final int b() {
        return this.j0 - this.k0;
    }

    @Override // defpackage.d71
    public final boolean d() {
        return this.j0 == this.h0;
    }

    @Override // defpackage.d71
    public final void i(int i) {
        this.m0 = i;
        J();
    }

    @Override // defpackage.d71
    public final int j(int i) {
        if (i < 0) {
            throw cu3.d();
        }
        int iB = b() + i;
        if (iB < 0) {
            throw new cu3("Failed to parse the message.");
        }
        int i2 = this.m0;
        if (iB > i2) {
            throw cu3.e();
        }
        this.m0 = iB;
        J();
        return i2;
    }

    @Override // defpackage.d71
    public final boolean k() {
        return H() != 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002f  */
    @Override // defpackage.d71
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final bi0 l() throws cu3 {
        byte[] bArrCopyOfRange;
        int iG = G();
        byte[] bArr = this.Z;
        if (iG > 0) {
            int i = this.h0;
            int i2 = this.j0;
            if (iG <= i - i2) {
                bi0 bi0VarC = bi0.c(bArr, i2, iG);
                this.j0 += iG;
                return bi0VarC;
            }
        }
        if (iG == 0) {
            return bi0.Z;
        }
        if (iG > 0) {
            int i3 = this.h0;
            int i4 = this.j0;
            if (iG <= i3 - i4) {
                int i5 = iG + i4;
                this.j0 = i5;
                bArrCopyOfRange = Arrays.copyOfRange(bArr, i4, i5);
            } else {
                if (iG > 0) {
                    throw cu3.e();
                }
                if (iG != 0) {
                    throw cu3.d();
                }
                bArrCopyOfRange = dt3.b;
            }
        }
        bi0 bi0Var = bi0.Z;
        return new bi0(bArrCopyOfRange);
    }

    @Override // defpackage.d71
    public final double m() {
        return Double.longBitsToDouble(F());
    }

    @Override // defpackage.d71
    public final int n() {
        return G();
    }

    @Override // defpackage.d71
    public final int o() {
        return E();
    }

    @Override // defpackage.d71
    public final long p() {
        return F();
    }

    @Override // defpackage.d71
    public final float q() {
        return Float.intBitsToFloat(E());
    }

    @Override // defpackage.d71
    public final int r() {
        return G();
    }

    @Override // defpackage.d71
    public final long s() {
        return H();
    }

    @Override // defpackage.d71
    public final int t() {
        return E();
    }

    @Override // defpackage.d71
    public final long u() {
        return F();
    }

    @Override // defpackage.d71
    public final int v() {
        int iG = G();
        return (-(iG & 1)) ^ (iG >>> 1);
    }

    @Override // defpackage.d71
    public final long w() {
        long jH = H();
        return (-(jH & 1)) ^ (jH >>> 1);
    }

    @Override // defpackage.d71
    public final String x() throws cu3 {
        int iG = G();
        if (iG > 0) {
            int i = this.h0;
            int i2 = this.j0;
            if (iG <= i - i2) {
                String str = new String(this.Z, i2, iG, dt3.a);
                this.j0 += iG;
                return str;
            }
        }
        if (iG == 0) {
            return "";
        }
        if (iG < 0) {
            throw cu3.d();
        }
        throw cu3.e();
    }

    @Override // defpackage.d71
    public final String y() throws cu3 {
        int iG = G();
        if (iG > 0) {
            int i = this.h0;
            int i2 = this.j0;
            if (iG <= i - i2) {
                String strA = wn9.a.a(this.Z, i2, iG);
                this.j0 += iG;
                return strA;
            }
        }
        if (iG == 0) {
            return "";
        }
        if (iG <= 0) {
            throw cu3.d();
        }
        throw cu3.e();
    }

    @Override // defpackage.d71
    public final int z() throws cu3 {
        if (d()) {
            this.l0 = 0;
            return 0;
        }
        int iG = G();
        this.l0 = iG;
        if ((iG >>> 3) != 0) {
            return iG;
        }
        throw new cu3("Protocol message contained an invalid tag (zero).");
    }
}
