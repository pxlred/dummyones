package defpackage;

import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class d18 {
    public static final ww6 d = new ww6((byte) 19);
    public final ArrayList a;
    public final List b;
    public final List c;

    public d18(ArrayList arrayList, List list, List list2) {
        list.getClass();
        list2.getClass();
        this.a = arrayList;
        this.b = list;
        this.c = list2;
    }

    public final boolean a() {
        ArrayList arrayList = this.a;
        if (!arrayList.isEmpty()) {
            if (arrayList.isEmpty()) {
                return true;
            }
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                if (((ur9) obj).b >= 0) {
                }
            }
            return true;
        }
        return false;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d18)) {
            return false;
        }
        d18 d18Var = (d18) obj;
        return this.a.equals(d18Var.a) && tt3.o0(this.b, d18Var.b) && tt3.o0(this.c, d18Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + fo0.f(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        return "ShareLines(selected=" + this.a + ", before=" + this.b + ", after=" + this.c + ")";
    }
}
