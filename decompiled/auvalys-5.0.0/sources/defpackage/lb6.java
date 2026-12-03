package defpackage;

import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class lb6 {
    public static final du6 a;
    public static final du6 b;
    public static final List c;
    public static final du6 d;
    public static final du6 e;
    public static final du6 f;
    public static final List g;

    static {
        bb6[] bb6VarArrValues = bb6.values();
        bb6 bb6Var = bb6.X;
        a = s22.z("perf_level", bb6Var, bb6VarArrValues);
        du6 du6VarM = s22.m("perf_custom_glass_blur", true);
        b = du6VarM;
        c = r55.Z(du6VarM, s22.m("perf_custom_glass_lens", true), s22.m("perf_custom_lyric_blur", true), s22.m("perf_custom_animated_covers", true), s22.m("perf_custom_smooth_motion", true), s22.m("perf_custom_high_refresh", true), s22.m("perf_custom_full_images", true), s22.m("perf_custom_prepare_screens", true), s22.m("perf_custom_video_1080", true));
        d = s22.z("perf_test_pick", bb6Var, bb6.values());
        e = s22.G("perf_test_fps", 0.0f);
        f = s22.G("perf_test_slow", 0.0f);
        g = r55.Z("look_glass_blur", "look_glass_lens", "canvas_enabled", "look_high_refresh_rate");
    }
}
