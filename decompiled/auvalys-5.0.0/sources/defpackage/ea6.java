package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ea6 implements o45 {
    public final ya4 a;
    public final or5 b;
    public volatile String c;

    public ea6(ya4 ya4Var) {
        this.a = ya4Var;
        ww6 ww6Var = fe8.i0;
        this.b = new or5();
    }

    public static Map e() {
        return q65.i0(new g76("User-Agent", mf0.a("ua.chrome140").concat(" Auvalys")), new g76("Origin", "https://music.apple.com"), new g76("Referer", "https://music.apple.com/"));
    }

    @Override // defpackage.o45
    public final Object a(yc8 yc8Var, vt8 vt8Var) {
        return f(yc8Var, 5, vt8Var);
    }

    @Override // defpackage.o45
    public final Object b(yc8 yc8Var, ek1 ek1Var) {
        return f(yc8Var, 1, (fk1) ek1Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x0095 -> B:21:0x009a). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(yc8 yc8Var, fk1 fk1Var) throws Throwable {
        aa6 aa6Var;
        yc8 yc8Var2;
        Iterator it;
        String str;
        z96 z96Var;
        if (fk1Var instanceof aa6) {
            aa6Var = (aa6) fk1Var;
            int i = aa6Var.m0;
            if ((i & Integer.MIN_VALUE) != 0) {
                aa6Var.m0 = i - Integer.MIN_VALUE;
            } else {
                aa6Var = new aa6(this, fk1Var);
            }
        }
        Object obj = aa6Var.k0;
        int i2 = aa6Var.m0;
        if (i2 == 0) {
            x32.R(obj);
            Map map = ab9.a;
            yc8Var2 = yc8Var;
            String strQ = ab9.q(yc8Var2.a);
            it = i81.s1(i81.w1(r55.Z(rp8.D0(strQ + " " + yc8Var2.d()).toString(), strQ))).iterator();
            str = null;
            if (it.hasNext()) {
            }
        } else {
            if (i2 != 1) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            it = aa6Var.j0;
            str = aa6Var.i0;
            yc8 yc8Var3 = aa6Var.h0;
            x32.R(obj);
            rg3 rg3Var = (rg3) obj;
            if (rg3Var instanceof qg3) {
                String str2 = ((qg3) rg3Var).b;
                yc8Var3.getClass();
                List<h34> listA = zr8.a(zr8.f(zr8.f(zr8.f(zr8.g(str2), "results"), "songs"), "data"));
                ArrayList arrayList = new ArrayList();
                for (h34 h34Var : listA) {
                    String strI = zr8.i(zr8.f(h34Var, "id"));
                    if (strI == null) {
                        z96Var = null;
                    } else {
                        h34 h34VarF = zr8.f(h34Var, "attributes");
                        String strI2 = zr8.i(zr8.f(h34VarF, "name"));
                        if (strI2 != null && !tt3.o0(zr8.b(zr8.f(h34VarF, "hasLyrics")), Boolean.FALSE)) {
                            String strI3 = zr8.i(zr8.f(h34VarF, "artistName"));
                            String strI4 = zr8.i(zr8.f(h34VarF, "albumName"));
                            Double dC = zr8.c(zr8.f(h34VarF, "durationInMillis"));
                            z96Var = new z96(dC != null ? Long.valueOf((long) dC.doubleValue()) : null, strI, strI2, strI3, strI4);
                        }
                    }
                    if (z96Var != null) {
                        arrayList.add(z96Var);
                    }
                }
                ArrayList arrayList2 = new ArrayList();
                int size = arrayList.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj2 = arrayList.get(i3);
                    i3++;
                    z96 z96Var2 = (z96) obj2;
                    if (!zr8.j(yc8Var3, z96Var2.e, 8000L)) {
                        Map map2 = ab9.a;
                        if (ab9.b(yc8Var3, z96Var2.b, z96Var2.c).a == ya9.X) {
                            arrayList2.add(obj2);
                        }
                    }
                }
                List listK1 = i81.k1(arrayList2, new vb0(yc8Var3, (byte) 3));
                if (!listK1.isEmpty()) {
                    return new x96(i81.m1(listK1, 3));
                }
            } else if (rg3Var instanceof og3) {
                str = ((og3) rg3Var).a;
            } else if (!(rg3Var instanceof pg3)) {
                k91.d();
                return null;
            }
            yc8Var2 = yc8Var3;
            if (it.hasNext()) {
                String str3 = (String) it.next();
                aa6Var.h0 = yc8Var2;
                aa6Var.i0 = str;
                aa6Var.j0 = it;
                aa6Var.m0 = 1;
                Object objD = d(str3, aa6Var);
                Object obj3 = jm1.X;
                if (objD == obj3) {
                    return obj3;
                }
                yc8Var3 = yc8Var2;
                obj = objD;
                rg3 rg3Var2 = (rg3) obj;
                if (rg3Var2 instanceof qg3) {
                }
                yc8Var2 = yc8Var3;
                if (it.hasNext()) {
                    return str != null ? new w96(str) : new x96(ge2.X);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Type inference failed for: r17v0, types: [ea6] */
    /* JADX WARN: Type inference failed for: r1v10, types: [java.lang.Object, java.util.Map] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:37:0x00cb -> B:38:0x00cd). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(String str, fk1 fk1Var) throws Throwable {
        ba6 ba6Var;
        String strK;
        int i;
        int i2;
        String str2;
        LinkedHashMap linkedHashMap;
        if (fk1Var instanceof ba6) {
            ba6Var = (ba6) fk1Var;
            int i3 = ba6Var.l0;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                ba6Var.l0 = i3 - Integer.MIN_VALUE;
            } else {
                ba6Var = new ba6(this, fk1Var);
            }
        }
        Object objJ = ba6Var.j0;
        jm1 jm1Var = jm1.X;
        int i4 = ba6Var.l0;
        int i5 = 401;
        if (i4 == 0) {
            x32.R(objJ);
            strK = zr8.k("https://amp-api.music.apple.com/v1/catalog/us/search", new g76("term", str), new g76("types", "songs"), new g76("limit", "25"));
            i = 0;
            if (i >= 2) {
            }
        } else {
            if (i4 != 1) {
                if (i4 != 2) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                i2 = ba6Var.i0;
                strK = ba6Var.h0;
                x32.R(objJ);
                rg3 rg3Var = (rg3) objJ;
                if ((rg3Var instanceof pg3) || ((pg3) rg3Var).a != 401) {
                    return rg3Var;
                }
                this.c = null;
                i = i2 + 1;
                if (i >= 2) {
                    return new pg3(i5);
                }
                boolean z = i > 0;
                ba6Var.h0 = strK;
                ba6Var.i0 = i;
                ba6Var.l0 = 1;
                Object objG = g(z, ba6Var);
                if (objG != jm1Var) {
                    i2 = i;
                    objJ = objG;
                    ba6 ba6Var2 = ba6Var;
                    String str3 = strK;
                    str2 = (String) objJ;
                    if (str2 != null) {
                        return new og3("no Apple Music token");
                    }
                    ya4 ya4Var = this.a;
                    Map mapE = e();
                    String strConcat = "Bearer ".concat(str2);
                    if (mapE.isEmpty()) {
                        ?? SingletonMap = Collections.singletonMap("Authorization", strConcat);
                        SingletonMap.getClass();
                        linkedHashMap = SingletonMap;
                    } else {
                        linkedHashMap = new LinkedHashMap(mapE);
                        linkedHashMap.put("Authorization", strConcat);
                    }
                    ba6Var2.h0 = str3;
                    ba6Var2.i0 = i2;
                    ba6Var2.l0 = 2;
                    objJ = ya4.J(ya4Var, str3, linkedHashMap, 0L, ba6Var2, 124);
                    if (objJ != jm1Var) {
                        strK = str3;
                        ba6Var = ba6Var2;
                        rg3 rg3Var2 = (rg3) objJ;
                        if (rg3Var2 instanceof pg3) {
                        }
                        return rg3Var2;
                    }
                }
                return jm1Var;
            }
            i2 = ba6Var.i0;
            strK = ba6Var.h0;
            x32.R(objJ);
            ba6 ba6Var22 = ba6Var;
            String str32 = strK;
            str2 = (String) objJ;
            if (str2 != null) {
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x0257, code lost:
    
        if (r1.hasNext() == false) goto L253;
     */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x0259, code lost:
    
        r5 = r1.next();
        r6 = ((java.util.Map.Entry) r5).getKey();
        r6.getClass();
     */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x026f, code lost:
    
        if (defpackage.rp8.R((java.lang.CharSequence) r6, "plain", r4) == false) goto L255;
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x0272, code lost:
    
        r5 = r16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x0274, code lost:
    
        r5 = (java.util.Map.Entry) r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x0276, code lost:
    
        if (r5 == null) goto L115;
     */
    /* JADX WARN: Code restructure failed: missing block: B:107:0x0278, code lost:
    
        r1 = (java.lang.String) r5.getValue();
     */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x027e, code lost:
    
        if (r1 == null) goto L115;
     */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x0280, code lost:
    
        r1 = defpackage.zr8.h(r1);
        r5 = r1.c();
        r1 = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:110:0x0288, code lost:
    
        if (r5 != false) goto L112;
     */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x028b, code lost:
    
        r1 = r16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:113:0x028d, code lost:
    
        if (r1 == null) goto L115;
     */
    /* JADX WARN: Code restructure failed: missing block: B:114:0x028f, code lost:
    
        r20 = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:116:0x0294, code lost:
    
        if ((r12 instanceof defpackage.w24) == false) goto L118;
     */
    /* JADX WARN: Code restructure failed: missing block: B:117:0x0296, code lost:
    
        r1 = (defpackage.w24) r12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:118:0x029a, code lost:
    
        r1 = r16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:119:0x029c, code lost:
    
        if (r1 != null) goto L140;
     */
    /* JADX WARN: Code restructure failed: missing block: B:121:0x02a0, code lost:
    
        if ((r12 instanceof defpackage.x34) == false) goto L123;
     */
    /* JADX WARN: Code restructure failed: missing block: B:122:0x02a2, code lost:
    
        r12 = (defpackage.x34) r12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:123:0x02a5, code lost:
    
        r12 = r16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:124:0x02a7, code lost:
    
        if (r12 == 0) goto L135;
     */
    /* JADX WARN: Code restructure failed: missing block: B:125:0x02a9, code lost:
    
        r1 = r12.X.values();
     */
    /* JADX WARN: Code restructure failed: missing block: B:126:0x02af, code lost:
    
        if (r1 == null) goto L135;
     */
    /* JADX WARN: Code restructure failed: missing block: B:127:0x02b1, code lost:
    
        r1 = r1.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:129:0x02bb, code lost:
    
        if (r1.hasNext() == false) goto L256;
     */
    /* JADX WARN: Code restructure failed: missing block: B:130:0x02bd, code lost:
    
        r5 = r1.next();
     */
    /* JADX WARN: Code restructure failed: missing block: B:131:0x02c6, code lost:
    
        if ((((defpackage.h34) r5) instanceof defpackage.w24) == false) goto L258;
     */
    /* JADX WARN: Code restructure failed: missing block: B:133:0x02c9, code lost:
    
        r5 = r16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:134:0x02cb, code lost:
    
        r5 = (defpackage.h34) r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:135:0x02ce, code lost:
    
        r5 = r16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:137:0x02d2, code lost:
    
        if ((r5 instanceof defpackage.w24) == false) goto L139;
     */
    /* JADX WARN: Code restructure failed: missing block: B:138:0x02d4, code lost:
    
        r1 = (defpackage.w24) r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:139:0x02d8, code lost:
    
        r1 = r16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:140:0x02da, code lost:
    
        if (r1 == null) goto L143;
     */
    /* JADX WARN: Code restructure failed: missing block: B:141:0x02dc, code lost:
    
        r1 = r1.X;
     */
    /* JADX WARN: Code restructure failed: missing block: B:142:0x02e2, code lost:
    
        if (r1.isEmpty() == false) goto L144;
     */
    /* JADX WARN: Code restructure failed: missing block: B:144:0x02e7, code lost:
    
        r5 = new java.util.ArrayList();
        r1 = r1.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:146:0x02f4, code lost:
    
        if (r1.hasNext() == false) goto L259;
     */
    /* JADX WARN: Code restructure failed: missing block: B:147:0x02f6, code lost:
    
        r6 = (defpackage.h34) r1.next();
     */
    /* JADX WARN: Code restructure failed: missing block: B:148:0x02fe, code lost:
    
        if ((r6 instanceof defpackage.x34) == false) goto L150;
     */
    /* JADX WARN: Code restructure failed: missing block: B:149:0x0300, code lost:
    
        r6 = (defpackage.x34) r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:150:0x0303, code lost:
    
        r6 = r16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:151:0x0305, code lost:
    
        if (r6 != 0) goto L260;
     */
    /* JADX WARN: Code restructure failed: missing block: B:153:0x0308, code lost:
    
        r4 = defpackage.v62.P(r6, "timestamp", "startTime", "start", "begin", "time");
     */
    /* JADX WARN: Code restructure failed: missing block: B:154:0x031a, code lost:
    
        if (r4 == null) goto L176;
     */
    /* JADX WARN: Code restructure failed: missing block: B:155:0x031c, code lost:
    
        r21 = r4.longValue();
     */
    /* JADX WARN: Code restructure failed: missing block: B:156:0x0332, code lost:
    
        if (defpackage.tt3.o0(defpackage.zr8.b((defpackage.h34) r6.get("oppositeTurn")), java.lang.Boolean.TRUE) == false) goto L159;
     */
    /* JADX WARN: Code restructure failed: missing block: B:157:0x0334, code lost:
    
        r4 = defpackage.ya.h0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:158:0x0336, code lost:
    
        r26 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:159:0x0339, code lost:
    
        r4 = defpackage.ya.Z;
     */
    /* JADX WARN: Code restructure failed: missing block: B:160:0x033c, code lost:
    
        r7 = r6.get("text");
     */
    /* JADX WARN: Code restructure failed: missing block: B:161:0x0344, code lost:
    
        if ((r7 instanceof defpackage.w24) == false) goto L163;
     */
    /* JADX WARN: Code restructure failed: missing block: B:162:0x0346, code lost:
    
        r7 = (defpackage.w24) r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:163:0x0349, code lost:
    
        r7 = r16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:164:0x034b, code lost:
    
        if (r7 != null) goto L171;
     */
    /* JADX WARN: Code restructure failed: missing block: B:165:0x034d, code lost:
    
        r7 = r6.get("syllables");
     */
    /* JADX WARN: Code restructure failed: missing block: B:166:0x0355, code lost:
    
        if ((r7 instanceof defpackage.w24) == false) goto L168;
     */
    /* JADX WARN: Code restructure failed: missing block: B:167:0x0357, code lost:
    
        r7 = (defpackage.w24) r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:168:0x035a, code lost:
    
        r7 = r16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:169:0x035c, code lost:
    
        if (r7 != null) goto L171;
     */
    /* JADX WARN: Code restructure failed: missing block: B:170:0x035e, code lost:
    
        r7 = new defpackage.w24(defpackage.ge2.X);
     */
    /* JADX WARN: Code restructure failed: missing block: B:172:0x036b, code lost:
    
        if (r7.X.isEmpty() == false) goto L177;
     */
    /* JADX WARN: Code restructure failed: missing block: B:173:0x036d, code lost:
    
        r4 = defpackage.zr8.i((defpackage.h34) r6.get("text"));
     */
    /* JADX WARN: Code restructure failed: missing block: B:174:0x0377, code lost:
    
        if (r4 == null) goto L176;
     */
    /* JADX WARN: Code restructure failed: missing block: B:175:0x0379, code lost:
    
        r5.add(new defpackage.k05(defpackage.rp8.D0(r4).toString(), r21, 0, (java.util.ArrayList) null, r26, 44));
     */
    /* JADX WARN: Code restructure failed: missing block: B:177:0x0394, code lost:
    
        r7 = defpackage.v62.k0(r21, r26, r7, false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:178:0x039d, code lost:
    
        if (r7 == null) goto L180;
     */
    /* JADX WARN: Code restructure failed: missing block: B:179:0x039f, code lost:
    
        r5.add(r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x005f, code lost:
    
        if (r3 == r8) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:180:0x03a2, code lost:
    
        r7 = r6.get("backgroundText");
     */
    /* JADX WARN: Code restructure failed: missing block: B:181:0x03aa, code lost:
    
        if ((r7 instanceof defpackage.w24) == false) goto L183;
     */
    /* JADX WARN: Code restructure failed: missing block: B:182:0x03ac, code lost:
    
        r7 = (defpackage.w24) r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:183:0x03af, code lost:
    
        r7 = r16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:184:0x03b1, code lost:
    
        if (r7 != null) goto L189;
     */
    /* JADX WARN: Code restructure failed: missing block: B:185:0x03b3, code lost:
    
        r6 = r6.get("background");
     */
    /* JADX WARN: Code restructure failed: missing block: B:186:0x03bb, code lost:
    
        if ((r6 instanceof defpackage.w24) == false) goto L188;
     */
    /* JADX WARN: Code restructure failed: missing block: B:187:0x03bd, code lost:
    
        r7 = (defpackage.w24) r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:188:0x03c1, code lost:
    
        r7 = r16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:189:0x03c3, code lost:
    
        if (r7 == null) goto L176;
     */
    /* JADX WARN: Code restructure failed: missing block: B:190:0x03c5, code lost:
    
        r4 = defpackage.v62.k0(r21, r26, r7, true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:191:0x03ca, code lost:
    
        if (r4 == null) goto L176;
     */
    /* JADX WARN: Code restructure failed: missing block: B:192:0x03cc, code lost:
    
        r5.add(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:194:0x03d5, code lost:
    
        if (r5.isEmpty() == false) goto L196;
     */
    /* JADX WARN: Code restructure failed: missing block: B:195:0x03d7, code lost:
    
        r1 = r16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:196:0x03da, code lost:
    
        r1 = new defpackage.b15(defpackage.zz4.f(r5));
     */
    /* JADX WARN: Code restructure failed: missing block: B:197:0x03e3, code lost:
    
        if (r1 == 0) goto L199;
     */
    /* JADX WARN: Code restructure failed: missing block: B:198:0x03e5, code lost:
    
        r20 = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:199:0x03e8, code lost:
    
        r0 = r0.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:201:0x03f0, code lost:
    
        if (r0.hasNext() == false) goto L264;
     */
    /* JADX WARN: Code restructure failed: missing block: B:202:0x03f2, code lost:
    
        r1 = ((java.util.Map.Entry) r0.next()).getValue();
        r1.getClass();
        r1 = defpackage.zr8.h((java.lang.String) r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:203:0x0409, code lost:
    
        if (r1.c() != false) goto L205;
     */
    /* JADX WARN: Code restructure failed: missing block: B:205:0x040c, code lost:
    
        r1 = r16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:206:0x040e, code lost:
    
        if (r1 == 0) goto L268;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x011d, code lost:
    
        if (r1.c() == false) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x011f, code lost:
    
        r20 = r1;
        r16 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x0139, code lost:
    
        if (r1.c() == false) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x021d, code lost:
    
        r5 = r0.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x0225, code lost:
    
        if (r5.hasNext() == false) goto L251;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x0227, code lost:
    
        r6 = r5.next();
        r6.getClass();
        r7 = defpackage.zz4.a;
        r6 = ((java.util.Map.Entry) r6).getValue();
        r6.getClass();
        r6 = defpackage.zz4.d((java.lang.String) r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x0243, code lost:
    
        if (r6.b() == false) goto L252;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x0246, code lost:
    
        r1 = r1.entrySet();
        r1.getClass();
        r1 = r1.iterator();
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Path cross not found for [B:52:0x012b, B:45:0x0111], limit reached: 255 */
    /* JADX WARN: Path cross not found for [B:75:0x019a, B:69:0x0189], limit reached: 255 */
    /* JADX WARN: Removed duplicated region for block: B:209:0x0413  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x0436  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x046c  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x048a  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01e2  */
    /* JADX WARN: Type inference failed for: r12v17 */
    /* JADX WARN: Type inference failed for: r12v18, types: [x34] */
    /* JADX WARN: Type inference failed for: r12v23 */
    /* JADX WARN: Type inference failed for: r1v25 */
    /* JADX WARN: Type inference failed for: r1v31, types: [b15] */
    /* JADX WARN: Type inference failed for: r1v32 */
    /* JADX WARN: Type inference failed for: r1v33 */
    /* JADX WARN: Type inference failed for: r1v34 */
    /* JADX WARN: Type inference failed for: r1v35 */
    /* JADX WARN: Type inference failed for: r1v53, types: [b15] */
    /* JADX WARN: Type inference failed for: r1v64 */
    /* JADX WARN: Type inference failed for: r20v0 */
    /* JADX WARN: Type inference failed for: r20v5 */
    /* JADX WARN: Type inference failed for: r20v6 */
    /* JADX WARN: Type inference failed for: r20v7, types: [b15] */
    /* JADX WARN: Type inference failed for: r20v8 */
    /* JADX WARN: Type inference failed for: r20v9 */
    /* JADX WARN: Type inference failed for: r3v11, types: [byte] */
    /* JADX WARN: Type inference failed for: r3v24 */
    /* JADX WARN: Type inference failed for: r3v9 */
    /* JADX WARN: Type inference failed for: r5v25, types: [b15] */
    /* JADX WARN: Type inference failed for: r6v25, types: [b15] */
    /* JADX WARN: Type inference failed for: r6v27 */
    /* JADX WARN: Type inference failed for: r6v32, types: [b15] */
    /* JADX WARN: Type inference failed for: r6v35 */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9, types: [h34, x34] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:40:0x00f2 -> B:41:0x00f7). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(yc8 yc8Var, int i, fk1 fk1Var) throws Throwable {
        ca6 ca6Var;
        int i2;
        Object objC;
        ArrayList arrayList;
        ?? r3;
        Iterator it;
        ca6 ca6Var2;
        String str;
        ArrayList arrayList2;
        int size;
        int i3;
        w24 w24Var;
        Object next;
        ?? r20;
        ?? D;
        wg9 wg9VarD;
        b15 b15VarD;
        ea6 ea6Var = this;
        if (fk1Var instanceof ca6) {
            ca6Var = (ca6) fk1Var;
            int i4 = ca6Var.o0;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                ca6Var.o0 = i4 - Integer.MIN_VALUE;
            } else {
                ca6Var = new ca6(ea6Var, fk1Var);
            }
        }
        Object obj = ca6Var.m0;
        int i5 = ca6Var.o0;
        boolean z = false;
        int i6 = 2;
        w24 w24Var2 = null;
        jm1 jm1Var = jm1.X;
        if (i5 == 0) {
            x32.R(obj);
            i2 = i;
            ca6Var.l0 = i2 == true ? (byte) 1 : (byte) 0;
            ca6Var.o0 = 1;
            objC = ea6Var.c(yc8Var, ca6Var);
        } else {
            if (i5 != 1) {
                if (i5 != 2) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                byte b = ca6Var.l0;
                z96 z96Var = ca6Var.k0;
                Iterator it2 = ca6Var.j0;
                String str2 = ca6Var.i0;
                ArrayList arrayList3 = ca6Var.h0;
                x32.R(obj);
                ca6Var2 = ca6Var;
                str = str2;
                z96 z96Var2 = z96Var;
                arrayList = arrayList3;
                byte b2 = b;
                rg3 rg3Var = (rg3) obj;
                if (rg3Var instanceof qg3) {
                    w24Var = w24Var2;
                    if (rg3Var instanceof og3) {
                        str = ((og3) rg3Var).a;
                    } else if (!(rg3Var instanceof pg3)) {
                        k91.d();
                        return w24Var;
                    }
                } else {
                    String str3 = ((qg3) rg3Var).b;
                    String string = rp8.H0(str3).toString();
                    if (zp8.N(string, "<", z)) {
                        wg9 wg9VarD2 = rg9.d(string);
                        if (wg9VarD2 != null) {
                            b15VarD = wg9VarD2.a;
                        }
                        w24Var = w24Var2;
                        r20 = w24Var;
                        if (r20 != 0) {
                        }
                    } else {
                        h34 h34VarG = zr8.g(str3);
                        if (h34VarG == null) {
                            b15VarD = zz4.d(str3);
                        } else {
                            LinkedHashMap linkedHashMap = new LinkedHashMap();
                            v62.c0(linkedHashMap, h34VarG, "");
                            Collection collectionValues = linkedHashMap.values();
                            collectionValues.getClass();
                            Iterator it3 = collectionValues.iterator();
                            while (true) {
                                if (!it3.hasNext()) {
                                    w24Var = w24Var2;
                                    next = w24Var;
                                    break;
                                }
                                next = it3.next();
                                String str4 = (String) next;
                                str4.getClass();
                                String string2 = rp8.H0(str4).toString();
                                w24Var = w24Var2;
                                if (zp8.N(string2, "<tt", z)) {
                                    break;
                                }
                                w24Var2 = w24Var;
                            }
                            String str5 = (String) next;
                            if (str5 != null && (wg9VarD = rg9.d(str5)) != null) {
                                ?? r5 = wg9VarD.a;
                                boolean zC = r5.c();
                                w24 w24Var3 = r5;
                                if (zC) {
                                    w24Var3 = w24Var;
                                }
                                if (w24Var3 != null) {
                                    r20 = w24Var3;
                                }
                                if (r20 != 0) {
                                    arrayList.add(new ht0(fe8.r0, r20, z96Var2.b, z96Var2.c, z96Var2.e, false, false, z96Var2.d, 96));
                                }
                            }
                            Set setEntrySet = linkedHashMap.entrySet();
                            setEntrySet.getClass();
                            ArrayList arrayList4 = new ArrayList();
                            for (Object obj2 : setEntrySet) {
                                Map.Entry entry = (Map.Entry) obj2;
                                Object key = entry.getKey();
                                key.getClass();
                                if (!rp8.R((CharSequence) key, "lrc", z)) {
                                    Object key2 = entry.getKey();
                                    key2.getClass();
                                    if (rp8.R((CharSequence) key2, "lyrics", z)) {
                                        arrayList4.add(obj2);
                                    }
                                }
                            }
                            List listK1 = i81.k1(arrayList4, new sg5((byte) 5));
                            Iterator it4 = listK1.iterator();
                            while (true) {
                                if (!it4.hasNext()) {
                                    break;
                                }
                                Object next2 = it4.next();
                                next2.getClass();
                                List list = zz4.a;
                                Object value = ((Map.Entry) next2).getValue();
                                value.getClass();
                                D = zz4.d((String) value);
                                if (D.b == su8.X) {
                                    break;
                                }
                            }
                            w24 w24Var4 = D;
                            r20 = w24Var4;
                            if (r20 != 0) {
                            }
                        }
                    }
                }
                ea6Var = this;
                it = it2;
                w24Var2 = w24Var;
                z = false;
                i6 = 2;
                r3 = b2;
                if (it.hasNext()) {
                    z96 z96Var3 = (z96) it.next();
                    if (arrayList.size() < r3) {
                        String strK = zr8.k("https://lyrics.paxsenix.org/apple-music/lyrics", new g76("id", z96Var3.a));
                        Map mapSingletonMap = Collections.singletonMap("User-Agent", mf0.a("ua.chrome140").concat(" Auvalys"));
                        mapSingletonMap.getClass();
                        ca6Var2.h0 = arrayList;
                        ca6Var2.i0 = str;
                        ca6Var2.j0 = it;
                        ca6Var2.k0 = z96Var3;
                        ca6Var2.l0 = r3;
                        ca6Var2.o0 = i6;
                        Object objJ = ya4.J(ea6Var.a, strK, mapSingletonMap, 7000L, ca6Var2, 120);
                        if (objJ != jm1Var) {
                            it2 = it;
                            obj = objJ;
                            z96Var2 = z96Var3;
                            b2 = r3;
                            rg3 rg3Var2 = (rg3) obj;
                            if (rg3Var2 instanceof qg3) {
                            }
                            ea6Var = this;
                            it = it2;
                            w24Var2 = w24Var;
                            z = false;
                            i6 = 2;
                            r3 = b2;
                            if (it.hasNext()) {
                            }
                        }
                        return jm1Var;
                    }
                }
                if (!arrayList.isEmpty() && str != null) {
                    return new ce8(str);
                }
                arrayList2 = new ArrayList();
                size = arrayList.size();
                i3 = 0;
                while (i3 < size) {
                    Object obj3 = arrayList.get(i3);
                    i3++;
                    if (!((ht0) obj3).b.c()) {
                        arrayList2.add(obj3);
                    }
                }
                if (!arrayList2.isEmpty()) {
                    return new ae8(arrayList2);
                }
                return be8.a;
            }
            byte b3 = ca6Var.l0;
            x32.R(obj);
            objC = obj;
            i2 = b3;
        }
        y96 y96Var = (y96) objC;
        if (y96Var instanceof w96) {
            return new ce8(((w96) y96Var).a);
        }
        if (!(y96Var instanceof x96)) {
            k91.d();
            return null;
        }
        List list2 = ((x96) y96Var).a;
        if (!list2.isEmpty()) {
            arrayList = new ArrayList();
            Iterator it5 = i81.m1(list2, i2 == 1 ? 3 : i2).iterator();
            r3 = i2;
            it = it5;
            ca6Var2 = ca6Var;
            str = null;
            if (it.hasNext()) {
            }
            if (!arrayList.isEmpty()) {
            }
            arrayList2 = new ArrayList();
            size = arrayList.size();
            i3 = 0;
            while (i3 < size) {
            }
            if (!arrayList2.isEmpty()) {
            }
        }
        return be8.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0254 A[Catch: all -> 0x0197, TRY_LEAVE, TryCatch #3 {all -> 0x0197, blocks: (B:105:0x024e, B:95:0x01ca, B:97:0x01d0, B:99:0x021f, B:101:0x0233, B:100:0x0229, B:107:0x0254, B:76:0x015e, B:79:0x0167, B:80:0x0178, B:83:0x0180, B:85:0x0193, B:88:0x019b, B:89:0x01a6, B:91:0x01ac, B:93:0x01bd, B:94:0x01c1), top: B:129:0x015e }] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00d5 A[Catch: all -> 0x0267, TRY_LEAVE, TryCatch #2 {all -> 0x0267, blocks: (B:45:0x00ca, B:49:0x00d5, B:68:0x011f, B:70:0x0141), top: B:127:0x00ca }] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0167 A[Catch: all -> 0x0197, TryCatch #3 {all -> 0x0197, blocks: (B:105:0x024e, B:95:0x01ca, B:97:0x01d0, B:99:0x021f, B:101:0x0233, B:100:0x0229, B:107:0x0254, B:76:0x015e, B:79:0x0167, B:80:0x0178, B:83:0x0180, B:85:0x0193, B:88:0x019b, B:89:0x01a6, B:91:0x01ac, B:93:0x01bd, B:94:0x01c1), top: B:129:0x015e }] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x01d0 A[Catch: all -> 0x0197, TryCatch #3 {all -> 0x0197, blocks: (B:105:0x024e, B:95:0x01ca, B:97:0x01d0, B:99:0x021f, B:101:0x0233, B:100:0x0229, B:107:0x0254, B:76:0x015e, B:79:0x0167, B:80:0x0178, B:83:0x0180, B:85:0x0193, B:88:0x019b, B:89:0x01a6, B:91:0x01ac, B:93:0x01bd, B:94:0x01c1), top: B:129:0x015e }] */
    /* JADX WARN: Type inference failed for: r4v31, types: [mr5] */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.lang.Object, java.util.Map] */
    /* JADX WARN: Type inference failed for: r9v18, types: [mr5] */
    /* JADX WARN: Type inference failed for: r9v19, types: [mr5] */
    /* JADX WARN: Type inference failed for: r9v20, types: [mr5] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:106:0x0252 -> B:95:0x01ca). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g(boolean z, fk1 fk1Var) throws Throwable {
        da6 da6Var;
        or5 or5Var;
        boolean z2;
        or5 or5Var2;
        Object obj;
        or5 or5Var3;
        or5 or5Var4;
        char c;
        Iterator it;
        boolean z3;
        String str;
        Object obj2;
        or5 or5Var5;
        LinkedHashMap linkedHashMap;
        or5 or5Var6;
        rg3 rg3Var;
        or5 or5Var7;
        boolean z4;
        rg3 rg3Var2;
        String strSubstring;
        int iB0;
        ya4 ya4Var;
        Map mapSingletonMap;
        if (fk1Var instanceof da6) {
            da6Var = (da6) fk1Var;
            int i = da6Var.n0;
            if ((i & Integer.MIN_VALUE) != 0) {
                da6Var.n0 = i - Integer.MIN_VALUE;
            } else {
                da6Var = new da6(this, fk1Var);
            }
        }
        da6 da6Var2 = da6Var;
        Object objJ = da6Var2.l0;
        jm1 jm1Var = jm1.X;
        int i2 = da6Var2.n0;
        try {
            try {
                if (i2 == 0) {
                    x32.R(objJ);
                    or5 or5Var8 = this.b;
                    da6Var2.i0 = or5Var8;
                    da6Var2.h0 = z;
                    da6Var2.n0 = 1;
                    if (or5Var8.d(da6Var2) != jm1Var) {
                        or5Var = or5Var8;
                        z2 = z;
                    }
                    return jm1Var;
                }
                if (i2 != 1) {
                    try {
                        if (i2 != 2) {
                            if (i2 == 3) {
                                z3 = da6Var2.h0;
                                ?? r9 = da6Var2.i0;
                                x32.R(objJ);
                                or5Var4 = r9;
                                try {
                                    rg3Var = (rg3) objJ;
                                    or5Var6 = or5Var4;
                                    if (rg3Var instanceof qg3) {
                                        List listV = v62.V(((qg3) rg3Var).b);
                                        ArrayList arrayList = new ArrayList();
                                        for (Object obj3 : listV) {
                                            String str2 = (String) obj3;
                                            if (!rp8.R(rp8.t0('|', str2, str2), "\"origin\"", false)) {
                                                arrayList.add(obj3);
                                            }
                                        }
                                        c = '|';
                                        ArrayList arrayList2 = new ArrayList();
                                        for (Object obj4 : listV) {
                                            String str3 = (String) obj4;
                                            if (rp8.R(rp8.t0('|', str3, str3), "\"origin\"", false)) {
                                                arrayList2.add(obj4);
                                            }
                                        }
                                        it = i81.b1(arrayList, arrayList2).iterator();
                                        or5Var5 = or5Var4;
                                        or5Var6 = or5Var5;
                                        if (it.hasNext()) {
                                        }
                                    }
                                    or5Var = or5Var6;
                                    obj2 = null;
                                    str = null;
                                    or5Var.j(obj2);
                                    return str;
                                } catch (Throwable th) {
                                    th = th;
                                    obj = null;
                                    or5Var3 = or5Var4;
                                    or5Var3.j(obj);
                                    throw th;
                                }
                            }
                            if (i2 != 4) {
                                qi0.p("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            z3 = da6Var2.h0;
                            String str4 = da6Var2.k0;
                            it = da6Var2.j0;
                            ?? r92 = da6Var2.i0;
                            x32.R(objJ);
                            c = '|';
                            or5Var4 = r92;
                            or5Var5 = or5Var4;
                            if (((rg3) objJ) instanceof qg3) {
                                this.c = rp8.w0(str4, c);
                                str = this.c;
                                or5Var = or5Var4;
                                obj2 = null;
                                or5Var.j(obj2);
                                return str;
                            }
                            or5Var6 = or5Var5;
                            if (it.hasNext()) {
                                str4 = (String) it.next();
                                ya4 ya4Var2 = this.a;
                                String strK = zr8.k("https://amp-api.music.apple.com/v1/catalog/us/search", new g76("term", "a"), new g76("types", "songs"), new g76("limit", "1"));
                                Map mapE = e();
                                String str5 = "Bearer " + rp8.w0(str4, c);
                                if (mapE.isEmpty()) {
                                    ?? SingletonMap = Collections.singletonMap("Authorization", str5);
                                    SingletonMap.getClass();
                                    linkedHashMap = SingletonMap;
                                } else {
                                    LinkedHashMap linkedHashMap2 = new LinkedHashMap(mapE);
                                    linkedHashMap2.put("Authorization", str5);
                                    linkedHashMap = linkedHashMap2;
                                }
                                da6Var2.i0 = or5Var5;
                                da6Var2.j0 = it;
                                da6Var2.k0 = str4;
                                da6Var2.h0 = z3;
                                da6Var2.n0 = 4;
                                da6 da6Var3 = da6Var2;
                                objJ = ya4.J(ya4Var2, strK, linkedHashMap, 0L, da6Var3, 124);
                                if (objJ != jm1Var) {
                                    da6Var2 = da6Var3;
                                    or5Var4 = or5Var5;
                                    or5Var5 = or5Var4;
                                    if (((rg3) objJ) instanceof qg3) {
                                    }
                                    or5Var6 = or5Var5;
                                    if (it.hasNext()) {
                                    }
                                }
                                return jm1Var;
                            }
                            or5Var = or5Var6;
                            obj2 = null;
                            str = null;
                            or5Var.j(obj2);
                            return str;
                        }
                        z4 = da6Var2.h0;
                        ?? r93 = da6Var2.i0;
                        x32.R(objJ);
                        or5Var7 = r93;
                        try {
                            rg3Var2 = (rg3) objJ;
                            if (rg3Var2 instanceof qg3) {
                                String str6 = ((qg3) rg3Var2).b;
                                int i3 = 0;
                                while (true) {
                                    try {
                                        int iC0 = rp8.c0(str6, "<script", i3, false, 4);
                                        if (iC0 >= 0 && (iB0 = rp8.b0(str6, '>', iC0, 4)) >= 0) {
                                            String strSubstring2 = str6.substring(iC0, iB0);
                                            int iC02 = rp8.c0(strSubstring2, "src=\"", 0, false, 6);
                                            if (iC02 >= 0) {
                                                int i4 = iC02 + 5;
                                                int iB02 = rp8.b0(strSubstring2, '\"', i4, 4);
                                                if (iB02 < 0) {
                                                    iB02 = strSubstring2.length();
                                                }
                                                strSubstring = strSubstring2.substring(i4, iB02);
                                                if (zp8.N(strSubstring, "/assets/", false) && zp8.F(strSubstring, ".js", false)) {
                                                    break;
                                                }
                                            }
                                            i3 = iB0;
                                            z4 = z4;
                                            or5Var7 = or5Var7;
                                        }
                                    } catch (Throwable th2) {
                                        th = th2;
                                        or5Var2 = or5Var7;
                                        obj = null;
                                        or5Var3 = or5Var2;
                                        or5Var3.j(obj);
                                        throw th;
                                    }
                                }
                                strSubstring = null;
                                if (strSubstring != null) {
                                    ya4 ya4Var3 = this.a;
                                    String str7 = "https://beta.music.apple.com" + strSubstring;
                                    Map mapSingletonMap2 = Collections.singletonMap("User-Agent", mf0.a("ua.chrome140").concat(" Auvalys"));
                                    mapSingletonMap2.getClass();
                                    da6Var2.i0 = or5Var7;
                                    da6Var2.h0 = z4;
                                    da6Var2.n0 = 3;
                                    or5Var2 = or5Var7;
                                    boolean z5 = z4;
                                    objJ = ya4.J(ya4Var3, str7, mapSingletonMap2, 20000L, da6Var2, 72);
                                    if (objJ != jm1Var) {
                                        z3 = z5;
                                        or5Var4 = or5Var2;
                                        rg3Var = (rg3) objJ;
                                        or5Var6 = or5Var4;
                                        if (rg3Var instanceof qg3) {
                                        }
                                        or5Var = or5Var6;
                                        obj2 = null;
                                        str = null;
                                        or5Var.j(obj2);
                                        return str;
                                    }
                                    return jm1Var;
                                }
                            }
                            or5Var = or5Var7;
                            obj2 = null;
                            str = null;
                            or5Var.j(obj2);
                            return str;
                        } catch (Throwable th3) {
                            th = th3;
                            or5Var2 = or5Var7;
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        obj = null;
                        or5Var3.j(obj);
                        throw th;
                    }
                } else {
                    boolean z6 = da6Var2.h0;
                    ?? r4 = da6Var2.i0;
                    x32.R(objJ);
                    z2 = z6;
                    or5Var = r4;
                }
                if (!z2) {
                    try {
                        String str8 = this.c;
                        if (str8 != null) {
                            str = str8;
                            obj2 = null;
                            or5Var.j(obj2);
                            return str;
                        }
                    } catch (Throwable th5) {
                        th = th5;
                        or5Var3 = or5Var;
                        obj = null;
                        or5Var3.j(obj);
                        throw th;
                    }
                }
                Object objJ2 = ya4.J(ya4Var, "https://beta.music.apple.com/", mapSingletonMap, 8000L, da6Var2, 120);
                if (objJ2 != jm1Var) {
                    z4 = z2;
                    objJ = objJ2;
                    or5Var7 = or5Var2;
                    rg3Var2 = (rg3) objJ;
                    if (rg3Var2 instanceof qg3) {
                    }
                    or5Var = or5Var7;
                    obj2 = null;
                    str = null;
                    or5Var.j(obj2);
                    return str;
                }
                return jm1Var;
            } catch (Throwable th6) {
                th = th6;
                obj = null;
                or5Var3 = or5Var2;
                or5Var3.j(obj);
                throw th;
            }
            ya4Var = this.a;
            mapSingletonMap = Collections.singletonMap("User-Agent", mf0.a("ua.chrome140").concat(" Auvalys"));
            mapSingletonMap.getClass();
            da6Var2.i0 = or5Var;
            da6Var2.h0 = z2;
            da6Var2.n0 = 2;
            or5Var2 = or5Var;
        } catch (Throwable th7) {
            th = th7;
            or5Var2 = or5Var;
            obj = null;
            or5Var3 = or5Var2;
            or5Var3.j(obj);
            throw th;
        }
    }

    @Override // defpackage.o45
    public final fe8 getId() {
        return fe8.r0;
    }
}
