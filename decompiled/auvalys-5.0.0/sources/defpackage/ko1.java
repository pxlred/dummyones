package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ko1 {
    public static final ko1 X;
    public static final ko1 Y;
    public static final ko1 Z;
    public static final /* synthetic */ ko1[] h0;

    static {
        ko1 ko1Var = new ko1("SEND", 0);
        X = ko1Var;
        ko1 ko1Var2 = new ko1("ALWAYS", 1);
        Y = ko1Var2;
        ko1 ko1Var3 = new ko1("NO", 2);
        Z = ko1Var3;
        h0 = new ko1[]{ko1Var, ko1Var2, ko1Var3};
    }

    public static ko1 valueOf(String str) {
        return (ko1) Enum.valueOf(ko1.class, str);
    }

    public static ko1[] values() {
        return (ko1[]) h0.clone();
    }
}
