package defpackage;

import android.net.Uri;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class sb5 {
    public static final String b;
    public final Uri a;

    static {
        String str = ao9.a;
        b = Integer.toString(0, 36);
    }

    public sb5(cj4 cj4Var) {
        this.a = (Uri) cj4Var.X;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof sb5) && this.a.equals(((sb5) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode() * 31;
    }
}
