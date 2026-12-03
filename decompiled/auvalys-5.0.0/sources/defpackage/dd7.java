package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class dd7 {
    public static final ed7 a;

    static {
        ed7 ed7Var = null;
        try {
            ed7Var = (ed7) Class.forName("kotlin.reflect.jvm.internal.ReflectionFactoryImpl").newInstance();
        } catch (ClassCastException | ClassNotFoundException | IllegalAccessException | InstantiationException unused) {
        }
        if (ed7Var == null) {
            ed7Var = new ed7();
        }
        a = ed7Var;
    }

    public static k21 a(Class cls) {
        a.getClass();
        return new k21(cls);
    }
}
