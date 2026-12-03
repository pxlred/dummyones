package defpackage;

import java.util.Objects;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ye {
    public final long a;
    public final la9 b;
    public final int c;
    public final tf5 d;
    public final long e;
    public final la9 f;
    public final int g;
    public final tf5 h;
    public final long i;
    public final long j;

    public ye(long j, la9 la9Var, int i, tf5 tf5Var, long j2, la9 la9Var2, int i2, tf5 tf5Var2, long j3, long j4) {
        this.a = j;
        this.b = la9Var;
        this.c = i;
        this.d = tf5Var;
        this.e = j2;
        this.f = la9Var2;
        this.g = i2;
        this.h = tf5Var2;
        this.i = j3;
        this.j = j4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ye.class != obj.getClass()) {
            return false;
        }
        ye yeVar = (ye) obj;
        return this.a == yeVar.a && this.c == yeVar.c && this.e == yeVar.e && this.g == yeVar.g && this.i == yeVar.i && this.j == yeVar.j && this.b.equals(yeVar.b) && Objects.equals(this.d, yeVar.d) && Objects.equals(this.f, yeVar.f) && Objects.equals(this.h, yeVar.h);
    }

    public final int hashCode() {
        return Objects.hash(Long.valueOf(this.a), this.b, Integer.valueOf(this.c), this.d, Long.valueOf(this.e), this.f, Integer.valueOf(this.g), this.h, Long.valueOf(this.i), Long.valueOf(this.j));
    }
}
