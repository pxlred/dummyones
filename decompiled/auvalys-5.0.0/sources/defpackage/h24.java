package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class h24 {
    public static final h24 X;
    public static final h24 Y;
    public static final /* synthetic */ h24[] Z;

    static {
        h24 h24Var = new h24("ROOM", 0);
        X = h24Var;
        h24 h24Var2 = new h24("TEMU", 1);
        Y = h24Var2;
        Z = new h24[]{h24Var, h24Var2};
    }

    public static h24 valueOf(String str) {
        return (h24) Enum.valueOf(h24.class, str);
    }

    public static h24[] values() {
        return (h24[]) Z.clone();
    }
}
