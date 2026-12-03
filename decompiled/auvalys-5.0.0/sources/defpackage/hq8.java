package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class hq8 extends IllegalStateException {
    public final byte X;
    public final int Y;

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    public hq8(int i, int i2) {
        String strL;
        if (i == 0) {
            strL = u06.l("Player stuck buffering and not loading for ", i2, " ms");
        } else if (i == 1) {
            strL = u06.l("Player stuck buffering with no progress for ", i2, " ms");
        } else if (i == 2) {
            strL = u06.l("Player stuck playing with no progress for ", i2, " ms");
        } else if (i == 3) {
            strL = u06.l("Player stuck playing without ending for ", i2, " ms");
        } else {
            if (i != 4) {
                w57.m();
                throw null;
            }
            strL = u06.l("Player stuck suppressed for ", i2, " ms");
        }
        super(strL);
        this.X = i;
        this.Y = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || hq8.class != obj.getClass()) {
            return false;
        }
        hq8 hq8Var = (hq8) obj;
        return this.X == hq8Var.X && this.Y == hq8Var.Y;
    }

    public final int hashCode() {
        return ((527 + this.X) * 31) + this.Y;
    }
}
