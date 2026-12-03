package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class t22 implements v22 {
    public final int a;

    public /* synthetic */ t22(int i) {
        this.a = i;
    }

    public static void a(int i) {
        if (i > 0) {
            return;
        }
        qi0.n("px must be > 0.");
    }

    public final boolean equals(Object obj) {
        if (obj instanceof t22) {
            return this.a == ((t22) obj).a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.a);
    }

    public final String toString() {
        return u06.l("Pixels(px=", this.a, ")");
    }
}
