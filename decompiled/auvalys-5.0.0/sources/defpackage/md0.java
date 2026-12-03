package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class md0 {
    public ti a = null;
    public wf b = null;
    public lt0 c = null;
    public sj d = null;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof md0)) {
            return false;
        }
        md0 md0Var = (md0) obj;
        return tt3.o0(this.a, md0Var.a) && tt3.o0(this.b, md0Var.b) && tt3.o0(this.c, md0Var.c) && tt3.o0(this.d, md0Var.d);
    }

    public final int hashCode() {
        ti tiVar = this.a;
        int iHashCode = (tiVar == null ? 0 : tiVar.hashCode()) * 31;
        wf wfVar = this.b;
        int iHashCode2 = (iHashCode + (wfVar == null ? 0 : wfVar.hashCode())) * 31;
        lt0 lt0Var = this.c;
        int iHashCode3 = (iHashCode2 + (lt0Var == null ? 0 : lt0Var.hashCode())) * 31;
        sj sjVar = this.d;
        return iHashCode3 + (sjVar != null ? sjVar.hashCode() : 0);
    }

    public final String toString() {
        return "BorderCache(imageBitmap=" + this.a + ", canvas=" + this.b + ", canvasDrawScope=" + this.c + ", borderPath=" + this.d + ")";
    }
}
