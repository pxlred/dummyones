package defpackage;

import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class h51 {
    public static final h51 a = new h51();
    public static final List b = r55.Z(24, 12, 6, 3, 0);
    public static final Set c = rt.i1(new String[]{"artist_aliases", "you_streak_recoveries"});
    public static final Set d = rt.i1(new String[]{"island_enabled", "island_x", "island_land_x", "island_distance", "island_land_distance", "island_camera_gap", "island_fit_camera", "island_custom_top", "island_custom_bottom", "island_position_mode", "island_shift", "lyrics_lock_screen", "look_launcher_icon", "look_density", "local_last_scan_at", "local_permission_asked", "privacy_history_cleared_at", "you_cleared_up_to_day", "you_stats_playlists_built_at", "update_notified_code"});
    public static final List e = r55.Y("perf_");
    public static final p34 f = o32.e(new h11(9));

    public static final String a(h34 h34Var) {
        x34 x34Var = h34Var instanceof x34 ? (x34) h34Var : null;
        h34 h34Var2 = x34Var != null ? (h34) x34Var.get("k") : null;
        c44 c44Var = h34Var2 instanceof c44 ? (c44) h34Var2 : null;
        if (c44Var != null) {
            if (!c44Var.b()) {
                c44Var = null;
            }
            if (c44Var != null) {
                return c44Var.a();
            }
        }
        return null;
    }

    public static boolean b(String str) {
        str.getClass();
        return zp8.N(str, "auto:", false) || zp8.N(str, "stats:", false);
    }

    public static boolean c(String str) {
        str.getClass();
        if (!ts7.a(str) && !d.contains(str)) {
            List list = e;
            if (list != null && list.isEmpty()) {
                return true;
            }
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (zp8.N(str, (String) it.next(), false)) {
                }
            }
            return true;
        }
        return false;
    }

    public static String d(String str) {
        String string;
        if (str == null || (string = rp8.D0(str).toString()) == null) {
            return null;
        }
        if ((zp8.N(string, "https://", false) || zp8.N(string, "http://", false)) && string.length() <= 2000) {
            return string;
        }
        return null;
    }
}
