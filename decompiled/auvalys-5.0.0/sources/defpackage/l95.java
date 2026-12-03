package defpackage;

import android.text.TextUtils;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class l95 {
    public final String a;
    public final boolean b;
    public final boolean c;

    public l95(String str, boolean z, boolean z2) {
        this.a = str;
        this.b = z;
        this.c = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && obj.getClass() == l95.class) {
            l95 l95Var = (l95) obj;
            if (TextUtils.equals(this.a, l95Var.a) && this.b == l95Var.b && this.c == l95Var.c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((u06.c(31, 31, this.a) + (this.b ? 1231 : 1237)) * 31) + (this.c ? 1231 : 1237);
    }
}
