package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class j21 {
    public static final j21 X;
    public static final j21 Y;
    public static final j21 Z;
    public static final /* synthetic */ j21[] h0;

    static {
        j21 j21Var = new j21("NONE", 0);
        X = j21Var;
        j21 j21Var2 = new j21("ALL_JSON_OBJECTS", 1);
        Y = j21Var2;
        j21 j21Var3 = new j21("POLYMORPHIC", 2);
        Z = j21Var3;
        h0 = new j21[]{j21Var, j21Var2, j21Var3};
    }

    public static j21 valueOf(String str) {
        return (j21) Enum.valueOf(j21.class, str);
    }

    public static j21[] values() {
        return (j21[]) h0.clone();
    }
}
