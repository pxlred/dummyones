package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class xs7 {
    public static final xs7 X;
    public static final xs7 Y;
    public static final /* synthetic */ xs7[] Z;

    static {
        xs7 xs7Var = new xs7("Inherit", 0);
        X = xs7Var;
        xs7 xs7Var2 = new xs7("SecureOn", 1);
        Y = xs7Var2;
        Z = new xs7[]{xs7Var, xs7Var2, new xs7("SecureOff", 2)};
    }

    public static xs7 valueOf(String str) {
        return (xs7) Enum.valueOf(xs7.class, str);
    }

    public static xs7[] values() {
        return (xs7[]) Z.clone();
    }
}
