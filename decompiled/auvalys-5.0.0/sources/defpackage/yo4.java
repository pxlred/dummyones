package defpackage;

import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class yo4 {
    public static final p34 a = o32.e(new ff4(13));

    public static Long a(x34 x34Var, String str) {
        String strA;
        Double D;
        x34Var.getClass();
        Object obj = x34Var.get(str);
        c44 c44Var = obj instanceof c44 ? (c44) obj : null;
        if (c44Var != null) {
            if (c44Var.b()) {
                c44Var = null;
            }
            if (c44Var != null && (strA = c44Var.a()) != null && (D = yp8.D(strA)) != null) {
                return Long.valueOf((long) D.doubleValue());
            }
        }
        return null;
    }

    public static ArrayList b(h34 h34Var) {
        Object tg7Var;
        Iterable iterable = h34Var instanceof w24 ? (w24) h34Var : null;
        if (iterable == null) {
            iterable = ge2.X;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            try {
                tg7Var = (yp4) a.a(yp4.Companion.serializer(), (h34) it.next());
            } catch (Throwable th) {
                tg7Var = new tg7(th);
            }
            if (tg7Var instanceof tg7) {
                tg7Var = null;
            }
            yp4 yp4Var = (yp4) tg7Var;
            if (yp4Var == null || rp8.e0(yp4Var.a)) {
                yp4Var = null;
            }
            if (yp4Var != null) {
                arrayList.add(yp4Var);
            }
        }
        return arrayList;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:210:0x0346 A[Catch: all -> 0x0081, TryCatch #0 {all -> 0x0081, blocks: (B:23:0x003d, B:27:0x004e, B:30:0x0058, B:33:0x0062, B:36:0x0076, B:39:0x0084, B:42:0x008e, B:44:0x0096, B:45:0x009a, B:51:0x00bb, B:54:0x00c1, B:56:0x00c5, B:60:0x00d0, B:62:0x00d8, B:65:0x00de, B:67:0x00e6, B:74:0x00fa, B:76:0x0106, B:78:0x010e, B:80:0x0112, B:50:0x00b5, B:81:0x011e, B:84:0x0128, B:87:0x0132, B:90:0x013a, B:93:0x0144, B:95:0x014c, B:99:0x0156, B:100:0x015d, B:103:0x0167, B:106:0x0171, B:109:0x0179, B:110:0x017e, B:113:0x0188, B:115:0x0192, B:118:0x0198, B:119:0x019a, B:120:0x01a3, B:122:0x01a9, B:127:0x01c5, B:130:0x01cb, B:132:0x01cf, B:126:0x01bf, B:133:0x01d3, B:134:0x01da, B:137:0x01e4, B:138:0x01f9, B:141:0x0203, B:144:0x020d, B:145:0x021e, B:148:0x0228, B:151:0x0234, B:152:0x0248, B:155:0x0252, B:157:0x025c, B:159:0x0268, B:160:0x0271, B:163:0x027b, B:164:0x0286, B:167:0x0290, B:169:0x029a, B:171:0x02aa, B:173:0x02b4, B:175:0x02c4, B:176:0x02cc, B:179:0x02d6, B:180:0x02da, B:183:0x02e3, B:186:0x02f7, B:190:0x0308, B:193:0x030d, B:194:0x0313, B:197:0x031c, B:198:0x031f, B:201:0x0328, B:203:0x0332, B:204:0x0336, B:207:0x033a, B:208:0x033e, B:211:0x034c, B:214:0x0361, B:210:0x0346, B:47:0x00a5, B:123:0x01af), top: B:224:0x003d, inners: #1, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:221:0x037d  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x010e A[Catch: all -> 0x0081, TryCatch #0 {all -> 0x0081, blocks: (B:23:0x003d, B:27:0x004e, B:30:0x0058, B:33:0x0062, B:36:0x0076, B:39:0x0084, B:42:0x008e, B:44:0x0096, B:45:0x009a, B:51:0x00bb, B:54:0x00c1, B:56:0x00c5, B:60:0x00d0, B:62:0x00d8, B:65:0x00de, B:67:0x00e6, B:74:0x00fa, B:76:0x0106, B:78:0x010e, B:80:0x0112, B:50:0x00b5, B:81:0x011e, B:84:0x0128, B:87:0x0132, B:90:0x013a, B:93:0x0144, B:95:0x014c, B:99:0x0156, B:100:0x015d, B:103:0x0167, B:106:0x0171, B:109:0x0179, B:110:0x017e, B:113:0x0188, B:115:0x0192, B:118:0x0198, B:119:0x019a, B:120:0x01a3, B:122:0x01a9, B:127:0x01c5, B:130:0x01cb, B:132:0x01cf, B:126:0x01bf, B:133:0x01d3, B:134:0x01da, B:137:0x01e4, B:138:0x01f9, B:141:0x0203, B:144:0x020d, B:145:0x021e, B:148:0x0228, B:151:0x0234, B:152:0x0248, B:155:0x0252, B:157:0x025c, B:159:0x0268, B:160:0x0271, B:163:0x027b, B:164:0x0286, B:167:0x0290, B:169:0x029a, B:171:0x02aa, B:173:0x02b4, B:175:0x02c4, B:176:0x02cc, B:179:0x02d6, B:180:0x02da, B:183:0x02e3, B:186:0x02f7, B:190:0x0308, B:193:0x030d, B:194:0x0313, B:197:0x031c, B:198:0x031f, B:201:0x0328, B:203:0x0332, B:204:0x0336, B:207:0x033a, B:208:0x033e, B:211:0x034c, B:214:0x0361, B:210:0x0346, B:47:0x00a5, B:123:0x01af), top: B:224:0x003d, inners: #1, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0111  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static xo4 c(String str) {
        Object tg7Var;
        String strD;
        Object tg7Var2;
        Object vo4Var;
        long j;
        Object tg7Var3;
        String strD2;
        String strD3;
        String strD4;
        Object tg7Var4;
        Integer numValueOf;
        Long lA;
        p34 p34Var = a;
        if (str.length() <= 524288) {
            try {
                Object objD = p34Var.d(str);
                tg7Var = objD instanceof x34 ? (x34) objD : null;
            } catch (Throwable th) {
                tg7Var = new tg7(th);
            }
            if (tg7Var instanceof tg7) {
                tg7Var = null;
            }
            x34 x34Var = (x34) tg7Var;
            if (x34Var != null && (strD = d(x34Var, "t")) != null) {
                try {
                } catch (Throwable th2) {
                    tg7Var2 = new tg7(th2);
                }
                switch (strD.hashCode()) {
                    case -1395728137:
                        if (strD.equals("room.suggestion")) {
                            w44 w44VarSerializer = mt4.Companion.serializer();
                            h34 h34Var = (h34) x34Var.get("song");
                            if (h34Var != null) {
                                vo4Var = new uo4((mt4) p34Var.a(w44VarSerializer, h34Var), d(x34Var, "by"));
                            }
                        } else {
                            vo4Var = new vo4();
                        }
                        return (xo4) (vo4Var instanceof tg7 ? null : vo4Var);
                    case -1276666629:
                        if (!strD.equals("presence")) {
                            vo4Var = new vo4();
                            return (xo4) (vo4Var instanceof tg7 ? null : vo4Var);
                        }
                        Long lA2 = a(x34Var, "online");
                        int iLongValue = (int) (lA2 != null ? lA2.longValue() : 0L);
                        if (iLongValue < 0) {
                            iLongValue = 0;
                        }
                        vo4Var = new qo4(iLongValue);
                        return (xo4) (vo4Var instanceof tg7 ? null : vo4Var);
                    case -146020377:
                        if (strD.equals("room.ended")) {
                            vo4Var = ko4.a;
                            return (xo4) (vo4Var instanceof tg7 ? null : vo4Var);
                        }
                        vo4Var = new vo4();
                        return (xo4) (vo4Var instanceof tg7 ? null : vo4Var);
                    case -132914754:
                        if (!strD.equals("room.state")) {
                            vo4Var = new vo4();
                            return (xo4) (vo4Var instanceof tg7 ? null : vo4Var);
                        }
                        w44 w44VarSerializer2 = js4.Companion.serializer();
                        h34 h34Var2 = (h34) x34Var.get("room");
                        if (h34Var2 == null) {
                            break;
                        } else {
                            Object objA = p34Var.a(w44VarSerializer2, h34Var2);
                            if (rp8.e0(((js4) objA).a)) {
                                objA = null;
                            }
                            js4 js4Var = (js4) objA;
                            if (js4Var != null) {
                                tg7Var2 = new to4(js4Var);
                                vo4Var = tg7Var2;
                                return (xo4) (vo4Var instanceof tg7 ? null : vo4Var);
                            }
                            break;
                        }
                    case -64530984:
                        if (strD.equals("room.kicked")) {
                            vo4Var = mo4.a;
                            return (xo4) (vo4Var instanceof tg7 ? null : vo4Var);
                        }
                        vo4Var = new vo4();
                        return (xo4) (vo4Var instanceof tg7 ? null : vo4Var);
                    case -10677491:
                        if (!strD.equals("room.member")) {
                            vo4Var = new vo4();
                            return (xo4) (vo4Var instanceof tg7 ? null : vo4Var);
                        }
                        h34 h34Var3 = (h34) x34Var.get("joined");
                        np4 np4Var = h34Var3 != null ? (np4) p34Var.a(np4.Companion.serializer(), h34Var3) : null;
                        h34 h34Var4 = (h34) x34Var.get("left");
                        vo4Var = new so4(np4Var, h34Var4 != null ? (np4) p34Var.a(np4.Companion.serializer(), h34Var4) : null);
                        return (xo4) (vo4Var instanceof tg7 ? null : vo4Var);
                    case 3548:
                        if (strD.equals("ok")) {
                            vo4Var = new no4(d(x34Var, "n"));
                            return (xo4) (vo4Var instanceof tg7 ? null : vo4Var);
                        }
                        vo4Var = new vo4();
                        return (xo4) (vo4Var instanceof tg7 ? null : vo4Var);
                    case 3446776:
                        if (!strD.equals("pong")) {
                            vo4Var = new vo4();
                            return (xo4) (vo4Var instanceof tg7 ? null : vo4Var);
                        }
                        Long lA3 = a(x34Var, "c");
                        if (lA3 != null) {
                            long jLongValue = lA3.longValue();
                            Long lA4 = a(x34Var, "s");
                            if (lA4 != null) {
                                vo4Var = new po4(jLongValue, lA4.longValue());
                                return (xo4) (vo4Var instanceof tg7 ? null : vo4Var);
                            }
                        }
                        break;
                    case 96784904:
                        if (!strD.equals("error")) {
                            vo4Var = new vo4();
                            return (xo4) (vo4Var instanceof tg7 ? null : vo4Var);
                        }
                        String strD5 = d(x34Var, "code");
                        if (strD5 == null) {
                            strD5 = "server";
                        }
                        String strD6 = d(x34Var, "n");
                        d(x34Var, "message");
                        vo4Var = new lo4(strD5, strD6, a(x34Var, "retry"));
                        return (xo4) (vo4Var instanceof tg7 ? null : vo4Var);
                    case 388476926:
                        if (!strD.equals("chat.history")) {
                            vo4Var = new vo4();
                            return (xo4) (vo4Var instanceof tg7 ? null : vo4Var);
                        }
                        String strD7 = d(x34Var, "ch");
                        if (strD7 != null) {
                            vo4Var = new io4(strD7, b((h34) x34Var.get("msgs")));
                            return (xo4) (vo4Var instanceof tg7 ? null : vo4Var);
                        }
                        break;
                        break;
                    case 523109719:
                        if (strD.equals("play.state")) {
                            vo4Var = new oo4((iq4) p34Var.a(iq4.Companion.serializer(), x34Var));
                            return (xo4) (vo4Var instanceof tg7 ? null : vo4Var);
                        }
                        vo4Var = new vo4();
                        return (xo4) (vo4Var instanceof tg7 ? null : vo4Var);
                    case 665315027:
                        if (!strD.equals("mod.reports")) {
                            vo4Var = new vo4();
                            return (xo4) (vo4Var instanceof tg7 ? null : vo4Var);
                        }
                        Object obj = x34Var.get("items");
                        Iterable iterable = obj instanceof w24 ? (w24) obj : null;
                        if (iterable == null) {
                            iterable = ge2.X;
                        }
                        ArrayList arrayList = new ArrayList();
                        Iterator it = iterable.iterator();
                        while (it.hasNext()) {
                            try {
                                tg7Var3 = (pr4) p34Var.a(pr4.Companion.serializer(), (h34) it.next());
                            } catch (Throwable th3) {
                                tg7Var3 = new tg7(th3);
                            }
                            if (tg7Var3 instanceof tg7) {
                                tg7Var3 = null;
                            }
                            pr4 pr4Var = (pr4) tg7Var3;
                            if (pr4Var != null) {
                                arrayList.add(pr4Var);
                            }
                        }
                        vo4Var = new ro4(arrayList);
                        return (xo4) (vo4Var instanceof tg7 ? null : vo4Var);
                    case 1012005763:
                        if (!strD.equals("chat.deleted")) {
                            vo4Var = new vo4();
                            return (xo4) (vo4Var instanceof tg7 ? null : vo4Var);
                        }
                        String strD8 = d(x34Var, "ch");
                        if (strD8 != null && (strD2 = d(x34Var, "id")) != null) {
                            vo4Var = new go4(strD8, strD2);
                            return (xo4) (vo4Var instanceof tg7 ? null : vo4Var);
                        }
                        break;
                        break;
                    case 1168654207:
                        if (!strD.equals("chat.edited")) {
                            vo4Var = new vo4();
                            return (xo4) (vo4Var instanceof tg7 ? null : vo4Var);
                        }
                        String strD9 = d(x34Var, "ch");
                        if (strD9 != null && (strD3 = d(x34Var, "id")) != null && (strD4 = d(x34Var, "text")) != null) {
                            Long lA5 = a(x34Var, "edited");
                            if (lA5 != null) {
                                long jLongValue2 = lA5.longValue();
                                if (jLongValue2 >= 0) {
                                    j = jLongValue2;
                                }
                            }
                            vo4Var = new ho4(strD9, strD3, strD4, j);
                            return (xo4) (vo4Var instanceof tg7 ? null : vo4Var);
                        }
                        break;
                        break;
                    case 1233099618:
                        if (!strD.equals("welcome")) {
                            vo4Var = new vo4();
                            return (xo4) (vo4Var instanceof tg7 ? null : vo4Var);
                        }
                        Long lA6 = a(x34Var, "time");
                        long jLongValue3 = lA6 != null ? lA6.longValue() : 0L;
                        h34 h34Var5 = (h34) x34Var.get("me");
                        if (h34Var5 != null) {
                            try {
                                tg7Var4 = (ia8) p34Var.a(ia8.Companion.serializer(), h34Var5);
                            } catch (Throwable th4) {
                                tg7Var4 = new tg7(th4);
                            }
                            if (tg7Var4 instanceof tg7) {
                                tg7Var4 = null;
                            }
                            ia8 ia8Var = (ia8) tg7Var4;
                            ia8 ia8Var2 = (ia8Var == null || rp8.e0(ia8Var.a)) ? null : ia8Var;
                            Object obj2 = x34Var.get("limits");
                            x34 x34Var2 = obj2 instanceof x34 ? (x34) obj2 : null;
                            if (x34Var2 == null || (lA = a(x34Var2, "chat_edit_min")) == null) {
                                numValueOf = null;
                                Object obj3 = x34Var.get("limits");
                                vo4Var = new wo4(jLongValue3, ia8Var2, numValueOf, o42.h0(!(obj3 instanceof x34) ? (x34) obj3 : null));
                            } else {
                                long jLongValue4 = lA.longValue();
                                if (1 > jLongValue4 || jLongValue4 >= 10081) {
                                    lA = null;
                                }
                                if (lA != null) {
                                    numValueOf = Integer.valueOf((int) lA.longValue());
                                }
                                Object obj32 = x34Var.get("limits");
                                vo4Var = new wo4(jLongValue3, ia8Var2, numValueOf, o42.h0(!(obj32 instanceof x34) ? (x34) obj32 : null));
                            }
                        }
                        return (xo4) (vo4Var instanceof tg7 ? null : vo4Var);
                    case 1436268523:
                        if (!strD.equals("chat.msg")) {
                            vo4Var = new vo4();
                            return (xo4) (vo4Var instanceof tg7 ? null : vo4Var);
                        }
                        String strD10 = d(x34Var, "ch");
                        if (strD10 == null) {
                            break;
                        } else {
                            w44 w44VarSerializer3 = yp4.Companion.serializer();
                            h34 h34Var6 = (h34) x34Var.get("msg");
                            if (h34Var6 != null) {
                                vo4Var = new jo4(strD10, (yp4) p34Var.a(w44VarSerializer3, h34Var6));
                                return (xo4) (vo4Var instanceof tg7 ? null : vo4Var);
                            }
                            break;
                        }
                }
            }
        }
        return null;
    }

    public static String d(x34 x34Var, String str) {
        Object obj = x34Var.get(str);
        c44 c44Var = obj instanceof c44 ? (c44) obj : null;
        if (c44Var != null) {
            if (!c44Var.b()) {
                c44Var = null;
            }
            if (c44Var != null) {
                return c44Var.a();
            }
        }
        return null;
    }
}
