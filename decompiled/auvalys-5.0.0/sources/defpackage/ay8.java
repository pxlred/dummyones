package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ay8 {
    public static final ay8 X;
    public static final /* synthetic */ ay8[] Y;
    public static final /* synthetic */ dg2 Z;

    static {
        ay8 ay8Var = new ay8("EXPAND", 0);
        X = ay8Var;
        ay8[] ay8VarArr = {ay8Var, new ay8("OPEN_APP", 1), new ay8("PLAY_PAUSE", 2)};
        Y = ay8VarArr;
        Z = new dg2(ay8VarArr);
    }

    public static ay8 valueOf(String str) {
        return (ay8) Enum.valueOf(ay8.class, str);
    }

    public static ay8[] values() {
        return (ay8[]) Y.clone();
    }
}
