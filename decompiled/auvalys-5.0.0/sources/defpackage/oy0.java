package defpackage;

import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class oy0 {
    public final ny0 a;
    public final boolean b;
    public final Throwable c;
    public final List d;
    public final String e;
    public final xm6 f;

    public oy0(ny0 ny0Var, boolean z, Throwable th, List list, String str, xm6 xm6Var) {
        ny0Var.getClass();
        this.a = ny0Var;
        this.b = z;
        this.c = th;
        this.d = list;
        this.e = str;
        this.f = xm6Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v2, types: [java.util.List] */
    public static oy0 a(oy0 oy0Var, Throwable th, ArrayList arrayList, String str, xm6 xm6Var, int i) {
        ny0 ny0Var = oy0Var.a;
        boolean z = (i & 2) != 0 ? oy0Var.b : false;
        if ((i & 4) != 0) {
            th = oy0Var.c;
        }
        Throwable th2 = th;
        ArrayList arrayList2 = arrayList;
        if ((i & 8) != 0) {
            arrayList2 = oy0Var.d;
        }
        ArrayList arrayList3 = arrayList2;
        if ((i & 16) != 0) {
            str = oy0Var.e;
        }
        String str2 = str;
        if ((i & 32) != 0) {
            xm6Var = oy0Var.f;
        }
        ny0Var.getClass();
        arrayList3.getClass();
        return new oy0(ny0Var, z, th2, arrayList3, str2, xm6Var);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof oy0)) {
            return false;
        }
        oy0 oy0Var = (oy0) obj;
        return tt3.o0(this.a, oy0Var.a) && this.b == oy0Var.b && tt3.o0(this.c, oy0Var.c) && tt3.o0(this.d, oy0Var.d) && tt3.o0(this.e, oy0Var.e) && tt3.o0(this.f, oy0Var.f);
    }

    public final int hashCode() {
        int iD = u06.d(this.a.hashCode() * 31, 31, this.b);
        Throwable th = this.c;
        int iF = fo0.f((iD + (th == null ? 0 : th.hashCode())) * 31, 31, this.d);
        String str = this.e;
        int iHashCode = (iF + (str == null ? 0 : str.hashCode())) * 31;
        xm6 xm6Var = this.f;
        return iHashCode + (xm6Var != null ? xm6Var.hashCode() : 0);
    }

    public final String toString() {
        return "ChipFeed(chip=" + this.a + ", loading=" + this.b + ", error=" + this.c + ", shelves=" + this.d + ", continuation=" + this.e + ", podcast=" + this.f + ")";
    }
}
