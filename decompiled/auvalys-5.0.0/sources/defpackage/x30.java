package defpackage;

import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class x30 {
    public final oz1 a;
    public final List b;
    public final String c;
    public final int d;
    public final int e;
    public final sb2 f;

    public x30(oz1 oz1Var, List list, String str, int i, int i2, sb2 sb2Var) {
        this.a = oz1Var;
        this.b = list;
        this.c = str;
        this.d = i;
        this.e = i2;
        this.f = sb2Var;
    }

    public static w30 a(oz1 oz1Var) {
        w30 w30Var = new w30();
        if (oz1Var == null) {
            w57.e("Null surface");
            return null;
        }
        w30Var.a = oz1Var;
        List list = Collections.EMPTY_LIST;
        if (list == null) {
            w57.e("Null sharedSurfaces");
            return null;
        }
        w30Var.b = list;
        w30Var.c = null;
        w30Var.d = -1;
        w30Var.e = -1;
        w30Var.f = sb2.d;
        return w30Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof x30) {
            x30 x30Var = (x30) obj;
            if (this.a.equals(x30Var.a) && this.b.equals(x30Var.b)) {
                String str = x30Var.c;
                String str2 = this.c;
                if (str2 != null ? str2.equals(str) : str == null) {
                    if (this.d == x30Var.d && this.e == x30Var.e && this.f.equals(x30Var.f)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003;
        String str = this.c;
        return this.f.hashCode() ^ ((((((iHashCode ^ (str == null ? 0 : str.hashCode())) * 1000003) ^ this.d) * 1000003) ^ this.e) * 1000003);
    }

    public final String toString() {
        return "OutputConfig{surface=" + this.a + ", sharedSurfaces=" + this.b + ", physicalCameraId=" + this.c + ", mirrorMode=" + this.d + ", surfaceGroupId=" + this.e + ", dynamicRange=" + this.f + "}";
    }
}
