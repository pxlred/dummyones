package defpackage;

import java.util.Objects;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ia9 {
    public static final String h;
    public static final String i;
    public static final String j;
    public static final String k;
    public static final String l;
    public Object a;
    public Object b;
    public int c;
    public long d;
    public long e;
    public boolean f;
    public ga g = ga.f;

    static {
        String str = ao9.a;
        h = Integer.toString(0, 36);
        i = Integer.toString(1, 36);
        j = Integer.toString(2, 36);
        k = Integer.toString(3, 36);
        l = Integer.toString(4, 36);
    }

    public final long a(int i2, int i3) {
        ea eaVarA = this.g.a(i2);
        if (eaVarA.b != -1) {
            return eaVarA.g[i3];
        }
        return -9223372036854775807L;
    }

    public final int b(long j2) {
        ea eaVarA;
        int i2;
        ga gaVar = this.g;
        long j3 = this.d;
        int i3 = gaVar.a;
        if (j2 != Long.MIN_VALUE && (j3 == -9223372036854775807L || j2 < j3)) {
            int i4 = gaVar.d;
            while (i4 < i3 && ((gaVar.a(i4).a != Long.MIN_VALUE && gaVar.a(i4).a <= j2) || ((i2 = (eaVarA = gaVar.a(i4)).b) != -1 && eaVarA.a(-1) >= i2))) {
                i4++;
            }
            if (i4 < i3 && (j3 == -9223372036854775807L || gaVar.a(i4).a <= j3)) {
                return i4;
            }
        }
        return -1;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int c(long j2) {
        int i2;
        ga gaVar = this.g;
        long j3 = this.d;
        int i3 = gaVar.a;
        int i4 = i3 - 1;
        if (i4 == i3 - 1) {
            ea eaVarA = gaVar.a(i4);
            i2 = (eaVarA.l && eaVarA.a == Long.MIN_VALUE && eaVarA.b == -1) ? 1 : 0;
        }
        int i5 = i4 - i2;
        while (i5 >= 0 && j2 != Long.MIN_VALUE) {
            ea eaVarA2 = gaVar.a(i5);
            long j4 = eaVarA2.a;
            if (j4 != Long.MIN_VALUE) {
                if (j2 >= j4) {
                    break;
                }
                i5--;
            } else {
                if (j3 != -9223372036854775807L && ((!eaVarA2.l || j4 != Long.MIN_VALUE || eaVarA2.b != -1) && j2 >= j3)) {
                    break;
                }
                i5--;
            }
        }
        if (i5 >= 0) {
            ea eaVarA3 = gaVar.a(i5);
            int i6 = eaVarA3.b;
            if (i6 != -1) {
                for (int i7 = 0; i7 < i6; i7++) {
                    int i8 = eaVarA3.f[i7];
                    if (i8 != 0 && i8 != 1) {
                    }
                }
            }
            return i5;
        }
        return -1;
    }

    public final long d(int i2) {
        return this.g.a(i2).a;
    }

    public final int e(int i2, int i3) {
        ea eaVarA = this.g.a(i2);
        if (eaVarA.b != -1) {
            return eaVarA.f[i3];
        }
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !ia9.class.equals(obj.getClass())) {
            return false;
        }
        ia9 ia9Var = (ia9) obj;
        return Objects.equals(this.a, ia9Var.a) && Objects.equals(this.b, ia9Var.b) && this.c == ia9Var.c && this.d == ia9Var.d && this.e == ia9Var.e && this.f == ia9Var.f && this.g.equals(ia9Var.g);
    }

    public final int f(int i2) {
        return this.g.a(i2).a(-1);
    }

    public final boolean g(int i2) {
        ga gaVar = this.g;
        int i3 = gaVar.a;
        if (i2 != i3 - 1 || i2 != i3 - 1) {
            return false;
        }
        ea eaVarA = gaVar.a(i2);
        return eaVarA.l && eaVarA.a == Long.MIN_VALUE && eaVarA.b == -1;
    }

    public final boolean h(int i2) {
        return this.g.a(i2).k;
    }

    public final int hashCode() {
        Object obj = this.a;
        int iHashCode = (217 + (obj == null ? 0 : obj.hashCode())) * 31;
        Object obj2 = this.b;
        int iHashCode2 = (((iHashCode + (obj2 != null ? obj2.hashCode() : 0)) * 31) + this.c) * 31;
        long j2 = this.d;
        int i2 = (iHashCode2 + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        long j3 = this.e;
        return this.g.hashCode() + ((((i2 + ((int) (j3 ^ (j3 >>> 32)))) * 31) + (this.f ? 1 : 0)) * 31);
    }

    public final void i(Object obj, Object obj2, int i2, long j2, long j3, ga gaVar, boolean z) {
        this.a = obj;
        this.b = obj2;
        this.c = i2;
        this.d = j2;
        this.e = j3;
        this.g = gaVar;
        this.f = z;
    }
}
