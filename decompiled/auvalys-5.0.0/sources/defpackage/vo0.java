package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class vo0 {
    public final String a;

    public /* synthetic */ vo0(String str) {
        this.a = str;
    }

    public static void a(String str) {
        str.getClass();
        if (rp8.e0(str)) {
            qi0.n("CameraId cannot be null or blank!");
        }
    }

    public static String b(String str) {
        return u06.m("CameraId-", str);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof vo0) {
            return tt3.o0(this.a, ((vo0) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return b(this.a);
    }
}
