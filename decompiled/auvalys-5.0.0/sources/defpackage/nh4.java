package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class nh4 {
    private static final /* synthetic */ cg2 $ENTRIES;
    private static final /* synthetic */ nh4[] $VALUES;
    public static final lh4 Companion;
    public static final nh4 ON_ANY;
    public static final nh4 ON_CREATE;
    public static final nh4 ON_DESTROY;
    public static final nh4 ON_PAUSE;
    public static final nh4 ON_RESUME;
    public static final nh4 ON_START;
    public static final nh4 ON_STOP;

    static {
        nh4 nh4Var = new nh4("ON_CREATE", 0);
        ON_CREATE = nh4Var;
        nh4 nh4Var2 = new nh4("ON_START", 1);
        ON_START = nh4Var2;
        nh4 nh4Var3 = new nh4("ON_RESUME", 2);
        ON_RESUME = nh4Var3;
        nh4 nh4Var4 = new nh4("ON_PAUSE", 3);
        ON_PAUSE = nh4Var4;
        nh4 nh4Var5 = new nh4("ON_STOP", 4);
        ON_STOP = nh4Var5;
        nh4 nh4Var6 = new nh4("ON_DESTROY", 5);
        ON_DESTROY = nh4Var6;
        nh4 nh4Var7 = new nh4("ON_ANY", 6);
        ON_ANY = nh4Var7;
        nh4[] nh4VarArr = {nh4Var, nh4Var2, nh4Var3, nh4Var4, nh4Var5, nh4Var6, nh4Var7};
        $VALUES = nh4VarArr;
        $ENTRIES = new dg2(nh4VarArr);
        Companion = new lh4();
    }

    public static nh4 valueOf(String str) {
        return (nh4) Enum.valueOf(nh4.class, str);
    }

    public static nh4[] values() {
        return (nh4[]) $VALUES.clone();
    }

    public final oh4 a() {
        switch (mh4.a[ordinal()]) {
            case 1:
            case 2:
                return oh4.Z;
            case 3:
            case 4:
                return oh4.h0;
            case 5:
                return oh4.i0;
            case 6:
                return oh4.X;
            case 7:
                throw new IllegalArgumentException(this + " has no target state");
            default:
                k91.d();
                return null;
        }
    }
}
