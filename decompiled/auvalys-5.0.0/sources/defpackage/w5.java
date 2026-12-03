package defpackage;

import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class w5 implements h13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ String Y;

    public /* synthetic */ w5(String str, byte b) {
        this.X = b;
        this.Y = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v0, types: [fk6] */
    private final Object e(Object obj) throws Exception {
        String str = this.Y;
        pm7 pm7Var = (pm7) obj;
        pm7Var.getClass();
        rm7 rm7VarZ0 = pm7Var.z0("SELECT * FROM playlist WHERE id = ?");
        try {
            rm7VarZ0.C(1, str);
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
            if (rm7VarZ0.u0()) {
                fk6Var = new fk6(rm7VarZ0.X(iD), rm7VarZ0.X(iD2), rm7VarZ0.isNull(iD3) ? null : rm7VarZ0.X(iD3), rm7VarZ0.isNull(iD4) ? null : rm7VarZ0.X(iD4), rm7VarZ0.isNull(iD5) ? null : rm7VarZ0.X(iD5), ((int) rm7VarZ0.getLong(iD6)) != 0, ((int) rm7VarZ0.getLong(iD7)) != 0, rm7VarZ0.getLong(iD8), rm7VarZ0.getLong(iD9), rm7VarZ0.isNull(iD10) ? null : rm7VarZ0.X(iD10), rm7VarZ0.isNull(iD11) ? null : Integer.valueOf((int) rm7VarZ0.getLong(iD11)));
            }
            return fk6Var;
        } finally {
            rm7VarZ0.close();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v0, types: [dc] */
    private final Object g(Object obj) throws Exception {
        String str = this.Y;
        pm7 pm7Var = (pm7) obj;
        pm7Var.getClass();
        rm7 rm7VarZ0 = pm7Var.z0("SELECT * FROM album WHERE id = ?");
        try {
            rm7VarZ0.C(1, str);
            int iD = d6.D(rm7VarZ0, "id");
            int iD2 = d6.D(rm7VarZ0, "title");
            int iD3 = d6.D(rm7VarZ0, "artistNames");
            int iD4 = d6.D(rm7VarZ0, "artistIds");
            int iD5 = d6.D(rm7VarZ0, "year");
            int iD6 = d6.D(rm7VarZ0, "thumbnailUrl");
            int iD7 = d6.D(rm7VarZ0, "playlistId");
            int iD8 = d6.D(rm7VarZ0, "songCount");
            int iD9 = d6.D(rm7VarZ0, "savedAt");
            int iD10 = d6.D(rm7VarZ0, "updatedAt");
            int iD11 = d6.D(rm7VarZ0, "uploaded");
            if (rm7VarZ0.u0()) {
                dcVar = new dc(rm7VarZ0.X(iD), rm7VarZ0.X(iD2), rm7VarZ0.X(iD3), rm7VarZ0.X(iD4), rm7VarZ0.isNull(iD5) ? null : Integer.valueOf((int) rm7VarZ0.getLong(iD5)), rm7VarZ0.isNull(iD6) ? null : rm7VarZ0.X(iD6), rm7VarZ0.isNull(iD7) ? null : rm7VarZ0.X(iD7), rm7VarZ0.isNull(iD8) ? null : Integer.valueOf((int) rm7VarZ0.getLong(iD8)), rm7VarZ0.isNull(iD9) ? null : Long.valueOf(rm7VarZ0.getLong(iD9)), rm7VarZ0.getLong(iD10), ((int) rm7VarZ0.getLong(iD11)) != 0);
            }
            return dcVar;
        } finally {
            rm7VarZ0.close();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v0, types: [dc] */
    private final Object h(Object obj) throws Exception {
        String str = this.Y;
        pm7 pm7Var = (pm7) obj;
        pm7Var.getClass();
        rm7 rm7VarZ0 = pm7Var.z0("SELECT * FROM album WHERE id = ?");
        try {
            rm7VarZ0.C(1, str);
            int iD = d6.D(rm7VarZ0, "id");
            int iD2 = d6.D(rm7VarZ0, "title");
            int iD3 = d6.D(rm7VarZ0, "artistNames");
            int iD4 = d6.D(rm7VarZ0, "artistIds");
            int iD5 = d6.D(rm7VarZ0, "year");
            int iD6 = d6.D(rm7VarZ0, "thumbnailUrl");
            int iD7 = d6.D(rm7VarZ0, "playlistId");
            int iD8 = d6.D(rm7VarZ0, "songCount");
            int iD9 = d6.D(rm7VarZ0, "savedAt");
            int iD10 = d6.D(rm7VarZ0, "updatedAt");
            int iD11 = d6.D(rm7VarZ0, "uploaded");
            if (rm7VarZ0.u0()) {
                dcVar = new dc(rm7VarZ0.X(iD), rm7VarZ0.X(iD2), rm7VarZ0.X(iD3), rm7VarZ0.X(iD4), rm7VarZ0.isNull(iD5) ? null : Integer.valueOf((int) rm7VarZ0.getLong(iD5)), rm7VarZ0.isNull(iD6) ? null : rm7VarZ0.X(iD6), rm7VarZ0.isNull(iD7) ? null : rm7VarZ0.X(iD7), rm7VarZ0.isNull(iD8) ? null : Integer.valueOf((int) rm7VarZ0.getLong(iD8)), rm7VarZ0.isNull(iD9) ? null : Long.valueOf(rm7VarZ0.getLong(iD9)), rm7VarZ0.getLong(iD10), ((int) rm7VarZ0.getLong(iD11)) != 0);
            }
            return dcVar;
        } finally {
            rm7VarZ0.close();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [bu] */
    private final Object i(Object obj) throws Exception {
        String str = this.Y;
        pm7 pm7Var = (pm7) obj;
        pm7Var.getClass();
        rm7 rm7VarZ0 = pm7Var.z0("SELECT * FROM artist WHERE name = ? COLLATE NOCASE LIMIT 1");
        try {
            rm7VarZ0.C(1, str);
            int iD = d6.D(rm7VarZ0, "id");
            int iD2 = d6.D(rm7VarZ0, "name");
            int iD3 = d6.D(rm7VarZ0, "thumbnailUrl");
            int iD4 = d6.D(rm7VarZ0, "isChannel");
            int iD5 = d6.D(rm7VarZ0, "followedAt");
            int iD6 = d6.D(rm7VarZ0, "updatedAt");
            int iD7 = d6.D(rm7VarZ0, "podcastChannel");
            if (rm7VarZ0.u0()) {
                buVar = new bu(rm7VarZ0.X(iD), rm7VarZ0.X(iD2), rm7VarZ0.isNull(iD3) ? null : rm7VarZ0.X(iD3), ((int) rm7VarZ0.getLong(iD4)) != 0, rm7VarZ0.isNull(iD5) ? null : Long.valueOf(rm7VarZ0.getLong(iD5)), rm7VarZ0.getLong(iD6), ((int) rm7VarZ0.getLong(iD7)) != 0);
            }
            return buVar;
        } finally {
            rm7VarZ0.close();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [bu] */
    private final Object o(Object obj) throws Exception {
        String str = this.Y;
        pm7 pm7Var = (pm7) obj;
        pm7Var.getClass();
        rm7 rm7VarZ0 = pm7Var.z0("SELECT * FROM artist WHERE id = ?");
        try {
            rm7VarZ0.C(1, str);
            int iD = d6.D(rm7VarZ0, "id");
            int iD2 = d6.D(rm7VarZ0, "name");
            int iD3 = d6.D(rm7VarZ0, "thumbnailUrl");
            int iD4 = d6.D(rm7VarZ0, "isChannel");
            int iD5 = d6.D(rm7VarZ0, "followedAt");
            int iD6 = d6.D(rm7VarZ0, "updatedAt");
            int iD7 = d6.D(rm7VarZ0, "podcastChannel");
            if (rm7VarZ0.u0()) {
                buVar = new bu(rm7VarZ0.X(iD), rm7VarZ0.X(iD2), rm7VarZ0.isNull(iD3) ? null : rm7VarZ0.X(iD3), ((int) rm7VarZ0.getLong(iD4)) != 0, rm7VarZ0.isNull(iD5) ? null : Long.valueOf(rm7VarZ0.getLong(iD5)), rm7VarZ0.getLong(iD6), ((int) rm7VarZ0.getLong(iD7)) != 0);
            }
            return buVar;
        } finally {
            rm7VarZ0.close();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [bu] */
    private final Object p(Object obj) throws Exception {
        String str = this.Y;
        pm7 pm7Var = (pm7) obj;
        pm7Var.getClass();
        rm7 rm7VarZ0 = pm7Var.z0("SELECT * FROM artist WHERE id = ?");
        try {
            rm7VarZ0.C(1, str);
            int iD = d6.D(rm7VarZ0, "id");
            int iD2 = d6.D(rm7VarZ0, "name");
            int iD3 = d6.D(rm7VarZ0, "thumbnailUrl");
            int iD4 = d6.D(rm7VarZ0, "isChannel");
            int iD5 = d6.D(rm7VarZ0, "followedAt");
            int iD6 = d6.D(rm7VarZ0, "updatedAt");
            int iD7 = d6.D(rm7VarZ0, "podcastChannel");
            if (rm7VarZ0.u0()) {
                buVar = new bu(rm7VarZ0.X(iD), rm7VarZ0.X(iD2), rm7VarZ0.isNull(iD3) ? null : rm7VarZ0.X(iD3), ((int) rm7VarZ0.getLong(iD4)) != 0, rm7VarZ0.isNull(iD5) ? null : Long.valueOf(rm7VarZ0.getLong(iD5)), rm7VarZ0.getLong(iD6), ((int) rm7VarZ0.getLong(iD7)) != 0);
            }
            return buVar;
        } finally {
            rm7VarZ0.close();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.h13
    public final Object b(Object obj) throws Exception {
        rm7 rm7VarZ0;
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        String str = this.Y;
        switch (b) {
            case 0:
                pm7 pm7Var = (pm7) obj;
                pm7Var.getClass();
                rm7VarZ0 = pm7Var.z0("DELETE FROM album_song WHERE albumId = ?");
                try {
                    rm7VarZ0.C(1, str);
                    rm7VarZ0.u0();
                    return dj9Var;
                } finally {
                }
            case 1:
                pm7 pm7Var2 = (pm7) obj;
                pm7Var2.getClass();
                rm7VarZ0 = pm7Var2.z0("SELECT * FROM artist WHERE id = ?");
                try {
                    rm7VarZ0.C(1, str);
                    int iD = d6.D(rm7VarZ0, "id");
                    int iD2 = d6.D(rm7VarZ0, "name");
                    int iD3 = d6.D(rm7VarZ0, "thumbnailUrl");
                    int iD4 = d6.D(rm7VarZ0, "isChannel");
                    int iD5 = d6.D(rm7VarZ0, "followedAt");
                    return rm7VarZ0.u0() ? new bu(rm7VarZ0.X(iD), rm7VarZ0.X(iD2), rm7VarZ0.isNull(iD3) ? null : rm7VarZ0.X(iD3), ((int) rm7VarZ0.getLong(iD4)) != 0, rm7VarZ0.isNull(iD5) ? null : Long.valueOf(rm7VarZ0.getLong(iD5)), rm7VarZ0.getLong(d6.D(rm7VarZ0, "updatedAt")), ((int) rm7VarZ0.getLong(d6.D(rm7VarZ0, "podcastChannel"))) != 0) : null;
                } finally {
                }
            case 2:
                pm7 pm7Var3 = (pm7) obj;
                pm7Var3.getClass();
                rm7VarZ0 = pm7Var3.z0("SELECT * FROM song_remote WHERE songId = ?");
                try {
                    rm7VarZ0.C(1, str);
                    int iD6 = d6.D(rm7VarZ0, "songId");
                    int iD7 = d6.D(rm7VarZ0, "uploadEntityId");
                    int iD8 = d6.D(rm7VarZ0, "uploadedAt");
                    int iD9 = d6.D(rm7VarZ0, "libraryAddToken");
                    int iD10 = d6.D(rm7VarZ0, "libraryRemoveToken");
                    int iD11 = d6.D(rm7VarZ0, "episode");
                    int iD12 = d6.D(rm7VarZ0, "laterAt");
                    int iD13 = d6.D(rm7VarZ0, "laterSetVideoId");
                    return rm7VarZ0.u0() ? new zc8(rm7VarZ0.X(iD6), rm7VarZ0.isNull(iD7) ? null : rm7VarZ0.X(iD7), rm7VarZ0.isNull(iD8) ? null : Long.valueOf(rm7VarZ0.getLong(iD8)), rm7VarZ0.isNull(iD9) ? null : rm7VarZ0.X(iD9), rm7VarZ0.isNull(iD10) ? null : rm7VarZ0.X(iD10), ((int) rm7VarZ0.getLong(iD11)) != 0, rm7VarZ0.isNull(iD12) ? null : Long.valueOf(rm7VarZ0.getLong(iD12)), rm7VarZ0.isNull(iD13) ? null : rm7VarZ0.X(iD13), rm7VarZ0.getLong(d6.D(rm7VarZ0, "positionMs"))) : null;
                } finally {
                }
            case 3:
                pm7 pm7Var4 = (pm7) obj;
                pm7Var4.getClass();
                rm7VarZ0 = pm7Var4.z0("SELECT * FROM artist_extra WHERE artistId = ?");
                try {
                    rm7VarZ0.C(1, str);
                    int iD14 = d6.D(rm7VarZ0, "artistId");
                    int iD15 = d6.D(rm7VarZ0, "channelId");
                    int iD16 = d6.D(rm7VarZ0, "podcastChannel");
                    int iD17 = d6.D(rm7VarZ0, "pageJson");
                    return rm7VarZ0.u0() ? new du(rm7VarZ0.getLong(d6.D(rm7VarZ0, "pageAt")), rm7VarZ0.X(iD14), rm7VarZ0.isNull(iD15) ? null : rm7VarZ0.X(iD15), rm7VarZ0.isNull(iD17) ? null : rm7VarZ0.X(iD17), ((int) rm7VarZ0.getLong(iD16)) != 0) : null;
                } finally {
                }
            case 4:
                pm7 pm7Var5 = (pm7) obj;
                pm7Var5.getClass();
                rm7VarZ0 = pm7Var5.z0("DELETE FROM album WHERE id = ?");
                try {
                    rm7VarZ0.C(1, str);
                    rm7VarZ0.u0();
                    return dj9Var;
                } finally {
                }
            case 5:
                pm7 pm7Var6 = (pm7) obj;
                pm7Var6.getClass();
                rm7VarZ0 = pm7Var6.z0("SELECT * FROM song WHERE id = ?");
                try {
                    rm7VarZ0.C(1, str);
                    int iD18 = d6.D(rm7VarZ0, "id");
                    int iD19 = d6.D(rm7VarZ0, "title");
                    int iD20 = d6.D(rm7VarZ0, "artistNames");
                    int iD21 = d6.D(rm7VarZ0, "artistIds");
                    int iD22 = d6.D(rm7VarZ0, "albumId");
                    int iD23 = d6.D(rm7VarZ0, "albumTitle");
                    int iD24 = d6.D(rm7VarZ0, "durationSec");
                    int iD25 = d6.D(rm7VarZ0, "thumbnailUrl");
                    int iD26 = d6.D(rm7VarZ0, "explicit");
                    int iD27 = d6.D(rm7VarZ0, "isVideo");
                    int iD28 = d6.D(rm7VarZ0, "likedAt");
                    int iD29 = d6.D(rm7VarZ0, "addedAt");
                    int iD30 = d6.D(rm7VarZ0, "playCount");
                    int iD31 = d6.D(rm7VarZ0, "totalPlayMs");
                    int iD32 = d6.D(rm7VarZ0, "lastPlayedAt");
                    int iD33 = d6.D(rm7VarZ0, "localUri");
                    return rm7VarZ0.u0() ? new xb8(rm7VarZ0.X(iD18), rm7VarZ0.X(iD19), rm7VarZ0.X(iD20), rm7VarZ0.X(iD21), rm7VarZ0.isNull(iD22) ? null : rm7VarZ0.X(iD22), rm7VarZ0.isNull(iD23) ? null : rm7VarZ0.X(iD23), rm7VarZ0.isNull(iD24) ? null : Integer.valueOf((int) rm7VarZ0.getLong(iD24)), rm7VarZ0.isNull(iD25) ? null : rm7VarZ0.X(iD25), ((int) rm7VarZ0.getLong(iD26)) != 0, ((int) rm7VarZ0.getLong(iD27)) != 0, rm7VarZ0.isNull(iD28) ? null : Long.valueOf(rm7VarZ0.getLong(iD28)), rm7VarZ0.isNull(iD29) ? null : Long.valueOf(rm7VarZ0.getLong(iD29)), (int) rm7VarZ0.getLong(iD30), rm7VarZ0.getLong(iD31), rm7VarZ0.isNull(iD32) ? null : Long.valueOf(rm7VarZ0.getLong(iD32)), rm7VarZ0.isNull(iD33) ? null : rm7VarZ0.X(iD33), ((int) rm7VarZ0.getLong(d6.D(rm7VarZ0, "blocked"))) != 0, ((int) rm7VarZ0.getLong(d6.D(rm7VarZ0, "uploaded"))) != 0, ((int) rm7VarZ0.getLong(d6.D(rm7VarZ0, "episode"))) != 0) : null;
                } finally {
                }
            case 6:
                pm7 pm7Var7 = (pm7) obj;
                pm7Var7.getClass();
                rm7VarZ0 = pm7Var7.z0("UPDATE artist SET followedAt = ? WHERE id = ?");
                try {
                    rm7VarZ0.h(1);
                    rm7VarZ0.C(2, str);
                    rm7VarZ0.u0();
                    return dj9Var;
                } finally {
                }
            case 7:
                pm7 pm7Var8 = (pm7) obj;
                pm7Var8.getClass();
                rm7VarZ0 = pm7Var8.z0("SELECT * FROM album WHERE id = ?");
                try {
                    rm7VarZ0.C(1, str);
                    int iD34 = d6.D(rm7VarZ0, "id");
                    int iD35 = d6.D(rm7VarZ0, "title");
                    int iD36 = d6.D(rm7VarZ0, "artistNames");
                    int iD37 = d6.D(rm7VarZ0, "artistIds");
                    int iD38 = d6.D(rm7VarZ0, "year");
                    int iD39 = d6.D(rm7VarZ0, "thumbnailUrl");
                    int iD40 = d6.D(rm7VarZ0, "playlistId");
                    int iD41 = d6.D(rm7VarZ0, "songCount");
                    int iD42 = d6.D(rm7VarZ0, "savedAt");
                    return rm7VarZ0.u0() ? new dc(rm7VarZ0.X(iD34), rm7VarZ0.X(iD35), rm7VarZ0.X(iD36), rm7VarZ0.X(iD37), rm7VarZ0.isNull(iD38) ? null : Integer.valueOf((int) rm7VarZ0.getLong(iD38)), rm7VarZ0.isNull(iD39) ? null : rm7VarZ0.X(iD39), rm7VarZ0.isNull(iD40) ? null : rm7VarZ0.X(iD40), rm7VarZ0.isNull(iD41) ? null : Integer.valueOf((int) rm7VarZ0.getLong(iD41)), rm7VarZ0.isNull(iD42) ? null : Long.valueOf(rm7VarZ0.getLong(iD42)), rm7VarZ0.getLong(d6.D(rm7VarZ0, "updatedAt")), ((int) rm7VarZ0.getLong(d6.D(rm7VarZ0, "uploaded"))) != 0) : null;
                } finally {
                }
            case 8:
                pm7 pm7Var9 = (pm7) obj;
                pm7Var9.getClass();
                rm7VarZ0 = pm7Var9.z0("SELECT * FROM podcast WHERE id = ?");
                try {
                    rm7VarZ0.C(1, str);
                    int iD43 = d6.D(rm7VarZ0, "id");
                    int iD44 = d6.D(rm7VarZ0, "title");
                    int iD45 = d6.D(rm7VarZ0, "author");
                    int iD46 = d6.D(rm7VarZ0, "thumbnailUrl");
                    int iD47 = d6.D(rm7VarZ0, "channelId");
                    int iD48 = d6.D(rm7VarZ0, "savedAt");
                    int iD49 = d6.D(rm7VarZ0, "updatedAt");
                    int iD50 = d6.D(rm7VarZ0, "episodeCount");
                    return rm7VarZ0.u0() ? new wm6(rm7VarZ0.X(iD43), rm7VarZ0.X(iD44), rm7VarZ0.isNull(iD45) ? null : rm7VarZ0.X(iD45), rm7VarZ0.isNull(iD46) ? null : rm7VarZ0.X(iD46), rm7VarZ0.isNull(iD47) ? null : rm7VarZ0.X(iD47), rm7VarZ0.isNull(iD48) ? null : Long.valueOf(rm7VarZ0.getLong(iD48)), rm7VarZ0.getLong(iD49), rm7VarZ0.isNull(iD50) ? null : Integer.valueOf((int) rm7VarZ0.getLong(iD50))) : null;
                } finally {
                }
            case 9:
                pm7 pm7Var10 = (pm7) obj;
                pm7Var10.getClass();
                rm7VarZ0 = pm7Var10.z0("UPDATE podcast SET savedAt = ? WHERE id = ?");
                try {
                    rm7VarZ0.h(1);
                    rm7VarZ0.C(2, str);
                    rm7VarZ0.u0();
                    return dj9Var;
                } finally {
                }
            case DictionaryEntry.BASE_FORM /* 10 */:
                pm7 pm7Var11 = (pm7) obj;
                pm7Var11.getClass();
                rm7VarZ0 = pm7Var11.z0("UPDATE album SET savedAt = ? WHERE id = ?");
                try {
                    rm7VarZ0.h(1);
                    rm7VarZ0.C(2, str);
                    rm7VarZ0.u0();
                    return dj9Var;
                } finally {
                }
            case DictionaryEntry.READING /* 11 */:
                pm7 pm7Var12 = (pm7) obj;
                pm7Var12.getClass();
                rm7VarZ0 = pm7Var12.z0("SELECT * FROM playlist WHERE remoteId = ?");
                try {
                    rm7VarZ0.C(1, str);
                    int iD51 = d6.D(rm7VarZ0, "id");
                    int iD52 = d6.D(rm7VarZ0, "title");
                    int iD53 = d6.D(rm7VarZ0, "author");
                    int iD54 = d6.D(rm7VarZ0, "thumbnailUrl");
                    int iD55 = d6.D(rm7VarZ0, "remoteId");
                    int iD56 = d6.D(rm7VarZ0, "editable");
                    int iD57 = d6.D(rm7VarZ0, "pinned");
                    int iD58 = d6.D(rm7VarZ0, "createdAt");
                    int iD59 = d6.D(rm7VarZ0, "updatedAt");
                    int iD60 = d6.D(rm7VarZ0, "importedFrom");
                    int iD61 = d6.D(rm7VarZ0, "remoteSongCount");
                    ArrayList arrayList = new ArrayList();
                    while (rm7VarZ0.u0()) {
                        arrayList.add(new fk6(rm7VarZ0.X(iD51), rm7VarZ0.X(iD52), rm7VarZ0.isNull(iD53) ? null : rm7VarZ0.X(iD53), rm7VarZ0.isNull(iD54) ? null : rm7VarZ0.X(iD54), rm7VarZ0.isNull(iD55) ? null : rm7VarZ0.X(iD55), ((int) rm7VarZ0.getLong(iD56)) != 0, ((int) rm7VarZ0.getLong(iD57)) != 0, rm7VarZ0.getLong(iD58), rm7VarZ0.getLong(iD59), rm7VarZ0.isNull(iD60) ? null : rm7VarZ0.X(iD60), rm7VarZ0.isNull(iD61) ? null : Integer.valueOf((int) rm7VarZ0.getLong(iD61))));
                    }
                    return arrayList;
                } finally {
                }
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                pm7 pm7Var13 = (pm7) obj;
                pm7Var13.getClass();
                rm7VarZ0 = pm7Var13.z0("SELECT COUNT(*) FROM playlist_song WHERE playlistId = ?");
                try {
                    rm7VarZ0.C(1, str);
                    int i = rm7VarZ0.u0() ? (int) rm7VarZ0.getLong(0) : 0;
                    rm7VarZ0.close();
                    return Integer.valueOf(i);
                } finally {
                }
            case 13:
                pm7 pm7Var14 = (pm7) obj;
                pm7Var14.getClass();
                rm7VarZ0 = pm7Var14.z0("SELECT * FROM playlist_remote WHERE playlistId = ?");
                try {
                    rm7VarZ0.C(1, str);
                    int iD62 = d6.D(rm7VarZ0, "playlistId");
                    int iD63 = d6.D(rm7VarZ0, "remoteCount");
                    return rm7VarZ0.u0() ? new rk6(rm7VarZ0.X(iD62), (Integer) (rm7VarZ0.isNull(iD63) ? null : Integer.valueOf((int) rm7VarZ0.getLong(iD63))), rm7VarZ0.getLong(d6.D(rm7VarZ0, "syncedAt")), rm7VarZ0.getLong(d6.D(rm7VarZ0, "editingUntil"))) : null;
                } finally {
                }
            case 14:
                pm7 pm7Var15 = (pm7) obj;
                pm7Var15.getClass();
                rm7VarZ0 = pm7Var15.z0("UPDATE playlist SET remoteId = NULL WHERE id = ?");
                try {
                    rm7VarZ0.C(1, str);
                    rm7VarZ0.u0();
                    return dj9Var;
                } finally {
                }
            case 15:
                pm7 pm7Var16 = (pm7) obj;
                pm7Var16.getClass();
                rm7VarZ0 = pm7Var16.z0("DELETE FROM playlist WHERE id = ?");
                try {
                    rm7VarZ0.C(1, str);
                    rm7VarZ0.u0();
                    return dj9Var;
                } finally {
                }
            case 16:
                pm7 pm7Var17 = (pm7) obj;
                pm7Var17.getClass();
                rm7VarZ0 = pm7Var17.z0("DELETE FROM playlist_song WHERE playlistId = ?");
                try {
                    rm7VarZ0.C(1, str);
                    rm7VarZ0.u0();
                    return dj9Var;
                } finally {
                }
            case 17:
                return e(obj);
            case 18:
                pm7 pm7Var18 = (pm7) obj;
                pm7Var18.getClass();
                rm7VarZ0 = pm7Var18.z0("DELETE FROM playlist_remote WHERE playlistId = ?");
                try {
                    rm7VarZ0.C(1, str);
                    rm7VarZ0.u0();
                    return dj9Var;
                } finally {
                }
            case 19:
                List list = (List) obj;
                list.getClass();
                ArrayList arrayList2 = new ArrayList();
                for (Object obj2 : list) {
                    if (!tt3.o0(((qp5) obj2).a, str)) {
                        arrayList2.add(obj2);
                    }
                }
                return arrayList2;
            case 20:
                return g(obj);
            case 21:
                return h(obj);
            case 22:
                return i(obj);
            case 23:
                return o(obj);
            case 24:
                return p(obj);
            case 25:
                di8 di8Var = (di8) obj;
                di8Var.getClass();
                if (str != null) {
                    String str2 = di8Var.c;
                    if (tt3.o0(str2 != null ? j79.h(str2) : null, str)) {
                        return 0;
                    }
                }
                return 1;
            case 26:
                gc7 gc7Var = (gc7) obj;
                gc7Var.getClass();
                gc7Var.c("data");
                gc7Var.a.append(str);
                return dj9Var;
            case 27:
                return str + " (" + ((Integer) obj).intValue() + ")";
            case 28:
                ((rk4) obj).getClass();
                return new bh5(null, null, null, str.equals("uploaded"), null, 47);
            default:
                ww7 ww7Var = (ww7) obj;
                ww7Var.getClass();
                uw7.j(ww7Var, str);
                return dj9Var;
        }
    }
}
