package defpackage;

import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.TimeZone;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class h11 implements h13 {
    public final /* synthetic */ byte X;

    public /* synthetic */ h11(byte b) {
        this.X = b;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) throws Exception {
        rm7 rm7VarZ0;
        byte b = this.X;
        lo9 lo9Var = lo9.X;
        ba1 ba1Var = f75.a;
        dj9 dj9Var = dj9.a;
        switch (b) {
            case 0:
                a34 a34Var = (a34) obj;
                a34Var.getClass();
                a34Var.c = true;
                return dj9Var;
            case 1:
                q7 q7Var = (q7) obj;
                q7Var.getClass();
                return q7.a(q7Var, null, null, null, 0L, false, 0L, 0L, null, null, null, System.currentTimeMillis(), 0L, 0L, 0L, null, null, 129023);
            case 2:
                Byte b2 = (Byte) obj;
                b2.byteValue();
                return String.format("%02x", Arrays.copyOf(new Object[]{b2}, 1));
            case 3:
                pm7 pm7Var = (pm7) obj;
                pm7Var.getClass();
                rm7VarZ0 = pm7Var.z0("SELECT (SELECT COUNT(*) || '.' || COALESCE(SUM(savedAt), 0) FROM album WHERE savedAt IS NOT NULL) || '|' || (SELECT COUNT(*) || '.' || COALESCE(SUM(followedAt), 0) FROM artist WHERE followedAt IS NOT NULL) || '|' || (SELECT COUNT(*) || '.' || COALESCE(SUM(savedAt), 0) FROM podcast WHERE savedAt IS NOT NULL) || '|' || (SELECT COUNT(*) || '.' || COALESCE(SUM(pickedAt), 0) FROM lyrics_pick) || '|' || (SELECT COUNT(*) FROM speed_dial_pin)");
                try {
                    if (rm7VarZ0.u0()) {
                        return rm7VarZ0.X(0);
                    }
                    throw new IllegalStateException("The query result was empty, but expected a single row to return a NON-NULL object of type 'kotlin.String'.");
                } finally {
                }
            case 4:
                pm7 pm7Var2 = (pm7) obj;
                pm7Var2.getClass();
                rm7VarZ0 = pm7Var2.z0("SELECT (SELECT COUNT(*) FROM song WHERE likedAt IS NOT NULL) AS liked, (SELECT COUNT(*) FROM song WHERE addedAt IS NOT NULL) AS library, (SELECT COUNT(*) FROM playlist WHERE remoteId IS NULL AND id NOT LIKE 'auto:%' AND id NOT LIKE 'stats:%') AS ownPlaylists, (SELECT COUNT(*) FROM play_event) AS plays");
                try {
                    if (rm7VarZ0.u0()) {
                        return new ev4((int) rm7VarZ0.getLong(0), (int) rm7VarZ0.getLong(1), (int) rm7VarZ0.getLong(2), (int) rm7VarZ0.getLong(3));
                    }
                    throw new IllegalStateException("The query result was empty, but expected a single row to return a NON-NULL object of type 'com.auvalys.music.feature.account.auvalys.LocalCounts'.");
                } finally {
                }
            case 5:
                pm7 pm7Var3 = (pm7) obj;
                pm7Var3.getClass();
                rm7VarZ0 = pm7Var3.z0("SELECT (SELECT COUNT(*) || '.' || COALESCE(SUM(updatedAt), 0) || '.' || COALESCE(SUM(LENGTH(title)), 0) || '.' || COALESCE(SUM(pinned), 0) FROM playlist) || '|' || (SELECT COUNT(*) || '.' || COALESCE(SUM(position * 7 + LENGTH(songId)), 0) FROM playlist_song)");
                try {
                    if (rm7VarZ0.u0()) {
                        return rm7VarZ0.X(0);
                    }
                    throw new IllegalStateException("The query result was empty, but expected a single row to return a NON-NULL object of type 'kotlin.String'.");
                } finally {
                }
            case 6:
                pm7 pm7Var4 = (pm7) obj;
                pm7Var4.getClass();
                rm7VarZ0 = pm7Var4.z0("SELECT COUNT(*) FROM play_event");
                try {
                    long j = rm7VarZ0.u0() ? rm7VarZ0.getLong(0) : 0L;
                    rm7VarZ0.close();
                    return Long.valueOf(j);
                } finally {
                }
            case 7:
                pm7 pm7Var5 = (pm7) obj;
                pm7Var5.getClass();
                rm7VarZ0 = pm7Var5.z0("SELECT (SELECT COUNT(*) || '.' || COALESCE(SUM(likedAt), 0) FROM song WHERE likedAt IS NOT NULL) || '|' || (SELECT COUNT(*) || '.' || COALESCE(SUM(addedAt), 0) FROM song WHERE addedAt IS NOT NULL) || '|' || (SELECT COUNT(*) FROM song WHERE blocked = 1)");
                try {
                    if (rm7VarZ0.u0()) {
                        return rm7VarZ0.X(0);
                    }
                    throw new IllegalStateException("The query result was empty, but expected a single row to return a NON-NULL object of type 'kotlin.String'.");
                } finally {
                }
            case 8:
                pm7 pm7Var6 = (pm7) obj;
                pm7Var6.getClass();
                rm7VarZ0 = pm7Var6.z0("SELECT id FROM speed_dial_pin");
                try {
                    ArrayList arrayList = new ArrayList();
                    while (rm7VarZ0.u0()) {
                        arrayList.add(rm7VarZ0.X(0));
                    }
                    return arrayList;
                } finally {
                }
            case 9:
                a34 a34Var2 = (a34) obj;
                a34Var2.getClass();
                a34Var2.c = true;
                return dj9Var;
            case DictionaryEntry.BASE_FORM /* 10 */:
                a34 a34Var3 = (a34) obj;
                a34Var3.getClass();
                a34Var3.c = true;
                return dj9Var;
            case DictionaryEntry.READING /* 11 */:
                a34 a34Var4 = (a34) obj;
                a34Var4.getClass();
                a34Var4.c = true;
                return dj9Var;
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                h34 h34Var = (h34) obj;
                h34Var.getClass();
                x34 x34Var = h34Var instanceof x34 ? (x34) h34Var : null;
                if (x34Var != null) {
                    return x34Var;
                }
                throw new r41(false);
            case 13:
                q7 q7Var2 = (q7) obj;
                q7Var2.getClass();
                return q7.a(q7Var2, null, null, null, 0L, true, 0L, 0L, null, null, null, 0L, 0L, 0L, 0L, null, null, 131039);
            case 14:
                return Long.valueOf(Math.floorDiv(((Long) obj).longValue() + TimeZone.getDefault().getOffset(r0), 86400000L));
            case 15:
                Byte b3 = (Byte) obj;
                b3.byteValue();
                return String.format("%02x", Arrays.copyOf(new Object[]{b3}, 1));
            case 16:
                ((rk4) obj).getClass();
                return new bh5(null, null, null, false, null, 59);
            case 17:
                zb2 zb2Var = (zb2) obj;
                zb2Var.getClass();
                return zb2Var.h;
            case 18:
                zb2 zb2Var2 = (zb2) obj;
                zb2Var2.getClass();
                return Double.valueOf(zb2Var2.c ? 90.0d : 10.0d);
            case 19:
                ((zb2) obj).getClass();
                return new hk1(4.5d, 7.0d, 11.0d, 21.0d);
            case 20:
                zb2 zb2Var3 = (zb2) obj;
                zb2Var3.getClass();
                return zb2Var3.g;
            case 21:
                zb2 zb2Var4 = (zb2) obj;
                zb2Var4.getClass();
                return Double.valueOf(zb2Var4.b != lo9Var ? 80.0d : 30.0d);
            case 22:
                ((zb2) obj).getClass();
                return new hk1(1.0d, 1.0d, 3.0d, 4.5d);
            case 23:
                zb2 zb2Var5 = (zb2) obj;
                zb2Var5.getClass();
                return zb2Var5.f;
            case 24:
                zb2 zb2Var6 = (zb2) obj;
                zb2Var6.getClass();
                return Double.valueOf(zb2Var6.b == lo9Var ? 25.0d : 30.0d);
            case 25:
                ((zb2) obj).getClass();
                return ba1Var.v();
            case 26:
                ((zb2) obj).getClass();
                return ba1Var.u();
            case 27:
                zb2 zb2Var7 = (zb2) obj;
                zb2Var7.getClass();
                return zb2Var7.e;
            case 28:
                ((zb2) obj).getClass();
                return new hk1(3.0d, 4.5d, 7.0d, 11.0d);
            default:
                zb2 zb2Var8 = (zb2) obj;
                zb2Var8.getClass();
                return zb2Var8.e;
        }
    }
}
