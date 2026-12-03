package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class np7 {
    public static final np7 X;
    public static final np7 Y;
    public static final np7 Z;
    public static final np7 h0;
    public static final /* synthetic */ np7[] i0;

    static {
        np7 np7Var = new np7("STILL", 0);
        X = np7Var;
        np7 np7Var2 = new np7("MOTION", 1);
        Y = np7Var2;
        np7 np7Var3 = new np7("VIDEO_EXPORT", 2);
        Z = np7Var3;
        np7 np7Var4 = new np7("VIDEO_PREVIEW", 3);
        h0 = np7Var4;
        i0 = new np7[]{np7Var, np7Var2, np7Var3, np7Var4};
    }

    public static np7 valueOf(String str) {
        return (np7) Enum.valueOf(np7.class, str);
    }

    public static np7[] values() {
        return (np7[]) i0.clone();
    }
}
