package defpackage;

import java.util.Objects;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class b64 {
    public static final String c;
    public static final String d;
    public final String a;
    public final String b;

    static {
        String str = ao9.a;
        c = Integer.toString(0, 36);
        d = Integer.toString(1, 36);
    }

    public b64(String str, String str2) {
        this.a = ao9.M(str);
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && b64.class == obj.getClass()) {
            b64 b64Var = (b64) obj;
            if (Objects.equals(this.a, b64Var.a) && Objects.equals(this.b, b64Var.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = this.b.hashCode() * 31;
        String str = this.a;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }
}
