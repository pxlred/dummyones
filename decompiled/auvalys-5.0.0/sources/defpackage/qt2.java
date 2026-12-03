package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class qt2 {
    public static final qt2 X;
    public static final /* synthetic */ qt2[] Y;

    /* JADX INFO: Fake field, exist only in values array */
    qt2 EF0;

    static {
        qt2 qt2Var = new qt2("Visible", 0);
        qt2 qt2Var2 = new qt2("Clip", 1);
        X = qt2Var2;
        Y = new qt2[]{qt2Var, qt2Var2, new qt2("ExpandIndicator", 2), new qt2("ExpandOrCollapseIndicator", 3)};
    }

    public static qt2 valueOf(String str) {
        return (qt2) Enum.valueOf(qt2.class, str);
    }

    public static qt2[] values() {
        return (qt2[]) Y.clone();
    }
}
