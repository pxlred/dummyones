package defpackage;

import ai.onnxruntime.R;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class bh3 {
    public static final List a = r55.Z(r55.Z("general", "sound_playback", "look", "performance", "lyrics", "island"), r55.Z("data", "about"));
    public static final Map b = q65.i0(new g76("account", Integer.valueOf(R.string.settings_part_account)), new g76("general", Integer.valueOf(R.string.settings_part_general)), new g76("sound_playback", Integer.valueOf(R.string.settings_part_playback)), new g76("look", Integer.valueOf(R.string.settings_part_look)), new g76("performance", Integer.valueOf(R.string.perf_title)), new g76("lyrics", Integer.valueOf(R.string.settings_part_lyrics)), new g76("island", Integer.valueOf(R.string.settings_part_island)), new g76("data", Integer.valueOf(R.string.settings_part_data)), new g76("about", Integer.valueOf(R.string.settings_part_about)));
    public static final Map c = q65.i0(new g76("general", Integer.valueOf(R.string.settings_cap_general)), new g76("sound_playback", Integer.valueOf(R.string.settings_cap_playback)), new g76("look", Integer.valueOf(R.string.settings_cap_look)), new g76("performance", Integer.valueOf(R.string.perf_hub_caption)), new g76("lyrics", Integer.valueOf(R.string.settings_cap_lyrics)), new g76("island", Integer.valueOf(R.string.settings_cap_island)), new g76("data", Integer.valueOf(R.string.settings_cap_data)), new g76("about", Integer.valueOf(R.string.settings_cap_about)), new g76("pc_sync", Integer.valueOf(R.string.settings_cap_pc_sync)));
    public static final Map d = q65.i0(new g76("look_theme", "look"), new g76("lyrics_translation", "lyrics"), new g76("lyrics_romanization", "lyrics"), new g76("pc_sync", "account"), new g76("spotify", "account"), new g76("auvalys_account", "account"), new g76("auvalys_profile", "account"), new g76("about_licences", "about"));

    public static int a(String str) {
        ArrayList arrayListB1 = i81.b1(r55.Y("account"), j81.s0(a));
        String str2 = (String) d.get(str);
        if (str2 == null) {
            str2 = str;
        }
        int iIndexOf = arrayListB1.indexOf(str2);
        if (iIndexOf < 0) {
            iIndexOf = arrayListB1.size();
        }
        return (iIndexOf * 10) + (!str2.equals(str) ? 1 : 0);
    }
}
