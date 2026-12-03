package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class s25 {
    public static final s25 X;
    public static final s25 Y;
    public static final s25 Z;
    public static final s25 h0;
    public static final /* synthetic */ s25[] i0;

    static {
        s25 s25Var = new s25("IDLE", 0);
        X = s25Var;
        s25 s25Var2 = new s25("SEARCHING", 1);
        Y = s25Var2;
        s25 s25Var3 = new s25("OFFLINE", 2);
        Z = s25Var3;
        s25 s25Var4 = new s25("DONE", 3);
        h0 = s25Var4;
        i0 = new s25[]{s25Var, s25Var2, s25Var3, s25Var4};
    }

    public static s25 valueOf(String str) {
        return (s25) Enum.valueOf(s25.class, str);
    }

    public static s25[] values() {
        return (s25[]) i0.clone();
    }
}
