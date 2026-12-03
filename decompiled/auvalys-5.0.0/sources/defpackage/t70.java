package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class t70 {
    public final yn0 a;
    public final vf b;

    public t70(yn0 yn0Var, vf vfVar) {
        this.a = yn0Var;
        this.b = vfVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t70)) {
            return false;
        }
        t70 t70Var = (t70) obj;
        return tt3.o0(this.a, t70Var.a) && tt3.o0(this.b, t70Var.b);
    }

    public final int hashCode() {
        yn0 yn0Var = this.a;
        int iHashCode = (yn0Var == null ? 0 : yn0Var.hashCode()) * 31;
        vf vfVar = this.b;
        return iHashCode + (vfVar != null ? vfVar.hashCode() : 0);
    }

    public final String toString() {
        return "AwaitOpenCameraResult(cameraDeviceWrapper=" + this.a + ", androidCameraState=" + this.b + ")";
    }
}
