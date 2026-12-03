package defpackage;

import java.util.ArrayList;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class x5 implements h13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ long Y;
    public final /* synthetic */ long Z;

    public /* synthetic */ x5(byte b, long j, long j2) {
        this.X = b;
        this.Y = j;
        this.Z = j2;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) throws Exception {
        rm7 rm7VarZ0;
        int i;
        int i2;
        Integer numValueOf;
        Long lValueOf;
        int i3;
        int i4;
        int i5;
        byte b = this.X;
        long j = this.Z;
        long j2 = this.Y;
        switch (b) {
            case 0:
                pm7 pm7Var = (pm7) obj;
                pm7Var.getClass();
                rm7VarZ0 = pm7Var.z0("SELECT * FROM play_event WHERE startedAt >= ? AND startedAt < ?");
                try {
                    rm7VarZ0.g(1, j2);
                    rm7VarZ0.g(2, j);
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
                pm7 pm7Var2 = (pm7) obj;
                pm7Var2.getClass();
                rm7VarZ0 = pm7Var2.z0("SELECT * FROM play_removal WHERE day >= ? AND day <= ?");
                try {
                    rm7VarZ0.g(1, j2);
                    rm7VarZ0.g(2, j);
                    int iD5 = d6.D(rm7VarZ0, "id");
                    int iD6 = d6.D(rm7VarZ0, "songId");
                    int iD7 = d6.D(rm7VarZ0, "day");
                    int iD8 = d6.D(rm7VarZ0, "at");
                    ArrayList arrayList2 = new ArrayList();
                    while (rm7VarZ0.u0()) {
                        arrayList2.add(new if6(rm7VarZ0.getLong(iD5), rm7VarZ0.getLong(iD7), rm7VarZ0.getLong(iD8), rm7VarZ0.X(iD6)));
                    }
                    return arrayList2;
                } finally {
                }
            case 2:
                pm7 pm7Var3 = (pm7) obj;
                pm7Var3.getClass();
                rm7VarZ0 = pm7Var3.z0("SELECT * FROM play_event WHERE startedAt >= ? AND startedAt < ? ORDER BY startedAt");
                try {
                    rm7VarZ0.g(1, j2);
                    rm7VarZ0.g(2, j);
                    int iD9 = d6.D(rm7VarZ0, "id");
                    int iD10 = d6.D(rm7VarZ0, "songId");
                    int iD11 = d6.D(rm7VarZ0, "startedAt");
                    int iD12 = d6.D(rm7VarZ0, "playedMs");
                    ArrayList arrayList3 = new ArrayList();
                    while (rm7VarZ0.u0()) {
                        arrayList3.add(new ef6(rm7VarZ0.getLong(iD9), rm7VarZ0.getLong(iD11), rm7VarZ0.getLong(iD12), rm7VarZ0.X(iD10)));
                    }
                    return arrayList3;
                } finally {
                }
            case 3:
                n92 n92Var = (n92) obj;
                n92Var.getClass();
                n92.I0(n92Var, this.Y, 0L, 0L, 0.0f, null, 0, 126);
                float fD0 = n92Var.D0(1.5f);
                n92.M(n92Var, this.Z, 0L, (Float.floatToRawIntBits(Float.intBitsToFloat((int) (n92Var.b() & 4294967295L))) & 4294967295L) | (Float.floatToRawIntBits(n92Var.D0(3.0f)) << 32), (Float.floatToRawIntBits(fD0) << 32) | (Float.floatToRawIntBits(fD0) & 4294967295L), null, 0.0f, 242);
                return dj9.a;
            case 4:
                w69 w69Var = (w69) obj;
                w69Var.getClass();
                g76 g76VarK = a52.K(w69Var.e, w69Var.f, this.Y, this.Z);
                return w69.a(w69Var, null, null, null, 0, 0.0f, 0.0f, w69Var.g * ((Number) g76VarK.X).floatValue(), w69Var.h + ((Number) g76VarK.Y).floatValue(), 63);
            case 5:
                dm8 dm8Var = (dm8) obj;
                dm8Var.getClass();
                g76 g76VarK2 = a52.K(dm8Var.d, dm8Var.e, this.Y, this.Z);
                return dm8.a(dm8Var, null, 0.0f, 0.0f, dm8Var.f * ((Number) g76VarK2.X).floatValue(), dm8Var.g + ((Number) g76VarK2.Y).floatValue(), false, 159);
            default:
                pm7 pm7Var4 = (pm7) obj;
                pm7Var4.getClass();
                rm7VarZ0 = pm7Var4.z0("SELECT song.*, COUNT(play_event.id) AS plays, SUM(play_event.playedMs) AS ms FROM play_event JOIN song ON song.id = play_event.songId WHERE play_event.startedAt >= ? AND play_event.startedAt < ? GROUP BY play_event.songId ORDER BY ms DESC");
                try {
                    rm7VarZ0.g(1, j2);
                    rm7VarZ0.g(2, j);
                    int iD13 = d6.D(rm7VarZ0, "id");
                    int iD14 = d6.D(rm7VarZ0, "title");
                    int iD15 = d6.D(rm7VarZ0, "artistNames");
                    int iD16 = d6.D(rm7VarZ0, "artistIds");
                    int iD17 = d6.D(rm7VarZ0, "albumId");
                    int iD18 = d6.D(rm7VarZ0, "albumTitle");
                    int iD19 = d6.D(rm7VarZ0, "durationSec");
                    int iD20 = d6.D(rm7VarZ0, "thumbnailUrl");
                    int iD21 = d6.D(rm7VarZ0, "explicit");
                    int iD22 = d6.D(rm7VarZ0, "isVideo");
                    int iD23 = d6.D(rm7VarZ0, "likedAt");
                    int iD24 = d6.D(rm7VarZ0, "addedAt");
                    int iD25 = d6.D(rm7VarZ0, "playCount");
                    int iD26 = d6.D(rm7VarZ0, "totalPlayMs");
                    int iD27 = d6.D(rm7VarZ0, "lastPlayedAt");
                    int iD28 = d6.D(rm7VarZ0, "localUri");
                    int iD29 = d6.D(rm7VarZ0, "blocked");
                    int iD30 = d6.D(rm7VarZ0, "uploaded");
                    int iD31 = d6.D(rm7VarZ0, "episode");
                    int iD32 = d6.D(rm7VarZ0, "plays");
                    int i6 = iD26;
                    int iD33 = d6.D(rm7VarZ0, "ms");
                    int i7 = iD25;
                    ArrayList arrayList4 = new ArrayList();
                    while (rm7VarZ0.u0()) {
                        int i8 = iD24;
                        ArrayList arrayList5 = arrayList4;
                        int i9 = (int) rm7VarZ0.getLong(iD32);
                        long j3 = rm7VarZ0.getLong(iD33);
                        String strX = rm7VarZ0.X(iD13);
                        String strX2 = rm7VarZ0.X(iD14);
                        String strX3 = rm7VarZ0.X(iD15);
                        String strX4 = rm7VarZ0.X(iD16);
                        String strX5 = rm7VarZ0.isNull(iD17) ? null : rm7VarZ0.X(iD17);
                        String strX6 = rm7VarZ0.isNull(iD18) ? null : rm7VarZ0.X(iD18);
                        if (rm7VarZ0.isNull(iD19)) {
                            i = iD14;
                            i2 = iD15;
                            numValueOf = null;
                        } else {
                            i = iD14;
                            i2 = iD15;
                            numValueOf = Integer.valueOf((int) rm7VarZ0.getLong(iD19));
                        }
                        String strX7 = rm7VarZ0.isNull(iD20) ? null : rm7VarZ0.X(iD20);
                        boolean z = ((int) rm7VarZ0.getLong(iD21)) != 0;
                        int i10 = iD16;
                        boolean z2 = ((int) rm7VarZ0.getLong(iD22)) != 0;
                        Long lValueOf2 = rm7VarZ0.isNull(iD23) ? null : Long.valueOf(rm7VarZ0.getLong(iD23));
                        if (rm7VarZ0.isNull(i8)) {
                            lValueOf = null;
                            i3 = i8;
                            i5 = iD17;
                            i4 = i7;
                        } else {
                            lValueOf = Long.valueOf(rm7VarZ0.getLong(i8));
                            i3 = i8;
                            i4 = i7;
                            i5 = iD17;
                        }
                        int i11 = (int) rm7VarZ0.getLong(i4);
                        int i12 = i6;
                        long j4 = rm7VarZ0.getLong(i12);
                        int i13 = iD13;
                        int i14 = iD27;
                        Long lValueOf3 = rm7VarZ0.isNull(i14) ? null : Long.valueOf(rm7VarZ0.getLong(i14));
                        iD27 = i14;
                        int i15 = iD28;
                        String strX8 = rm7VarZ0.isNull(i15) ? null : rm7VarZ0.X(i15);
                        iD28 = i15;
                        int i16 = i4;
                        int i17 = iD29;
                        int i18 = iD30;
                        int i19 = iD31;
                        arrayList5.add(new kd8(new xb8(strX, strX2, strX3, strX4, strX5, strX6, numValueOf, strX7, z, z2, lValueOf2, lValueOf, i11, j4, lValueOf3, strX8, ((int) rm7VarZ0.getLong(i17)) != 0, ((int) rm7VarZ0.getLong(i18)) != 0, ((int) rm7VarZ0.getLong(i19)) != 0), i9, j3));
                        arrayList4 = arrayList5;
                        iD16 = i10;
                        iD29 = i17;
                        iD13 = i13;
                        iD17 = i5;
                        iD24 = i3;
                        i7 = i16;
                        iD31 = i19;
                        i6 = i12;
                        iD15 = i2;
                        iD30 = i18;
                        iD14 = i;
                    }
                    return arrayList4;
                } finally {
                }
        }
    }
}
