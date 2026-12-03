package defpackage;

import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class i3 implements h13 {
    public final /* synthetic */ byte X;

    public /* synthetic */ i3(byte b) {
        this.X = b;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) throws Exception {
        rm7 rm7VarZ0;
        byte b = this.X;
        Long lValueOf = null;
        boolean z = false;
        dj9 dj9Var = dj9.a;
        switch (b) {
            case 0:
                ao6 ao6Var = (ao6) obj;
                if (ao6Var != null && ao6Var.a == 2) {
                    z = true;
                }
                return Boolean.valueOf(!z);
            case 1:
                return dj9Var;
            case 2:
                return dj9Var;
            case 3:
                Byte b2 = (Byte) obj;
                b2.byteValue();
                return String.format("%02x", Arrays.copyOf(new Object[]{b2}, 1));
            case 4:
                pm7 pm7Var = (pm7) obj;
                pm7Var.getClass();
                try {
                    pm7Var.z0("DELETE FROM artist WHERE NOT EXISTS (SELECT 1 FROM song WHERE instr(',' || song.artistIds || ',', ',' || artist.id || ',') > 0)").u0();
                    return dj9Var;
                } finally {
                }
            case 5:
                pm7 pm7Var2 = (pm7) obj;
                pm7Var2.getClass();
                try {
                    pm7Var2.z0("DELETE FROM play_event").u0();
                    return dj9Var;
                } finally {
                }
            case 6:
                pm7 pm7Var3 = (pm7) obj;
                pm7Var3.getClass();
                try {
                    pm7Var3.z0("DELETE FROM song WHERE id NOT LIKE 'local:%' AND localUri IS NULL AND id NOT IN (SELECT songId FROM download)").u0();
                    return dj9Var;
                } finally {
                }
            case 7:
                pm7 pm7Var4 = (pm7) obj;
                pm7Var4.getClass();
                try {
                    pm7Var4.z0("DELETE FROM album_song").u0();
                    return dj9Var;
                } finally {
                }
            case 8:
                pm7 pm7Var5 = (pm7) obj;
                pm7Var5.getClass();
                try {
                    pm7Var5.z0("DELETE FROM playlist_remote").u0();
                    return dj9Var;
                } finally {
                }
            case 9:
                pm7 pm7Var6 = (pm7) obj;
                pm7Var6.getClass();
                try {
                    pm7Var6.z0("DELETE FROM speed_dial_pin").u0();
                    return dj9Var;
                } finally {
                }
            case DictionaryEntry.BASE_FORM /* 10 */:
                pm7 pm7Var7 = (pm7) obj;
                pm7Var7.getClass();
                try {
                    pm7Var7.z0("DELETE FROM song_remote WHERE songId NOT IN (SELECT id FROM song)").u0();
                    return dj9Var;
                } finally {
                }
            case DictionaryEntry.READING /* 11 */:
                pm7 pm7Var8 = (pm7) obj;
                pm7Var8.getClass();
                try {
                    pm7Var8.z0("UPDATE artist SET followedAt = NULL").u0();
                    return dj9Var;
                } finally {
                }
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                pm7 pm7Var9 = (pm7) obj;
                pm7Var9.getClass();
                try {
                    pm7Var9.z0("DELETE FROM lyrics").u0();
                    return dj9Var;
                } finally {
                }
            case 13:
                pm7 pm7Var10 = (pm7) obj;
                pm7Var10.getClass();
                try {
                    pm7Var10.z0("DELETE FROM podcast").u0();
                    return dj9Var;
                } finally {
                }
            case 14:
                pm7 pm7Var11 = (pm7) obj;
                pm7Var11.getClass();
                try {
                    pm7Var11.z0("DELETE FROM playlist").u0();
                    return dj9Var;
                } finally {
                }
            case 15:
                pm7 pm7Var12 = (pm7) obj;
                pm7Var12.getClass();
                try {
                    pm7Var12.z0("DELETE FROM album").u0();
                    return dj9Var;
                } finally {
                }
            case 16:
                pm7 pm7Var13 = (pm7) obj;
                pm7Var13.getClass();
                try {
                    pm7Var13.z0("DELETE FROM play_removal").u0();
                    return dj9Var;
                } finally {
                }
            case 17:
                pm7 pm7Var14 = (pm7) obj;
                pm7Var14.getClass();
                try {
                    pm7Var14.z0("UPDATE playlist SET remoteSongCount = (SELECT remoteCount FROM playlist_remote WHERE playlist_remote.playlistId = playlist.id) WHERE id IN (SELECT playlistId FROM playlist_remote WHERE remoteCount IS NOT NULL)").u0();
                    return dj9Var;
                } finally {
                }
            case 18:
                pm7 pm7Var15 = (pm7) obj;
                pm7Var15.getClass();
                rm7VarZ0 = pm7Var15.z0("SELECT MAX(id) FROM play_event");
                try {
                    if (rm7VarZ0.u0() && !rm7VarZ0.isNull(0)) {
                        lValueOf = Long.valueOf(rm7VarZ0.getLong(0));
                    }
                    return lValueOf;
                } finally {
                }
            case 19:
                pm7 pm7Var16 = (pm7) obj;
                pm7Var16.getClass();
                rm7VarZ0 = pm7Var16.z0("SELECT MAX(id) FROM play_event");
                try {
                    if (rm7VarZ0.u0() && !rm7VarZ0.isNull(0)) {
                        lValueOf = Long.valueOf(rm7VarZ0.getLong(0));
                    }
                    return lValueOf;
                } finally {
                }
            case 20:
                pm7 pm7Var17 = (pm7) obj;
                pm7Var17.getClass();
                rm7VarZ0 = pm7Var17.z0("SELECT * FROM song_remote WHERE uploadedAt IS NOT NULL");
                try {
                    int iD = d6.D(rm7VarZ0, "songId");
                    int iD2 = d6.D(rm7VarZ0, "uploadEntityId");
                    int iD3 = d6.D(rm7VarZ0, "uploadedAt");
                    int iD4 = d6.D(rm7VarZ0, "libraryAddToken");
                    int iD5 = d6.D(rm7VarZ0, "libraryRemoveToken");
                    int iD6 = d6.D(rm7VarZ0, "episode");
                    int iD7 = d6.D(rm7VarZ0, "laterAt");
                    int iD8 = d6.D(rm7VarZ0, "laterSetVideoId");
                    int iD9 = d6.D(rm7VarZ0, "positionMs");
                    ArrayList arrayList = new ArrayList();
                    while (rm7VarZ0.u0()) {
                        arrayList.add(new zc8(rm7VarZ0.X(iD), rm7VarZ0.isNull(iD2) ? null : rm7VarZ0.X(iD2), rm7VarZ0.isNull(iD3) ? null : Long.valueOf(rm7VarZ0.getLong(iD3)), rm7VarZ0.isNull(iD4) ? null : rm7VarZ0.X(iD4), rm7VarZ0.isNull(iD5) ? null : rm7VarZ0.X(iD5), ((int) rm7VarZ0.getLong(iD6)) != 0, rm7VarZ0.isNull(iD7) ? null : Long.valueOf(rm7VarZ0.getLong(iD7)), rm7VarZ0.isNull(iD8) ? null : rm7VarZ0.X(iD8), rm7VarZ0.getLong(iD9)));
                    }
                    return arrayList;
                } finally {
                }
            case 21:
                pm7 pm7Var18 = (pm7) obj;
                pm7Var18.getClass();
                try {
                    pm7Var18.z0("UPDATE song SET likedAt = NULL, addedAt = NULL WHERE id NOT LIKE 'local:%'").u0();
                    return dj9Var;
                } finally {
                }
            case 22:
                pm7 pm7Var19 = (pm7) obj;
                pm7Var19.getClass();
                rm7VarZ0 = pm7Var19.z0("SELECT id FROM album WHERE id LIKE 'FEmusic_library_privately_owned_release%'");
                try {
                    ArrayList arrayList2 = new ArrayList();
                    while (rm7VarZ0.u0()) {
                        arrayList2.add(rm7VarZ0.X(0));
                    }
                    return arrayList2;
                } finally {
                }
            case 23:
                pm7 pm7Var20 = (pm7) obj;
                pm7Var20.getClass();
                try {
                    pm7Var20.z0("UPDATE song SET uploaded = 1 WHERE uploaded = 0 AND id IN (SELECT songId FROM song_remote WHERE uploadedAt IS NOT NULL)").u0();
                    return dj9Var;
                } finally {
                }
            case 24:
                pm7 pm7Var21 = (pm7) obj;
                pm7Var21.getClass();
                rm7VarZ0 = pm7Var21.z0("SELECT * FROM song_remote WHERE laterAt IS NOT NULL");
                try {
                    int iD10 = d6.D(rm7VarZ0, "songId");
                    int iD11 = d6.D(rm7VarZ0, "uploadEntityId");
                    int iD12 = d6.D(rm7VarZ0, "uploadedAt");
                    int iD13 = d6.D(rm7VarZ0, "libraryAddToken");
                    int iD14 = d6.D(rm7VarZ0, "libraryRemoveToken");
                    int iD15 = d6.D(rm7VarZ0, "episode");
                    int iD16 = d6.D(rm7VarZ0, "laterAt");
                    int iD17 = d6.D(rm7VarZ0, "laterSetVideoId");
                    int iD18 = d6.D(rm7VarZ0, "positionMs");
                    ArrayList arrayList3 = new ArrayList();
                    while (rm7VarZ0.u0()) {
                        arrayList3.add(new zc8(rm7VarZ0.X(iD10), rm7VarZ0.isNull(iD11) ? null : rm7VarZ0.X(iD11), rm7VarZ0.isNull(iD12) ? null : Long.valueOf(rm7VarZ0.getLong(iD12)), rm7VarZ0.isNull(iD13) ? null : rm7VarZ0.X(iD13), rm7VarZ0.isNull(iD14) ? null : rm7VarZ0.X(iD14), ((int) rm7VarZ0.getLong(iD15)) != 0, rm7VarZ0.isNull(iD16) ? null : Long.valueOf(rm7VarZ0.getLong(iD16)), rm7VarZ0.isNull(iD17) ? null : rm7VarZ0.X(iD17), rm7VarZ0.getLong(iD18)));
                    }
                    return arrayList3;
                } finally {
                }
            case 25:
                pm7 pm7Var22 = (pm7) obj;
                pm7Var22.getClass();
                try {
                    pm7Var22.z0("UPDATE artist SET podcastChannel = 1 WHERE podcastChannel = 0 AND id IN (SELECT artistId FROM artist_extra WHERE podcastChannel = 1)").u0();
                    return dj9Var;
                } finally {
                }
            case 26:
                pm7 pm7Var23 = (pm7) obj;
                pm7Var23.getClass();
                try {
                    pm7Var23.z0("DELETE FROM format").u0();
                    return dj9Var;
                } finally {
                }
            case 27:
                pm7 pm7Var24 = (pm7) obj;
                pm7Var24.getClass();
                rm7VarZ0 = pm7Var24.z0("SELECT artistId FROM artist_extra WHERE podcastChannel = 1");
                try {
                    ArrayList arrayList4 = new ArrayList();
                    while (rm7VarZ0.u0()) {
                        arrayList4.add(rm7VarZ0.X(0));
                    }
                    return arrayList4;
                } finally {
                }
            case 28:
                pm7 pm7Var25 = (pm7) obj;
                pm7Var25.getClass();
                rm7VarZ0 = pm7Var25.z0("SELECT * FROM podcast WHERE savedAt IS NOT NULL");
                try {
                    int iD19 = d6.D(rm7VarZ0, "id");
                    int iD20 = d6.D(rm7VarZ0, "title");
                    int iD21 = d6.D(rm7VarZ0, "author");
                    int iD22 = d6.D(rm7VarZ0, "thumbnailUrl");
                    int iD23 = d6.D(rm7VarZ0, "channelId");
                    int iD24 = d6.D(rm7VarZ0, "savedAt");
                    int iD25 = d6.D(rm7VarZ0, "updatedAt");
                    int iD26 = d6.D(rm7VarZ0, "episodeCount");
                    ArrayList arrayList5 = new ArrayList();
                    while (rm7VarZ0.u0()) {
                        arrayList5.add(new wm6(rm7VarZ0.X(iD19), rm7VarZ0.X(iD20), rm7VarZ0.isNull(iD21) ? null : rm7VarZ0.X(iD21), rm7VarZ0.isNull(iD22) ? null : rm7VarZ0.X(iD22), rm7VarZ0.isNull(iD23) ? null : rm7VarZ0.X(iD23), rm7VarZ0.isNull(iD24) ? null : Long.valueOf(rm7VarZ0.getLong(iD24)), rm7VarZ0.getLong(iD25), rm7VarZ0.isNull(iD26) ? null : Integer.valueOf((int) rm7VarZ0.getLong(iD26))));
                    }
                    return arrayList5;
                } finally {
                }
            default:
                pm7 pm7Var26 = (pm7) obj;
                pm7Var26.getClass();
                try {
                    pm7Var26.z0("UPDATE song SET uploaded = 0 WHERE uploaded = 1 AND id NOT IN (SELECT songId FROM song_remote WHERE uploadedAt IS NOT NULL)").u0();
                    return dj9Var;
                } finally {
                }
        }
    }
}
