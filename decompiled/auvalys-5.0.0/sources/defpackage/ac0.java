package defpackage;

import java.util.Arrays;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ac0 implements Cloneable {
    public int X;
    public int Y;
    public int Z;
    public int[] h0;

    public ac0(int i, int i2) {
        if (i < 1 || i2 < 1) {
            qi0.n("Both dimensions must be greater than 0");
            throw null;
        }
        this.X = i;
        this.Y = i2;
        int i3 = (i + 31) / 32;
        this.Z = i3;
        this.h0 = new int[i3 * i2];
    }

    public final void a(int i, int i2) {
        int i3 = (i / 32) + (i2 * this.Z);
        int[] iArr = this.h0;
        iArr[i3] = (1 << (i & 31)) ^ iArr[i3];
    }

    public final boolean b(int i, int i2) {
        return ((this.h0[(i / 32) + (i2 * this.Z)] >>> (i & 31)) & 1) != 0;
    }

    public final void c(int i, int i2) {
        int i3 = (i / 32) + (i2 * this.Z);
        int[] iArr = this.h0;
        iArr[i3] = (1 << (i & 31)) | iArr[i3];
    }

    public final Object clone() {
        int i = this.X;
        int i2 = this.Y;
        int i3 = this.Z;
        int[] iArr = (int[]) this.h0.clone();
        ac0 ac0Var = new ac0();
        ac0Var.X = i;
        ac0Var.Y = i2;
        ac0Var.Z = i3;
        ac0Var.h0 = iArr;
        return ac0Var;
    }

    public final void d(int i, int i2, int i3, int i4) {
        if (i2 < 0 || i < 0) {
            qi0.n("Left and top must be nonnegative");
            return;
        }
        if (i4 < 1 || i3 < 1) {
            qi0.n("Height and width must be at least 1");
            return;
        }
        int i5 = i3 + i;
        int i6 = i4 + i2;
        if (i6 > this.Y || i5 > this.X) {
            qi0.n("The region must fit inside the matrix");
            return;
        }
        while (i2 < i6) {
            int i7 = this.Z * i2;
            for (int i8 = i; i8 < i5; i8++) {
                int[] iArr = this.h0;
                int i9 = (i8 / 32) + i7;
                iArr[i9] = iArr[i9] | (1 << (i8 & 31));
            }
            i2++;
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ac0)) {
            return false;
        }
        ac0 ac0Var = (ac0) obj;
        return this.X == ac0Var.X && this.Y == ac0Var.Y && this.Z == ac0Var.Z && Arrays.equals(this.h0, ac0Var.h0);
    }

    public final int hashCode() {
        int i = this.X;
        return Arrays.hashCode(this.h0) + (((((((i * 31) + i) * 31) + this.Y) * 31) + this.Z) * 31);
    }

    public final String toString() {
        int i = this.Y;
        int i2 = this.X;
        StringBuilder sb = new StringBuilder((i2 + 1) * i);
        for (int i3 = 0; i3 < i; i3++) {
            for (int i4 = 0; i4 < i2; i4++) {
                sb.append(b(i4, i3) ? "X " : "  ");
            }
            sb.append("\n");
        }
        return sb.toString();
    }
}
