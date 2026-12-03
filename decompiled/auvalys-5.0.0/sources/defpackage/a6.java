package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import com.auvalys.music.feature.ambient.AmbientActivity;
import java.util.ArrayList;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class a6 implements h13 {
    public final /* synthetic */ byte X;

    public /* synthetic */ a6(lg lgVar) {
        this.X = (byte) 23;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) throws Exception {
        rm7 rm7VarZ0;
        boolean z;
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        switch (b) {
            case 0:
                pm7 pm7Var = (pm7) obj;
                pm7Var.getClass();
                try {
                    pm7Var.z0("UPDATE song_remote SET uploadEntityId = NULL, uploadedAt = NULL, libraryAddToken = NULL, libraryRemoveToken = NULL, laterAt = NULL, laterSetVideoId = NULL").u0();
                    return dj9Var;
                } finally {
                }
            case 1:
                pm7 pm7Var2 = (pm7) obj;
                pm7Var2.getClass();
                try {
                    pm7Var2.z0("UPDATE album SET uploaded = 1 WHERE uploaded = 0 AND id LIKE 'FEmusic_library_privately_owned_release%'").u0();
                    return dj9Var;
                } finally {
                }
            case 2:
                pm7 pm7Var3 = (pm7) obj;
                pm7Var3.getClass();
                rm7VarZ0 = pm7Var3.z0("SELECT * FROM artist WHERE followedAt IS NOT NULL");
                try {
                    int iD = d6.D(rm7VarZ0, "id");
                    int iD2 = d6.D(rm7VarZ0, "name");
                    int iD3 = d6.D(rm7VarZ0, "thumbnailUrl");
                    int iD4 = d6.D(rm7VarZ0, "isChannel");
                    int iD5 = d6.D(rm7VarZ0, "followedAt");
                    int iD6 = d6.D(rm7VarZ0, "updatedAt");
                    int iD7 = d6.D(rm7VarZ0, "podcastChannel");
                    ArrayList arrayList = new ArrayList();
                    while (rm7VarZ0.u0()) {
                        arrayList.add(new bu(rm7VarZ0.X(iD), rm7VarZ0.X(iD2), rm7VarZ0.isNull(iD3) ? null : rm7VarZ0.X(iD3), ((int) rm7VarZ0.getLong(iD4)) != 0, rm7VarZ0.isNull(iD5) ? null : Long.valueOf(rm7VarZ0.getLong(iD5)), rm7VarZ0.getLong(iD6), ((int) rm7VarZ0.getLong(iD7)) != 0));
                    }
                    return arrayList;
                } finally {
                }
            case 3:
                pm7 pm7Var4 = (pm7) obj;
                pm7Var4.getClass();
                try {
                    pm7Var4.z0("UPDATE song SET episode = 1 WHERE episode = 0 AND (albumId LIKE 'MPSP%' OR id IN (SELECT songId FROM song_remote WHERE episode = 1))").u0();
                    return dj9Var;
                } finally {
                }
            case 4:
                pm7 pm7Var5 = (pm7) obj;
                pm7Var5.getClass();
                rm7VarZ0 = pm7Var5.z0("SELECT EXISTS(SELECT 1 FROM play_event)");
                try {
                    if (rm7VarZ0.u0()) {
                        z = false;
                        if (((int) rm7VarZ0.getLong(0)) != 0) {
                            z = true;
                        }
                    } else {
                        z = false;
                    }
                    boolean z2 = z;
                    rm7VarZ0.close();
                    return Boolean.valueOf(z2);
                } finally {
                }
            case 5:
                pm7 pm7Var6 = (pm7) obj;
                pm7Var6.getClass();
                try {
                    pm7Var6.z0("DELETE FROM search_query").u0();
                    return dj9Var;
                } finally {
                }
            case 6:
                pm7 pm7Var7 = (pm7) obj;
                pm7Var7.getClass();
                rm7VarZ0 = pm7Var7.z0("SELECT * FROM playlist WHERE remoteId IS NOT NULL");
                try {
                    int iD8 = d6.D(rm7VarZ0, "id");
                    int iD9 = d6.D(rm7VarZ0, "title");
                    int iD10 = d6.D(rm7VarZ0, "author");
                    int iD11 = d6.D(rm7VarZ0, "thumbnailUrl");
                    int iD12 = d6.D(rm7VarZ0, "remoteId");
                    int iD13 = d6.D(rm7VarZ0, "editable");
                    int iD14 = d6.D(rm7VarZ0, "pinned");
                    int iD15 = d6.D(rm7VarZ0, "createdAt");
                    int iD16 = d6.D(rm7VarZ0, "updatedAt");
                    int iD17 = d6.D(rm7VarZ0, "importedFrom");
                    int iD18 = d6.D(rm7VarZ0, "remoteSongCount");
                    ArrayList arrayList2 = new ArrayList();
                    while (rm7VarZ0.u0()) {
                        arrayList2 = arrayList2;
                        arrayList2.add(new fk6(rm7VarZ0.X(iD8), rm7VarZ0.X(iD9), rm7VarZ0.isNull(iD10) ? null : rm7VarZ0.X(iD10), rm7VarZ0.isNull(iD11) ? null : rm7VarZ0.X(iD11), rm7VarZ0.isNull(iD12) ? null : rm7VarZ0.X(iD12), ((int) rm7VarZ0.getLong(iD13)) != 0, ((int) rm7VarZ0.getLong(iD14)) != 0, rm7VarZ0.getLong(iD15), rm7VarZ0.getLong(iD16), rm7VarZ0.isNull(iD17) ? null : rm7VarZ0.X(iD17), rm7VarZ0.isNull(iD18) ? null : Integer.valueOf((int) rm7VarZ0.getLong(iD18))));
                    }
                    return arrayList2;
                } finally {
                }
            case 7:
                pm7 pm7Var8 = (pm7) obj;
                pm7Var8.getClass();
                try {
                    pm7Var8.z0("DELETE FROM related_song").u0();
                    return dj9Var;
                } finally {
                }
            case 8:
                pm7 pm7Var9 = (pm7) obj;
                pm7Var9.getClass();
                try {
                    pm7Var9.z0("UPDATE song SET playCount = 0, totalPlayMs = 0, lastPlayedAt = NULL").u0();
                    return dj9Var;
                } finally {
                }
            case 9:
                pm7 pm7Var10 = (pm7) obj;
                pm7Var10.getClass();
                try {
                    pm7Var10.z0("DELETE FROM playlist_song").u0();
                    return dj9Var;
                } finally {
                }
            case DictionaryEntry.BASE_FORM /* 10 */:
                pm7 pm7Var11 = (pm7) obj;
                pm7Var11.getClass();
                try {
                    pm7Var11.z0("DELETE FROM artist_extra WHERE artistId NOT IN (SELECT id FROM artist)").u0();
                    return dj9Var;
                } finally {
                }
            case DictionaryEntry.READING /* 11 */:
                a34 a34Var = (a34) obj;
                a34Var.getClass();
                a34Var.c = true;
                a34Var.b = false;
                a34Var.d = false;
                return dj9Var;
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                a34 a34Var2 = (a34) obj;
                a34Var2.getClass();
                a34Var2.c = true;
                a34Var2.a = false;
                return dj9Var;
            case 13:
                n92 n92Var = (n92) obj;
                n92Var.getClass();
                float fB = f68.b(n92Var.b()) / 2.0f;
                long jP0 = n92Var.P0();
                n92.X0(n92Var, -281474976710656L, fB, jP0, 0.0f, null, 0, 120);
                n92.X0(n92Var, -72057594037927936L, fB * 0.62f, jP0, 0.0f, new bq8(fB * 0.09f, 0.0f, 0, 0, null, 30), 0, 40);
                sj sjVarA = vj.a();
                int i = (int) (jP0 >> 32);
                float f = 0.2f * fB;
                int i2 = (int) (jP0 & 4294967295L);
                float f2 = 0.3f * fB;
                sjVarA.h(Float.intBitsToFloat(i) - f, Float.intBitsToFloat(i2) - f2);
                sjVarA.g((fB * 0.32f) + Float.intBitsToFloat(i), Float.intBitsToFloat(i2));
                sjVarA.g(Float.intBitsToFloat(i) - f, Float.intBitsToFloat(i2) + f2);
                sjVarA.d();
                n92.d1(n92Var, sjVarA, -72057594037927936L, 0.0f, null, 28);
                return dj9Var;
            case 14:
                u5 u5Var = (u5) obj;
                u5Var.getClass();
                return u5Var.name();
            case 15:
                a34 a34Var3 = (a34) obj;
                a34Var3.getClass();
                a34Var3.c = true;
                a34Var3.a = true;
                return dj9Var;
            case 16:
                pm7 pm7Var12 = (pm7) obj;
                pm7Var12.getClass();
                rm7VarZ0 = pm7Var12.z0("SELECT * FROM album WHERE savedAt IS NOT NULL ORDER BY savedAt DESC");
                try {
                    int iD19 = d6.D(rm7VarZ0, "id");
                    int iD20 = d6.D(rm7VarZ0, "title");
                    int iD21 = d6.D(rm7VarZ0, "artistNames");
                    int iD22 = d6.D(rm7VarZ0, "artistIds");
                    int iD23 = d6.D(rm7VarZ0, "year");
                    int iD24 = d6.D(rm7VarZ0, "thumbnailUrl");
                    int iD25 = d6.D(rm7VarZ0, "playlistId");
                    int iD26 = d6.D(rm7VarZ0, "songCount");
                    int iD27 = d6.D(rm7VarZ0, "savedAt");
                    int iD28 = d6.D(rm7VarZ0, "updatedAt");
                    int iD29 = d6.D(rm7VarZ0, "uploaded");
                    ArrayList arrayList3 = new ArrayList();
                    while (rm7VarZ0.u0()) {
                        arrayList3.add(new dc(rm7VarZ0.X(iD19), rm7VarZ0.X(iD20), rm7VarZ0.X(iD21), rm7VarZ0.X(iD22), rm7VarZ0.isNull(iD23) ? null : Integer.valueOf((int) rm7VarZ0.getLong(iD23)), rm7VarZ0.isNull(iD24) ? null : rm7VarZ0.X(iD24), rm7VarZ0.isNull(iD25) ? null : rm7VarZ0.X(iD25), rm7VarZ0.isNull(iD26) ? null : Integer.valueOf((int) rm7VarZ0.getLong(iD26)), rm7VarZ0.isNull(iD27) ? null : Long.valueOf(rm7VarZ0.getLong(iD27)), rm7VarZ0.getLong(iD28), ((int) rm7VarZ0.getLong(iD29)) != 0));
                    }
                    return arrayList3;
                } finally {
                }
            case 17:
                pm7 pm7Var13 = (pm7) obj;
                pm7Var13.getClass();
                rm7VarZ0 = pm7Var13.z0("SELECT * FROM album");
                try {
                    int iD30 = d6.D(rm7VarZ0, "id");
                    int iD31 = d6.D(rm7VarZ0, "title");
                    int iD32 = d6.D(rm7VarZ0, "artistNames");
                    int iD33 = d6.D(rm7VarZ0, "artistIds");
                    int iD34 = d6.D(rm7VarZ0, "year");
                    int iD35 = d6.D(rm7VarZ0, "thumbnailUrl");
                    int iD36 = d6.D(rm7VarZ0, "playlistId");
                    int iD37 = d6.D(rm7VarZ0, "songCount");
                    int iD38 = d6.D(rm7VarZ0, "savedAt");
                    int iD39 = d6.D(rm7VarZ0, "updatedAt");
                    int iD40 = d6.D(rm7VarZ0, "uploaded");
                    ArrayList arrayList4 = new ArrayList();
                    while (rm7VarZ0.u0()) {
                        arrayList4.add(new dc(rm7VarZ0.X(iD30), rm7VarZ0.X(iD31), rm7VarZ0.X(iD32), rm7VarZ0.X(iD33), rm7VarZ0.isNull(iD34) ? null : Integer.valueOf((int) rm7VarZ0.getLong(iD34)), rm7VarZ0.isNull(iD35) ? null : rm7VarZ0.X(iD35), rm7VarZ0.isNull(iD36) ? null : rm7VarZ0.X(iD36), rm7VarZ0.isNull(iD37) ? null : Integer.valueOf((int) rm7VarZ0.getLong(iD37)), rm7VarZ0.isNull(iD38) ? null : Long.valueOf(rm7VarZ0.getLong(iD38)), rm7VarZ0.getLong(iD39), ((int) rm7VarZ0.getLong(iD40)) != 0));
                    }
                    return arrayList4;
                } finally {
                }
            case 18:
                pm7 pm7Var14 = (pm7) obj;
                pm7Var14.getClass();
                rm7VarZ0 = pm7Var14.z0("SELECT * FROM album WHERE id LIKE 'local:%'");
                try {
                    int iD41 = d6.D(rm7VarZ0, "id");
                    int iD42 = d6.D(rm7VarZ0, "title");
                    int iD43 = d6.D(rm7VarZ0, "artistNames");
                    int iD44 = d6.D(rm7VarZ0, "artistIds");
                    int iD45 = d6.D(rm7VarZ0, "year");
                    int iD46 = d6.D(rm7VarZ0, "thumbnailUrl");
                    int iD47 = d6.D(rm7VarZ0, "playlistId");
                    int iD48 = d6.D(rm7VarZ0, "songCount");
                    int iD49 = d6.D(rm7VarZ0, "savedAt");
                    int iD50 = d6.D(rm7VarZ0, "updatedAt");
                    int iD51 = d6.D(rm7VarZ0, "uploaded");
                    ArrayList arrayList5 = new ArrayList();
                    while (rm7VarZ0.u0()) {
                        arrayList5.add(new dc(rm7VarZ0.X(iD41), rm7VarZ0.X(iD42), rm7VarZ0.X(iD43), rm7VarZ0.X(iD44), rm7VarZ0.isNull(iD45) ? null : Integer.valueOf((int) rm7VarZ0.getLong(iD45)), rm7VarZ0.isNull(iD46) ? null : rm7VarZ0.X(iD46), rm7VarZ0.isNull(iD47) ? null : rm7VarZ0.X(iD47), rm7VarZ0.isNull(iD48) ? null : Integer.valueOf((int) rm7VarZ0.getLong(iD48)), rm7VarZ0.isNull(iD49) ? null : Long.valueOf(rm7VarZ0.getLong(iD49)), rm7VarZ0.getLong(iD50), ((int) rm7VarZ0.getLong(iD51)) != 0));
                    }
                    return arrayList5;
                } finally {
                }
            case 19:
                ((Integer) obj).getClass();
                return "track";
            case 20:
                fv fvVar = (fv) obj;
                fvVar.getClass();
                return fvVar.a;
            case 21:
                g9 g9Var = (g9) obj;
                g9Var.getClass();
                Context context = g9Var.a;
                context.getClass();
                try {
                    context.startActivity(new Intent(context, (Class<?>) AmbientActivity.class).addFlags(context instanceof Activity ? 0 : 268435456));
                } catch (Throwable unused) {
                }
                return dj9Var;
            case 22:
                return Boolean.TRUE;
            case 23:
                return Boolean.FALSE;
            case 24:
                return Boolean.valueOf(q42.D((qw7) obj));
            case 25:
                return (af6) obj;
            case 26:
                sb6 sb6Var = (sb6) obj;
                rb2 rb2Var = ch.a;
                sb6Var.getClass();
                tt3.H0(sb6Var, rb2Var);
                return ((Context) tt3.H0(sb6Var, ch.b)).getResources();
            case 27:
                return Boolean.valueOf(q42.D((qw7) obj));
            case 28:
                v44[] v44VarArr = uw7.a;
                ((ww7) obj).a(tw7.z, dj9Var);
                return dj9Var;
            default:
                ((Long) obj).getClass();
                return dj9Var;
        }
    }

    public /* synthetic */ a6(byte b) {
        this.X = b;
    }
}
