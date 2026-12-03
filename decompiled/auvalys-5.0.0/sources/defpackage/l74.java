package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class l74 {
    public static final l74 X;
    public static final l74 Y;
    public static final l74 Z;
    public static final l74 h0;
    public static final l74 i0;
    public static final /* synthetic */ l74[] j0;

    static {
        l74 l74Var = new l74("Measuring", 0);
        X = l74Var;
        l74 l74Var2 = new l74("LookaheadMeasuring", 1);
        Y = l74Var2;
        l74 l74Var3 = new l74("LayingOut", 2);
        Z = l74Var3;
        l74 l74Var4 = new l74("LookaheadLayingOut", 3);
        h0 = l74Var4;
        l74 l74Var5 = new l74("Idle", 4);
        i0 = l74Var5;
        j0 = new l74[]{l74Var, l74Var2, l74Var3, l74Var4, l74Var5};
    }

    public static l74 valueOf(String str) {
        return (l74) Enum.valueOf(l74.class, str);
    }

    public static l74[] values() {
        return (l74[]) j0.clone();
    }
}
