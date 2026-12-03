package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class vy7 {
    public static final vy7 X;
    public static final vy7 Y;
    public static final vy7 Z;
    public static final /* synthetic */ vy7[] h0;

    static {
        vy7 vy7Var = new vy7("PENDING", 0);
        X = vy7Var;
        vy7 vy7Var2 = new vy7("CREATING", 1);
        Y = vy7Var2;
        vy7 vy7Var3 = new vy7("CREATED", 2);
        Z = vy7Var3;
        h0 = new vy7[]{vy7Var, vy7Var2, vy7Var3};
    }

    public static vy7 valueOf(String str) {
        return (vy7) Enum.valueOf(vy7.class, str);
    }

    public static vy7[] values() {
        return (vy7[]) h0.clone();
    }
}
