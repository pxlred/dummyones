package defpackage;

import java.io.Serializable;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class bm3 implements Serializable {
    public static final bm3 Z = new bm3(new int[0]);
    public final int[] X;
    public final int Y;

    public bm3(int[] iArr) {
        int length = iArr.length;
        this.X = iArr;
        this.Y = length;
    }

    public final boolean a(int i) {
        int i2 = 0;
        while (true) {
            if (i2 >= this.Y) {
                i2 = -1;
                break;
            }
            if (this.X[i2] == i) {
                break;
            }
            i2++;
        }
        return i2 >= 0;
    }

    public final int b(int i) {
        w02.D(i, this.Y);
        return this.X[i];
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof bm3) {
            bm3 bm3Var = (bm3) obj;
            int i = bm3Var.Y;
            int i2 = this.Y;
            if (i2 == i) {
                for (int i3 = 0; i3 < i2; i3++) {
                    if (b(i3) == bm3Var.b(i3)) {
                    }
                }
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i = 1;
        for (int i2 = 0; i2 < this.Y; i2++) {
            i = (i * 31) + this.X[i2];
        }
        return i;
    }

    public final String toString() {
        int i = this.Y;
        if (i == 0) {
            return "[]";
        }
        StringBuilder sb = new StringBuilder(i * 5);
        sb.append('[');
        int[] iArr = this.X;
        sb.append(iArr[0]);
        for (int i2 = 1; i2 < i; i2++) {
            sb.append(", ");
            sb.append(iArr[i2]);
        }
        sb.append(']');
        return sb.toString();
    }
}
