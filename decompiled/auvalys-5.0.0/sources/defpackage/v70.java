package defpackage;

import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class v70 {
    public static final List b = r55.Z(new v70(0), new v70(1), new v70(6), new v70(5), new v70(2), new v70(3), new v70(8), new v70(7));
    public final byte a;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ v70(int i) {
        this.a = i;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof v70) {
            return this.a == ((v70) obj).a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.a);
    }

    public final String toString() {
        return u06.l("AwbMode(value=", this.a, ")");
    }
}
