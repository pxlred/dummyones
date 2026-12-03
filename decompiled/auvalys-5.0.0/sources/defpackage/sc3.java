package defpackage;

import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class sc3 implements h13 {
    public final /* synthetic */ byte X;

    public /* synthetic */ sc3(ad7 ad7Var) {
        this.X = (byte) 17;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) throws Exception {
        String strConcat;
        rm7 rm7VarZ0;
        int i;
        int i2;
        Integer numValueOf;
        String strX;
        int i3;
        int i4;
        int i5;
        Integer numValueOf2;
        String strX2;
        int i6;
        int i7;
        int i8;
        Integer numValueOf3;
        String strX3;
        int i9;
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        Long lValueOf = null;
        switch (b) {
            case 0:
                return Boolean.valueOf(((oc9) obj).k);
            case 1:
                oc9 oc9Var = (oc9) obj;
                ad adVar = oc9Var.d;
                if (adVar == null || (strConcat = adVar.b) == null) {
                    return null;
                }
                if (!zp8.N(strConcat, "MPSP", false)) {
                    strConcat = "MPSP".concat(rp8.m0(strConcat, "VL"));
                }
                return new nj6(strConcat, adVar.a, (fv) i81.L0(oc9Var.c), oc9Var.f, (String) null, true, (Integer) null, 80);
            case 2:
                return ((nj6) obj).a;
            case 3:
                pm7 pm7Var = (pm7) obj;
                pm7Var.getClass();
                rm7VarZ0 = pm7Var.z0("SELECT MAX(id) FROM play_event");
                try {
                    if (rm7VarZ0.u0() && !rm7VarZ0.isNull(0)) {
                        lValueOf = Long.valueOf(rm7VarZ0.getLong(0));
                    }
                    return lValueOf;
                } finally {
                }
            case 4:
                pm7 pm7Var2 = (pm7) obj;
                pm7Var2.getClass();
                rm7VarZ0 = pm7Var2.z0("SELECT songId, relatedId FROM related_song ORDER BY songId, position");
                try {
                    ArrayList arrayList = new ArrayList();
                    while (rm7VarZ0.u0()) {
                        arrayList.add(new ud7(rm7VarZ0.X(0), rm7VarZ0.X(1)));
                    }
                    return arrayList;
                } finally {
                }
            case 5:
                pm7 pm7Var3 = (pm7) obj;
                pm7Var3.getClass();
                rm7VarZ0 = pm7Var3.z0("SELECT * FROM podcast WHERE savedAt IS NOT NULL ORDER BY savedAt DESC LIMIT ?");
                try {
                    rm7VarZ0.g(1, 30L);
                    int iD = d6.D(rm7VarZ0, "id");
                    int iD2 = d6.D(rm7VarZ0, "title");
                    int iD3 = d6.D(rm7VarZ0, "author");
                    int iD4 = d6.D(rm7VarZ0, "thumbnailUrl");
                    int iD5 = d6.D(rm7VarZ0, "channelId");
                    int iD6 = d6.D(rm7VarZ0, "savedAt");
                    int iD7 = d6.D(rm7VarZ0, "updatedAt");
                    int iD8 = d6.D(rm7VarZ0, "episodeCount");
                    ArrayList arrayList2 = new ArrayList();
                    while (rm7VarZ0.u0()) {
                        arrayList2.add(new wm6(rm7VarZ0.X(iD), rm7VarZ0.X(iD2), rm7VarZ0.isNull(iD3) ? null : rm7VarZ0.X(iD3), rm7VarZ0.isNull(iD4) ? null : rm7VarZ0.X(iD4), rm7VarZ0.isNull(iD5) ? null : rm7VarZ0.X(iD5), rm7VarZ0.isNull(iD6) ? null : Long.valueOf(rm7VarZ0.getLong(iD6)), rm7VarZ0.getLong(iD7), rm7VarZ0.isNull(iD8) ? null : Integer.valueOf((int) rm7VarZ0.getLong(iD8))));
                    }
                    return arrayList2;
                } finally {
                }
            case 6:
                pm7 pm7Var4 = (pm7) obj;
                pm7Var4.getClass();
                rm7VarZ0 = pm7Var4.z0("SELECT * FROM song WHERE likedAt IS NOT NULL AND blocked = 0 AND id NOT LIKE 'local:%' ORDER BY RANDOM() LIMIT ?");
                try {
                    rm7VarZ0.g(1, 5L);
                    int iD9 = d6.D(rm7VarZ0, "id");
                    int iD10 = d6.D(rm7VarZ0, "title");
                    int iD11 = d6.D(rm7VarZ0, "artistNames");
                    int iD12 = d6.D(rm7VarZ0, "artistIds");
                    int iD13 = d6.D(rm7VarZ0, "albumId");
                    int iD14 = d6.D(rm7VarZ0, "albumTitle");
                    int iD15 = d6.D(rm7VarZ0, "durationSec");
                    int iD16 = d6.D(rm7VarZ0, "thumbnailUrl");
                    int iD17 = d6.D(rm7VarZ0, "explicit");
                    int iD18 = d6.D(rm7VarZ0, "isVideo");
                    int iD19 = d6.D(rm7VarZ0, "likedAt");
                    int iD20 = d6.D(rm7VarZ0, "addedAt");
                    int iD21 = d6.D(rm7VarZ0, "playCount");
                    int iD22 = d6.D(rm7VarZ0, "totalPlayMs");
                    int iD23 = d6.D(rm7VarZ0, "lastPlayedAt");
                    int iD24 = d6.D(rm7VarZ0, "localUri");
                    int iD25 = d6.D(rm7VarZ0, "blocked");
                    int iD26 = d6.D(rm7VarZ0, "uploaded");
                    int iD27 = d6.D(rm7VarZ0, "episode");
                    ArrayList arrayList3 = new ArrayList();
                    while (rm7VarZ0.u0()) {
                        String strX4 = rm7VarZ0.X(iD9);
                        String strX5 = rm7VarZ0.X(iD10);
                        String strX6 = rm7VarZ0.X(iD11);
                        String strX7 = rm7VarZ0.X(iD12);
                        String strX8 = rm7VarZ0.isNull(iD13) ? null : rm7VarZ0.X(iD13);
                        String strX9 = rm7VarZ0.isNull(iD14) ? null : rm7VarZ0.X(iD14);
                        if (rm7VarZ0.isNull(iD15)) {
                            i = iD10;
                            i2 = iD11;
                            numValueOf = null;
                        } else {
                            i = iD10;
                            i2 = iD11;
                            numValueOf = Integer.valueOf((int) rm7VarZ0.getLong(iD15));
                        }
                        String strX10 = rm7VarZ0.isNull(iD16) ? null : rm7VarZ0.X(iD16);
                        boolean z = ((int) rm7VarZ0.getLong(iD17)) != 0;
                        boolean z2 = ((int) rm7VarZ0.getLong(iD18)) != 0;
                        Long lValueOf2 = rm7VarZ0.isNull(iD19) ? null : Long.valueOf(rm7VarZ0.getLong(iD19));
                        Long lValueOf3 = rm7VarZ0.isNull(iD20) ? null : Long.valueOf(rm7VarZ0.getLong(iD20));
                        int i10 = (int) rm7VarZ0.getLong(iD21);
                        long j = rm7VarZ0.getLong(iD22);
                        int i11 = iD23;
                        Long lValueOf4 = rm7VarZ0.isNull(i11) ? null : Long.valueOf(rm7VarZ0.getLong(i11));
                        int i12 = iD16;
                        int i13 = iD24;
                        if (rm7VarZ0.isNull(i13)) {
                            strX = null;
                            iD24 = i13;
                            i3 = i10;
                        } else {
                            strX = rm7VarZ0.X(i13);
                            i3 = i10;
                            iD24 = i13;
                        }
                        int i14 = iD25;
                        boolean z3 = ((int) rm7VarZ0.getLong(i14)) != 0;
                        int i15 = iD9;
                        int i16 = iD26;
                        int i17 = iD27;
                        arrayList3.add(new xb8(strX4, strX5, strX6, strX7, strX8, strX9, numValueOf, strX10, z, z2, lValueOf2, lValueOf3, i3, j, lValueOf4, strX, z3, ((int) rm7VarZ0.getLong(i16)) != 0, ((int) rm7VarZ0.getLong(i17)) != 0));
                        iD16 = i12;
                        iD23 = i11;
                        iD25 = i14;
                        iD26 = i16;
                        iD9 = i15;
                        iD27 = i17;
                        iD10 = i;
                        iD11 = i2;
                    }
                    return arrayList3;
                } finally {
                }
            case 7:
                pm7 pm7Var5 = (pm7) obj;
                pm7Var5.getClass();
                rm7VarZ0 = pm7Var5.z0("SELECT id FROM song WHERE totalPlayMs > 0 AND blocked = 0 AND id NOT LIKE 'local:%' ORDER BY totalPlayMs DESC LIMIT ?");
                try {
                    rm7VarZ0.g(1, 10L);
                    ArrayList arrayList4 = new ArrayList();
                    while (rm7VarZ0.u0()) {
                        arrayList4.add(rm7VarZ0.X(0));
                    }
                    return arrayList4;
                } finally {
                }
            case 8:
                pm7 pm7Var6 = (pm7) obj;
                pm7Var6.getClass();
                rm7VarZ0 = pm7Var6.z0("SELECT songId FROM download WHERE state = 'DONE'");
                try {
                    ArrayList arrayList5 = new ArrayList();
                    while (rm7VarZ0.u0()) {
                        arrayList5.add(rm7VarZ0.X(0));
                    }
                    return arrayList5;
                } finally {
                }
            case 9:
                pm7 pm7Var7 = (pm7) obj;
                pm7Var7.getClass();
                rm7VarZ0 = pm7Var7.z0("SELECT id FROM song WHERE addedAt IS NOT NULL");
                try {
                    ArrayList arrayList6 = new ArrayList();
                    while (rm7VarZ0.u0()) {
                        arrayList6.add(rm7VarZ0.X(0));
                    }
                    return arrayList6;
                } finally {
                }
            case DictionaryEntry.BASE_FORM /* 10 */:
                pm7 pm7Var8 = (pm7) obj;
                pm7Var8.getClass();
                rm7VarZ0 = pm7Var8.z0("SELECT * FROM song WHERE blocked = 0 AND id IN (SELECT songId FROM play_event GROUP BY songId ORDER BY MAX(startedAt) DESC LIMIT ?) ORDER BY (SELECT MAX(startedAt) FROM play_event WHERE play_event.songId = song.id) DESC");
                try {
                    rm7VarZ0.g(1, 12L);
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
                    int iD44 = d6.D(rm7VarZ0, "blocked");
                    int iD45 = d6.D(rm7VarZ0, "uploaded");
                    int iD46 = d6.D(rm7VarZ0, "episode");
                    ArrayList arrayList7 = new ArrayList();
                    while (rm7VarZ0.u0()) {
                        String strX11 = rm7VarZ0.X(iD28);
                        String strX12 = rm7VarZ0.X(iD29);
                        String strX13 = rm7VarZ0.X(iD30);
                        String strX14 = rm7VarZ0.X(iD31);
                        String strX15 = rm7VarZ0.isNull(iD32) ? null : rm7VarZ0.X(iD32);
                        String strX16 = rm7VarZ0.isNull(iD33) ? null : rm7VarZ0.X(iD33);
                        if (rm7VarZ0.isNull(iD34)) {
                            i4 = iD29;
                            i5 = iD30;
                            numValueOf2 = null;
                        } else {
                            i4 = iD29;
                            i5 = iD30;
                            numValueOf2 = Integer.valueOf((int) rm7VarZ0.getLong(iD34));
                        }
                        String strX17 = rm7VarZ0.isNull(iD35) ? null : rm7VarZ0.X(iD35);
                        boolean z4 = ((int) rm7VarZ0.getLong(iD36)) != 0;
                        boolean z5 = ((int) rm7VarZ0.getLong(iD37)) != 0;
                        Long lValueOf5 = rm7VarZ0.isNull(iD38) ? null : Long.valueOf(rm7VarZ0.getLong(iD38));
                        Long lValueOf6 = rm7VarZ0.isNull(iD39) ? null : Long.valueOf(rm7VarZ0.getLong(iD39));
                        int i18 = (int) rm7VarZ0.getLong(iD40);
                        long j2 = rm7VarZ0.getLong(iD41);
                        int i19 = iD42;
                        Long lValueOf7 = rm7VarZ0.isNull(i19) ? null : Long.valueOf(rm7VarZ0.getLong(i19));
                        int i20 = iD35;
                        int i21 = iD43;
                        if (rm7VarZ0.isNull(i21)) {
                            strX2 = null;
                            iD43 = i21;
                            i6 = i18;
                        } else {
                            strX2 = rm7VarZ0.X(i21);
                            i6 = i18;
                            iD43 = i21;
                        }
                        int i22 = iD44;
                        boolean z6 = ((int) rm7VarZ0.getLong(i22)) != 0;
                        int i23 = iD28;
                        int i24 = iD45;
                        int i25 = iD46;
                        arrayList7.add(new xb8(strX11, strX12, strX13, strX14, strX15, strX16, numValueOf2, strX17, z4, z5, lValueOf5, lValueOf6, i6, j2, lValueOf7, strX2, z6, ((int) rm7VarZ0.getLong(i24)) != 0, ((int) rm7VarZ0.getLong(i25)) != 0));
                        iD35 = i20;
                        iD42 = i19;
                        iD44 = i22;
                        iD45 = i24;
                        iD28 = i23;
                        iD46 = i25;
                        iD29 = i4;
                        iD30 = i5;
                    }
                    return arrayList7;
                } finally {
                }
            case DictionaryEntry.READING /* 11 */:
                pm7 pm7Var9 = (pm7) obj;
                pm7Var9.getClass();
                rm7VarZ0 = pm7Var9.z0("SELECT id FROM song WHERE likedAt IS NOT NULL");
                try {
                    ArrayList arrayList8 = new ArrayList();
                    while (rm7VarZ0.u0()) {
                        arrayList8.add(rm7VarZ0.X(0));
                    }
                    return arrayList8;
                } finally {
                }
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                pm7 pm7Var10 = (pm7) obj;
                pm7Var10.getClass();
                rm7VarZ0 = pm7Var10.z0("SELECT song.* FROM song JOIN song_remote ON song_remote.songId = song.id WHERE song_remote.laterAt IS NOT NULL ORDER BY song_remote.laterAt DESC LIMIT ?");
                try {
                    rm7VarZ0.g(1, 50L);
                    int iD47 = d6.D(rm7VarZ0, "id");
                    int iD48 = d6.D(rm7VarZ0, "title");
                    int iD49 = d6.D(rm7VarZ0, "artistNames");
                    int iD50 = d6.D(rm7VarZ0, "artistIds");
                    int iD51 = d6.D(rm7VarZ0, "albumId");
                    int iD52 = d6.D(rm7VarZ0, "albumTitle");
                    int iD53 = d6.D(rm7VarZ0, "durationSec");
                    int iD54 = d6.D(rm7VarZ0, "thumbnailUrl");
                    int iD55 = d6.D(rm7VarZ0, "explicit");
                    int iD56 = d6.D(rm7VarZ0, "isVideo");
                    int iD57 = d6.D(rm7VarZ0, "likedAt");
                    int iD58 = d6.D(rm7VarZ0, "addedAt");
                    int iD59 = d6.D(rm7VarZ0, "playCount");
                    int iD60 = d6.D(rm7VarZ0, "totalPlayMs");
                    int iD61 = d6.D(rm7VarZ0, "lastPlayedAt");
                    int iD62 = d6.D(rm7VarZ0, "localUri");
                    int iD63 = d6.D(rm7VarZ0, "blocked");
                    int iD64 = d6.D(rm7VarZ0, "uploaded");
                    int iD65 = d6.D(rm7VarZ0, "episode");
                    ArrayList arrayList9 = new ArrayList();
                    while (rm7VarZ0.u0()) {
                        String strX18 = rm7VarZ0.X(iD47);
                        String strX19 = rm7VarZ0.X(iD48);
                        String strX20 = rm7VarZ0.X(iD49);
                        String strX21 = rm7VarZ0.X(iD50);
                        String strX22 = rm7VarZ0.isNull(iD51) ? null : rm7VarZ0.X(iD51);
                        String strX23 = rm7VarZ0.isNull(iD52) ? null : rm7VarZ0.X(iD52);
                        if (rm7VarZ0.isNull(iD53)) {
                            i7 = iD48;
                            i8 = iD49;
                            numValueOf3 = null;
                        } else {
                            i7 = iD48;
                            i8 = iD49;
                            numValueOf3 = Integer.valueOf((int) rm7VarZ0.getLong(iD53));
                        }
                        String strX24 = rm7VarZ0.isNull(iD54) ? null : rm7VarZ0.X(iD54);
                        boolean z7 = ((int) rm7VarZ0.getLong(iD55)) != 0;
                        boolean z8 = ((int) rm7VarZ0.getLong(iD56)) != 0;
                        Long lValueOf8 = rm7VarZ0.isNull(iD57) ? null : Long.valueOf(rm7VarZ0.getLong(iD57));
                        Long lValueOf9 = rm7VarZ0.isNull(iD58) ? null : Long.valueOf(rm7VarZ0.getLong(iD58));
                        int i26 = (int) rm7VarZ0.getLong(iD59);
                        long j3 = rm7VarZ0.getLong(iD60);
                        int i27 = iD61;
                        Long lValueOf10 = rm7VarZ0.isNull(i27) ? null : Long.valueOf(rm7VarZ0.getLong(i27));
                        int i28 = iD54;
                        int i29 = iD62;
                        if (rm7VarZ0.isNull(i29)) {
                            strX3 = null;
                            iD62 = i29;
                            i9 = i26;
                        } else {
                            strX3 = rm7VarZ0.X(i29);
                            i9 = i26;
                            iD62 = i29;
                        }
                        int i30 = iD63;
                        boolean z9 = ((int) rm7VarZ0.getLong(i30)) != 0;
                        int i31 = iD47;
                        int i32 = iD64;
                        int i33 = iD65;
                        arrayList9.add(new xb8(strX18, strX19, strX20, strX21, strX22, strX23, numValueOf3, strX24, z7, z8, lValueOf8, lValueOf9, i9, j3, lValueOf10, strX3, z9, ((int) rm7VarZ0.getLong(i32)) != 0, ((int) rm7VarZ0.getLong(i33)) != 0));
                        iD54 = i28;
                        iD61 = i27;
                        iD63 = i30;
                        iD64 = i32;
                        iD47 = i31;
                        iD65 = i33;
                        iD48 = i7;
                        iD49 = i8;
                    }
                    return arrayList9;
                } finally {
                }
            case 13:
                return u06.k(((Integer) obj).intValue(), "feature:");
            case 14:
                ((Integer) obj).getClass();
                return "feature";
            case 15:
                rs7 rs7Var = (rs7) obj;
                rs7Var.getClass();
                return rs7Var.a;
            case 16:
                rs7 rs7Var2 = (rs7) obj;
                rs7Var2.getClass();
                return rs7Var2.b;
            case 17:
                ((ef3) obj).getClass();
                return Boolean.TRUE;
            case 18:
                return dj9Var;
            case 19:
                ((k42) obj).getClass();
                return new ik((byte) 7);
            case 20:
                a34 a34Var = (a34) obj;
                a34Var.getClass();
                a34Var.c = true;
                return dj9Var;
            case 21:
                ((y34) obj).getClass();
                return dj9Var;
            case 22:
                Byte b2 = (Byte) obj;
                b2.byteValue();
                return String.format("%02x", Arrays.copyOf(new Object[]{b2}, 1));
            case 23:
                return Boolean.valueOf(((Character) obj).charValue() == '-');
            case 24:
                return Boolean.valueOf(((Character) obj).charValue() == '-');
            case 25:
                char cCharValue = ((Character) obj).charValue();
                return Boolean.valueOf(cCharValue == 'T' || cCharValue == 't');
            case 26:
                return Boolean.valueOf(((Character) obj).charValue() == ':');
            case 27:
                return Boolean.valueOf(((Character) obj).charValue() == ':');
            case 28:
                char cCharValue2 = ((Character) obj).charValue();
                return Boolean.valueOf('0' <= cCharValue2 && cCharValue2 < ':');
            default:
                return null;
        }
    }

    public /* synthetic */ sc3(byte b) {
        this.X = b;
    }
}
