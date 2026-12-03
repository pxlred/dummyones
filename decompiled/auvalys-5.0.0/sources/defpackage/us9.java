package defpackage;

import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class us9 {
    public static final List a = r55.Z(720, 1080, 1440);
    public static final List b = r55.Z(24, 30, 60);
    public static final du6 c;
    public static final du6 d;

    static {
        gu6 gu6Var = new gu6("poster_video_height");
        c = new du6("poster_video_height", 0, new z66(gu6Var, 0, (byte) 24), new bu6(gu6Var, (byte) 2));
        gu6 gu6Var2 = new gu6("poster_video_fps");
        d = new du6("poster_video_fps", 30, new z66(gu6Var2, 30, (byte) 24), new bu6(gu6Var2, (byte) 2));
    }

    public static g76 a(or6 or6Var, int i) {
        or6Var.getClass();
        int i2 = (i * 16) / 9;
        short s = or6Var.X;
        short s2 = or6Var.Y;
        g76 g76Var = s > s2 ? new g76(Integer.valueOf(i2), Integer.valueOf(i)) : new g76(Integer.valueOf(i), Integer.valueOf(i2));
        float f = s;
        float f2 = s2;
        float fMin = Math.min(((Number) g76Var.X).intValue() / f, ((Number) g76Var.Y).intValue() / f2);
        return new g76(Integer.valueOf(Math.max(2, k75.m0((f * fMin) / 2.0f) * 2)), Integer.valueOf(Math.max(2, k75.m0((f2 * fMin) / 2.0f) * 2)));
    }
}
