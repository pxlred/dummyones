package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class br1 {
    public static final br1 X;
    public static final br1 Y;
    public static final /* synthetic */ br1[] Z;

    static {
        br1 br1Var = new br1("FAST", 0);
        X = br1Var;
        br1 br1Var2 = new br1("FINE", 1);
        Y = br1Var2;
        Z = new br1[]{br1Var, br1Var2};
    }

    public static br1 valueOf(String str) {
        return (br1) Enum.valueOf(br1.class, str);
    }

    public static br1[] values() {
        return (br1[]) Z.clone();
    }
}
