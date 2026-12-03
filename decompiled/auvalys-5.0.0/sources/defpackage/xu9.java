package defpackage;

import ai.onnxruntime.R;
import android.content.Context;
import android.widget.FrameLayout;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import java.util.ArrayList;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class xu9 implements h13 {
    public final /* synthetic */ byte X;

    public /* synthetic */ xu9(byte b) {
        this.X = b;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        av9 av9Var;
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
        byte b = this.X;
        Long lValueOf = null;
        dj9 dj9Var = dj9.a;
        switch (b) {
            case 0:
                return new yu9((Context) obj);
            case 1:
                return new bv9((Context) obj);
            case 2:
                bv9 bv9Var = (bv9) obj;
                cv9 attachedState = bv9Var.getAttachedState();
                if (attachedState != null && (av9Var = attachedState.g) != null && !av9Var.c) {
                    av9Var.a.b();
                    av9Var.b.c();
                    av9Var.c = true;
                }
                bv9Var.setAttachedState(null);
                return dj9Var;
            case 3:
                float fFloatValue = ((Float) obj).floatValue();
                return Float.valueOf((fFloatValue <= 0.1f || fFloatValue >= 0.95f) ? 0.0f : 1.0f);
            case 4:
                Context context = (Context) obj;
                context.getClass();
                return new FrameLayout(context);
            case 5:
                return ((f0a) obj).g;
            case 6:
                return ((f0a) obj).b;
            case 7:
                return ((f0a) obj).f;
            case 8:
                return ((f0a) obj).c;
            case 9:
                return ((f0a) obj).e;
            case DictionaryEntry.BASE_FORM /* 10 */:
                n0a n0aVar = (n0a) obj;
                n0aVar.getClass();
                return n0aVar;
            case DictionaryEntry.READING /* 11 */:
                pm7 pm7Var = (pm7) obj;
                pm7Var.getClass();
                rm7VarZ0 = pm7Var.z0("SELECT * FROM song WHERE totalPlayMs > 0 AND (title LIKE '%' || ? || '%' OR artistNames LIKE '%' || ? || '%') ORDER BY totalPlayMs DESC LIMIT ?");
                try {
                    rm7VarZ0.C(1, "");
                    rm7VarZ0.C(2, "");
                    rm7VarZ0.g(3, 100L);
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
                        String strX3 = rm7VarZ0.X(iD);
                        String strX4 = rm7VarZ0.X(iD2);
                        String strX5 = rm7VarZ0.X(iD3);
                        String strX6 = rm7VarZ0.X(iD4);
                        String strX7 = rm7VarZ0.isNull(iD5) ? null : rm7VarZ0.X(iD5);
                        String strX8 = rm7VarZ0.isNull(iD6) ? null : rm7VarZ0.X(iD6);
                        if (rm7VarZ0.isNull(iD7)) {
                            i = iD5;
                            i2 = iD4;
                            numValueOf = null;
                        } else {
                            i = iD5;
                            i2 = iD4;
                            numValueOf = Integer.valueOf((int) rm7VarZ0.getLong(iD7));
                        }
                        String strX9 = rm7VarZ0.isNull(iD8) ? null : rm7VarZ0.X(iD8);
                        boolean z = ((int) rm7VarZ0.getLong(iD9)) != 0;
                        boolean z2 = ((int) rm7VarZ0.getLong(iD10)) != 0;
                        Long lValueOf2 = rm7VarZ0.isNull(iD11) ? null : Long.valueOf(rm7VarZ0.getLong(iD11));
                        Long lValueOf3 = rm7VarZ0.isNull(iD12) ? null : Long.valueOf(rm7VarZ0.getLong(iD12));
                        int i8 = (int) rm7VarZ0.getLong(iD13);
                        long j = rm7VarZ0.getLong(iD14);
                        int i9 = iD15;
                        Long lValueOf4 = rm7VarZ0.isNull(i9) ? null : Long.valueOf(rm7VarZ0.getLong(i9));
                        int i10 = iD8;
                        int i11 = iD16;
                        if (rm7VarZ0.isNull(i11)) {
                            strX = null;
                            iD16 = i11;
                            i3 = i8;
                        } else {
                            strX = rm7VarZ0.X(i11);
                            i3 = i8;
                            iD16 = i11;
                        }
                        int i12 = iD17;
                        boolean z3 = ((int) rm7VarZ0.getLong(i12)) != 0;
                        int i13 = iD;
                        int i14 = iD18;
                        int i15 = iD19;
                        arrayList.add(new xb8(strX3, strX4, strX5, strX6, strX7, strX8, numValueOf, strX9, z, z2, lValueOf2, lValueOf3, i3, j, lValueOf4, strX, z3, ((int) rm7VarZ0.getLong(i14)) != 0, ((int) rm7VarZ0.getLong(i15)) != 0));
                        iD8 = i10;
                        iD15 = i9;
                        iD17 = i12;
                        iD18 = i14;
                        iD = i13;
                        iD19 = i15;
                        iD4 = i2;
                        iD5 = i;
                    }
                    return arrayList;
                } finally {
                }
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                pm7 pm7Var2 = (pm7) obj;
                pm7Var2.getClass();
                try {
                    pm7Var2.z0("UPDATE song SET totalPlayMs = 0, playCount = 0, lastPlayedAt = NULL WHERE totalPlayMs != 0 OR playCount != 0 OR lastPlayedAt IS NOT NULL").u0();
                    return dj9Var;
                } finally {
                }
            case 13:
                pm7 pm7Var3 = (pm7) obj;
                pm7Var3.getClass();
                try {
                    pm7Var3.z0("DELETE FROM play_event").u0();
                    return dj9Var;
                } finally {
                }
            case 14:
                pm7 pm7Var4 = (pm7) obj;
                pm7Var4.getClass();
                rm7VarZ0 = pm7Var4.z0("SELECT COUNT(*) FROM playlist WHERE id IN ('auto:weekly_most', 'auto:monthly_most')");
                try {
                    int i16 = rm7VarZ0.u0() ? (int) rm7VarZ0.getLong(0) : 0;
                    rm7VarZ0.close();
                    return Integer.valueOf(i16);
                } finally {
                }
            case 15:
                pm7 pm7Var5 = (pm7) obj;
                pm7Var5.getClass();
                rm7VarZ0 = pm7Var5.z0("SELECT play_event.id AS eventId, play_event.startedAt AS startedAt, play_event.playedMs AS playedMs, song.* FROM play_event JOIN song ON song.id = play_event.songId ORDER BY play_event.startedAt DESC LIMIT ?");
                try {
                    rm7VarZ0.g(1, 3000L);
                    int iD20 = d6.D(rm7VarZ0, "eventId");
                    int iD21 = d6.D(rm7VarZ0, "startedAt");
                    int iD22 = d6.D(rm7VarZ0, "playedMs");
                    int iD23 = d6.D(rm7VarZ0, "id");
                    int iD24 = d6.D(rm7VarZ0, "title");
                    int iD25 = d6.D(rm7VarZ0, "artistNames");
                    int iD26 = d6.D(rm7VarZ0, "artistIds");
                    int iD27 = d6.D(rm7VarZ0, "albumId");
                    int iD28 = d6.D(rm7VarZ0, "albumTitle");
                    int iD29 = d6.D(rm7VarZ0, "durationSec");
                    int iD30 = d6.D(rm7VarZ0, "thumbnailUrl");
                    int iD31 = d6.D(rm7VarZ0, "explicit");
                    int iD32 = d6.D(rm7VarZ0, "isVideo");
                    int iD33 = d6.D(rm7VarZ0, "likedAt");
                    int iD34 = d6.D(rm7VarZ0, "addedAt");
                    int iD35 = d6.D(rm7VarZ0, "playCount");
                    int iD36 = d6.D(rm7VarZ0, "totalPlayMs");
                    int iD37 = d6.D(rm7VarZ0, "lastPlayedAt");
                    int iD38 = d6.D(rm7VarZ0, "localUri");
                    int iD39 = d6.D(rm7VarZ0, "blocked");
                    int iD40 = d6.D(rm7VarZ0, "uploaded");
                    int iD41 = d6.D(rm7VarZ0, "episode");
                    ArrayList arrayList2 = new ArrayList();
                    while (rm7VarZ0.u0()) {
                        long j2 = rm7VarZ0.getLong(iD20);
                        long j3 = rm7VarZ0.getLong(iD21);
                        long j4 = rm7VarZ0.getLong(iD22);
                        String strX10 = rm7VarZ0.X(iD23);
                        String strX11 = rm7VarZ0.X(iD24);
                        String strX12 = rm7VarZ0.X(iD25);
                        String strX13 = rm7VarZ0.X(iD26);
                        String strX14 = rm7VarZ0.isNull(iD27) ? null : rm7VarZ0.X(iD27);
                        String strX15 = rm7VarZ0.isNull(iD28) ? null : rm7VarZ0.X(iD28);
                        if (rm7VarZ0.isNull(iD29)) {
                            i4 = iD27;
                            i5 = iD26;
                            numValueOf2 = null;
                        } else {
                            i4 = iD27;
                            i5 = iD26;
                            numValueOf2 = Integer.valueOf((int) rm7VarZ0.getLong(iD29));
                        }
                        String strX16 = rm7VarZ0.isNull(iD30) ? null : rm7VarZ0.X(iD30);
                        boolean z4 = ((int) rm7VarZ0.getLong(iD31)) != 0;
                        boolean z5 = ((int) rm7VarZ0.getLong(iD32)) != 0;
                        Long lValueOf5 = rm7VarZ0.isNull(iD33) ? null : Long.valueOf(rm7VarZ0.getLong(iD33));
                        int i17 = iD34;
                        Long lValueOf6 = rm7VarZ0.isNull(i17) ? null : Long.valueOf(rm7VarZ0.getLong(i17));
                        int i18 = iD23;
                        int i19 = iD35;
                        int i20 = iD30;
                        int i21 = (int) rm7VarZ0.getLong(i19);
                        int i22 = iD36;
                        long j5 = rm7VarZ0.getLong(i22);
                        int i23 = iD37;
                        Long lValueOf7 = rm7VarZ0.isNull(i23) ? null : Long.valueOf(rm7VarZ0.getLong(i23));
                        iD37 = i23;
                        int i24 = iD38;
                        if (rm7VarZ0.isNull(i24)) {
                            strX2 = null;
                            iD38 = i24;
                            i7 = i17;
                            i6 = iD39;
                        } else {
                            strX2 = rm7VarZ0.X(i24);
                            iD38 = i24;
                            i6 = iD39;
                            i7 = i17;
                        }
                        boolean z6 = ((int) rm7VarZ0.getLong(i6)) != 0;
                        int i25 = iD40;
                        int i26 = i6;
                        int i27 = iD41;
                        arrayList2.add(new va3(j2, j3, j4, new xb8(strX10, strX11, strX12, strX13, strX14, strX15, numValueOf2, strX16, z4, z5, lValueOf5, lValueOf6, i21, j5, lValueOf7, strX2, z6, ((int) rm7VarZ0.getLong(i25)) != 0, ((int) rm7VarZ0.getLong(i27)) != 0)));
                        iD23 = i18;
                        iD34 = i7;
                        iD36 = i22;
                        iD41 = i27;
                        iD30 = i20;
                        iD35 = i19;
                        iD39 = i26;
                        iD40 = i25;
                        iD26 = i5;
                        iD27 = i4;
                    }
                    return arrayList2;
                } finally {
                }
            case 16:
                pm7 pm7Var6 = (pm7) obj;
                pm7Var6.getClass();
                rm7VarZ0 = pm7Var6.z0("SELECT COUNT(*) FROM play_event");
                try {
                    int i28 = rm7VarZ0.u0() ? (int) rm7VarZ0.getLong(0) : 0;
                    rm7VarZ0.close();
                    return Integer.valueOf(i28);
                } finally {
                }
            case 17:
                pm7 pm7Var7 = (pm7) obj;
                pm7Var7.getClass();
                rm7VarZ0 = pm7Var7.z0("SELECT * FROM playlist WHERE remoteId IS NOT NULL AND title LIKE '%recap%' ORDER BY updatedAt DESC");
                try {
                    int iD42 = d6.D(rm7VarZ0, "id");
                    int iD43 = d6.D(rm7VarZ0, "title");
                    int iD44 = d6.D(rm7VarZ0, "author");
                    int iD45 = d6.D(rm7VarZ0, "thumbnailUrl");
                    int iD46 = d6.D(rm7VarZ0, "remoteId");
                    int iD47 = d6.D(rm7VarZ0, "editable");
                    int iD48 = d6.D(rm7VarZ0, "pinned");
                    int iD49 = d6.D(rm7VarZ0, "createdAt");
                    int iD50 = d6.D(rm7VarZ0, "updatedAt");
                    int iD51 = d6.D(rm7VarZ0, "importedFrom");
                    int iD52 = d6.D(rm7VarZ0, "remoteSongCount");
                    ArrayList arrayList3 = new ArrayList();
                    while (rm7VarZ0.u0()) {
                        arrayList3.add(new fk6(rm7VarZ0.X(iD42), rm7VarZ0.X(iD43), rm7VarZ0.isNull(iD44) ? null : rm7VarZ0.X(iD44), rm7VarZ0.isNull(iD45) ? null : rm7VarZ0.X(iD45), rm7VarZ0.isNull(iD46) ? null : rm7VarZ0.X(iD46), ((int) rm7VarZ0.getLong(iD47)) != 0, ((int) rm7VarZ0.getLong(iD48)) != 0, rm7VarZ0.getLong(iD49), rm7VarZ0.getLong(iD50), rm7VarZ0.isNull(iD51) ? null : rm7VarZ0.X(iD51), rm7VarZ0.isNull(iD52) ? null : Integer.valueOf((int) rm7VarZ0.getLong(iD52))));
                    }
                    return arrayList3;
                } finally {
                }
            case 18:
                pm7 pm7Var8 = (pm7) obj;
                pm7Var8.getClass();
                rm7VarZ0 = pm7Var8.z0("SELECT MIN(startedAt) FROM play_event");
                try {
                    if (rm7VarZ0.u0() && !rm7VarZ0.isNull(0)) {
                        lValueOf = Long.valueOf(rm7VarZ0.getLong(0));
                    }
                    return lValueOf;
                } finally {
                }
            case 19:
                pm7 pm7Var9 = (pm7) obj;
                pm7Var9.getClass();
                rm7VarZ0 = pm7Var9.z0("SELECT * FROM playlist WHERE id IN ('auto:weekly_most', 'auto:monthly_most')");
                try {
                    int iD53 = d6.D(rm7VarZ0, "id");
                    int iD54 = d6.D(rm7VarZ0, "title");
                    int iD55 = d6.D(rm7VarZ0, "author");
                    int iD56 = d6.D(rm7VarZ0, "thumbnailUrl");
                    int iD57 = d6.D(rm7VarZ0, "remoteId");
                    int iD58 = d6.D(rm7VarZ0, "editable");
                    int iD59 = d6.D(rm7VarZ0, "pinned");
                    int iD60 = d6.D(rm7VarZ0, "createdAt");
                    int iD61 = d6.D(rm7VarZ0, "updatedAt");
                    int iD62 = d6.D(rm7VarZ0, "importedFrom");
                    int iD63 = d6.D(rm7VarZ0, "remoteSongCount");
                    ArrayList arrayList4 = new ArrayList();
                    while (rm7VarZ0.u0()) {
                        arrayList4.add(new fk6(rm7VarZ0.X(iD53), rm7VarZ0.X(iD54), rm7VarZ0.isNull(iD55) ? null : rm7VarZ0.X(iD55), rm7VarZ0.isNull(iD56) ? null : rm7VarZ0.X(iD56), rm7VarZ0.isNull(iD57) ? null : rm7VarZ0.X(iD57), ((int) rm7VarZ0.getLong(iD58)) != 0, ((int) rm7VarZ0.getLong(iD59)) != 0, rm7VarZ0.getLong(iD60), rm7VarZ0.getLong(iD61), rm7VarZ0.isNull(iD62) ? null : rm7VarZ0.X(iD62), rm7VarZ0.isNull(iD63) ? null : Integer.valueOf((int) rm7VarZ0.getLong(iD63))));
                    }
                    return arrayList4;
                } finally {
                }
            case 20:
                pm7 pm7Var10 = (pm7) obj;
                pm7Var10.getClass();
                rm7VarZ0 = pm7Var10.z0("SELECT DISTINCT CAST(strftime('%Y', startedAt / 1000, 'unixepoch', 'localtime') AS INTEGER) AS y FROM play_event ORDER BY y DESC");
                try {
                    ArrayList arrayList5 = new ArrayList();
                    while (rm7VarZ0.u0()) {
                        arrayList5.add(Integer.valueOf((int) rm7VarZ0.getLong(0)));
                    }
                    return arrayList5;
                } finally {
                }
            case 21:
                nz7 nz7Var = (nz7) obj;
                wl1.w(nz7Var, R.string.you_pause_listen, null, R.string.you_clear_listen, null);
                nz7Var.b(R.string.account_merge_history, null);
                nz7Var.b(R.string.account_merge_now, null);
                return dj9Var;
            case 22:
                wl1.w((nz7) obj, R.string.you_pause_search, null, R.string.you_clear_search, null);
                return dj9Var;
            case 23:
                nz7 nz7Var2 = (nz7) obj;
                nz7Var2.getClass();
                nz7Var2.b(R.string.crash_row_title, Integer.valueOf(R.string.crash_row_summary));
                return dj9Var;
            case 24:
                y34 y34Var = (y34) obj;
                y34Var.getClass();
                s22.b0(y34Var, "browseId", "FEmusic_charts");
                return dj9Var;
            case 25:
                y34 y34Var2 = (y34) obj;
                y34Var2.getClass();
                s22.b0(y34Var2, "html5Preference", "HTML5_PREF_WANTS");
                return dj9Var;
            case 26:
                ((y34) obj).getClass();
                return dj9Var;
            case 27:
                y34 y34Var3 = (y34) obj;
                y34Var3.getClass();
                s22.b0(y34Var3, "browseId", "FEmusic_history");
                return dj9Var;
            case 28:
                h34 h34Var = (h34) obj;
                h34Var.getClass();
                String strI = zr8.i(zr8.f(h34Var, "utf8"));
                return strI == null ? "" : strI;
            default:
                w86 w86Var = (w86) obj;
                um2.q(w86Var, 12.0f, 15.5f, 4.5f);
                w86Var.j(8.0f, 8.5f);
                w86Var.h(12.0f, 4.5f);
                w86Var.h(16.0f, 8.5f);
                w86Var.j(5.0f, 15.0f);
                w86Var.m(18.0f);
                w86Var.b(1.5f, 1.5f, false, false, 1.5f, 1.5f);
                w86Var.f(17.5f);
                w86Var.b(1.5f, 1.5f, false, false, 1.5f, -1.5f);
                w86Var.m(15.0f);
                return dj9Var;
        }
    }
}
