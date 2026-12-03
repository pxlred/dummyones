package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class kp4 {
    public static final kp4 f = new kp4(20, 8192, 5000, null, 30);
    public final int a;
    public final int b;
    public final long c;
    public final Integer d;
    public final int e;

    public kp4(int i, int i2, long j, Integer num, int i3) {
        this.a = i;
        this.b = i2;
        this.c = j;
        this.d = num;
        this.e = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kp4)) {
            return false;
        }
        kp4 kp4Var = (kp4) obj;
        return this.a == kp4Var.a && this.b == kp4Var.b && this.c == kp4Var.c && tt3.o0(this.d, kp4Var.d) && this.e == kp4Var.e;
    }

    public final int hashCode() {
        int iC = wl1.c(this.c, fo0.d(this.b, Integer.hashCode(this.a) * 31, 31), 31);
        Integer num = this.d;
        return Integer.hashCode(this.e) + ((iC + (num == null ? 0 : num.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sbU = u06.u("LiveLimits(queueMax=", this.a, ", frameBytes=", this.b, ", suggestEveryMs=");
        sbU.append(this.c);
        sbU.append(", suggestPerUser=");
        sbU.append(this.d);
        sbU.append(", suggestionsMax=");
        sbU.append(this.e);
        sbU.append(")");
        return sbU.toString();
    }
}
