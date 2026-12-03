package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class om0 {
    public final String a;

    public /* synthetic */ om0(String str) {
        this.a = str;
    }

    public static String a(String str) {
        return u06.n("CameraBackendId(value=", str, ")");
    }

    public final boolean equals(Object obj) {
        if (obj instanceof om0) {
            return tt3.o0(this.a, ((om0) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return a(this.a);
    }
}
