package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class uq0 extends qq0 {
    public final ao0 a;

    public uq0(ao0 ao0Var) {
        this.a = ao0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof uq0) && tt3.o0(this.a, ((uq0) obj).a);
    }

    public final int hashCode() {
        ao0 ao0Var = this.a;
        if (ao0Var == null) {
            return 0;
        }
        return Integer.hashCode(ao0Var.a);
    }

    public final String toString() {
        return "CameraStateClosing(cameraErrorCode=" + this.a + ")";
    }
}
