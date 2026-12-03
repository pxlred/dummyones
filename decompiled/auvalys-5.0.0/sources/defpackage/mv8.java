package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class mv8 implements qv8 {
    public final pu8 a;
    public final String b;
    public final String c;

    public mv8(pu8 pu8Var, String str, String str2) {
        pu8Var.getClass();
        str.getClass();
        this.a = pu8Var;
        this.b = str;
        this.c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mv8)) {
            return false;
        }
        mv8 mv8Var = (mv8) obj;
        return this.a == mv8Var.a && tt3.o0(this.b, mv8Var.b) && tt3.o0(this.c, mv8Var.c);
    }

    public final int hashCode() {
        int iC = u06.c(this.a.hashCode() * 31, 31, this.b);
        String str = this.c;
        return iC + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Failed(reason=");
        sb.append(this.a);
        sb.append(", pcName=");
        sb.append(this.b);
        sb.append(", pcMessage=");
        return u06.s(sb, this.c, ")");
    }

    public /* synthetic */ mv8(pu8 pu8Var, String str) {
        this(pu8Var, str, null);
    }
}
