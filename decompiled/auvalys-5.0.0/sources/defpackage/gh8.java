package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class gh8 {
    public static final gd7 a = new gd7("(https?://[^\\s<>\"']+|spotify:[A-Za-z]+(:[A-Za-z0-9._-]+)+)", 0);
    public static final gd7 b = new gd7("^[A-Za-z0-9]{22}$");
    public static final gd7 c = new gd7("open\\.spotify\\.com/(?:[a-z-]+/)*?(playlist|album)/([A-Za-z0-9]{22})");

    public static final String a(String str) {
        str.getClass();
        e75 e75VarA = gd7.a(a, str);
        if (e75VarA == null) {
            return null;
        }
        String strG0 = rp8.G0(e75VarA.c(), '.', ',', ')', '\"', '\'');
        if (strG0.length() > 0) {
            return strG0;
        }
        return null;
    }
}
