package defpackage;

import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import java.util.ArrayList;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class y5 implements h13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ long Y;

    public /* synthetic */ y5(long j, byte b) {
        this.X = b;
        this.Y = j;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) throws Exception {
        rm7 rm7VarZ0;
        dt0 dt0Var;
        Object tg7Var;
        za7 za7Var;
        int i;
        Integer numValueOf;
        byte b = this.X;
        int i2 = 3;
        byte b2 = 0;
        dj9 dj9Var = dj9.a;
        long j = this.Y;
        switch (b) {
            case 0:
                pm7 pm7Var = (pm7) obj;
                pm7Var.getClass();
                rm7VarZ0 = pm7Var.z0("SELECT * FROM play_event WHERE id > ? ORDER BY id LIMIT ?");
                try {
                    rm7VarZ0.g(1, j);
                    rm7VarZ0.g(2, 50L);
                    int iD = d6.D(rm7VarZ0, "id");
                    int iD2 = d6.D(rm7VarZ0, "songId");
                    int iD3 = d6.D(rm7VarZ0, "startedAt");
                    int iD4 = d6.D(rm7VarZ0, "playedMs");
                    ArrayList arrayList = new ArrayList();
                    while (rm7VarZ0.u0()) {
                        arrayList.add(new ef6(rm7VarZ0.getLong(iD), rm7VarZ0.getLong(iD3), rm7VarZ0.getLong(iD4), rm7VarZ0.X(iD2)));
                    }
                    return arrayList;
                } finally {
                }
            case 1:
                ni0 ni0Var = (ni0) obj;
                float fIntBitsToFloat = Float.intBitsToFloat((int) (ni0Var.X.b() >> 32)) / 2.0f;
                return ni0Var.j(new mh(fIntBitsToFloat, rr5.E(ni0Var, fIntBitsToFloat), new ad0(j, 5), b2));
            case 2:
                r74 r74Var = (r74) obj;
                r74Var.getClass();
                n92.I0(r74Var, this.Y, 0L, 0L, 0.0f, null, 0, 126);
                r74Var.d();
                return dj9Var;
            case 3:
                kf0 kf0Var = (kf0) obj;
                h13 h13Var = kf0Var.b;
                if (h13Var != null && (dt0Var = kf0Var.a) != null) {
                    try {
                        tg7Var = h13Var.b(Long.valueOf(j));
                    } catch (Throwable th) {
                        tg7Var = new tg7(th);
                    }
                    dt0Var.u(tg7Var);
                }
                return dj9Var;
            case 4:
                q7 q7Var = (q7) obj;
                q7Var.getClass();
                return q7.a(q7Var, null, null, null, 0L, false, 0L, 0L, null, null, null, 0L, j + 86400000, 0L, 0L, null, null, 126975);
            case 5:
                q7 q7Var2 = (q7) obj;
                q7Var2.getClass();
                return q7.a(q7Var2, null, null, null, 0L, false, 0L, 0L, null, null, null, this.Y, 0L, 0L, 0L, null, null, 129023);
            case 6:
                ((ww7) obj).a(iv7.a, new hv7(m83.X, this.Y, gv7.Y, true));
                return dj9Var;
            case 7:
                n92 n92Var = (n92) obj;
                n92Var.getClass();
                n92.I0(n92Var, p81.c(j, 0.34f), 0L, 0L, 0.0f, null, 0, 126);
                return dj9Var;
            case 8:
                pm7 pm7Var2 = (pm7) obj;
                pm7Var2.getClass();
                rm7VarZ0 = pm7Var2.z0("DELETE FROM play_event WHERE id = ?");
                try {
                    rm7VarZ0.g(1, j);
                    rm7VarZ0.u0();
                    return dj9Var;
                } finally {
                }
            case 9:
                pm7 pm7Var3 = (pm7) obj;
                pm7Var3.getClass();
                rm7VarZ0 = pm7Var3.z0("SELECT songId, SUM(CASE WHEN startedAt >= ? THEN playedMs ELSE 0 END) AS recentMs, SUM(CASE WHEN startedAt < ? THEN playedMs ELSE 0 END) AS oldMs FROM play_event GROUP BY songId HAVING recentMs > 0 AND oldMs > 0 AND recentMs * 5 < oldMs ORDER BY oldMs DESC LIMIT ?");
                try {
                    rm7VarZ0.g(1, j);
                    rm7VarZ0.g(2, j);
                    rm7VarZ0.g(3, 100L);
                    ArrayList arrayList2 = new ArrayList();
                    while (rm7VarZ0.u0()) {
                        arrayList2.add(new id8(rm7VarZ0.getLong(1), rm7VarZ0.getLong(2), rm7VarZ0.X(0)));
                    }
                    return arrayList2;
                } finally {
                }
            case DictionaryEntry.BASE_FORM /* 10 */:
                pm7 pm7Var4 = (pm7) obj;
                pm7Var4.getClass();
                rm7VarZ0 = pm7Var4.z0("SELECT id, lastPlayedAt FROM song WHERE lastPlayedAt >= ?");
                try {
                    rm7VarZ0.g(1, j);
                    ArrayList arrayList3 = new ArrayList();
                    while (rm7VarZ0.u0()) {
                        arrayList3.add(new ih6(rm7VarZ0.X(0), rm7VarZ0.getLong(1)));
                    }
                    return arrayList3;
                } finally {
                }
            case DictionaryEntry.READING /* 11 */:
                n92 n92Var2 = (n92) obj;
                n92Var2.getClass();
                n92.I0(n92Var2, this.Y, 0L, 0L, 0.0f, null, 0, 126);
                return dj9Var;
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                y34 y34Var = (y34) obj;
                y34Var.getClass();
                s22.a0(y34Var, "c", Long.valueOf(j));
                return dj9Var;
            case 13:
                n92 n92Var3 = (n92) obj;
                n92Var3.getClass();
                float fD0 = n92Var3.D0(2.0f) + (Float.intBitsToFloat((int) (n92Var3.b() & 4294967295L)) / 2.0f);
                n92.M(n92Var3, this.Y, (Float.floatToRawIntBits(-n92Var3.D0(2.0f)) << 32) | (Float.floatToRawIntBits(-n92Var3.D0(2.0f)) & 4294967295L), (Float.floatToRawIntBits(n92Var3.D0(4.0f) + Float.intBitsToFloat((int) (n92Var3.b() >> 32))) << 32) | (Float.floatToRawIntBits(n92Var3.D0(4.0f) + Float.intBitsToFloat((int) (n92Var3.b() & 4294967295L))) & 4294967295L), (Float.floatToRawIntBits(fD0) << 32) | (Float.floatToRawIntBits(fD0) & 4294967295L), null, 0.0f, 240);
                return dj9Var;
            case 14:
                r74 r74Var2 = (r74) obj;
                r74Var2.getClass();
                r74Var2.d();
                float fD02 = r74Var2.D0(36.0f);
                long jFloatToRawIntBits = (Float.floatToRawIntBits(fD02) << 32) | (Float.floatToRawIntBits(r3) & 4294967295L);
                float fD03 = r74Var2.D0(5.0f) / 2.0f;
                n92.M(r74Var2, this.Y, (Float.floatToRawIntBits(r74Var2.D0(6.0f)) & 4294967295L) | (Float.floatToRawIntBits((Float.intBitsToFloat((int) (r74Var2.X.b() >> 32)) - fD02) / 2.0f) << 32), jFloatToRawIntBits, (Float.floatToRawIntBits(fD03) << 32) | (Float.floatToRawIntBits(fD03) & 4294967295L), null, 0.0f, 240);
                return dj9Var;
            case 15:
                y95 y95Var = (y95) obj;
                y95Var.getClass();
                y95Var.P(j);
                return dj9Var;
            case 16:
                lm5 lm5Var = (lm5) obj;
                lm5Var.getClass();
                return lm5.a(lm5Var, null, 0, null, 0, this.Y, 15);
            case 17:
                q7 q7Var3 = (q7) obj;
                q7Var3.getClass();
                return q7.a(q7Var3, null, null, null, 0L, false, 0L, 0L, null, null, null, 0L, 0L, 0L, this.Y, null, null, 114687);
            case 18:
                n92 n92Var4 = (n92) obj;
                n92Var4.getClass();
                mj7.w0(n92Var4, new q50(j, j), 0.0f, 0L, 0.0f, null, 62);
                return dj9Var;
            case 19:
                pm7 pm7Var5 = (pm7) obj;
                pm7Var5.getClass();
                rm7VarZ0 = pm7Var5.z0("SELECT * FROM recognition WHERE id = ?");
                try {
                    rm7VarZ0.g(1, j);
                    int iD5 = d6.D(rm7VarZ0, "id");
                    int iD6 = d6.D(rm7VarZ0, "recognizedAt");
                    int iD7 = d6.D(rm7VarZ0, "title");
                    int iD8 = d6.D(rm7VarZ0, "artist");
                    int iD9 = d6.D(rm7VarZ0, "album");
                    int iD10 = d6.D(rm7VarZ0, "matchedVideoId");
                    int iD11 = d6.D(rm7VarZ0, "artworkUrl");
                    int iD12 = d6.D(rm7VarZ0, "artworkLargeUrl");
                    int iD13 = d6.D(rm7VarZ0, "recordLabel");
                    int iD14 = d6.D(rm7VarZ0, "released");
                    int iD15 = d6.D(rm7VarZ0, "genreName");
                    int iD16 = d6.D(rm7VarZ0, "isrcCode");
                    int iD17 = d6.D(rm7VarZ0, "appleLink");
                    int iD18 = d6.D(rm7VarZ0, "spotifyLink");
                    int iD19 = d6.D(rm7VarZ0, "shazamLink");
                    if (rm7VarZ0.u0()) {
                        za7Var = new za7(rm7VarZ0.getLong(iD5), rm7VarZ0.getLong(iD6), rm7VarZ0.X(iD7), rm7VarZ0.X(iD8), rm7VarZ0.isNull(iD9) ? null : rm7VarZ0.X(iD9), rm7VarZ0.isNull(iD10) ? null : rm7VarZ0.X(iD10), rm7VarZ0.isNull(iD11) ? null : rm7VarZ0.X(iD11), rm7VarZ0.isNull(iD12) ? null : rm7VarZ0.X(iD12), rm7VarZ0.isNull(iD13) ? null : rm7VarZ0.X(iD13), rm7VarZ0.isNull(iD14) ? null : rm7VarZ0.X(iD14), rm7VarZ0.isNull(iD15) ? null : rm7VarZ0.X(iD15), rm7VarZ0.isNull(iD16) ? null : rm7VarZ0.X(iD16), rm7VarZ0.isNull(iD17) ? null : rm7VarZ0.X(iD17), rm7VarZ0.isNull(iD18) ? null : rm7VarZ0.X(iD18), rm7VarZ0.isNull(iD19) ? null : rm7VarZ0.X(iD19));
                    } else {
                        za7Var = null;
                    }
                    return za7Var;
                } finally {
                }
            case 20:
                pm7 pm7Var6 = (pm7) obj;
                pm7Var6.getClass();
                rm7VarZ0 = pm7Var6.z0("DELETE FROM recognition WHERE id = ?");
                try {
                    rm7VarZ0.g(1, j);
                    rm7VarZ0.u0();
                    return dj9Var;
                } finally {
                }
            case 21:
                n92 n92Var5 = (n92) obj;
                n92Var5.getClass();
                float fD04 = n92Var5.D0(2.0f);
                float fIntBitsToFloat2 = Float.intBitsToFloat((int) (n92Var5.b() & 4294967295L)) / 2.0f;
                long j2 = this.Y;
                n92.X0(n92Var5, j2, fD04, (Float.floatToRawIntBits(fD04) << 32) | (Float.floatToRawIntBits(fIntBitsToFloat2) & 4294967295L), 0.0f, null, 0, 120);
                n92.X0(n92Var5, j2, fD04, (Float.floatToRawIntBits(Float.intBitsToFloat((int) (n92Var5.b() >> 32)) / 2.0f) << 32) | (Float.floatToRawIntBits(fIntBitsToFloat2) & 4294967295L), 0.0f, null, 0, 120);
                n92.X0(n92Var5, j2, fD04, (Float.floatToRawIntBits(Float.intBitsToFloat((int) (n92Var5.b() >> 32)) - fD04) << 32) | (Float.floatToRawIntBits(fIntBitsToFloat2) & 4294967295L), 0.0f, null, 0, 120);
                return dj9Var;
            case 22:
                n92 n92Var6 = (n92) obj;
                n92Var6.getClass();
                float fD05 = n92Var6.D0(1.6f);
                int i3 = 0;
                while (i3 < 2) {
                    int i4 = 0;
                    while (i4 < i2) {
                        float f = 2.0f * fD05;
                        n92.X0(n92Var6, this.Y, fD05, (Float.floatToRawIntBits(wl1.b(Float.intBitsToFloat((int) (n92Var6.b() >> 32)), f, i3, fD05)) << 32) | (Float.floatToRawIntBits((((Float.intBitsToFloat((int) (n92Var6.b() & 4294967295L)) - f) * i4) / 2.0f) + fD05) & 4294967295L), 0.0f, null, 0, 120);
                        i4++;
                        i3 = i3;
                        i2 = 3;
                    }
                    i3++;
                    i2 = 3;
                }
                return dj9Var;
            case 23:
                r74 r74Var3 = (r74) obj;
                r74Var3.getClass();
                n92.I0(r74Var3, this.Y, 0L, 0L, 0.0f, null, 0, 126);
                r74Var3.d();
                return dj9Var;
            case 24:
                q7 q7Var4 = (q7) obj;
                q7Var4.getClass();
                return q7.a(q7Var4, null, null, null, 0L, false, 0L, 0L, null, null, null, 0L, 0L, this.Y, 0L, null, null, 122879);
            case 25:
                pm7 pm7Var7 = (pm7) obj;
                pm7Var7.getClass();
                rm7VarZ0 = pm7Var7.z0("SELECT IFNULL(SUM(playedMs), 0) FROM play_event WHERE startedAt >= ?");
                try {
                    rm7VarZ0.g(1, j);
                    long j3 = rm7VarZ0.u0() ? rm7VarZ0.getLong(0) : 0L;
                    rm7VarZ0.close();
                    return Long.valueOf(j3);
                } finally {
                }
            case 26:
                pm7 pm7Var8 = (pm7) obj;
                pm7Var8.getClass();
                rm7VarZ0 = pm7Var8.z0("SELECT DISTINCT (startedAt + ?) / 86400000 AS day FROM play_event ORDER BY day DESC");
                try {
                    rm7VarZ0.g(1, j);
                    ArrayList arrayList4 = new ArrayList();
                    while (rm7VarZ0.u0()) {
                        arrayList4.add(Long.valueOf(rm7VarZ0.getLong(0)));
                    }
                    return arrayList4;
                } finally {
                }
            default:
                pm7 pm7Var9 = (pm7) obj;
                pm7Var9.getClass();
                rm7VarZ0 = pm7Var9.z0("SELECT * FROM album WHERE id LIKE 'MPREb%' AND updatedAt < ? AND NOT EXISTS (SELECT 1 FROM album_song WHERE album_song.albumId = album.id) ORDER BY updatedAt LIMIT ?");
                try {
                    rm7VarZ0.g(1, j);
                    rm7VarZ0.g(2, 10L);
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
                    ArrayList arrayList5 = new ArrayList();
                    while (rm7VarZ0.u0()) {
                        String strX = rm7VarZ0.X(iD20);
                        String strX2 = rm7VarZ0.X(iD21);
                        String strX3 = rm7VarZ0.X(iD22);
                        String strX4 = rm7VarZ0.X(iD23);
                        if (rm7VarZ0.isNull(iD24)) {
                            i = iD23;
                            numValueOf = null;
                        } else {
                            i = iD23;
                            numValueOf = Integer.valueOf((int) rm7VarZ0.getLong(iD24));
                        }
                        arrayList5.add(new dc(strX, strX2, strX3, strX4, numValueOf, rm7VarZ0.isNull(iD25) ? null : rm7VarZ0.X(iD25), rm7VarZ0.isNull(iD26) ? null : rm7VarZ0.X(iD26), rm7VarZ0.isNull(iD27) ? null : Integer.valueOf((int) rm7VarZ0.getLong(iD27)), rm7VarZ0.isNull(iD28) ? null : Long.valueOf(rm7VarZ0.getLong(iD28)), rm7VarZ0.getLong(iD29), ((int) rm7VarZ0.getLong(iD30)) != 0));
                        iD23 = i;
                    }
                    return arrayList5;
                } finally {
                }
        }
    }
}
