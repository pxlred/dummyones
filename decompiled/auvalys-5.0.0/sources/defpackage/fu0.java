package defpackage;

import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class fu0 implements gu0 {
    public final Map X;
    public final Map Y;

    public fu0(Map map, Map map2) {
        this.X = map;
        this.Y = map2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fu0)) {
            return false;
        }
        fu0 fu0Var = (fu0) obj;
        return this.X.equals(fu0Var.X) && this.Y.equals(fu0Var.Y);
    }

    public final int hashCode() {
        return this.Y.hashCode() + (this.X.hashCode() * 31);
    }

    public final String toString() {
        return "Success(deferred=" + this.X + ", outputSurfaceMap=" + this.Y + ")";
    }
}
