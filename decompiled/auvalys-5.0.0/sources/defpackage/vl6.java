package defpackage;

import java.util.ArrayList;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class vl6 {
    public final ArrayList a;
    public final int b;
    public final int c;

    public vl6(ArrayList arrayList, int i, int i2) {
        this.a = arrayList;
        this.b = i;
        this.c = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vl6)) {
            return false;
        }
        vl6 vl6Var = (vl6) obj;
        return this.a.equals(vl6Var.a) && this.b == vl6Var.b && this.c == vl6Var.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + fo0.d(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Plan(songs=");
        sb.append(this.a);
        sb.append(", skipped=");
        sb.append(this.b);
        sb.append(", capped=");
        return u06.p(sb, this.c, ")");
    }
}
