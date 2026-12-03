package defpackage;

import java.util.ArrayList;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class f73 implements h73 {
    public final float a;

    public f73(float f) {
        this.a = f;
        if (d72.a(f, 0.0f) > 0) {
            return;
        }
        jq3.a("Provided min size should be larger than zero.");
    }

    @Override // defpackage.h73
    public final ArrayList a(r02 r02Var, int i, int i2) {
        return o32.s(i, Math.max((i + i2) / (r02Var.M0(this.a) + i2), 1), i2);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof f73) {
            return d72.b(this.a, ((f73) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return Float.hashCode(this.a);
    }
}
