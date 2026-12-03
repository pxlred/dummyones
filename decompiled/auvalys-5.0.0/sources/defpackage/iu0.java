package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class iu0 {
    public final hn0 a;
    public final cd9 b;
    public final bl0 c;

    public iu0(hn0 hn0Var, cd9 cd9Var, bl0 bl0Var) {
        hn0Var.getClass();
        this.a = hn0Var;
        this.b = cd9Var;
        this.c = bl0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof iu0) {
            iu0 iu0Var = (iu0) obj;
            return tt3.o0(this.a, iu0Var.a) && this.b == iu0Var.b && this.c == iu0Var.c;
        }
        return false;
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "ConfiguredCameraCaptureSession(session=" + this.a + ", processor=" + this.b + ", captureSequenceProcessor=" + this.c + ")";
    }
}
