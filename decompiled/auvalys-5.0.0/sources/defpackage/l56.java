package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class l56 {
    public static final l56 X;
    public static final l56 Y;
    public static final l56 Z;
    public static final l56 h0;
    public static final /* synthetic */ l56[] i0;

    static {
        l56 l56Var = new l56("NONE", 0);
        X = l56Var;
        l56 l56Var2 = new l56("PUSH", 1);
        Y = l56Var2;
        l56 l56Var3 = new l56("POP", 2);
        Z = l56Var3;
        l56 l56Var4 = new l56("FADE", 3);
        h0 = l56Var4;
        i0 = new l56[]{l56Var, l56Var2, l56Var3, l56Var4};
    }

    public static l56 valueOf(String str) {
        return (l56) Enum.valueOf(l56.class, str);
    }

    public static l56[] values() {
        return (l56[]) i0.clone();
    }
}
