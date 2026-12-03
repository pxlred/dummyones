package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class io7 {
    public static final ho7 Companion = new ho7();
    public final int a;
    public final String b;
    public final long c;
    public final int d;
    public final boolean e;
    public final float f;
    public final float g;
    public final long h;

    public /* synthetic */ io7(int i, int i2, String str, long j, int i3, boolean z, float f, float f2, long j2) {
        if (31 != (i & 31)) {
            kz7.F0(i, 31, go7.a.d());
            throw null;
        }
        this.a = i2;
        this.b = str;
        this.c = j;
        this.d = i3;
        this.e = z;
        if ((i & 32) == 0) {
            this.f = 1.0f;
        } else {
            this.f = f;
        }
        if ((i & 64) == 0) {
            this.g = 1.0f;
        } else {
            this.g = f2;
        }
        if ((i & 128) == 0) {
            this.h = System.currentTimeMillis();
        } else {
            this.h = j2;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof io7)) {
            return false;
        }
        io7 io7Var = (io7) obj;
        return this.a == io7Var.a && tt3.o0(this.b, io7Var.b) && this.c == io7Var.c && this.d == io7Var.d && this.e == io7Var.e && Float.compare(this.f, io7Var.f) == 0 && Float.compare(this.g, io7Var.g) == 0 && this.h == io7Var.h;
    }

    public final int hashCode() {
        int iHashCode = Integer.hashCode(this.a) * 31;
        String str = this.b;
        return Long.hashCode(this.h) + yf9.b(this.g, yf9.b(this.f, u06.d(fo0.d(this.d, wl1.c(this.c, (iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31), 31), 31, this.e), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SavedState(index=");
        sb.append(this.a);
        sb.append(", mediaId=");
        sb.append(this.b);
        sb.append(", positionMs=");
        sb.append(this.c);
        sb.append(", repeatMode=");
        sb.append(this.d);
        sb.append(", shuffle=");
        sb.append(this.e);
        sb.append(", speed=");
        sb.append(this.f);
        sb.append(", pitch=");
        sb.append(this.g);
        sb.append(", savedAt=");
        return u06.q(sb, this.h, ")");
    }

    public io7(int i, String str, long j, int i2, boolean z, float f, float f2, int i3) {
        f = (i3 & 32) != 0 ? 1.0f : f;
        f2 = (i3 & 64) != 0 ? 1.0f : f2;
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.a = i;
        this.b = str;
        this.c = j;
        this.d = i2;
        this.e = z;
        this.f = f;
        this.g = f2;
        this.h = jCurrentTimeMillis;
    }
}
