package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class do2 {
    public static final /* synthetic */ do2[] X;
    public static final /* synthetic */ dg2 Y;

    static {
        do2[] do2VarArr = {new do2("DYNAMIC_RANGE", 0), new do2("FPS_RANGE", 1), new do2("VIDEO_STABILIZATION", 2), new do2("IMAGE_FORMAT", 3), new do2("RECORDING_QUALITY", 4)};
        X = do2VarArr;
        Y = new dg2(do2VarArr);
    }

    public static do2 valueOf(String str) {
        return (do2) Enum.valueOf(do2.class, str);
    }

    public static do2[] values() {
        return (do2[]) X.clone();
    }
}
