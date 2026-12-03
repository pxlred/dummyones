package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ib0 implements o45 {
    public final /* synthetic */ byte a;
    public final Object b;

    public ib0(ya4 ya4Var, byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.b = ya4Var;
                ww6 ww6Var = fe8.i0;
                break;
            case 2:
                this.b = ya4Var;
                ww6 ww6Var2 = fe8.i0;
                break;
            default:
                this.b = ya4Var;
                ww6 ww6Var3 = fe8.i0;
                break;
        }
    }

    /* JADX WARN: Path cross not found for [B:272:0x052a, B:266:0x0517], limit reached: 317 */
    /* JADX WARN: Path cross not found for [B:275:0x0536, B:277:0x053c], limit reached: 317 */
    /* JADX WARN: Path cross not found for [B:290:0x05a6, B:286:0x059c], limit reached: 317 */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0296  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x0375  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x039c A[PHI: r6
      0x039c: PHI (r6v33 b15) = (r6v21 b15), (r6v25 b15), (r6v36 b15) binds: [B:225:0x03da, B:216:0x03c1, B:203:0x039a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:205:0x039f  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x03c4  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x03e4  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x0475  */
    /* JADX WARN: Removed duplicated region for block: B:264:0x04ef  */
    /* JADX WARN: Removed duplicated region for block: B:281:0x057d  */
    /* JADX WARN: Removed duplicated region for block: B:284:0x058a  */
    /* JADX WARN: Removed duplicated region for block: B:295:0x05c8  */
    /* JADX WARN: Removed duplicated region for block: B:296:0x05cb  */
    /* JADX WARN: Removed duplicated region for block: B:306:0x05ff  */
    /* JADX WARN: Removed duplicated region for block: B:307:0x0605  */
    /* JADX WARN: Removed duplicated region for block: B:339:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:347:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0093 A[Catch: Exception -> 0x00ba, CancellationException -> 0x00c0, TryCatch #2 {CancellationException -> 0x00c0, Exception -> 0x00ba, blocks: (B:14:0x0044, B:36:0x008e, B:39:0x0093, B:42:0x00a0, B:17:0x004e, B:30:0x007c, B:33:0x0083, B:27:0x0067), top: B:309:0x003e }] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0033  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:281:0x057d -> B:282:0x0584). Please report as a decompilation issue!!! */
    @Override // defpackage.o45
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(yc8 yc8Var, ek1 ek1Var) {
        hb0 hb0Var;
        Iterator it;
        hb0 hb0Var2;
        de8 de8VarM;
        String str;
        Object objJ;
        wg9 wg9VarD;
        ht0 ht0Var;
        y48 y48Var;
        b15 b15Var;
        b15 b15VarH;
        ht0 ht0Var2;
        cj9 cj9Var;
        String strValueOf;
        h34 h34VarF;
        String strI;
        String lowerCase;
        Long lValueOf;
        b15 b15VarH2;
        ht0 ht0Var3;
        s4a s4aVar;
        l05 l05Var;
        yc8 yc8Var2 = yc8Var;
        byte b = this.a;
        jm1 jm1Var = jm1.X;
        be8 be8Var = be8.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                if (ek1Var instanceof hb0) {
                    hb0Var = (hb0) ek1Var;
                    int i = hb0Var.n0;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        hb0Var.n0 = i - Integer.MIN_VALUE;
                    } else {
                        hb0Var = new hb0(this, (fk1) ek1Var);
                    }
                }
                Object obj2 = hb0Var.l0;
                int i2 = hb0Var.n0;
                if (i2 == 0) {
                    x32.R(obj2);
                    Map map = ab9.a;
                    String str2 = yc8Var2.a;
                    String strQ = ab9.q(str2);
                    String strA = ab9.a(str2);
                    it = (!tt3.o0(strA, strQ) ? r55.Z(new g76(strQ, Boolean.FALSE), new g76(strA, Boolean.valueOf(!ab9.r(str2).isEmpty()))) : r55.Y(new g76(strQ, Boolean.FALSE))).iterator();
                    hb0Var2 = hb0Var;
                    de8VarM = be8Var;
                    if (it.hasNext()) {
                    }
                } else {
                    if (i2 != 1) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    boolean z = hb0Var.k0;
                    it = hb0Var.j0;
                    de8 de8Var = hb0Var.i0;
                    yc8 yc8Var3 = hb0Var.h0;
                    x32.R(obj2);
                    boolean z2 = z;
                    hb0Var2 = hb0Var;
                    yc8Var2 = yc8Var3;
                    rg3 rg3Var = (rg3) obj2;
                    if (rg3Var instanceof qg3) {
                        String strI2 = zr8.i(zr8.f(zr8.g(((qg3) rg3Var).b), "ttml"));
                        if (strI2 != null && (wg9VarD = rg9.d(strI2)) != null) {
                            b15 b15Var2 = wg9VarD.a;
                            if (!b15Var2.c()) {
                                ht0Var = new ht0(fe8.k0, b15Var2, null, null, wg9VarD.b, false, z2, null, 128);
                            }
                            if (ht0Var == null) {
                                List listY = r55.Y(ht0Var);
                                ArrayList arrayList = new ArrayList();
                                for (Object obj3 : listY) {
                                    if (!((ht0) obj3).b.c()) {
                                        arrayList.add(obj3);
                                    }
                                }
                                return arrayList.isEmpty() ? be8Var : new ae8(arrayList);
                            }
                            de8VarM = de8Var;
                        }
                        ht0Var = null;
                        if (ht0Var == null) {
                        }
                    } else {
                        de8VarM = k02.m(rg3Var);
                    }
                    if (it.hasNext()) {
                        g76 g76Var = (g76) it.next();
                        String str3 = (String) g76Var.X;
                        boolean zBooleanValue = ((Boolean) g76Var.Y).booleanValue();
                        g76 g76Var2 = new g76("s", str3);
                        g76 g76Var3 = new g76("a", yc8Var2.a());
                        Integer num = yc8Var2.d;
                        if (num != null) {
                            if (num.intValue() <= 0) {
                                num = null;
                            }
                            String strValueOf2 = num != null ? String.valueOf(num.intValue()) : null;
                            g76 g76Var4 = new g76("d", strValueOf2);
                            str = yc8Var2.c;
                            if (str != null || rp8.e0(str)) {
                                str = null;
                            }
                            String strK = zr8.k("https://lyrics-api.boidu.dev/getLyrics", g76Var2, g76Var3, g76Var4, new g76("al", str));
                            Map mapSingletonMap = Collections.singletonMap("User-Agent", mf0.a("ua.chrome140").concat(" Auvalys"));
                            mapSingletonMap.getClass();
                            hb0Var2.h0 = yc8Var2;
                            hb0Var2.i0 = de8VarM;
                            hb0Var2.j0 = it;
                            hb0Var2.k0 = zBooleanValue;
                            hb0Var2.n0 = 1;
                            objJ = ya4.J((ya4) obj, strK, mapSingletonMap, 0L, hb0Var2, 124);
                            if (objJ != jm1Var) {
                                return jm1Var;
                            }
                            de8Var = de8VarM;
                            obj2 = objJ;
                            z2 = zBooleanValue;
                            rg3 rg3Var2 = (rg3) obj2;
                            if (rg3Var2 instanceof qg3) {
                            }
                            if (it.hasNext()) {
                                return de8VarM;
                            }
                        }
                        g76 g76Var42 = new g76("d", strValueOf2);
                        str = yc8Var2.c;
                        if (str != null) {
                        }
                        str = null;
                        String strK2 = zr8.k("https://lyrics-api.boidu.dev/getLyrics", g76Var2, g76Var3, g76Var42, new g76("al", str));
                        Map mapSingletonMap2 = Collections.singletonMap("User-Agent", mf0.a("ua.chrome140").concat(" Auvalys"));
                        mapSingletonMap2.getClass();
                        hb0Var2.h0 = yc8Var2;
                        hb0Var2.i0 = de8VarM;
                        hb0Var2.j0 = it;
                        hb0Var2.k0 = zBooleanValue;
                        hb0Var2.n0 = 1;
                        objJ = ya4.J((ya4) obj, strK2, mapSingletonMap2, 0L, hb0Var2, 124);
                        if (objJ != jm1Var) {
                        }
                    }
                }
                break;
            case 1:
                if (ek1Var instanceof y48) {
                    y48Var = (y48) ek1Var;
                    int i3 = y48Var.k0;
                    if ((i3 & Integer.MIN_VALUE) != 0) {
                        y48Var.k0 = i3 - Integer.MIN_VALUE;
                    } else {
                        y48Var = new y48(this, (fk1) ek1Var);
                    }
                }
                Object objJ2 = y48Var.i0;
                int i4 = y48Var.k0;
                if (i4 == 0) {
                    x32.R(objJ2);
                    String str4 = yc8Var2.e;
                    if (str4 != null) {
                        if (!yc8Var2.b()) {
                            str4 = null;
                        }
                        if (str4 != null) {
                            String strConcat = "https://api-lyrics.simpmusic.org/v1/".concat(str4);
                            y48Var.h0 = yc8Var2;
                            y48Var.k0 = 1;
                            objJ2 = ya4.J((ya4) obj, strConcat, null, 0L, y48Var, 126);
                            if (objJ2 == jm1Var) {
                                return jm1Var;
                            }
                        }
                    }
                    return be8Var;
                }
                if (i4 != 1) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yc8Var2 = y48Var.h0;
                x32.R(objJ2);
                rg3 rg3Var3 = (rg3) objJ2;
                if (!(rg3Var3 instanceof qg3)) {
                    return k02.m(rg3Var3);
                }
                String str5 = ((qg3) rg3Var3).b;
                yc8Var2.getClass();
                h34 h34VarG = zr8.g(str5);
                Iterable iterableK1 = ge2.X;
                if (h34VarG != null && !tt3.o0(zr8.b(zr8.f(h34VarG, "success")), Boolean.FALSE)) {
                    List<h34> listA = zr8.a(zr8.f(h34VarG, "data"));
                    if (listA.isEmpty()) {
                        listA = r55.a0(zr8.f(h34VarG, "data"));
                    }
                    Long lE = zr8.e(yc8Var2);
                    ArrayList arrayList2 = new ArrayList();
                    for (h34 h34Var : listA) {
                        Double dC = zr8.c(zr8.f(h34Var, "durationSeconds"));
                        Long lValueOf2 = dC != null ? Long.valueOf((long) (dC.doubleValue() * 1000.0d)) : null;
                        if (lE == null || lValueOf2 == null || Math.abs(lE.longValue() - lValueOf2.longValue()) <= 10000) {
                            String strI3 = zr8.i(zr8.f(h34Var, "richSyncLyrics"));
                            if (strI3 == null) {
                                String strI4 = zr8.i(zr8.f(h34Var, "syncedLyrics"));
                                if (strI4 == null) {
                                    String strI5 = zr8.i(zr8.f(h34Var, "plainLyric"));
                                    if (strI5 != null) {
                                        if (rp8.e0(strI5)) {
                                            strI5 = null;
                                        }
                                        if (strI5 != null) {
                                            b15VarH = zr8.h(strI5);
                                            b15Var = b15VarH;
                                            ht0Var2 = b15Var == null ? null : new ht0(fe8.o0, b15Var, zr8.i(zr8.f(h34Var, "songTitle")), zr8.i(zr8.f(h34Var, "artistName")), lValueOf2, false, false, zr8.i(zr8.f(h34Var, "albumName")), 96);
                                        }
                                    }
                                    b15Var = null;
                                    if (b15Var == null) {
                                    }
                                } else {
                                    if (rp8.e0(strI4)) {
                                        strI4 = null;
                                    }
                                    if (strI4 != null) {
                                        b15VarH = zz4.d(strI4);
                                        if (!b15VarH.b()) {
                                            b15VarH = null;
                                        }
                                        if (b15VarH != null) {
                                            b15Var = b15VarH;
                                            if (b15Var == null) {
                                            }
                                        }
                                    }
                                }
                            } else {
                                if (rp8.e0(strI3)) {
                                    strI3 = null;
                                }
                                if (strI3 != null) {
                                    b15VarH = zz4.d(strI3);
                                    if (b15VarH.b != su8.X) {
                                        b15VarH = null;
                                    }
                                    if (b15VarH != null) {
                                    }
                                }
                            }
                        }
                        if (ht0Var2 != null) {
                            arrayList2.add(ht0Var2);
                        }
                    }
                    iterableK1 = i81.k1(arrayList2, eh9.c0(new fs7(this), new x48(yc8Var2, (byte) 0)));
                }
                ArrayList arrayList3 = new ArrayList();
                for (Object obj4 : iterableK1) {
                    if (!((ht0) obj4).b.c()) {
                        arrayList3.add(obj4);
                    }
                }
                if (!arrayList3.isEmpty()) {
                    return new ae8(arrayList3);
                }
                return be8Var;
            case 2:
                if (ek1Var instanceof cj9) {
                    cj9Var = (cj9) ek1Var;
                    int i5 = cj9Var.j0;
                    if ((i5 & Integer.MIN_VALUE) != 0) {
                        cj9Var.j0 = i5 - Integer.MIN_VALUE;
                    } else {
                        cj9Var = new cj9(this, (fk1) ek1Var);
                    }
                }
                Object objJ3 = cj9Var.h0;
                int i6 = cj9Var.j0;
                if (i6 == 0) {
                    x32.R(objJ3);
                    Map map2 = ab9.a;
                    g76 g76Var5 = new g76("song", ab9.q(yc8Var2.a));
                    g76 g76Var6 = new g76("artist", yc8Var2.a());
                    String str6 = yc8Var2.c;
                    if (str6 == null || rp8.e0(str6)) {
                        str6 = null;
                    }
                    g76 g76Var7 = new g76("album", str6);
                    Integer num2 = yc8Var2.d;
                    if (num2 == null) {
                        strValueOf = null;
                        String strK3 = zr8.k("https://unison.boidu.dev/lyrics", g76Var5, g76Var6, g76Var7, new g76("duration", strValueOf));
                        cj9Var.j0 = 1;
                        objJ3 = ya4.J((ya4) obj, strK3, null, 0L, cj9Var, 126);
                        if (objJ3 == jm1Var) {
                            return jm1Var;
                        }
                    } else {
                        if (num2.intValue() <= 0) {
                            num2 = null;
                        }
                        if (num2 != null) {
                            strValueOf = String.valueOf(num2.intValue());
                        }
                        String strK32 = zr8.k("https://unison.boidu.dev/lyrics", g76Var5, g76Var6, g76Var7, new g76("duration", strValueOf));
                        cj9Var.j0 = 1;
                        objJ3 = ya4.J((ya4) obj, strK32, null, 0L, cj9Var, 126);
                        if (objJ3 == jm1Var) {
                        }
                    }
                } else {
                    if (i6 != 1) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(objJ3);
                }
                rg3 rg3Var4 = (rg3) objJ3;
                if (!(rg3Var4 instanceof qg3)) {
                    return k02.m(rg3Var4);
                }
                h34 h34VarG2 = zr8.g(((qg3) rg3Var4).b);
                if (h34VarG2 != null && !tt3.o0(zr8.b(zr8.f(h34VarG2, "success")), Boolean.FALSE) && (h34VarF = zr8.f(h34VarG2, "data")) != null && (strI = zr8.i(zr8.f(h34VarF, "lyrics"))) != null) {
                    if (rp8.e0(strI)) {
                        strI = null;
                    }
                    if (strI != null) {
                        String strI6 = zr8.i(zr8.f(h34VarF, "format"));
                        if (strI6 != null) {
                            lowerCase = strI6.toLowerCase(Locale.ROOT);
                            lowerCase.getClass();
                        } else {
                            lowerCase = null;
                        }
                        if (lowerCase == null) {
                            lowerCase = "";
                        }
                        Double dC2 = zr8.c(zr8.f(h34VarF, "duration"));
                        if (dC2 != null) {
                            double dDoubleValue = dC2.doubleValue();
                            if (dDoubleValue <= 10000.0d) {
                                dDoubleValue *= 1000.0d;
                            }
                            lValueOf = Long.valueOf((long) dDoubleValue);
                        } else {
                            lValueOf = null;
                        }
                        if (lowerCase.equals("ttml") || zp8.N(rp8.H0(strI).toString(), "<", false)) {
                            wg9 wg9VarD2 = rg9.d(strI);
                            if (wg9VarD2 != null) {
                                if (lValueOf == null) {
                                    lValueOf = wg9VarD2.b;
                                }
                                b15VarH2 = wg9VarD2.a;
                            }
                        } else {
                            b15VarH2 = lowerCase.equals("plain") ? zr8.h(strI) : zz4.d(strI);
                        }
                        b15 b15Var3 = b15VarH2;
                        ht0Var3 = b15Var3.c() ? null : new ht0(fe8.p0, b15Var3, zr8.i(zr8.f(h34VarF, "song")), zr8.i(zr8.f(h34VarF, "artist")), lValueOf, false, false, zr8.i(zr8.f(h34VarF, "album")), 96);
                    }
                }
                if (ht0Var3 != null) {
                    List listY2 = r55.Y(ht0Var3);
                    ArrayList arrayList4 = new ArrayList();
                    for (Object obj5 : listY2) {
                        if (!((ht0) obj5).b.c()) {
                            arrayList4.add(obj5);
                        }
                    }
                    if (!arrayList4.isEmpty()) {
                        return new ae8(arrayList4);
                    }
                }
                return be8Var;
            default:
                if (ek1Var instanceof s4a) {
                    s4aVar = (s4a) ek1Var;
                    int i7 = s4aVar.j0;
                    if ((i7 & Integer.MIN_VALUE) != 0) {
                        s4aVar.j0 = i7 - Integer.MIN_VALUE;
                    } else {
                        s4aVar = new s4a(this, (fk1) ek1Var);
                    }
                }
                Object objE1 = s4aVar.h0;
                int i8 = s4aVar.j0;
                try {
                    if (i8 == 0) {
                        x32.R(objE1);
                        String str7 = yc8Var2.e;
                        if (str7 != null) {
                            String str8 = yc8Var2.b() ? str7 : null;
                            if (str8 != null) {
                                s4aVar.j0 = 1;
                                objE1 = aj0.e1((aj0) obj, str8, null, null, s4aVar, 14);
                                if (objE1 == jm1Var) {
                                    return jm1Var;
                                }
                            }
                        }
                        return be8Var;
                    }
                    if (i8 != 1) {
                        if (i8 != 2) {
                            qi0.p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        x32.R(objE1);
                        l05Var = (l05) objE1;
                        if (l05Var == null) {
                            b15 b15VarH3 = zr8.h(l05Var.a);
                            if (!b15VarH3.c()) {
                                return new ae8(r55.Y(new ht0(fe8.v0, b15VarH3, null, null, null, true, false, l05Var.b, 64)));
                            }
                        }
                        return be8Var;
                    }
                    x32.R(objE1);
                    String str9 = ((x17) objE1).e;
                    if (str9 == null) {
                        return be8Var;
                    }
                    s4aVar.j0 = 2;
                    objE1 = ((aj0) obj).Q0(str9, s4aVar);
                    if (objE1 == jm1Var) {
                        return jm1Var;
                    }
                    l05Var = (l05) objE1;
                    if (l05Var == null) {
                    }
                    return be8Var;
                } catch (CancellationException e) {
                    throw e;
                } catch (Exception e2) {
                    return ut8.s(e2);
                }
        }
    }

    @Override // defpackage.o45
    public final fe8 getId() {
        switch (this.a) {
            case 0:
                return fe8.k0;
            case 1:
                return fe8.o0;
            case 2:
                return fe8.p0;
            default:
                return fe8.v0;
        }
    }

    public ib0(aj0 aj0Var) {
        this.a = (byte) 3;
        aj0Var.getClass();
        this.b = aj0Var;
        ww6 ww6Var = fe8.i0;
    }
}
