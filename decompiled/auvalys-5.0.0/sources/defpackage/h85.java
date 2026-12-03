package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class h85 {
    public static final h85 X;
    public static final h85 Y;
    public static final /* synthetic */ h85[] Z;

    static {
        h85 h85Var = new h85("Min", 0);
        X = h85Var;
        h85 h85Var2 = new h85("Max", 1);
        Y = h85Var2;
        Z = new h85[]{h85Var, h85Var2};
    }

    public static h85 valueOf(String str) {
        return (h85) Enum.valueOf(h85.class, str);
    }

    public static h85[] values() {
        return (h85[]) Z.clone();
    }
}
