package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class wm9 {
    public static final wm9 X;
    public static final wm9 Y;
    public static final wm9 Z;
    public static final wm9 h0;
    public static final wm9 i0;
    public static final /* synthetic */ wm9[] j0;

    static {
        wm9 wm9Var = new wm9("PLAY", 0);
        X = wm9Var;
        wm9 wm9Var2 = new wm9("PAUSE", 1);
        Y = wm9Var2;
        wm9 wm9Var3 = new wm9("SEEK", 2);
        Z = wm9Var3;
        wm9 wm9Var4 = new wm9("SKIP", 3);
        h0 = wm9Var4;
        wm9 wm9Var5 = new wm9("NEW_QUEUE", 4);
        i0 = wm9Var5;
        j0 = new wm9[]{wm9Var, wm9Var2, wm9Var3, wm9Var4, wm9Var5};
    }

    public static wm9 valueOf(String str) {
        return (wm9) Enum.valueOf(wm9.class, str);
    }

    public static wm9[] values() {
        return (wm9[]) j0.clone();
    }
}
