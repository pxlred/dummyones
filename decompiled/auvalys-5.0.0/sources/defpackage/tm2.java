package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class tm2 {
    public static final sm2 a = new sm2();
    public static final sm2 b;

    static {
        uz6 uz6Var = uz6.c;
        sm2 sm2Var = null;
        try {
            sm2Var = (sm2) Class.forName("androidx.datastore.preferences.protobuf.ExtensionSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        b = sm2Var;
    }
}
