package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class se9 {
    public static final se9 X;
    public static final se9 Y;
    public static final /* synthetic */ se9[] Z;

    static {
        se9 se9Var = new se9("TRANSLATION", 0);
        X = se9Var;
        se9 se9Var2 = new se9("TRANSCRIPTION", 1);
        Y = se9Var2;
        Z = new se9[]{se9Var, se9Var2};
    }

    public static se9 valueOf(String str) {
        return (se9) Enum.valueOf(se9.class, str);
    }

    public static se9[] values() {
        return (se9[]) Z.clone();
    }
}
