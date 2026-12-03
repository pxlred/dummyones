package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class og7 {
    public static final og7 X;
    public static final og7 Y;
    public static final og7 Z;
    public static final og7 h0;
    public static final og7 i0;
    public static final og7 j0;
    public static final /* synthetic */ og7[] k0;

    static {
        og7 og7Var = new og7("NOT_A_BACKUP", 0);
        X = og7Var;
        og7 og7Var2 = new og7("DB_UNREADABLE", 1);
        Y = og7Var2;
        og7 og7Var3 = new og7("DB_NEWER", 2);
        Z = og7Var3;
        og7 og7Var4 = new og7("DB_OLDER", 3);
        h0 = og7Var4;
        og7 og7Var5 = new og7("DB_DIFFERENT", 4);
        i0 = og7Var5;
        og7 og7Var6 = new og7("OLD_AURALYS", 5);
        j0 = og7Var6;
        k0 = new og7[]{og7Var, og7Var2, og7Var3, og7Var4, og7Var5, og7Var6};
    }

    public static og7 valueOf(String str) {
        return (og7) Enum.valueOf(og7.class, str);
    }

    public static og7[] values() {
        return (og7[]) k0.clone();
    }
}
