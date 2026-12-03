package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class n30 {
    public final int a;
    public final int b;
    public final List c;
    public final List d;

    public n30(int i, int i2, List list, List list2) {
        this.a = i;
        this.b = i2;
        if (list == null) {
            w57.e("Null audioProfiles");
            throw null;
        }
        this.c = list;
        if (list2 != null) {
            this.d = list2;
        } else {
            w57.e("Null videoProfiles");
            throw null;
        }
    }

    public static n30 a(int i, int i2, ArrayList arrayList, ArrayList arrayList2) {
        return new n30(i, i2, Collections.unmodifiableList(new ArrayList(arrayList)), Collections.unmodifiableList(new ArrayList(arrayList2)));
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof n30) {
            n30 n30Var = (n30) obj;
            if (this.a == n30Var.a && this.b == n30Var.b && this.c.equals(n30Var.c) && this.d.equals(n30Var.d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.d.hashCode() ^ ((((((this.a ^ 1000003) * 1000003) ^ this.b) * 1000003) ^ this.c.hashCode()) * 1000003);
    }

    public final String toString() {
        return "ImmutableEncoderProfilesProxy{defaultDurationSeconds=" + this.a + ", recommendedFileFormat=" + this.b + ", audioProfiles=" + this.c + ", videoProfiles=" + this.d + "}";
    }
}
