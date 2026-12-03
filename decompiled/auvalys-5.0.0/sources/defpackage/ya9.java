package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ya9 {
    public static final ya9 X;
    public static final ya9 Y;
    public static final ya9 Z;
    public static final /* synthetic */ ya9[] h0;

    static {
        ya9 ya9Var = new ya9("SAME", 0);
        X = ya9Var;
        ya9 ya9Var2 = new ya9("OTHER_SONG", 1);
        Y = ya9Var2;
        ya9 ya9Var3 = new ya9("OTHER_VERSION", 2);
        Z = ya9Var3;
        h0 = new ya9[]{ya9Var, ya9Var2, ya9Var3};
    }

    public static ya9 valueOf(String str) {
        return (ya9) Enum.valueOf(ya9.class, str);
    }

    public static ya9[] values() {
        return (ya9[]) h0.clone();
    }
}
