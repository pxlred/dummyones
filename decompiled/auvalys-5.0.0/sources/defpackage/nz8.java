package defpackage;

import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class nz8 {
    public static final mz8 Companion = new mz8();
    public static final g84[] f;
    public final int a;
    public final long b;
    public final List c;
    public final List d;
    public final Map e;

    static {
        zg8 zg8Var = new zg8((byte) 17);
        fc4 fc4Var = fc4.X;
        f = new g84[]{null, null, q42.I(fc4Var, zg8Var), q42.I(fc4Var, new zg8((byte) 18)), q42.I(fc4Var, new zg8((byte) 19))};
    }

    public /* synthetic */ nz8(int i, int i2, long j, List list, List list2, Map map) {
        this.a = (i & 1) == 0 ? 1 : i2;
        if ((i & 2) == 0) {
            this.b = 0L;
        } else {
            this.b = j;
        }
        int i3 = i & 4;
        ge2 ge2Var = ge2.X;
        if (i3 == 0) {
            this.c = ge2Var;
        } else {
            this.c = list;
        }
        if ((i & 8) == 0) {
            this.d = ge2Var;
        } else {
            this.d = list2;
        }
        if ((i & 16) == 0) {
            this.e = he2.X;
        } else {
            this.e = map;
        }
    }

    public static nz8 a(nz8 nz8Var, List list, List list2, int i) {
        int i2 = nz8Var.a;
        long j = (i & 2) != 0 ? nz8Var.b : 0L;
        if ((i & 4) != 0) {
            list = nz8Var.c;
        }
        List list3 = list;
        if ((i & 8) != 0) {
            list2 = nz8Var.d;
        }
        List list4 = list2;
        Map map = nz8Var.e;
        list3.getClass();
        list4.getClass();
        map.getClass();
        return new nz8(i2, j, list3, list4, map);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nz8)) {
            return false;
        }
        nz8 nz8Var = (nz8) obj;
        return this.a == nz8Var.a && this.b == nz8Var.b && tt3.o0(this.c, nz8Var.c) && tt3.o0(this.d, nz8Var.d) && tt3.o0(this.e, nz8Var.e);
    }

    public final int hashCode() {
        return this.e.hashCode() + fo0.f(fo0.f(wl1.c(this.b, Integer.hashCode(this.a) * 31, 31), 31, this.c), 31, this.d);
    }

    public final String toString() {
        return "TasteSnapshot(v=" + this.a + ", at=" + this.b + ", songs=" + this.c + ", artists=" + this.d + ", langs=" + this.e + ")";
    }

    public nz8(int i, long j, List list, List list2, Map map) {
        this.a = i;
        this.b = j;
        this.c = list;
        this.d = list2;
        this.e = map;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ nz8(long j) {
        he2 he2Var = he2.X;
        ge2 ge2Var = ge2.X;
        this(1, j, ge2Var, ge2Var, he2Var);
    }
}
