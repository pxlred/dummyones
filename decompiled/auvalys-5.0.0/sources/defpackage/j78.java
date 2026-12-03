package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class j78 {
    public static final j78 X;
    public static final j78 Y;
    public static final j78 Z;
    public static final j78 h0;
    public static final j78 i0;
    public static final /* synthetic */ j78[] j0;

    static {
        j78 j78Var = new j78("DEFAULT", 0);
        X = j78Var;
        j78 j78Var2 = new j78("WAVY", 1);
        Y = j78Var2;
        j78 j78Var3 = new j78("SLIM", 2);
        Z = j78Var3;
        j78 j78Var4 = new j78("SQUIGGLY", 3);
        h0 = j78Var4;
        j78 j78Var5 = new j78("IOS", 4);
        i0 = j78Var5;
        j0 = new j78[]{j78Var, j78Var2, j78Var3, j78Var4, j78Var5};
    }

    public static j78 valueOf(String str) {
        return (j78) Enum.valueOf(j78.class, str);
    }

    public static j78[] values() {
        return (j78[]) j0.clone();
    }
}
