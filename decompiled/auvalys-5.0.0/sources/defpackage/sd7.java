package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class sd7 {
    public static final sd7 X;
    public static final sd7 Y;
    public static final sd7 Z;
    public static final sd7 h0;
    public static final sd7 i0;
    public static final /* synthetic */ sd7[] j0;

    static {
        sd7 sd7Var = new sd7("OTHER_SONG", 0);
        X = sd7Var;
        sd7 sd7Var2 = new sd7("OTHER_VERSION", 1);
        Y = sd7Var2;
        sd7 sd7Var3 = new sd7("PAST_END", 2);
        Z = sd7Var3;
        sd7 sd7Var4 = new sd7("LENGTH", 3);
        h0 = sd7Var4;
        sd7 sd7Var5 = new sd7("EMPTY", 4);
        i0 = sd7Var5;
        j0 = new sd7[]{sd7Var, sd7Var2, sd7Var3, sd7Var4, sd7Var5};
    }

    public static sd7 valueOf(String str) {
        return (sd7) Enum.valueOf(sd7.class, str);
    }

    public static sd7[] values() {
        return (sd7[]) j0.clone();
    }
}
