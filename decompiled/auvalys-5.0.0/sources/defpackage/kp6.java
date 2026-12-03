package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class kp6 {
    public static final kp6 h0;
    public static final kp6 i0;
    public static final kp6 j0;
    public static final kp6 k0;
    public static final kp6 l0;
    public static final /* synthetic */ kp6[] m0;
    public static final /* synthetic */ dg2 n0;
    public final short X;
    public final boolean Y;
    public final String Z;

    static {
        kp6 kp6Var = new kp6("BODY", 0, 500);
        h0 = kp6Var;
        kp6 kp6Var2 = new kp6("BOLD", 1, 700);
        i0 = kp6Var2;
        int i = 800;
        kp6 kp6Var3 = new kp6("HEAVY", 2, i);
        j0 = kp6Var3;
        kp6 kp6Var4 = new kp6("TAG", 3, i);
        k0 = kp6Var4;
        kp6 kp6Var5 = new kp6(4, 800, "DISPLAY", "recap_bricolage", true);
        l0 = kp6Var5;
        kp6[] kp6VarArr = {kp6Var, kp6Var2, kp6Var3, kp6Var4, kp6Var5};
        m0 = kp6VarArr;
        n0 = new dg2(kp6VarArr);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public kp6(int i, int i2, String str, String str2, boolean z) {
        this.X = i2;
        this.Y = z;
        this.Z = str2;
    }

    public static kp6 valueOf(String str) {
        return (kp6) Enum.valueOf(kp6.class, str);
    }

    public static kp6[] values() {
        return (kp6[]) m0.clone();
    }

    public /* synthetic */ kp6(String str, int i, int i2) {
        this(i, i2, str, null, false);
    }
}
