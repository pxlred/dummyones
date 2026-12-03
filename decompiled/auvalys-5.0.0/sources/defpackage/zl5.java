package defpackage;

import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class zl5 {
    public static final yl5 Companion = new yl5();
    public static final g84[] c = {null, q42.I(fc4.X, new bv4(22))};
    public final String a;
    public final List b;

    public /* synthetic */ zl5(int i, String str, List list) {
        if (3 != (i & 3)) {
            kz7.F0(i, 3, xl5.a.d());
            throw null;
        }
        this.a = str;
        this.b = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zl5)) {
            return false;
        }
        zl5 zl5Var = (zl5) obj;
        return tt3.o0(this.a, zl5Var.a) && tt3.o0(this.b, zl5Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "MoodGroup(title=" + this.a + ", moods=" + this.b + ")";
    }

    public zl5(String str, ArrayList arrayList) {
        this.a = str;
        this.b = arrayList;
    }
}
