package defpackage;

import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class ub8 implements h13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ String Y;

    public /* synthetic */ ub8(String str, byte b) {
        this.X = b;
        this.Y = str;
    }

    private final Object e(Object obj) {
        y34 y34Var = (y34) obj;
        y34Var.getClass();
        s22.b0(y34Var, "playlistId", rp8.m0(this.Y, "VL"));
        return dj9.a;
    }

    private final Object g(Object obj) {
        y34 y34Var = (y34) obj;
        y34Var.getClass();
        s22.b0(y34Var, "entityId", this.Y);
        return dj9.a;
    }

    private final Object h(Object obj) {
        y34 y34Var = (y34) obj;
        y34Var.getClass();
        y34 y34Var2 = new y34();
        s22.b0(y34Var2, "playlistId", this.Y);
        y34Var.b(y34Var2.a(), "target");
        return dj9.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.h13
    public final Object b(Object obj) throws Exception {
        rm7 rm7VarZ0;
        int i;
        int i2;
        Integer numValueOf;
        boolean zEquals;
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
                rm7VarZ0 = pm7Var.z0("SELECT * FROM song WHERE albumId = ? AND blocked = 0");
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
                            i = iD3;
                            i2 = iD2;
                            numValueOf = null;
                        } else {
                            i = iD3;
                            i2 = iD2;
                            numValueOf = Integer.valueOf((int) rm7VarZ0.getLong(iD7));
                        }
                        String strX7 = rm7VarZ0.isNull(iD8) ? null : rm7VarZ0.X(iD8);
                        boolean z = ((int) rm7VarZ0.getLong(iD9)) != 0;
                        boolean z2 = ((int) rm7VarZ0.getLong(iD10)) != 0;
                        Long lValueOf = rm7VarZ0.isNull(iD11) ? null : Long.valueOf(rm7VarZ0.getLong(iD11));
                        Long lValueOf2 = rm7VarZ0.isNull(iD12) ? null : Long.valueOf(rm7VarZ0.getLong(iD12));
                        int i5 = (int) rm7VarZ0.getLong(iD13);
                        long j = rm7VarZ0.getLong(iD14);
                        int i6 = iD15;
                        Long lValueOf3 = rm7VarZ0.isNull(i6) ? null : Long.valueOf(rm7VarZ0.getLong(i6));
                        int i7 = iD16;
                        String strX8 = rm7VarZ0.isNull(i7) ? null : rm7VarZ0.X(i7);
                        iD16 = i7;
                        int i8 = iD;
                        int i9 = iD17;
                        int i10 = iD18;
                        int i11 = iD4;
                        int i12 = iD19;
                        arrayList.add(new xb8(strX, strX2, strX3, strX4, strX5, strX6, numValueOf, strX7, z, z2, lValueOf, lValueOf2, i5, j, lValueOf3, strX8, ((int) rm7VarZ0.getLong(i9)) != 0, ((int) rm7VarZ0.getLong(i10)) != 0, ((int) rm7VarZ0.getLong(i12)) != 0));
                        iD = i8;
                        iD15 = i6;
                        iD17 = i9;
                        iD4 = i11;
                        iD18 = i10;
                        iD19 = i12;
                        iD2 = i2;
                        iD3 = i;
                    }
                    return arrayList;
                } finally {
                }
            case 1:
                y34 y34Var = (y34) obj;
                y34Var.getClass();
                s22.b0(y34Var, "videoId", str);
                Boolean bool = Boolean.TRUE;
                s22.Z(y34Var, "contentCheckOk", bool);
                s22.Z(y34Var, "racyCheckOk", bool);
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                hg8 hg8Var = new hg8((byte) 16);
                y34 y34Var2 = new y34();
                hg8Var.b(y34Var2);
                y34Var.b(new x34(linkedHashMap), "playbackContext");
                return dj9Var;
            case 2:
                String str2 = (String) obj;
                str2.getClass();
                zEquals = str2.equals(str);
                break;
            case 3:
                Map.Entry entry = (Map.Entry) obj;
                entry.getClass();
                return Boolean.valueOf((tt3.o0(entry.getKey(), str) || ((no8) entry.getValue()).a.d()) ? false : true);
            case 4:
                String str3 = (String) obj;
                str3.getClass();
                zEquals = str3.equals(str);
                break;
            case 5:
                String str4 = (String) obj;
                str4.getClass();
                return rp8.e0(str4) ? str4.length() < str.length() ? str : str4 : str.concat(str4);
            case 6:
                pm7 pm7Var2 = (pm7) obj;
                pm7Var2.getClass();
                rm7VarZ0 = pm7Var2.z0("SELECT * FROM album WHERE id = ?");
                try {
                    rm7VarZ0.C(1, str);
                    int iD20 = d6.D(rm7VarZ0, "id");
                    int iD21 = d6.D(rm7VarZ0, "title");
                    int iD22 = d6.D(rm7VarZ0, "artistNames");
                    int iD23 = d6.D(rm7VarZ0, "artistIds");
                    int iD24 = d6.D(rm7VarZ0, "year");
                    int iD25 = d6.D(rm7VarZ0, "thumbnailUrl");
                    int iD26 = d6.D(rm7VarZ0, "playlistId");
                    int iD27 = d6.D(rm7VarZ0, "songCount");
                    int iD28 = d6.D(rm7VarZ0, "savedAt");
                    int iD29 = d6.D(rm7VarZ0, "updatedAt");
                    int iD30 = d6.D(rm7VarZ0, "uploaded");
                    if (rm7VarZ0.u0()) {
                        dcVar = new dc(rm7VarZ0.X(iD20), rm7VarZ0.X(iD21), rm7VarZ0.X(iD22), rm7VarZ0.X(iD23), rm7VarZ0.isNull(iD24) ? null : Integer.valueOf((int) rm7VarZ0.getLong(iD24)), rm7VarZ0.isNull(iD25) ? null : rm7VarZ0.X(iD25), rm7VarZ0.isNull(iD26) ? null : rm7VarZ0.X(iD26), rm7VarZ0.isNull(iD27) ? null : Integer.valueOf((int) rm7VarZ0.getLong(iD27)), rm7VarZ0.isNull(iD28) ? null : Long.valueOf(rm7VarZ0.getLong(iD28)), rm7VarZ0.getLong(iD29), ((int) rm7VarZ0.getLong(iD30)) != 0);
                    }
                    return dcVar;
                } finally {
                }
            case 7:
                pm7 pm7Var3 = (pm7) obj;
                pm7Var3.getClass();
                rm7VarZ0 = pm7Var3.z0("SELECT * FROM playlist_song WHERE playlistId = ? ORDER BY position");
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
            case 8:
                pm7 pm7Var4 = (pm7) obj;
                pm7Var4.getClass();
                rm7VarZ0 = pm7Var4.z0("SELECT MAX(position) FROM playlist_song WHERE playlistId = ?");
                try {
                    rm7VarZ0.C(1, str);
                    if (rm7VarZ0.u0() && !rm7VarZ0.isNull(0)) {
                        dcVar = Integer.valueOf((int) rm7VarZ0.getLong(0));
                    }
                    return dcVar;
                } finally {
                }
            case 9:
                pm7 pm7Var5 = (pm7) obj;
                pm7Var5.getClass();
                rm7VarZ0 = pm7Var5.z0("SELECT songId FROM playlist_song WHERE playlistId = ?");
                try {
                    rm7VarZ0.C(1, str);
                    ArrayList arrayList3 = new ArrayList();
                    while (rm7VarZ0.u0()) {
                        arrayList3.add(rm7VarZ0.X(0));
                    }
                    return arrayList3;
                } finally {
                }
            case DictionaryEntry.BASE_FORM /* 10 */:
                pm7 pm7Var6 = (pm7) obj;
                pm7Var6.getClass();
                rm7VarZ0 = pm7Var6.z0("SELECT * FROM artist WHERE id = ?");
                try {
                    rm7VarZ0.C(1, str);
                    int iD36 = d6.D(rm7VarZ0, "id");
                    int iD37 = d6.D(rm7VarZ0, "name");
                    int iD38 = d6.D(rm7VarZ0, "thumbnailUrl");
                    int iD39 = d6.D(rm7VarZ0, "isChannel");
                    int iD40 = d6.D(rm7VarZ0, "followedAt");
                    int iD41 = d6.D(rm7VarZ0, "updatedAt");
                    int iD42 = d6.D(rm7VarZ0, "podcastChannel");
                    if (rm7VarZ0.u0()) {
                        dcVar = new bu(rm7VarZ0.X(iD36), rm7VarZ0.X(iD37), rm7VarZ0.isNull(iD38) ? null : rm7VarZ0.X(iD38), ((int) rm7VarZ0.getLong(iD39)) != 0, rm7VarZ0.isNull(iD40) ? null : Long.valueOf(rm7VarZ0.getLong(iD40)), rm7VarZ0.getLong(iD41), ((int) rm7VarZ0.getLong(iD42)) != 0);
                    }
                    return dcVar;
                } finally {
                }
            case DictionaryEntry.READING /* 11 */:
                v44[] v44VarArr = uw7.a;
                ((ww7) obj).a(tw7.P, str);
                return dj9Var;
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                ww7 ww7Var = (ww7) obj;
                ww7Var.getClass();
                uw7.f(ww7Var, str);
                return dj9Var;
            case 13:
                ww7 ww7Var2 = (ww7) obj;
                ww7Var2.getClass();
                uw7.f(ww7Var2, str);
                return dj9Var;
            case 14:
                ww7 ww7Var3 = (ww7) obj;
                uw7.q(ww7Var3);
                uw7.f(ww7Var3, str);
                return dj9Var;
            case 15:
                ww7 ww7Var4 = (ww7) obj;
                uw7.l(ww7Var4, 3);
                uw7.f(ww7Var4, str);
                return dj9Var;
            case 16:
                uw7.f((ww7) obj, str);
                return dj9Var;
            case 17:
                uw7.f((ww7) obj, str);
                return dj9Var;
            case 18:
                pm7 pm7Var7 = (pm7) obj;
                pm7Var7.getClass();
                rm7VarZ0 = pm7Var7.z0("SELECT * FROM song WHERE id = ?");
                try {
                    rm7VarZ0.C(1, str);
                    int iD43 = d6.D(rm7VarZ0, "id");
                    int iD44 = d6.D(rm7VarZ0, "title");
                    int iD45 = d6.D(rm7VarZ0, "artistNames");
                    int iD46 = d6.D(rm7VarZ0, "artistIds");
                    int iD47 = d6.D(rm7VarZ0, "albumId");
                    int iD48 = d6.D(rm7VarZ0, "albumTitle");
                    int iD49 = d6.D(rm7VarZ0, "durationSec");
                    int iD50 = d6.D(rm7VarZ0, "thumbnailUrl");
                    int iD51 = d6.D(rm7VarZ0, "explicit");
                    int iD52 = d6.D(rm7VarZ0, "isVideo");
                    int iD53 = d6.D(rm7VarZ0, "likedAt");
                    int iD54 = d6.D(rm7VarZ0, "addedAt");
                    int iD55 = d6.D(rm7VarZ0, "playCount");
                    int iD56 = d6.D(rm7VarZ0, "totalPlayMs");
                    int iD57 = d6.D(rm7VarZ0, "lastPlayedAt");
                    int iD58 = d6.D(rm7VarZ0, "localUri");
                    int iD59 = d6.D(rm7VarZ0, "blocked");
                    int iD60 = d6.D(rm7VarZ0, "uploaded");
                    int iD61 = d6.D(rm7VarZ0, "episode");
                    if (rm7VarZ0.u0()) {
                        dcVar = new xb8(rm7VarZ0.X(iD43), rm7VarZ0.X(iD44), rm7VarZ0.X(iD45), rm7VarZ0.X(iD46), rm7VarZ0.isNull(iD47) ? null : rm7VarZ0.X(iD47), rm7VarZ0.isNull(iD48) ? null : rm7VarZ0.X(iD48), rm7VarZ0.isNull(iD49) ? null : Integer.valueOf((int) rm7VarZ0.getLong(iD49)), rm7VarZ0.isNull(iD50) ? null : rm7VarZ0.X(iD50), ((int) rm7VarZ0.getLong(iD51)) != 0, ((int) rm7VarZ0.getLong(iD52)) != 0, rm7VarZ0.isNull(iD53) ? null : Long.valueOf(rm7VarZ0.getLong(iD53)), rm7VarZ0.isNull(iD54) ? null : Long.valueOf(rm7VarZ0.getLong(iD54)), (int) rm7VarZ0.getLong(iD55), rm7VarZ0.getLong(iD56), rm7VarZ0.isNull(iD57) ? null : Long.valueOf(rm7VarZ0.getLong(iD57)), rm7VarZ0.isNull(iD58) ? null : rm7VarZ0.X(iD58), ((int) rm7VarZ0.getLong(iD59)) != 0, ((int) rm7VarZ0.getLong(iD60)) != 0, ((int) rm7VarZ0.getLong(iD61)) != 0);
                    }
                    return dcVar;
                } finally {
                }
            case 19:
                pm7 pm7Var8 = (pm7) obj;
                pm7Var8.getClass();
                rm7VarZ0 = pm7Var8.z0("SELECT * FROM song WHERE title LIKE '%' || ? || '%' OR artistNames LIKE '%' || ? || '%' ORDER BY totalPlayMs DESC, (likedAt IS NULL), title LIMIT ?");
                try {
                    rm7VarZ0.C(1, str);
                    rm7VarZ0.C(2, str);
                    rm7VarZ0.g(3, 100L);
                    int iD62 = d6.D(rm7VarZ0, "id");
                    int iD63 = d6.D(rm7VarZ0, "title");
                    int iD64 = d6.D(rm7VarZ0, "artistNames");
                    int iD65 = d6.D(rm7VarZ0, "artistIds");
                    int iD66 = d6.D(rm7VarZ0, "albumId");
                    int iD67 = d6.D(rm7VarZ0, "albumTitle");
                    int iD68 = d6.D(rm7VarZ0, "durationSec");
                    int iD69 = d6.D(rm7VarZ0, "thumbnailUrl");
                    int iD70 = d6.D(rm7VarZ0, "explicit");
                    int iD71 = d6.D(rm7VarZ0, "isVideo");
                    int iD72 = d6.D(rm7VarZ0, "likedAt");
                    int iD73 = d6.D(rm7VarZ0, "addedAt");
                    int iD74 = d6.D(rm7VarZ0, "playCount");
                    int iD75 = d6.D(rm7VarZ0, "totalPlayMs");
                    int iD76 = d6.D(rm7VarZ0, "lastPlayedAt");
                    int iD77 = d6.D(rm7VarZ0, "localUri");
                    int iD78 = d6.D(rm7VarZ0, "blocked");
                    int iD79 = d6.D(rm7VarZ0, "uploaded");
                    int iD80 = d6.D(rm7VarZ0, "episode");
                    ArrayList arrayList4 = new ArrayList();
                    while (rm7VarZ0.u0()) {
                        String strX9 = rm7VarZ0.X(iD62);
                        String strX10 = rm7VarZ0.X(iD63);
                        String strX11 = rm7VarZ0.X(iD64);
                        String strX12 = rm7VarZ0.X(iD65);
                        String strX13 = rm7VarZ0.isNull(iD66) ? null : rm7VarZ0.X(iD66);
                        String strX14 = rm7VarZ0.isNull(iD67) ? null : rm7VarZ0.X(iD67);
                        if (rm7VarZ0.isNull(iD68)) {
                            i3 = iD62;
                            i4 = iD63;
                            numValueOf2 = null;
                        } else {
                            i3 = iD62;
                            i4 = iD63;
                            numValueOf2 = Integer.valueOf((int) rm7VarZ0.getLong(iD68));
                        }
                        String strX15 = rm7VarZ0.isNull(iD69) ? null : rm7VarZ0.X(iD69);
                        boolean z3 = ((int) rm7VarZ0.getLong(iD70)) != 0;
                        boolean z4 = ((int) rm7VarZ0.getLong(iD71)) != 0;
                        Long lValueOf4 = rm7VarZ0.isNull(iD72) ? null : Long.valueOf(rm7VarZ0.getLong(iD72));
                        Long lValueOf5 = rm7VarZ0.isNull(iD73) ? null : Long.valueOf(rm7VarZ0.getLong(iD73));
                        int i13 = (int) rm7VarZ0.getLong(iD74);
                        long j2 = rm7VarZ0.getLong(iD75);
                        int i14 = iD76;
                        Long lValueOf6 = rm7VarZ0.isNull(i14) ? null : Long.valueOf(rm7VarZ0.getLong(i14));
                        int i15 = iD77;
                        String strX16 = rm7VarZ0.isNull(i15) ? null : rm7VarZ0.X(i15);
                        iD77 = i15;
                        int i16 = iD64;
                        int i17 = iD78;
                        int i18 = iD79;
                        int i19 = iD65;
                        int i20 = iD80;
                        arrayList4.add(new xb8(strX9, strX10, strX11, strX12, strX13, strX14, numValueOf2, strX15, z3, z4, lValueOf4, lValueOf5, i13, j2, lValueOf6, strX16, ((int) rm7VarZ0.getLong(i17)) != 0, ((int) rm7VarZ0.getLong(i18)) != 0, ((int) rm7VarZ0.getLong(i20)) != 0));
                        iD64 = i16;
                        iD76 = i14;
                        iD78 = i17;
                        iD65 = i19;
                        iD79 = i18;
                        iD80 = i20;
                        iD62 = i3;
                        iD63 = i4;
                    }
                    return arrayList4;
                } finally {
                }
            case 20:
                pm7 pm7Var9 = (pm7) obj;
                pm7Var9.getClass();
                rm7VarZ0 = pm7Var9.z0("DELETE FROM album WHERE id = ?");
                try {
                    rm7VarZ0.C(1, str);
                    rm7VarZ0.u0();
                    return dj9Var;
                } finally {
                }
            case 21:
                pm7 pm7Var10 = (pm7) obj;
                pm7Var10.getClass();
                rm7VarZ0 = pm7Var10.z0("UPDATE song SET totalPlayMs = 0, playCount = 0 WHERE id = ?");
                try {
                    rm7VarZ0.C(1, str);
                    rm7VarZ0.u0();
                    return dj9Var;
                } finally {
                }
            case 22:
                y34 y34Var3 = (y34) obj;
                y34Var3.getClass();
                s22.b0(y34Var3, "continuation", str);
                return dj9Var;
            case 23:
                y34 y34Var4 = (y34) obj;
                y34Var4.getClass();
                s22.b0(y34Var4, "browseId", "VL".concat(str));
                return dj9Var;
            case 24:
                y34 y34Var5 = (y34) obj;
                y34Var5.getClass();
                s22.b0(y34Var5, "videoId", str);
                Boolean bool2 = Boolean.TRUE;
                s22.Z(y34Var5, "contentCheckOk", bool2);
                s22.Z(y34Var5, "racyCheckOk", bool2);
                return dj9Var;
            case 25:
                y34 y34Var6 = (y34) obj;
                y34Var6.getClass();
                s22.b0(y34Var6, "url", str);
                return dj9Var;
            case 26:
                return e(obj);
            case 27:
                return g(obj);
            case 28:
                return h(obj);
            default:
                y34 y34Var7 = (y34) obj;
                y34Var7.getClass();
                s22.b0(y34Var7, "input", str);
                return dj9Var;
        }
        return Boolean.valueOf(!zEquals);
    }
}
