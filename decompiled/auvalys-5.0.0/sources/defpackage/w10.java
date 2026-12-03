package defpackage;

import ai.onnxruntime.R;
import android.content.Context;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class w10 implements h13 {
    public final /* synthetic */ byte X;

    public /* synthetic */ w10(byte b) {
        this.X = b;
    }

    /* JADX WARN: Removed duplicated region for block: B:113:0x02dd  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x03d1  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x040f  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x04a6  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x04cc  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x04f8  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x056c  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x059a  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x05b2  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x05be  */
    @Override // defpackage.h13
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) {
        ez5 ez5Var;
        String string;
        String str;
        Long lY;
        Integer numValueOf;
        String string2;
        yy5 yy5Var;
        String string3;
        Integer numValueOf2;
        dz5 dz5Var;
        String strL;
        gz5 gz5Var;
        String string4;
        fz5 fz5Var;
        String string5;
        cz5 cz5Var;
        byte b = this.X;
        int i = 2;
        boolean z = false;
        z = false;
        dj9 dj9Var = dj9.a;
        switch (b) {
            case 0:
                ((k42) obj).getClass();
                break;
            case 1:
                List<Map> list = (List) obj;
                list.getClass();
                ArrayList arrayList = new ArrayList();
                for (Map map : list) {
                    String strL2 = st3.L("id", map);
                    if (strL2 == null || (string = rp8.D0(strL2).toString()) == null) {
                        ez5Var = null;
                    } else {
                        String str2 = string.length() > 0 ? string : null;
                        if (str2 != null) {
                            String strL3 = st3.L("name", map);
                            if (strL3 == null) {
                                strL3 = "";
                            }
                            String string6 = rp8.D0(strL3).toString();
                            String strL4 = st3.L("browseId", map);
                            if (strL4 == null || (string2 = rp8.D0(strL4).toString()) == null) {
                                str = null;
                                Set set = qj5.a;
                                Long lI = qj5.i(st3.y("createdAt", map));
                                Long lI2 = qj5.i(st3.y("lastUpdateTime", map));
                                boolean zK = st3.k(map, "isEditable", true);
                                Long lI3 = qj5.i(st3.y("bookmarkedAt", map));
                                lY = st3.y("remoteSongCount", map);
                                if (lY == null) {
                                    numValueOf = null;
                                    ez5Var = new ez5(str2, string6, str, lI, lI2, zK, lI3, numValueOf, st3.L("thumbnailUrl", map));
                                } else {
                                    if (lY.longValue() < 0) {
                                        lY = null;
                                    }
                                    if (lY != null) {
                                        numValueOf = Integer.valueOf((int) lY.longValue());
                                    }
                                    ez5Var = new ez5(str2, string6, str, lI, lI2, zK, lI3, numValueOf, st3.L("thumbnailUrl", map));
                                }
                            } else {
                                String strM0 = rp8.m0(string2, "VL");
                                if (strM0.length() > 0) {
                                    str = strM0;
                                }
                                Set set2 = qj5.a;
                                Long lI4 = qj5.i(st3.y("createdAt", map));
                                Long lI22 = qj5.i(st3.y("lastUpdateTime", map));
                                boolean zK2 = st3.k(map, "isEditable", true);
                                Long lI32 = qj5.i(st3.y("bookmarkedAt", map));
                                lY = st3.y("remoteSongCount", map);
                                if (lY == null) {
                                }
                            }
                        }
                    }
                    if (ez5Var != null) {
                        arrayList.add(ez5Var);
                    }
                }
                break;
            case 2:
                List<Map> list2 = (List) obj;
                list2.getClass();
                ArrayList arrayList2 = new ArrayList();
                for (Map map2 : list2) {
                    String strL5 = st3.L("id", map2);
                    if (strL5 == null || (string3 = rp8.D0(strL5).toString()) == null) {
                        yy5Var = null;
                    } else {
                        String str3 = string3.length() > 0 ? string3 : null;
                        if (str3 != null) {
                            String strL6 = st3.L("title", map2);
                            if (strL6 == null) {
                                strL6 = "";
                            }
                            String string7 = rp8.D0(strL6).toString();
                            String strL7 = st3.L("playlistId", map2);
                            String str4 = (strL7 == null || rp8.e0(strL7)) ? null : strL7;
                            Long lY2 = st3.y("year", map2);
                            if (lY2 != null) {
                                long jLongValue = lY2.longValue();
                                if (1 > jLongValue || jLongValue >= 10000) {
                                    lY2 = null;
                                }
                                Integer numValueOf3 = lY2 != null ? Integer.valueOf((int) lY2.longValue()) : null;
                                String strL8 = st3.L("thumbnailUrl", map2);
                                Long lY3 = st3.y("songCount", map2);
                                if (lY3 == null) {
                                    numValueOf2 = null;
                                    Set set3 = qj5.a;
                                    yy5Var = new yy5(str3, string7, str4, numValueOf3, strL8, numValueOf2, qj5.d(qj5.i(st3.y("bookmarkedAt", map2)), qj5.i(st3.y("likedDate", map2))), st3.k(map2, "isUploaded", false), st3.k(map2, "isLocal", false));
                                } else {
                                    if (lY3.longValue() <= 0) {
                                        lY3 = null;
                                    }
                                    if (lY3 != null) {
                                        numValueOf2 = Integer.valueOf((int) lY3.longValue());
                                    }
                                    Set set32 = qj5.a;
                                    yy5Var = new yy5(str3, string7, str4, numValueOf3, strL8, numValueOf2, qj5.d(qj5.i(st3.y("bookmarkedAt", map2)), qj5.i(st3.y("likedDate", map2))), st3.k(map2, "isUploaded", false), st3.k(map2, "isLocal", false));
                                }
                            }
                        }
                    }
                    if (yy5Var != null) {
                        arrayList2.add(yy5Var);
                    }
                }
                break;
            case 3:
                List<Map> list3 = (List) obj;
                list3.getClass();
                ArrayList arrayList3 = new ArrayList();
                for (Map map3 : list3) {
                    String strL9 = st3.L("id", map3);
                    if (strL9 == null) {
                        dz5Var = null;
                    } else {
                        if (rp8.e0(strL9)) {
                            strL9 = null;
                        }
                        if (strL9 != null && (strL = st3.L("lyrics", map3)) != null) {
                            dz5Var = new dz5(strL9, strL, st3.L("provider", map3));
                        }
                    }
                    if (dz5Var != null) {
                        arrayList3.add(dz5Var);
                    }
                }
                break;
            case 4:
                List<Map> list4 = (List) obj;
                list4.getClass();
                ArrayList arrayList4 = new ArrayList();
                for (Map map4 : list4) {
                    String strL10 = st3.L("title", map4);
                    if (strL10 == null || (string4 = rp8.D0(strL10).toString()) == null) {
                        gz5Var = null;
                    } else {
                        String str5 = string4.length() > 0 ? string4 : null;
                        if (str5 != null) {
                            Set set4 = qj5.a;
                            Long lI5 = qj5.i(st3.y("recognizedAt", map4));
                            String strL11 = st3.L("artist", map4);
                            if (strL11 == null) {
                                strL11 = "";
                            }
                            String string8 = rp8.D0(strL11).toString();
                            String strL12 = st3.L("album", map4);
                            String str6 = (strL12 == null || rp8.e0(strL12)) ? null : strL12;
                            String strL13 = st3.L("coverArtUrl", map4);
                            String strL14 = st3.L("coverArtHqUrl", map4);
                            String strL15 = st3.L("genre", map4);
                            String str7 = (strL15 == null || rp8.e0(strL15)) ? null : strL15;
                            String strL16 = st3.L("releaseDate", map4);
                            String str8 = (strL16 == null || rp8.e0(strL16)) ? null : strL16;
                            String strL17 = st3.L("label", map4);
                            String str9 = (strL17 == null || rp8.e0(strL17)) ? null : strL17;
                            String strL18 = st3.L("shazamUrl", map4);
                            String strL19 = st3.L("appleMusicUrl", map4);
                            String strL20 = st3.L("spotifyUrl", map4);
                            String strL21 = st3.L("isrc", map4);
                            String str10 = (strL21 == null || rp8.e0(strL21)) ? null : strL21;
                            String strL22 = st3.L("youtubeVideoId", map4);
                            gz5Var = new gz5(lI5, str5, string8, str6, strL13, strL14, str7, str8, str9, strL18, strL19, strL20, str10, (strL22 == null || rp8.e0(strL22)) ? null : strL22);
                        }
                    }
                    if (gz5Var != null) {
                        arrayList4.add(gz5Var);
                    }
                }
                break;
            case 5:
                List<Map> list5 = (List) obj;
                list5.getClass();
                ArrayList arrayList5 = new ArrayList();
                for (Map map5 : list5) {
                    String strL23 = st3.L("id", map5);
                    if (strL23 == null || (string5 = rp8.D0(strL23).toString()) == null) {
                        fz5Var = null;
                    } else {
                        String str11 = string5.length() > 0 ? string5 : null;
                        if (str11 != null) {
                            String strL24 = st3.L("title", map5);
                            if (strL24 == null) {
                                strL24 = "";
                            }
                            String string9 = rp8.D0(strL24).toString();
                            String strL25 = st3.L("author", map5);
                            String str12 = (strL25 == null || rp8.e0(strL25)) ? null : strL25;
                            String strL26 = st3.L("thumbnailUrl", map5);
                            String strL27 = st3.L("channelId", map5);
                            String str13 = (strL27 == null || rp8.e0(strL27)) ? null : strL27;
                            Set set5 = qj5.a;
                            fz5Var = new fz5(str11, string9, str12, strL26, str13, qj5.i(st3.y("bookmarkedAt", map5)));
                        }
                    }
                    if (fz5Var != null) {
                        arrayList5.add(fz5Var);
                    }
                }
                break;
            case 6:
                List<Map> list6 = (List) obj;
                list6.getClass();
                ArrayList arrayList6 = new ArrayList();
                for (Map map6 : list6) {
                    String strL28 = st3.L("songId", map6);
                    if (strL28 != null) {
                        Long lY4 = st3.y("timestamp", map6);
                        Long lY5 = st3.y("playTime", map6);
                        cz5Var = new cz5(strL28, lY4, lY5 != null ? lY5.longValue() : 0L);
                    } else {
                        cz5Var = null;
                    }
                    if (cz5Var != null) {
                        arrayList6.add(cz5Var);
                    }
                }
                break;
            case 7:
                a34 a34Var = (a34) obj;
                a34Var.getClass();
                a34Var.c = true;
                break;
            case 8:
                String str14 = (String) obj;
                str14.getClass();
                if (zp8.N(str14, "results/", false) && zp8.F(str14, " ParametricEQ.txt", false)) {
                    z = true;
                }
                break;
            case 9:
                String str15 = (String) obj;
                str15.getClass();
                break;
            case DictionaryEntry.BASE_FORM /* 10 */:
                s20 s20Var = (s20) obj;
                s20Var.getClass();
                break;
            case DictionaryEntry.READING /* 11 */:
                s20 s20Var2 = (s20) obj;
                s20Var2.getClass();
                String lowerCase = s20Var2.b.toLowerCase(Locale.ROOT);
                lowerCase.getClass();
                break;
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                s20 s20Var3 = (s20) obj;
                s20Var3.getClass();
                String lowerCase2 = s20Var3.d.toLowerCase(Locale.ROOT);
                lowerCase2.getClass();
                break;
            case 13:
                ((Long) obj).getClass();
                break;
            case 14:
                a34 a34Var2 = (a34) obj;
                a34Var2.getClass();
                a34Var2.c = true;
                break;
            case 15:
                ww7 ww7Var = (ww7) obj;
                ww7Var.getClass();
                uw7.b(ww7Var);
                break;
            case 16:
                nz7 nz7Var = (nz7) obj;
                wl1.w(nz7Var, R.string.backup_backup, null, R.string.backup_restore, null);
                nz7Var.b(R.string.migrate_row, null);
                nz7Var.b(R.string.backup_import_m3u, null);
                nz7Var.b(R.string.backup_import_csv, null);
                nz7Var.b(R.string.imports_from_spotify, null);
                nz7Var.b(R.string.imports_from_apple, null);
                break;
            case 17:
                break;
            case 18:
                break;
            case 19:
                Long l = (Long) obj;
                l.longValue();
                break;
            case 20:
                ((r74) obj).d();
                break;
            case 21:
                break;
            case 22:
                break;
            case 23:
                sb6 sb6Var = (sb6) obj;
                rb2 rb2Var = ch.b;
                sb6Var.getClass();
                if (((Context) tt3.H0(sb6Var, rb2Var)).getPackageManager().hasSystemFeature("android.software.leanback")) {
                    break;
                } else {
                    hf0.a.getClass();
                    break;
                }
            case 24:
                ((String) obj).getClass();
                break;
            case 25:
                w86 w86Var = (w86) obj;
                w86Var.getClass();
                float[] fArr = {6.0f, 12.0f, 18.0f};
                for (int i2 = 0; i2 < 3; i2++) {
                    float f = fArr[i2];
                    w86Var.j(8.0f, f);
                    w86Var.h(21.0f, f);
                }
                break;
            case 26:
                w86 w86Var2 = (w86) obj;
                w86Var2.getClass();
                float[] fArr2 = {6.0f, 12.0f, 18.0f};
                for (int i3 = 0; i3 < 3; i3++) {
                    w86Var2.j(4.35f, fArr2[i3]);
                    w86Var2.b(1.25f, 1.25f, true, true, -2.5f, 0.0f);
                    w86Var2.b(1.25f, 1.25f, true, true, 2.5f, 0.0f);
                    w86Var2.c();
                }
                break;
            case 27:
                w86 w86Var3 = (w86) obj;
                w86Var3.getClass();
                sw8 sw8Var = rg0.a;
                rg0.c(w86Var3);
                break;
            case 28:
                w86 w86Var4 = (w86) obj;
                w86Var4.getClass();
                float[] fArr3 = {4.5f, 13.5f};
                int i4 = 0;
                while (i4 < i) {
                    float f2 = fArr3[i4];
                    float[] fArr4 = new float[i];
                    // fill-array-data instruction
                    fArr4[0] = 4.5f;
                    fArr4[1] = 13.5f;
                    int i5 = 0;
                    while (i5 < i) {
                        float f3 = fArr4[i5];
                        float f4 = f2 + 2.0f;
                        w86Var4.j(f4, f3);
                        w86Var4.f(f2 + 4.0f);
                        w86Var4.b(2.0f, 2.0f, false, true, 2.0f, 2.0f);
                        w86Var4.m(f3 + 4.0f);
                        w86Var4.b(2.0f, 2.0f, false, true, -2.0f, 2.0f);
                        w86Var4.f(f4);
                        w86Var4.b(2.0f, 2.0f, false, true, -2.0f, -2.0f);
                        w86Var4.m(f3 + 2.0f);
                        w86Var4.b(2.0f, 2.0f, false, true, 2.0f, -2.0f);
                        w86Var4.c();
                        i5++;
                        i = 2;
                    }
                    i4++;
                    i = 2;
                }
                break;
            default:
                w86 w86Var5 = (w86) obj;
                w86Var5.getClass();
                w86Var5.j(17.4f, 11.0f);
                w86Var5.b(6.4f, 6.4f, true, true, -12.8f, 0.0f);
                w86Var5.b(6.4f, 6.4f, true, true, 12.8f, 0.0f);
                u06.y(w86Var5, 15.9f, 15.9f, 20.4f, 20.4f);
                break;
        }
        return dj9Var;
    }
}
