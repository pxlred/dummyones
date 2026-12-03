package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class es8 {
    public static final es8 X;
    public static final es8 Y;
    public static final es8 Z;
    public static final es8 h0;
    public static final es8 i0;
    public static final /* synthetic */ es8[] j0;

    static {
        es8 es8Var = new es8("END", 0);
        X = es8Var;
        es8 es8Var2 = new es8("ROLLBACK", 1);
        Y = es8Var2;
        es8 es8Var3 = new es8("BEGIN_EXCLUSIVE", 2);
        Z = es8Var3;
        es8 es8Var4 = new es8("BEGIN_IMMEDIATE", 3);
        h0 = es8Var4;
        es8 es8Var5 = new es8("BEGIN_DEFERRED", 4);
        i0 = es8Var5;
        j0 = new es8[]{es8Var, es8Var2, es8Var3, es8Var4, es8Var5};
    }

    public static es8 valueOf(String str) {
        return (es8) Enum.valueOf(es8.class, str);
    }

    public static es8[] values() {
        return (es8[]) j0.clone();
    }
}
