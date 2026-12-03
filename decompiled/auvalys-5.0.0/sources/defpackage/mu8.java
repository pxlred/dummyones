package defpackage;

import ai.onnxruntime.R;
import android.content.res.Resources;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import java.util.ArrayList;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class mu8 implements h13 {
    public final /* synthetic */ byte X;

    public /* synthetic */ mu8(byte b) {
        this.X = b;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x00b9  */
    @Override // defpackage.h13
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Exception {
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
        int iOffsetByCodePoints;
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        switch (b) {
            case 0:
                pm7 pm7Var = (pm7) obj;
                pm7Var.getClass();
                rm7VarZ0 = pm7Var.z0("SELECT * FROM play_event WHERE songId NOT LIKE 'local:%' ORDER BY startedAt");
                try {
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
                rm7VarZ0 = pm7Var2.z0("SELECT * FROM artist WHERE followedAt IS NOT NULL AND podcastChannel = 0");
                try {
                    int iD5 = d6.D(rm7VarZ0, "id");
                    int iD6 = d6.D(rm7VarZ0, "name");
                    int iD7 = d6.D(rm7VarZ0, "thumbnailUrl");
                    int iD8 = d6.D(rm7VarZ0, "isChannel");
                    int iD9 = d6.D(rm7VarZ0, "followedAt");
                    int iD10 = d6.D(rm7VarZ0, "updatedAt");
                    int iD11 = d6.D(rm7VarZ0, "podcastChannel");
                    ArrayList arrayList2 = new ArrayList();
                    while (rm7VarZ0.u0()) {
                        arrayList2.add(new bu(rm7VarZ0.X(iD5), rm7VarZ0.X(iD6), rm7VarZ0.isNull(iD7) ? null : rm7VarZ0.X(iD7), ((int) rm7VarZ0.getLong(iD8)) != 0, rm7VarZ0.isNull(iD9) ? null : Long.valueOf(rm7VarZ0.getLong(iD9)), rm7VarZ0.getLong(iD10), ((int) rm7VarZ0.getLong(iD11)) != 0));
                    }
                    return arrayList2;
                } finally {
                }
            case 2:
                pm7 pm7Var3 = (pm7) obj;
                pm7Var3.getClass();
                rm7VarZ0 = pm7Var3.z0("SELECT * FROM song WHERE likedAt IS NOT NULL AND id NOT LIKE 'local:%'");
                try {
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
                    ArrayList arrayList3 = new ArrayList();
                    while (rm7VarZ0.u0()) {
                        String strX3 = rm7VarZ0.X(iD12);
                        String strX4 = rm7VarZ0.X(iD13);
                        String strX5 = rm7VarZ0.X(iD14);
                        String strX6 = rm7VarZ0.X(iD15);
                        String strX7 = rm7VarZ0.isNull(iD16) ? null : rm7VarZ0.X(iD16);
                        String strX8 = rm7VarZ0.isNull(iD17) ? null : rm7VarZ0.X(iD17);
                        if (rm7VarZ0.isNull(iD18)) {
                            i = iD12;
                            i2 = iD16;
                            numValueOf = null;
                        } else {
                            i = iD12;
                            i2 = iD16;
                            numValueOf = Integer.valueOf((int) rm7VarZ0.getLong(iD18));
                        }
                        String strX9 = rm7VarZ0.isNull(iD19) ? null : rm7VarZ0.X(iD19);
                        boolean z = ((int) rm7VarZ0.getLong(iD20)) != 0;
                        boolean z2 = ((int) rm7VarZ0.getLong(iD21)) != 0;
                        Long lValueOf = rm7VarZ0.isNull(iD22) ? null : Long.valueOf(rm7VarZ0.getLong(iD22));
                        Long lValueOf2 = rm7VarZ0.isNull(iD23) ? null : Long.valueOf(rm7VarZ0.getLong(iD23));
                        int i7 = (int) rm7VarZ0.getLong(iD24);
                        long j = rm7VarZ0.getLong(iD25);
                        int i8 = iD26;
                        Long lValueOf3 = rm7VarZ0.isNull(i8) ? null : Long.valueOf(rm7VarZ0.getLong(i8));
                        int i9 = iD27;
                        if (rm7VarZ0.isNull(i9)) {
                            strX = null;
                            iD27 = i9;
                            i3 = iD15;
                        } else {
                            strX = rm7VarZ0.X(i9);
                            i3 = iD15;
                            iD27 = i9;
                        }
                        int i10 = iD28;
                        int i11 = iD29;
                        int i12 = iD14;
                        int i13 = iD30;
                        arrayList3.add(new xb8(strX3, strX4, strX5, strX6, strX7, strX8, numValueOf, strX9, z, z2, lValueOf, lValueOf2, i7, j, lValueOf3, strX, ((int) rm7VarZ0.getLong(i10)) != 0, ((int) rm7VarZ0.getLong(i11)) != 0, ((int) rm7VarZ0.getLong(i13)) != 0));
                        iD15 = i3;
                        iD26 = i8;
                        iD28 = i10;
                        iD14 = i12;
                        iD29 = i11;
                        iD30 = i13;
                        iD12 = i;
                        iD16 = i2;
                    }
                    return arrayList3;
                } finally {
                }
            case 3:
                pm7 pm7Var4 = (pm7) obj;
                pm7Var4.getClass();
                rm7VarZ0 = pm7Var4.z0("SELECT * FROM search_query ORDER BY usedAt DESC LIMIT ?");
                try {
                    rm7VarZ0.g(1, 100L);
                    int iD31 = d6.D(rm7VarZ0, "query");
                    int iD32 = d6.D(rm7VarZ0, "usedAt");
                    ArrayList arrayList4 = new ArrayList();
                    while (rm7VarZ0.u0()) {
                        arrayList4.add(new wr7(rm7VarZ0.X(iD31), rm7VarZ0.getLong(iD32)));
                    }
                    return arrayList4;
                } finally {
                }
            case 4:
                pm7 pm7Var5 = (pm7) obj;
                pm7Var5.getClass();
                rm7VarZ0 = pm7Var5.z0("SELECT * FROM song WHERE id NOT LIKE 'local:%' AND (likedAt IS NOT NULL OR id IN (SELECT songId FROM playlist_song) OR id IN (SELECT songId FROM play_event))");
                try {
                    int iD33 = d6.D(rm7VarZ0, "id");
                    int iD34 = d6.D(rm7VarZ0, "title");
                    int iD35 = d6.D(rm7VarZ0, "artistNames");
                    int iD36 = d6.D(rm7VarZ0, "artistIds");
                    int iD37 = d6.D(rm7VarZ0, "albumId");
                    int iD38 = d6.D(rm7VarZ0, "albumTitle");
                    int iD39 = d6.D(rm7VarZ0, "durationSec");
                    int iD40 = d6.D(rm7VarZ0, "thumbnailUrl");
                    int iD41 = d6.D(rm7VarZ0, "explicit");
                    int iD42 = d6.D(rm7VarZ0, "isVideo");
                    int iD43 = d6.D(rm7VarZ0, "likedAt");
                    int iD44 = d6.D(rm7VarZ0, "addedAt");
                    int iD45 = d6.D(rm7VarZ0, "playCount");
                    int iD46 = d6.D(rm7VarZ0, "totalPlayMs");
                    int iD47 = d6.D(rm7VarZ0, "lastPlayedAt");
                    int iD48 = d6.D(rm7VarZ0, "localUri");
                    int iD49 = d6.D(rm7VarZ0, "blocked");
                    int iD50 = d6.D(rm7VarZ0, "uploaded");
                    int iD51 = d6.D(rm7VarZ0, "episode");
                    ArrayList arrayList5 = new ArrayList();
                    while (rm7VarZ0.u0()) {
                        String strX10 = rm7VarZ0.X(iD33);
                        String strX11 = rm7VarZ0.X(iD34);
                        String strX12 = rm7VarZ0.X(iD35);
                        String strX13 = rm7VarZ0.X(iD36);
                        String strX14 = rm7VarZ0.isNull(iD37) ? null : rm7VarZ0.X(iD37);
                        String strX15 = rm7VarZ0.isNull(iD38) ? null : rm7VarZ0.X(iD38);
                        if (rm7VarZ0.isNull(iD39)) {
                            i4 = iD33;
                            i5 = iD37;
                            numValueOf2 = null;
                        } else {
                            i4 = iD33;
                            i5 = iD37;
                            numValueOf2 = Integer.valueOf((int) rm7VarZ0.getLong(iD39));
                        }
                        String strX16 = rm7VarZ0.isNull(iD40) ? null : rm7VarZ0.X(iD40);
                        boolean z3 = ((int) rm7VarZ0.getLong(iD41)) != 0;
                        boolean z4 = ((int) rm7VarZ0.getLong(iD42)) != 0;
                        Long lValueOf4 = rm7VarZ0.isNull(iD43) ? null : Long.valueOf(rm7VarZ0.getLong(iD43));
                        Long lValueOf5 = rm7VarZ0.isNull(iD44) ? null : Long.valueOf(rm7VarZ0.getLong(iD44));
                        int i14 = (int) rm7VarZ0.getLong(iD45);
                        long j2 = rm7VarZ0.getLong(iD46);
                        int i15 = iD47;
                        Long lValueOf6 = rm7VarZ0.isNull(i15) ? null : Long.valueOf(rm7VarZ0.getLong(i15));
                        int i16 = iD48;
                        if (rm7VarZ0.isNull(i16)) {
                            strX2 = null;
                            iD48 = i16;
                            i6 = iD36;
                        } else {
                            strX2 = rm7VarZ0.X(i16);
                            i6 = iD36;
                            iD48 = i16;
                        }
                        int i17 = iD49;
                        int i18 = iD50;
                        int i19 = iD35;
                        int i20 = iD51;
                        arrayList5.add(new xb8(strX10, strX11, strX12, strX13, strX14, strX15, numValueOf2, strX16, z3, z4, lValueOf4, lValueOf5, i14, j2, lValueOf6, strX2, ((int) rm7VarZ0.getLong(i17)) != 0, ((int) rm7VarZ0.getLong(i18)) != 0, ((int) rm7VarZ0.getLong(i20)) != 0));
                        iD36 = i6;
                        iD47 = i15;
                        iD49 = i17;
                        iD35 = i19;
                        iD50 = i18;
                        iD51 = i20;
                        iD33 = i4;
                        iD37 = i5;
                    }
                    return arrayList5;
                } finally {
                }
            case 5:
                pm7 pm7Var6 = (pm7) obj;
                pm7Var6.getClass();
                rm7VarZ0 = pm7Var6.z0("SELECT * FROM playlist");
                try {
                    int iD52 = d6.D(rm7VarZ0, "id");
                    int iD53 = d6.D(rm7VarZ0, "title");
                    int iD54 = d6.D(rm7VarZ0, "author");
                    int iD55 = d6.D(rm7VarZ0, "thumbnailUrl");
                    int iD56 = d6.D(rm7VarZ0, "remoteId");
                    int iD57 = d6.D(rm7VarZ0, "editable");
                    int iD58 = d6.D(rm7VarZ0, "pinned");
                    int iD59 = d6.D(rm7VarZ0, "createdAt");
                    int iD60 = d6.D(rm7VarZ0, "updatedAt");
                    int iD61 = d6.D(rm7VarZ0, "importedFrom");
                    int iD62 = d6.D(rm7VarZ0, "remoteSongCount");
                    ArrayList arrayList6 = new ArrayList();
                    while (rm7VarZ0.u0()) {
                        arrayList6.add(new fk6(rm7VarZ0.X(iD52), rm7VarZ0.X(iD53), rm7VarZ0.isNull(iD54) ? null : rm7VarZ0.X(iD54), rm7VarZ0.isNull(iD55) ? null : rm7VarZ0.X(iD55), rm7VarZ0.isNull(iD56) ? null : rm7VarZ0.X(iD56), ((int) rm7VarZ0.getLong(iD57)) != 0, ((int) rm7VarZ0.getLong(iD58)) != 0, rm7VarZ0.getLong(iD59), rm7VarZ0.getLong(iD60), rm7VarZ0.isNull(iD61) ? null : rm7VarZ0.X(iD61), rm7VarZ0.isNull(iD62) ? null : Integer.valueOf((int) rm7VarZ0.getLong(iD62))));
                    }
                    return arrayList6;
                } finally {
                }
            case 6:
                w86 w86Var = (w86) obj;
                w86Var.getClass();
                Float fValueOf = Float.valueOf(4.0f);
                g76 g76Var = new g76(fValueOf, fValueOf);
                Float fValueOf2 = Float.valueOf(14.0f);
                for (g76 g76Var2 : r55.Z(g76Var, new g76(fValueOf2, fValueOf), new g76(fValueOf, fValueOf2))) {
                    float fFloatValue = ((Number) g76Var2.X).floatValue();
                    float fFloatValue2 = ((Number) g76Var2.Y).floatValue();
                    float f = fFloatValue + 1.0f;
                    w86Var.j(f, fFloatValue2);
                    w86Var.f(fFloatValue + 5.0f);
                    w86Var.b(1.0f, 1.0f, false, true, 1.0f, 1.0f);
                    w86Var.m(fFloatValue2 + 5.0f);
                    w86Var.b(1.0f, 1.0f, false, true, -1.0f, 1.0f);
                    w86Var.f(f);
                    w86Var.b(1.0f, 1.0f, false, true, -1.0f, -1.0f);
                    w86Var.m(fFloatValue2 + 1.0f);
                    w86Var.b(1.0f, 1.0f, false, true, 1.0f, -1.0f);
                    w86Var.c();
                }
                w86Var.j(14.5f, 14.5f);
                w86Var.f(16.5f);
                w86Var.j(19.5f, 14.5f);
                w86Var.m(16.5f);
                w86Var.j(14.5f, 19.5f);
                w86Var.f(19.5f);
                w86Var.j(17.0f, 17.0f);
                w86Var.m(17.1f);
                return dj9Var;
            case 7:
                w86 w86Var2 = (w86) obj;
                w86Var2.getClass();
                w86Var2.j(9.0f, 4.5f);
                w86Var2.f(15.0f);
                w86Var2.m(6.5f);
                w86Var2.f(9.0f);
                w86Var2.c();
                w86Var2.j(15.0f, 5.5f);
                w86Var2.f(17.0f);
                w86Var2.b(1.5f, 1.5f, false, true, 1.5f, 1.5f);
                w86Var2.m(18.5f);
                w86Var2.b(1.5f, 1.5f, false, true, -1.5f, 1.5f);
                w86Var2.f(7.0f);
                w86Var2.b(1.5f, 1.5f, false, true, -1.5f, -1.5f);
                w86Var2.m(7.0f);
                w86Var2.b(1.5f, 1.5f, false, true, 1.5f, -1.5f);
                fo0.x(w86Var2, 9.0f, 9.0f, 11.0f, 15.0f);
                w86Var2.j(9.0f, 14.5f);
                w86Var2.f(13.0f);
                return dj9Var;
            case 8:
                w86 w86Var3 = (w86) obj;
                um2.w(w86Var3, 9.5f, 5.0f, 19.5f);
                w86Var3.b(1.5f, 1.5f, false, true, 1.5f, 1.5f);
                w86Var3.m(13.0f);
                w86Var3.b(1.5f, 1.5f, false, true, -1.5f, 1.5f);
                w86Var3.f(12.5f);
                w86Var3.j(15.5f, 14.5f);
                w86Var3.m(18.5f);
                w86Var3.j(13.0f, 18.5f);
                fo0.x(w86Var3, 18.0f, 4.5f, 9.0f, 8.5f);
                w86Var3.b(1.2f, 1.2f, false, true, 1.2f, 1.2f);
                w86Var3.m(18.8f);
                w86Var3.b(1.2f, 1.2f, false, true, -1.2f, 1.2f);
                w86Var3.f(4.5f);
                w86Var3.b(1.2f, 1.2f, false, true, -1.2f, -1.2f);
                w86Var3.m(10.2f);
                w86Var3.b(1.2f, 1.2f, false, true, 1.2f, -1.2f);
                w86Var3.c();
                w86Var3.j(6.0f, 17.5f);
                w86Var3.f(7.0f);
                return dj9Var;
            case 9:
                a34 a34Var = (a34) obj;
                a34Var.getClass();
                a34Var.c = true;
                return dj9Var;
            case DictionaryEntry.BASE_FORM /* 10 */:
                ((Resources) obj).getClass();
                return Boolean.TRUE;
            case DictionaryEntry.READING /* 11 */:
                Resources resources = (Resources) obj;
                resources.getClass();
                return Boolean.valueOf((resources.getConfiguration().uiMode & 48) == 32);
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                ((Float) obj).getClass();
                return dj9Var;
            case 13:
                a34 a34Var2 = (a34) obj;
                a34Var2.getClass();
                a34Var2.c = true;
                a34Var2.b = false;
                a34Var2.a = false;
                a34Var2.d = false;
                return dj9Var;
            case 14:
                gb8 gb8Var = (gb8) obj;
                gb8Var.getClass();
                int iB = R.string.temu_err_code;
                gb8 gb8Var2 = gb8.j0;
                if (gb8Var != gb8Var2) {
                    if (gb8Var != gb8Var2) {
                        gb8 gb8Var3 = gb8.i0;
                    }
                    if (gb8Var == gb8.k0) {
                        iB = R.string.temu_err_full;
                    } else if (gb8Var == gb8.l0) {
                        iB = R.string.temu_err_too_many;
                    } else if (gb8Var != gb8.Z) {
                        iB = ua8.b(gb8Var);
                    }
                }
                return Integer.valueOf(iB);
            case 15:
                h19 h19Var = (h19) obj;
                h19Var.getClass();
                return Long.valueOf(h19Var.c);
            case 16:
                h19 h19Var2 = (h19) obj;
                h19Var2.getClass();
                return h19Var2.a;
            case 17:
                h19 h19Var3 = (h19) obj;
                h19Var3.getClass();
                String str = h19Var3.a;
                Long l = h19Var3.d;
                return str + ":" + (l != null ? l.longValue() : 0L);
            case 18:
                a34 a34Var3 = (a34) obj;
                a34Var3.getClass();
                a34Var3.c = true;
                a34Var3.b = false;
                a34Var3.e = true;
                return dj9Var;
            case 19:
                ((im1) obj).getClass();
                return new g06();
            case 20:
                String str2 = (String) obj;
                str2.getClass();
                oa8 oa8Var = oa8.a;
                return Boolean.valueOf(oa8.c(str2) != null);
            case 21:
                s09 s09Var = (s09) obj;
                s09Var.getClass();
                return s09Var.a;
            case 22:
                ((im1) obj).getClass();
                return new g06();
            case 23:
                ((Integer) obj).intValue();
                return u49.a;
            case 24:
                return dj9Var;
            case 25:
                p59 p59Var = (p59) obj;
                String str3 = p59Var.g.Y;
                long j3 = p59Var.f;
                int i21 = q79.c;
                int i22 = (int) (j3 & 4294967295L);
                if (i22 > 0) {
                    qd2 qd2VarJ = c0a.j();
                    if (qd2VarJ == null) {
                        iOffsetByCodePoints = i22 <= 0 ? -1 : Character.offsetByCodePoints(str3, i22, -1);
                    } else {
                        int iB2 = qd2VarJ.b(str3, i22 - 1);
                        if (iB2 >= 0) {
                            iOffsetByCodePoints = iB2;
                        } else if (i22 > 0) {
                            iOffsetByCodePoints = Character.offsetByCodePoints(str3, i22, -1);
                        }
                    }
                }
                if (iOffsetByCodePoints == -1) {
                    return null;
                }
                return new l02(((int) (p59Var.f & 4294967295L)) - iOffsetByCodePoints, 0);
            case 26:
                p59 p59Var2 = (p59) obj;
                String str4 = p59Var2.g.Y;
                long j4 = p59Var2.f;
                int i23 = q79.c;
                int iF = c0a.f((int) (j4 & 4294967295L), str4);
                if (iF != -1) {
                    return new l02(0, iF - ((int) (p59Var2.f & 4294967295L)));
                }
                return null;
            case 27:
                p59 p59Var3 = (p59) obj;
                Integer numE = p59Var3.e();
                if (numE == null) {
                    return null;
                }
                int iIntValue = numE.intValue();
                long j5 = p59Var3.f;
                int i24 = q79.c;
                return new l02(((int) (j5 & 4294967295L)) - iIntValue, 0);
            case 28:
                p59 p59Var4 = (p59) obj;
                Integer numD = p59Var4.d();
                if (numD == null) {
                    return null;
                }
                int iIntValue2 = numD.intValue();
                long j6 = p59Var4.f;
                int i25 = q79.c;
                return new l02(0, iIntValue2 - ((int) (j6 & 4294967295L)));
            default:
                p59 p59Var5 = (p59) obj;
                Integer numC = p59Var5.c();
                if (numC == null) {
                    return null;
                }
                int iIntValue3 = numC.intValue();
                long j7 = p59Var5.f;
                int i26 = q79.c;
                return new l02(((int) (j7 & 4294967295L)) - iIntValue3, 0);
        }
    }
}
