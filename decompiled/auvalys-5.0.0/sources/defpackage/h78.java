package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class h78 {
    public static final g78 Companion = new g78();
    public final int a;
    public final int b;

    public /* synthetic */ h78(int i, int i2, int i3) {
        this.a = (i & 1) == 0 ? 1320 : i2;
        if ((i & 2) == 0) {
            this.b = 360;
        } else {
            this.b = i3;
        }
    }

    public final String a() {
        return u06.n(y12.d0(this.a), " - ", y12.d0(this.b));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h78)) {
            return false;
        }
        h78 h78Var = (h78) obj;
        return this.a == h78Var.a && this.b == h78Var.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (Integer.hashCode(this.a) * 31);
    }

    public final String toString() {
        return wl1.l("SleepWindow(start=", this.a, ", end=", this.b, ")");
    }

    public h78(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    public /* synthetic */ h78() {
        this(1320, 360);
    }
}
