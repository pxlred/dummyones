package defpackage;

import java.util.Objects;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class pe5 implements ld5 {
    public final te5 X;

    public pe5(te5 te5Var) {
        this.X = te5Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || obj.getClass() != pe5.class) {
            return false;
        }
        return Objects.equals(this.X, ((pe5) obj).X);
    }

    public final int hashCode() {
        return Objects.hash(this.X);
    }
}
