package defpackage;

import java.util.Set;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class q54 {
    public final int a;
    public final Integer b;
    public final Set c;
    public final do3 d;

    public q54(Set set, do3 do3Var) {
        set.getClass();
        this.a = 398591036;
        this.b = 5;
        this.c = set;
        this.d = do3Var;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof q54) && ((long) this.a) == ((long) ((q54) obj).a);
    }

    public final int hashCode() {
        return Long.hashCode(this.a);
    }

    public final String toString() {
        long j = this.a;
        Integer num = this.b;
        if (num == null) {
            return j + " without alias";
        }
        return j + " with alias " + num.intValue();
    }
}
