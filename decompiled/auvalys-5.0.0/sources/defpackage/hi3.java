package defpackage;

import android.net.Uri;
import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class hi3 implements as1 {
    public final as1 X;
    public final int Y;
    public final iz6 Z;
    public final byte[] h0;
    public int i0;

    public hi3(as1 as1Var, int i, iz6 iz6Var) {
        w02.A(i > 0);
        this.X = as1Var;
        this.Y = i;
        this.Z = iz6Var;
        this.h0 = new byte[1];
        this.i0 = i;
    }

    @Override // defpackage.as1
    public final void close() {
        throw new UnsupportedOperationException();
    }

    @Override // defpackage.as1
    public final Map g() {
        return this.X.g();
    }

    @Override // defpackage.as1
    public final long j(hs1 hs1Var) {
        throw new UnsupportedOperationException();
    }

    @Override // defpackage.wr1
    public final int read(byte[] bArr, int i, int i2) {
        int i3 = this.i0;
        as1 as1Var = this.X;
        if (i3 == 0) {
            byte[] bArr2 = this.h0;
            int i4 = 0;
            if (as1Var.read(bArr2, 0, 1) != -1) {
                int i5 = (bArr2[0] & 255) << 4;
                if (i5 != 0) {
                    byte[] bArr3 = new byte[i5];
                    int i6 = i5;
                    while (i6 > 0) {
                        int i7 = as1Var.read(bArr3, i4, i6);
                        if (i7 != -1) {
                            i4 += i7;
                            i6 -= i7;
                        }
                    }
                    while (i5 > 0 && bArr3[i5 - 1] == 0) {
                        i5--;
                    }
                    if (i5 > 0) {
                        i86 i86Var = new i86(i5, bArr3);
                        iz6 iz6Var = this.Z;
                        long jMax = !iz6Var.l ? iz6Var.i : Math.max(iz6Var.m.u(true), iz6Var.i);
                        int iA = i86Var.a();
                        vc9 vc9Var = iz6Var.k;
                        vc9Var.getClass();
                        vc9Var.e(iA, i86Var);
                        vc9Var.a(jMax, 1, iA, 0, null);
                        iz6Var.l = true;
                    }
                }
                i3 = this.Y;
                this.i0 = i3;
            }
            return -1;
        }
        int i8 = as1Var.read(bArr, i, Math.min(i3, i2));
        if (i8 != -1) {
            this.i0 -= i8;
        }
        return i8;
    }

    @Override // defpackage.as1
    public final Uri x() {
        return this.X.x();
    }

    @Override // defpackage.as1
    public final void y(wu1 wu1Var) {
        wu1Var.getClass();
        this.X.y(wu1Var);
    }
}
