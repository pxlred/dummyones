package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class bg7 {
    public static final bg7 X;
    public static final bg7 Y;
    public static final /* synthetic */ bg7[] Z;

    static {
        bg7 bg7Var = new bg7("Ltr", 0);
        X = bg7Var;
        bg7 bg7Var2 = new bg7("Rtl", 1);
        Y = bg7Var2;
        Z = new bg7[]{bg7Var, bg7Var2};
    }

    public static bg7 valueOf(String str) {
        return (bg7) Enum.valueOf(bg7.class, str);
    }

    public static bg7[] values() {
        return (bg7[]) Z.clone();
    }
}
