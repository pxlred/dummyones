package defpackage;

import java.util.Arrays;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class hd9 {
    public static final String f;
    public static final String g;
    public static final String h;
    public static final String i;
    public final int a;
    public final sc9 b;
    public final boolean c;
    public final int[] d;
    public final boolean[] e;

    static {
        String str = ao9.a;
        f = Integer.toString(0, 36);
        g = Integer.toString(1, 36);
        h = Integer.toString(3, 36);
        i = Integer.toString(4, 36);
    }

    public hd9(sc9 sc9Var, boolean z, int[] iArr, boolean[] zArr) {
        int i2 = sc9Var.a;
        this.a = i2;
        boolean z2 = false;
        w02.A(i2 == iArr.length && i2 == zArr.length);
        this.b = sc9Var;
        if (z && i2 > 1) {
            z2 = true;
        }
        this.c = z2;
        this.d = (int[]) iArr.clone();
        this.e = (boolean[]) zArr.clone();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || hd9.class != obj.getClass()) {
            return false;
        }
        hd9 hd9Var = (hd9) obj;
        return this.c == hd9Var.c && this.b.equals(hd9Var.b) && Arrays.equals(this.d, hd9Var.d) && Arrays.equals(this.e, hd9Var.e);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.e) + ((Arrays.hashCode(this.d) + (((this.b.hashCode() * 31) + (this.c ? 1 : 0)) * 31)) * 31);
    }
}
