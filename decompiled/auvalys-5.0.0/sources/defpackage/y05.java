package defpackage;

import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import java.util.ArrayList;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class y05 implements h13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ String Y;

    public /* synthetic */ y05(String str, byte b) {
        this.X = b;
        this.Y = str;
    }

    private final Object e(Object obj) throws Exception {
        String str = this.Y;
        pm7 pm7Var = (pm7) obj;
        pm7Var.getClass();
        rm7 rm7VarZ0 = pm7Var.z0("SELECT * FROM playlist WHERE editable = 1 AND title LIKE '%' || ? || '%' ESCAPE '!' ORDER BY title LIMIT ?");
        try {
            rm7VarZ0.C(1, str);
            rm7VarZ0.g(2, 200L);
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
                int i = iD2;
                int i2 = iD3;
                arrayList.add(new fk6(rm7VarZ0.X(iD), rm7VarZ0.X(iD2), rm7VarZ0.isNull(iD3) ? null : rm7VarZ0.X(iD3), rm7VarZ0.isNull(iD4) ? null : rm7VarZ0.X(iD4), rm7VarZ0.isNull(iD5) ? null : rm7VarZ0.X(iD5), ((int) rm7VarZ0.getLong(iD6)) != 0, ((int) rm7VarZ0.getLong(iD7)) != 0, rm7VarZ0.getLong(iD8), rm7VarZ0.getLong(iD9), rm7VarZ0.isNull(iD10) ? null : rm7VarZ0.X(iD10), rm7VarZ0.isNull(iD11) ? null : Integer.valueOf((int) rm7VarZ0.getLong(iD11))));
                iD2 = i;
                iD3 = i2;
            }
            return arrayList;
        } finally {
            rm7VarZ0.close();
        }
    }

    private final Object g(Object obj) throws Exception {
        int i;
        int i2;
        Integer numValueOf;
        String str = this.Y;
        pm7 pm7Var = (pm7) obj;
        pm7Var.getClass();
        rm7 rm7VarZ0 = pm7Var.z0("SELECT * FROM song WHERE blocked = 0 AND (addedAt IS NOT NULL OR id LIKE 'local:%') AND instr(',' || artistIds || ',', ',' || ? || ',') > 0 ORDER BY addedAt DESC");
        try {
            rm7VarZ0.C(1, str);
            int iD = d6.D(rm7VarZ0, "id");
            int iD2 = d6.D(rm7VarZ0, "title");
            int iD3 = d6.D(rm7VarZ0, "artistNames");
            int iD4 = d6.D(rm7VarZ0, "artistIds");
            int iD5 = d6.D(rm7VarZ0, "albumId");
            int iD6 = d6.D(rm7VarZ0, "albumTitle");
            int iD7 = d6.D(rm7VarZ0, "durationSec");
            int iD8 = d6.D(rm7VarZ0, "thumbnailUrl");
            int iD9 = d6.D(rm7VarZ0, "explicit");
            int iD10 = d6.D(rm7VarZ0, "isVideo");
            int iD11 = d6.D(rm7VarZ0, "likedAt");
            int iD12 = d6.D(rm7VarZ0, "addedAt");
            int iD13 = d6.D(rm7VarZ0, "playCount");
            int iD14 = d6.D(rm7VarZ0, "totalPlayMs");
            int iD15 = d6.D(rm7VarZ0, "lastPlayedAt");
            int iD16 = d6.D(rm7VarZ0, "localUri");
            int iD17 = d6.D(rm7VarZ0, "blocked");
            int iD18 = d6.D(rm7VarZ0, "uploaded");
            int iD19 = d6.D(rm7VarZ0, "episode");
            ArrayList arrayList = new ArrayList();
            while (rm7VarZ0.u0()) {
                String strX = rm7VarZ0.X(iD);
                String strX2 = rm7VarZ0.X(iD2);
                String strX3 = rm7VarZ0.X(iD3);
                String strX4 = rm7VarZ0.X(iD4);
                String strX5 = rm7VarZ0.isNull(iD5) ? null : rm7VarZ0.X(iD5);
                String strX6 = rm7VarZ0.isNull(iD6) ? null : rm7VarZ0.X(iD6);
                if (rm7VarZ0.isNull(iD7)) {
                    i = iD2;
                    i2 = iD3;
                    numValueOf = null;
                } else {
                    i = iD2;
                    i2 = iD3;
                    numValueOf = Integer.valueOf((int) rm7VarZ0.getLong(iD7));
                }
                String strX7 = rm7VarZ0.isNull(iD8) ? null : rm7VarZ0.X(iD8);
                boolean z = ((int) rm7VarZ0.getLong(iD9)) != 0;
                int i3 = iD4;
                boolean z2 = ((int) rm7VarZ0.getLong(iD10)) != 0;
                Long lValueOf = rm7VarZ0.isNull(iD11) ? null : Long.valueOf(rm7VarZ0.getLong(iD11));
                Long lValueOf2 = rm7VarZ0.isNull(iD12) ? null : Long.valueOf(rm7VarZ0.getLong(iD12));
                int i4 = (int) rm7VarZ0.getLong(iD13);
                long j = rm7VarZ0.getLong(iD14);
                int i5 = iD15;
                Long lValueOf3 = rm7VarZ0.isNull(i5) ? null : Long.valueOf(rm7VarZ0.getLong(i5));
                int i6 = iD;
                int i7 = iD16;
                String strX8 = rm7VarZ0.isNull(i7) ? null : rm7VarZ0.X(i7);
                iD16 = i7;
                int i8 = iD17;
                int i9 = iD18;
                int i10 = iD19;
                int i11 = iD5;
                arrayList.add(new xb8(strX, strX2, strX3, strX4, strX5, strX6, numValueOf, strX7, z, z2, lValueOf, lValueOf2, i4, j, lValueOf3, strX8, ((int) rm7VarZ0.getLong(i8)) != 0, ((int) rm7VarZ0.getLong(i9)) != 0, ((int) rm7VarZ0.getLong(i10)) != 0));
                iD4 = i3;
                iD5 = i11;
                iD17 = i8;
                iD19 = i10;
                iD3 = i2;
                iD = i6;
                iD15 = i5;
                iD18 = i9;
                iD2 = i;
            }
            return arrayList;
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

    private final Object i(Object obj) throws Exception {
        int i;
        Integer numValueOf;
        String str = this.Y;
        pm7 pm7Var = (pm7) obj;
        pm7Var.getClass();
        rm7 rm7VarZ0 = pm7Var.z0("SELECT * FROM album WHERE (savedAt IS NOT NULL OR id LIKE 'local:%') AND instr(',' || artistIds || ',', ',' || ? || ',') > 0 ORDER BY savedAt DESC");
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
            ArrayList arrayList = new ArrayList();
            while (rm7VarZ0.u0()) {
                String strX = rm7VarZ0.X(iD);
                String strX2 = rm7VarZ0.X(iD2);
                String strX3 = rm7VarZ0.X(iD3);
                String strX4 = rm7VarZ0.X(iD4);
                if (rm7VarZ0.isNull(iD5)) {
                    i = iD2;
                    numValueOf = null;
                } else {
                    i = iD2;
                    numValueOf = Integer.valueOf((int) rm7VarZ0.getLong(iD5));
                }
                arrayList.add(new dc(strX, strX2, strX3, strX4, numValueOf, rm7VarZ0.isNull(iD6) ? null : rm7VarZ0.X(iD6), rm7VarZ0.isNull(iD7) ? null : rm7VarZ0.X(iD7), rm7VarZ0.isNull(iD8) ? null : Integer.valueOf((int) rm7VarZ0.getLong(iD8)), rm7VarZ0.isNull(iD9) ? null : Long.valueOf(rm7VarZ0.getLong(iD9)), rm7VarZ0.getLong(iD10), ((int) rm7VarZ0.getLong(iD11)) != 0));
                iD2 = i;
            }
            return arrayList;
        } finally {
            rm7VarZ0.close();
        }
    }

    private final Object o(Object obj) throws Exception {
        int i;
        int i2;
        Integer numValueOf;
        String str = this.Y;
        pm7 pm7Var = (pm7) obj;
        pm7Var.getClass();
        rm7 rm7VarZ0 = pm7Var.z0("SELECT * FROM song WHERE blocked = 0 AND (title LIKE '%' || ? || '%' ESCAPE '!' OR albumTitle LIKE '%' || ? || '%' ESCAPE '!' OR artistNames LIKE '%' || ? || '%' ESCAPE '!') AND (addedAt IS NOT NULL OR likedAt IS NOT NULL OR id LIKE 'local:%' OR id IN (SELECT songId FROM download WHERE state = 'DONE')) ORDER BY totalPlayMs DESC, title LIMIT ?");
        try {
            rm7VarZ0.C(1, str);
            rm7VarZ0.C(2, str);
            rm7VarZ0.C(3, str);
            rm7VarZ0.g(4, 500L);
            int iD = d6.D(rm7VarZ0, "id");
            int iD2 = d6.D(rm7VarZ0, "title");
            int iD3 = d6.D(rm7VarZ0, "artistNames");
            int iD4 = d6.D(rm7VarZ0, "artistIds");
            int iD5 = d6.D(rm7VarZ0, "albumId");
            int iD6 = d6.D(rm7VarZ0, "albumTitle");
            int iD7 = d6.D(rm7VarZ0, "durationSec");
            int iD8 = d6.D(rm7VarZ0, "thumbnailUrl");
            int iD9 = d6.D(rm7VarZ0, "explicit");
            int iD10 = d6.D(rm7VarZ0, "isVideo");
            int iD11 = d6.D(rm7VarZ0, "likedAt");
            int iD12 = d6.D(rm7VarZ0, "addedAt");
            int iD13 = d6.D(rm7VarZ0, "playCount");
            int iD14 = d6.D(rm7VarZ0, "totalPlayMs");
            int iD15 = d6.D(rm7VarZ0, "lastPlayedAt");
            int iD16 = d6.D(rm7VarZ0, "localUri");
            int iD17 = d6.D(rm7VarZ0, "blocked");
            int iD18 = d6.D(rm7VarZ0, "uploaded");
            int iD19 = d6.D(rm7VarZ0, "episode");
            ArrayList arrayList = new ArrayList();
            while (rm7VarZ0.u0()) {
                String strX = rm7VarZ0.X(iD);
                String strX2 = rm7VarZ0.X(iD2);
                String strX3 = rm7VarZ0.X(iD3);
                String strX4 = rm7VarZ0.X(iD4);
                String strX5 = rm7VarZ0.isNull(iD5) ? null : rm7VarZ0.X(iD5);
                String strX6 = rm7VarZ0.isNull(iD6) ? null : rm7VarZ0.X(iD6);
                if (rm7VarZ0.isNull(iD7)) {
                    i = iD2;
                    i2 = iD3;
                    numValueOf = null;
                } else {
                    i = iD2;
                    i2 = iD3;
                    numValueOf = Integer.valueOf((int) rm7VarZ0.getLong(iD7));
                }
                String strX7 = rm7VarZ0.isNull(iD8) ? null : rm7VarZ0.X(iD8);
                boolean z = ((int) rm7VarZ0.getLong(iD9)) != 0;
                int i3 = iD4;
                boolean z2 = ((int) rm7VarZ0.getLong(iD10)) != 0;
                Long lValueOf = rm7VarZ0.isNull(iD11) ? null : Long.valueOf(rm7VarZ0.getLong(iD11));
                Long lValueOf2 = rm7VarZ0.isNull(iD12) ? null : Long.valueOf(rm7VarZ0.getLong(iD12));
                int i4 = (int) rm7VarZ0.getLong(iD13);
                long j = rm7VarZ0.getLong(iD14);
                int i5 = iD15;
                Long lValueOf3 = rm7VarZ0.isNull(i5) ? null : Long.valueOf(rm7VarZ0.getLong(i5));
                int i6 = iD;
                int i7 = iD16;
                String strX8 = rm7VarZ0.isNull(i7) ? null : rm7VarZ0.X(i7);
                iD16 = i7;
                int i8 = iD17;
                int i9 = iD18;
                int i10 = iD19;
                int i11 = iD5;
                arrayList.add(new xb8(strX, strX2, strX3, strX4, strX5, strX6, numValueOf, strX7, z, z2, lValueOf, lValueOf2, i4, j, lValueOf3, strX8, ((int) rm7VarZ0.getLong(i8)) != 0, ((int) rm7VarZ0.getLong(i9)) != 0, ((int) rm7VarZ0.getLong(i10)) != 0));
                iD4 = i3;
                iD5 = i11;
                iD17 = i8;
                iD19 = i10;
                iD3 = i2;
                iD = i6;
                iD15 = i5;
                iD18 = i9;
                iD2 = i;
            }
            return arrayList;
        } finally {
            rm7VarZ0.close();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0, types: [du] */
    private final Object p(Object obj) throws Exception {
        String str = this.Y;
        pm7 pm7Var = (pm7) obj;
        pm7Var.getClass();
        rm7 rm7VarZ0 = pm7Var.z0("SELECT * FROM artist_extra WHERE artistId = ?");
        try {
            rm7VarZ0.C(1, str);
            int iD = d6.D(rm7VarZ0, "artistId");
            int iD2 = d6.D(rm7VarZ0, "channelId");
            int iD3 = d6.D(rm7VarZ0, "podcastChannel");
            int iD4 = d6.D(rm7VarZ0, "pageJson");
            int iD5 = d6.D(rm7VarZ0, "pageAt");
            if (rm7VarZ0.u0()) {
                duVar = new du(rm7VarZ0.getLong(iD5), rm7VarZ0.X(iD), rm7VarZ0.isNull(iD2) ? null : rm7VarZ0.X(iD2), rm7VarZ0.isNull(iD4) ? null : rm7VarZ0.X(iD4), ((int) rm7VarZ0.getLong(iD3)) != 0);
            }
            return duVar;
        } finally {
            rm7VarZ0.close();
        }
    }

    private final Object q(Object obj) throws Exception {
        int i;
        int i2;
        Integer numValueOf;
        String str = this.Y;
        pm7 pm7Var = (pm7) obj;
        pm7Var.getClass();
        rm7 rm7VarZ0 = pm7Var.z0("SELECT song.* FROM album_song JOIN song ON song.id = album_song.songId WHERE album_song.albumId = ? ORDER BY album_song.position");
        try {
            rm7VarZ0.C(1, str);
            int iD = d6.D(rm7VarZ0, "id");
            int iD2 = d6.D(rm7VarZ0, "title");
            int iD3 = d6.D(rm7VarZ0, "artistNames");
            int iD4 = d6.D(rm7VarZ0, "artistIds");
            int iD5 = d6.D(rm7VarZ0, "albumId");
            int iD6 = d6.D(rm7VarZ0, "albumTitle");
            int iD7 = d6.D(rm7VarZ0, "durationSec");
            int iD8 = d6.D(rm7VarZ0, "thumbnailUrl");
            int iD9 = d6.D(rm7VarZ0, "explicit");
            int iD10 = d6.D(rm7VarZ0, "isVideo");
            int iD11 = d6.D(rm7VarZ0, "likedAt");
            int iD12 = d6.D(rm7VarZ0, "addedAt");
            int iD13 = d6.D(rm7VarZ0, "playCount");
            int iD14 = d6.D(rm7VarZ0, "totalPlayMs");
            int iD15 = d6.D(rm7VarZ0, "lastPlayedAt");
            int iD16 = d6.D(rm7VarZ0, "localUri");
            int iD17 = d6.D(rm7VarZ0, "blocked");
            int iD18 = d6.D(rm7VarZ0, "uploaded");
            int iD19 = d6.D(rm7VarZ0, "episode");
            ArrayList arrayList = new ArrayList();
            while (rm7VarZ0.u0()) {
                String strX = rm7VarZ0.X(iD);
                String strX2 = rm7VarZ0.X(iD2);
                String strX3 = rm7VarZ0.X(iD3);
                String strX4 = rm7VarZ0.X(iD4);
                String strX5 = rm7VarZ0.isNull(iD5) ? null : rm7VarZ0.X(iD5);
                String strX6 = rm7VarZ0.isNull(iD6) ? null : rm7VarZ0.X(iD6);
                if (rm7VarZ0.isNull(iD7)) {
                    i = iD2;
                    i2 = iD3;
                    numValueOf = null;
                } else {
                    i = iD2;
                    i2 = iD3;
                    numValueOf = Integer.valueOf((int) rm7VarZ0.getLong(iD7));
                }
                String strX7 = rm7VarZ0.isNull(iD8) ? null : rm7VarZ0.X(iD8);
                boolean z = ((int) rm7VarZ0.getLong(iD9)) != 0;
                int i3 = iD4;
                boolean z2 = ((int) rm7VarZ0.getLong(iD10)) != 0;
                Long lValueOf = rm7VarZ0.isNull(iD11) ? null : Long.valueOf(rm7VarZ0.getLong(iD11));
                Long lValueOf2 = rm7VarZ0.isNull(iD12) ? null : Long.valueOf(rm7VarZ0.getLong(iD12));
                int i4 = (int) rm7VarZ0.getLong(iD13);
                long j = rm7VarZ0.getLong(iD14);
                int i5 = iD15;
                Long lValueOf3 = rm7VarZ0.isNull(i5) ? null : Long.valueOf(rm7VarZ0.getLong(i5));
                int i6 = iD;
                int i7 = iD16;
                String strX8 = rm7VarZ0.isNull(i7) ? null : rm7VarZ0.X(i7);
                iD16 = i7;
                int i8 = iD17;
                int i9 = iD18;
                int i10 = iD19;
                int i11 = iD5;
                arrayList.add(new xb8(strX, strX2, strX3, strX4, strX5, strX6, numValueOf, strX7, z, z2, lValueOf, lValueOf2, i4, j, lValueOf3, strX8, ((int) rm7VarZ0.getLong(i8)) != 0, ((int) rm7VarZ0.getLong(i9)) != 0, ((int) rm7VarZ0.getLong(i10)) != 0));
                iD4 = i3;
                iD5 = i11;
                iD17 = i8;
                iD19 = i10;
                iD3 = i2;
                iD = i6;
                iD15 = i5;
                iD18 = i9;
                iD2 = i;
            }
            return arrayList;
        } finally {
            rm7VarZ0.close();
        }
    }

    private final Object r(Object obj) throws Exception {
        String str = this.Y;
        pm7 pm7Var = (pm7) obj;
        pm7Var.getClass();
        rm7 rm7VarZ0 = pm7Var.z0("SELECT EXISTS(SELECT 1 FROM speed_dial_pin WHERE id = ?)");
        try {
            rm7VarZ0.C(1, str);
            boolean z = false;
            if (rm7VarZ0.u0()) {
                z = ((int) rm7VarZ0.getLong(0)) != 0;
            }
            rm7VarZ0.close();
            return Boolean.valueOf(z);
        } catch (Throwable th) {
            rm7VarZ0.close();
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v0, types: [fk6] */
    private final Object s(Object obj) throws Exception {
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

    private final Object t(Object obj) throws Exception {
        int i;
        int i2;
        Integer numValueOf;
        int i3;
        int i4;
        Long lValueOf;
        int i5;
        int i6;
        String str = this.Y;
        pm7 pm7Var = (pm7) obj;
        pm7Var.getClass();
        rm7 rm7VarZ0 = pm7Var.z0("SELECT song.*, playlist_song.position AS position, playlist_song.setVideoId AS setVideoId, playlist_song.addedAt AS entryAddedAt FROM playlist_song JOIN song ON song.id = playlist_song.songId WHERE playlist_song.playlistId = ? ORDER BY playlist_song.position");
        try {
            rm7VarZ0.C(1, str);
            int iD = d6.D(rm7VarZ0, "id");
            int iD2 = d6.D(rm7VarZ0, "title");
            int iD3 = d6.D(rm7VarZ0, "artistNames");
            int iD4 = d6.D(rm7VarZ0, "artistIds");
            int iD5 = d6.D(rm7VarZ0, "albumId");
            int iD6 = d6.D(rm7VarZ0, "albumTitle");
            int iD7 = d6.D(rm7VarZ0, "durationSec");
            int iD8 = d6.D(rm7VarZ0, "thumbnailUrl");
            int iD9 = d6.D(rm7VarZ0, "explicit");
            int iD10 = d6.D(rm7VarZ0, "isVideo");
            int iD11 = d6.D(rm7VarZ0, "likedAt");
            int iD12 = d6.D(rm7VarZ0, "addedAt");
            int iD13 = d6.D(rm7VarZ0, "playCount");
            int iD14 = d6.D(rm7VarZ0, "totalPlayMs");
            int iD15 = d6.D(rm7VarZ0, "lastPlayedAt");
            int iD16 = d6.D(rm7VarZ0, "localUri");
            int iD17 = d6.D(rm7VarZ0, "blocked");
            int iD18 = d6.D(rm7VarZ0, "uploaded");
            int iD19 = d6.D(rm7VarZ0, "episode");
            int iD20 = d6.D(rm7VarZ0, "position");
            int i7 = iD14;
            int iD21 = d6.D(rm7VarZ0, "setVideoId");
            int i8 = iD13;
            int iD22 = d6.D(rm7VarZ0, "entryAddedAt");
            int i9 = iD12;
            ArrayList arrayList = new ArrayList();
            while (rm7VarZ0.u0()) {
                int i10 = iD11;
                ArrayList arrayList2 = arrayList;
                int i11 = (int) rm7VarZ0.getLong(iD20);
                String strX = rm7VarZ0.isNull(iD21) ? null : rm7VarZ0.X(iD21);
                long j = rm7VarZ0.getLong(iD22);
                String strX2 = rm7VarZ0.X(iD);
                String strX3 = rm7VarZ0.X(iD2);
                String strX4 = rm7VarZ0.X(iD3);
                String strX5 = rm7VarZ0.X(iD4);
                String strX6 = rm7VarZ0.isNull(iD5) ? null : rm7VarZ0.X(iD5);
                String strX7 = rm7VarZ0.isNull(iD6) ? null : rm7VarZ0.X(iD6);
                if (rm7VarZ0.isNull(iD7)) {
                    i = iD20;
                    i2 = iD2;
                    numValueOf = null;
                } else {
                    i = iD20;
                    i2 = iD2;
                    numValueOf = Integer.valueOf((int) rm7VarZ0.getLong(iD7));
                }
                String strX8 = rm7VarZ0.isNull(iD8) ? null : rm7VarZ0.X(iD8);
                boolean z = ((int) rm7VarZ0.getLong(iD9)) != 0;
                int i12 = iD3;
                boolean z2 = ((int) rm7VarZ0.getLong(iD10)) != 0;
                Long lValueOf2 = rm7VarZ0.isNull(i10) ? null : Long.valueOf(rm7VarZ0.getLong(i10));
                int i13 = i9;
                if (rm7VarZ0.isNull(i13)) {
                    int i14 = i8;
                    i3 = iD;
                    i4 = i14;
                    lValueOf = null;
                    i6 = i12;
                    i5 = i10;
                } else {
                    int i15 = i8;
                    i3 = iD;
                    i4 = i15;
                    lValueOf = Long.valueOf(rm7VarZ0.getLong(i13));
                    i5 = i10;
                    i6 = i12;
                }
                int i16 = (int) rm7VarZ0.getLong(i4);
                int i17 = i7;
                long j2 = rm7VarZ0.getLong(i17);
                int i18 = i4;
                int i19 = iD15;
                Long lValueOf3 = rm7VarZ0.isNull(i19) ? null : Long.valueOf(rm7VarZ0.getLong(i19));
                iD15 = i19;
                int i20 = iD16;
                String strX9 = rm7VarZ0.isNull(i20) ? null : rm7VarZ0.X(i20);
                iD16 = i20;
                int i21 = iD17;
                int i22 = iD18;
                int i23 = iD19;
                int i24 = iD4;
                arrayList2.add(new ok6(new xb8(strX2, strX3, strX4, strX5, strX6, strX7, numValueOf, strX8, z, z2, lValueOf2, lValueOf, i16, j2, lValueOf3, strX9, ((int) rm7VarZ0.getLong(i21)) != 0, ((int) rm7VarZ0.getLong(i22)) != 0, ((int) rm7VarZ0.getLong(i23)) != 0), i11, strX, j));
                iD17 = i21;
                iD = i3;
                i8 = i18;
                i7 = i17;
                iD19 = i23;
                iD2 = i2;
                arrayList = arrayList2;
                iD4 = i24;
                iD3 = i6;
                iD11 = i5;
                i9 = i13;
                iD18 = i22;
                iD20 = i;
            }
            return arrayList;
        } finally {
            rm7VarZ0.close();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v0, types: [fk6] */
    private final Object u(Object obj) throws Exception {
        String str = this.Y;
        pm7 pm7Var = (pm7) obj;
        pm7Var.getClass();
        rm7 rm7VarZ0 = pm7Var.z0("SELECT * FROM playlist WHERE remoteId = ? OR id = ? LIMIT 1");
        try {
            rm7VarZ0.C(1, str);
            rm7VarZ0.C(2, str);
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

    private final Object v(Object obj) throws Exception {
        String str = this.Y;
        pm7 pm7Var = (pm7) obj;
        pm7Var.getClass();
        rm7 rm7VarZ0 = pm7Var.z0("SELECT song.thumbnailUrl FROM playlist_song JOIN song ON song.id = playlist_song.songId WHERE playlist_song.playlistId = ? AND song.thumbnailUrl IS NOT NULL ORDER BY playlist_song.position LIMIT 4");
        try {
            rm7VarZ0.C(1, str);
            ArrayList arrayList = new ArrayList();
            while (rm7VarZ0.u0()) {
                arrayList.add(rm7VarZ0.X(0));
            }
            return arrayList;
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
                rm7VarZ0 = pm7Var.z0("SELECT * FROM lyrics_previous WHERE songId = ?");
                try {
                    rm7VarZ0.C(1, str);
                    int iD = d6.D(rm7VarZ0, "songId");
                    int iD2 = d6.D(rm7VarZ0, "text");
                    int iD3 = d6.D(rm7VarZ0, "source");
                    int iD4 = d6.D(rm7VarZ0, "savedAt");
                    int iD5 = d6.D(rm7VarZ0, "handMade");
                    if (rm7VarZ0.u0()) {
                        q25Var = new q25(rm7VarZ0.getLong(iD4), rm7VarZ0.X(iD), rm7VarZ0.X(iD2), rm7VarZ0.X(iD3), ((int) rm7VarZ0.getLong(iD5)) != 0);
                    }
                    return q25Var;
                } finally {
                }
            case 1:
                pm7 pm7Var2 = (pm7) obj;
                pm7Var2.getClass();
                rm7VarZ0 = pm7Var2.z0("SELECT * FROM lyrics_previous WHERE songId = ?");
                try {
                    rm7VarZ0.C(1, str);
                    int iD6 = d6.D(rm7VarZ0, "songId");
                    int iD7 = d6.D(rm7VarZ0, "text");
                    int iD8 = d6.D(rm7VarZ0, "source");
                    int iD9 = d6.D(rm7VarZ0, "savedAt");
                    int iD10 = d6.D(rm7VarZ0, "handMade");
                    if (rm7VarZ0.u0()) {
                        q25Var = new q25(rm7VarZ0.getLong(iD9), rm7VarZ0.X(iD6), rm7VarZ0.X(iD7), rm7VarZ0.X(iD8), ((int) rm7VarZ0.getLong(iD10)) != 0);
                    }
                    return q25Var;
                } finally {
                }
            case 2:
                pm7 pm7Var3 = (pm7) obj;
                pm7Var3.getClass();
                rm7VarZ0 = pm7Var3.z0("SELECT * FROM lyrics_pick WHERE songId = ?");
                try {
                    rm7VarZ0.C(1, str);
                    int iD11 = d6.D(rm7VarZ0, "songId");
                    int iD12 = d6.D(rm7VarZ0, "source");
                    int iD13 = d6.D(rm7VarZ0, "pickedAt");
                    if (rm7VarZ0.u0()) {
                        q25Var = new l25(rm7VarZ0.getLong(iD13), rm7VarZ0.X(iD11), rm7VarZ0.X(iD12));
                    }
                    return q25Var;
                } finally {
                }
            case 3:
                pm7 pm7Var4 = (pm7) obj;
                pm7Var4.getClass();
                rm7VarZ0 = pm7Var4.z0("SELECT * FROM lyrics_pick WHERE songId = ?");
                try {
                    rm7VarZ0.C(1, str);
                    int iD14 = d6.D(rm7VarZ0, "songId");
                    int iD15 = d6.D(rm7VarZ0, "source");
                    int iD16 = d6.D(rm7VarZ0, "pickedAt");
                    if (rm7VarZ0.u0()) {
                        q25Var = new l25(rm7VarZ0.getLong(iD16), rm7VarZ0.X(iD14), rm7VarZ0.X(iD15));
                    }
                    return q25Var;
                } finally {
                }
            case 4:
                pm7 pm7Var5 = (pm7) obj;
                pm7Var5.getClass();
                rm7VarZ0 = pm7Var5.z0("DELETE FROM lyrics_pick WHERE songId = ?");
                try {
                    rm7VarZ0.C(1, str);
                    rm7VarZ0.u0();
                    return dj9Var;
                } finally {
                }
            case 5:
                pm7 pm7Var6 = (pm7) obj;
                pm7Var6.getClass();
                rm7VarZ0 = pm7Var6.z0("SELECT * FROM lyrics WHERE songId = ?");
                try {
                    rm7VarZ0.C(1, str);
                    int iD17 = d6.D(rm7VarZ0, "songId");
                    int iD18 = d6.D(rm7VarZ0, "source");
                    int iD19 = d6.D(rm7VarZ0, "synced");
                    int iD20 = d6.D(rm7VarZ0, "plain");
                    int iD21 = d6.D(rm7VarZ0, "offsetMs");
                    int iD22 = d6.D(rm7VarZ0, "pinned");
                    int iD23 = d6.D(rm7VarZ0, "fetchedAt");
                    int iD24 = d6.D(rm7VarZ0, "translation");
                    int iD25 = d6.D(rm7VarZ0, "translationLang");
                    int iD26 = d6.D(rm7VarZ0, "translationMode");
                    int iD27 = d6.D(rm7VarZ0, "romanize");
                    if (rm7VarZ0.u0()) {
                        q25Var = new c15(rm7VarZ0.X(iD17), rm7VarZ0.X(iD18), rm7VarZ0.isNull(iD19) ? null : rm7VarZ0.X(iD19), rm7VarZ0.isNull(iD20) ? null : rm7VarZ0.X(iD20), (int) rm7VarZ0.getLong(iD21), ((int) rm7VarZ0.getLong(iD22)) != 0, rm7VarZ0.getLong(iD23), rm7VarZ0.isNull(iD24) ? null : rm7VarZ0.X(iD24), rm7VarZ0.isNull(iD25) ? null : rm7VarZ0.X(iD25), rm7VarZ0.isNull(iD26) ? null : rm7VarZ0.X(iD26), ((int) rm7VarZ0.getLong(iD27)) != 0);
                    }
                    return q25Var;
                } finally {
                }
            case 6:
                pm7 pm7Var7 = (pm7) obj;
                pm7Var7.getClass();
                rm7VarZ0 = pm7Var7.z0("SELECT songId FROM playlist_song WHERE playlistId = ? ORDER BY position");
                try {
                    rm7VarZ0.C(1, str);
                    ArrayList arrayList = new ArrayList();
                    while (rm7VarZ0.u0()) {
                        arrayList.add(rm7VarZ0.X(0));
                    }
                    return arrayList;
                } finally {
                }
            case 7:
                int iIntValue = ((Integer) obj).intValue();
                if (iIntValue == 1) {
                    return wl1.n(str, " (Auralys)");
                }
                return str + " (Auralys " + iIntValue + ")";
            case 8:
                pm7 pm7Var8 = (pm7) obj;
                pm7Var8.getClass();
                rm7VarZ0 = pm7Var8.z0("SELECT * FROM album WHERE title LIKE '%' || ? || '%' ESCAPE '!' AND id IN (SELECT albumId FROM song WHERE addedAt IS NOT NULL AND albumId IS NOT NULL) ORDER BY title LIMIT ?");
                try {
                    rm7VarZ0.C(1, str);
                    rm7VarZ0.g(2, 200L);
                    int iD28 = d6.D(rm7VarZ0, "id");
                    int iD29 = d6.D(rm7VarZ0, "title");
                    int iD30 = d6.D(rm7VarZ0, "artistNames");
                    int iD31 = d6.D(rm7VarZ0, "artistIds");
                    int iD32 = d6.D(rm7VarZ0, "year");
                    int iD33 = d6.D(rm7VarZ0, "thumbnailUrl");
                    int iD34 = d6.D(rm7VarZ0, "playlistId");
                    int iD35 = d6.D(rm7VarZ0, "songCount");
                    int iD36 = d6.D(rm7VarZ0, "savedAt");
                    int iD37 = d6.D(rm7VarZ0, "updatedAt");
                    int iD38 = d6.D(rm7VarZ0, "uploaded");
                    ArrayList arrayList2 = new ArrayList();
                    while (rm7VarZ0.u0()) {
                        arrayList2.add(new dc(rm7VarZ0.X(iD28), rm7VarZ0.X(iD29), rm7VarZ0.X(iD30), rm7VarZ0.X(iD31), rm7VarZ0.isNull(iD32) ? null : Integer.valueOf((int) rm7VarZ0.getLong(iD32)), rm7VarZ0.isNull(iD33) ? null : rm7VarZ0.X(iD33), rm7VarZ0.isNull(iD34) ? null : rm7VarZ0.X(iD34), rm7VarZ0.isNull(iD35) ? null : Integer.valueOf((int) rm7VarZ0.getLong(iD35)), rm7VarZ0.isNull(iD36) ? null : Long.valueOf(rm7VarZ0.getLong(iD36)), rm7VarZ0.getLong(iD37), ((int) rm7VarZ0.getLong(iD38)) != 0));
                    }
                    return arrayList2;
                } finally {
                }
            case 9:
                pm7 pm7Var9 = (pm7) obj;
                pm7Var9.getClass();
                rm7VarZ0 = pm7Var9.z0("SELECT * FROM playlist WHERE id = ? OR remoteId = ? ORDER BY (id = ?) DESC LIMIT 1");
                try {
                    rm7VarZ0.C(1, str);
                    rm7VarZ0.C(2, str);
                    rm7VarZ0.C(3, str);
                    int iD39 = d6.D(rm7VarZ0, "id");
                    int iD40 = d6.D(rm7VarZ0, "title");
                    int iD41 = d6.D(rm7VarZ0, "author");
                    int iD42 = d6.D(rm7VarZ0, "thumbnailUrl");
                    int iD43 = d6.D(rm7VarZ0, "remoteId");
                    int iD44 = d6.D(rm7VarZ0, "editable");
                    int iD45 = d6.D(rm7VarZ0, "pinned");
                    int iD46 = d6.D(rm7VarZ0, "createdAt");
                    int iD47 = d6.D(rm7VarZ0, "updatedAt");
                    int iD48 = d6.D(rm7VarZ0, "importedFrom");
                    int iD49 = d6.D(rm7VarZ0, "remoteSongCount");
                    if (rm7VarZ0.u0()) {
                        q25Var = new fk6(rm7VarZ0.X(iD39), rm7VarZ0.X(iD40), rm7VarZ0.isNull(iD41) ? null : rm7VarZ0.X(iD41), rm7VarZ0.isNull(iD42) ? null : rm7VarZ0.X(iD42), rm7VarZ0.isNull(iD43) ? null : rm7VarZ0.X(iD43), ((int) rm7VarZ0.getLong(iD44)) != 0, ((int) rm7VarZ0.getLong(iD45)) != 0, rm7VarZ0.getLong(iD46), rm7VarZ0.getLong(iD47), rm7VarZ0.isNull(iD48) ? null : rm7VarZ0.X(iD48), rm7VarZ0.isNull(iD49) ? null : Integer.valueOf((int) rm7VarZ0.getLong(iD49)));
                    }
                    return q25Var;
                } finally {
                }
            case DictionaryEntry.BASE_FORM /* 10 */:
                pm7 pm7Var10 = (pm7) obj;
                pm7Var10.getClass();
                rm7VarZ0 = pm7Var10.z0("DELETE FROM album WHERE id = ?");
                try {
                    rm7VarZ0.C(1, str);
                    rm7VarZ0.u0();
                    return dj9Var;
                } finally {
                }
            case DictionaryEntry.READING /* 11 */:
                pm7 pm7Var11 = (pm7) obj;
                pm7Var11.getClass();
                rm7VarZ0 = pm7Var11.z0("SELECT * FROM artist WHERE id = ?");
                try {
                    rm7VarZ0.C(1, str);
                    int iD50 = d6.D(rm7VarZ0, "id");
                    int iD51 = d6.D(rm7VarZ0, "name");
                    int iD52 = d6.D(rm7VarZ0, "thumbnailUrl");
                    int iD53 = d6.D(rm7VarZ0, "isChannel");
                    int iD54 = d6.D(rm7VarZ0, "followedAt");
                    int iD55 = d6.D(rm7VarZ0, "updatedAt");
                    int iD56 = d6.D(rm7VarZ0, "podcastChannel");
                    if (rm7VarZ0.u0()) {
                        q25Var = new bu(rm7VarZ0.X(iD50), rm7VarZ0.X(iD51), rm7VarZ0.isNull(iD52) ? null : rm7VarZ0.X(iD52), ((int) rm7VarZ0.getLong(iD53)) != 0, rm7VarZ0.isNull(iD54) ? null : Long.valueOf(rm7VarZ0.getLong(iD54)), rm7VarZ0.getLong(iD55), ((int) rm7VarZ0.getLong(iD56)) != 0);
                    }
                    return q25Var;
                } finally {
                }
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                pm7 pm7Var12 = (pm7) obj;
                pm7Var12.getClass();
                rm7VarZ0 = pm7Var12.z0("DELETE FROM playlist_remote WHERE playlistId = ?");
                try {
                    rm7VarZ0.C(1, str);
                    rm7VarZ0.u0();
                    return dj9Var;
                } finally {
                }
            case 13:
                pm7 pm7Var13 = (pm7) obj;
                pm7Var13.getClass();
                rm7VarZ0 = pm7Var13.z0("SELECT * FROM song_remote WHERE songId = ?");
                try {
                    rm7VarZ0.C(1, str);
                    int iD57 = d6.D(rm7VarZ0, "songId");
                    int iD58 = d6.D(rm7VarZ0, "uploadEntityId");
                    int iD59 = d6.D(rm7VarZ0, "uploadedAt");
                    int iD60 = d6.D(rm7VarZ0, "libraryAddToken");
                    int iD61 = d6.D(rm7VarZ0, "libraryRemoveToken");
                    int iD62 = d6.D(rm7VarZ0, "episode");
                    int iD63 = d6.D(rm7VarZ0, "laterAt");
                    int iD64 = d6.D(rm7VarZ0, "laterSetVideoId");
                    int iD65 = d6.D(rm7VarZ0, "positionMs");
                    if (rm7VarZ0.u0()) {
                        q25Var = new zc8(rm7VarZ0.X(iD57), rm7VarZ0.isNull(iD58) ? null : rm7VarZ0.X(iD58), rm7VarZ0.isNull(iD59) ? null : Long.valueOf(rm7VarZ0.getLong(iD59)), rm7VarZ0.isNull(iD60) ? null : rm7VarZ0.X(iD60), rm7VarZ0.isNull(iD61) ? null : rm7VarZ0.X(iD61), ((int) rm7VarZ0.getLong(iD62)) != 0, rm7VarZ0.isNull(iD63) ? null : Long.valueOf(rm7VarZ0.getLong(iD63)), rm7VarZ0.isNull(iD64) ? null : rm7VarZ0.X(iD64), rm7VarZ0.getLong(iD65));
                    }
                    return q25Var;
                } finally {
                }
            case 14:
                return e(obj);
            case 15:
                return h(obj);
            case 16:
                pm7 pm7Var14 = (pm7) obj;
                pm7Var14.getClass();
                rm7VarZ0 = pm7Var14.z0("DELETE FROM album_song WHERE albumId = ?");
                try {
                    rm7VarZ0.C(1, str);
                    rm7VarZ0.u0();
                    return dj9Var;
                } finally {
                }
            case 17:
                return g(obj);
            case 18:
                return i(obj);
            case 19:
                pm7 pm7Var15 = (pm7) obj;
                pm7Var15.getClass();
                rm7VarZ0 = pm7Var15.z0("SELECT * FROM artist WHERE name LIKE '%' || ? || '%' ESCAPE '!' AND EXISTS (SELECT 1 FROM song WHERE song.addedAt IS NOT NULL AND (',' || song.artistIds || ',') LIKE '%,' || artist.id || ',%') ORDER BY name LIMIT ?");
                try {
                    rm7VarZ0.C(1, str);
                    rm7VarZ0.g(2, 200L);
                    int iD66 = d6.D(rm7VarZ0, "id");
                    int iD67 = d6.D(rm7VarZ0, "name");
                    int iD68 = d6.D(rm7VarZ0, "thumbnailUrl");
                    int iD69 = d6.D(rm7VarZ0, "isChannel");
                    int iD70 = d6.D(rm7VarZ0, "followedAt");
                    int iD71 = d6.D(rm7VarZ0, "updatedAt");
                    int iD72 = d6.D(rm7VarZ0, "podcastChannel");
                    ArrayList arrayList3 = new ArrayList();
                    while (rm7VarZ0.u0()) {
                        arrayList3.add(new bu(rm7VarZ0.X(iD66), rm7VarZ0.X(iD67), rm7VarZ0.isNull(iD68) ? null : rm7VarZ0.X(iD68), ((int) rm7VarZ0.getLong(iD69)) != 0, rm7VarZ0.isNull(iD70) ? null : Long.valueOf(rm7VarZ0.getLong(iD70)), rm7VarZ0.getLong(iD71), ((int) rm7VarZ0.getLong(iD72)) != 0));
                    }
                    return arrayList3;
                } finally {
                }
            case 20:
                return o(obj);
            case 21:
                return p(obj);
            case 22:
                return q(obj);
            case 23:
                return r(obj);
            case 24:
                pm7 pm7Var16 = (pm7) obj;
                pm7Var16.getClass();
                rm7VarZ0 = pm7Var16.z0("DELETE FROM speed_dial_pin WHERE id = ?");
                try {
                    rm7VarZ0.C(1, str);
                    rm7VarZ0.u0();
                    return dj9Var;
                } finally {
                }
            case 25:
                return s(obj);
            case 26:
                return t(obj);
            case 27:
                return u(obj);
            case 28:
                return v(obj);
            default:
                pm7 pm7Var17 = (pm7) obj;
                pm7Var17.getClass();
                rm7VarZ0 = pm7Var17.z0("SELECT * FROM playlist WHERE remoteId = ? LIMIT 1");
                try {
                    rm7VarZ0.C(1, str);
                    int iD73 = d6.D(rm7VarZ0, "id");
                    int iD74 = d6.D(rm7VarZ0, "title");
                    int iD75 = d6.D(rm7VarZ0, "author");
                    int iD76 = d6.D(rm7VarZ0, "thumbnailUrl");
                    int iD77 = d6.D(rm7VarZ0, "remoteId");
                    int iD78 = d6.D(rm7VarZ0, "editable");
                    int iD79 = d6.D(rm7VarZ0, "pinned");
                    int iD80 = d6.D(rm7VarZ0, "createdAt");
                    int iD81 = d6.D(rm7VarZ0, "updatedAt");
                    int iD82 = d6.D(rm7VarZ0, "importedFrom");
                    int iD83 = d6.D(rm7VarZ0, "remoteSongCount");
                    if (rm7VarZ0.u0()) {
                        q25Var = new fk6(rm7VarZ0.X(iD73), rm7VarZ0.X(iD74), rm7VarZ0.isNull(iD75) ? null : rm7VarZ0.X(iD75), rm7VarZ0.isNull(iD76) ? null : rm7VarZ0.X(iD76), rm7VarZ0.isNull(iD77) ? null : rm7VarZ0.X(iD77), ((int) rm7VarZ0.getLong(iD78)) != 0, ((int) rm7VarZ0.getLong(iD79)) != 0, rm7VarZ0.getLong(iD80), rm7VarZ0.getLong(iD81), rm7VarZ0.isNull(iD82) ? null : rm7VarZ0.X(iD82), rm7VarZ0.isNull(iD83) ? null : Integer.valueOf((int) rm7VarZ0.getLong(iD83)));
                    }
                    return q25Var;
                } finally {
                }
        }
    }
}
