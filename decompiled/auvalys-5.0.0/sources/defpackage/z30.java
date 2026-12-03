package defpackage;

import android.util.Range;
import android.util.Size;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class z30 {
    public static final Range h = new Range(0, 0);
    public final Size a;
    public final Size b;
    public final sb2 c;
    public final int d;
    public final Range e;
    public final wg1 f;
    public final boolean g;

    public z30(Size size, Size size2, sb2 sb2Var, int i, Range range, wg1 wg1Var, boolean z) {
        this.a = size;
        this.b = size2;
        this.c = sb2Var;
        this.d = i;
        this.e = range;
        this.f = wg1Var;
        this.g = z;
    }

    public static eb2 a(Size size) {
        eb2 eb2Var = new eb2();
        if (size == null) {
            w57.e("Null resolution");
            return null;
        }
        eb2Var.X = size;
        eb2Var.Y = size;
        eb2Var.h0 = 0;
        Range range = h;
        if (range == null) {
            w57.e("Null expectedFrameRateRange");
            return null;
        }
        eb2Var.i0 = range;
        eb2Var.Z = sb2.d;
        eb2Var.k0 = Boolean.FALSE;
        return eb2Var;
    }

    public final eb2 b() {
        eb2 eb2Var = new eb2();
        eb2Var.X = this.a;
        eb2Var.Y = this.b;
        eb2Var.Z = this.c;
        eb2Var.h0 = Integer.valueOf(this.d);
        eb2Var.i0 = this.e;
        eb2Var.j0 = this.f;
        eb2Var.k0 = Boolean.valueOf(this.g);
        return eb2Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof z30) {
            z30 z30Var = (z30) obj;
            if (this.a.equals(z30Var.a) && this.b.equals(z30Var.b) && this.c.equals(z30Var.c) && this.d == z30Var.d && this.e.equals(z30Var.e)) {
                wg1 wg1Var = z30Var.f;
                wg1 wg1Var2 = this.f;
                if (wg1Var2 != null ? wg1Var2.equals(wg1Var) : wg1Var == null) {
                    if (this.g == z30Var.g) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (((((((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.c.hashCode()) * 1000003) ^ this.d) * 1000003) ^ this.e.hashCode()) * 1000003;
        wg1 wg1Var = this.f;
        return (this.g ? 1231 : 1237) ^ ((iHashCode ^ (wg1Var == null ? 0 : wg1Var.hashCode())) * 1000003);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("StreamSpec{resolution=");
        sb.append(this.a);
        sb.append(", originalConfiguredResolution=");
        sb.append(this.b);
        sb.append(", dynamicRange=");
        sb.append(this.c);
        sb.append(", sessionType=");
        sb.append(this.d);
        sb.append(", expectedFrameRateRange=");
        sb.append(this.e);
        sb.append(", implementationOptions=");
        sb.append(this.f);
        sb.append(", zslDisabled=");
        return u06.t(sb, this.g, "}");
    }
}
