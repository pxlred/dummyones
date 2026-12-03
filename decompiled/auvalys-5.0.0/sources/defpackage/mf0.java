package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class mf0 {
    public static volatile h13 a;

    static {
        r55.Z("ua.chrome140", "ua.chrome142");
        a = new w10((byte) 24);
    }

    public static String a(String str) {
        String str2 = (String) a.b(str);
        if (str2 == null) {
            return "Mozilla/5.0";
        }
        if (rp8.e0(str2)) {
            str2 = null;
        }
        return str2 == null ? "Mozilla/5.0" : str2;
    }
}
