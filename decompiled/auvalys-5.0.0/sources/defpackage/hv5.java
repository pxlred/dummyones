package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class hv5 {
    public static final gv5 a;
    public static final gv5 b;

    static {
        uz6 uz6Var = uz6.c;
        gv5 gv5Var = null;
        try {
            gv5Var = (gv5) Class.forName("androidx.datastore.preferences.protobuf.NewInstanceSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = gv5Var;
        b = new gv5();
    }
}
