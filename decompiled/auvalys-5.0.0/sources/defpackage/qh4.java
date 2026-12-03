package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class qh4 {
    public final yo0 a;
    public final boolean b;
    public final yo0 c;
    public final String d;

    public qh4(yo0 yo0Var, boolean z, yo0 yo0Var2, String str) {
        this.a = yo0Var;
        this.b = z;
        this.c = yo0Var2;
        this.d = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qh4)) {
            return false;
        }
        qh4 qh4Var = (qh4) obj;
        return this.a.equals(qh4Var.a) && this.b == qh4Var.b && tt3.o0(this.c, qh4Var.c) && tt3.o0(this.d, qh4Var.d);
    }

    public final int hashCode() {
        int iD = u06.d(this.a.hashCode() * 31, 31, this.b);
        yo0 yo0Var = this.c;
        int iHashCode = (iD + (yo0Var == null ? 0 : yo0Var.hashCode())) * 31;
        String str = this.d;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        return "CameraSelectionNode(cameraInfo=" + this.a + ", isPhysical=" + this.b + ", logicalParent=" + this.c + ", physicalCameraId=" + this.d + ")";
    }
}
