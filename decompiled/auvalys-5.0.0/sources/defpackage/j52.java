package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class j52 {
    public static final j52 X;
    public static final j52 Y;
    public static final j52 Z;
    public static final j52 h0;
    public static final /* synthetic */ j52[] i0;

    static {
        j52 j52Var = new j52("Up", 0);
        X = j52Var;
        j52 j52Var2 = new j52("Drag", 1);
        Y = j52Var2;
        j52 j52Var3 = new j52("Timeout", 2);
        Z = j52Var3;
        j52 j52Var4 = new j52("Cancel", 3);
        h0 = j52Var4;
        i0 = new j52[]{j52Var, j52Var2, j52Var3, j52Var4};
    }

    public static j52 valueOf(String str) {
        return (j52) Enum.valueOf(j52.class, str);
    }

    public static j52[] values() {
        return (j52[]) i0.clone();
    }
}
