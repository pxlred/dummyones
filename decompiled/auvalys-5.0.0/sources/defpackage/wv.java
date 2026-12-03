package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class wv {
    public static final wv X;
    public static final wv Y;
    public static final wv Z;
    public static final /* synthetic */ wv[] h0;

    static {
        wv wvVar = new wv("ADDED", 0);
        X = wvVar;
        wv wvVar2 = new wv("NAME", 1);
        Y = wvVar2;
        wv wvVar3 = new wv("PLAY_TIME", 2);
        Z = wvVar3;
        h0 = new wv[]{wvVar, wvVar2, wvVar3};
    }

    public static wv valueOf(String str) {
        return (wv) Enum.valueOf(wv.class, str);
    }

    public static wv[] values() {
        return (wv[]) h0.clone();
    }
}
