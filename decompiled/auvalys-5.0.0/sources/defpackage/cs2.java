package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class cs2 {
    public static final cs2 X;
    public static final cs2 Y;
    public static final /* synthetic */ cs2[] Z;

    static {
        cs2 cs2Var = new cs2("SPEAKER", 0);
        X = cs2Var;
        cs2 cs2Var2 = new cs2("DEVICE", 1);
        Y = cs2Var2;
        Z = new cs2[]{cs2Var, cs2Var2};
    }

    public static cs2 valueOf(String str) {
        return (cs2) Enum.valueOf(cs2.class, str);
    }

    public static cs2[] values() {
        return (cs2[]) Z.clone();
    }
}
