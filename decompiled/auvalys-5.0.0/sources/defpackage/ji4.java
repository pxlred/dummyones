package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ji4 extends iu9 {
    public final yp5 b;

    public ji4() {
        yp5 yp5Var = ls3.a;
        this.b = new yp5();
    }

    @Override // defpackage.iu9
    public final void d() {
        yp5 yp5Var = this.b;
        int[] iArr = yp5Var.b;
        Object[] objArr = yp5Var.c;
        long[] jArr = yp5Var.a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i = 0;
        while (true) {
            long j = jArr[i];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i2 = 8 - ((~(i - length)) >>> 31);
                for (int i3 = 0; i3 < i2; i3++) {
                    if ((255 & j) < 128) {
                        int i4 = (i << 3) + i3;
                        int i5 = iArr[i4];
                        lq5 lq5Var = (lq5) objArr[i4];
                        Object[] objArr2 = lq5Var.a;
                        int i6 = lq5Var.b;
                        for (int i7 = 0; i7 < i6; i7++) {
                            ii4 ii4Var = (ii4) objArr2[i7];
                            et0 et0Var = ii4Var.d;
                            if (et0Var != null) {
                                et0Var.cancel();
                            }
                            ii4Var.d = null;
                            v55 v55Var = (v55) ii4Var.a.Y;
                            v55Var.Y = true;
                            v55Var.X = false;
                            v55Var.a();
                        }
                    }
                    j >>= 8;
                }
                if (i2 != 8) {
                    return;
                }
            }
            if (i == length) {
                return;
            } else {
                i++;
            }
        }
    }
}
