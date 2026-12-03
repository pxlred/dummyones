package defpackage;

import android.graphics.Insets;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class lr3 {
    public static final lr3 e = new lr3(0, 0, 0, 0);
    public final int a;
    public final int b;
    public final int c;
    public final int d;

    public lr3(int i, int i2, int i3, int i4) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    public static lr3 a(lr3 lr3Var, lr3 lr3Var2) {
        return c(Math.max(lr3Var.a, lr3Var2.a), Math.max(lr3Var.b, lr3Var2.b), Math.max(lr3Var.c, lr3Var2.c), Math.max(lr3Var.d, lr3Var2.d));
    }

    public static lr3 b(lr3 lr3Var, lr3 lr3Var2) {
        return c(Math.min(lr3Var.a, lr3Var2.a), Math.min(lr3Var.b, lr3Var2.b), Math.min(lr3Var.c, lr3Var2.c), Math.min(lr3Var.d, lr3Var2.d));
    }

    public static lr3 c(int i, int i2, int i3, int i4) {
        return (i == 0 && i2 == 0 && i3 == 0 && i4 == 0) ? e : new lr3(i, i2, i3, i4);
    }

    public static lr3 d(Insets insets) {
        return c(insets.left, insets.top, insets.right, insets.bottom);
    }

    public final Insets e() {
        return fq.m(this.a, this.b, this.c, this.d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || lr3.class != obj.getClass()) {
            return false;
        }
        lr3 lr3Var = (lr3) obj;
        return this.d == lr3Var.d && this.a == lr3Var.a && this.c == lr3Var.c && this.b == lr3Var.b;
    }

    public final int hashCode() {
        return (((((this.a * 31) + this.b) * 31) + this.c) * 31) + this.d;
    }

    public final String toString() {
        return "Insets{left=" + this.a + ", top=" + this.b + ", right=" + this.c + ", bottom=" + this.d + '}';
    }
}
