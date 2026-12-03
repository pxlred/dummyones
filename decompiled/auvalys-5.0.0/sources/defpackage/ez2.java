package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ez2 {
    public static final ez2 X;
    public static final ez2 Y;
    public static final ez2 Z;
    public static final ez2 h0;
    public static final ez2 i0;
    public static final /* synthetic */ ez2[] j0;

    static {
        ez2 ez2Var = new ez2("ON_CONFIGURE", 0);
        X = ez2Var;
        ez2 ez2Var2 = new ez2("ON_CREATE", 1);
        Y = ez2Var2;
        ez2 ez2Var3 = new ez2("ON_UPGRADE", 2);
        Z = ez2Var3;
        ez2 ez2Var4 = new ez2("ON_DOWNGRADE", 3);
        h0 = ez2Var4;
        ez2 ez2Var5 = new ez2("ON_OPEN", 4);
        i0 = ez2Var5;
        j0 = new ez2[]{ez2Var, ez2Var2, ez2Var3, ez2Var4, ez2Var5};
    }

    public static ez2 valueOf(String str) {
        return (ez2) Enum.valueOf(ez2.class, str);
    }

    public static ez2[] values() {
        return (ez2[]) j0.clone();
    }
}
