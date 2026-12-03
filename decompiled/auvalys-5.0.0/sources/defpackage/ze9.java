package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ze9 {
    public final ye9 a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final se9 g;
    public final String h;
    public final bu1 i;

    public ze9(ye9 ye9Var, String str, String str2, String str3, String str4, String str5, se9 se9Var, String str6, bu1 bu1Var) {
        str2.getClass();
        str6.getClass();
        bu1Var.getClass();
        this.a = ye9Var;
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.e = str4;
        this.f = str5;
        this.g = se9Var;
        this.h = str6;
        this.i = bu1Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ze9)) {
            return false;
        }
        ze9 ze9Var = (ze9) obj;
        return this.a == ze9Var.a && this.b.equals(ze9Var.b) && tt3.o0(this.c, ze9Var.c) && this.d.equals(ze9Var.d) && this.e.equals(ze9Var.e) && this.f.equals(ze9Var.f) && this.g == ze9Var.g && tt3.o0(this.h, ze9Var.h) && this.i == ze9Var.i;
    }

    public final int hashCode() {
        return this.i.hashCode() + u06.c((this.g.hashCode() + u06.c(u06.c(u06.c(u06.c(u06.c(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, this.d), 31, this.e), 31, this.f)) * 31, 31, this.h);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TranslateRequest(provider=");
        sb.append(this.a);
        sb.append(", apiKey=");
        sb.append(this.b);
        sb.append(", baseUrl=");
        um2.v(sb, this.c, ", model=", this.d, ", language=");
        um2.v(sb, this.e, ", languageName=", this.f, ", mode=");
        sb.append(this.g);
        sb.append(", systemPrompt=");
        sb.append(this.h);
        sb.append(", formality=");
        sb.append(this.i);
        sb.append(")");
        return sb.toString();
    }
}
