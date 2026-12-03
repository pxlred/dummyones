package defpackage;

import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class xo0 {
    public final List a;
    public final r30 b;

    public xo0(List list, r30 r30Var) {
        this.a = list;
        this.b = r30Var;
        d6.q("Camera ID set cannot be empty.", !list.isEmpty());
    }

    public final String a() {
        List list = this.a;
        d6.w("getInternalId() is only available for single-camera identifiers.", list.size() == 1);
        return ((wo0) i81.J0(list)).a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xo0)) {
            return false;
        }
        xo0 xo0Var = (xo0) obj;
        return this.a.equals(xo0Var.a) && tt3.o0(this.b, xo0Var.b);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        r30 r30Var = this.b;
        return iHashCode + (r30Var != null ? r30Var.hashCode() : 0);
    }

    public final String toString() {
        String str;
        String strQ0 = i81.Q0(this.a, ",", null, null, null, 62);
        r30 r30Var = this.b;
        if (r30Var != null) {
            str = ", compatId=" + r30Var;
        } else {
            str = "";
        }
        return um2.k("CameraIdentifier{cameraIds=", strQ0, str, "}");
    }
}
