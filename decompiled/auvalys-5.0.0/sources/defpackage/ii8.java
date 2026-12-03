package defpackage;

import java.util.ArrayList;
import java.util.Base64;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ii8 {
    public static final Map a = q65.i0(new g76("libraryV3", "390c78e5b951029bad359785e69b07b536a509c581cbcd0aded5e5067f187455"), new g76("fetchPlaylist", "21ea11a6ac75a5f3e01fd365d29c18e0a4a8b7dc09f89bbb5d73910190c6acaf"), new g76("fetchLibraryTracks", "087278b20b743578a6262c2b0b4bcd20d879c503cc359a2285baf083ef944240"), new g76("profileAttributes", "08ffb4730af3746e04a8301396f20875dbbce10c75243803091a9274eacc8ac0"), new g76("searchDesktop", "eef7cc54888d91bdd6802623477873caa3948ae173a0c34fd86827b267e94c03"), new g76("canvas", "575138ab27cd5c1b3e54da54d0a7cc8d85485402de26340c2145f0f6bb5e7a9f"));
    public static final gd7 b = new gd7("src=\"(https://open\\.spotifycdn\\.com/cdn/build/web-player/[^\"]+\\.js)\"");
    public static final gd7 c = new gd7("<script id=\"appServerConfig\" type=\"text/plain\">([A-Za-z0-9+/=_-]+)</script>");
    public static final gd7 d = new gd7("\"clientVersion\":\"([^\"]+)\"");
    public static final gd7 e = new gd7("\"([A-Za-z][A-Za-z0-9_]*)\",\"(?:query|mutation)\",\"([0-9a-f]{64})\"");
    public static final gd7 f = new gd7("\\.u=([A-Za-z_$][A-Za-z0-9_$]*)=>\"\"\\+\\(\\(\\{([^\\}]*)\\}\\)\\[\\1\\]\\|\\|\\1\\)\\+\"\\.\"\\+\\(\\{([^\\}]*)\\}\\)\\[\\1\\]\\+\"\\.js\"");
    public static final gd7 g = new gd7("(\\d+):\"([^\"]+)\"");
    public static final gd7 h = new gd7("\\.p=\"(https://open\\.spotifycdn\\.com/[^\"]+/)\"");

    public static List a(hi8 hi8Var, String str) {
        Object next;
        String str2;
        List<g76> list;
        g76 g76Var;
        hi8Var.getClass();
        ArrayList arrayList = new ArrayList();
        List<String> list2 = hi8Var.b;
        Iterator it = list2.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (rp8.R((String) next, "/web-player.", false)) {
                break;
            }
        }
        String str3 = (String) next;
        if (str3 != null) {
            arrayList.add(str3);
        }
        if (str != null) {
            e75 e75VarA = gd7.a(f, str);
            if (e75VarA == null) {
                list = ge2.X;
            } else {
                CharSequence charSequence = (CharSequence) ((c75) e75VarA.a()).get(2);
                gd7 gd7Var = g;
                v42 v42VarB = gd7.b(gd7Var, charSequence);
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                n33 n33Var = new n33(v42VarB);
                while (n33Var.hasNext()) {
                    e75 e75Var = (e75) n33Var.next();
                    linkedHashMap.put(((c75) e75Var.a()).get(1), ((c75) e75Var.a()).get(2));
                }
                v42 v42VarB2 = gd7.b(gd7Var, (CharSequence) ((c75) e75VarA.a()).get(3));
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                n33 n33Var2 = new n33(v42VarB2);
                while (n33Var2.hasNext()) {
                    e75 e75Var2 = (e75) n33Var2.next();
                    linkedHashMap2.put(((c75) e75Var2.a()).get(1), ((c75) e75Var2.a()).get(2));
                }
                e75 e75VarA2 = gd7.a(h, str);
                if (e75VarA2 == null || (str2 = (String) ((c75) e75VarA2.a()).get(1)) == null) {
                    str2 = "https://open.spotifycdn.com/cdn/build/web-player/";
                }
                ArrayList arrayList2 = new ArrayList();
                for (Map.Entry entry : linkedHashMap2.entrySet()) {
                    String str4 = (String) entry.getKey();
                    String str5 = (String) entry.getValue();
                    String str6 = (String) linkedHashMap.get(str4);
                    if (str6 != null) {
                        str4 = str6;
                    }
                    int i = 0;
                    while (true) {
                        if (i >= str5.length()) {
                            g76Var = new g76(str4, u06.o(str2, str4, ".", str5, ".js"));
                            break;
                        }
                        if (!Character.isLetterOrDigit(str5.charAt(i))) {
                            g76Var = null;
                            break;
                        }
                        i++;
                    }
                    if (g76Var != null) {
                        arrayList2.add(g76Var);
                    }
                }
                list = arrayList2;
            }
            for (String str7 : r55.Z("search", "playlist", "collection", "your-library", "library", "track")) {
                for (g76 g76Var2 : list) {
                    String str8 = (String) g76Var2.X;
                    String str9 = (String) g76Var2.Y;
                    if (arrayList.size() < 8) {
                        if (rp8.R(str8, str7, false) && !arrayList.contains(str9)) {
                            arrayList.add(str9);
                        }
                    }
                }
            }
        }
        for (String str10 : list2) {
            if (arrayList.size() < 8 && !arrayList.contains(str10) && !rp8.R(str10, "/vendor~", false)) {
                arrayList.add(str10);
            }
        }
        return i81.m1(arrayList, 8);
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x00da  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static hi8 b(String str) {
        List listY;
        String strX;
        String str2;
        Object tg7Var;
        Object tg7Var2;
        Object tg7Var3;
        u42 u42Var = new u42(new ee9(gd7.b(b, str), new hg8((byte) 4)).iterator(), new fs7((byte) 14));
        if (u42Var.hasNext()) {
            Object next = u42Var.next();
            if (u42Var.hasNext()) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(next);
                while (u42Var.hasNext()) {
                    arrayList.add(u42Var.next());
                }
                listY = arrayList;
            } else {
                listY = r55.Y(next);
            }
        } else {
            listY = ge2.X;
        }
        e75 e75VarA = gd7.a(c, str);
        if (e75VarA == null || (str2 = (String) ((c75) e75VarA.a()).get(1)) == null) {
            strX = null;
        } else {
            try {
                byte[] bArrDecode = Base64.getDecoder().decode(str2);
                bArrDecode.getClass();
                tg7Var = new String(bArrDecode, cx0.a);
            } catch (Throwable th) {
                tg7Var = new tg7(th);
            }
            if (tg7Var instanceof tg7) {
                tg7Var = null;
            }
            String str3 = (String) tg7Var;
            if (str3 == null) {
                try {
                    byte[] bArrDecode2 = Base64.getUrlDecoder().decode(str2);
                    bArrDecode2.getClass();
                    tg7Var2 = new String(bArrDecode2, cx0.a);
                } catch (Throwable th2) {
                    tg7Var2 = new tg7(th2);
                }
                if (tg7Var2 instanceof tg7) {
                    tg7Var2 = null;
                }
                str3 = (String) tg7Var2;
            }
            if (str3 != null) {
                try {
                    tg7Var3 = bh8.a.d(str3);
                } catch (Throwable th3) {
                    tg7Var3 = new tg7(th3);
                }
                if (tg7Var3 instanceof tg7) {
                    tg7Var3 = null;
                }
                x34 x34Var = tg7Var3 instanceof x34 ? (x34) tg7Var3 : null;
                strX = ym8.x(x34Var != null ? (h34) x34Var.get("clientVersion") : null);
            }
        }
        if (strX == null) {
            e75 e75VarA2 = gd7.a(d, str);
            strX = e75VarA2 != null ? (String) ((c75) e75VarA2.a()).get(1) : null;
        }
        return new hi8(strX, listY);
    }

    public static LinkedHashMap c(String str) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        n33 n33Var = new n33(gd7.b(e, str));
        while (n33Var.hasNext()) {
            e75 e75Var = (e75) n33Var.next();
            linkedHashMap.putIfAbsent(((c75) e75Var.a()).get(1), ((c75) e75Var.a()).get(2));
        }
        return linkedHashMap;
    }
}
