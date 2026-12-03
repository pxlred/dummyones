package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class s61 {
    public static final s61 a = new s61();

    public static String a(String str) {
        if (str == null || rp8.e0(str) || str.length() > 200) {
            return null;
        }
        for (int i = 0; i < str.length(); i++) {
            if (Character.isISOControl(str.charAt(i))) {
                return null;
            }
        }
        return str;
    }

    public static boolean b(ev4 ev4Var) {
        ev4Var.getClass();
        return ev4Var.a <= 5 && ev4Var.b <= 10 && ev4Var.c <= 1 && ev4Var.d <= 50;
    }
}
