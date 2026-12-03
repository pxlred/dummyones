package defpackage;

import android.util.Range;
import android.util.Size;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class d30 {
    public final rs8 a;
    public final int b;
    public final Size c;
    public final sb2 d;
    public final List e;
    public final wg1 f;
    public final int g;
    public final Range h;
    public final boolean i;
    public final int j;

    public d30(rs8 rs8Var, int i, Size size, sb2 sb2Var, List list, wg1 wg1Var, int i2, Range range, boolean z, int i3) {
        this.a = rs8Var;
        this.b = i;
        this.c = size;
        if (sb2Var == null) {
            w57.e("Null dynamicRange");
            throw null;
        }
        this.d = sb2Var;
        this.e = list;
        this.f = wg1Var;
        this.g = i2;
        if (range == null) {
            w57.e("Null targetFrameRate");
            throw null;
        }
        this.h = range;
        this.i = z;
        this.j = i3;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof d30)) {
            return false;
        }
        d30 d30Var = (d30) obj;
        if (!this.a.equals(d30Var.a) || this.b != d30Var.b || !this.c.equals(d30Var.c) || !this.d.equals(d30Var.d) || !this.e.equals(d30Var.e)) {
            return false;
        }
        wg1 wg1Var = d30Var.f;
        wg1 wg1Var2 = this.f;
        if (wg1Var2 == null) {
            if (wg1Var != null) {
                return false;
            }
        } else if (!wg1Var2.equals(wg1Var)) {
            return false;
        }
        return this.g == d30Var.g && this.h.equals(d30Var.h) && this.i == d30Var.i && this.j == d30Var.j;
    }

    public final int hashCode() {
        int iHashCode = (((((((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b) * 1000003) ^ this.c.hashCode()) * 1000003) ^ this.d.hashCode()) * 1000003) ^ this.e.hashCode()) * 1000003;
        wg1 wg1Var = this.f;
        return this.j ^ ((((((((iHashCode ^ (wg1Var == null ? 0 : wg1Var.hashCode())) * 1000003) ^ this.g) * 1000003) ^ this.h.hashCode()) * 1000003) ^ (this.i ? 1231 : 1237)) * 1000003);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AttachedSurfaceInfo{surfaceConfig=");
        sb.append(this.a);
        sb.append(", imageFormat=");
        sb.append(this.b);
        sb.append(", size=");
        sb.append(this.c);
        sb.append(", dynamicRange=");
        sb.append(this.d);
        sb.append(", captureTypes=");
        sb.append(this.e);
        sb.append(", implementationOptions=");
        sb.append(this.f);
        sb.append(", sessionType=");
        sb.append(this.g);
        sb.append(", targetFrameRate=");
        sb.append(this.h);
        sb.append(", strictFrameRateRequired=");
        sb.append(this.i);
        sb.append(", customMaxFrameRate=");
        return u06.p(sb, this.j, "}");
    }
}
