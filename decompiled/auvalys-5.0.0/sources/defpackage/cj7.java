package defpackage;

import android.database.Cursor;
import java.io.File;
import java.io.IOException;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class cj7 extends vt8 implements v13 {
    public final /* synthetic */ byte i0;
    public final /* synthetic */ qc6 j0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ cj7(qc6 qc6Var, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.i0 = b;
        this.j0 = qc6Var;
    }

    public static final int s(Cursor cursor, String str) {
        Long lS = sd0.S(cursor, str);
        return (int) (lS != null ? lS.longValue() : 0L);
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        im1 im1Var = (im1) obj;
        ek1 ek1Var = (ek1) obj2;
        switch (b) {
        }
        return ((cj7) o(ek1Var, im1Var)).q(dj9Var);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        byte b = this.i0;
        qc6 qc6Var = this.j0;
        switch (b) {
            case 0:
                return new cj7(qc6Var, ek1Var, (byte) 0);
            default:
                return new cj7(qc6Var, ek1Var, (byte) 1);
        }
    }

    @Override // defpackage.t90
    public final Object q(Object obj) throws IOException {
        Object tg7Var;
        byte b = this.i0;
        qc6 qc6Var = this.j0;
        switch (b) {
            case 0:
                x32.R(obj);
                File file = new File(qc6Var.a.a.getFilesDir(), "eq/eq.json");
                try {
                    tg7Var = file.isFile() ? kp2.A0(file, cx0.a) : null;
                } catch (Throwable th) {
                    tg7Var = new tg7(th);
                }
                return (String) (tg7Var instanceof tg7 ? null : tg7Var);
            default:
                ad7 ad7VarE = yf9.e(obj);
                ad7VarE.X = new d51(0, 0, 0, 0, 0, 0, 0, 0, 0);
                sd0.I(qc6Var.a, "SELECT (SELECT COUNT(*) FROM song WHERE likedAt IS NOT NULL OR addedAt IS NOT NULL OR blocked = 1 OR id IN (SELECT songId FROM play_event) OR id IN (SELECT songId FROM playlist_song WHERE playlistId NOT LIKE 'auto:%' AND playlistId NOT LIKE 'stats:%') OR id IN (SELECT songId FROM lyrics_pick) OR id IN (SELECT songId FROM lyrics WHERE pinned = 1 OR offsetMs != 0 OR romanize = 0) OR id IN (SELECT songId FROM play_removal)) AS songs, (SELECT COUNT(*) FROM playlist WHERE id NOT LIKE 'auto:%' AND id NOT LIKE 'stats:%') AS playlists, (SELECT COUNT(*) FROM song WHERE likedAt IS NOT NULL) AS liked, (SELECT COUNT(*) FROM song WHERE addedAt IS NOT NULL) AS library, (SELECT COUNT(*) FROM play_event) AS plays, (SELECT COUNT(*) FROM album WHERE savedAt IS NOT NULL) AS albums, (SELECT COUNT(*) FROM artist WHERE followedAt IS NOT NULL) AS artists, (SELECT COUNT(*) FROM podcast WHERE savedAt IS NOT NULL) AS podcasts, (SELECT COUNT(*) FROM lyrics_pick) AS lyrics", new eg(ad7VarE, (byte) 7));
                return ad7VarE.X;
        }
    }
}
