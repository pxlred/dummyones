package defpackage;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class p25 {
    public static final du6 a = s22.q0("lyrics_source_order", "");
    public static final du6 b = s22.n0(new gu6("lyrics_sources_off"), le2.X);
    public static final du6 c = s22.z("lyrics_text_position", o79.X, o79.values());
    public static final du6 d = s22.m("lyrics_blur_other_lines", true);
    public static final du6 e = s22.m("lyrics_tap_to_seek", true);
    public static final du6 f = s22.m("lyrics_auto_scroll", true);
    public static final du6 g = s22.m("lyrics_hide_status_bar", false);
    public static final du6 h = s22.m("lyrics_agent_positions", true);
    public static final du6 i = s22.m("lyrics_interval_dots", true);
    public static final du6 j = s22.G("lyrics_text_size", 24.0f);
    public static final du6 k = s22.G("lyrics_line_spacing", 1.2f);
    public static final du6 l = s22.m("lyrics_small_line", true);
    public static final du6 m = s22.m("lyrics_lock_screen", false);
    public static final du6 n = s22.m("lyrics_roman_as_main", false);
    public static final du6 o = s22.m("lyrics_roman_line_by_line", false);
    public static final du6 p;

    static {
        dg2 dg2Var = aj7.s0;
        ArrayList arrayList = new ArrayList(j81.r0(dg2Var, 10));
        u1 u1Var = new u1(dg2Var, (byte) 0);
        while (u1Var.hasNext()) {
            arrayList.add(((aj7) u1Var.next()).X);
        }
        p = s22.n0(new gu6("lyrics_roman_languages"), i81.x1(arrayList));
    }

    public static fq2 a(aj0 aj0Var) {
        aj0Var.getClass();
        ww6 ww6Var = fe8.i0;
        List listR0 = rp8.r0((CharSequence) aj0Var.T0(a), new char[]{','});
        ArrayList arrayList = new ArrayList();
        for (Object obj : listR0) {
            if (!rp8.e0((String) obj)) {
                arrayList.add(obj);
            }
        }
        ww6Var.getClass();
        List listM = ww6.m(arrayList);
        Set set = (Set) aj0Var.T0(b);
        dg2 dg2Var = fe8.x0;
        ArrayList arrayList2 = new ArrayList();
        dg2Var.getClass();
        u1 u1Var = new u1(dg2Var, (byte) 0);
        while (u1Var.hasNext()) {
            Object next = u1Var.next();
            fe8 fe8Var = (fe8) next;
            if (fe8Var.h0 || !set.contains(fe8Var.X)) {
                arrayList2.add(next);
            }
        }
        return new fq2(listM, i81.x1(arrayList2));
    }
}
