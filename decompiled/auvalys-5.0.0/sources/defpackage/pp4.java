package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class pp4 {
    public static final gd7 a = new gd7("\\s+");

    public static String a(np4 np4Var) {
        String string = rp8.D0(np4Var.c).toString();
        if (string.length() != 0) {
            return string;
        }
        String str = np4Var.b;
        String strConcat = str != null ? "@".concat(str) : null;
        return strConcat == null ? "" : strConcat;
    }
}
