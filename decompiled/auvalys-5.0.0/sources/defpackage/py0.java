package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class py0 {
    public final int a;
    public final f17 b;
    public final int c;

    public py0(int i, f17 f17Var, int i2) {
        f17Var.getClass();
        this.a = i;
        this.b = f17Var;
        this.c = i2;
        if (i < 0 || i >= 12) {
            qi0.m(u06.k(i, "root "));
            throw null;
        }
        if (-1 > i2 || i2 >= 12) {
            qi0.m(u06.k(i2, "bass "));
            throw null;
        }
    }

    public final int[] a() {
        f17 f17Var = this.b;
        int length = f17Var.Y.length;
        int[] iArr = new int[length];
        for (int i = 0; i < length; i++) {
            iArr[i] = (this.a + f17Var.Y[i]) % 12;
        }
        return iArr;
    }

    public final String b() {
        return this.a + ":" + this.b.name() + ":" + this.c;
    }

    public final py0 c(int i) {
        char[] cArr = np5.a;
        int iD = np5.d(this.a + i);
        int i2 = this.c;
        return new py0(iD, this.b, i2 < 0 ? -1 : np5.d(i2 + i));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof py0)) {
            return false;
        }
        py0 py0Var = (py0) obj;
        return this.a == py0Var.a && this.b == py0Var.b && this.c == py0Var.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + ((this.b.hashCode() + (Integer.hashCode(this.a) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Chord(root=");
        sb.append(this.a);
        sb.append(", quality=");
        sb.append(this.b);
        sb.append(", bass=");
        return u06.p(sb, this.c, ")");
    }
}
