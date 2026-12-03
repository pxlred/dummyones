package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class fu3 {
    public static final fu3 X;
    public static final fu3 Y;
    public static final fu3 Z;
    public static final fu3 h0;
    public static final /* synthetic */ fu3[] i0;

    static {
        fu3 fu3Var = new fu3("IGNORED", 0);
        X = fu3Var;
        fu3 fu3Var2 = new fu3("SCHEDULED", 1);
        Y = fu3Var2;
        fu3 fu3Var3 = new fu3("DEFERRED", 2);
        Z = fu3Var3;
        fu3 fu3Var4 = new fu3("IMMINENT", 3);
        h0 = fu3Var4;
        i0 = new fu3[]{fu3Var, fu3Var2, fu3Var3, fu3Var4};
    }

    public static fu3 valueOf(String str) {
        return (fu3) Enum.valueOf(fu3.class, str);
    }

    public static fu3[] values() {
        return (fu3[]) i0.clone();
    }
}
