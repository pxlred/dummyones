package defpackage;

import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class u68 {
    public static final t68 Companion = new t68();
    public static final g84[] i;
    public static final p34 j;
    public final a78 a;
    public final h78 b;
    public final h78 c;
    public final h78 d;
    public final Set e;
    public final Map f;
    public final boolean g;
    public final boolean h;

    static {
        su7 su7Var = new su7((byte) 19);
        fc4 fc4Var = fc4.X;
        i = new g84[]{q42.I(fc4Var, su7Var), null, null, null, q42.I(fc4Var, new su7((byte) 20)), q42.I(fc4Var, new su7((byte) 21)), null, null};
        j = o32.e(new fs7((byte) 23));
    }

    public u68(int i2, a78 a78Var, h78 h78Var, h78 h78Var2, h78 h78Var3, Set set, Map map, boolean z, boolean z2) {
        this.a = (i2 & 1) == 0 ? a78.Y : a78Var;
        if ((i2 & 2) == 0) {
            this.b = new h78();
        } else {
            this.b = h78Var;
        }
        if ((i2 & 4) == 0) {
            this.c = new h78();
        } else {
            this.c = h78Var2;
        }
        if ((i2 & 8) == 0) {
            this.d = new h78();
        } else {
            this.d = h78Var3;
        }
        if ((i2 & 16) == 0) {
            this.e = rt.i1(new Integer[]{1, 2, 3, 4, 5});
        } else {
            this.e = set;
        }
        if ((i2 & 32) == 0) {
            this.f = he2.X;
        } else {
            this.f = map;
        }
        if ((i2 & 64) == 0) {
            this.g = true;
        } else {
            this.g = z;
        }
        if ((i2 & 128) == 0) {
            this.h = true;
        } else {
            this.h = z2;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v2, types: [java.util.Set] */
    public static u68 a(u68 u68Var, a78 a78Var, h78 h78Var, h78 h78Var2, h78 h78Var3, LinkedHashSet linkedHashSet, Map map, boolean z, boolean z2, int i2) {
        if ((i2 & 1) != 0) {
            a78Var = u68Var.a;
        }
        a78 a78Var2 = a78Var;
        if ((i2 & 2) != 0) {
            h78Var = u68Var.b;
        }
        h78 h78Var4 = h78Var;
        if ((i2 & 4) != 0) {
            h78Var2 = u68Var.c;
        }
        h78 h78Var5 = h78Var2;
        if ((i2 & 8) != 0) {
            h78Var3 = u68Var.d;
        }
        h78 h78Var6 = h78Var3;
        LinkedHashSet linkedHashSet2 = linkedHashSet;
        if ((i2 & 16) != 0) {
            linkedHashSet2 = u68Var.e;
        }
        LinkedHashSet linkedHashSet3 = linkedHashSet2;
        if ((i2 & 32) != 0) {
            map = u68Var.f;
        }
        Map map2 = map;
        boolean z3 = (i2 & 64) != 0 ? u68Var.g : z;
        boolean z4 = (i2 & 128) != 0 ? u68Var.h : z2;
        u68Var.getClass();
        a78Var2.getClass();
        h78Var4.getClass();
        h78Var5.getClass();
        h78Var6.getClass();
        linkedHashSet3.getClass();
        map2.getClass();
        return new u68(a78Var2, h78Var4, h78Var5, h78Var6, linkedHashSet3, map2, z3, z4);
    }

    public final h78 b(int i2) {
        int iOrdinal = this.a.ordinal();
        if (iOrdinal == 0) {
            return this.b;
        }
        if (iOrdinal != 1) {
            if (iOrdinal != 2) {
                k91.d();
                return null;
            }
            if (this.e.contains(Integer.valueOf(i2))) {
                h78 h78Var = (h78) this.f.get(Integer.valueOf(i2));
                return h78Var == null ? new h78() : h78Var;
            }
        } else if (i2 >= 6) {
            if (this.h) {
                return this.d;
            }
        } else if (this.g) {
            return this.c;
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u68)) {
            return false;
        }
        u68 u68Var = (u68) obj;
        return this.a == u68Var.a && tt3.o0(this.b, u68Var.b) && tt3.o0(this.c, u68Var.c) && tt3.o0(this.d, u68Var.d) && tt3.o0(this.e, u68Var.e) && tt3.o0(this.f, u68Var.f) && this.g == u68Var.g && this.h == u68Var.h;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.h) + u06.d((this.f.hashCode() + ((this.e.hashCode() + ((this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31)) * 31)) * 31)) * 31, 31, this.g);
    }

    public final String toString() {
        return "SleepSchedule(mode=" + this.a + ", daily=" + this.b + ", weekdays=" + this.c + ", weekends=" + this.d + ", customDays=" + this.e + ", custom=" + this.f + ", weekdaysOn=" + this.g + ", weekendsOn=" + this.h + ")";
    }

    public u68(a78 a78Var, h78 h78Var, h78 h78Var2, h78 h78Var3, Set set, Map map, boolean z, boolean z2) {
        this.a = a78Var;
        this.b = h78Var;
        this.c = h78Var2;
        this.d = h78Var3;
        this.e = set;
        this.f = map;
        this.g = z;
        this.h = z2;
    }

    public u68() {
        this(a78.Y, new h78(), new h78(), new h78(), rt.i1(new Integer[]{1, 2, 3, 4, 5}), he2.X, true, true);
    }
}
