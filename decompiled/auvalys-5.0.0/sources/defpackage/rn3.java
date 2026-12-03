package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class rn3 {
    public static final rn3 X;
    public static final rn3 Y;
    public static final /* synthetic */ rn3[] Z;

    static {
        rn3 rn3Var = new rn3("CSV", 0);
        X = rn3Var;
        rn3 rn3Var2 = new rn3("M3U", 1);
        Y = rn3Var2;
        Z = new rn3[]{rn3Var, rn3Var2};
    }

    public static rn3 valueOf(String str) {
        return (rn3) Enum.valueOf(rn3.class, str);
    }

    public static rn3[] values() {
        return (rn3[]) Z.clone();
    }
}
