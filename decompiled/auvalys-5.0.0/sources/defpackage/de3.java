package defpackage;

import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class de3 {
    public final ArrayList a;
    public final List b;
    public final String c;

    public de3(String str, ArrayList arrayList, List list) {
        this.a = arrayList;
        this.b = list;
        this.c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof de3)) {
            return false;
        }
        de3 de3Var = (de3) obj;
        return this.a.equals(de3Var.a) && this.b.equals(de3Var.b) && tt3.o0(this.c, de3Var.c);
    }

    public final int hashCode() {
        int iF = fo0.f(this.a.hashCode() * 31, 31, this.b);
        String str = this.c;
        return iF + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("HomePage(shelves=");
        sb.append(this.a);
        sb.append(", chips=");
        sb.append(this.b);
        sb.append(", continuation=");
        return u06.s(sb, this.c, ")");
    }
}
