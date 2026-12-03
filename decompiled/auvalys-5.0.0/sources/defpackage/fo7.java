package defpackage;

import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class fo7 {
    public static final eo7 Companion = new eo7();
    public static final g84[] b = {q42.I(fc4.X, new e87(26))};
    public final List a;

    public /* synthetic */ fo7(int i, List list) {
        if (1 == (i & 1)) {
            this.a = list;
        } else {
            kz7.F0(i, 1, do7.a.d());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof fo7) && tt3.o0(this.a, ((fo7) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "SavedSimilar(items=" + this.a + ")";
    }
}
