package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class j89 {
    public static final j89 X;
    public static final j89 Y;
    public static final j89 Z;
    public static final j89 h0;
    public static final /* synthetic */ j89[] i0;

    static {
        j89 j89Var = new j89("SYSTEM", 0);
        X = j89Var;
        j89 j89Var2 = new j89("LIGHT", 1);
        Y = j89Var2;
        j89 j89Var3 = new j89("DARK", 2);
        Z = j89Var3;
        j89 j89Var4 = new j89("BLACK", 3);
        h0 = j89Var4;
        i0 = new j89[]{j89Var, j89Var2, j89Var3, j89Var4};
    }

    public static j89 valueOf(String str) {
        return (j89) Enum.valueOf(j89.class, str);
    }

    public static j89[] values() {
        return (j89[]) i0.clone();
    }
}
