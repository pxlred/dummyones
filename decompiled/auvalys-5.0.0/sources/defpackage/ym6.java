package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ym6 {
    public static final ym6 X;
    public static final /* synthetic */ ym6[] Y;
    public static final /* synthetic */ dg2 Z;

    static {
        ym6 ym6Var = new ym6("EPISODES", 0);
        X = ym6Var;
        ym6[] ym6VarArr = {ym6Var, new ym6("CHANNELS", 1), new ym6("DOWNLOADED", 2)};
        Y = ym6VarArr;
        Z = new dg2(ym6VarArr);
    }

    public static ym6 valueOf(String str) {
        return (ym6) Enum.valueOf(ym6.class, str);
    }

    public static ym6[] values() {
        return (ym6[]) Y.clone();
    }
}
