package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class w06 {
    public final vf a;
    public final ao0 b;

    public w06(vf vfVar, ao0 ao0Var, int i) {
        vfVar = (i & 1) != 0 ? null : vfVar;
        ao0Var = (i & 2) != 0 ? null : ao0Var;
        this.a = vfVar;
        this.b = ao0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w06)) {
            return false;
        }
        w06 w06Var = (w06) obj;
        return tt3.o0(this.a, w06Var.a) && tt3.o0(this.b, w06Var.b);
    }

    public final int hashCode() {
        vf vfVar = this.a;
        int iHashCode = (vfVar == null ? 0 : vfVar.hashCode()) * 31;
        ao0 ao0Var = this.b;
        return iHashCode + (ao0Var != null ? Integer.hashCode(ao0Var.a) : 0);
    }

    public final String toString() {
        return "OpenCameraResult(cameraState=" + this.a + ", errorCode=" + this.b + ")";
    }
}
