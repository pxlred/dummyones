package defpackage;

import java.util.Arrays;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class lw0 extends oi3 {
    public final String b;
    public final boolean c;
    public final boolean d;
    public final String[] e;
    public final oi3[] f;

    public lw0(String str, boolean z, boolean z2, String[] strArr, oi3[] oi3VarArr) {
        super("CTOC");
        this.b = str;
        this.c = z;
        this.d = z2;
        this.e = strArr;
        this.f = oi3VarArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || lw0.class != obj.getClass()) {
            return false;
        }
        lw0 lw0Var = (lw0) obj;
        return this.c == lw0Var.c && this.d == lw0Var.d && this.b.equals(lw0Var.b) && Arrays.equals(this.e, lw0Var.e) && Arrays.equals(this.f, lw0Var.f);
    }

    public final int hashCode() {
        return this.b.hashCode() + ((((527 + (this.c ? 1 : 0)) * 31) + (this.d ? 1 : 0)) * 31);
    }
}
