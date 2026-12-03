package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ju0 {
    public static final ju0 X;
    public static final ju0 Y;
    public static final ju0 Z;
    public static final ju0 h0;
    public static final ju0 i0;
    public static final /* synthetic */ ju0[] j0;

    static {
        ju0 ju0Var = new ju0("PENDING", 0);
        X = ju0Var;
        ju0 ju0Var2 = new ju0("CREATING", 1);
        Y = ju0Var2;
        ju0 ju0Var3 = new ju0("CREATED", 2);
        Z = ju0Var3;
        ju0 ju0Var4 = new ju0("CLOSING", 3);
        h0 = ju0Var4;
        ju0 ju0Var5 = new ju0("CLOSED", 4);
        i0 = ju0Var5;
        j0 = new ju0[]{ju0Var, ju0Var2, ju0Var3, ju0Var4, ju0Var5};
    }

    public static ju0 valueOf(String str) {
        return (ju0) Enum.valueOf(ju0.class, str);
    }

    public static ju0[] values() {
        return (ju0[]) j0.clone();
    }
}
