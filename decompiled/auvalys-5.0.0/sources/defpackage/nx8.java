package defpackage;

import java.util.Locale;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class nx8 {
    public final String a;
    public final String b;
    public final boolean c;
    public final int d;
    public final String e;
    public final byte f;
    public final int g;

    /* JADX WARN: Multi-variable type inference failed */
    public nx8(int i, int i2, String str, String str2, String str3, boolean z) {
        str.getClass();
        str2.getClass();
        this.a = str;
        this.b = str2;
        this.c = z;
        this.d = i;
        this.e = str3;
        this.f = i2;
        String upperCase = str2.toUpperCase(Locale.ROOT);
        upperCase.getClass();
        this.g = rp8.R(upperCase, "INT", false) ? 3 : (rp8.R(upperCase, "CHAR", false) || rp8.R(upperCase, "CLOB", false) || rp8.R(upperCase, "TEXT", false)) ? 2 : rp8.R(upperCase, "BLOB", false) ? 5 : (rp8.R(upperCase, "REAL", false) || rp8.R(upperCase, "FLOA", false) || rp8.R(upperCase, "DOUB", false)) ? 4 : 1;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof nx8) {
                boolean z = this.d > 0;
                nx8 nx8Var = (nx8) obj;
                byte b = nx8Var.f;
                if (z == (nx8Var.d > 0) && tt3.o0(this.a, nx8Var.a) && this.c == nx8Var.c) {
                    String str = nx8Var.e;
                    byte b2 = this.f;
                    String str2 = this.e;
                    if ((b2 != 1 || b != 2 || str2 == null || ym8.g(str2, str)) && ((b2 != 2 || b != 1 || str == null || ym8.g(str, str2)) && ((b2 == 0 || b2 != b || (str2 == null ? str == null : ym8.g(str2, str))) && this.g == nx8Var.g))) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return (((((this.a.hashCode() * 31) + this.g) * 31) + (this.c ? 1231 : 1237)) * 31) + this.d;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("\n            |Column {\n            |   name = '");
        sb.append(this.a);
        sb.append("',\n            |   type = '");
        sb.append(this.b);
        sb.append("',\n            |   affinity = '");
        sb.append(this.g);
        sb.append("',\n            |   notNull = '");
        sb.append(this.c);
        sb.append("',\n            |   primaryKeyPosition = '");
        sb.append(this.d);
        sb.append("',\n            |   defaultValue = '");
        String str = this.e;
        if (str == null) {
            str = "undefined";
        }
        sb.append(str);
        sb.append("'\n            |}\n        ");
        return tp8.z(tp8.B(sb.toString()));
    }
}
