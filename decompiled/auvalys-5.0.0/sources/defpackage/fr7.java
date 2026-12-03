package defpackage;

import java.util.Objects;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class fr7 {
    public static final fr7 b;
    public final qm3 a;

    static {
        tc7 tc7Var = new tc7((byte) 1, false);
        tc7Var.Y = qm3.j(2, 1, 5);
        b = new fr7(tc7Var);
    }

    public fr7(tc7 tc7Var) {
        this.a = (qm3) tc7Var.Y;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof fr7) && this.a.equals(((fr7) obj).a);
    }

    public final int hashCode() {
        Boolean bool = Boolean.TRUE;
        return Objects.hash(this.a, null, null, bool, bool, bool, bool, bool);
    }
}
