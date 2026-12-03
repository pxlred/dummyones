package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class x5a implements o45 {
    public static final List b = r55.Z(r55.Y("jkaraoke"), r55.Z("lrclib", "jyrics", "shironet", "zingmusic", "tab4u", "zemirotdb"), r55.Z("booklet", "manual"), r55.Z("canonical", "community"));
    public final ya4 a;

    public x5a(ya4 ya4Var) {
        this.a = ya4Var;
        ww6 ww6Var = fe8.i0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:103:0x0250, code lost:
    
        if (r2 == r15) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x0252, code lost:
    
        return r15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0082, code lost:
    
        if (r2 == r15) goto L104;
     */
    /* JADX WARN: Removed duplicated region for block: B:101:0x023b  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0288  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001a  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:103:0x0250 -> B:105:0x0253). Please report as a decompilation issue!!! */
    @Override // defpackage.o45
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(yc8 yc8Var, ek1 ek1Var) {
        v5a v5aVar;
        yc8 yc8Var2;
        Iterator it;
        String simpleName;
        boolean z;
        String str;
        u5a u5aVar;
        List listA;
        u5a u5aVar2;
        b15 b15Var;
        yc8 yc8Var3 = yc8Var;
        if (ek1Var instanceof v5a) {
            v5aVar = (v5a) ek1Var;
            int i = v5aVar.n0;
            if ((i & Integer.MIN_VALUE) != 0) {
                v5aVar.n0 = i - Integer.MIN_VALUE;
            } else {
                v5aVar = new v5a(this, (fk1) ek1Var);
            }
        }
        v5a v5aVar2 = v5aVar;
        Object objJ = v5aVar2.l0;
        int i2 = v5aVar2.n0;
        boolean z2 = true;
        be8 be8Var = be8.a;
        Object obj = jm1.X;
        if (i2 == 0) {
            x32.R(objJ);
            String str2 = yc8Var3.e;
            if (str2 == null) {
                return be8Var;
            }
            if (!yc8Var3.b()) {
                str2 = null;
            }
            if (str2 == null) {
                return be8Var;
            }
            String strK = zr8.k("https://search.zemer.io/lyrics/resolve", new g76("videoId", str2));
            v5aVar2.h0 = yc8Var3;
            v5aVar2.n0 = 1;
            objJ = ya4.J(this.a, strK, null, 0L, v5aVar2, 126);
        } else if (i2 == 1) {
            yc8Var3 = v5aVar2.h0;
            x32.R(objJ);
        } else {
            if (i2 != 2) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            u5a u5aVar3 = v5aVar2.k0;
            it = v5aVar2.j0;
            simpleName = v5aVar2.i0;
            yc8Var2 = v5aVar2.h0;
            try {
                x32.R(objJ);
            } catch (CancellationException e) {
                throw e;
            } catch (Exception e2) {
                simpleName = e2.getClass().getSimpleName();
                u5aVar2 = u5aVar3;
                b15Var = null;
            }
            u5a u5aVar4 = u5aVar3;
            b15Var = (b15) objJ;
            u5aVar2 = u5aVar4;
            if (b15Var != null) {
                return new ae8(r55.Y(new ht0(fe8.t0, b15Var, u5aVar2.g, u5aVar2.h, null, true, false, u5aVar2.a, 64)));
            }
            if (it.hasNext()) {
                return simpleName != null ? new ce8(simpleName) : be8Var;
            }
            u5aVar3 = (u5a) it.next();
            v5aVar2.h0 = yc8Var2;
            v5aVar2.i0 = simpleName;
            v5aVar2.j0 = it;
            v5aVar2.k0 = u5aVar3;
            v5aVar2.n0 = 2;
            objJ = c(yc8Var2, u5aVar3, v5aVar2);
        }
        rg3 rg3Var = (rg3) objJ;
        if (!(rg3Var instanceof qg3)) {
            return k02.m(rg3Var);
        }
        h34 h34VarG = zr8.g(((qg3) rg3Var).b);
        List listK1 = ge2.X;
        if (h34VarG != null) {
            List<h34> listA2 = zr8.a(h34VarG);
            if (listA2.isEmpty()) {
                Iterator it2 = r55.Z("pointers", "results", "lyrics", "sources", "items", "data").iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        listA = null;
                        break;
                    }
                    listA = zr8.a(zr8.f(h34VarG, (String) it2.next()));
                    if (listA.isEmpty()) {
                        listA = null;
                    }
                    if (listA != null) {
                        break;
                    }
                }
                if (listA != null) {
                    listK1 = listA;
                }
                listA2 = listK1;
            }
            ArrayList arrayList = new ArrayList();
            for (h34 h34Var : listA2) {
                if (h34Var instanceof x34) {
                    z = z2;
                    x34 x34Var = (x34) h34Var;
                    String strM = jl8.m(x34Var, "type", "kind", "provider", "source", "origin");
                    if (strM == null) {
                        strM = "";
                    }
                    String lowerCase = strM.toLowerCase(Locale.ROOT);
                    lowerCase.getClass();
                    Boolean boolB = zr8.b((h34) x34Var.get("synced"));
                    boolean zR = (boolB == null && (boolB = zr8.b((h34) x34Var.get("isSynced"))) == null && (boolB = zr8.b((h34) x34Var.get("timed"))) == null) ? rp8.R(lowerCase, "karaoke", false) : boolB.booleanValue();
                    Double dC = zr8.c((h34) x34Var.get("rank"));
                    double dDoubleValue = (dC == null && (dC = zr8.c((h34) x34Var.get("score"))) == null) ? 0.0d : dC.doubleValue();
                    String strM2 = jl8.m(x34Var, "id", "ref", "lrclibId");
                    if (strM2 != null) {
                        str = strM2;
                        u5aVar = new u5a(lowerCase, zR, dDoubleValue, jl8.m(x34Var, "url", "href", "link"), str, jl8.m(x34Var, "text", "lyrics", "content", "body"), jl8.m(x34Var, "title", "song"), jl8.m(x34Var, "artist"));
                    } else {
                        Double dC2 = zr8.c((h34) x34Var.get("id"));
                        if (dC2 != null) {
                            strM2 = String.valueOf((long) dC2.doubleValue());
                            str = strM2;
                            u5aVar = new u5a(lowerCase, zR, dDoubleValue, jl8.m(x34Var, "url", "href", "link"), str, jl8.m(x34Var, "text", "lyrics", "content", "body"), jl8.m(x34Var, "title", "song"), jl8.m(x34Var, "artist"));
                        } else {
                            str = null;
                            u5aVar = new u5a(lowerCase, zR, dDoubleValue, jl8.m(x34Var, "url", "href", "link"), str, jl8.m(x34Var, "text", "lyrics", "content", "body"), jl8.m(x34Var, "title", "song"), jl8.m(x34Var, "artist"));
                        }
                    }
                } else {
                    z = z2;
                    u5aVar = null;
                }
                if (u5aVar != null) {
                    arrayList.add(u5aVar);
                }
                z2 = z;
            }
            x4a x4aVar = new x4a((byte) 8);
            x4a x4aVar2 = new x4a((byte) 9);
            x4a x4aVar3 = new x4a((byte) 10);
            h13[] h13VarArr = new h13[3];
            h13VarArr[0] = x4aVar;
            h13VarArr[z2 ? 1 : 0] = x4aVar2;
            h13VarArr[2] = x4aVar3;
            listK1 = i81.k1(arrayList, eh9.c0(h13VarArr));
        }
        if (listK1.isEmpty()) {
            return be8Var;
        }
        yc8Var2 = yc8Var3;
        it = i81.m1(listK1, 6).iterator();
        simpleName = null;
        if (it.hasNext()) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x0086, code lost:
    
        if (r2 == null) goto L207;
     */
    /* JADX WARN: Removed duplicated region for block: B:107:0x01de  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0222  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x013c A[PHI: r1
      0x013c: PHI (r1v15 b15) = (r1v11 b15), (r1v16 b15) binds: [B:111:0x01ef, B:76:0x013a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(yc8 yc8Var, u5a u5aVar, fk1 fk1Var) {
        w5a w5aVar;
        jm1 jm1Var;
        yc8 yc8Var2;
        yc8 yc8Var3;
        yc8 yc8Var4;
        rg3 rg3Var;
        h34 h34VarG;
        String strI;
        b15 b15VarD;
        rg3 rg3Var2;
        b15 b15Var;
        k05 k05Var;
        String string;
        rg3 rg3Var3;
        b15 b15VarH;
        if (fk1Var instanceof w5a) {
            w5aVar = (w5a) fk1Var;
            int i = w5aVar.k0;
            if ((i & Integer.MIN_VALUE) != 0) {
                w5aVar.k0 = i - Integer.MIN_VALUE;
            } else {
                w5aVar = new w5a(this, fk1Var);
            }
        }
        w5a w5aVar2 = w5aVar;
        Object objJ = w5aVar2.i0;
        int i2 = w5aVar2.k0;
        b15 b15VarH2 = null;
        if (i2 == 0) {
            x32.R(objJ);
            String str = u5aVar.f;
            String str2 = u5aVar.d;
            if (str != null) {
                b15 b15VarD2 = zz4.d(str);
                if (!b15VarD2.b()) {
                    b15VarD2 = zr8.h(str);
                }
                return jl8.a(yc8Var, b15VarD2);
            }
            String str3 = u5aVar.a;
            boolean zR = rp8.R(str3, "lrclib", false);
            ya4 ya4Var = this.a;
            jm1 jm1Var2 = jm1.X;
            if (zR) {
                String strV0 = u5aVar.e;
                if (strV0 == null) {
                    strV0 = str2 != null ? rp8.v0('/', str2, str2) : null;
                }
                String strConcat = "https://lrclib.net/api/get/".concat(strV0);
                w5aVar2.h0 = yc8Var;
                w5aVar2.k0 = 1;
                jm1Var = jm1Var2;
                objJ = ya4.J(ya4Var, strConcat, null, 0L, w5aVar2, 126);
                if (objJ != jm1Var) {
                    yc8Var4 = yc8Var;
                    rg3Var = (rg3) objJ;
                    if (rg3Var instanceof qg3) {
                        strI = zr8.i(zr8.f(h34VarG, "syncedLyrics"));
                        if (strI == null) {
                        }
                        if (b15VarD != null) {
                        }
                        return jl8.a(yc8Var4, b15VarH2);
                    }
                }
                return jm1Var;
            }
            jm1Var = jm1Var2;
            if (!rp8.R(str3, "jkaraoke", false)) {
                String str4 = str2;
                if (str4 != null) {
                    if (!zp8.N(str4, "https://", false)) {
                        str4 = null;
                    }
                    if (str4 != null) {
                        w5aVar2.h0 = yc8Var;
                        w5aVar2.k0 = 3;
                        objJ = ya4.J(ya4Var, str4, null, 0L, w5aVar2, 126);
                        if (objJ != jm1Var) {
                            yc8Var2 = yc8Var;
                            rg3Var3 = (rg3) objJ;
                            if (rg3Var3 instanceof qg3) {
                            }
                        }
                        return jm1Var;
                    }
                }
            } else if (str2 != null) {
                w5aVar2.h0 = yc8Var;
                w5aVar2.k0 = 2;
                objJ = ya4.J(ya4Var, str2, null, 0L, w5aVar2, 126);
                if (objJ != jm1Var) {
                    yc8Var3 = yc8Var;
                    rg3Var2 = (rg3) objJ;
                    if (rg3Var2 instanceof qg3) {
                    }
                }
                return jm1Var;
            }
        } else if (i2 == 1) {
            yc8Var4 = w5aVar2.h0;
            x32.R(objJ);
            rg3Var = (rg3) objJ;
            if ((rg3Var instanceof qg3) && (h34VarG = zr8.g(((qg3) rg3Var).b)) != null && !tt3.o0(zr8.b(zr8.f(h34VarG, "instrumental")), Boolean.TRUE)) {
                strI = zr8.i(zr8.f(h34VarG, "syncedLyrics"));
                if (strI == null) {
                    b15VarD = zz4.d(strI);
                    if (!b15VarD.b()) {
                        b15VarD = null;
                    }
                }
                if (b15VarD != null) {
                    String strI2 = zr8.i(zr8.f(h34VarG, "plainLyrics"));
                    if (strI2 != null) {
                        b15VarH2 = zr8.h(strI2);
                    }
                } else {
                    b15VarH2 = b15VarD;
                }
                return jl8.a(yc8Var4, b15VarH2);
            }
        } else if (i2 == 2) {
            yc8Var3 = w5aVar2.h0;
            x32.R(objJ);
            rg3Var2 = (rg3) objJ;
            if (rg3Var2 instanceof qg3) {
                String str5 = ((qg3) rg3Var2).b;
                h34 h34VarG2 = zr8.g(str5);
                if (h34VarG2 == null) {
                    b15Var = zz4.d(str5);
                    if (b15Var.b()) {
                        b15VarH2 = b15Var;
                    }
                } else {
                    List<h34> listA = zr8.a(h34VarG2);
                    if (listA.isEmpty()) {
                        listA = zr8.a(zr8.f(h34VarG2, "lines"));
                    }
                    ArrayList arrayList = new ArrayList();
                    for (h34 h34Var : listA) {
                        Double dC = zr8.c(zr8.f(h34Var, "time"));
                        if (dC == null && (dC = zr8.c(zr8.f(h34Var, "start"))) == null && (dC = zr8.c(zr8.f(h34Var, "startTime"))) == null) {
                            k05Var = null;
                        } else {
                            double dDoubleValue = dC.doubleValue();
                            String strI3 = zr8.i(zr8.f(h34Var, "text"));
                            if (strI3 == null) {
                                strI3 = zr8.i(zr8.f(h34Var, "line"));
                            }
                            if (strI3 != null && (string = rp8.D0(strI3).toString()) != null) {
                                if (dDoubleValue < 10000.0d && dDoubleValue % 1.0d != 0.0d) {
                                    dDoubleValue *= 1000.0d;
                                }
                                k05Var = new k05(string, (long) dDoubleValue, 0L, (ArrayList) null, (ya) null, 60);
                            }
                        }
                        if (k05Var != null) {
                            arrayList.add(k05Var);
                        }
                    }
                    b15Var = new b15(arrayList);
                    if (!arrayList.isEmpty()) {
                    }
                }
                return jl8.a(yc8Var3, b15VarH2);
            }
        } else {
            if (i2 != 3) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            yc8Var2 = w5aVar2.h0;
            x32.R(objJ);
            rg3Var3 = (rg3) objJ;
            if (rg3Var3 instanceof qg3) {
                String str6 = ((qg3) rg3Var3).b;
                if (zp8.N(rp8.H0(str6).toString(), "<", false)) {
                    StringBuilder sb = new StringBuilder();
                    int i3 = 0;
                    String str7 = null;
                    while (i3 < str6.length()) {
                        char cCharAt = str6.charAt(i3);
                        if (cCharAt == '<') {
                            int iB0 = rp8.b0(str6, '>', i3, 4);
                            if (iB0 < 0) {
                                break;
                            }
                            String lowerCase = rp8.D0(str6.substring(i3 + 1, iB0)).toString().toLowerCase(Locale.ROOT);
                            lowerCase.getClass();
                            String strI0 = rp8.I0(lowerCase, '/');
                            int length = strI0.length();
                            int i4 = 0;
                            while (true) {
                                if (i4 >= length) {
                                    break;
                                }
                                if (!Character.isLetterOrDigit(strI0.charAt(i4))) {
                                    strI0 = strI0.substring(0, i4);
                                    break;
                                }
                                i4++;
                            }
                            if (str7 != null) {
                                if (zp8.N(lowerCase, "/", false) && strI0.equals(str7)) {
                                    str7 = null;
                                }
                            } else if (strI0.equals("script") || strI0.equals("style") || strI0.equals("head")) {
                                if (!zp8.F(lowerCase, "/", false)) {
                                    str7 = strI0;
                                }
                            } else if (strI0.equals("br") || strI0.equals("p") || strI0.equals("div") || strI0.equals("li") || zp8.N(strI0, "h", false)) {
                                sb.append('\n');
                            }
                            i3 = iB0 + 1;
                        } else {
                            if (str7 == null) {
                                sb.append(cCharAt);
                            }
                            i3++;
                        }
                    }
                    List list = zz4.a;
                    List listR0 = rp8.r0(zz4.b(sb.toString()), new char[]{'\n'});
                    ArrayList arrayList2 = new ArrayList(j81.r0(listR0, 10));
                    Iterator it = listR0.iterator();
                    while (it.hasNext()) {
                        um2.u((String) it.next(), arrayList2);
                    }
                    ArrayList arrayList3 = new ArrayList();
                    int size = arrayList2.size();
                    int i5 = 0;
                    while (i5 < size) {
                        Object obj = arrayList2.get(i5);
                        i5++;
                        String str8 = (String) obj;
                        String lowerCase2 = str8.toLowerCase(Locale.ROOT);
                        lowerCase2.getClass();
                        if (!zp8.N(str8, "[", false) || !zp8.F(str8, "]", false)) {
                            if (!zp8.N(lowerCase2, "מילים:", false) && !zp8.N(lowerCase2, "לחן:", false) && !zp8.N(lowerCase2, "ביצוע:", false) && !zp8.N(lowerCase2, "lyrics:", false) && !zp8.N(lowerCase2, "music:", false) && !zp8.N(lowerCase2, "composer:", false)) {
                                arrayList3.add(obj);
                            }
                        }
                    }
                    b15VarH = zr8.h(i81.Q0(arrayList3, "\n", null, null, null, 62));
                } else {
                    b15 b15VarD3 = zz4.d(str6);
                    b15VarH = b15VarD3.b() ? b15VarD3 : zr8.h(str6);
                }
                return jl8.a(yc8Var2, b15VarH);
            }
        }
        return null;
    }

    @Override // defpackage.o45
    public final fe8 getId() {
        return fe8.t0;
    }
}
