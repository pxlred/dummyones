package defpackage;

import java.util.Locale;
import java.util.Objects;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class s78 {
    public final long a;
    public final long b;
    public final int c;

    public s78(long j, long j2, int i) {
        w02.A(j < j2);
        this.a = j;
        this.b = j2;
        this.c = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && s78.class == obj.getClass()) {
            s78 s78Var = (s78) obj;
            if (this.a == s78Var.a && this.b == s78Var.b && this.c == s78Var.c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Long.valueOf(this.a), Long.valueOf(this.b), Integer.valueOf(this.c));
    }

    public final String toString() {
        String str = ao9.a;
        Locale locale = Locale.US;
        StringBuilder sbM = um2.m(this.a, "Segment: startTimeMs=", ", endTimeMs=");
        sbM.append(this.b);
        sbM.append(", speedDivisor=");
        sbM.append(this.c);
        return sbM.toString();
    }
}
