package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class gr5 {
    public static final gr5 X;
    public static final /* synthetic */ gr5[] Y;

    static {
        gr5 gr5Var = new gr5("Default", 0);
        X = gr5Var;
        Y = new gr5[]{gr5Var, new gr5("UserInput", 1), new gr5("PreventUserInput", 2)};
    }

    public static gr5 valueOf(String str) {
        return (gr5) Enum.valueOf(gr5.class, str);
    }

    public static gr5[] values() {
        return (gr5[]) Y.clone();
    }
}
