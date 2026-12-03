package defpackage;

import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class gy6 {
    public static final fy6 Companion = new fy6();
    public static final g84[] j;
    public final int a;
    public final int b;
    public final long c;
    public final long d;
    public final long e;
    public final long f;
    public final List g;
    public final List h;
    public final long i;

    static {
        yi6 yi6Var = new yi6((byte) 21);
        fc4 fc4Var = fc4.X;
        j = new g84[]{null, null, null, null, null, null, q42.I(fc4Var, yi6Var), q42.I(fc4Var, new yi6((byte) 22)), null};
    }

    public /* synthetic */ gy6(int i, int i2, int i3, long j2, long j3, long j4, long j5, List list, List list2, long j6) {
        if ((i & 1) == 0) {
            this.a = 0;
        } else {
            this.a = i2;
        }
        if ((i & 2) == 0) {
            this.b = 0;
        } else {
            this.b = i3;
        }
        if ((i & 4) == 0) {
            this.c = 0L;
        } else {
            this.c = j2;
        }
        if ((i & 8) == 0) {
            this.d = 0L;
        } else {
            this.d = j3;
        }
        if ((i & 16) == 0) {
            this.e = 0L;
        } else {
            this.e = j4;
        }
        if ((i & 32) == 0) {
            this.f = 0L;
        } else {
            this.f = j5;
        }
        int i4 = i & 64;
        ge2 ge2Var = ge2.X;
        if (i4 == 0) {
            this.g = ge2Var;
        } else {
            this.g = list;
        }
        if ((i & 128) == 0) {
            this.h = ge2Var;
        } else {
            this.h = list2;
        }
        if ((i & 256) == 0) {
            this.i = 0L;
        } else {
            this.i = j6;
        }
    }

    public static gy6 a(gy6 gy6Var, int i, int i2, long j2, long j3, long j4, long j5, List list, List list2, int i3) {
        int i4 = (i3 & 1) != 0 ? gy6Var.a : i;
        int i5 = (i3 & 2) != 0 ? gy6Var.b : i2;
        long j6 = (i3 & 4) != 0 ? gy6Var.c : j2;
        long j7 = (i3 & 8) != 0 ? gy6Var.d : j3;
        long j8 = (i3 & 16) != 0 ? gy6Var.e : j4;
        long j9 = (i3 & 32) != 0 ? gy6Var.f : j5;
        List list3 = (i3 & 64) != 0 ? gy6Var.g : list;
        List list4 = (i3 & 128) != 0 ? gy6Var.h : list2;
        long j10 = gy6Var.i;
        gy6Var.getClass();
        list3.getClass();
        list4.getClass();
        return new gy6(i4, i5, j6, j7, j8, j9, list3, list4, j10);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gy6)) {
            return false;
        }
        gy6 gy6Var = (gy6) obj;
        return this.a == gy6Var.a && this.b == gy6Var.b && this.c == gy6Var.c && this.d == gy6Var.d && this.e == gy6Var.e && this.f == gy6Var.f && tt3.o0(this.g, gy6Var.g) && tt3.o0(this.h, gy6Var.h) && this.i == gy6Var.i;
    }

    public final int hashCode() {
        return Long.hashCode(this.i) + fo0.f(fo0.f(wl1.c(this.f, wl1.c(this.e, wl1.c(this.d, wl1.c(this.c, fo0.d(this.b, Integer.hashCode(this.a) * 31, 31), 31), 31), 31), 31), 31, this.g), 31, this.h);
    }

    public final String toString() {
        StringBuilder sbU = u06.u("ProfileStatsData(streak=", this.a, ", best=", this.b, ", minutesWeek=");
        sbU.append(this.c);
        u06.B(sbU, ", minutesMonth=", this.d, ", minutesTotal=");
        sbU.append(this.e);
        u06.B(sbU, ", plays=", this.f, ", topSongs=");
        sbU.append(this.g);
        sbU.append(", topArtists=");
        sbU.append(this.h);
        sbU.append(", at=");
        return u06.q(sbU, this.i, ")");
    }

    public gy6(int i, int i2, long j2, long j3, long j4, long j5, List list, List list2, long j6) {
        list.getClass();
        list2.getClass();
        this.a = i;
        this.b = i2;
        this.c = j2;
        this.d = j3;
        this.e = j4;
        this.f = j5;
        this.g = list;
        this.h = list2;
        this.i = j6;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ gy6(int i, int i2, long j2, long j3, long j4, long j5, ArrayList arrayList, List list, int i3) {
        int i4 = (i3 & 1) != 0 ? 0 : i;
        int i5 = (i3 & 2) != 0 ? 0 : i2;
        long j6 = (i3 & 4) != 0 ? 0L : j2;
        long j7 = (i3 & 8) != 0 ? 0L : j3;
        long j8 = (i3 & 16) != 0 ? 0L : j4;
        long j9 = (i3 & 32) != 0 ? 0L : j5;
        int i6 = i3 & 64;
        ge2 ge2Var = ge2.X;
        this(i4, i5, j6, j7, j8, j9, i6 != 0 ? ge2Var : arrayList, (i3 & 128) != 0 ? ge2Var : list, 0L);
    }
}
