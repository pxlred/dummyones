package defpackage;

import java.util.Objects;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class sn5 implements ji5 {
    public final float a;
    public final rn5 b;
    public final rn5 c;

    public sn5(float f, rn5 rn5Var, rn5 rn5Var2) {
        this.a = f;
        this.b = rn5Var;
        this.c = rn5Var2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof sn5)) {
            return false;
        }
        sn5 sn5Var = (sn5) obj;
        return Float.compare(this.a, sn5Var.a) == 0 && Objects.equals(this.b, sn5Var.b) && Objects.equals(this.c, sn5Var.c);
    }

    public final int hashCode() {
        int iHashCode = Float.hashCode(this.a) * 31;
        rn5 rn5Var = this.b;
        int iHashCode2 = (iHashCode + (rn5Var != null ? rn5Var.hashCode() : 0)) * 31;
        rn5 rn5Var2 = this.c;
        return iHashCode2 + (rn5Var2 != null ? rn5Var2.hashCode() : 0);
    }

    public final String toString() {
        return "ReplayGain Xing/Info: peak=" + this.a + ", field 1=" + this.b + ", field 2=" + this.c;
    }
}
