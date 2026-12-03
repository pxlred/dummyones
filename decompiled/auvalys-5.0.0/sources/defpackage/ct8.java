package defpackage;

import android.view.Surface;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ct8 {
    public final Surface a;
    public final int b;
    public final int c;
    public final int d;
    public final boolean e;

    public ct8(Surface surface, int i, int i2, int i3, boolean z) {
        w02.z("orientationDegrees must be 0, 90, 180, or 270", i3 == 0 || i3 == 90 || i3 == 180 || i3 == 270);
        this.a = surface;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ct8)) {
            return false;
        }
        ct8 ct8Var = (ct8) obj;
        return this.b == ct8Var.b && this.c == ct8Var.c && this.d == ct8Var.d && this.e == ct8Var.e && this.a.equals(ct8Var.a);
    }

    public final int hashCode() {
        return (((((((this.a.hashCode() * 31) + this.b) * 31) + this.c) * 31) + this.d) * 31) + (this.e ? 1 : 0);
    }
}
