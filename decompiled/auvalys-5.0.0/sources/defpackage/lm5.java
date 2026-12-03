package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class lm5 {
    public static final km5 Companion = new km5();
    public static final g84[] f;
    public final tm5 a;
    public final int b;
    public final vr6 c;
    public final int d;
    public final long e;

    static {
        bv4 bv4Var = new bv4((byte) 23);
        fc4 fc4Var = fc4.X;
        f = new g84[]{q42.I(fc4Var, bv4Var), null, q42.I(fc4Var, new bv4((byte) 24)), null, null};
    }

    public /* synthetic */ lm5(int i, tm5 tm5Var, int i2, vr6 vr6Var, int i3, long j) {
        this.a = (i & 1) == 0 ? tm5.Y : tm5Var;
        if ((i & 2) == 0) {
            this.b = 10;
        } else {
            this.b = i2;
        }
        if ((i & 4) == 0) {
            this.c = vr6.Y;
        } else {
            this.c = vr6Var;
        }
        if ((i & 8) == 0) {
            this.d = 0;
        } else {
            this.d = i3;
        }
        if ((i & 16) == 0) {
            this.e = -1L;
        } else {
            this.e = j;
        }
    }

    public static lm5 a(lm5 lm5Var, tm5 tm5Var, int i, vr6 vr6Var, int i2, long j, int i3) {
        if ((i3 & 1) != 0) {
            tm5Var = lm5Var.a;
        }
        tm5 tm5Var2 = tm5Var;
        if ((i3 & 2) != 0) {
            i = lm5Var.b;
        }
        int i4 = i;
        if ((i3 & 4) != 0) {
            vr6Var = lm5Var.c;
        }
        vr6 vr6Var2 = vr6Var;
        if ((i3 & 8) != 0) {
            i2 = lm5Var.d;
        }
        int i5 = i2;
        if ((i3 & 16) != 0) {
            j = lm5Var.e;
        }
        lm5Var.getClass();
        tm5Var2.getClass();
        vr6Var2.getClass();
        return new lm5(tm5Var2, i4, vr6Var2, i5, j);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lm5)) {
            return false;
        }
        lm5 lm5Var = (lm5) obj;
        return this.a == lm5Var.a && this.b == lm5Var.b && this.c == lm5Var.c && this.d == lm5Var.d && this.e == lm5Var.e;
    }

    public final int hashCode() {
        return Long.hashCode(this.e) + fo0.d(this.d, (this.c.hashCode() + fo0.d(this.b, this.a.hashCode() * 31, 31)) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MotionChoice(output=");
        sb.append(this.a);
        sb.append(", lengthSec=");
        sb.append(this.b);
        sb.append(", sound=");
        sb.append(this.c);
        sb.append(", songIndex=");
        sb.append(this.d);
        sb.append(", songStartMs=");
        return u06.q(sb, this.e, ")");
    }

    public lm5(tm5 tm5Var, int i, vr6 vr6Var, int i2, long j) {
        this.a = tm5Var;
        this.b = i;
        this.c = vr6Var;
        this.d = i2;
        this.e = j;
    }

    public /* synthetic */ lm5() {
        this(tm5.Y, 10, vr6.Y, 0, -1L);
    }
}
