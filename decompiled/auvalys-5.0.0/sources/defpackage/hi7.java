package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class hi7 {
    public final long a = k75.d(0.0f, 0.0f, 0.0f, 0.0f, l91.u);

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof hi7) {
            return di9.a(this.a, ((hi7) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.a) * 961;
    }

    public final String toString() {
        return u06.n("RippleConfiguration(color=", p81.i(this.a), ", focus=null, rippleAlpha=null)");
    }
}
