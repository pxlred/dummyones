package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ru0 {
    public static final ru0 X;
    public static final ru0 Y;
    public static final /* synthetic */ ru0[] Z;
    public static final /* synthetic */ dg2 h0;

    static {
        ru0 ru0Var = new ru0("CARD", 0);
        X = ru0Var;
        ru0 ru0Var2 = new ru0("ROW", 1);
        Y = ru0Var2;
        ru0[] ru0VarArr = {ru0Var, ru0Var2};
        Z = ru0VarArr;
        h0 = new dg2(ru0VarArr);
    }

    public static ru0 valueOf(String str) {
        return (ru0) Enum.valueOf(ru0.class, str);
    }

    public static ru0[] values() {
        return (ru0[]) Z.clone();
    }
}
