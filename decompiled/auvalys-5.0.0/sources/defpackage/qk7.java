package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class qk7 implements tk7 {
    public final String a;
    public final String b;
    public final String c;

    public qk7(String str, String str2, String str3) {
        str2.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qk7)) {
            return false;
        }
        qk7 qk7Var = (qk7) obj;
        return tt3.o0(this.a, qk7Var.a) && tt3.o0(this.b, qk7Var.b) && tt3.o0(this.c, qk7Var.c);
    }

    public final int hashCode() {
        String str = this.a;
        int iC = u06.c((str == null ? 0 : str.hashCode()) * 31, 31, this.b);
        String str2 = this.c;
        return iC + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        return u06.s(um2.o("Shelves(title=", this.a, ", browseId=", this.b, ", params="), this.c, ")");
    }
}
