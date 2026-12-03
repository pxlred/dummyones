package defpackage;

import android.os.Bundle;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ac5 {
    public static final ac5 f = new ac5(new zb5());
    public static final String g;
    public static final String h;
    public static final String i;
    public static final String j;
    public static final String k;
    public final long a;
    public final long b;
    public final long c;
    public final float d;
    public final float e;

    static {
        String str = ao9.a;
        g = Integer.toString(0, 36);
        h = Integer.toString(1, 36);
        i = Integer.toString(2, 36);
        j = Integer.toString(3, 36);
        k = Integer.toString(4, 36);
    }

    public ac5(zb5 zb5Var) {
        long j2 = zb5Var.a;
        long j3 = zb5Var.b;
        long j4 = zb5Var.c;
        float f2 = zb5Var.d;
        float f3 = zb5Var.e;
        this.a = j2;
        this.b = j3;
        this.c = j4;
        this.d = f2;
        this.e = f3;
    }

    public static ac5 b(Bundle bundle) {
        zb5 zb5Var = new zb5();
        ac5 ac5Var = f;
        zb5Var.a = bundle.getLong(g, ac5Var.a);
        zb5Var.b = bundle.getLong(h, ac5Var.b);
        zb5Var.c = bundle.getLong(i, ac5Var.c);
        zb5Var.d = bundle.getFloat(j, ac5Var.d);
        zb5Var.e = bundle.getFloat(k, ac5Var.e);
        return new ac5(zb5Var);
    }

    public final zb5 a() {
        zb5 zb5Var = new zb5();
        zb5Var.a = this.a;
        zb5Var.b = this.b;
        zb5Var.c = this.c;
        zb5Var.d = this.d;
        zb5Var.e = this.e;
        return zb5Var;
    }

    public final Bundle c() {
        Bundle bundle = new Bundle();
        ac5 ac5Var = f;
        long j2 = ac5Var.a;
        long j3 = this.a;
        if (j3 != j2) {
            bundle.putLong(g, j3);
        }
        long j4 = ac5Var.b;
        long j5 = this.b;
        if (j5 != j4) {
            bundle.putLong(h, j5);
        }
        long j6 = ac5Var.c;
        long j7 = this.c;
        if (j7 != j6) {
            bundle.putLong(i, j7);
        }
        float f2 = ac5Var.d;
        float f3 = this.d;
        if (f3 != f2) {
            bundle.putFloat(j, f3);
        }
        float f4 = ac5Var.e;
        float f5 = this.e;
        if (f5 != f4) {
            bundle.putFloat(k, f5);
        }
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ac5)) {
            return false;
        }
        ac5 ac5Var = (ac5) obj;
        return this.a == ac5Var.a && this.b == ac5Var.b && this.c == ac5Var.c && this.d == ac5Var.d && this.e == ac5Var.e;
    }

    public final int hashCode() {
        long j2 = this.a;
        long j3 = this.b;
        int i2 = ((((int) (j2 ^ (j2 >>> 32))) * 31) + ((int) (j3 ^ (j3 >>> 32)))) * 31;
        long j4 = this.c;
        int i3 = (i2 + ((int) ((j4 >>> 32) ^ j4))) * 31;
        float f2 = this.d;
        int iFloatToIntBits = (i3 + (f2 != 0.0f ? Float.floatToIntBits(f2) : 0)) * 31;
        float f3 = this.e;
        return iFloatToIntBits + (f3 != 0.0f ? Float.floatToIntBits(f3) : 0);
    }
}
