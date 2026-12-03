package defpackage;

import java.time.Duration;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class fh8 {
    public static final fh8 f;
    public static final fh8 g;
    public final Duration a;
    public final Duration b;
    public final Duration c;
    public final int d;
    public final int e;

    static {
        Duration durationOfSeconds = Duration.ofSeconds(15L);
        durationOfSeconds.getClass();
        Duration durationOfSeconds2 = Duration.ofSeconds(30L);
        durationOfSeconds2.getClass();
        Duration durationOfSeconds3 = Duration.ofSeconds(60L);
        durationOfSeconds3.getClass();
        f = new fh8(durationOfSeconds, durationOfSeconds2, durationOfSeconds3, 16777216L, 8388608L);
        Duration durationOfSeconds4 = Duration.ofSeconds(4L);
        durationOfSeconds4.getClass();
        Duration durationOfSeconds5 = Duration.ofSeconds(5L);
        durationOfSeconds5.getClass();
        Duration durationOfSeconds6 = Duration.ofSeconds(5L);
        durationOfSeconds6.getClass();
        g = new fh8(durationOfSeconds4, durationOfSeconds5, durationOfSeconds6, 2097152L, 2097152L);
    }

    public fh8(Duration duration, Duration duration2, Duration duration3, long j, long j2) {
        this.a = duration;
        this.b = duration2;
        this.c = duration3;
        this.d = (int) j;
        this.e = (int) j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fh8)) {
            return false;
        }
        fh8 fh8Var = (fh8) obj;
        return this.a.equals(fh8Var.a) && this.b.equals(fh8Var.b) && this.c.equals(fh8Var.c) && ((long) this.d) == ((long) fh8Var.d) && ((long) this.e) == ((long) fh8Var.e);
    }

    public final int hashCode() {
        return Long.hashCode(this.e) + wl1.c(this.d, (this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31, 31);
    }

    public final String toString() {
        long j = this.d;
        long j2 = this.e;
        StringBuilder sb = new StringBuilder("SpotifyLimits(connect=");
        sb.append(this.a);
        sb.append(", read=");
        sb.append(this.b);
        sb.append(", call=");
        sb.append(this.c);
        sb.append(", maxGetBytes=");
        sb.append(j);
        return u06.r(sb, ", maxPostBytes=", j2, ")");
    }
}
