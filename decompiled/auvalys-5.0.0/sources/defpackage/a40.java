package defpackage;

import android.graphics.Rect;
import android.util.Size;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class a40 {
    public final Size a;
    public final Rect b;
    public final ep0 c;
    public final int d;
    public final boolean e;

    public a40(Size size, Rect rect, ep0 ep0Var, int i, boolean z) {
        if (size == null) {
            w57.e("Null inputSize");
            throw null;
        }
        this.a = size;
        this.b = rect;
        this.c = ep0Var;
        this.d = i;
        this.e = z;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof a40)) {
            return false;
        }
        a40 a40Var = (a40) obj;
        if (!this.a.equals(a40Var.a) || !this.b.equals(a40Var.b)) {
            return false;
        }
        ep0 ep0Var = a40Var.c;
        ep0 ep0Var2 = this.c;
        if (ep0Var2 == null) {
            if (ep0Var != null) {
                return false;
            }
        } else if (!ep0Var2.equals(ep0Var)) {
            return false;
        }
        return this.d == a40Var.d && this.e == a40Var.e;
    }

    public final int hashCode() {
        int iHashCode = (((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003;
        ep0 ep0Var = this.c;
        return (this.e ? 1231 : 1237) ^ ((((iHashCode ^ (ep0Var == null ? 0 : ep0Var.hashCode())) * 1000003) ^ this.d) * 1000003);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CameraInputInfo{inputSize=");
        sb.append(this.a);
        sb.append(", inputCropRect=");
        sb.append(this.b);
        sb.append(", cameraInternal=");
        sb.append(this.c);
        sb.append(", rotationDegrees=");
        sb.append(this.d);
        sb.append(", mirroring=");
        return u06.t(sb, this.e, "}");
    }
}
