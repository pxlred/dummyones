package defpackage;

import ai.onnxruntime.R;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class vg6 implements h13 {
    public final /* synthetic */ byte X;

    public /* synthetic */ vg6(byte b) {
        this.X = b;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) throws Exception {
        rm7 rm7VarZ0;
        int i;
        int i2;
        Integer numValueOf;
        String strX;
        int i3;
        byte b = this.X;
        ek1 ek1Var = null;
        dj9 dj9Var = dj9.a;
        switch (b) {
            case 0:
                nz7 nz7Var = (nz7) obj;
                nz7Var.getClass();
                nz7Var.b(R.string.hifi_title, Integer.valueOf(R.string.hifi_subtitle));
                nz7Var.b(R.string.hifi_quality_wifi, null);
                nz7Var.b(R.string.hifi_quality_mobile, null);
                nz7Var.b(R.string.playback_quality_wifi, null);
                nz7Var.b(R.string.playback_quality_mobile, null);
                nz7Var.b(R.string.playback_quality_download, null);
                nz7Var.b(R.string.playback_data_saver, Integer.valueOf(R.string.playback_data_saver_desc));
                nz7Var.b(R.string.playback_data_saver_mobile, null);
                nz7Var.b(R.string.sound_normalization, null);
                nz7Var.b(R.string.sound_loudness_level, null);
                nz7Var.b(R.string.sound_skip_silence, null);
                nz7Var.b(R.string.playback_crossfade, null);
                nz7Var.b(R.string.playback_crossfade_seconds, null);
                nz7Var.b(R.string.playback_crossfade_skip_gapless, Integer.valueOf(R.string.playback_crossfade_skip_gapless_desc));
                nz7Var.b(R.string.settings_equalizer_row, null);
                nz7Var.b(R.string.sound_normalization_off_speaker, null);
                return dj9Var;
            case 1:
                nz7 nz7Var2 = (nz7) obj;
                nz7Var2.getClass();
                nz7Var2.b(R.string.output_precision, null);
                nz7Var2.b(R.string.output_prefer_usb, Integer.valueOf(R.string.output_prefer_usb_desc));
                nz7Var2.b(R.string.output_now, null);
                return dj9Var;
            case 2:
                nz7 nz7Var3 = (nz7) obj;
                wl1.w(nz7Var3, R.string.playback_persistent_queue, null, R.string.playback_auto_load_more, null);
                nz7Var3.b(R.string.playback_auto_radio, Integer.valueOf(R.string.playback_auto_radio_desc));
                nz7Var3.b(R.string.playback_autoplay, null);
                nz7Var3.b(R.string.playback_autoplay_no_repeat, null);
                nz7Var3.b(R.string.playback_no_autoload_repeat_all, null);
                nz7Var3.b(R.string.playback_similar_content, null);
                nz7Var3.b(R.string.playback_persistent_shuffle, Integer.valueOf(R.string.playback_persistent_shuffle_desc));
                nz7Var3.b(R.string.playback_remember_shuffle_repeat, Integer.valueOf(R.string.playback_remember_shuffle_repeat_desc));
                nz7Var3.b(R.string.playback_shuffle_list_first, Integer.valueOf(R.string.playback_shuffle_list_first_desc));
                nz7Var3.b(R.string.playback_no_duplicates, Integer.valueOf(R.string.playback_no_duplicates_desc));
                nz7Var3.b(R.string.playback_auto_skip_error, null);
                return dj9Var;
            case 3:
                nz7 nz7Var4 = (nz7) obj;
                wl1.w(nz7Var4, R.string.playback_sleep_auto, null, R.string.playback_sleep_repeat, null);
                nz7Var4.b(R.string.playback_sleep_stop_at_end, null);
                nz7Var4.b(R.string.playback_sleep_fade, null);
                return dj9Var;
            case 4:
                nz7 nz7Var5 = (nz7) obj;
                nz7Var5.getClass();
                nz7Var5.b(R.string.playback_alarm_add, null);
                return dj9Var;
            case 5:
                nz7 nz7Var6 = (nz7) obj;
                wl1.w(nz7Var6, R.string.playback_resume_bluetooth, null, R.string.playback_stop_on_task_clear, null);
                nz7Var6.b(R.string.playback_pause_on_mute, null);
                nz7Var6.b(R.string.playback_keep_playing_games, null);
                nz7Var6.b(R.string.look_keep_screen_on, null);
                nz7Var6.b(R.string.playback_video_mode, null);
                nz7Var6.b(R.string.playback_video_autoplay, null);
                return dj9Var;
            case 6:
                y95 y95Var = (y95) obj;
                y95Var.getClass();
                y95Var.u(!y95Var.B0());
                return dj9Var;
            case 7:
                y95 y95Var2 = (y95) obj;
                y95Var2.getClass();
                int iK = y95Var2.k();
                y95Var2.n0(iK != 0 ? iK != 2 ? 0 : 1 : 2);
                return dj9Var;
            case 8:
                y95 y95Var3 = (y95) obj;
                y95Var3.getClass();
                y95Var3.S();
                return dj9Var;
            case 9:
                y95 y95Var4 = (y95) obj;
                y95Var4.getClass();
                y95Var4.F0();
                return dj9Var;
            case DictionaryEntry.BASE_FORM /* 10 */:
                y95 y95Var5 = (y95) obj;
                y95Var5.getClass();
                if (y95Var5.s()) {
                    y95Var5.e();
                } else {
                    y95Var5.j();
                }
                return dj9Var;
            case DictionaryEntry.READING /* 11 */:
                z63 z63Var = (z63) obj;
                z63Var.getClass();
                z63Var.m(0.0f);
                return dj9Var;
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                ((Long) obj).getClass();
                return dj9Var;
            case 13:
                pm7 pm7Var = (pm7) obj;
                pm7Var.getClass();
                rm7VarZ0 = pm7Var.z0("SELECT * FROM playlist ORDER BY pinned DESC, updatedAt DESC");
                try {
                    int iD = d6.D(rm7VarZ0, "id");
                    int iD2 = d6.D(rm7VarZ0, "title");
                    int iD3 = d6.D(rm7VarZ0, "author");
                    int iD4 = d6.D(rm7VarZ0, "thumbnailUrl");
                    int iD5 = d6.D(rm7VarZ0, "remoteId");
                    int iD6 = d6.D(rm7VarZ0, "editable");
                    int iD7 = d6.D(rm7VarZ0, "pinned");
                    int iD8 = d6.D(rm7VarZ0, "createdAt");
                    int iD9 = d6.D(rm7VarZ0, "updatedAt");
                    int iD10 = d6.D(rm7VarZ0, "importedFrom");
                    int iD11 = d6.D(rm7VarZ0, "remoteSongCount");
                    ArrayList arrayList = new ArrayList();
                    while (rm7VarZ0.u0()) {
                        arrayList.add(new fk6(rm7VarZ0.X(iD), rm7VarZ0.X(iD2), rm7VarZ0.isNull(iD3) ? null : rm7VarZ0.X(iD3), rm7VarZ0.isNull(iD4) ? null : rm7VarZ0.X(iD4), rm7VarZ0.isNull(iD5) ? null : rm7VarZ0.X(iD5), ((int) rm7VarZ0.getLong(iD6)) != 0, ((int) rm7VarZ0.getLong(iD7)) != 0, rm7VarZ0.getLong(iD8), rm7VarZ0.getLong(iD9), rm7VarZ0.isNull(iD10) ? null : rm7VarZ0.X(iD10), rm7VarZ0.isNull(iD11) ? null : Integer.valueOf((int) rm7VarZ0.getLong(iD11))));
                    }
                    return arrayList;
                } finally {
                }
            case 14:
                pm7 pm7Var2 = (pm7) obj;
                pm7Var2.getClass();
                rm7VarZ0 = pm7Var2.z0("SELECT playlist_song.playlistId AS playlistId, COUNT(*) AS count, COALESCE(SUM(song.durationSec), 0) AS totalSec FROM playlist_song LEFT JOIN song ON song.id = playlist_song.songId GROUP BY playlist_song.playlistId");
                try {
                    ArrayList arrayList2 = new ArrayList();
                    while (rm7VarZ0.u0()) {
                        arrayList2.add(new lm6(rm7VarZ0.getLong(2), (int) rm7VarZ0.getLong(1), rm7VarZ0.X(0)));
                    }
                    return arrayList2;
                } finally {
                }
            case 15:
                pm7 pm7Var3 = (pm7) obj;
                pm7Var3.getClass();
                rm7VarZ0 = pm7Var3.z0("SELECT * FROM playlist");
                try {
                    int iD12 = d6.D(rm7VarZ0, "id");
                    int iD13 = d6.D(rm7VarZ0, "title");
                    int iD14 = d6.D(rm7VarZ0, "author");
                    int iD15 = d6.D(rm7VarZ0, "thumbnailUrl");
                    int iD16 = d6.D(rm7VarZ0, "remoteId");
                    int iD17 = d6.D(rm7VarZ0, "editable");
                    int iD18 = d6.D(rm7VarZ0, "pinned");
                    int iD19 = d6.D(rm7VarZ0, "createdAt");
                    int iD20 = d6.D(rm7VarZ0, "updatedAt");
                    int iD21 = d6.D(rm7VarZ0, "importedFrom");
                    int iD22 = d6.D(rm7VarZ0, "remoteSongCount");
                    ArrayList arrayList3 = new ArrayList();
                    while (rm7VarZ0.u0()) {
                        arrayList3.add(new fk6(rm7VarZ0.X(iD12), rm7VarZ0.X(iD13), rm7VarZ0.isNull(iD14) ? null : rm7VarZ0.X(iD14), rm7VarZ0.isNull(iD15) ? null : rm7VarZ0.X(iD15), rm7VarZ0.isNull(iD16) ? null : rm7VarZ0.X(iD16), ((int) rm7VarZ0.getLong(iD17)) != 0, ((int) rm7VarZ0.getLong(iD18)) != 0, rm7VarZ0.getLong(iD19), rm7VarZ0.getLong(iD20), rm7VarZ0.isNull(iD21) ? null : rm7VarZ0.X(iD21), rm7VarZ0.isNull(iD22) ? null : Integer.valueOf((int) rm7VarZ0.getLong(iD22))));
                    }
                    return arrayList3;
                } finally {
                }
            case 16:
                a34 a34Var = (a34) obj;
                a34Var.getClass();
                a34Var.c = true;
                return dj9Var;
            case 17:
                Byte b2 = (Byte) obj;
                b2.byteValue();
                return String.format("%02x", Arrays.copyOf(new Object[]{b2}, 1));
            case 18:
                a34 a34Var2 = (a34) obj;
                a34Var2.getClass();
                a34Var2.c = true;
                return dj9Var;
            case 19:
                pm7 pm7Var4 = (pm7) obj;
                pm7Var4.getClass();
                rm7VarZ0 = pm7Var4.z0("SELECT * FROM podcast WHERE savedAt IS NOT NULL ORDER BY savedAt DESC");
                try {
                    int iD23 = d6.D(rm7VarZ0, "id");
                    int iD24 = d6.D(rm7VarZ0, "title");
                    int iD25 = d6.D(rm7VarZ0, "author");
                    int iD26 = d6.D(rm7VarZ0, "thumbnailUrl");
                    int iD27 = d6.D(rm7VarZ0, "channelId");
                    int iD28 = d6.D(rm7VarZ0, "savedAt");
                    int iD29 = d6.D(rm7VarZ0, "updatedAt");
                    int iD30 = d6.D(rm7VarZ0, "episodeCount");
                    ArrayList arrayList4 = new ArrayList();
                    while (rm7VarZ0.u0()) {
                        arrayList4.add(new wm6(rm7VarZ0.X(iD23), rm7VarZ0.X(iD24), rm7VarZ0.isNull(iD25) ? null : rm7VarZ0.X(iD25), rm7VarZ0.isNull(iD26) ? null : rm7VarZ0.X(iD26), rm7VarZ0.isNull(iD27) ? null : rm7VarZ0.X(iD27), rm7VarZ0.isNull(iD28) ? null : Long.valueOf(rm7VarZ0.getLong(iD28)), rm7VarZ0.getLong(iD29), rm7VarZ0.isNull(iD30) ? null : Integer.valueOf((int) rm7VarZ0.getLong(iD30))));
                    }
                    return arrayList4;
                } finally {
                }
            case 20:
                pm7 pm7Var5 = (pm7) obj;
                pm7Var5.getClass();
                rm7VarZ0 = pm7Var5.z0("SELECT song.* FROM song JOIN song_remote ON song_remote.songId = song.id WHERE song_remote.laterAt IS NOT NULL ORDER BY song_remote.laterAt DESC");
                try {
                    int iD31 = d6.D(rm7VarZ0, "id");
                    int iD32 = d6.D(rm7VarZ0, "title");
                    int iD33 = d6.D(rm7VarZ0, "artistNames");
                    int iD34 = d6.D(rm7VarZ0, "artistIds");
                    int iD35 = d6.D(rm7VarZ0, "albumId");
                    int iD36 = d6.D(rm7VarZ0, "albumTitle");
                    int iD37 = d6.D(rm7VarZ0, "durationSec");
                    int iD38 = d6.D(rm7VarZ0, "thumbnailUrl");
                    int iD39 = d6.D(rm7VarZ0, "explicit");
                    int iD40 = d6.D(rm7VarZ0, "isVideo");
                    int iD41 = d6.D(rm7VarZ0, "likedAt");
                    int iD42 = d6.D(rm7VarZ0, "addedAt");
                    int iD43 = d6.D(rm7VarZ0, "playCount");
                    int iD44 = d6.D(rm7VarZ0, "totalPlayMs");
                    int iD45 = d6.D(rm7VarZ0, "lastPlayedAt");
                    int iD46 = d6.D(rm7VarZ0, "localUri");
                    int iD47 = d6.D(rm7VarZ0, "blocked");
                    int iD48 = d6.D(rm7VarZ0, "uploaded");
                    int iD49 = d6.D(rm7VarZ0, "episode");
                    ArrayList arrayList5 = new ArrayList();
                    while (rm7VarZ0.u0()) {
                        String strX2 = rm7VarZ0.X(iD31);
                        String strX3 = rm7VarZ0.X(iD32);
                        String strX4 = rm7VarZ0.X(iD33);
                        String strX5 = rm7VarZ0.X(iD34);
                        String strX6 = rm7VarZ0.isNull(iD35) ? null : rm7VarZ0.X(iD35);
                        String strX7 = rm7VarZ0.isNull(iD36) ? null : rm7VarZ0.X(iD36);
                        if (rm7VarZ0.isNull(iD37)) {
                            i = iD32;
                            i2 = iD33;
                            numValueOf = null;
                        } else {
                            i = iD32;
                            i2 = iD33;
                            numValueOf = Integer.valueOf((int) rm7VarZ0.getLong(iD37));
                        }
                        String strX8 = rm7VarZ0.isNull(iD38) ? null : rm7VarZ0.X(iD38);
                        boolean z = ((int) rm7VarZ0.getLong(iD39)) != 0;
                        boolean z2 = ((int) rm7VarZ0.getLong(iD40)) != 0;
                        Long lValueOf = rm7VarZ0.isNull(iD41) ? null : Long.valueOf(rm7VarZ0.getLong(iD41));
                        Long lValueOf2 = rm7VarZ0.isNull(iD42) ? null : Long.valueOf(rm7VarZ0.getLong(iD42));
                        int i4 = (int) rm7VarZ0.getLong(iD43);
                        long j = rm7VarZ0.getLong(iD44);
                        int i5 = iD45;
                        Long lValueOf3 = rm7VarZ0.isNull(i5) ? null : Long.valueOf(rm7VarZ0.getLong(i5));
                        int i6 = iD31;
                        int i7 = iD46;
                        if (rm7VarZ0.isNull(i7)) {
                            strX = null;
                            iD46 = i7;
                            i3 = i4;
                        } else {
                            strX = rm7VarZ0.X(i7);
                            i3 = i4;
                            iD46 = i7;
                        }
                        int i8 = iD47;
                        int i9 = iD48;
                        int i10 = iD34;
                        int i11 = iD49;
                        int i12 = iD35;
                        arrayList5.add(new xb8(strX2, strX3, strX4, strX5, strX6, strX7, numValueOf, strX8, z, z2, lValueOf, lValueOf2, i3, j, lValueOf3, strX, ((int) rm7VarZ0.getLong(i8)) != 0, ((int) rm7VarZ0.getLong(i9)) != 0, ((int) rm7VarZ0.getLong(i11)) != 0));
                        iD31 = i6;
                        iD45 = i5;
                        iD47 = i8;
                        iD34 = i10;
                        iD35 = i12;
                        iD48 = i9;
                        iD49 = i11;
                        iD32 = i;
                        iD33 = i2;
                    }
                    return arrayList5;
                } finally {
                }
            case 21:
                so6 so6Var = (so6) obj;
                if (so6Var.isAttachedToWindow()) {
                    so6Var.r();
                }
                return dj9Var;
            case 22:
                g9 g9Var = (g9) obj;
                g9Var.getClass();
                y95 y95VarB = g9Var.c.b();
                if (y95VarB != null) {
                    ps3 ps3VarN0 = v62.n0(0, y95VarB.O0());
                    ArrayList arrayList6 = new ArrayList(j81.r0(ps3VarN0, 10));
                    Iterator it = ps3VarN0.iterator();
                    while (true) {
                        os3 os3Var = (os3) it;
                        if (os3Var.Z) {
                            arrayList6.add(y95VarB.M0(os3Var.nextInt()));
                        } else {
                            HashSet hashSet = new HashSet();
                            ArrayList arrayList7 = new ArrayList();
                            int size = arrayList6.size();
                            int i13 = 0;
                            while (i13 < size) {
                                Object obj2 = arrayList6.get(i13);
                                i13++;
                                if (hashSet.add(((fc5) obj2).a)) {
                                    arrayList7.add(obj2);
                                }
                            }
                            List listM1 = i81.m1(arrayList7, 600);
                            if (!listM1.isEmpty()) {
                                rr5.Y(g9Var.b.b, null, null, new d7(g9Var, listM1, ek1Var, (byte) 15), 3);
                            }
                        }
                    }
                }
                return dj9Var;
            case 23:
                w86 w86Var = (w86) obj;
                w86Var.getClass();
                w86Var.j(19.0f, 12.0f);
                w86Var.b(7.0f, 7.0f, true, true, -2.05f, -4.95f);
                w86Var.j(19.5f, 4.5f);
                w86Var.m(8.5f);
                w86Var.f(15.5f);
                return dj9Var;
            case 24:
                w86 w86Var2 = (w86) obj;
                um2.w(w86Var2, 8.5f, 3.0f, 15.5f);
                w86Var2.b(2.0f, 2.0f, false, true, 2.0f, 2.0f);
                w86Var2.m(19.0f);
                w86Var2.b(2.0f, 2.0f, false, true, -2.0f, 2.0f);
                w86Var2.f(8.5f);
                w86Var2.b(2.0f, 2.0f, false, true, -2.0f, -2.0f);
                w86Var2.m(5.0f);
                w86Var2.b(2.0f, 2.0f, false, true, 2.0f, -2.0f);
                w86Var2.c();
                return dj9Var;
            case 25:
                w86 w86Var3 = (w86) obj;
                um2.w(w86Var3, 6.5f, 4.5f, 17.5f);
                w86Var3.b(2.0f, 2.0f, false, true, 2.0f, 2.0f);
                w86Var3.m(17.5f);
                w86Var3.b(2.0f, 2.0f, false, true, -2.0f, 2.0f);
                w86Var3.f(6.5f);
                w86Var3.b(2.0f, 2.0f, false, true, -2.0f, -2.0f);
                w86Var3.m(6.5f);
                w86Var3.b(2.0f, 2.0f, false, true, 2.0f, -2.0f);
                w86Var3.c();
                return dj9Var;
            case 26:
                w86 w86Var4 = (w86) obj;
                w86Var4.getClass();
                w86Var4.j(5.0f, 6.5f);
                w86Var4.m(5.0f);
                w86Var4.f(19.0f);
                w86Var4.m(6.5f);
                w86Var4.j(12.0f, 5.0f);
                w86Var4.m(19.0f);
                w86Var4.j(9.5f, 19.0f);
                w86Var4.f(14.5f);
                return dj9Var;
            case 27:
                w86 w86Var5 = (w86) obj;
                um2.q(w86Var5, 12.0f, 14.5f, 3.8f);
                w86Var5.j(8.2f, 7.4f);
                w86Var5.h(12.0f, 3.6f);
                w86Var5.h(15.8f, 7.4f);
                w86Var5.j(7.5f, 10.5f);
                w86Var5.f(6.8f);
                w86Var5.b(1.8f, 1.8f, false, false, -1.8f, 1.8f);
                w86Var5.m(18.6f);
                w86Var5.b(1.8f, 1.8f, false, false, 1.8f, 1.8f);
                w86Var5.f(17.2f);
                w86Var5.b(1.8f, 1.8f, false, false, 1.8f, -1.8f);
                w86Var5.m(12.3f);
                w86Var5.b(1.8f, 1.8f, false, false, -1.8f, -1.8f);
                w86Var5.f(16.5f);
                return dj9Var;
            case 28:
                w86 w86Var6 = (w86) obj;
                um2.q(w86Var6, 12.0f, 3.5f, 20.5f);
                w86Var6.j(9.0f, 7.0f);
                w86Var6.h(4.0f, 17.0f);
                w86Var6.f(9.0f);
                w86Var6.c();
                w86Var6.j(15.0f, 7.0f);
                w86Var6.h(20.0f, 17.0f);
                w86Var6.f(15.0f);
                w86Var6.c();
                return dj9Var;
            default:
                w86 w86Var7 = (w86) obj;
                um2.r(w86Var7, 4.5f, 19.5f, 5.3f, 15.7f);
                w86Var7.h(15.5f, 5.5f);
                w86Var7.b(1.9f, 1.9f, false, true, 2.7f, 2.7f);
                w86Var7.h(8.0f, 18.4f);
                w86Var7.c();
                w86Var7.j(13.8f, 7.2f);
                w86Var7.h(16.6f, 10.0f);
                return dj9Var;
        }
    }
}
