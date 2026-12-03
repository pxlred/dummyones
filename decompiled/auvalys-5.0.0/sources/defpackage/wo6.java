package defpackage;

import android.os.IBinder;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class wo6 {
    public final int a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final boolean e;
    public final int f;
    public final IBinder g;
    public final float h;
    public final float i;

    public wo6(boolean z, xs7 xs7Var, boolean z2, int i) {
        rb2 rb2Var = mk.a;
        int i2 = !z ? 262152 : 262144;
        i2 = xs7Var == xs7.Y ? i2 | 8192 : i2;
        i2 = z2 ? i2 : i2 | 512;
        boolean z3 = xs7Var == xs7.X;
        this.a = i2;
        this.b = z3;
        this.c = true;
        this.d = true;
        this.e = true;
        this.f = 1002;
        this.g = null;
        this.h = Float.NaN;
        this.i = Float.NaN;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wo6)) {
            return false;
        }
        wo6 wo6Var = (wo6) obj;
        if (this.a != wo6Var.a || this.b != wo6Var.b || this.c != wo6Var.c || this.d != wo6Var.d || this.e != wo6Var.e || this.f != wo6Var.f || !tt3.o0(this.g, wo6Var.g) || !d72.b(this.h, wo6Var.h)) {
            return false;
        }
        float f = wo6Var.i;
        float f2 = this.i;
        return (Float.isNaN(f2) && Float.isNaN(f)) || f2 == f;
    }

    public final int hashCode() {
        int iD = (u06.d(u06.d(u06.d(u06.d(u06.d(this.a * 31, 31, this.b), 31, this.c), 31, this.d), 31, this.e), 31, false) + this.f) * 31;
        IBinder iBinder = this.g;
        return Float.hashCode(this.i) + yf9.b(this.h, (iD + (iBinder != null ? iBinder.hashCode() : 0)) * 31, 31);
    }
}
