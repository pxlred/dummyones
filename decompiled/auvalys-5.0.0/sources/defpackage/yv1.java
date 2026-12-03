package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class yv1 {
    public static final zz1 a;

    static {
        String property;
        zz1 zz1Var;
        int i = gx8.a;
        try {
            property = System.getProperty("kotlinx.coroutines.main.delay");
        } catch (SecurityException unused) {
            property = null;
        }
        if (property != null ? Boolean.parseBoolean(property) : false) {
            px1 px1Var = w32.a;
            q83 q83Var = q55.a;
            q83 q83Var2 = q83Var.j0;
            zz1Var = q83Var;
            if (q83Var == null) {
                zz1Var = xv1.o0;
            }
        } else {
            zz1Var = xv1.o0;
        }
        a = zz1Var;
    }
}
