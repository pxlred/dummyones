package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class r25 {
    public static final r25 X;
    public static final r25 Y;
    public static final r25 Z;
    public static final /* synthetic */ r25[] h0;

    static {
        r25 r25Var = new r25("AUTO", 0);
        X = r25Var;
        r25 r25Var2 = new r25("REFETCH", 1);
        Y = r25Var2;
        r25 r25Var3 = new r25("AUTOMATIC_PICK", 2);
        Z = r25Var3;
        h0 = new r25[]{r25Var, r25Var2, r25Var3};
    }

    public static r25 valueOf(String str) {
        return (r25) Enum.valueOf(r25.class, str);
    }

    public static r25[] values() {
        return (r25[]) h0.clone();
    }
}
