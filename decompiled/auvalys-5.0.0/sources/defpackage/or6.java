package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class or6 {
    public static final nr6 Companion;
    public static final g84 h0;
    public static final or6 i0;
    public static final /* synthetic */ or6[] j0;
    public static final /* synthetic */ dg2 k0;
    public final short X;
    public final short Y;
    public final String Z;

    static {
        or6 or6Var = new or6(0, 1080, 1920, "R9x16", "9:16");
        i0 = or6Var;
        or6[] or6VarArr = {or6Var, new or6(1, 1920, 1080, "R16x9", "16:9"), new or6(2, 1080, 1350, "R4x5", "4:5"), new or6(3, 1080, 1080, "R1x1", "1:1"), new or6(4, 1080, 1440, "R3x4", "3:4"), new or6(5, 1440, 1080, "R4x3", "4:3"), new or6(6, 1080, 1620, "R2x3", "2:3"), new or6(7, 1620, 1080, "R3x2", "3:2")};
        j0 = or6VarArr;
        k0 = new dg2(or6VarArr);
        Companion = new nr6();
        h0 = q42.I(fc4.X, new yi6((byte) 17));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public or6(int i, int i2, int i3, String str, String str2) {
        this.X = i2;
        this.Y = i3;
        this.Z = str2;
    }

    public static or6 valueOf(String str) {
        return (or6) Enum.valueOf(or6.class, str);
    }

    public static or6[] values() {
        return (or6[]) j0.clone();
    }
}
