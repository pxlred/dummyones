package defpackage;

import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class xa {
    public static final List b = r55.Z(new xa(0), new xa(1), new xa(2), new xa(3), new xa(4), new xa(5));
    public final byte a;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ xa(int i) {
        this.a = i;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof xa) {
            return this.a == ((xa) obj).a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.a);
    }

    public final String toString() {
        return u06.l("AfMode(value=", this.a, ")");
    }
}
