package defpackage;

import android.net.Uri;
import java.util.Objects;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ka9 {
    public static final String A;
    public static final String B;
    public static final String C;
    public static final String D;
    public static final Object o = new Object();
    public static final Object p = new Object();
    public static final fc5 q;
    public static final String r;
    public static final String s;
    public static final String t;
    public static final String u;
    public static final String v;
    public static final String w;
    public static final String x;
    public static final String y;
    public static final String z;
    public Object a = o;
    public fc5 b = q;
    public long c;
    public long d;
    public long e;
    public boolean f;
    public boolean g;
    public ac5 h;
    public boolean i;
    public long j;
    public long k;
    public int l;
    public int m;
    public long n;

    static {
        tb5 tb5Var = new tb5();
        tb5Var.a = "androidx.media3.common.Timeline";
        tb5Var.b = Uri.EMPTY;
        q = tb5Var.a();
        r = Integer.toString(1, 36);
        s = Integer.toString(2, 36);
        t = Integer.toString(3, 36);
        u = Integer.toString(4, 36);
        v = Integer.toString(5, 36);
        w = Integer.toString(6, 36);
        x = Integer.toString(7, 36);
        y = Integer.toString(8, 36);
        z = Integer.toString(9, 36);
        A = Integer.toString(10, 36);
        B = Integer.toString(11, 36);
        C = Integer.toString(12, 36);
        D = Integer.toString(13, 36);
    }

    public final boolean a() {
        return this.h != null;
    }

    public final void b(Object obj, fc5 fc5Var, long j, long j2, long j3, boolean z2, boolean z3, ac5 ac5Var, long j4, long j5, int i, int i2, long j6) {
        this.a = obj;
        this.b = fc5Var != null ? fc5Var : q;
        if (fc5Var != null) {
            bc5 bc5Var = fc5Var.b;
        }
        this.c = j;
        this.d = j2;
        this.e = j3;
        this.f = z2;
        this.g = z3;
        this.h = ac5Var;
        this.j = j4;
        this.k = j5;
        this.l = i;
        this.m = i2;
        this.n = j6;
        this.i = false;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !ka9.class.equals(obj.getClass())) {
            return false;
        }
        ka9 ka9Var = (ka9) obj;
        return Objects.equals(this.a, ka9Var.a) && Objects.equals(this.b, ka9Var.b) && Objects.equals(this.h, ka9Var.h) && this.c == ka9Var.c && this.d == ka9Var.d && this.e == ka9Var.e && this.f == ka9Var.f && this.g == ka9Var.g && this.i == ka9Var.i && this.j == ka9Var.j && this.k == ka9Var.k && this.l == ka9Var.l && this.m == ka9Var.m && this.n == ka9Var.n;
    }

    public final int hashCode() {
        int iHashCode = (this.b.hashCode() + ((this.a.hashCode() + 217) * 31)) * 961;
        ac5 ac5Var = this.h;
        int iHashCode2 = ac5Var == null ? 0 : ac5Var.hashCode();
        long j = this.c;
        int i = (((iHashCode + iHashCode2) * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.d;
        int i2 = (i + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        long j3 = this.e;
        int i3 = (((((((i2 + ((int) (j3 ^ (j3 >>> 32)))) * 31) + (this.f ? 1 : 0)) * 31) + (this.g ? 1 : 0)) * 31) + (this.i ? 1 : 0)) * 31;
        long j4 = this.j;
        int i4 = (i3 + ((int) (j4 ^ (j4 >>> 32)))) * 31;
        long j5 = this.k;
        int i5 = (((((i4 + ((int) (j5 ^ (j5 >>> 32)))) * 31) + this.l) * 31) + this.m) * 31;
        long j6 = this.n;
        return i5 + ((int) (j6 ^ (j6 >>> 32)));
    }
}
