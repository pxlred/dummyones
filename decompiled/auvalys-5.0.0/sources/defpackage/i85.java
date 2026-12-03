package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class i85 {
    public static final i85 X;
    public static final i85 Y;
    public static final /* synthetic */ i85[] Z;

    static {
        i85 i85Var = new i85("Width", 0);
        X = i85Var;
        i85 i85Var2 = new i85("Height", 1);
        Y = i85Var2;
        Z = new i85[]{i85Var, i85Var2};
    }

    public static i85 valueOf(String str) {
        return (i85) Enum.valueOf(i85.class, str);
    }

    public static i85[] values() {
        return (i85[]) Z.clone();
    }
}
