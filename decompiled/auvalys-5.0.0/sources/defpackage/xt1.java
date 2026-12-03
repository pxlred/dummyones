package defpackage;

import android.text.TextUtils;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class xt1 {
    public final String a;
    public final jx2 b;
    public final jx2 c;
    public final int d;
    public final int e;

    public xt1(String str, jx2 jx2Var, jx2 jx2Var2, int i, int i2) {
        w02.A(i == 0 || i2 == 0);
        w02.A(true ^ TextUtils.isEmpty(str));
        this.a = str;
        jx2Var.getClass();
        this.b = jx2Var;
        jx2Var2.getClass();
        this.c = jx2Var2;
        this.d = i;
        this.e = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && xt1.class == obj.getClass()) {
            xt1 xt1Var = (xt1) obj;
            if (this.d == xt1Var.d && this.e == xt1Var.e && this.a.equals(xt1Var.a) && this.b.equals(xt1Var.b) && this.c.equals(xt1Var.c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + u06.c((((527 + this.d) * 31) + this.e) * 31, 31, this.a)) * 31);
    }
}
