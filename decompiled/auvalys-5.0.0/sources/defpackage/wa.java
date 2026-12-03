package defpackage;

import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class wa {
    public static final List b = r55.Z(new wa(0), new wa(1), new wa(2), new wa(3), new wa(4), new wa(5), new wa(6));
    public final int a;

    public /* synthetic */ wa(int i) {
        this.a = i;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof wa) {
            return this.a == ((wa) obj).a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.a);
    }

    public final String toString() {
        return u06.l("AeMode(value=", this.a, ")");
    }
}
