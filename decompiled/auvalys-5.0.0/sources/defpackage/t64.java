package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class t64 {
    public static final t64 a;

    static {
        t64 t64Var = new t64();
        if (d72.a(0.0f, 0.0f) < 0 || d72.a(0.0f, 0.0f) < 0 || d72.a(0.0f, 0.0f) < 0 || d72.a(0.0f, 0.0f) < 0) {
            fq3.a("Layer outsets must be non-negative");
        }
        a = t64Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof t64) && d72.b(0.0f, 0.0f) && d72.b(0.0f, 0.0f) && d72.b(0.0f, 0.0f) && d72.b(0.0f, 0.0f);
    }

    public final int hashCode() {
        return Float.hashCode(0.0f) + yf9.b(0.0f, yf9.b(0.0f, Float.hashCode(0.0f) * 31, 31), 31);
    }

    public final String toString() {
        String strC = d72.c(0.0f);
        String strC2 = d72.c(0.0f);
        return um2.l(um2.o("LayerOutsets(left=", strC, ", top=", strC2, ", right="), d72.c(0.0f), ", bottom=", d72.c(0.0f), ")");
    }
}
