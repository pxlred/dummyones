package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class cx6 {
    public static final p34 a = o32.e(new vq6(20));

    public static String a(String str) {
        String string;
        if (str == null || (string = rp8.D0(str).toString()) == null) {
            return null;
        }
        if (!zp8.N(string, "https://", false) || string.length() > 500) {
            return null;
        }
        for (int i = 0; i < string.length(); i++) {
            if (y76.L(string.charAt(i))) {
                return null;
            }
        }
        return string;
    }
}
