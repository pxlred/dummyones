package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class c14 {
    public static final gd7 a = new gd7("^\\d{1,2}[:.]\\d{2}(?:[:.]\\d{2})?$");
    public static final gd7 b = new gd7("^(19|20)\\d{2}$");
    public static final gd7 c = new gd7("(\\d+)\\s*(jam|j|hr|hrs|hour|hours|h|mnt|menit|min|mins|minute|minutes|m|dtk|detik|sec|secs|second|seconds|s)\\b", 0);
    public static final Set d = rt.i1(new String[]{"lagu", "song", "video", "album", "single", "ep", "artis", "artist", "playlist", "episode", "episod", "podcast", "profil", "profile", "audiobook", "buku audio", "acara", "show"});
    public static final gd7 e = new gd7("(\\d[\\d.,]*)\\s*(lagu|songs?|episode|episod|video|tracks?)", 0);
    public static final x34 f;

    static {
        Map mapSingletonMap = Collections.singletonMap("text", i34.b(" • "));
        mapSingletonMap.getClass();
        f = new x34(mapSingletonMap);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:153:0x03ac  */
    /* JADX WARN: Type inference failed for: r2v22, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v24, types: [ge2] */
    /* JADX WARN: Type inference failed for: r3v4, types: [java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final sp5 a(h34 h34Var) {
        String string;
        Integer numValueOf;
        String str;
        String string2;
        Object obj;
        String str2;
        String str3;
        String str4;
        Object obj2;
        h34Var.getClass();
        h34 h34VarF = ym8.f(h34Var, "musicResponsiveListItemRenderer");
        if (h34VarF != null) {
            return p(h34VarF);
        }
        h34 h34VarF2 = ym8.f(h34Var, "musicTwoRowItemRenderer");
        if (h34VarF2 == null) {
            boolean z = false;
            h34 h34VarF3 = ym8.f(h34Var, "musicMultiRowListItemRenderer");
            if (h34VarF3 == null) {
                h34 h34VarF4 = ym8.f(h34Var, "playlistPanelVideoRenderer");
                if (h34VarF4 != null) {
                    return n(h34VarF4);
                }
                h34 h34VarF5 = ym8.f(h34Var, "playlistPanelVideoWrapperRenderer", "primaryRenderer", "playlistPanelVideoRenderer");
                if (h34VarF5 != null) {
                    return n(h34VarF5);
                }
                return null;
            }
            String strY = ym8.y(ym8.f(h34VarF3, "title"));
            if (strY == null || (string = rp8.D0(strY).toString()) == null) {
                return null;
            }
            qy8 qy8VarQ = q(ym8.f(h34VarF3, "onTap"));
            ny8 ny8Var = qy8VarQ instanceof ny8 ? (ny8) qy8VarQ : null;
            if (ny8Var == null) {
                qy8 qy8VarQ2 = q(ym8.f(h34VarF3, "overlay", "musicItemThumbnailOverlayRenderer", "content", "musicPlayButtonRenderer", "playNavigationEndpoint"));
                ny8Var = qy8VarQ2 instanceof ny8 ? (ny8) qy8VarQ2 : null;
            }
            if (ny8Var == null) {
                return null;
            }
            String str5 = ny8Var.c;
            String str6 = ny8Var.a;
            if (str6 == null) {
                return null;
            }
            w30 w30VarO = o(ym8.w(ym8.f(h34VarF3, "subtitle")));
            ArrayList arrayList = (ArrayList) w30VarO.c;
            String strY2 = ym8.y(ym8.f(ym8.f(h34VarF3, "playbackProgress", "musicPlaybackProgressRenderer"), "durationText"));
            if (strY2 == null || rp8.e0(strY2)) {
                numValueOf = null;
            } else {
                n33 n33Var = new n33(gd7.b(c, strY2));
                boolean z2 = false;
                int i = 0;
                while (n33Var.hasNext()) {
                    e75 e75Var = (e75) n33Var.next();
                    Integer numP = zp8.P((String) ((c75) e75Var.a()).get(1));
                    if (numP != null) {
                        int iIntValue = numP.intValue();
                        String lowerCase = ((String) ((c75) e75Var.a()).get(2)).toLowerCase(Locale.ROOT);
                        lowerCase.getClass();
                        if (zp8.N(lowerCase, "j", z) || zp8.N(lowerCase, "h", z)) {
                            iIntValue *= 3600;
                        } else if (!zp8.N(lowerCase, "d", z) && !zp8.N(lowerCase, "s", z)) {
                            iIntValue *= 60;
                        }
                        i += iIntValue;
                        z2 = true;
                        z = false;
                    }
                }
                if (z2) {
                    numValueOf = Integer.valueOf(i);
                }
            }
            if (numValueOf == null) {
                numValueOf = (Integer) w30VarO.d;
            }
            Integer num = numValueOf;
            ArrayList arrayList2 = (ArrayList) w30VarO.a;
            ad adVar = (ad) w30VarO.f;
            ArrayList arrayListS = s(h34VarF3);
            boolean z3 = tt3.o0(str5, "MUSIC_VIDEO_TYPE_PODCAST_EPISODE") || str5 == null;
            ListIterator listIterator = arrayList.listIterator(arrayList.size());
            while (true) {
                if (!listIterator.hasPrevious()) {
                    str = null;
                    break;
                }
                ?? Previous = listIterator.previous();
                String str7 = (String) Previous;
                if (!rp8.R(str7, "x ", false) && !rp8.R(str7, "views", true)) {
                    str = Previous;
                    break;
                }
            }
            String str8 = str;
            if (str8 == null) {
                str8 = (String) i81.S0(arrayList);
            }
            return u(new oc9(str6, string, arrayList2, adVar, num, arrayListS, false, false, null, null, z3, str8, ym8.y(ym8.f(h34VarF3, "description")), 123840), m(h34VarF3));
        }
        String strY3 = ym8.y(ym8.f(h34VarF2, "title"));
        if (strY3 == null || (string2 = rp8.D0(strY3).toString()) == null) {
            return null;
        }
        w30 w30VarO2 = o(ym8.w(ym8.f(h34VarF2, "subtitle")));
        ArrayList arrayListE = (ArrayList) w30VarO2.a;
        ArrayList arrayList3 = (ArrayList) w30VarO2.c;
        ArrayList arrayListS2 = s(h34VarF2);
        qy8 qy8VarQ3 = q(ym8.f(h34VarF2, "navigationEndpoint"));
        if (qy8VarQ3 == null) {
            ArrayList arrayListW = ym8.w(ym8.f(h34VarF2, "title"));
            int size = arrayListW.size();
            int i2 = 0;
            while (true) {
                if (i2 >= size) {
                    qy8VarQ3 = null;
                    break;
                }
                Object obj3 = arrayListW.get(i2);
                int i3 = i2 + 1;
                x34 x34Var = (x34) obj3;
                ArrayList arrayList4 = arrayListW;
                qy8 qy8VarQ4 = q(ym8.f(x34Var, "navigationEndpoint"));
                if (qy8VarQ4 != null) {
                    qy8VarQ3 = qy8VarQ4;
                    break;
                }
                i2 = i3;
                arrayListW = arrayList4;
            }
        }
        qy8 qy8VarQ5 = q(ym8.f(h34VarF2, "thumbnailOverlay", "musicItemThumbnailOverlayRenderer", "content", "musicPlayButtonRenderer", "playNavigationEndpoint"));
        if (qy8VarQ3 instanceof ny8) {
            ny8 ny8Var2 = (ny8) qy8VarQ3;
            String str9 = ny8Var2.c;
            String str10 = ny8Var2.a;
            if (str10 == null) {
                return null;
            }
            boolean zO0 = tt3.o0(str9, "MUSIC_VIDEO_TYPE_PODCAST_EPISODE");
            if (arrayListE.isEmpty()) {
                arrayListE = zO0 ? ge2.X : e(w30VarO2);
            }
            ad adVar2 = (ad) w30VarO2.b;
            if (adVar2 == null) {
                adVar2 = (ad) w30VarO2.f;
            }
            Integer num2 = (Integer) w30VarO2.d;
            boolean zD = d(h34VarF2);
            boolean zT = t(str9);
            int size2 = arrayList3.size();
            int i4 = 0;
            while (true) {
                if (i4 >= size2) {
                    obj2 = null;
                    break;
                }
                obj2 = arrayList3.get(i4);
                i4++;
                if (l((String) obj2) && !zO0) {
                    break;
                }
            }
            return u(new oc9(str10, string2, arrayListE, adVar2, num2, arrayListS2, zD, zT, null, (String) obj2, zO0, zO0 ? (String) i81.L0(arrayList3) : null, null, 127232), m(h34VarF2));
        }
        if (!(qy8VarQ3 instanceof my8)) {
            if (qy8VarQ3 instanceof oy8) {
                return new nj6(((oy8) qy8VarQ3).a, string2, (fv) i81.L0(arrayListE), (List) arrayListS2, ym8.y(ym8.f(h34VarF2, "subtitle")), false, (Integer) null, 96);
            }
            if (qy8VarQ3 == null) {
                return null;
            }
            k91.d();
            return null;
        }
        my8 my8Var = (my8) qy8VarQ3;
        String str11 = my8Var.a;
        if (h(my8Var)) {
            ny8 ny8Var3 = qy8VarQ5 instanceof ny8 ? (ny8) qy8VarQ5 : null;
            if (ny8Var3 == null || (str4 = ny8Var3.a) == null) {
                return null;
            }
            return new oc9(str4, string2, arrayListE, (ad) w30VarO2.f, null, arrayListS2, false, false, null, null, true, (String) i81.L0(arrayList3), null, 127952);
        }
        if (j(my8Var)) {
            return new nj6(str11, string2, (fv) i81.L0(arrayListE), (List) arrayListS2, ym8.y(ym8.f(h34VarF2, "subtitle")), true, (Integer) null, 64);
        }
        if (!f(my8Var)) {
            if (g(my8Var)) {
                return new yt(str11, string2, arrayListS2, ym8.y(ym8.f(h34VarF2, "subtitle")), tt3.o0(my8Var.b, "MUSIC_PAGE_TYPE_USER_CHANNEL"));
            }
            if (i(my8Var)) {
                return new nj6(rp8.m0(str11, "VL"), string2, (fv) i81.L0(arrayListE), (List) arrayListS2, ym8.y(ym8.f(h34VarF2, "subtitle")), false, b(ym8.y(ym8.f(h34VarF2, "subtitle"))), 32);
            }
            return null;
        }
        Integer num3 = (Integer) w30VarO2.e;
        int i5 = 0;
        boolean zD2 = d(h34VarF2);
        int size3 = arrayList3.size();
        while (true) {
            if (i5 >= size3) {
                obj = null;
                break;
            }
            obj = arrayList3.get(i5);
            i5++;
            String lowerCase2 = ((String) obj).toLowerCase(Locale.ROOT);
            lowerCase2.getClass();
            if (d.contains(lowerCase2)) {
                break;
            }
        }
        String str12 = (String) obj;
        oy8 oy8Var = qy8VarQ5 instanceof oy8 ? (oy8) qy8VarQ5 : null;
        if (oy8Var != null) {
            str3 = oy8Var.a;
        } else {
            ny8 ny8Var4 = qy8VarQ5 instanceof ny8 ? (ny8) qy8VarQ5 : null;
            if (ny8Var4 == null) {
                str2 = null;
                return new bc(str11, string2, arrayListE, num3, arrayListS2, zD2, str12, str2);
            }
            str3 = ny8Var4.b;
        }
        str2 = str3;
        return new bc(str11, string2, arrayListE, num3, arrayListS2, zD2, str12, str2);
    }

    public static final Integer b(String str) {
        e75 e75VarA;
        String str2;
        if (str == null || (e75VarA = gd7.a(e, str)) == null || (str2 = (String) ((c75) e75VarA.a()).get(1)) == null) {
            return null;
        }
        return zp8.O(10, zp8.L(zp8.L(str2, ".", ""), ",", ""));
    }

    public static final Integer c(String str) {
        String string;
        if (str == null || (string = rp8.D0(str).toString()) == null || !a.d(string)) {
            return null;
        }
        Integer numValueOf = 0;
        Iterator it = rp8.r0(string, new char[]{':', '.'}).iterator();
        while (it.hasNext()) {
            numValueOf = Integer.valueOf(Integer.parseInt((String) it.next()) + (numValueOf.intValue() * 60));
        }
        return numValueOf;
    }

    public static final boolean d(h34 h34Var) {
        List listR = ym8.r(ym8.f(h34Var, "badges"));
        if (!listR.isEmpty()) {
            Iterator it = listR.iterator();
            while (it.hasNext()) {
                if (tt3.o0(ym8.x(ym8.f((h34) it.next(), "musicInlineBadgeRenderer", "icon", "iconType")), "MUSIC_EXPLICIT_BADGE")) {
                    return true;
                }
            }
        }
        List listR2 = ym8.r(ym8.f(h34Var, "subtitleBadges"));
        if (listR2.isEmpty()) {
            return false;
        }
        Iterator it2 = listR2.iterator();
        while (it2.hasNext()) {
            if (tt3.o0(ym8.x(ym8.f((h34) it2.next(), "musicInlineBadgeRenderer", "icon", "iconType")), "MUSIC_EXPLICIT_BADGE")) {
                return true;
            }
        }
        return false;
    }

    public static final List e(w30 w30Var) {
        Object obj;
        ArrayList arrayList = (ArrayList) w30Var.c;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                obj = null;
                break;
            }
            obj = arrayList.get(i);
            i++;
            String str = (String) obj;
            String lowerCase = str.toLowerCase(Locale.ROOT);
            lowerCase.getClass();
            if (!d.contains(lowerCase) && !l(str)) {
                break;
            }
        }
        String str2 = (String) obj;
        return str2 == null ? ge2.X : r55.Y(new fv(str2, null));
    }

    public static final boolean f(my8 my8Var) {
        my8Var.getClass();
        String str = my8Var.a;
        String str2 = my8Var.b;
        if (tt3.o0(str2, "MUSIC_PAGE_TYPE_ALBUM") || tt3.o0(str2, "MUSIC_PAGE_TYPE_AUDIOBOOK")) {
            return true;
        }
        return (str2 == null && zp8.N(str, "MPREb_", false)) || zp8.N(str, "FEmusic_library_privately_owned_release", false);
    }

    public static final boolean g(my8 my8Var) {
        my8Var.getClass();
        String str = my8Var.a;
        String str2 = my8Var.b;
        if (tt3.o0(str2, "MUSIC_PAGE_TYPE_ARTIST") || tt3.o0(str2, "MUSIC_PAGE_TYPE_USER_CHANNEL") || tt3.o0(str2, "MUSIC_PAGE_TYPE_LIBRARY_ARTIST")) {
            return true;
        }
        return (str2 == null && zp8.N(str, "UC", false)) || zp8.N(str, "FEmusic_library_privately_owned_artist", false);
    }

    public static final boolean h(my8 my8Var) {
        return tt3.o0(my8Var.b, "MUSIC_PAGE_TYPE_NON_MUSIC_AUDIO_TRACK_PAGE") || zp8.N(my8Var.a, "MPED", false);
    }

    public static final boolean i(my8 my8Var) {
        String str = my8Var.b;
        if (tt3.o0(str, "MUSIC_PAGE_TYPE_PLAYLIST")) {
            return true;
        }
        return str == null && zp8.N(my8Var.a, "VL", false);
    }

    public static final boolean j(my8 my8Var) {
        my8Var.getClass();
        return tt3.o0(my8Var.b, "MUSIC_PAGE_TYPE_PODCAST_SHOW_DETAIL_PAGE") || zp8.N(my8Var.a, "MPSP", false);
    }

    public static final kj4 k(h34 h34Var) {
        qy8 qy8VarQ = q(h34Var);
        if (qy8VarQ instanceof ny8) {
            ny8 ny8Var = (ny8) qy8VarQ;
            String str = ny8Var.a;
            return new kj4((String) null, ny8Var.d, ny8Var.b, str, (String) null, 17);
        }
        if (qy8VarQ instanceof my8) {
            my8 my8Var = (my8) qy8VarQ;
            return new kj4(my8Var.a, my8Var.c, (String) null, (String) null, my8Var.b, 12);
        }
        if (qy8VarQ instanceof oy8) {
            oy8 oy8Var = (oy8) qy8VarQ;
            return new kj4((String) null, oy8Var.b, oy8Var.a, (String) null, (String) null, 25);
        }
        if (qy8VarQ == null) {
            return null;
        }
        k91.d();
        return null;
    }

    public static final boolean l(String str) {
        for (int i = 0; i < str.length(); i++) {
            if (Character.isDigit(str.charAt(i))) {
                return true;
            }
        }
        return false;
    }

    public static final p30 m(h34 h34Var) {
        List<h34> listR = ym8.r(ym8.f(h34Var, "menu", "menuRenderer", "items"));
        String str = null;
        if (listR.isEmpty()) {
            return new p30(null, null, null, null);
        }
        String str2 = null;
        String str3 = null;
        String strX = null;
        for (h34 h34Var2 : listR) {
            h34 h34VarF = ym8.f(h34Var2, "toggleMenuServiceItemRenderer");
            if (h34VarF != null) {
                String strX2 = ym8.x(ym8.f(h34VarF, "defaultIcon", "iconType"));
                if (strX2 == null) {
                    strX2 = "";
                }
                String strX3 = ym8.x(ym8.f(ym8.f(h34VarF, "defaultServiceEndpoint"), "feedbackEndpoint", "feedbackToken"));
                String strX4 = ym8.x(ym8.f(ym8.f(h34VarF, "toggledServiceEndpoint"), "feedbackEndpoint", "feedbackToken"));
                if (strX3 != null || strX4 != null) {
                    if (rp8.R(strX2, "LIBRARY_ADD", false) || strX2.equals("BOOKMARK_BORDER")) {
                        str2 = strX4;
                        str = strX3;
                    } else if (rp8.R(strX2, "LIBRARY_SAVED", false) || rp8.R(strX2, "LIBRARY_REMOVE", false) || strX2.equals("BOOKMARK")) {
                        str = strX4;
                        str2 = strX3;
                    }
                }
            }
            h34 h34VarF2 = ym8.f(h34Var2, "menuServiceItemRenderer");
            if (h34VarF2 != null) {
                String strX5 = ym8.x(ym8.f(h34VarF2, "icon", "iconType"));
                String str4 = strX5 != null ? strX5 : "";
                String strX6 = ym8.x(ym8.f(ym8.f(h34VarF2, "serviceEndpoint"), "feedbackEndpoint", "feedbackToken"));
                if (strX6 != null && (str4.equals("DELETE") || rp8.R(str4, "REMOVE_FROM_HISTORY", false))) {
                    str3 = strX6;
                }
            }
            if (strX == null) {
                ArrayList arrayList = new ArrayList();
                ym8.i("musicDeletePrivatelyOwnedEntityCommand", arrayList, h34Var2);
                h34 h34Var3 = (h34) i81.L0(arrayList);
                if (h34Var3 != null) {
                    strX = ym8.x(ym8.f(h34Var3, "entityId"));
                }
            }
        }
        return new p30(str, str2, str3, strX);
    }

    public static final oc9 n(h34 h34Var) {
        String string;
        String strX = ym8.x(ym8.f(h34Var, "videoId"));
        if (strX != null) {
            w30 w30VarO = o(ym8.w(ym8.f(h34Var, "longBylineText")));
            qy8 qy8VarQ = q(ym8.f(h34Var, "navigationEndpoint"));
            ny8 ny8Var = qy8VarQ instanceof ny8 ? (ny8) qy8VarQ : null;
            boolean zO0 = tt3.o0(ny8Var != null ? ny8Var.c : null, "MUSIC_VIDEO_TYPE_PODCAST_EPISODE");
            String strY = ym8.y(ym8.f(h34Var, "title"));
            if (strY != null && (string = rp8.D0(strY).toString()) != null) {
                ArrayList arrayList = (ArrayList) w30VarO.a;
                boolean zIsEmpty = arrayList.isEmpty();
                List listE = arrayList;
                if (zIsEmpty) {
                    listE = zO0 ? ge2.X : e(w30VarO);
                }
                ad adVar = (ad) w30VarO.b;
                if (adVar == null) {
                    adVar = (ad) w30VarO.f;
                }
                Integer numC = c(ym8.y(ym8.f(h34Var, "lengthText")));
                if (numC == null) {
                    numC = (Integer) w30VarO.d;
                }
                return new oc9(strX, string, listE, adVar, numC, s(h34Var), d(h34Var), t(ny8Var != null ? ny8Var.c : null), null, null, zO0, null, null, 129792);
            }
        }
        return null;
    }

    public static final w30 o(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                break;
            }
            Object obj = arrayList.get(i);
            i++;
            x34 x34Var = (x34) obj;
            String strX = ym8.x(ym8.f(x34Var, "text"));
            if (tt3.o0(rp8.D0(strX != null ? strX : "").toString(), "•")) {
                if (!arrayList3.isEmpty()) {
                    arrayList2.add(arrayList3);
                }
                arrayList3 = new ArrayList();
            } else {
                arrayList3.add(x34Var);
            }
        }
        if (!arrayList3.isEmpty()) {
            arrayList2.add(arrayList3);
        }
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        Iterator it = arrayList2.iterator();
        it.getClass();
        ad adVar = null;
        Integer numC = null;
        Integer numValueOf = null;
        ad adVar2 = null;
        while (it.hasNext()) {
            Object next = it.next();
            next.getClass();
            List<x34> list = (List) next;
            String string = rp8.D0(i81.Q0(list, "", null, null, new ov3((byte) 15), 30)).toString();
            ArrayList arrayList6 = new ArrayList();
            for (x34 x34Var2 : list) {
                qy8 qy8VarQ = q(ym8.f(x34Var2, "navigationEndpoint"));
                my8 my8Var = qy8VarQ instanceof my8 ? (my8) qy8VarQ : null;
                g76 g76Var = my8Var != null ? new g76(x34Var2, my8Var) : null;
                if (g76Var != null) {
                    arrayList6.add(g76Var);
                }
            }
            if (!arrayList6.isEmpty()) {
                int size2 = arrayList6.size();
                int i2 = 0;
                while (i2 < size2) {
                    Object obj2 = arrayList6.get(i2);
                    i2++;
                    if (g((my8) ((g76) obj2).Y)) {
                        int size3 = arrayList6.size();
                        int i3 = 0;
                        while (i3 < size3) {
                            Object obj3 = arrayList6.get(i3);
                            i3++;
                            g76 g76Var2 = (g76) obj3;
                            x34 x34Var3 = (x34) g76Var2.X;
                            my8 my8Var2 = (my8) g76Var2.Y;
                            if (g(my8Var2)) {
                                String strX2 = ym8.x(ym8.f(x34Var3, "text"));
                                if (strX2 == null) {
                                    strX2 = "";
                                }
                                arrayList4.add(new fv(rp8.D0(strX2).toString(), my8Var2.a));
                            }
                        }
                    }
                }
            }
            if (!arrayList6.isEmpty()) {
                int size4 = arrayList6.size();
                int i4 = 0;
                while (i4 < size4) {
                    Object obj4 = arrayList6.get(i4);
                    i4++;
                    if (f((my8) ((g76) obj4).Y)) {
                        int size5 = arrayList6.size();
                        int i5 = 0;
                        while (i5 < size5) {
                            Object obj5 = arrayList6.get(i5);
                            i5++;
                            g76 g76Var3 = (g76) obj5;
                            if (f((my8) g76Var3.Y)) {
                                x34 x34Var4 = (x34) g76Var3.X;
                                my8 my8Var3 = (my8) g76Var3.Y;
                                String strX3 = ym8.x(ym8.f(x34Var4, "text"));
                                if (strX3 == null) {
                                    strX3 = "";
                                }
                                adVar = new ad(rp8.D0(strX3).toString(), my8Var3.a);
                            }
                        }
                        w57.n("Collection contains no element matching the predicate.");
                        return null;
                    }
                }
            }
            if (!arrayList6.isEmpty()) {
                int size6 = arrayList6.size();
                int i6 = 0;
                while (i6 < size6) {
                    Object obj6 = arrayList6.get(i6);
                    i6++;
                    if (j((my8) ((g76) obj6).Y)) {
                        int size7 = arrayList6.size();
                        int i7 = 0;
                        while (i7 < size7) {
                            Object obj7 = arrayList6.get(i7);
                            i7++;
                            g76 g76Var4 = (g76) obj7;
                            if (j((my8) g76Var4.Y)) {
                                x34 x34Var5 = (x34) g76Var4.X;
                                my8 my8Var4 = (my8) g76Var4.Y;
                                String strX4 = ym8.x(ym8.f(x34Var5, "text"));
                                if (strX4 == null) {
                                    strX4 = "";
                                }
                                String string2 = rp8.D0(strX4).toString();
                                String strW0 = rp8.w0(string2, ' ');
                                String lowerCase = strW0.toLowerCase(Locale.ROOT);
                                lowerCase.getClass();
                                if (d.contains(lowerCase) && string2.length() > strW0.length()) {
                                    string2 = rp8.D0(string2.substring(strW0.length())).toString();
                                }
                                adVar2 = new ad(string2, my8Var4.a);
                            }
                        }
                        w57.n("Collection contains no element matching the predicate.");
                        return null;
                    }
                }
            }
            if (c(string) != null) {
                numC = c(string);
            } else if (b.d(string)) {
                numValueOf = Integer.valueOf(Integer.parseInt(string));
            } else if (string.length() > 0) {
                arrayList5.add(string);
            }
        }
        w30 w30Var = new w30();
        w30Var.a = arrayList4;
        w30Var.b = adVar;
        w30Var.d = numC;
        w30Var.e = numValueOf;
        w30Var.c = arrayList5;
        w30Var.f = adVar2;
        return w30Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0238  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0236  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final sp5 p(h34 h34Var) {
        String string;
        ArrayList arrayList;
        String str;
        Integer num;
        Object obj;
        Integer num2;
        boolean z;
        Object obj2;
        String str2;
        String str3;
        boolean z2;
        ny8 ny8Var;
        boolean z3;
        List list;
        Object obj3;
        ny8 ny8Var2;
        List listR = ym8.r(ym8.f(h34Var, "flexColumns"));
        ArrayList arrayList2 = new ArrayList(j81.r0(listR, 10));
        Iterator it = listR.iterator();
        while (it.hasNext()) {
            arrayList2.add(ym8.f((h34) it.next(), "musicResponsiveListItemFlexColumnRenderer", "text"));
        }
        List listR2 = ym8.r(ym8.f(h34Var, "fixedColumns"));
        ArrayList arrayList3 = new ArrayList(j81.r0(listR2, 10));
        Iterator it2 = listR2.iterator();
        while (it2.hasNext()) {
            arrayList3.add(ym8.f((h34) it2.next(), "musicResponsiveListItemFixedColumnRenderer", "text"));
        }
        ArrayList arrayListW = ym8.w((h34) i81.L0(arrayList2));
        String strY = ym8.y((h34) i81.L0(arrayList2));
        if (strY == null || (string = rp8.D0(strY).toString()) == null) {
            return null;
        }
        List listF0 = i81.F0(arrayList2, 1);
        ArrayList arrayList4 = new ArrayList();
        Iterator it3 = listF0.iterator();
        int i = 0;
        while (true) {
            boolean zHasNext = it3.hasNext();
            List listE = ge2.X;
            x34 x34Var = f;
            if (!zHasNext) {
                ArrayList arrayList5 = new ArrayList();
                int size = arrayList3.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj4 = arrayList3.get(i2);
                    i2++;
                    n81.v0(arrayList5, i81.b1(r55.Y(x34Var), ym8.w((h34) obj4)));
                }
                w30 w30VarO = o(i81.b1(arrayList4, arrayList5));
                ArrayList arrayList6 = (ArrayList) w30VarO.a;
                ArrayList arrayList7 = (ArrayList) w30VarO.c;
                ArrayList arrayListS = s(h34Var);
                qy8 qy8VarQ = q(ym8.f(h34Var, "overlay", "musicItemThumbnailOverlayRenderer", "content", "musicPlayButtonRenderer", "playNavigationEndpoint"));
                ny8 ny8Var3 = qy8VarQ instanceof ny8 ? (ny8) qy8VarQ : null;
                String strX = ym8.x(ym8.f(h34Var, "playlistItemData", "videoId"));
                if (strX == null) {
                    int size2 = arrayListW.size();
                    arrayList = arrayList6;
                    int i3 = 0;
                    while (true) {
                        if (i3 >= size2) {
                            ny8Var2 = null;
                            break;
                        }
                        Object obj5 = arrayListW.get(i3);
                        int i4 = i3 + 1;
                        x34 x34Var2 = (x34) obj5;
                        int i5 = size2;
                        qy8 qy8VarQ2 = q(ym8.f(x34Var2, "navigationEndpoint"));
                        ny8Var2 = qy8VarQ2 instanceof ny8 ? (ny8) qy8VarQ2 : null;
                        if (ny8Var2 != null) {
                            break;
                        }
                        size2 = i5;
                        i3 = i4;
                    }
                    strX = ny8Var2 != null ? ny8Var2.a : null;
                    if (strX == null) {
                        strX = ny8Var3 != null ? ny8Var3.a : null;
                    }
                } else {
                    arrayList = arrayList6;
                }
                qy8 qy8VarQ3 = q(ym8.f(h34Var, "navigationEndpoint"));
                if (qy8VarQ3 == null) {
                    int size3 = arrayListW.size();
                    str = strX;
                    int i6 = 0;
                    while (true) {
                        if (i6 >= size3) {
                            qy8VarQ3 = null;
                            break;
                        }
                        Object obj6 = arrayListW.get(i6);
                        int i7 = i6 + 1;
                        int i8 = size3;
                        qy8 qy8VarQ4 = q(ym8.f((x34) obj6, "navigationEndpoint"));
                        qy8VarQ3 = qy8VarQ4 instanceof my8 ? (my8) qy8VarQ4 : null;
                        if (qy8VarQ3 != null) {
                            break;
                        }
                        i6 = i7;
                        size3 = i8;
                    }
                } else {
                    str = strX;
                }
                if (str != null && (!((z2 = qy8VarQ3 instanceof my8)) || h((my8) qy8VarQ3))) {
                    int size4 = arrayListW.size();
                    int i9 = 0;
                    while (true) {
                        if (i9 >= size4) {
                            ny8Var = null;
                            break;
                        }
                        Object obj7 = arrayListW.get(i9);
                        i9++;
                        qy8 qy8VarQ5 = q(ym8.f((x34) obj7, "navigationEndpoint"));
                        ny8Var = qy8VarQ5 instanceof ny8 ? (ny8) qy8VarQ5 : null;
                        if (ny8Var != null) {
                            break;
                        }
                    }
                    if (ny8Var == null) {
                        ny8Var = ny8Var3;
                    }
                    if (tt3.o0(ny8Var != null ? ny8Var.c : null, "MUSIC_VIDEO_TYPE_PODCAST_EPISODE")) {
                        z3 = true;
                    } else {
                        if (!tt3.o0(ny8Var3 != null ? ny8Var3.c : null, "MUSIC_VIDEO_TYPE_PODCAST_EPISODE")) {
                            my8 my8Var = z2 ? (my8) qy8VarQ3 : null;
                            if (my8Var != null) {
                                boolean zH = h(my8Var);
                                z3 = true;
                                if (!zH) {
                                    z3 = false;
                                }
                            }
                        }
                    }
                    if (arrayList.isEmpty()) {
                        if (!z3) {
                            listE = e(w30VarO);
                        }
                        list = listE;
                    } else {
                        list = arrayList;
                    }
                    ad adVar = (ad) w30VarO.b;
                    if (adVar == null) {
                        adVar = (ad) w30VarO.f;
                    }
                    Integer num3 = (Integer) w30VarO.d;
                    boolean zD = d(h34Var);
                    boolean zT = t(ny8Var != null ? ny8Var.c : null);
                    String strX2 = ym8.x(ym8.f(h34Var, "playlistItemData", "playlistSetVideoId"));
                    int size5 = arrayList7.size();
                    int i10 = 0;
                    while (true) {
                        if (i10 >= size5) {
                            obj3 = null;
                            break;
                        }
                        obj3 = arrayList7.get(i10);
                        i10++;
                        if (l((String) obj3) && !z3) {
                            break;
                        }
                    }
                    return u(new oc9(str, string, list, adVar, num3, arrayListS, zD, zT, strX2, (String) obj3, z3, z3 ? (String) i81.L0(arrayList7) : null, null, 126976), m(h34Var));
                }
                my8 my8Var2 = qy8VarQ3 instanceof my8 ? (my8) qy8VarQ3 : null;
                if (my8Var2 == null) {
                    return null;
                }
                String str4 = my8Var2.a;
                if (j(my8Var2)) {
                    fv fvVar = (fv) i81.L0(arrayList);
                    if (fvVar == null) {
                        fvVar = (fv) i81.L0(e(w30VarO));
                    }
                    return new nj6(str4, string, fvVar, (List) arrayListS, (String) i81.S0(arrayList7), true, (Integer) null, 64);
                }
                if (f(my8Var2)) {
                    List listE2 = arrayList.isEmpty() ? e(w30VarO) : arrayList;
                    Integer num4 = (Integer) w30VarO.e;
                    boolean zD2 = d(h34Var);
                    int size6 = arrayList7.size();
                    int i11 = 0;
                    while (true) {
                        if (i11 >= size6) {
                            num2 = num4;
                            z = zD2;
                            obj2 = null;
                            break;
                        }
                        obj2 = arrayList7.get(i11);
                        i11++;
                        num2 = num4;
                        z = zD2;
                        String lowerCase = ((String) obj2).toLowerCase(Locale.ROOT);
                        lowerCase.getClass();
                        if (d.contains(lowerCase)) {
                            break;
                        }
                        num4 = num2;
                        zD2 = z;
                    }
                    String str5 = (String) obj2;
                    if (ny8Var3 == null || (str3 = ny8Var3.b) == null) {
                        qy8 qy8VarQ6 = q(ym8.f(h34Var, "overlay", "musicItemThumbnailOverlayRenderer", "content", "musicPlayButtonRenderer", "playNavigationEndpoint"));
                        oy8 oy8Var = qy8VarQ6 instanceof oy8 ? (oy8) qy8VarQ6 : null;
                        str2 = oy8Var != null ? oy8Var.a : null;
                    } else {
                        str2 = str3;
                    }
                    return new bc(str4, string, listE2, num2, arrayListS, z, str5, str2);
                }
                if (g(my8Var2)) {
                    int size7 = arrayList7.size();
                    int i12 = 0;
                    while (true) {
                        if (i12 >= size7) {
                            obj = null;
                            break;
                        }
                        Object obj8 = arrayList7.get(i12);
                        i12++;
                        if (l((String) obj8)) {
                            obj = obj8;
                            break;
                        }
                    }
                    return new yt(str4, string, arrayListS, (String) obj, tt3.o0(my8Var2.b, "MUSIC_PAGE_TYPE_USER_CHANNEL"));
                }
                if (!i(my8Var2)) {
                    return null;
                }
                String strM0 = rp8.m0(str4, "VL");
                fv fvVar2 = (fv) i81.L0(arrayList);
                if (fvVar2 == null) {
                    fvVar2 = (fv) i81.L0(e(w30VarO));
                }
                fv fvVar3 = fvVar2;
                String str6 = (String) i81.S0(arrayList7);
                int size8 = arrayList7.size();
                int i13 = 0;
                while (true) {
                    if (i13 >= size8) {
                        num = null;
                        break;
                    }
                    Object obj9 = arrayList7.get(i13);
                    i13++;
                    Integer numB = b((String) obj9);
                    if (numB != null) {
                        num = numB;
                        break;
                    }
                }
                return new nj6(strM0, string, fvVar3, (List) arrayListS, str6, false, num, 32);
            }
            Object next = it3.next();
            int i14 = i + 1;
            if (i < 0) {
                r55.l0();
                throw null;
            }
            h34 h34Var2 = (h34) next;
            if (i > 0) {
                listE = r55.Y(x34Var);
            }
            n81.v0(arrayList4, i81.b1(listE, ym8.w(h34Var2)));
            i = i14;
        }
    }

    public static final qy8 q(h34 h34Var) {
        String strX;
        if (h34Var == null) {
            return null;
        }
        h34 h34VarF = ym8.f(h34Var, "watchEndpoint");
        if (h34VarF != null) {
            return new ny8(ym8.x(ym8.f(h34VarF, "videoId")), ym8.x(ym8.f(h34VarF, "playlistId")), ym8.x(ym8.f(h34VarF, "watchEndpointMusicSupportedConfigs", "watchEndpointMusicConfig", "musicVideoType")), ym8.x(ym8.f(h34VarF, "params")));
        }
        h34 h34VarF2 = ym8.f(h34Var, "browseEndpoint");
        if (h34VarF2 != null) {
            String strX2 = ym8.x(ym8.f(h34VarF2, "browseId"));
            if (strX2 == null) {
                return null;
            }
            return new my8(strX2, ym8.x(ym8.f(h34VarF2, "browseEndpointContextSupportedConfigs", "browseEndpointContextMusicConfig", "pageType")), ym8.x(ym8.f(h34VarF2, "params")));
        }
        h34 h34VarF3 = ym8.f(h34Var, "watchPlaylistEndpoint");
        if (h34VarF3 == null || (strX = ym8.x(ym8.f(h34VarF3, "playlistId"))) == null) {
            return null;
        }
        return new oy8(strX, ym8.x(ym8.f(h34VarF3, "params")));
    }

    public static final ArrayList r(h34 h34Var) {
        e99 e99Var;
        List<h34> listR = ym8.r(h34Var);
        ArrayList arrayList = new ArrayList();
        for (h34 h34Var2 : listR) {
            String strX = ym8.x(ym8.f(h34Var2, "url"));
            if (strX == null) {
                e99Var = null;
            } else {
                if (zp8.N(strX, "//", false)) {
                    strX = "https:".concat(strX);
                }
                Long lU = ym8.u(ym8.f(h34Var2, "width"));
                int iLongValue = lU != null ? (int) lU.longValue() : 0;
                Long lU2 = ym8.u(ym8.f(h34Var2, "height"));
                e99Var = new e99(strX, iLongValue, lU2 != null ? (int) lU2.longValue() : 0);
            }
            if (e99Var != null) {
                arrayList.add(e99Var);
            }
        }
        return arrayList;
    }

    public static final ArrayList s(h34 h34Var) {
        h34 h34VarF = ym8.f(h34Var, "thumbnail", "musicThumbnailRenderer", "thumbnail", "thumbnails");
        if (h34VarF == null) {
            h34 h34VarF2 = ym8.f(h34Var, "thumbnailRenderer", "musicThumbnailRenderer", "thumbnail", "thumbnails");
            if (h34VarF2 == null && (h34VarF2 = ym8.f(h34Var, "thumbnail", "thumbnails")) == null) {
                h34 h34VarF3 = ym8.f(h34Var, "thumbnail", "croppedSquareThumbnailRenderer", "thumbnail", "thumbnails");
                if (h34VarF3 == null) {
                    h34VarF = ym8.f(h34Var, "thumbnailRenderer", "croppedSquareThumbnailRenderer", "thumbnail", "thumbnails");
                    if (h34VarF == null) {
                        h34VarF = ym8.j(h34Var, "thumbnails");
                    }
                } else {
                    h34VarF = h34VarF3;
                }
            } else {
                h34VarF = h34VarF2;
            }
        }
        return r(h34VarF);
    }

    public static final boolean t(String str) {
        return (str == null || str.equals("MUSIC_VIDEO_TYPE_ATV") || str.equals("MUSIC_VIDEO_TYPE_PODCAST_EPISODE") || str.equals("MUSIC_VIDEO_TYPE_PRIVATELY_OWNED_TRACK")) ? false : true;
    }

    public static final oc9 u(oc9 oc9Var, p30 p30Var) {
        String str = p30Var.a;
        return (str == null && p30Var.b == null && p30Var.c == null && p30Var.d == null) ? oc9Var : oc9.b(oc9Var, null, null, null, null, str, p30Var.b, p30Var.c, p30Var.d, 8191);
    }
}
