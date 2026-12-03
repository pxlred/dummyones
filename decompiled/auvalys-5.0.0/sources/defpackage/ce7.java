package defpackage;

import java.util.Arrays;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ce7 {
    public final long a;
    public final long b;
    public final long c;
    public final long d;
    public final long e;
    public final float[] f;
    public final kl5 g;

    public ce7(long j, long j2, long j3, long j4, long j5, float[] fArr, kl5 kl5Var) {
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = j4;
        this.e = j5;
        this.f = fArr;
        this.g = kl5Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x004e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean equals(Object obj) {
        boolean zEquals;
        if (this != obj) {
            if (obj != null && ce7.class == obj.getClass()) {
                ce7 ce7Var = (ce7) obj;
                if (this.a == ce7Var.a && this.b == ce7Var.b && this.e == ce7Var.e && ms3.b(this.c, ce7Var.c) && ms3.b(this.d, ce7Var.d)) {
                    float[] fArr = ce7Var.f;
                    float[] fArr2 = this.f;
                    if (fArr2 == null) {
                        zEquals = fArr == null;
                        if (zEquals && this.g.equals(ce7Var.g)) {
                        }
                    } else {
                        if (fArr != null) {
                            zEquals = fArr2.equals(fArr);
                        }
                        if (zEquals) {
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int iC = wl1.c(this.d, wl1.c(this.c, wl1.c(this.e, wl1.c(this.b, Long.hashCode(this.a) * 31, 31), 31), 31), 31);
        float[] fArr = this.f;
        return this.g.hashCode() + ((iC + (fArr != null ? Arrays.hashCode(fArr) : 0)) * 31);
    }
}
