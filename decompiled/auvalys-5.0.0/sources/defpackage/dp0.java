package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class dp0 {
    public static final dp0 X;
    public static final dp0 Y;
    public static final dp0 Z;
    public static final dp0 h0;
    public static final dp0 i0;
    public static final /* synthetic */ dp0[] j0;

    /* JADX INFO: Fake field, exist only in values array */
    dp0 EF0;

    static {
        dp0 dp0Var = new dp0("RELEASED", 0);
        dp0 dp0Var2 = new dp0("RELEASING", 1);
        dp0 dp0Var3 = new dp0("CLOSED", 2);
        X = dp0Var3;
        dp0 dp0Var4 = new dp0("PENDING_OPEN", 3);
        Y = dp0Var4;
        dp0 dp0Var5 = new dp0("CLOSING", 4);
        Z = dp0Var5;
        dp0 dp0Var6 = new dp0("OPENING", 5);
        h0 = dp0Var6;
        dp0 dp0Var7 = new dp0("OPEN", 6);
        i0 = dp0Var7;
        j0 = new dp0[]{dp0Var, dp0Var2, dp0Var3, dp0Var4, dp0Var5, dp0Var6, dp0Var7, new dp0("CONFIGURED", 7)};
    }

    public static dp0 valueOf(String str) {
        return (dp0) Enum.valueOf(dp0.class, str);
    }

    public static dp0[] values() {
        return (dp0[]) j0.clone();
    }
}
