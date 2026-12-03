package defpackage;

import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class k52 implements h13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ String Y;

    public /* synthetic */ k52(String str, byte b) {
        this.X = b;
        this.Y = str;
    }

    /* JADX WARN: Removed duplicated region for block: B:134:0x03fb  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x01f6  */
    @Override // defpackage.h13
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Exception {
        rm7 rm7VarZ0;
        boolean z;
        boolean z2;
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        String str = this.Y;
        switch (b) {
            case 0:
                pm7 pm7Var = (pm7) obj;
                pm7Var.getClass();
                rm7VarZ0 = pm7Var.z0("SELECT * FROM download WHERE songId = ?");
                try {
                    rm7VarZ0.C(1, str);
                    int iD = d6.D(rm7VarZ0, "songId");
                    int iD2 = d6.D(rm7VarZ0, "state");
                    int iD3 = d6.D(rm7VarZ0, "bytes");
                    int iD4 = d6.D(rm7VarZ0, "totalBytes");
                    int iD5 = d6.D(rm7VarZ0, "itag");
                    int iD6 = d6.D(rm7VarZ0, "createdAt");
                    int iD7 = d6.D(rm7VarZ0, "error");
                    int iD8 = d6.D(rm7VarZ0, "doneAt");
                    int iD9 = d6.D(rm7VarZ0, "filePath");
                    int iD10 = d6.D(rm7VarZ0, "mimeType");
                    return rm7VarZ0.u0() ? new m62(rm7VarZ0.X(iD), rm7VarZ0.X(iD2), rm7VarZ0.getLong(iD3), rm7VarZ0.getLong(iD4), rm7VarZ0.isNull(iD5) ? null : Integer.valueOf((int) rm7VarZ0.getLong(iD5)), rm7VarZ0.getLong(iD6), rm7VarZ0.isNull(iD7) ? null : rm7VarZ0.X(iD7), rm7VarZ0.isNull(iD8) ? null : Long.valueOf(rm7VarZ0.getLong(iD8)), rm7VarZ0.isNull(iD9) ? null : rm7VarZ0.X(iD9), rm7VarZ0.isNull(iD10) ? null : rm7VarZ0.X(iD10)) : null;
                } finally {
                }
            case 1:
                pm7 pm7Var2 = (pm7) obj;
                pm7Var2.getClass();
                rm7VarZ0 = pm7Var2.z0("SELECT * FROM download WHERE songId = ?");
                try {
                    rm7VarZ0.C(1, str);
                    int iD11 = d6.D(rm7VarZ0, "songId");
                    int iD12 = d6.D(rm7VarZ0, "state");
                    int iD13 = d6.D(rm7VarZ0, "bytes");
                    int iD14 = d6.D(rm7VarZ0, "totalBytes");
                    int iD15 = d6.D(rm7VarZ0, "itag");
                    int iD16 = d6.D(rm7VarZ0, "createdAt");
                    int iD17 = d6.D(rm7VarZ0, "error");
                    int iD18 = d6.D(rm7VarZ0, "doneAt");
                    int iD19 = d6.D(rm7VarZ0, "filePath");
                    int iD20 = d6.D(rm7VarZ0, "mimeType");
                    return rm7VarZ0.u0() ? new m62(rm7VarZ0.X(iD11), rm7VarZ0.X(iD12), rm7VarZ0.getLong(iD13), rm7VarZ0.getLong(iD14), rm7VarZ0.isNull(iD15) ? null : Integer.valueOf((int) rm7VarZ0.getLong(iD15)), rm7VarZ0.getLong(iD16), rm7VarZ0.isNull(iD17) ? null : rm7VarZ0.X(iD17), rm7VarZ0.isNull(iD18) ? null : Long.valueOf(rm7VarZ0.getLong(iD18)), rm7VarZ0.isNull(iD19) ? null : rm7VarZ0.X(iD19), rm7VarZ0.isNull(iD20) ? null : rm7VarZ0.X(iD20)) : null;
                } finally {
                }
            case 2:
                pm7 pm7Var3 = (pm7) obj;
                pm7Var3.getClass();
                rm7VarZ0 = pm7Var3.z0("DELETE FROM download WHERE songId = ?");
                try {
                    rm7VarZ0.C(1, str);
                    rm7VarZ0.u0();
                    return dj9Var;
                } finally {
                }
            case 3:
                pm7 pm7Var4 = (pm7) obj;
                pm7Var4.getClass();
                rm7VarZ0 = pm7Var4.z0("SELECT * FROM format WHERE songId = ?");
                try {
                    rm7VarZ0.C(1, str);
                    int iD21 = d6.D(rm7VarZ0, "songId");
                    int iD22 = d6.D(rm7VarZ0, "itag");
                    int iD23 = d6.D(rm7VarZ0, "mimeType");
                    int iD24 = d6.D(rm7VarZ0, "bitrate");
                    int iD25 = d6.D(rm7VarZ0, "sampleRate");
                    int iD26 = d6.D(rm7VarZ0, "contentLength");
                    int iD27 = d6.D(rm7VarZ0, "loudnessDb");
                    return rm7VarZ0.u0() ? new lx2(rm7VarZ0.X(iD21), (int) rm7VarZ0.getLong(iD22), rm7VarZ0.X(iD23), (int) rm7VarZ0.getLong(iD24), rm7VarZ0.isNull(iD25) ? null : Integer.valueOf((int) rm7VarZ0.getLong(iD25)), rm7VarZ0.isNull(iD26) ? null : Long.valueOf(rm7VarZ0.getLong(iD26)), rm7VarZ0.isNull(iD27) ? null : Double.valueOf(rm7VarZ0.getDouble(iD27))) : null;
                } finally {
                }
            case 4:
                pm7 pm7Var5 = (pm7) obj;
                pm7Var5.getClass();
                rm7VarZ0 = pm7Var5.z0("SELECT * FROM song WHERE albumId = ? LIMIT 1");
                try {
                    rm7VarZ0.C(1, str);
                    int iD28 = d6.D(rm7VarZ0, "id");
                    int iD29 = d6.D(rm7VarZ0, "title");
                    int iD30 = d6.D(rm7VarZ0, "artistNames");
                    int iD31 = d6.D(rm7VarZ0, "artistIds");
                    int iD32 = d6.D(rm7VarZ0, "albumId");
                    int iD33 = d6.D(rm7VarZ0, "albumTitle");
                    int iD34 = d6.D(rm7VarZ0, "durationSec");
                    int iD35 = d6.D(rm7VarZ0, "thumbnailUrl");
                    int iD36 = d6.D(rm7VarZ0, "explicit");
                    int iD37 = d6.D(rm7VarZ0, "isVideo");
                    int iD38 = d6.D(rm7VarZ0, "likedAt");
                    int iD39 = d6.D(rm7VarZ0, "addedAt");
                    int iD40 = d6.D(rm7VarZ0, "playCount");
                    int iD41 = d6.D(rm7VarZ0, "totalPlayMs");
                    int iD42 = d6.D(rm7VarZ0, "lastPlayedAt");
                    int iD43 = d6.D(rm7VarZ0, "localUri");
                    return rm7VarZ0.u0() ? new xb8(rm7VarZ0.X(iD28), rm7VarZ0.X(iD29), rm7VarZ0.X(iD30), rm7VarZ0.X(iD31), rm7VarZ0.isNull(iD32) ? null : rm7VarZ0.X(iD32), rm7VarZ0.isNull(iD33) ? null : rm7VarZ0.X(iD33), rm7VarZ0.isNull(iD34) ? null : Integer.valueOf((int) rm7VarZ0.getLong(iD34)), rm7VarZ0.isNull(iD35) ? null : rm7VarZ0.X(iD35), ((int) rm7VarZ0.getLong(iD36)) != 0, ((int) rm7VarZ0.getLong(iD37)) != 0, rm7VarZ0.isNull(iD38) ? null : Long.valueOf(rm7VarZ0.getLong(iD38)), rm7VarZ0.isNull(iD39) ? null : Long.valueOf(rm7VarZ0.getLong(iD39)), (int) rm7VarZ0.getLong(iD40), rm7VarZ0.getLong(iD41), rm7VarZ0.isNull(iD42) ? null : Long.valueOf(rm7VarZ0.getLong(iD42)), rm7VarZ0.isNull(iD43) ? null : rm7VarZ0.X(iD43), ((int) rm7VarZ0.getLong(d6.D(rm7VarZ0, "blocked"))) != 0, ((int) rm7VarZ0.getLong(d6.D(rm7VarZ0, "uploaded"))) != 0, ((int) rm7VarZ0.getLong(d6.D(rm7VarZ0, "episode"))) != 0) : null;
                } finally {
                }
            case 5:
                pm7 pm7Var6 = (pm7) obj;
                pm7Var6.getClass();
                rm7VarZ0 = pm7Var6.z0("SELECT relatedId FROM related_song WHERE songId = ? ORDER BY position");
                try {
                    rm7VarZ0.C(1, str);
                    ArrayList arrayList = new ArrayList();
                    while (rm7VarZ0.u0()) {
                        arrayList.add(rm7VarZ0.X(0));
                    }
                    return arrayList;
                } finally {
                }
            case 6:
                pm7 pm7Var7 = (pm7) obj;
                pm7Var7.getClass();
                rm7VarZ0 = pm7Var7.z0("SELECT EXISTS(SELECT 1 FROM related_song WHERE songId = ?)");
                try {
                    rm7VarZ0.C(1, str);
                    if (rm7VarZ0.u0()) {
                        z = ((int) rm7VarZ0.getLong(0)) != 0;
                    }
                    rm7VarZ0.close();
                    return Boolean.valueOf(z);
                } finally {
                }
            case 7:
                ww7 ww7Var = (ww7) obj;
                uw7.f(ww7Var, str);
                uw7.l(ww7Var, 5);
                return dj9Var;
            case 8:
                ww7 ww7Var2 = (ww7) obj;
                uw7.f(ww7Var2, str);
                uw7.l(ww7Var2, 5);
                return dj9Var;
            case 9:
                ww7 ww7Var3 = (ww7) obj;
                ww7Var3.getClass();
                if (str != null) {
                    uw7.j(ww7Var3, str);
                }
                return dj9Var;
            case DictionaryEntry.BASE_FORM /* 10 */:
                ww7 ww7Var4 = (ww7) obj;
                ww7Var4.getClass();
                if (str != null) {
                    uw7.j(ww7Var4, str);
                }
                return dj9Var;
            case DictionaryEntry.READING /* 11 */:
                String str2 = (String) obj;
                str2.getClass();
                gd7 gd7Var = fq4.a;
                str.getClass();
                y34 y34Var = new y34();
                s22.b0(y34Var, "t", "mod.clear");
                s22.b0(y34Var, "id", str);
                s22.b0(y34Var, "n", rp8.A0(32, str2));
                return y34Var.a().toString();
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                String str3 = (String) obj;
                str3.getClass();
                gd7 gd7Var2 = fq4.a;
                y34 y34Var2 = new y34();
                s22.b0(y34Var2, "t", "mod.avatar");
                s22.b0(y34Var2, "user", str);
                s22.b0(y34Var2, "n", rp8.A0(32, str3));
                return y34Var2.a().toString();
            case 13:
                String str4 = (String) obj;
                str4.getClass();
                gd7 gd7Var3 = fq4.a;
                str.getClass();
                y34 y34Var3 = new y34();
                s22.b0(y34Var3, "t", "mod.mute");
                s22.b0(y34Var3, "user", str);
                s22.a0(y34Var3, "minutes", 1440);
                s22.b0(y34Var3, "n", rp8.A0(32, str4));
                return y34Var3.a().toString();
            case 14:
                String str5 = (String) obj;
                str5.getClass();
                gd7 gd7Var4 = fq4.a;
                str.getClass();
                y34 y34Var4 = new y34();
                s22.b0(y34Var4, "t", "mod.delete");
                s22.b0(y34Var4, "id", str);
                s22.b0(y34Var4, "n", rp8.A0(32, str5));
                return y34Var4.a().toString();
            case 15:
                String str6 = (String) obj;
                str6.getClass();
                sj8 sj8Var = (sj8) sl4.b.get(str);
                if (sj8Var != null) {
                    ll4 ll4Var = (ll4) sj8Var.getValue();
                    List list = ((ll4) sj8Var.getValue()).a;
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj2 : list) {
                        if (!tt3.o0(((yp4) obj2).a, str6)) {
                            arrayList2.add(obj2);
                        }
                    }
                    sj8Var.n(null, ll4.a(ll4Var, arrayList2, null, 0L, 14));
                }
                return dj9Var;
            case 16:
                ww7 ww7Var5 = (ww7) obj;
                ww7Var5.getClass();
                uw7.f(ww7Var5, str);
                return dj9Var;
            case 17:
                ww7 ww7Var6 = (ww7) obj;
                ww7Var6.getClass();
                uw7.f(ww7Var6, str);
                return dj9Var;
            case 18:
                ww7 ww7Var7 = (ww7) obj;
                ww7Var7.getClass();
                uw7.f(ww7Var7, str);
                return dj9Var;
            case 19:
                y34 y34Var5 = (y34) obj;
                y34Var5.getClass();
                s22.b0(y34Var5, "ch", str);
                return dj9Var;
            case 20:
                y34 y34Var6 = (y34) obj;
                y34Var6.getClass();
                s22.b0(y34Var6, "ch", str);
                return dj9Var;
            case 21:
                ((js4) obj).getClass();
                return Boolean.valueOf(!tt3.o0(r0.a, str));
            case 22:
                String str7 = (String) obj;
                str7.getClass();
                gd7 gd7Var5 = fq4.a;
                str.getClass();
                y34 y34Var7 = new y34();
                s22.b0(y34Var7, "t", "room.join");
                s22.b0(y34Var7, "code", str);
                s22.b0(y34Var7, "n", rp8.A0(32, str7));
                return y34Var7.a().toString();
            case 23:
                String str8 = (String) obj;
                str8.getClass();
                gd7 gd7Var6 = fq4.a;
                str.getClass();
                y34 y34Var8 = new y34();
                s22.b0(y34Var8, "t", "room.kick");
                s22.b0(y34Var8, "user", str);
                s22.b0(y34Var8, "n", rp8.A0(32, str8));
                return y34Var8.a().toString();
            case 24:
                xo4 xo4Var = (xo4) obj;
                xo4Var.getClass();
                if (xo4Var instanceof so4) {
                    np4 np4Var = ((so4) xo4Var).b;
                    if (tt3.o0(np4Var != null ? np4Var.a : null, str)) {
                        z2 = true;
                    }
                } else {
                    z2 = false;
                }
                return Boolean.valueOf(z2);
            case 25:
                ww7 ww7Var8 = (ww7) obj;
                ww7Var8.getClass();
                uw7.o(ww7Var8, str);
                return dj9Var;
            case 26:
                ww7 ww7Var9 = (ww7) obj;
                ww7Var9.getClass();
                uw7.j(ww7Var9, str);
                return dj9Var;
            case 27:
                pm7 pm7Var8 = (pm7) obj;
                pm7Var8.getClass();
                rm7VarZ0 = pm7Var8.z0("SELECT * FROM local_file WHERE songId = ?");
                try {
                    rm7VarZ0.C(1, str);
                    int iD44 = d6.D(rm7VarZ0, "songId");
                    int iD45 = d6.D(rm7VarZ0, "mediaId");
                    int iD46 = d6.D(rm7VarZ0, "uri");
                    int iD47 = d6.D(rm7VarZ0, "folder");
                    int iD48 = d6.D(rm7VarZ0, "fileName");
                    int iD49 = d6.D(rm7VarZ0, "volume");
                    int iD50 = d6.D(rm7VarZ0, "dateModified");
                    int iD51 = d6.D(rm7VarZ0, "durationSec");
                    int iD52 = d6.D(rm7VarZ0, "sizeBytes");
                    int iD53 = d6.D(rm7VarZ0, "missingSince");
                    return rm7VarZ0.u0() ? new kv4(rm7VarZ0.X(iD44), rm7VarZ0.getLong(iD45), rm7VarZ0.X(iD46), rm7VarZ0.X(iD47), rm7VarZ0.X(iD48), rm7VarZ0.X(iD49), rm7VarZ0.getLong(iD50), (int) rm7VarZ0.getLong(iD51), rm7VarZ0.getLong(iD52), rm7VarZ0.isNull(iD53) ? null : Long.valueOf(rm7VarZ0.getLong(iD53))) : null;
                } finally {
                }
            case 28:
                rk4 rk4Var = (rk4) obj;
                rk4Var.getClass();
                return new bh5(this.Y, Integer.valueOf(rk4Var.c), null, false, null, 60);
            default:
                pm7 pm7Var9 = (pm7) obj;
                pm7Var9.getClass();
                rm7VarZ0 = pm7Var9.z0("SELECT * FROM lyrics WHERE songId = ?");
                try {
                    rm7VarZ0.C(1, str);
                    int iD54 = d6.D(rm7VarZ0, "songId");
                    int iD55 = d6.D(rm7VarZ0, "source");
                    int iD56 = d6.D(rm7VarZ0, "synced");
                    int iD57 = d6.D(rm7VarZ0, "plain");
                    int iD58 = d6.D(rm7VarZ0, "offsetMs");
                    int iD59 = d6.D(rm7VarZ0, "pinned");
                    int iD60 = d6.D(rm7VarZ0, "fetchedAt");
                    int iD61 = d6.D(rm7VarZ0, "translation");
                    int iD62 = d6.D(rm7VarZ0, "translationLang");
                    int iD63 = d6.D(rm7VarZ0, "translationMode");
                    return rm7VarZ0.u0() ? new c15(rm7VarZ0.X(iD54), rm7VarZ0.X(iD55), rm7VarZ0.isNull(iD56) ? null : rm7VarZ0.X(iD56), rm7VarZ0.isNull(iD57) ? null : rm7VarZ0.X(iD57), (int) rm7VarZ0.getLong(iD58), ((int) rm7VarZ0.getLong(iD59)) != 0, rm7VarZ0.getLong(iD60), rm7VarZ0.isNull(iD61) ? null : rm7VarZ0.X(iD61), rm7VarZ0.isNull(iD62) ? null : rm7VarZ0.X(iD62), rm7VarZ0.isNull(iD63) ? null : rm7VarZ0.X(iD63), ((int) rm7VarZ0.getLong(d6.D(rm7VarZ0, "romanize"))) != 0) : null;
                } finally {
                }
        }
    }
}
