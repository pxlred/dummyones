package defpackage;

import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class yg2 {
    public static final xg2 Companion = new xg2();
    public static final g84[] e;
    public final List a;
    public final og2 b;
    public final List c;
    public final List d;

    static {
        un1 un1Var = new un1((byte) 26);
        fc4 fc4Var = fc4.X;
        e = new g84[]{q42.I(fc4Var, un1Var), q42.I(fc4Var, new un1((byte) 27)), q42.I(fc4Var, new un1((byte) 28)), q42.I(fc4Var, new un1((byte) 29))};
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r6v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r6v5, types: [java.util.ArrayList] */
    public /* synthetic */ yg2(int i, List list, og2 og2Var, List list2, List list3) {
        if ((i & 1) == 0) {
            list = new ArrayList(10);
            for (int i2 = 0; i2 < 10; i2++) {
                list.add(Double.valueOf(0.0d));
            }
        }
        this.a = list;
        if ((i & 2) == 0) {
            this.b = ng2.INSTANCE;
        } else {
            this.b = og2Var;
        }
        int i3 = i & 4;
        ge2 ge2Var = ge2.X;
        if (i3 == 0) {
            this.c = ge2Var;
        } else {
            this.c = list2;
        }
        if ((i & 8) == 0) {
            this.d = ge2Var;
        } else {
            this.d = list3;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.util.List] */
    public static yg2 a(yg2 yg2Var, List list, og2 og2Var, ArrayList arrayList, ArrayList arrayList2, int i) {
        if ((i & 1) != 0) {
            list = yg2Var.a;
        }
        if ((i & 2) != 0) {
            og2Var = yg2Var.b;
        }
        ArrayList arrayList3 = arrayList;
        if ((i & 4) != 0) {
            arrayList3 = yg2Var.c;
        }
        ArrayList arrayList4 = arrayList2;
        if ((i & 8) != 0) {
            arrayList4 = yg2Var.d;
        }
        yg2Var.getClass();
        list.getClass();
        og2Var.getClass();
        arrayList3.getClass();
        arrayList4.getClass();
        return new yg2(list, og2Var, arrayList3, arrayList4);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yg2)) {
            return false;
        }
        yg2 yg2Var = (yg2) obj;
        return tt3.o0(this.a, yg2Var.a) && tt3.o0(this.b, yg2Var.b) && tt3.o0(this.c, yg2Var.c) && tt3.o0(this.d, yg2Var.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + fo0.f((this.b.hashCode() + (this.a.hashCode() * 31)) * 31, 31, this.c);
    }

    public final String toString() {
        return "EqData(sliderGains=" + this.a + ", active=" + this.b + ", userPresets=" + this.c + ", profiles=" + this.d + ")";
    }

    public yg2(List list, og2 og2Var, List list2, List list3) {
        list.getClass();
        og2Var.getClass();
        list2.getClass();
        list3.getClass();
        this.a = list;
        this.b = og2Var;
        this.c = list2;
        this.d = list3;
    }
}
