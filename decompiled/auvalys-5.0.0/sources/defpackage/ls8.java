package defpackage;

import android.util.Range;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ls8 {
    public final int a;
    public final int b;
    public final boolean c;
    public final mt9 d;
    public final boolean e;
    public final boolean f;
    public final boolean g;
    public final boolean h;
    public final Range i;
    public final boolean j;

    public ls8(int i, int i2, boolean z, mt9 mt9Var, boolean z2, boolean z3, boolean z4, boolean z5, Range range, boolean z6) {
        mt9Var.getClass();
        range.getClass();
        this.a = i;
        this.b = i2;
        this.c = z;
        this.d = mt9Var;
        this.e = z2;
        this.f = z3;
        this.g = z4;
        this.h = z5;
        this.i = range;
        this.j = z6;
    }

    public static ls8 a(ls8 ls8Var, boolean z, Range range, int i) {
        int i2 = ls8Var.a;
        int i3 = ls8Var.b;
        boolean z2 = ls8Var.c;
        mt9 mt9Var = ls8Var.d;
        boolean z3 = ls8Var.e;
        boolean z4 = ls8Var.f;
        boolean z5 = ls8Var.g;
        if ((i & 256) != 0) {
            range = ls8Var.i;
        }
        Range range2 = range;
        boolean z6 = ls8Var.j;
        mt9Var.getClass();
        range2.getClass();
        return new ls8(i2, i3, z2, mt9Var, z3, z4, z5, z, range2, z6);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ls8)) {
            return false;
        }
        ls8 ls8Var = (ls8) obj;
        return this.a == ls8Var.a && this.b == ls8Var.b && this.c == ls8Var.c && this.d == ls8Var.d && this.e == ls8Var.e && this.f == ls8Var.f && this.g == ls8Var.g && this.h == ls8Var.h && tt3.o0(this.i, ls8Var.i) && this.j == ls8Var.j;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.j) + ((this.i.hashCode() + u06.d(u06.d(u06.d(u06.d((this.d.hashCode() + u06.d(fo0.d(this.b, Integer.hashCode(this.a) * 31, 31), 31, this.c)) * 31, 31, this.e), 31, this.f), 31, this.g), 31, this.h)) * 31);
    }

    public final String toString() {
        StringBuilder sbU = u06.u("FeatureSettings(cameraMode=", this.a, ", requiredMaxBitDepth=", this.b, ", hasVideoCapture=");
        sbU.append(this.c);
        sbU.append(", videoStabilization=");
        sbU.append(this.d);
        sbU.append(", isUltraHdrOn=");
        u06.C(sbU, this.e, ", isHighSpeedOn=", this.f, ", isFeatureComboInvocation=");
        u06.C(sbU, this.g, ", requiresFeatureComboQuery=", this.h, ", targetFpsRange=");
        sbU.append(this.i);
        sbU.append(", isStrictFpsRequired=");
        sbU.append(this.j);
        sbU.append(")");
        return sbU.toString();
    }
}
