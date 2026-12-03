package defpackage;

import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class cd3 {
    public final List a;
    public final List b;
    public final List c;
    public final List d;
    public final List e;
    public final List f;
    public final List g;
    public final List h;
    public final List i;
    public final String j;

    public cd3(List list, List list2, List list3, List list4, List list5, List list6, List list7, List list8, List list9, String str) {
        list.getClass();
        list2.getClass();
        list3.getClass();
        list4.getClass();
        list5.getClass();
        list6.getClass();
        list7.getClass();
        list8.getClass();
        list9.getClass();
        this.a = list;
        this.b = list2;
        this.c = list3;
        this.d = list4;
        this.e = list5;
        this.f = list6;
        this.g = list7;
        this.h = list8;
        this.i = list9;
        this.j = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v13, types: [java.util.List] */
    public static cd3 a(cd3 cd3Var, List list, List list2, List list3, List list4, List list5, List list6, List list7, ArrayList arrayList, List list8, String str, int i) {
        if ((i & 1) != 0) {
            list = cd3Var.a;
        }
        List list9 = list;
        if ((i & 2) != 0) {
            list2 = cd3Var.b;
        }
        List list10 = list2;
        if ((i & 4) != 0) {
            list3 = cd3Var.c;
        }
        List list11 = list3;
        if ((i & 8) != 0) {
            list4 = cd3Var.d;
        }
        List list12 = list4;
        List list13 = (i & 16) != 0 ? cd3Var.e : list5;
        List list14 = (i & 32) != 0 ? cd3Var.f : list6;
        List list15 = (i & 64) != 0 ? cd3Var.g : list7;
        ArrayList arrayList2 = (i & 128) != 0 ? cd3Var.h : arrayList;
        List list16 = (i & 256) != 0 ? cd3Var.i : list8;
        String str2 = (i & 512) != 0 ? cd3Var.j : str;
        cd3Var.getClass();
        list9.getClass();
        list10.getClass();
        list11.getClass();
        list12.getClass();
        list13.getClass();
        list14.getClass();
        list15.getClass();
        arrayList2.getClass();
        list16.getClass();
        return new cd3(list9, list10, list11, list12, list13, list14, list15, arrayList2, list16, str2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cd3)) {
            return false;
        }
        cd3 cd3Var = (cd3) obj;
        return tt3.o0(this.a, cd3Var.a) && tt3.o0(this.b, cd3Var.b) && tt3.o0(this.c, cd3Var.c) && tt3.o0(this.d, cd3Var.d) && tt3.o0(this.e, cd3Var.e) && tt3.o0(this.f, cd3Var.f) && tt3.o0(this.g, cd3Var.g) && tt3.o0(this.h, cd3Var.h) && tt3.o0(this.i, cd3Var.i) && tt3.o0(this.j, cd3Var.j);
    }

    public final int hashCode() {
        int iF = fo0.f(fo0.f(fo0.f(fo0.f(fo0.f(fo0.f(fo0.f(fo0.f(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, this.d), 31, this.e), 31, this.f), 31, this.g), 31, this.h), 31, this.i);
        String str = this.j;
        return iF + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return "HomeContent(quick=" + this.a + ", forgotten=" + this.b + ", keepGoing=" + this.c + ", fresh=" + this.d + ", community=" + this.e + ", mixes=" + this.f + ", moreLike=" + this.g + ", youtube=" + this.h + ", moods=" + this.i + ", continuation=" + this.j + ")";
    }
}
