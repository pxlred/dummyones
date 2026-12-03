package defpackage;

import java.io.EOFException;
import java.io.IOException;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ti4 extends ux2 {
    public final long Y;
    public final boolean Z;
    public long h0;

    public ti4(zd8 zd8Var, long j, boolean z) {
        super(zd8Var);
        this.Y = j;
        this.Z = z;
        if (j >= 0) {
            return;
        }
        qi0.m(um2.i("byteCount < 0: ", j));
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0025  */
    @Override // defpackage.ux2, defpackage.zd8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long M(tf0 tf0Var, long j) throws IOException {
        long jM;
        tf0Var.getClass();
        long j2 = this.h0;
        long j3 = this.Y;
        long j4 = j3 - j2;
        if (j4 < 0) {
            StringBuilder sbM = um2.m(j3, "expected ", " bytes but got ");
            sbM.append(this.h0);
            throw new IOException(sbM.toString());
        }
        if (this.Z) {
            j4++;
            if (j <= j4) {
                j4 = j;
            }
            jM = this.X.M(tf0Var, j4);
            if (jM == -1) {
                long j5 = this.h0 + jM;
                this.h0 = j5;
                long j6 = j5 - j3;
                if (j6 <= 0) {
                    return jM;
                }
                long j7 = tf0Var.Y - j6;
                tf0 tf0Var2 = new tf0();
                tf0Var2.k0(tf0Var);
                tf0Var.m0(tf0Var2, j7);
                tf0Var2.skip(tf0Var2.Y);
                StringBuilder sbM2 = um2.m(j3, "expected ", " bytes but got ");
                sbM2.append(this.h0);
                throw new IOException(sbM2.toString());
            }
            if (j4 != 0) {
                StringBuilder sbM3 = um2.m(j3, "expected ", " bytes but got ");
                sbM3.append(this.h0);
                throw new EOFException(sbM3.toString());
            }
        } else if (j4 != 0) {
            if (j <= j4) {
            }
            jM = this.X.M(tf0Var, j4);
            if (jM == -1) {
            }
        }
        return -1L;
    }
}
