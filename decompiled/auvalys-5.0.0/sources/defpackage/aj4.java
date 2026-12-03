package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class aj4 {
    public static final aj4 d;
    public final float a;
    public final int b;
    public final int c;

    static {
        xi4.a(-1.0f);
        d = new aj4(-1.0f, 17, 0);
    }

    public aj4(float f, int i, int i2) {
        this.a = f;
        this.b = i;
        this.c = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof aj4)) {
            return false;
        }
        aj4 aj4Var = (aj4) obj;
        return Float.compare(this.a, aj4Var.a) == 0 && this.b == aj4Var.b && this.c == aj4Var.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + fo0.d(this.b, Float.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        String strB = xi4.b(this.a);
        String str = "Invalid";
        int i = this.b;
        String str2 = i == 1 ? "LineHeightStyle.Trim.FirstLineTop" : i == 16 ? "LineHeightStyle.Trim.LastLineBottom" : i == 17 ? "LineHeightStyle.Trim.Both" : i == 0 ? "LineHeightStyle.Trim.None" : "Invalid";
        int i2 = this.c;
        if (i2 == 0) {
            str = "LineHeightStyle.Mode.Fixed";
        } else if (i2 == 1) {
            str = "LineHeightStyle.Mode.Minimum";
        } else if (i2 == 2) {
            str = "LineHeightStyle.Mode.Tight";
        }
        return u06.s(um2.o("LineHeightStyle(alignment=", strB, ", trim=", str2, ",mode="), str, ")");
    }
}
