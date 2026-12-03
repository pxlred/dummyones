package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class av5 {
    public final String a;
    public final String b;
    public final zu5 c;
    public final in2 d;

    public av5(String str, String str2, zu5 zu5Var, in2 in2Var) {
        this.a = str;
        this.b = str2;
        this.c = zu5Var;
        this.d = in2Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof av5)) {
            return false;
        }
        av5 av5Var = (av5) obj;
        return this.a.equals(av5Var.a) && tt3.o0(this.b, av5Var.b) && this.c.equals(av5Var.c) && tt3.o0(this.d, av5Var.d);
    }

    public final int hashCode() {
        return this.d.a.hashCode() + ((this.c.a.hashCode() + u06.c(this.a.hashCode() * 31, 31, this.b)) * 961);
    }

    public final String toString() {
        StringBuilder sbO = um2.o("NetworkRequest(url=", this.a, ", method=", this.b, ", headers=");
        sbO.append(this.c);
        sbO.append(", body=null, extras=");
        sbO.append(this.d);
        sbO.append(")");
        return sbO.toString();
    }
}
