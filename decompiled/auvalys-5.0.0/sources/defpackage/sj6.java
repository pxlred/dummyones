package defpackage;

import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class sj6 implements h13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ String Y;

    public /* synthetic */ sj6(String str, byte b) {
        this.X = b;
        this.Y = str;
    }

    private final Object e(Object obj) {
        fp6 fp6Var = (fp6) obj;
        List list = fp6Var.j;
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : list) {
            if (!tt3.o0(((dm8) obj2).c, this.Y)) {
                arrayList.add(obj2);
            }
        }
        return fp6.a(fp6Var, null, null, null, null, null, null, 0.0f, null, null, arrayList, null, null, 0, null, null, 32255);
    }

    private final Object g(Object obj) {
        ww7 ww7Var = (ww7) obj;
        ww7Var.getClass();
        uw7.f(ww7Var, this.Y);
        return dj9.a;
    }

    private final Object h(Object obj) {
        ww7 ww7Var = (ww7) obj;
        ww7Var.getClass();
        uw7.f(ww7Var, this.Y);
        return dj9.a;
    }

    private final Object i(Object obj) {
        ww7 ww7Var = (ww7) obj;
        ww7Var.getClass();
        uw7.f(ww7Var, this.Y);
        return dj9.a;
    }

    private final Object o(Object obj) {
        ww7 ww7Var = (ww7) obj;
        ww7Var.getClass();
        uw7.f(ww7Var, this.Y);
        return dj9.a;
    }

    private final Object p(Object obj) {
        ww7 ww7Var = (ww7) obj;
        ww7Var.getClass();
        uw7.o(ww7Var, this.Y);
        return dj9.a;
    }

    private final Object q(Object obj) {
        oc9 oc9Var = (oc9) obj;
        oc9Var.getClass();
        String str = oc9Var.a;
        return Boolean.valueOf((oc9Var.k || tt3.o0(str, this.Y) || xk1.c(str)) ? false : true);
    }

    private final Object r(Object obj) throws Exception {
        String str = this.Y;
        pm7 pm7Var = (pm7) obj;
        pm7Var.getClass();
        rm7 rm7VarZ0 = pm7Var.z0("DELETE FROM search_query WHERE `query` = ?");
        try {
            rm7VarZ0.C(1, str);
            rm7VarZ0.u0();
            rm7VarZ0.close();
            return dj9.a;
        } catch (Throwable th) {
            rm7VarZ0.close();
            throw th;
        }
    }

    private final Object s(Object obj) {
        uw7.f((ww7) obj, this.Y);
        return dj9.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r21v0, types: [xb8] */
    private final Object t(Object obj) throws Exception {
        String str = this.Y;
        pm7 pm7Var = (pm7) obj;
        pm7Var.getClass();
        rm7 rm7VarZ0 = pm7Var.z0("SELECT * FROM song WHERE id = ?");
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
            if (rm7VarZ0.u0()) {
                xb8Var = new xb8(rm7VarZ0.X(iD), rm7VarZ0.X(iD2), rm7VarZ0.X(iD3), rm7VarZ0.X(iD4), rm7VarZ0.isNull(iD5) ? null : rm7VarZ0.X(iD5), rm7VarZ0.isNull(iD6) ? null : rm7VarZ0.X(iD6), rm7VarZ0.isNull(iD7) ? null : Integer.valueOf((int) rm7VarZ0.getLong(iD7)), rm7VarZ0.isNull(iD8) ? null : rm7VarZ0.X(iD8), ((int) rm7VarZ0.getLong(iD9)) != 0, ((int) rm7VarZ0.getLong(iD10)) != 0, rm7VarZ0.isNull(iD11) ? null : Long.valueOf(rm7VarZ0.getLong(iD11)), rm7VarZ0.isNull(iD12) ? null : Long.valueOf(rm7VarZ0.getLong(iD12)), (int) rm7VarZ0.getLong(iD13), rm7VarZ0.getLong(iD14), rm7VarZ0.isNull(iD15) ? null : Long.valueOf(rm7VarZ0.getLong(iD15)), rm7VarZ0.isNull(iD16) ? null : rm7VarZ0.X(iD16), ((int) rm7VarZ0.getLong(iD17)) != 0, ((int) rm7VarZ0.getLong(iD18)) != 0, ((int) rm7VarZ0.getLong(iD19)) != 0);
            }
            return xb8Var;
        } finally {
            rm7VarZ0.close();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r21v0, types: [xb8] */
    private final Object u(Object obj) throws Exception {
        String str = this.Y;
        pm7 pm7Var = (pm7) obj;
        pm7Var.getClass();
        rm7 rm7VarZ0 = pm7Var.z0("SELECT * FROM song WHERE id = ?");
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
            if (rm7VarZ0.u0()) {
                xb8Var = new xb8(rm7VarZ0.X(iD), rm7VarZ0.X(iD2), rm7VarZ0.X(iD3), rm7VarZ0.X(iD4), rm7VarZ0.isNull(iD5) ? null : rm7VarZ0.X(iD5), rm7VarZ0.isNull(iD6) ? null : rm7VarZ0.X(iD6), rm7VarZ0.isNull(iD7) ? null : Integer.valueOf((int) rm7VarZ0.getLong(iD7)), rm7VarZ0.isNull(iD8) ? null : rm7VarZ0.X(iD8), ((int) rm7VarZ0.getLong(iD9)) != 0, ((int) rm7VarZ0.getLong(iD10)) != 0, rm7VarZ0.isNull(iD11) ? null : Long.valueOf(rm7VarZ0.getLong(iD11)), rm7VarZ0.isNull(iD12) ? null : Long.valueOf(rm7VarZ0.getLong(iD12)), (int) rm7VarZ0.getLong(iD13), rm7VarZ0.getLong(iD14), rm7VarZ0.isNull(iD15) ? null : Long.valueOf(rm7VarZ0.getLong(iD15)), rm7VarZ0.isNull(iD16) ? null : rm7VarZ0.X(iD16), ((int) rm7VarZ0.getLong(iD17)) != 0, ((int) rm7VarZ0.getLong(iD18)) != 0, ((int) rm7VarZ0.getLong(iD19)) != 0);
            }
            return xb8Var;
        } finally {
            rm7VarZ0.close();
        }
    }

    private final Object v(Object obj) throws Exception {
        int i;
        int i2;
        Integer numValueOf;
        String str = this.Y;
        pm7 pm7Var = (pm7) obj;
        pm7Var.getClass();
        rm7 rm7VarZ0 = pm7Var.z0("SELECT * FROM song WHERE albumId = ?");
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

    private final Object w(Object obj) throws Exception {
        int i;
        int i2;
        Integer numValueOf;
        String str = this.Y;
        pm7 pm7Var = (pm7) obj;
        pm7Var.getClass();
        rm7 rm7VarZ0 = pm7Var.z0("SELECT * FROM song WHERE (',' || artistIds || ',') LIKE ('%,' || ? || ',%')");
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
    @Override // defpackage.h13
    public final Object b(Object obj) throws Exception {
        rm7 rm7VarZ0;
        int i;
        int i2;
        Integer numValueOf;
        int i3;
        int i4;
        Integer numValueOf2;
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        String str = this.Y;
        switch (b) {
            case 0:
                pm7 pm7Var = (pm7) obj;
                pm7Var.getClass();
                rm7VarZ0 = pm7Var.z0("DELETE FROM playlist_song WHERE playlistId = ?");
                try {
                    rm7VarZ0.C(1, str);
                    rm7VarZ0.u0();
                    return dj9Var;
                } finally {
                }
            case 1:
                pm7 pm7Var2 = (pm7) obj;
                pm7Var2.getClass();
                rm7VarZ0 = pm7Var2.z0("SELECT * FROM playlist WHERE id = ?");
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
                    return rm7VarZ0.u0() ? new fk6(rm7VarZ0.X(iD), rm7VarZ0.X(iD2), rm7VarZ0.isNull(iD3) ? null : rm7VarZ0.X(iD3), rm7VarZ0.isNull(iD4) ? null : rm7VarZ0.X(iD4), rm7VarZ0.isNull(iD5) ? null : rm7VarZ0.X(iD5), ((int) rm7VarZ0.getLong(iD6)) != 0, ((int) rm7VarZ0.getLong(iD7)) != 0, rm7VarZ0.getLong(iD8), rm7VarZ0.getLong(iD9), rm7VarZ0.isNull(iD10) ? null : rm7VarZ0.X(iD10), rm7VarZ0.isNull(iD11) ? null : Integer.valueOf((int) rm7VarZ0.getLong(iD11))) : null;
                } finally {
                }
            case 2:
                pm7 pm7Var3 = (pm7) obj;
                pm7Var3.getClass();
                rm7VarZ0 = pm7Var3.z0("DELETE FROM playlist WHERE id = ?");
                try {
                    rm7VarZ0.C(1, str);
                    rm7VarZ0.u0();
                    return dj9Var;
                } finally {
                }
            case 3:
                pm7 pm7Var4 = (pm7) obj;
                pm7Var4.getClass();
                rm7VarZ0 = pm7Var4.z0("SELECT song.* FROM playlist_song JOIN song ON song.id = playlist_song.songId WHERE playlist_song.playlistId = ? ORDER BY playlist_song.position");
                try {
                    rm7VarZ0.C(1, str);
                    int iD12 = d6.D(rm7VarZ0, "id");
                    int iD13 = d6.D(rm7VarZ0, "title");
                    int iD14 = d6.D(rm7VarZ0, "artistNames");
                    int iD15 = d6.D(rm7VarZ0, "artistIds");
                    int iD16 = d6.D(rm7VarZ0, "albumId");
                    int iD17 = d6.D(rm7VarZ0, "albumTitle");
                    int iD18 = d6.D(rm7VarZ0, "durationSec");
                    int iD19 = d6.D(rm7VarZ0, "thumbnailUrl");
                    int iD20 = d6.D(rm7VarZ0, "explicit");
                    int iD21 = d6.D(rm7VarZ0, "isVideo");
                    int iD22 = d6.D(rm7VarZ0, "likedAt");
                    int iD23 = d6.D(rm7VarZ0, "addedAt");
                    int iD24 = d6.D(rm7VarZ0, "playCount");
                    int iD25 = d6.D(rm7VarZ0, "totalPlayMs");
                    int iD26 = d6.D(rm7VarZ0, "lastPlayedAt");
                    int iD27 = d6.D(rm7VarZ0, "localUri");
                    int iD28 = d6.D(rm7VarZ0, "blocked");
                    int iD29 = d6.D(rm7VarZ0, "uploaded");
                    int iD30 = d6.D(rm7VarZ0, "episode");
                    ArrayList arrayList = new ArrayList();
                    while (rm7VarZ0.u0()) {
                        String strX = rm7VarZ0.X(iD12);
                        String strX2 = rm7VarZ0.X(iD13);
                        String strX3 = rm7VarZ0.X(iD14);
                        String strX4 = rm7VarZ0.X(iD15);
                        String strX5 = rm7VarZ0.isNull(iD16) ? null : rm7VarZ0.X(iD16);
                        String strX6 = rm7VarZ0.isNull(iD17) ? null : rm7VarZ0.X(iD17);
                        if (rm7VarZ0.isNull(iD18)) {
                            i = iD17;
                            i2 = iD16;
                            numValueOf = null;
                        } else {
                            i = iD17;
                            i2 = iD16;
                            numValueOf = Integer.valueOf((int) rm7VarZ0.getLong(iD18));
                        }
                        String strX7 = rm7VarZ0.isNull(iD19) ? null : rm7VarZ0.X(iD19);
                        boolean z = ((int) rm7VarZ0.getLong(iD20)) != 0;
                        boolean z2 = ((int) rm7VarZ0.getLong(iD21)) != 0;
                        Long lValueOf = rm7VarZ0.isNull(iD22) ? null : Long.valueOf(rm7VarZ0.getLong(iD22));
                        Long lValueOf2 = rm7VarZ0.isNull(iD23) ? null : Long.valueOf(rm7VarZ0.getLong(iD23));
                        int i5 = (int) rm7VarZ0.getLong(iD24);
                        long j = rm7VarZ0.getLong(iD25);
                        int i6 = iD26;
                        Long lValueOf3 = rm7VarZ0.isNull(i6) ? null : Long.valueOf(rm7VarZ0.getLong(i6));
                        int i7 = iD21;
                        int i8 = iD27;
                        String strX8 = rm7VarZ0.isNull(i8) ? null : rm7VarZ0.X(i8);
                        iD27 = i8;
                        int i9 = iD20;
                        int i10 = iD28;
                        int i11 = iD18;
                        int i12 = iD29;
                        iD29 = i12;
                        int i13 = iD30;
                        arrayList.add(new xb8(strX, strX2, strX3, strX4, strX5, strX6, numValueOf, strX7, z, z2, lValueOf, lValueOf2, i5, j, lValueOf3, strX8, ((int) rm7VarZ0.getLong(i10)) != 0, ((int) rm7VarZ0.getLong(i12)) != 0, ((int) rm7VarZ0.getLong(i13)) != 0));
                        iD21 = i7;
                        iD30 = i13;
                        iD26 = i6;
                        iD18 = i11;
                        iD16 = i2;
                        iD20 = i9;
                        iD28 = i10;
                        iD17 = i;
                    }
                    return arrayList;
                } finally {
                }
            case 4:
                pm7 pm7Var5 = (pm7) obj;
                pm7Var5.getClass();
                rm7VarZ0 = pm7Var5.z0("SELECT * FROM playlist_song WHERE playlistId = ? ORDER BY position");
                try {
                    rm7VarZ0.C(1, str);
                    int iD31 = d6.D(rm7VarZ0, "playlistId");
                    int iD32 = d6.D(rm7VarZ0, "position");
                    int iD33 = d6.D(rm7VarZ0, "songId");
                    int iD34 = d6.D(rm7VarZ0, "setVideoId");
                    int iD35 = d6.D(rm7VarZ0, "addedAt");
                    ArrayList arrayList2 = new ArrayList();
                    while (rm7VarZ0.u0()) {
                        arrayList2.add(new jm6((int) rm7VarZ0.getLong(iD32), rm7VarZ0.getLong(iD35), rm7VarZ0.X(iD31), rm7VarZ0.X(iD33), rm7VarZ0.isNull(iD34) ? null : rm7VarZ0.X(iD34)));
                    }
                    return arrayList2;
                } finally {
                }
            case 5:
                Map map = (Map) obj;
                map.getClass();
                LinkedHashMap linkedHashMap = new LinkedHashMap(map);
                linkedHashMap.remove(str);
                int size = linkedHashMap.size();
                if (size == 0) {
                    return he2.X;
                }
                if (size != 1) {
                    return linkedHashMap;
                }
                Map.Entry entry = (Map.Entry) linkedHashMap.entrySet().iterator().next();
                Map mapSingletonMap = Collections.singletonMap(entry.getKey(), entry.getValue());
                mapSingletonMap.getClass();
                return mapSingletonMap;
            case 6:
                pm7 pm7Var6 = (pm7) obj;
                pm7Var6.getClass();
                rm7VarZ0 = pm7Var6.z0("SELECT * FROM podcast WHERE id = ?");
                try {
                    rm7VarZ0.C(1, str);
                    int iD36 = d6.D(rm7VarZ0, "id");
                    int iD37 = d6.D(rm7VarZ0, "title");
                    int iD38 = d6.D(rm7VarZ0, "author");
                    int iD39 = d6.D(rm7VarZ0, "thumbnailUrl");
                    int iD40 = d6.D(rm7VarZ0, "channelId");
                    int iD41 = d6.D(rm7VarZ0, "savedAt");
                    int iD42 = d6.D(rm7VarZ0, "updatedAt");
                    int iD43 = d6.D(rm7VarZ0, "episodeCount");
                    return rm7VarZ0.u0() ? new wm6(rm7VarZ0.X(iD36), rm7VarZ0.X(iD37), rm7VarZ0.isNull(iD38) ? null : rm7VarZ0.X(iD38), rm7VarZ0.isNull(iD39) ? null : rm7VarZ0.X(iD39), rm7VarZ0.isNull(iD40) ? null : rm7VarZ0.X(iD40), rm7VarZ0.isNull(iD41) ? null : Long.valueOf(rm7VarZ0.getLong(iD41)), rm7VarZ0.getLong(iD42), rm7VarZ0.isNull(iD43) ? null : Integer.valueOf((int) rm7VarZ0.getLong(iD43))) : null;
                } finally {
                }
            case 7:
                pm7 pm7Var7 = (pm7) obj;
                pm7Var7.getClass();
                rm7VarZ0 = pm7Var7.z0("UPDATE podcast SET savedAt = ? WHERE id = ?");
                try {
                    rm7VarZ0.h(1);
                    rm7VarZ0.C(2, str);
                    rm7VarZ0.u0();
                    return dj9Var;
                } finally {
                }
            case 8:
                pm7 pm7Var8 = (pm7) obj;
                pm7Var8.getClass();
                rm7VarZ0 = pm7Var8.z0("SELECT * FROM podcast WHERE id = ?");
                try {
                    rm7VarZ0.C(1, str);
                    int iD44 = d6.D(rm7VarZ0, "id");
                    int iD45 = d6.D(rm7VarZ0, "title");
                    int iD46 = d6.D(rm7VarZ0, "author");
                    int iD47 = d6.D(rm7VarZ0, "thumbnailUrl");
                    int iD48 = d6.D(rm7VarZ0, "channelId");
                    int iD49 = d6.D(rm7VarZ0, "savedAt");
                    int iD50 = d6.D(rm7VarZ0, "updatedAt");
                    int iD51 = d6.D(rm7VarZ0, "episodeCount");
                    return rm7VarZ0.u0() ? new wm6(rm7VarZ0.X(iD44), rm7VarZ0.X(iD45), rm7VarZ0.isNull(iD46) ? null : rm7VarZ0.X(iD46), rm7VarZ0.isNull(iD47) ? null : rm7VarZ0.X(iD47), rm7VarZ0.isNull(iD48) ? null : rm7VarZ0.X(iD48), rm7VarZ0.isNull(iD49) ? null : Long.valueOf(rm7VarZ0.getLong(iD49)), rm7VarZ0.getLong(iD50), rm7VarZ0.isNull(iD51) ? null : Integer.valueOf((int) rm7VarZ0.getLong(iD51))) : null;
                } finally {
                }
            case 9:
                pm7 pm7Var9 = (pm7) obj;
                pm7Var9.getClass();
                rm7VarZ0 = pm7Var9.z0("SELECT * FROM podcast WHERE id = ?");
                try {
                    rm7VarZ0.C(1, str);
                    int iD52 = d6.D(rm7VarZ0, "id");
                    int iD53 = d6.D(rm7VarZ0, "title");
                    int iD54 = d6.D(rm7VarZ0, "author");
                    int iD55 = d6.D(rm7VarZ0, "thumbnailUrl");
                    int iD56 = d6.D(rm7VarZ0, "channelId");
                    int iD57 = d6.D(rm7VarZ0, "savedAt");
                    int iD58 = d6.D(rm7VarZ0, "updatedAt");
                    int iD59 = d6.D(rm7VarZ0, "episodeCount");
                    return rm7VarZ0.u0() ? new wm6(rm7VarZ0.X(iD52), rm7VarZ0.X(iD53), rm7VarZ0.isNull(iD54) ? null : rm7VarZ0.X(iD54), rm7VarZ0.isNull(iD55) ? null : rm7VarZ0.X(iD55), rm7VarZ0.isNull(iD56) ? null : rm7VarZ0.X(iD56), rm7VarZ0.isNull(iD57) ? null : Long.valueOf(rm7VarZ0.getLong(iD57)), rm7VarZ0.getLong(iD58), rm7VarZ0.isNull(iD59) ? null : Integer.valueOf((int) rm7VarZ0.getLong(iD59))) : null;
                } finally {
                }
            case DictionaryEntry.BASE_FORM /* 10 */:
                pm7 pm7Var10 = (pm7) obj;
                pm7Var10.getClass();
                rm7VarZ0 = pm7Var10.z0("SELECT COUNT(*) FROM song_remote WHERE songId = ? AND episode = 1");
                try {
                    rm7VarZ0.C(1, str);
                    int i14 = rm7VarZ0.u0() ? (int) rm7VarZ0.getLong(0) : 0;
                    rm7VarZ0.close();
                    return Integer.valueOf(i14);
                } finally {
                }
            case DictionaryEntry.READING /* 11 */:
                pm7 pm7Var11 = (pm7) obj;
                pm7Var11.getClass();
                rm7VarZ0 = pm7Var11.z0("SELECT positionMs FROM song_remote WHERE songId = ?");
                try {
                    rm7VarZ0.C(1, str);
                    if (rm7VarZ0.u0() && !rm7VarZ0.isNull(0)) {
                        objValueOf = Long.valueOf(rm7VarZ0.getLong(0));
                    }
                    return objValueOf;
                } finally {
                }
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                pm7 pm7Var12 = (pm7) obj;
                pm7Var12.getClass();
                rm7VarZ0 = pm7Var12.z0("SELECT albumId FROM song WHERE id = ?");
                try {
                    rm7VarZ0.C(1, str);
                    if (rm7VarZ0.u0() && !rm7VarZ0.isNull(0)) {
                        objValueOf = rm7VarZ0.X(0);
                    }
                    return objValueOf;
                } finally {
                }
            case 13:
                w69 w69Var = (w69) obj;
                w69Var.getClass();
                return w69.a(w69Var, null, this.Y, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 253);
            case 14:
                fp6 fp6Var = (fp6) obj;
                fp6Var.getClass();
                List list = fp6Var.j;
                ArrayList arrayList3 = new ArrayList();
                for (Object obj2 : list) {
                    if (!tt3.o0(((dm8) obj2).a, str)) {
                        arrayList3.add(obj2);
                    }
                }
                return fp6.a(fp6Var, null, null, null, null, null, null, 0.0f, null, null, arrayList3, null, null, 0, null, null, 32255);
            case 15:
                fp6 fp6Var2 = (fp6) obj;
                fp6Var2.getClass();
                List list2 = fp6Var2.k;
                ArrayList arrayList4 = new ArrayList();
                for (Object obj3 : list2) {
                    if (!tt3.o0(((w69) obj3).a, str)) {
                        arrayList4.add(obj3);
                    }
                }
                return fp6.a(fp6Var2, null, null, null, null, null, null, 0.0f, null, null, null, arrayList4, null, 0, null, null, 31743);
            case 16:
                return e(obj);
            case 17:
                return g(obj);
            case 18:
                return h(obj);
            case 19:
                return i(obj);
            case 20:
                return o(obj);
            case 21:
                return p(obj);
            case 22:
                return q(obj);
            case 23:
                return r(obj);
            case 24:
                return s(obj);
            case 25:
                return t(obj);
            case 26:
                return u(obj);
            case 27:
                return v(obj);
            case 28:
                return w(obj);
            default:
                pm7 pm7Var13 = (pm7) obj;
                pm7Var13.getClass();
                rm7VarZ0 = pm7Var13.z0("SELECT * FROM song WHERE (',' || artistIds || ',') LIKE ('%,' || ? || ',%') AND blocked = 0");
                try {
                    rm7VarZ0.C(1, str);
                    int iD60 = d6.D(rm7VarZ0, "id");
                    int iD61 = d6.D(rm7VarZ0, "title");
                    int iD62 = d6.D(rm7VarZ0, "artistNames");
                    int iD63 = d6.D(rm7VarZ0, "artistIds");
                    int iD64 = d6.D(rm7VarZ0, "albumId");
                    int iD65 = d6.D(rm7VarZ0, "albumTitle");
                    int iD66 = d6.D(rm7VarZ0, "durationSec");
                    int iD67 = d6.D(rm7VarZ0, "thumbnailUrl");
                    int iD68 = d6.D(rm7VarZ0, "explicit");
                    int iD69 = d6.D(rm7VarZ0, "isVideo");
                    int iD70 = d6.D(rm7VarZ0, "likedAt");
                    int iD71 = d6.D(rm7VarZ0, "addedAt");
                    int iD72 = d6.D(rm7VarZ0, "playCount");
                    int iD73 = d6.D(rm7VarZ0, "totalPlayMs");
                    int iD74 = d6.D(rm7VarZ0, "lastPlayedAt");
                    int iD75 = d6.D(rm7VarZ0, "localUri");
                    int iD76 = d6.D(rm7VarZ0, "blocked");
                    int iD77 = d6.D(rm7VarZ0, "uploaded");
                    int iD78 = d6.D(rm7VarZ0, "episode");
                    ArrayList arrayList5 = new ArrayList();
                    while (rm7VarZ0.u0()) {
                        String strX9 = rm7VarZ0.X(iD60);
                        String strX10 = rm7VarZ0.X(iD61);
                        String strX11 = rm7VarZ0.X(iD62);
                        String strX12 = rm7VarZ0.X(iD63);
                        String strX13 = rm7VarZ0.isNull(iD64) ? null : rm7VarZ0.X(iD64);
                        String strX14 = rm7VarZ0.isNull(iD65) ? null : rm7VarZ0.X(iD65);
                        if (rm7VarZ0.isNull(iD66)) {
                            i3 = iD65;
                            i4 = iD64;
                            numValueOf2 = null;
                        } else {
                            i3 = iD65;
                            i4 = iD64;
                            numValueOf2 = Integer.valueOf((int) rm7VarZ0.getLong(iD66));
                        }
                        String strX15 = rm7VarZ0.isNull(iD67) ? null : rm7VarZ0.X(iD67);
                        boolean z3 = ((int) rm7VarZ0.getLong(iD68)) != 0;
                        boolean z4 = ((int) rm7VarZ0.getLong(iD69)) != 0;
                        Long lValueOf4 = rm7VarZ0.isNull(iD70) ? null : Long.valueOf(rm7VarZ0.getLong(iD70));
                        Long lValueOf5 = rm7VarZ0.isNull(iD71) ? null : Long.valueOf(rm7VarZ0.getLong(iD71));
                        int i15 = (int) rm7VarZ0.getLong(iD72);
                        long j2 = rm7VarZ0.getLong(iD73);
                        int i16 = iD74;
                        Long lValueOf6 = rm7VarZ0.isNull(i16) ? null : Long.valueOf(rm7VarZ0.getLong(i16));
                        int i17 = iD60;
                        int i18 = iD75;
                        String strX16 = rm7VarZ0.isNull(i18) ? null : rm7VarZ0.X(i18);
                        iD75 = i18;
                        int i19 = iD69;
                        int i20 = iD76;
                        int i21 = iD68;
                        int i22 = iD77;
                        int i23 = iD66;
                        int i24 = iD78;
                        arrayList5.add(new xb8(strX9, strX10, strX11, strX12, strX13, strX14, numValueOf2, strX15, z3, z4, lValueOf4, lValueOf5, i15, j2, lValueOf6, strX16, ((int) rm7VarZ0.getLong(i20)) != 0, ((int) rm7VarZ0.getLong(i22)) != 0, ((int) rm7VarZ0.getLong(i24)) != 0));
                        iD78 = i24;
                        iD68 = i21;
                        iD66 = i23;
                        iD65 = i3;
                        iD76 = i20;
                        iD77 = i22;
                        iD69 = i19;
                        iD60 = i17;
                        iD74 = i16;
                        iD64 = i4;
                    }
                    return arrayList5;
                } finally {
                }
        }
    }
}
