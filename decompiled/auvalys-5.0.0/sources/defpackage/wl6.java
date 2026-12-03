package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class wl6 {
    public final String a;
    public int b;

    public wl6(String str, int i) {
        this.a = str;
        this.b = i;
    }

    public boolean a() {
        return this.b >= this.a.length();
    }

    public void b() throws k86 {
        if (c(')')) {
            return;
        }
        f("expected )");
        throw null;
    }

    public boolean c(char c) {
        int i = this.b;
        String str = this.a;
        return i < str.length() && str.charAt(this.b) == c;
    }

    public int d(String str) throws k86 {
        Integer numO = zp8.O(10, e(str));
        if (numO != null) {
            return numO.intValue();
        }
        f("expected int");
        throw null;
    }

    public String e(String str) {
        String str2;
        int i = this.b;
        while (true) {
            int i2 = this.b;
            str2 = this.a;
            if (i2 >= str2.length() || rp8.S(str, str2.charAt(this.b))) {
                break;
            }
            this.b++;
        }
        int i3 = this.b;
        return i3 > i ? str2.substring(i, i3) : "";
    }

    public void f(String str) throws k86 {
        int i = this.b;
        String str2 = this.a;
        int iMin = Math.min(i, str2.length());
        String strSubstring = str2.substring(0, iMin);
        String strSubstring2 = str2.substring(iMin);
        StringBuilder sbO = um2.o("Error while parsing source information: ", str, " at ", strSubstring, "|");
        sbO.append(strSubstring2);
        throw new k86(sbO.toString());
    }

    public wl6(String str) {
        this.a = str;
    }
}
