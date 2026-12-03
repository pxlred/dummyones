package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class nh9 {
    public final aw2 a;
    public final ax2 b;
    public final int c;
    public final int d;
    public final Object e;

    public nh9(aw2 aw2Var, ax2 ax2Var, int i, int i2, Object obj) {
        this.a = aw2Var;
        this.b = ax2Var;
        this.c = i;
        this.d = i2;
        this.e = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nh9)) {
            return false;
        }
        nh9 nh9Var = (nh9) obj;
        return tt3.o0(this.a, nh9Var.a) && tt3.o0(this.b, nh9Var.b) && this.c == nh9Var.c && this.d == nh9Var.d && tt3.o0(this.e, nh9Var.e);
    }

    public final int hashCode() {
        aw2 aw2Var = this.a;
        int iD = fo0.d(this.d, fo0.d(this.c, (((aw2Var == null ? 0 : aw2Var.hashCode()) * 31) + this.b.X) * 31, 31), 31);
        Object obj = this.e;
        return iD + (obj != null ? obj.hashCode() : 0);
    }

    public final String toString() {
        String str = "Invalid";
        int i = this.c;
        String str2 = i == 0 ? "Normal" : i == 1 ? "Italic" : "Invalid";
        int i2 = this.d;
        if (i2 == 0) {
            str = "None";
        } else if (i2 == 1) {
            str = "Weight";
        } else if (i2 == 2) {
            str = "Style";
        } else if (i2 == 65535) {
            str = "All";
        }
        StringBuilder sb = new StringBuilder("TypefaceRequest(fontFamily=");
        sb.append(this.a);
        sb.append(", fontWeight=");
        sb.append(this.b);
        sb.append(", fontStyle=");
        um2.v(sb, str2, ", fontSynthesis=", str, ", resourceLoaderCacheKey=");
        sb.append(this.e);
        sb.append(")");
        return sb.toString();
    }
}
