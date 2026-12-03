package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class i91 {
    public static final zh0 a = new zh0("alpha", 0.0f, 1.0f);

    public static final void a(String str) {
        jk4 jk4VarI = r55.I();
        for (int i = 0; i < str.length(); i++) {
            jk4VarI.add(new zh0(String.valueOf(str.charAt(i)), 0.0f, 1.0f));
        }
        jk4VarI.add(a);
        r55.A(jk4VarI);
    }
}
