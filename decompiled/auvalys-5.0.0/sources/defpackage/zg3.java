package defpackage;

import java.net.URI;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class zg3 {
    public static final char[] j = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final int e;
    public final List f;
    public final String g;
    public final String h;
    public final boolean i;

    public zg3(String str, String str2, String str3, String str4, int i, ArrayList arrayList, ArrayList arrayList2, String str5, String str6) {
        str.getClass();
        str4.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = i;
        this.f = arrayList2;
        this.g = str5;
        this.h = str6;
        this.i = str.equals("https");
    }

    public final String a() {
        if (this.c.length() == 0) {
            return "";
        }
        int length = this.a.length() + 3;
        String str = this.h;
        return str.substring(rp8.b0(str, ':', length, 4) + 1, rp8.b0(str, '@', 0, 6));
    }

    public final String b() {
        int length = this.a.length() + 3;
        String str = this.h;
        int iB0 = rp8.b0(str, '/', length, 4);
        return str.substring(iB0, zn9.f(iB0, str.length(), str, "?#"));
    }

    public final ArrayList c() {
        int length = this.a.length() + 3;
        String str = this.h;
        int iB0 = rp8.b0(str, '/', length, 4);
        int iF = zn9.f(iB0, str.length(), str, "?#");
        ArrayList arrayList = new ArrayList();
        while (iB0 < iF) {
            int i = iB0 + 1;
            int iG = zn9.g(str, '/', i, iF);
            arrayList.add(str.substring(i, iG));
            iB0 = iG;
        }
        return arrayList;
    }

    public final String d() {
        if (this.f == null) {
            return null;
        }
        String str = this.h;
        int iB0 = rp8.b0(str, '?', 0, 6) + 1;
        return str.substring(iB0, zn9.g(str, '#', iB0, str.length()));
    }

    public final String e() {
        if (this.b.length() == 0) {
            return "";
        }
        int length = this.a.length() + 3;
        String str = this.h;
        return str.substring(length, zn9.f(length, str.length(), str, ":@"));
    }

    public final boolean equals(Object obj) {
        return (obj instanceof zg3) && ((zg3) obj).h.equals(this.h);
    }

    public final yg3 f() {
        yg3 yg3Var = new yg3();
        String str = this.a;
        yg3Var.a = str;
        yg3Var.b = e();
        yg3Var.c = a();
        yg3Var.d = this.d;
        str.getClass();
        int i = str.equals("http") ? 80 : str.equals("https") ? 443 : -1;
        int i2 = this.e;
        yg3Var.e = i2 != i ? i2 : -1;
        ArrayList arrayList = yg3Var.f;
        arrayList.clear();
        arrayList.addAll(c());
        String strD = d();
        String strSubstring = null;
        yg3Var.g = strD != null ? ww1.S(ww1.L(0, 0, 211, strD, " \"'<>#", true)) : null;
        if (this.g != null) {
            String str2 = this.h;
            strSubstring = str2.substring(rp8.b0(str2, '#', 0, 6) + 1);
        }
        yg3Var.h = strSubstring;
        return yg3Var;
    }

    public final String g() {
        yg3 yg3Var;
        try {
            yg3Var = new yg3();
            yg3Var.f(this, "/...");
        } catch (IllegalArgumentException unused) {
            yg3Var = null;
        }
        yg3Var.getClass();
        yg3Var.b = ww1.L(0, 0, 251, "", " \"':;<=>@[]^`{}|/\\?#", false);
        yg3Var.c = ww1.L(0, 0, 251, "", " \"':;<=>@[]^`{}|/\\?#", false);
        return yg3Var.c().h;
    }

    public final URI h() {
        String strReplaceAll;
        yg3 yg3VarF = f();
        ArrayList arrayList = yg3VarF.f;
        String str = yg3VarF.d;
        if (str != null) {
            Pattern patternCompile = Pattern.compile("[\"<>^`{|}]");
            patternCompile.getClass();
            strReplaceAll = patternCompile.matcher(str).replaceAll("");
            strReplaceAll.getClass();
        } else {
            strReplaceAll = null;
        }
        yg3VarF.d = strReplaceAll;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            arrayList.set(i, ww1.L(0, 0, 227, (String) arrayList.get(i), "[]", true));
        }
        ArrayList arrayList2 = yg3VarF.g;
        if (arrayList2 != null) {
            int size2 = arrayList2.size();
            for (int i2 = 0; i2 < size2; i2++) {
                String str2 = (String) arrayList2.get(i2);
                arrayList2.set(i2, str2 != null ? ww1.L(0, 0, 195, str2, "\\^`{|}", true) : null);
            }
        }
        String str3 = yg3VarF.h;
        yg3VarF.h = str3 != null ? ww1.L(0, 0, 163, str3, " \"#<>\\^`{|}", true) : null;
        String string = yg3VarF.toString();
        try {
            return new URI(string);
        } catch (URISyntaxException e) {
            try {
                Pattern patternCompile2 = Pattern.compile("[\\u0000-\\u001F\\u007F-\\u009F\\p{javaWhitespace}]");
                patternCompile2.getClass();
                String strReplaceAll2 = patternCompile2.matcher(string).replaceAll("");
                strReplaceAll2.getClass();
                URI uriCreate = URI.create(strReplaceAll2);
                uriCreate.getClass();
                return uriCreate;
            } catch (Exception unused) {
                throw new RuntimeException(e);
            }
        }
    }

    public final int hashCode() {
        return this.h.hashCode();
    }

    public final String toString() {
        return this.h;
    }
}
