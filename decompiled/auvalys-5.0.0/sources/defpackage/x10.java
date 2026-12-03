package defpackage;

import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class x10 implements h13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ boolean Y;

    public /* synthetic */ x10(byte b, boolean z) {
        this.X = b;
        this.Y = z;
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x020a  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x02c2  */
    @Override // defpackage.h13
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) {
        hz5 hz5Var;
        String string;
        String string2;
        String string3;
        byte b = this.X;
        boolean z = true;
        dj9 dj9Var = dj9.a;
        boolean z2 = this.Y;
        switch (b) {
            case 0:
                z63 z63Var = (z63) obj;
                z63Var.getClass();
                z63Var.m(z2 ? 1.0f : 0.4f);
                break;
            case 1:
                List<Map> list = (List) obj;
                list.getClass();
                ArrayList arrayList = new ArrayList();
                for (Map map : list) {
                    String strL = st3.L("id", map);
                    if (strL == null || (string = rp8.D0(strL).toString()) == null) {
                        hz5Var = null;
                    } else {
                        String str = string.length() > 0 ? string : null;
                        if (str != null) {
                            Set set = qj5.a;
                            Long lI = qj5.i(st3.y("likedDate", map));
                            String strL2 = st3.L("title", map);
                            if (strL2 == null) {
                                strL2 = "";
                            }
                            String string4 = rp8.D0(strL2).toString();
                            Long lY = st3.y("duration", map);
                            if (lY != null) {
                                long jLongValue = lY.longValue();
                                if (1 > jLongValue || jLongValue >= 86401) {
                                    lY = null;
                                }
                                Integer numValueOf = lY != null ? Integer.valueOf((int) lY.longValue()) : null;
                                String strL3 = st3.L("thumbnailUrl", map);
                                String strL4 = st3.L("albumId", map);
                                String str2 = (strL4 == null || (string3 = rp8.D0(strL4).toString()) == null || string3.length() <= 0) ? null : string3;
                                String strL5 = st3.L("albumName", map);
                                String str3 = (strL5 == null || (string2 = rp8.D0(strL5).toString()) == null || string2.length() <= 0) ? null : string2;
                                boolean zK = st3.k(map, "explicit", false);
                                boolean zK2 = z2 ? st3.k(map, "liked", false) : lI != null;
                                Long lI2 = qj5.i(st3.y("inLibrary", map));
                                boolean z3 = st3.k(map, "isDownloaded", false) || st3.y("dateDownload", map) != null;
                                boolean zK3 = st3.k(map, "isLocal", false);
                                Long lY2 = st3.y("lyricsOffset", map);
                                hz5Var = new hz5(str, string4, numValueOf, strL3, str2, str3, zK, zK2, lI, lI2, z3, zK3, (int) v62.C(lY2 != null ? lY2.longValue() : 0L, -15000L, 15000L), st3.k(map, "romanizeLyrics", true), st3.k(map, "isUploaded", false), st3.k(map, "isVideo", false), st3.k(map, "isEpisode", false));
                            }
                        }
                    }
                    if (hz5Var != null) {
                        arrayList.add(hz5Var);
                    }
                }
                break;
            case 2:
                z63 z63Var2 = (z63) obj;
                z63Var2.getClass();
                z63Var2.m(z2 ? 1.0f : 0.5f);
                break;
            case 3:
                ((jn) obj).getClass();
                if (z2) {
                    break;
                } else {
                    break;
                }
            case 4:
                z63 z63Var3 = (z63) obj;
                z63Var3.getClass();
                z63Var3.m(z2 ? 1.0f : 0.45f);
                break;
            case 5:
                ww7 ww7Var = (ww7) obj;
                ww7Var.getClass();
                uw7.l(ww7Var, 2);
                uw7.p(ww7Var, qp8.b(z2));
                break;
            case 6:
                z63 z63Var4 = (z63) obj;
                z63Var4.getClass();
                z63Var4.m(z2 ? 1.0f : 0.5f);
                break;
            case 7:
                n92 n92Var = (n92) obj;
                n92Var.getClass();
                n92.I0(n92Var, p81.c(-72057594037927936L, z2 ? 0.48f : 0.3f), 0L, 0L, 0.0f, null, 0, 126);
                break;
            case 8:
                z63 z63Var5 = (z63) obj;
                z63Var5.getClass();
                z63Var5.m(z2 ? 1.0f : 0.45f);
                break;
            case 9:
                z63 z63Var6 = (z63) obj;
                z63Var6.getClass();
                z63Var6.m(z2 ? 1.0f : 0.35f);
                break;
            case DictionaryEntry.BASE_FORM /* 10 */:
                fk6 fk6Var = (fk6) obj;
                fk6Var.getClass();
                if (z2) {
                    String str4 = fk6Var.e;
                    if (str4 == null) {
                        str4 = fk6Var.a;
                    }
                    if (zp8.N(str4, "SS", false)) {
                        z = false;
                    }
                }
                break;
            case DictionaryEntry.READING /* 11 */:
                int iIntValue = ((Integer) obj).intValue();
                if (!z2) {
                    iIntValue = -iIntValue;
                }
                break;
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                z63 z63Var7 = (z63) obj;
                z63Var7.getClass();
                if (z2) {
                    z63Var7.c(6.0f);
                    break;
                }
                break;
            case 13:
                fp6 fp6Var = (fp6) obj;
                fp6Var.getClass();
                break;
            case 14:
                z63 z63Var8 = (z63) obj;
                z63Var8.getClass();
                z63Var8.m(z2 ? 1.0f : 0.38f);
                break;
            case 15:
                z63 z63Var9 = (z63) obj;
                z63Var9.getClass();
                z63Var9.m(z2 ? 0.55f : 1.0f);
                break;
            default:
                uw7.m((ww7) obj, z2);
                break;
        }
        return dj9Var;
    }
}
