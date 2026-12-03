package defpackage;

import android.graphics.Shader;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class nb8 extends nf0 {
    public final long a;

    public nb8(long j) {
        this.a = j;
    }

    @Override // defpackage.nf0
    public final void a(float f, long j, cd9 cd9Var) {
        cd9Var.r(1.0f);
        long jC = this.a;
        if (f != 1.0f) {
            jC = p81.c(jC, p81.d(jC) * f);
        }
        cd9Var.t(jC);
        if (((Shader) cd9Var.h0) != null) {
            cd9Var.x(null);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof nb8) {
            return di9.a(this.a, ((nb8) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.a);
    }

    public final String toString() {
        return u06.n("SolidColor(value=", p81.i(this.a), ")");
    }
}
