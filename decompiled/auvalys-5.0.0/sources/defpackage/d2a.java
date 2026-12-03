package defpackage;

import java.io.Serializable;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class d2a extends y57 implements Serializable {
    public int Z;
    public int h0;
    public int i0;
    public int j0;
    public int k0;
    public int l0;

    public d2a(int i, int i2) {
        int i3 = ~i;
        this.Z = i;
        this.h0 = i2;
        this.i0 = 0;
        this.j0 = 0;
        this.k0 = i3;
        this.l0 = (i << 10) ^ (i2 >>> 4);
        if ((i | i2 | i3) == 0) {
            qi0.n("Initial state must have at least one non-zero element.");
            throw null;
        }
        for (int i4 = 0; i4 < 64; i4++) {
            d();
        }
    }

    @Override // defpackage.y57
    public final int a(int i) {
        return (d() >>> (32 - i)) & ((-i) >> 31);
    }

    @Override // defpackage.y57
    public final int d() {
        int i = this.Z;
        int i2 = i ^ (i >>> 2);
        this.Z = this.h0;
        this.h0 = this.i0;
        this.i0 = this.j0;
        int i3 = this.k0;
        this.j0 = i3;
        int i4 = ((i2 ^ (i2 << 1)) ^ i3) ^ (i3 << 4);
        this.k0 = i4;
        int i5 = this.l0 + 362437;
        this.l0 = i5;
        return i4 + i5;
    }
}
