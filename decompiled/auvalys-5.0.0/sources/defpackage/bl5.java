package defpackage;

import java.util.Arrays;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class bl5 extends oi3 {
    public final int b;
    public final int c;
    public final int d;
    public final int[] e;
    public final int[] f;

    public bl5(int i, int i2, int i3, int[] iArr, int[] iArr2) {
        super("MLLT");
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = iArr;
        this.f = iArr2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || bl5.class != obj.getClass()) {
            return false;
        }
        bl5 bl5Var = (bl5) obj;
        return this.b == bl5Var.b && this.c == bl5Var.c && this.d == bl5Var.d && Arrays.equals(this.e, bl5Var.e) && Arrays.equals(this.f, bl5Var.f);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f) + ((Arrays.hashCode(this.e) + ((((((527 + this.b) * 31) + this.c) * 31) + this.d) * 31)) * 31);
    }
}
