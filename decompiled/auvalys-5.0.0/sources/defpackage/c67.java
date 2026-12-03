package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class c67 {
    public static final c67 X;
    public static final c67 Y;
    public static final c67 Z;
    public static final c67 h0;
    public static final c67 i0;
    public static final c67 j0;
    public static final c67 k0;
    public static final /* synthetic */ c67[] l0;

    static {
        c67 c67Var = new c67("VERIFIED_WORD", 0);
        X = c67Var;
        c67 c67Var2 = new c67("VERIFIED_LINE", 1);
        Y = c67Var2;
        c67 c67Var3 = new c67("LOOSE", 2);
        Z = c67Var3;
        c67 c67Var4 = new c67("DISTANT", 3);
        h0 = c67Var4;
        c67 c67Var5 = new c67("SHORT", 4);
        i0 = c67Var5;
        c67 c67Var6 = new c67("PLAIN", 5);
        j0 = c67Var6;
        c67 c67Var7 = new c67("REJECTED", 6);
        k0 = c67Var7;
        l0 = new c67[]{c67Var, c67Var2, c67Var3, c67Var4, c67Var5, c67Var6, c67Var7};
    }

    public static c67 valueOf(String str) {
        return (c67) Enum.valueOf(c67.class, str);
    }

    public static c67[] values() {
        return (c67[]) l0.clone();
    }
}
