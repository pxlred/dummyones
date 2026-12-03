package defpackage;

import ai.onnxruntime.R;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Locale;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class n15 implements h13 {
    public final /* synthetic */ byte X;

    public /* synthetic */ n15(byte b) {
        this.X = b;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) throws Exception {
        rm7 rm7VarZ0;
        int i;
        int i2;
        Integer numValueOf;
        String strX;
        int i3;
        String strN;
        byte b = this.X;
        byte b2 = 12;
        byte b3 = 13;
        dj9 dj9Var = dj9.a;
        switch (b) {
            case 0:
                w86 w86Var = (w86) obj;
                um2.r(w86Var, 6.0f, 14.5f, 12.0f, 8.5f);
                w86Var.h(18.0f, 14.5f);
                return dj9Var;
            case 1:
                w86 w86Var2 = (w86) obj;
                w86Var2.getClass();
                w86Var2.j(5.0f, 10.5f);
                w86Var2.b(1.5f, 1.5f, true, true, 0.0f, 3.0f);
                w86Var2.b(1.5f, 1.5f, true, true, 0.0f, -3.0f);
                w86Var2.c();
                w86Var2.j(12.0f, 10.5f);
                w86Var2.b(1.5f, 1.5f, true, true, 0.0f, 3.0f);
                w86Var2.b(1.5f, 1.5f, true, true, 0.0f, -3.0f);
                w86Var2.c();
                w86Var2.j(19.0f, 10.5f);
                w86Var2.b(1.5f, 1.5f, true, true, 0.0f, 3.0f);
                w86Var2.b(1.5f, 1.5f, true, true, 0.0f, -3.0f);
                w86Var2.c();
                return dj9Var;
            case 2:
                w86 w86Var3 = (w86) obj;
                w86Var3.getClass();
                w86Var3.j(6.0f, 10.4f);
                w86Var3.b(1.6f, 1.6f, true, true, 0.0f, 3.2f);
                w86Var3.b(1.6f, 1.6f, true, true, 0.0f, -3.2f);
                w86Var3.c();
                w86Var3.j(12.0f, 10.4f);
                w86Var3.b(1.6f, 1.6f, true, true, 0.0f, 3.2f);
                w86Var3.b(1.6f, 1.6f, true, true, 0.0f, -3.2f);
                w86Var3.c();
                w86Var3.j(18.0f, 10.4f);
                w86Var3.b(1.6f, 1.6f, true, true, 0.0f, 3.2f);
                w86Var3.b(1.6f, 1.6f, true, true, 0.0f, -3.2f);
                w86Var3.c();
                return dj9Var;
            case 3:
                w86 w86Var4 = (w86) obj;
                um2.r(w86Var4, 6.0f, 9.5f, 12.0f, 15.5f);
                w86Var4.h(18.0f, 9.5f);
                return dj9Var;
            case 4:
                w86 w86Var5 = (w86) obj;
                w86Var5.getClass();
                w86Var5.j(9.0f, 4.5f);
                w86Var5.m(9.0f);
                w86Var5.f(4.5f);
                w86Var5.j(19.5f, 9.0f);
                w86Var5.f(15.0f);
                w86Var5.m(4.5f);
                w86Var5.j(15.0f, 19.5f);
                w86Var5.m(15.0f);
                w86Var5.f(19.5f);
                w86Var5.j(4.5f, 15.0f);
                w86Var5.f(9.0f);
                w86Var5.m(19.5f);
                return dj9Var;
            case 5:
                e86 e86Var = w05.a;
                ((k42) obj).getClass();
                return new ik((byte) 12);
            case 6:
                Integer num = (Integer) obj;
                num.intValue();
                return num;
            case 7:
                z63 z63Var = (z63) obj;
                z63Var.getClass();
                z63Var.W(1);
                return dj9Var;
            case 8:
                String str = (String) obj;
                if (str == null) {
                    return null;
                }
                ya.Y.getClass();
                return n69.w(str);
            case 9:
                String str2 = (String) obj;
                str2.getClass();
                String strReplace = str2.replace('\n', ' ');
                strReplace.getClass();
                return strReplace;
            case DictionaryEntry.BASE_FORM /* 10 */:
                nz7 nz7Var = (nz7) obj;
                nz7Var.getClass();
                nz7Var.a(Integer.valueOf(R.string.settings_sec_lyrics_sources), new n15(b2));
                nz7Var.a(Integer.valueOf(R.string.settings_sec_lyrics_look), new n15(b3));
                nz7Var.a(Integer.valueOf(R.string.settings_sec_lyrics_where), new n15((byte) 15));
                nz7Var.a(Integer.valueOf(R.string.settings_sec_lyrics_more), new n15((byte) 16));
                return dj9Var;
            case DictionaryEntry.READING /* 11 */:
                Float f = (Float) obj;
                f.floatValue();
                return String.format(Locale.US, "%.1f", Arrays.copyOf(new Object[]{f}, 1));
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                nz7 nz7Var2 = (nz7) obj;
                nz7Var2.getClass();
                nz7Var2.b(R.string.lyrics_providers, null);
                nz7Var2.b(R.string.lyrics_priority, Integer.valueOf(R.string.lyrics_priority_hint));
                return dj9Var;
            case 13:
                nz7 nz7Var3 = (nz7) obj;
                wl1.w(nz7Var3, R.string.lyrics_text_size, null, R.string.lyrics_line_spacing, null);
                nz7Var3.b(R.string.lyrics_position, null);
                nz7Var3.b(R.string.lyrics_blur, null);
                nz7Var3.b(R.string.lyrics_agent_positions, Integer.valueOf(R.string.lyrics_agent_desc));
                nz7Var3.b(R.string.lyrics_tap_seek, null);
                nz7Var3.b(R.string.lyrics_auto_scroll, null);
                nz7Var3.b(R.string.lyrics_hide_status, null);
                return dj9Var;
            case 14:
                fe8 fe8Var = (fe8) obj;
                fe8Var.getClass();
                return fe8Var.X;
            case 15:
                nz7 nz7Var4 = (nz7) obj;
                nz7Var4.getClass();
                nz7Var4.b(R.string.lyrics_small_line, null);
                nz7Var4.b(R.string.lyrics_lock_screen, Integer.valueOf(R.string.lyrics_lock_desc));
                return dj9Var;
            case 16:
                wl1.w((nz7) obj, R.string.lyrics_tr_title, null, R.string.lyrics_open_romanization, null);
                return dj9Var;
            case 17:
                fe8 fe8Var2 = (fe8) obj;
                fe8Var2.getClass();
                return fe8Var2.X;
            case 18:
                a34 a34Var = (a34) obj;
                a34Var.getClass();
                a34Var.c = true;
                a34Var.d = true;
                return dj9Var;
            case 19:
                ((Long) obj).getClass();
                return dj9Var;
            case 20:
                fv fvVar = (fv) obj;
                fvVar.getClass();
                String str3 = fvVar.b;
                return str3 == null ? "" : str3;
            case 21:
                fv fvVar2 = (fv) obj;
                fvVar2.getClass();
                return fvVar2.a;
            case 22:
                fv fvVar3 = (fv) obj;
                fvVar3.getClass();
                return fvVar3.a;
            case 23:
                fv fvVar4 = (fv) obj;
                fvVar4.getClass();
                String str4 = fvVar4.b;
                return str4 == null ? "" : str4;
            case 24:
                pm7 pm7Var = (pm7) obj;
                pm7Var.getClass();
                rm7VarZ0 = pm7Var.z0("SELECT * FROM song WHERE id LIKE 'local:%'");
                try {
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
                        String strX2 = rm7VarZ0.X(iD);
                        String strX3 = rm7VarZ0.X(iD2);
                        String strX4 = rm7VarZ0.X(iD3);
                        String strX5 = rm7VarZ0.X(iD4);
                        String strX6 = rm7VarZ0.isNull(iD5) ? null : rm7VarZ0.X(iD5);
                        String strX7 = rm7VarZ0.isNull(iD6) ? null : rm7VarZ0.X(iD6);
                        if (rm7VarZ0.isNull(iD7)) {
                            i = iD3;
                            i2 = iD4;
                            numValueOf = null;
                        } else {
                            i = iD3;
                            i2 = iD4;
                            numValueOf = Integer.valueOf((int) rm7VarZ0.getLong(iD7));
                        }
                        String strX8 = rm7VarZ0.isNull(iD8) ? null : rm7VarZ0.X(iD8);
                        boolean z = ((int) rm7VarZ0.getLong(iD9)) != 0;
                        boolean z2 = ((int) rm7VarZ0.getLong(iD10)) != 0;
                        Long lValueOf = rm7VarZ0.isNull(iD11) ? null : Long.valueOf(rm7VarZ0.getLong(iD11));
                        Long lValueOf2 = rm7VarZ0.isNull(iD12) ? null : Long.valueOf(rm7VarZ0.getLong(iD12));
                        int i4 = (int) rm7VarZ0.getLong(iD13);
                        long j = rm7VarZ0.getLong(iD14);
                        int i5 = iD15;
                        Long lValueOf3 = rm7VarZ0.isNull(i5) ? null : Long.valueOf(rm7VarZ0.getLong(i5));
                        int i6 = iD;
                        int i7 = iD16;
                        if (rm7VarZ0.isNull(i7)) {
                            strX = null;
                            iD16 = i7;
                            i3 = iD8;
                        } else {
                            strX = rm7VarZ0.X(i7);
                            i3 = iD8;
                            iD16 = i7;
                        }
                        int i8 = iD17;
                        int i9 = iD2;
                        int i10 = iD18;
                        int i11 = iD19;
                        arrayList.add(new xb8(strX2, strX3, strX4, strX5, strX6, strX7, numValueOf, strX8, z, z2, lValueOf, lValueOf2, i4, j, lValueOf3, strX, ((int) rm7VarZ0.getLong(i8)) != 0, ((int) rm7VarZ0.getLong(i10)) != 0, ((int) rm7VarZ0.getLong(i11)) != 0));
                        iD = i6;
                        iD15 = i5;
                        iD18 = i10;
                        iD2 = i9;
                        iD17 = i8;
                        iD19 = i11;
                        iD3 = i;
                        iD4 = i2;
                        iD8 = i3;
                    }
                    return arrayList;
                } finally {
                }
            case 25:
                pm7 pm7Var2 = (pm7) obj;
                pm7Var2.getClass();
                rm7VarZ0 = pm7Var2.z0("SELECT * FROM playlist");
                try {
                    int iD20 = d6.D(rm7VarZ0, "id");
                    int iD21 = d6.D(rm7VarZ0, "title");
                    int iD22 = d6.D(rm7VarZ0, "author");
                    int iD23 = d6.D(rm7VarZ0, "thumbnailUrl");
                    int iD24 = d6.D(rm7VarZ0, "remoteId");
                    int iD25 = d6.D(rm7VarZ0, "editable");
                    int iD26 = d6.D(rm7VarZ0, "pinned");
                    int iD27 = d6.D(rm7VarZ0, "createdAt");
                    int iD28 = d6.D(rm7VarZ0, "updatedAt");
                    int iD29 = d6.D(rm7VarZ0, "importedFrom");
                    int iD30 = d6.D(rm7VarZ0, "remoteSongCount");
                    ArrayList arrayList2 = new ArrayList();
                    while (rm7VarZ0.u0()) {
                        arrayList2.add(new fk6(rm7VarZ0.X(iD20), rm7VarZ0.X(iD21), rm7VarZ0.isNull(iD22) ? null : rm7VarZ0.X(iD22), rm7VarZ0.isNull(iD23) ? null : rm7VarZ0.X(iD23), rm7VarZ0.isNull(iD24) ? null : rm7VarZ0.X(iD24), ((int) rm7VarZ0.getLong(iD25)) != 0, ((int) rm7VarZ0.getLong(iD26)) != 0, rm7VarZ0.getLong(iD27), rm7VarZ0.getLong(iD28), rm7VarZ0.isNull(iD29) ? null : rm7VarZ0.X(iD29), rm7VarZ0.isNull(iD30) ? null : Integer.valueOf((int) rm7VarZ0.getLong(iD30))));
                    }
                    return arrayList2;
                } finally {
                }
            case 26:
                pm7 pm7Var3 = (pm7) obj;
                pm7Var3.getClass();
                rm7VarZ0 = pm7Var3.z0("SELECT MIN(usedAt) FROM search_query");
                try {
                    return (!rm7VarZ0.u0() || rm7VarZ0.isNull(0)) ? null : Long.valueOf(rm7VarZ0.getLong(0));
                } finally {
                }
            case 27:
                pm7 pm7Var4 = (pm7) obj;
                pm7Var4.getClass();
                rm7VarZ0 = pm7Var4.z0("SELECT recognizedAt, title FROM recognition");
                try {
                    ArrayList arrayList3 = new ArrayList();
                    while (rm7VarZ0.u0()) {
                        arrayList3.add(new ij5(rm7VarZ0.X(1), rm7VarZ0.getLong(0)));
                    }
                    return arrayList3;
                } finally {
                }
            case 28:
                pm7 pm7Var5 = (pm7) obj;
                pm7Var5.getClass();
                rm7VarZ0 = pm7Var5.z0("SELECT `query` FROM search_query");
                try {
                    ArrayList arrayList4 = new ArrayList();
                    while (rm7VarZ0.u0()) {
                        arrayList4.add(rm7VarZ0.X(0));
                    }
                    return arrayList4;
                } finally {
                }
            default:
                String str5 = (String) obj;
                str5.getClass();
                String string = rp8.D0(rp8.G0(str5, '\r')).toString();
                if (string.length() >= 3 && zp8.N(string, "<", false) && zp8.F(string, ">", false)) {
                    String strSubstring = string.substring(1, string.length() - 1);
                    int i12 = 0;
                    while (true) {
                        if (i12 < strSubstring.length()) {
                            char cCharAt = strSubstring.charAt(i12);
                            if (cCharAt != '<' && cCharAt != '>') {
                                i12++;
                            }
                        } else {
                            Iterator it = rp8.r0(strSubstring, new char[]{'|'}).iterator();
                            int i13 = 0;
                            while (true) {
                                if (it.hasNext()) {
                                    String string2 = rp8.D0((String) it.next()).toString();
                                    if (string2.length() != 0) {
                                        int iG0 = rp8.g0(string2, ':', 0, 6);
                                        int iG02 = iG0 > 0 ? rp8.g0(string2, ':', iG0 - 1, 4) : -1;
                                        if (iG02 > 0 && yp8.D(string2.substring(iG02 + 1, iG0)) != null && yp8.D(string2.substring(iG0 + 1)) != null) {
                                            i13++;
                                        }
                                    }
                                } else {
                                    strN = i13 > 0 ? u06.n("{", strSubstring, "}") : null;
                                }
                            }
                        }
                    }
                }
                return strN != null ? strN : rp8.G0(str5, '\r');
        }
    }
}
