package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ov2 {
    public static final ov2 X;
    public static final ov2 Y;
    public static final ov2 Z;
    public static final /* synthetic */ ov2[] h0;

    static {
        ov2 ov2Var = new ov2("Active", 0);
        X = ov2Var;
        ov2 ov2Var2 = new ov2("ActiveParent", 1);
        Y = ov2Var2;
        ov2 ov2Var3 = new ov2("Captured", 2);
        ov2 ov2Var4 = new ov2("Inactive", 3);
        Z = ov2Var4;
        h0 = new ov2[]{ov2Var, ov2Var2, ov2Var3, ov2Var4};
    }

    public static ov2 valueOf(String str) {
        return (ov2) Enum.valueOf(ov2.class, str);
    }

    public static ov2[] values() {
        return (ov2[]) h0.clone();
    }

    public final boolean a() {
        int iOrdinal = ordinal();
        if (iOrdinal == 0 || iOrdinal == 1 || iOrdinal == 2) {
            return true;
        }
        if (iOrdinal == 3) {
            return false;
        }
        k91.d();
        return false;
    }

    public final boolean b() {
        int iOrdinal = ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                return false;
            }
            if (iOrdinal != 2) {
                if (iOrdinal == 3) {
                    return false;
                }
                k91.d();
                return false;
            }
        }
        return true;
    }
}
