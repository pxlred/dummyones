package defpackage;

import java.io.Serializable;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class go9 implements Comparable, Serializable {
    public static final go9 Z = new go9(0, 0);
    public final long X;
    public final long Y;

    public go9(long j, long j2) {
        this.X = j;
        this.Y = j2;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        go9 go9Var = (go9) obj;
        go9Var.getClass();
        long j = go9Var.X;
        long j2 = this.X;
        return j2 != j ? Long.compareUnsigned(j2, j) : Long.compareUnsigned(this.Y, go9Var.Y);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof go9)) {
            return false;
        }
        go9 go9Var = (go9) obj;
        return this.X == go9Var.X && this.Y == go9Var.Y;
    }

    public final int hashCode() {
        return Long.hashCode(this.X ^ this.Y);
    }

    public final String toString() {
        byte[] bArr = new byte[36];
        aq8.e(this.X, bArr, 0, 0, 4);
        bArr[8] = 45;
        aq8.e(this.X, bArr, 9, 4, 6);
        bArr[13] = 45;
        aq8.e(this.X, bArr, 14, 6, 8);
        bArr[18] = 45;
        aq8.e(this.Y, bArr, 19, 0, 2);
        bArr[23] = 45;
        aq8.e(this.Y, bArr, 24, 2, 8);
        return new String(bArr, cx0.a);
    }
}
