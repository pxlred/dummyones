package defpackage;

import java.util.Arrays;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class uc9 {
    public final int a;
    public final byte[] b;
    public final int c;
    public final int d;

    public uc9(int i, int i2, int i3, byte[] bArr) {
        this.a = i;
        this.b = bArr;
        this.c = i2;
        this.d = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || uc9.class != obj.getClass()) {
            return false;
        }
        uc9 uc9Var = (uc9) obj;
        return this.a == uc9Var.a && this.c == uc9Var.c && this.d == uc9Var.d && Arrays.equals(this.b, uc9Var.b);
    }

    public final int hashCode() {
        return ((((Arrays.hashCode(this.b) + (this.a * 31)) * 31) + this.c) * 31) + this.d;
    }
}
