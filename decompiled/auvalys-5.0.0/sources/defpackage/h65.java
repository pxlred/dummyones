package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class h65 {
    public static final g65 a;
    public static final g65 b;

    static {
        uz6 uz6Var = uz6.c;
        g65 g65Var = null;
        try {
            g65Var = (g65) Class.forName("androidx.datastore.preferences.protobuf.MapFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = g65Var;
        b = new g65();
    }
}
