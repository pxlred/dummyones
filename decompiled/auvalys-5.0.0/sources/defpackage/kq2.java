package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class kq2 implements zy9 {
    public final float a;

    public kq2(float f) {
        this.a = f;
    }

    @Override // defpackage.zy9
    public final int a(r02 r02Var) {
        return r02Var.M0(0.0f);
    }

    @Override // defpackage.zy9
    public final int b(r02 r02Var, y64 y64Var) {
        return r02Var.M0(0.0f);
    }

    @Override // defpackage.zy9
    public final int c(r02 r02Var) {
        return r02Var.M0(this.a);
    }

    @Override // defpackage.zy9
    public final int d(r02 r02Var, y64 y64Var) {
        return r02Var.M0(0.0f);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof kq2) {
            return d72.b(0.0f, 0.0f) && d72.b(0.0f, 0.0f) && d72.b(0.0f, 0.0f) && d72.b(this.a, ((kq2) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return Float.hashCode(this.a) + yf9.b(0.0f, yf9.b(0.0f, Float.hashCode(0.0f) * 31, 31), 31);
    }

    public final String toString() {
        String strC = d72.c(0.0f);
        String strC2 = d72.c(0.0f);
        return um2.l(um2.o("Insets(left=", strC, ", top=", strC2, ", right="), d72.c(0.0f), ", bottom=", d72.c(this.a), ")");
    }
}
