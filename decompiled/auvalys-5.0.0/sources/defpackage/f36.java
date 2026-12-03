package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class f36 {
    public final boolean a;
    public final long b;
    public final long c;
    public final long d;
    public final long e;
    public final e36 f;
    public final ky g = rw.t(false);

    public f36(boolean z, long j, long j2, long j3, long j4, e36 e36Var) {
        this.a = z;
        this.b = j;
        this.c = j2;
        this.d = j3;
        this.e = j4;
        this.f = e36Var;
    }

    public final void a(long j, Object obj) {
        if (this.g.a()) {
            this.f.a(obj);
            return;
        }
        String strA = ny2.a(this.b);
        StringBuilder sb = new StringBuilder("Output ");
        sb.append(this.d);
        sb.append(" at ");
        sb.append(strA);
        w57.d(u06.r(sb, " for ", j, " was completed multiple times!"));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof f36) {
            f36 f36Var = (f36) obj;
            if (this.a == f36Var.a && this.b == f36Var.b && this.c == f36Var.c && this.d == f36Var.d && this.e == f36Var.e && this.f.equals(f36Var.f)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f.hashCode() + wl1.c(this.e, wl1.c(this.d, wl1.c(this.c, wl1.c(this.b, Boolean.hashCode(this.a) * 31, 31), 31), 31), 31);
    }

    public final String toString() {
        String strA = ny2.a(this.b);
        String strP = fo0.p(this.c, "CameraTimestamp(value=", ")");
        StringBuilder sb = new StringBuilder("StartedOutput(isOutOfOrder=");
        sb.append(this.a);
        sb.append(", cameraFrameNumber=");
        sb.append(strA);
        sb.append(", cameraTimestamp=");
        sb.append(strP);
        sb.append(", cameraOutputSequence=");
        sb.append(this.d);
        u06.B(sb, ", cameraOutputNumber=", this.e, ", outputListener=");
        sb.append(this.f);
        sb.append(")");
        return sb.toString();
    }
}
