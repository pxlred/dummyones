package defpackage;

import java.io.EOFException;
import java.io.IOException;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class lz0 implements ez0 {
    public final gx9 X;
    public final yy0 Y;
    public int Z;
    public long h0;

    public lz0(gx9 gx9Var, yy0 yy0Var) {
        this.X = gx9Var;
        this.Y = yy0Var;
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        this.Y.close();
    }

    @Override // defpackage.ez0
    public final void q(long j) {
        gx9 gx9Var = this.X;
        int length = gx9Var.c.length - 1;
        int i = 0;
        int i2 = 0;
        while (i <= length) {
            int i3 = (i + length) >>> 1;
            if (gx9Var.e[i3] <= j) {
                i = i3 + 1;
                i2 = i3;
            } else {
                length = i3 - 1;
            }
        }
        this.Z = i2;
    }

    @Override // defpackage.ez0
    public final int q0(byte[] bArr) throws IOException {
        int i = this.Z;
        gx9 gx9Var = this.X;
        long[] jArr = gx9Var.c;
        if (i >= jArr.length) {
            return -1;
        }
        int i2 = gx9Var.d[i];
        int i3 = 0;
        if (i2 > bArr.length) {
            ju1.q(u06.l("packet of ", i2, " bytes"));
            return 0;
        }
        long j = jArr[i];
        while (i3 < i2) {
            long j2 = i3 + j;
            int iIntValue = ((Number) this.Y.Y.j(Long.valueOf(j2), bArr, Integer.valueOf(i3), Integer.valueOf(i2 - i3))).intValue();
            if (iIntValue <= 0) {
                throw new EOFException(um2.i("file ended at ", j2));
            }
            i3 += iIntValue;
        }
        int i4 = this.Z;
        this.h0 = gx9Var.e[i4];
        this.Z = i4 + 1;
        return i2;
    }

    @Override // defpackage.ez0
    public final long x() {
        return this.h0;
    }
}
