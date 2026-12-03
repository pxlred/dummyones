package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class hb8 {
    public final String a;
    public final String b;
    public final String c;
    public final long d;
    public final String e;
    public final String f;
    public final String g;

    public hb8(String str, String str2, String str3, long j, String str4, String str5, String str6) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        str5.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = j;
        this.e = str4;
        this.f = str5;
        this.g = str6;
    }

    public static hb8 b(hb8 hb8Var, String str, String str2, String str3, String str4, int i) {
        if ((i & 1) != 0) {
            str = hb8Var.b;
        }
        String str5 = str;
        if ((i & 2) != 0) {
            str2 = hb8Var.e;
        }
        String str6 = str2;
        if ((i & 4) != 0) {
            str3 = hb8Var.f;
        }
        String str7 = str3;
        if ((i & 8) != 0) {
            str4 = hb8Var.g;
        }
        hb8Var.getClass();
        str5.getClass();
        str7.getClass();
        return new hb8(hb8Var.a, str5, hb8Var.c, hb8Var.d, str6, str7, str4);
    }

    public final boolean a() {
        return tt3.o0(this.f, "admin");
    }

    public final String toString() {
        return u06.n("SocialUser(id=", this.a, ")");
    }
}
