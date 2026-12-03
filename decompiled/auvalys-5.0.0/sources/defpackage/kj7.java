package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class kj7 {
    public static final kj7 X;
    public static final kj7 Y;
    public static final /* synthetic */ kj7[] Z;

    /* JADX INFO: Fake field, exist only in values array */
    kj7 EF0;

    static {
        kj7 kj7Var = new kj7("AUTOMATIC", 0);
        kj7 kj7Var2 = new kj7("TRUNCATE", 1);
        X = kj7Var2;
        kj7 kj7Var3 = new kj7("WRITE_AHEAD_LOGGING", 2);
        Y = kj7Var3;
        Z = new kj7[]{kj7Var, kj7Var2, kj7Var3};
    }

    public static kj7 valueOf(String str) {
        return (kj7) Enum.valueOf(kj7.class, str);
    }

    public static kj7[] values() {
        return (kj7[]) Z.clone();
    }
}
