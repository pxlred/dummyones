package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class in8 {
    public final int a;
    public final en8 b;
    public final int c;
    public final int d;
    public final boolean e;
    public final int f;
    public final long g;
    public final boolean h;
    public final boolean i;

    public in8(int i, en8 en8Var, int i2, int i3, boolean z, int i4, long j, boolean z2, boolean z3) {
        en8Var.getClass();
        this.a = i;
        this.b = en8Var;
        this.c = i2;
        this.d = i3;
        this.e = z;
        this.f = i4;
        this.g = j;
        this.h = z2;
        this.i = z3;
    }

    public final int a() {
        int i = 0;
        for (int i2 = 0; i2 < 10; i2++) {
            if (this.a >= oz.r[i2]) {
                i = i2;
            }
        }
        return i;
    }

    public final boolean b() {
        return this.b == en8.X;
    }

    public final Integer c() {
        Integer numValueOf = Integer.valueOf(a() + 1);
        if (numValueOf.intValue() < 10) {
            return numValueOf;
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof in8)) {
            return false;
        }
        in8 in8Var = (in8) obj;
        return this.a == in8Var.a && this.b == in8Var.b && this.c == in8Var.c && this.d == in8Var.d && this.e == in8Var.e && this.f == in8Var.f && this.g == in8Var.g && this.h == in8Var.h && this.i == in8Var.i;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.i) + u06.d(wl1.c(this.g, fo0.d(this.f, u06.d(fo0.d(this.d, fo0.d(this.c, (this.b.hashCode() + (Integer.hashCode(this.a) * 31)) * 31, 31), 31), 31, this.e), 31), 31), 31, this.h);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("StreakState(count=");
        sb.append(this.a);
        sb.append(", mode=");
        sb.append(this.b);
        sb.append(", longest=");
        u06.v(this.c, this.d, ", totalDays=", ", hasAnyDay=", sb);
        sb.append(this.e);
        sb.append(", recoveriesLeft=");
        sb.append(this.f);
        sb.append(", todayMs=");
        sb.append(this.g);
        sb.append(", recoveredToday=");
        sb.append(this.h);
        sb.append(", endedNoRecovery=");
        sb.append(this.i);
        sb.append(")");
        return sb.toString();
    }
}
