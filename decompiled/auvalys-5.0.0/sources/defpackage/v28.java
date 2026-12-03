package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class v28 {
    public static final v28 X;
    public static final v28 Y;
    public static final v28 Z;
    public static final /* synthetic */ v28[] h0;

    static {
        v28 v28Var = new v28("START", 0);
        X = v28Var;
        v28 v28Var2 = new v28("STOP", 1);
        Y = v28Var2;
        v28 v28Var3 = new v28("STOP_AND_RESET_REPLAY_CACHE", 2);
        Z = v28Var3;
        h0 = new v28[]{v28Var, v28Var2, v28Var3};
    }

    public static v28 valueOf(String str) {
        return (v28) Enum.valueOf(v28.class, str);
    }

    public static v28[] values() {
        return (v28[]) h0.clone();
    }
}
