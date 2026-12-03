package defpackage;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class tt7 extends ci0 {
    public final transient byte[][] i0;
    public final transient int[] j0;

    public tt7(byte[][] bArr, int[] iArr) {
        super(ci0.h0.X);
        this.i0 = bArr;
        this.j0 = iArr;
    }

    @Override // defpackage.ci0
    public final String a() {
        return t().a();
    }

    @Override // defpackage.ci0
    public final ci0 c(String str) throws NoSuchAlgorithmException {
        MessageDigest messageDigest = MessageDigest.getInstance(str);
        byte[][] bArr = this.i0;
        int length = bArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            int[] iArr = this.j0;
            int i3 = iArr[length + i];
            int i4 = iArr[i];
            messageDigest.update(bArr[i], i3, i4 - i2);
            i++;
            i2 = i4;
        }
        byte[] bArrDigest = messageDigest.digest();
        bArrDigest.getClass();
        return new ci0(bArrDigest);
    }

    @Override // defpackage.ci0
    public final int d() {
        return this.j0[this.i0.length - 1];
    }

    @Override // defpackage.ci0
    public final String e() {
        return t().e();
    }

    @Override // defpackage.ci0
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ci0) {
            ci0 ci0Var = (ci0) obj;
            if (ci0Var.d() == d() && m(0, ci0Var, d())) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.ci0
    public final int f(int i, byte[] bArr) {
        bArr.getClass();
        return t().f(i, bArr);
    }

    @Override // defpackage.ci0
    public final byte[] h() {
        return s();
    }

    @Override // defpackage.ci0
    public final int hashCode() {
        int i = this.Y;
        if (i != 0) {
            return i;
        }
        byte[][] bArr = this.i0;
        int length = bArr.length;
        int i2 = 0;
        int i3 = 1;
        int i4 = 0;
        while (i2 < length) {
            int[] iArr = this.j0;
            int i5 = iArr[length + i2];
            int i6 = iArr[i2];
            byte[] bArr2 = bArr[i2];
            int i7 = (i6 - i4) + i5;
            while (i5 < i7) {
                i3 = (i3 * 31) + bArr2[i5];
                i5++;
            }
            i2++;
            i4 = i6;
        }
        this.Y = i3;
        return i3;
    }

    @Override // defpackage.ci0
    public final byte i(int i) {
        byte[][] bArr = this.i0;
        int length = bArr.length - 1;
        int[] iArr = this.j0;
        rr5.z(iArr[length], i, 1L);
        int iL = yd5.L(this, i);
        return bArr[iL][(i - (iL == 0 ? 0 : iArr[iL - 1])) + iArr[bArr.length + iL]];
    }

    @Override // defpackage.ci0
    public final int j(int i, byte[] bArr) {
        bArr.getClass();
        return t().j(i, bArr);
    }

    @Override // defpackage.ci0
    public final boolean l(int i, int i2, int i3, byte[] bArr) {
        bArr.getClass();
        if (i >= 0 && i <= d() - i3 && i2 >= 0 && i2 <= bArr.length - i3) {
            int i4 = i3 + i;
            int iL = yd5.L(this, i);
            while (i < i4) {
                int[] iArr = this.j0;
                int i5 = iL == 0 ? 0 : iArr[iL - 1];
                int i6 = iArr[iL] - i5;
                byte[][] bArr2 = this.i0;
                int i7 = iArr[bArr2.length + iL];
                int iMin = Math.min(i4, i6 + i5) - i;
                if (rr5.u((i - i5) + i7, i2, iMin, bArr2[iL], bArr)) {
                    i2 += iMin;
                    i += iMin;
                    iL++;
                }
            }
            return true;
        }
        return false;
    }

    @Override // defpackage.ci0
    public final boolean m(int i, ci0 ci0Var, int i2) {
        ci0Var.getClass();
        if (i >= 0 && i <= d() - i2) {
            int i3 = i2 + i;
            int iL = yd5.L(this, i);
            int i4 = 0;
            while (i < i3) {
                int[] iArr = this.j0;
                int i5 = iL == 0 ? 0 : iArr[iL - 1];
                int i6 = iArr[iL] - i5;
                byte[][] bArr = this.i0;
                int i7 = iArr[bArr.length + iL];
                int iMin = Math.min(i3, i6 + i5) - i;
                if (ci0Var.l(i4, (i - i5) + i7, iMin, bArr[iL])) {
                    i4 += iMin;
                    i += iMin;
                    iL++;
                }
            }
            return true;
        }
        return false;
    }

    @Override // defpackage.ci0
    public final ci0 n(int i, int i2) {
        if (i < 0) {
            qi0.m(u06.l("beginIndex=", i, " < 0"));
            return null;
        }
        if (i2 > d()) {
            StringBuilder sbN = um2.n("endIndex=", i2, " > length(");
            sbN.append(d());
            sbN.append(')');
            throw new IllegalArgumentException(sbN.toString().toString());
        }
        int i3 = i2 - i;
        if (i3 < 0) {
            qi0.m(u06.j(i2, i, "endIndex=", " < beginIndex="));
            return null;
        }
        if (i == 0 && i2 == d()) {
            return this;
        }
        if (i == i2) {
            return ci0.h0;
        }
        int iL = yd5.L(this, i);
        int iL2 = yd5.L(this, i2 - 1);
        byte[][] bArr = this.i0;
        byte[][] bArr2 = (byte[][]) rt.D0(bArr, iL, iL2 + 1);
        int[] iArr = new int[bArr2.length * 2];
        int[] iArr2 = this.j0;
        if (iL <= iL2) {
            int i4 = iL;
            int i5 = 0;
            while (true) {
                iArr[i5] = Math.min(iArr2[i4] - i, i3);
                int i6 = i5 + 1;
                iArr[i5 + bArr2.length] = iArr2[bArr.length + i4];
                if (i4 == iL2) {
                    break;
                }
                i4++;
                i5 = i6;
            }
        }
        int i7 = iL != 0 ? iArr2[iL - 1] : 0;
        int length = bArr2.length;
        iArr[length] = (i - i7) + iArr[length];
        return new tt7(bArr2, iArr);
    }

    @Override // defpackage.ci0
    public final ci0 p() {
        return t().p();
    }

    @Override // defpackage.ci0
    public final void r(tf0 tf0Var, int i) {
        int iL = yd5.L(this, 0);
        int i2 = 0;
        while (i2 < i) {
            int[] iArr = this.j0;
            int i3 = iL == 0 ? 0 : iArr[iL - 1];
            int i4 = iArr[iL] - i3;
            byte[][] bArr = this.i0;
            int i5 = iArr[bArr.length + iL];
            int iMin = Math.min(i, i4 + i3) - i2;
            int i6 = (i2 - i3) + i5;
            pt7 pt7Var = new pt7(bArr[iL], i6, i6 + iMin, true, false);
            pt7 pt7Var2 = tf0Var.X;
            if (pt7Var2 == null) {
                pt7Var.g = pt7Var;
                pt7Var.f = pt7Var;
                tf0Var.X = pt7Var;
            } else {
                pt7 pt7Var3 = pt7Var2.g;
                pt7Var3.getClass();
                pt7Var3.b(pt7Var);
            }
            i2 += iMin;
            iL++;
        }
        tf0Var.Y += i;
    }

    public final byte[] s() {
        byte[] bArr = new byte[d()];
        byte[][] bArr2 = this.i0;
        int length = bArr2.length;
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        while (i < length) {
            int[] iArr = this.j0;
            int i4 = iArr[length + i];
            int i5 = iArr[i];
            int i6 = i5 - i2;
            rt.w0(i3, i4, i4 + i6, bArr2[i], bArr);
            i3 += i6;
            i++;
            i2 = i5;
        }
        return bArr;
    }

    public final ci0 t() {
        return new ci0(s());
    }

    @Override // defpackage.ci0
    public final String toString() {
        return t().toString();
    }
}
