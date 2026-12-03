package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class rm2 implements nf7 {
    public final km0 X;
    public final long Y;

    public rm2(km0 km0Var, long j) {
        km0Var.getClass();
        this.X = km0Var;
        this.Y = j;
    }

    @Override // defpackage.nf7
    public final boolean B() {
        return false;
    }

    @Override // defpackage.nf7
    public final int H() {
        return 0;
    }

    @Override // defpackage.tj9
    public final Object e(Class cls) {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof rm2) {
            rm2 rm2Var = (rm2) obj;
            return tt3.o0(this.X, rm2Var.X) && this.Y == rm2Var.Y;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(0) + wl1.c(this.Y, u06.d(this.X.hashCode() * 31, 31, false), 31);
    }

    public final String toString() {
        return "ExtensionRequestFailure(requestMetadata=" + this.X + ", wasImageCaptured=false, frameNumber=" + ny2.a(this.Y) + ", reason=0)";
    }
}
