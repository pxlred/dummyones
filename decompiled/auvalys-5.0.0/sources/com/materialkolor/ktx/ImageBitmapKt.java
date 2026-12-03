package com.materialkolor.ktx;

import android.graphics.Bitmap;
import defpackage.a52;
import defpackage.b33;
import defpackage.e32;
import defpackage.h75;
import defpackage.i81;
import defpackage.j75;
import defpackage.j81;
import defpackage.k75;
import defpackage.k91;
import defpackage.kf1;
import defpackage.lf1;
import defpackage.lj3;
import defpackage.mj7;
import defpackage.n62;
import defpackage.nj3;
import defpackage.oj3;
import defpackage.p81;
import defpackage.r55;
import defpackage.s17;
import defpackage.ti;
import defpackage.tt3;
import defpackage.u17;
import defpackage.v13;
import defpackage.v17;
import defpackage.w17;
import defpackage.w30;
import defpackage.zh0;
import defpackage.zq5;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ImageBitmapKt {
    /* JADX WARN: Code restructure failed: missing block: B:185:0x0440, code lost:
    
        r1 = new java.util.ArrayList();
        r2 = r37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:186:0x0447, code lost:
    
        if (r2 >= r5) goto L362;
     */
    /* JADX WARN: Code restructure failed: missing block: B:187:0x0449, code lost:
    
        r3 = (defpackage.u17[]) r15.f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:188:0x044d, code lost:
    
        if (r3 == null) goto L363;
     */
    /* JADX WARN: Code restructure failed: missing block: B:189:0x044f, code lost:
    
        r3 = r3[r2];
        r6 = (int[]) r15.a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:190:0x0455, code lost:
    
        if (r6 == null) goto L364;
     */
    /* JADX WARN: Code restructure failed: missing block: B:191:0x0457, code lost:
    
        r6 = defpackage.e32.O(r3, r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:192:0x045b, code lost:
    
        if (r6 <= 0) goto L365;
     */
    /* JADX WARN: Code restructure failed: missing block: B:193:0x045d, code lost:
    
        r7 = (int[]) r15.b;
     */
    /* JADX WARN: Code restructure failed: missing block: B:194:0x0461, code lost:
    
        if (r7 == null) goto L359;
     */
    /* JADX WARN: Code restructure failed: missing block: B:195:0x0463, code lost:
    
        r7 = defpackage.e32.O(r3, r7) / r6;
        r11 = (int[]) r15.c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:196:0x046c, code lost:
    
        if (r11 == null) goto L360;
     */
    /* JADX WARN: Code restructure failed: missing block: B:197:0x046e, code lost:
    
        r11 = defpackage.e32.O(r3, r11) / r6;
        r12 = (int[]) r15.d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:198:0x0477, code lost:
    
        if (r12 == null) goto L361;
     */
    /* JADX WARN: Code restructure failed: missing block: B:199:0x0479, code lost:
    
        r1.add(java.lang.Integer.valueOf(((defpackage.e32.O(r3, r12) / r6) & 255) | ((((r7 & 255) << 16) | (-16777216)) | ((r11 & 255) << 8))));
     */
    /* JADX WARN: Code restructure failed: missing block: B:200:0x0495, code lost:
    
        defpackage.tt3.N0("momentsB");
     */
    /* JADX WARN: Code restructure failed: missing block: B:201:0x0498, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:202:0x0499, code lost:
    
        defpackage.tt3.N0("momentsG");
     */
    /* JADX WARN: Code restructure failed: missing block: B:203:0x049c, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:204:0x049d, code lost:
    
        defpackage.tt3.N0("momentsR");
     */
    /* JADX WARN: Code restructure failed: missing block: B:205:0x04a0, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:206:0x04a1, code lost:
    
        r2 = r2 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:207:0x04a4, code lost:
    
        defpackage.tt3.N0(r18);
     */
    /* JADX WARN: Code restructure failed: missing block: B:208:0x04a7, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:209:0x04a8, code lost:
    
        defpackage.tt3.N0(r29);
     */
    /* JADX WARN: Code restructure failed: missing block: B:210:0x04ab, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:211:0x04ac, code lost:
    
        r2 = new java.util.LinkedHashMap();
        r3 = r1.size();
        r5 = r37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:212:0x04b7, code lost:
    
        if (r5 >= r3) goto L367;
     */
    /* JADX WARN: Code restructure failed: missing block: B:213:0x04b9, code lost:
    
        r6 = r1.get(r5);
        r5 = r5 + 1;
        r2.put(java.lang.Integer.valueOf(((java.lang.Number) r6).intValue()), java.lang.Integer.valueOf(r37));
     */
    /* JADX WARN: Code restructure failed: missing block: B:214:0x04d1, code lost:
    
        r1 = r2.keySet();
        r2 = r1.size();
        r3 = new int[r2];
        r1 = r1.iterator();
        r5 = r37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:216:0x04e5, code lost:
    
        if (r1.hasNext() == false) goto L368;
     */
    /* JADX WARN: Code restructure failed: missing block: B:217:0x04e7, code lost:
    
        r3[r5] = ((java.lang.Number) r1.next()).intValue();
        r5 = r5 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:218:0x04f7, code lost:
    
        r1 = new defpackage.d2a(272008, r37);
        r5 = new java.util.LinkedHashMap();
        r6 = new double[r4][];
        r7 = new int[r4];
        r8 = 0;
        r9 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:220:0x050d, code lost:
    
        if (r8 >= r4) goto L369;
     */
    /* JADX WARN: Code restructure failed: missing block: B:221:0x050f, code lost:
    
        r11 = r16[r8];
        r12 = (java.lang.Integer) r5.get(java.lang.Integer.valueOf(r11));
     */
    /* JADX WARN: Code restructure failed: missing block: B:222:0x051b, code lost:
    
        if (r12 != null) goto L224;
     */
    /* JADX WARN: Code restructure failed: missing block: B:223:0x051d, code lost:
    
        r12 = defpackage.rw.M(r11);
        r6[r9] = new double[]{r12[0], r12[1], r12[2]};
        r7[r9] = r11;
        r9 = r9 + 1;
        r5.put(java.lang.Integer.valueOf(r11), 1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:224:0x0546, code lost:
    
        r5.put(java.lang.Integer.valueOf(r11), java.lang.Integer.valueOf(r12.intValue() + 1));
     */
    /* JADX WARN: Code restructure failed: missing block: B:225:0x0559, code lost:
    
        r8 = r8 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:226:0x055c, code lost:
    
        r4 = new int[r9];
        r8 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:227:0x055f, code lost:
    
        if (r8 >= r9) goto L372;
     */
    /* JADX WARN: Code restructure failed: missing block: B:228:0x0561, code lost:
    
        r11 = r5.get(java.lang.Integer.valueOf(r7[r8]));
        r11.getClass();
        r4[r8] = ((java.lang.Number) r11).intValue();
        r8 = r8 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:229:0x0579, code lost:
    
        r0 = java.lang.Math.min(r38, r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:230:0x057d, code lost:
    
        if (r2 != 0) goto L232;
     */
    /* JADX WARN: Code restructure failed: missing block: B:232:0x0580, code lost:
    
        r0 = java.lang.Math.min(r0, r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:233:0x0584, code lost:
    
        r5 = new double[r0][];
        r7 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:234:0x0587, code lost:
    
        if (r7 >= r2) goto L373;
     */
    /* JADX WARN: Code restructure failed: missing block: B:235:0x0589, code lost:
    
        r8 = defpackage.rw.M(r3[r7]);
        r5[r7] = new double[]{r8[0], r8[1], r8[2]};
        r7 = r7 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:236:0x05a7, code lost:
    
        r13 = 0;
        r2 = new int[r9];
        r3 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:237:0x05ab, code lost:
    
        if (r3 >= r9) goto L374;
     */
    /* JADX WARN: Code restructure failed: missing block: B:238:0x05ad, code lost:
    
        r2[r3] = r1.f(r13, r0);
        r3 = r3 + 1;
        r13 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:239:0x05b7, code lost:
    
        r1 = new int[r0][];
        r3 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:240:0x05ba, code lost:
    
        if (r3 >= r0) goto L375;
     */
    /* JADX WARN: Code restructure failed: missing block: B:241:0x05bc, code lost:
    
        r1[r3] = new int[r0];
        r3 = r3 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:242:0x05c3, code lost:
    
        r3 = new defpackage.t17[r0][];
        r7 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:243:0x05c6, code lost:
    
        if (r7 >= r0) goto L376;
     */
    /* JADX WARN: Code restructure failed: missing block: B:244:0x05c8, code lost:
    
        r8 = new defpackage.t17[r0];
        r11 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:245:0x05cb, code lost:
    
        if (r11 >= r0) goto L377;
     */
    /* JADX WARN: Code restructure failed: missing block: B:246:0x05cd, code lost:
    
        r8[r11] = new defpackage.t17();
        r11 = r11 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:247:0x05d7, code lost:
    
        r3[r7] = r8;
        r7 = r7 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:248:0x05dc, code lost:
    
        r7 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:249:0x05dd, code lost:
    
        if (r7 >= r0) goto L378;
     */
    /* JADX WARN: Code restructure failed: missing block: B:250:0x05df, code lost:
    
        r3[r7] = new defpackage.t17[r0];
        r8 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:251:0x05e4, code lost:
    
        if (r8 >= r0) goto L379;
     */
    /* JADX WARN: Code restructure failed: missing block: B:252:0x05e6, code lost:
    
        r3[r7][r8] = new defpackage.t17();
        r8 = r8 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:253:0x05f2, code lost:
    
        r7 = r7 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:254:0x05f5, code lost:
    
        r7 = new int[r0];
        r8 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:256:0x05fa, code lost:
    
        if (r8 >= 10) goto L380;
     */
    /* JADX WARN: Code restructure failed: missing block: B:257:0x05fc, code lost:
    
        r11 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:258:0x05fd, code lost:
    
        if (r11 >= r0) goto L382;
     */
    /* JADX WARN: Code restructure failed: missing block: B:259:0x05ff, code lost:
    
        r12 = r11 + 1;
        r13 = r12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:260:0x0602, code lost:
    
        if (r13 >= r0) goto L383;
     */
    /* JADX WARN: Code restructure failed: missing block: B:261:0x0604, code lost:
    
        r14 = r5[r11];
        r14.getClass();
        r15 = r5[r13];
        r15.getClass();
        r14 = defpackage.y12.S(r14, r15);
        r10 = r3[r13][r11];
        r10.getClass();
        r10.Y = r14;
        r10 = r3[r13][r11];
        r10.getClass();
        r10.X = r11;
        r10 = r3[r11][r13];
        r10.getClass();
        r10.Y = r14;
        r10 = r3[r11][r13];
        r10.getClass();
        r10.X = r13;
        r13 = r13 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:262:0x063a, code lost:
    
        r10 = r3[r11];
     */
    /* JADX WARN: Code restructure failed: missing block: B:263:0x063e, code lost:
    
        if (r10.length <= 1) goto L265;
     */
    /* JADX WARN: Code restructure failed: missing block: B:264:0x0640, code lost:
    
        defpackage.rt.X0(r10, new defpackage.sg5((byte) 15));
     */
    /* JADX WARN: Code restructure failed: missing block: B:265:0x064a, code lost:
    
        r10 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:266:0x064b, code lost:
    
        if (r10 >= r0) goto L384;
     */
    /* JADX WARN: Code restructure failed: missing block: B:267:0x064d, code lost:
    
        r13 = r1[r11];
        r13.getClass();
        r14 = r3[r11][r10];
        r14.getClass();
        r13[r10] = r14.X;
        r10 = r10 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:268:0x0660, code lost:
    
        r11 = r12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:269:0x0663, code lost:
    
        r10 = 0;
        r11 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:270:0x0665, code lost:
    
        if (r10 >= r9) goto L385;
     */
    /* JADX WARN: Code restructure failed: missing block: B:271:0x0667, code lost:
    
        r12 = r6[r10];
        r12.getClass();
        r13 = r2[r10];
        r14 = r5[r13];
        r14.getClass();
        r14 = defpackage.y12.S(r12, r14);
        r16 = r1;
        r18 = r2;
        r19 = r14;
        r1 = 0;
        r2 = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:272:0x067f, code lost:
    
        if (r1 >= r0) goto L389;
     */
    /* JADX WARN: Code restructure failed: missing block: B:273:0x0681, code lost:
    
        r22 = r1;
        r1 = r3[r13][r22];
     */
    /* JADX WARN: Code restructure failed: missing block: B:274:0x0687, code lost:
    
        if (r1 != null) goto L276;
     */
    /* JADX WARN: Code restructure failed: missing block: B:275:0x0689, code lost:
    
        r23 = r3;
        r21 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:276:0x068e, code lost:
    
        r23 = r3;
        r21 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:277:0x069a, code lost:
    
        if (r1.Y < (4.0d * r14)) goto L279;
     */
    /* JADX WARN: Code restructure failed: missing block: B:279:0x069d, code lost:
    
        r1 = r5[r22];
        r1.getClass();
        r3 = defpackage.y12.S(r12, r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:280:0x06a8, code lost:
    
        if (r3 >= r19) goto L392;
     */
    /* JADX WARN: Code restructure failed: missing block: B:281:0x06aa, code lost:
    
        r19 = r3;
        r2 = r22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:282:0x06ae, code lost:
    
        r1 = r22 + 1;
        r4 = r21;
        r3 = r23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:283:0x06b5, code lost:
    
        r23 = r3;
        r21 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:284:0x06ba, code lost:
    
        if (r2 == (-1)) goto L387;
     */
    /* JADX WARN: Code restructure failed: missing block: B:286:0x06cd, code lost:
    
        if (java.lang.Math.abs(java.lang.Math.sqrt(r19) - java.lang.Math.sqrt(r14)) <= 3.0d) goto L388;
     */
    /* JADX WARN: Code restructure failed: missing block: B:287:0x06cf, code lost:
    
        r11 = r11 + 1;
        r18[r10] = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:288:0x06d3, code lost:
    
        r10 = r10 + 1;
        r1 = r16;
        r2 = r18;
        r4 = r21;
        r3 = r23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:289:0x06de, code lost:
    
        r16 = r1;
        r18 = r2;
        r23 = r3;
        r21 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:290:0x06e6, code lost:
    
        if (r11 != 0) goto L293;
     */
    /* JADX WARN: Code restructure failed: missing block: B:291:0x06e8, code lost:
    
        if (r8 == 0) goto L293;
     */
    /* JADX WARN: Code restructure failed: missing block: B:293:0x06ec, code lost:
    
        r1 = new double[r0];
        r2 = new double[r0];
        r3 = new double[r0];
        r13 = 0;
        java.util.Arrays.fill(r7, 0, r0, 0);
        r4 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:294:0x06f7, code lost:
    
        if (r4 >= r9) goto L399;
     */
    /* JADX WARN: Code restructure failed: missing block: B:295:0x06f9, code lost:
    
        r10 = r18[r4];
        r11 = r6[r4];
        r12 = r21[r4];
        r7[r10] = r7[r10] + r12;
        r14 = r1[r10];
        r11.getClass();
        r12 = r12;
        r1[r10] = (r11[r13] * r12) + r14;
        r2[r10] = (r11[1] * r12) + r2[r10];
        r3[r10] = (r11[2] * r12) + r3[r10];
        r4 = r4 + 1;
        r13 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:296:0x072e, code lost:
    
        r4 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:297:0x072f, code lost:
    
        if (r4 >= r0) goto L400;
     */
    /* JADX WARN: Code restructure failed: missing block: B:298:0x0731, code lost:
    
        r10 = r7[r4];
     */
    /* JADX WARN: Code restructure failed: missing block: B:299:0x0733, code lost:
    
        if (r10 != 0) goto L301;
     */
    /* JADX WARN: Code restructure failed: missing block: B:300:0x0735, code lost:
    
        r5[r4] = new double[]{0.0d, 0.0d, 0.0d};
     */
    /* JADX WARN: Code restructure failed: missing block: B:301:0x073e, code lost:
    
        r14 = r10;
        r12 = r1[r4] / r14;
        r19 = r2[r4] / r14;
        r25 = r3[r4] / r14;
        r10 = r5[r4];
        r10.getClass();
        r10[0] = r12;
        r10 = r5[r4];
        r10.getClass();
        r10[1] = r19;
        r10 = r5[r4];
        r10.getClass();
        r10[2] = r25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:302:0x0765, code lost:
    
        r4 = r4 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:303:0x0768, code lost:
    
        r8 = r8 + 1;
        r1 = r16;
        r2 = r18;
        r4 = r21;
        r3 = r23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:304:0x0776, code lost:
    
        r1 = new java.util.LinkedHashMap();
        r6 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:305:0x077c, code lost:
    
        if (r6 >= r0) goto L394;
     */
    /* JADX WARN: Code restructure failed: missing block: B:306:0x077e, code lost:
    
        r2 = r7[r6];
     */
    /* JADX WARN: Code restructure failed: missing block: B:307:0x0780, code lost:
    
        if (r2 != 0) goto L309;
     */
    /* JADX WARN: Code restructure failed: missing block: B:309:0x0788, code lost:
    
        r3 = r5[r6];
     */
    /* JADX WARN: Code restructure failed: missing block: B:310:0x078a, code lost:
    
        if (r3 == null) goto L312;
     */
    /* JADX WARN: Code restructure failed: missing block: B:311:0x078c, code lost:
    
        r8 = r3[0];
        r10 = r3[1];
        r12 = r3[2];
        r3 = defpackage.rw.l;
        r8 = (r8 + 16.0d) / 116.0d;
        r3 = java.lang.Integer.valueOf(defpackage.rw.s(defpackage.rw.N((r10 / 500.0d) + r8) * r3[0], defpackage.rw.N(r8) * r3[1], defpackage.rw.N(r8 - (r12 / 200.0d)) * r3[2]));
     */
    /* JADX WARN: Code restructure failed: missing block: B:312:0x07d1, code lost:
    
        r3 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:313:0x07d8, code lost:
    
        if (r3 == null) goto L397;
     */
    /* JADX WARN: Code restructure failed: missing block: B:315:0x07de, code lost:
    
        if (r1.containsKey(r3) == false) goto L317;
     */
    /* JADX WARN: Code restructure failed: missing block: B:317:0x07e1, code lost:
    
        r1.put(r3, java.lang.Integer.valueOf(r2));
     */
    /* JADX WARN: Code restructure failed: missing block: B:318:0x07e8, code lost:
    
        r6 = r6 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:319:0x07eb, code lost:
    
        return r1;
     */
    /* JADX WARN: Removed duplicated region for block: B:158:0x03e9  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0400  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x040b A[LOOP:6: B:101:0x028a->B:169:0x040b, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:351:0x0406 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Map<Integer, Integer> quantize(s17 s17Var, lj3 lj3Var, int i) {
        Bitmap bitmapCopy;
        boolean z;
        String str;
        int[] iArr;
        String str2;
        int i2;
        int i3;
        int i4;
        double dP;
        double dP2;
        int i5;
        double d;
        s17Var.getClass();
        lj3Var.getClass();
        ti tiVar = (ti) lj3Var;
        Bitmap bitmap = tiVar.a;
        int height = bitmap.getHeight() * bitmap.getWidth();
        int[] iArr2 = new int[height];
        int width = bitmap.getWidth();
        int height2 = bitmap.getHeight();
        Bitmap bitmapP0 = tt3.p0(tiVar);
        int i6 = 1;
        int i7 = 0;
        if (bitmapP0.getConfig() != Bitmap.Config.HARDWARE) {
            bitmapCopy = bitmapP0;
            z = false;
        } else {
            bitmapCopy = bitmapP0.copy(Bitmap.Config.ARGB_8888, false);
            z = true;
        }
        bitmapCopy.getPixels(iArr2, 0, width, 0, 0, width, height2);
        if (z) {
            bitmapCopy.recycle();
        }
        w30 w30Var = new w30();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (int i8 = 0; i8 < height; i8++) {
            int i9 = iArr2[i8];
            Integer num = (Integer) linkedHashMap.get(Integer.valueOf(i9));
            linkedHashMap.put(Integer.valueOf(i9), Integer.valueOf(num == null ? 1 : num.intValue() + 1));
        }
        w30Var.a = new int[35937];
        w30Var.b = new int[35937];
        w30Var.c = new int[35937];
        w30Var.d = new int[35937];
        w30Var.e = new double[35937];
        Iterator it = linkedHashMap.entrySet().iterator();
        while (true) {
            String str3 = "weights";
            if (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                int iIntValue = ((Number) entry.getKey()).intValue();
                int iIntValue2 = ((Number) entry.getValue()).intValue();
                int i10 = (iIntValue >> 16) & 255;
                int i11 = (iIntValue >> 8) & 255;
                int i12 = iIntValue & 255;
                int i13 = i7;
                int i14 = i6;
                Iterator it2 = it;
                int iR = e32.r((i10 >> 3) + 1, (i11 >> 3) + 1, (i12 >> 3) + 1);
                int[] iArr3 = (int[]) w30Var.a;
                if (iArr3 == null) {
                    tt3.N0("weights");
                    throw null;
                }
                iArr3[iR] = iArr3[iR] + iIntValue2;
                int[] iArr4 = (int[]) w30Var.b;
                if (iArr4 == null) {
                    tt3.N0("momentsR");
                    throw null;
                }
                iArr4[iR] = (i10 * iIntValue2) + iArr4[iR];
                int[] iArr5 = (int[]) w30Var.c;
                if (iArr5 == null) {
                    tt3.N0("momentsG");
                    throw null;
                }
                iArr5[iR] = (i11 * iIntValue2) + iArr5[iR];
                int[] iArr6 = (int[]) w30Var.d;
                if (iArr6 == null) {
                    tt3.N0("momentsB");
                    throw null;
                }
                iArr6[iR] = (i12 * iIntValue2) + iArr6[iR];
                double[] dArr = (double[]) w30Var.e;
                if (dArr == null) {
                    tt3.N0("moments");
                    throw null;
                }
                dArr[iR] = dArr[iR] + (((i12 * i12) + (i11 * i11) + (i10 * i10)) * iIntValue2);
                i7 = i13;
                it = it2;
                i6 = i14;
            } else {
                int i15 = i6;
                int i16 = i7;
                int i17 = i15;
                while (true) {
                    int i18 = 33;
                    if (i17 < 33) {
                        int[] iArr7 = new int[33];
                        int[] iArr8 = new int[33];
                        int[] iArr9 = new int[33];
                        int[] iArr10 = new int[33];
                        double[] dArr2 = new double[33];
                        int i19 = i15;
                        while (i19 < i18) {
                            int i20 = i16;
                            int i21 = i20;
                            int i22 = i21;
                            int i23 = i22;
                            double[] dArr3 = dArr2;
                            int i24 = i15;
                            double d2 = 0.0d;
                            while (i24 < i18) {
                                int iR2 = e32.r(i17, i19, i24);
                                int[] iArr11 = (int[]) w30Var.a;
                                if (iArr11 == null) {
                                    tt3.N0("weights");
                                    throw null;
                                }
                                i20 += iArr11[iR2];
                                int[] iArr12 = (int[]) w30Var.b;
                                if (iArr12 == null) {
                                    tt3.N0("momentsR");
                                    throw null;
                                }
                                i21 += iArr12[iR2];
                                int[] iArr13 = (int[]) w30Var.c;
                                if (iArr13 == null) {
                                    tt3.N0("momentsG");
                                    throw null;
                                }
                                i22 += iArr13[iR2];
                                int[] iArr14 = (int[]) w30Var.d;
                                if (iArr14 == null) {
                                    tt3.N0("momentsB");
                                    throw null;
                                }
                                i23 += iArr14[iR2];
                                double[] dArr4 = (double[]) w30Var.e;
                                if (dArr4 == null) {
                                    tt3.N0("moments");
                                    throw null;
                                }
                                d2 += dArr4[iR2];
                                iArr7[i24] = iArr7[i24] + i20;
                                iArr8[i24] = iArr8[i24] + i21;
                                iArr9[i24] = iArr9[i24] + i22;
                                iArr10[i24] = iArr10[i24] + i23;
                                dArr3[i24] = dArr3[i24] + d2;
                                int iR3 = e32.r(i17 - 1, i19, i24);
                                int i25 = i17;
                                int[] iArr15 = (int[]) w30Var.a;
                                if (iArr15 == null) {
                                    tt3.N0("weights");
                                    throw null;
                                }
                                iArr15[iR2] = iArr15[iR3] + iArr7[i24];
                                int[] iArr16 = (int[]) w30Var.b;
                                if (iArr16 == null) {
                                    tt3.N0("momentsR");
                                    throw null;
                                }
                                iArr16[iR2] = iArr16[iR3] + iArr8[i24];
                                int[] iArr17 = (int[]) w30Var.c;
                                if (iArr17 == null) {
                                    tt3.N0("momentsG");
                                    throw null;
                                }
                                iArr17[iR2] = iArr17[iR3] + iArr9[i24];
                                int[] iArr18 = (int[]) w30Var.d;
                                if (iArr18 == null) {
                                    tt3.N0("momentsB");
                                    throw null;
                                }
                                iArr18[iR2] = iArr18[iR3] + iArr10[i24];
                                double[] dArr5 = (double[]) w30Var.e;
                                if (dArr5 == null) {
                                    tt3.N0("moments");
                                    throw null;
                                }
                                dArr5[iR2] = dArr5[iR3] + dArr3[i24];
                                i24++;
                                i17 = i25;
                                i18 = 33;
                            }
                            i19++;
                            dArr2 = dArr3;
                            i18 = 33;
                        }
                        i17++;
                    } else {
                        w30Var.f = new u17[i];
                        int i26 = i16;
                        while (true) {
                            String str4 = "cubes";
                            if (i26 < i) {
                                u17[] u17VarArr = (u17[]) w30Var.f;
                                if (u17VarArr == null) {
                                    tt3.N0("cubes");
                                    throw null;
                                }
                                u17VarArr[i26] = new u17();
                                i26++;
                            } else {
                                double[] dArr6 = new double[i];
                                u17[] u17VarArr2 = (u17[]) w30Var.f;
                                if (u17VarArr2 == null) {
                                    tt3.N0("cubes");
                                    throw null;
                                }
                                u17 u17Var = u17VarArr2[i16];
                                u17Var.getClass();
                                u17Var.b = 32;
                                u17Var.d = 32;
                                u17Var.f = 32;
                                int i27 = i16;
                                int i28 = i15;
                                while (true) {
                                    if (i28 >= i) {
                                        str = str4;
                                        iArr = iArr2;
                                        str2 = str3;
                                        i2 = i;
                                        break;
                                    }
                                    u17[] u17VarArr3 = (u17[]) w30Var.f;
                                    if (u17VarArr3 == null) {
                                        tt3.N0(str4);
                                        throw null;
                                    }
                                    u17 u17Var2 = u17VarArr3[i27];
                                    u17 u17Var3 = u17VarArr3[i28];
                                    int[] iArr19 = (int[]) w30Var.b;
                                    if (iArr19 == null) {
                                        tt3.N0("momentsR");
                                        throw null;
                                    }
                                    int iO = e32.O(u17Var2, iArr19);
                                    int[] iArr20 = (int[]) w30Var.c;
                                    if (iArr20 == null) {
                                        tt3.N0("momentsG");
                                        throw null;
                                    }
                                    int iO2 = e32.O(u17Var2, iArr20);
                                    int[] iArr21 = (int[]) w30Var.d;
                                    if (iArr21 == null) {
                                        tt3.N0("momentsB");
                                        throw null;
                                    }
                                    int iO3 = e32.O(u17Var2, iArr21);
                                    int[] iArr22 = (int[]) w30Var.a;
                                    if (iArr22 == null) {
                                        tt3.N0(str3);
                                        throw null;
                                    }
                                    int iO4 = e32.O(u17Var2, iArr22);
                                    int i29 = u17Var2.a + 1;
                                    int i30 = u17Var2.b;
                                    v17 v17Var = v17.X;
                                    w17 w17VarJ = w30Var.j(u17Var2, v17Var, i29, i30, iO, iO2, iO3, iO4);
                                    double[] dArr7 = dArr6;
                                    int i31 = w17VarJ.a;
                                    str = str4;
                                    int i32 = u17Var2.c + 1;
                                    int i33 = u17Var2.d;
                                    v17 v17Var2 = v17.Y;
                                    w17 w17VarJ2 = w30Var.j(u17Var2, v17Var2, i32, i33, iO, iO2, iO3, iO4);
                                    int i34 = i27;
                                    int i35 = i28;
                                    int i36 = u17Var2.e + 1;
                                    int i37 = u17Var2.f;
                                    v17 v17Var3 = v17.Z;
                                    w17 w17VarJ3 = w30Var.j(u17Var2, v17Var3, i36, i37, iO, iO2, iO3, iO4);
                                    str2 = str3;
                                    iArr = iArr2;
                                    double d3 = w17VarJ.b;
                                    double d4 = w17VarJ2.b;
                                    double d5 = w17VarJ3.b;
                                    if (d3 < d4 || d3 < d5) {
                                        if (d4 >= d3 && d4 >= d5) {
                                            v17Var3 = v17Var2;
                                        }
                                    } else if (i31 < 0) {
                                        dArr7[i34] = 0.0d;
                                        i5 = i35 - 1;
                                        d = dArr7[i16];
                                        if (1 > i5) {
                                            double d6 = d;
                                            int i38 = 1;
                                            int i39 = i16;
                                            while (true) {
                                                double d7 = dArr7[i38];
                                                if (d7 > d6) {
                                                    i39 = i38;
                                                    d6 = d7;
                                                }
                                                if (i38 == i5) {
                                                    break;
                                                }
                                                i38++;
                                            }
                                            i27 = i39;
                                            d = d6;
                                        } else {
                                            i27 = i16;
                                        }
                                        if (d > 0.0d) {
                                            i2 = i5 + 1;
                                            break;
                                        }
                                        i28 = i5 + 1;
                                        iArr2 = iArr;
                                        str3 = str2;
                                        dArr6 = dArr7;
                                        str4 = str;
                                        i15 = 1;
                                    } else {
                                        v17Var3 = v17Var;
                                    }
                                    u17Var3.getClass();
                                    u17Var3.b = u17Var2.b;
                                    u17Var3.d = u17Var2.d;
                                    u17Var3.f = u17Var2.f;
                                    int iOrdinal = v17Var3.ordinal();
                                    if (iOrdinal == 0) {
                                        u17Var2.b = i31;
                                        u17Var3.a = i31;
                                        i3 = u17Var2.c;
                                        u17Var3.c = i3;
                                        i4 = u17Var2.e;
                                        u17Var3.e = i4;
                                    } else if (iOrdinal == i15) {
                                        i3 = w17VarJ2.a;
                                        u17Var2.d = i3;
                                        i31 = u17Var2.a;
                                        u17Var3.a = i31;
                                        u17Var3.c = i3;
                                        i4 = u17Var2.e;
                                        u17Var3.e = i4;
                                    } else {
                                        if (iOrdinal != 2) {
                                            k91.d();
                                            return null;
                                        }
                                        int i40 = w17VarJ3.a;
                                        u17Var2.f = i40;
                                        int i41 = u17Var2.a;
                                        u17Var3.a = i41;
                                        i3 = u17Var2.c;
                                        u17Var3.c = i3;
                                        u17Var3.e = i40;
                                        i4 = i40;
                                        i31 = i41;
                                    }
                                    u17Var2.g = (u17Var2.f - u17Var2.e) * (u17Var2.d - u17Var2.c) * (u17Var2.b - u17Var2.a);
                                    u17Var3.g = (u17Var3.f - i4) * (u17Var3.d - i3) * (u17Var3.b - i31);
                                    u17[] u17VarArr4 = (u17[]) w30Var.f;
                                    if (u17VarArr4 == null) {
                                        tt3.N0(str);
                                        throw null;
                                    }
                                    u17 u17Var4 = u17VarArr4[i34];
                                    u17Var4.getClass();
                                    if (u17Var4.g > 1) {
                                        u17[] u17VarArr5 = (u17[]) w30Var.f;
                                        if (u17VarArr5 == null) {
                                            tt3.N0(str);
                                            throw null;
                                        }
                                        dP = w30Var.p(u17VarArr5[i34]);
                                    } else {
                                        dP = 0.0d;
                                    }
                                    dArr7[i34] = dP;
                                    u17[] u17VarArr6 = (u17[]) w30Var.f;
                                    if (u17VarArr6 == null) {
                                        tt3.N0(str);
                                        throw null;
                                    }
                                    u17 u17Var5 = u17VarArr6[i35];
                                    u17Var5.getClass();
                                    if (u17Var5.g > 1) {
                                        u17[] u17VarArr7 = (u17[]) w30Var.f;
                                        if (u17VarArr7 == null) {
                                            tt3.N0(str);
                                            throw null;
                                        }
                                        dP2 = w30Var.p(u17VarArr7[i35]);
                                    } else {
                                        dP2 = 0.0d;
                                    }
                                    dArr7[i35] = dP2;
                                    i5 = i35;
                                    d = dArr7[i16];
                                    if (1 > i5) {
                                    }
                                    if (d > 0.0d) {
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    /* renamed from: rememberThemeColor-sW7UJKQ, reason: not valid java name */
    public static final long m50rememberThemeColorsW7UJKQ(lj3 lj3Var, long j, boolean z, int i, lf1 lf1Var, int i2, int i3) {
        lj3Var.getClass();
        if ((i3 & 2) != 0) {
            j = ((h75) ((b33) lf1Var).k(j75.b)).a.a;
        }
        long j2 = j;
        boolean z2 = true;
        boolean z3 = (i3 & 4) != 0 ? true : z;
        if ((i3 & 8) != 0) {
            i = 128;
        }
        int i4 = i;
        b33 b33Var = (b33) lf1Var;
        Object objP = b33Var.P();
        zh0 zh0Var = kf1.a;
        if (objP == zh0Var) {
            objP = n62.N(new p81(j2));
            b33Var.k0(objP);
        }
        zq5 zq5Var = (zq5) objP;
        Object[] objArr = {lj3Var, new p81(j2), Boolean.valueOf(z3), Integer.valueOf(i4)};
        boolean z4 = ((((i2 & 14) ^ 6) > 4 && b33Var.i(lj3Var)) || (i2 & 6) == 4) | ((((i2 & 112) ^ 48) > 32 && b33Var.f(j2)) || (i2 & 48) == 32) | ((((i2 & 896) ^ 384) > 256 && b33Var.h(z3)) || (i2 & 384) == 256);
        if ((((i2 & 7168) ^ 3072) <= 2048 || !b33Var.e(i4)) && (i2 & 3072) != 2048) {
            z2 = false;
        }
        boolean z5 = z2 | z4;
        Object objP2 = b33Var.P();
        if (z5 || objP2 == zh0Var) {
            nj3 nj3Var = new nj3(lj3Var, j2, z3, i4, zq5Var, null);
            b33Var.k0(nj3Var);
            objP2 = nj3Var;
        }
        mj7.Z(objArr, (v13) objP2, b33Var);
        return ((p81) zq5Var.getValue()).a;
    }

    /* renamed from: rememberThemeColors-8V94_ZQ, reason: not valid java name */
    public static final List<p81> m51rememberThemeColors8V94_ZQ(lj3 lj3Var, long j, int i, boolean z, int i2, lf1 lf1Var, int i3, int i4) {
        zq5 zq5Var;
        lj3Var.getClass();
        long j2 = (i4 & 2) != 0 ? ((h75) ((b33) lf1Var).k(j75.b)).a.a : j;
        int i5 = (i4 & 4) != 0 ? 128 : i;
        boolean z2 = true;
        boolean z3 = (i4 & 8) != 0 ? true : z;
        int i6 = (i4 & 16) != 0 ? 4 : i2;
        b33 b33Var = (b33) lf1Var;
        Object objP = b33Var.P();
        zh0 zh0Var = kf1.a;
        if (objP == zh0Var) {
            objP = n62.N(r55.Y(new p81(j2)));
            b33Var.k0(objP);
        }
        zq5 zq5Var2 = (zq5) objP;
        Object[] objArr = {lj3Var, new p81(j2), Boolean.valueOf(z3), Integer.valueOf(i5)};
        boolean z4 = ((((i3 & 14) ^ 6) > 4 && b33Var.i(lj3Var)) || (i3 & 6) == 4) | ((((i3 & 896) ^ 384) > 256 && b33Var.e(i5)) || (i3 & 384) == 256) | ((((i3 & 112) ^ 48) > 32 && b33Var.f(j2)) || (i3 & 48) == 32) | ((((i3 & 7168) ^ 3072) > 2048 && b33Var.h(z3)) || (i3 & 3072) == 2048);
        if ((((57344 & i3) ^ 24576) <= 16384 || !b33Var.e(i6)) && (i3 & 24576) != 16384) {
            z2 = false;
        }
        boolean z5 = z4 | z2;
        Object objP2 = b33Var.P();
        if (z5 || objP2 == zh0Var) {
            int i7 = i6;
            zq5Var = zq5Var2;
            oj3 oj3Var = new oj3(lj3Var, i5, j2, z3, i7, zq5Var, null);
            b33Var.k0(oj3Var);
            objP2 = oj3Var;
        } else {
            zq5Var = zq5Var2;
        }
        mj7.Z(objArr, (v13) objP2, b33Var);
        return (List) zq5Var.getValue();
    }

    /* renamed from: themeColor-RPmYEkk, reason: not valid java name */
    public static final long m52themeColorRPmYEkk(lj3 lj3Var, long j, boolean z, int i) {
        lj3Var.getClass();
        return ((p81) i81.J0(m55themeColorsXOJAsU$default(lj3Var, i, j, z, 0, 8, null))).a;
    }

    /* renamed from: themeColor-RPmYEkk$default, reason: not valid java name */
    public static /* synthetic */ long m53themeColorRPmYEkk$default(lj3 lj3Var, long j, boolean z, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            z = true;
        }
        if ((i2 & 4) != 0) {
            i = 128;
        }
        return m52themeColorRPmYEkk(lj3Var, j, z, i);
    }

    public static final p81 themeColorOrNull(lj3 lj3Var, boolean z, int i) {
        lj3Var.getClass();
        if (((Integer) i81.L0(a52.Z(quantize(s17.a, lj3Var, i), 1, null, z))) != null) {
            return new p81(r1.intValue() << 32);
        }
        return null;
    }

    public static /* synthetic */ p81 themeColorOrNull$default(lj3 lj3Var, boolean z, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z = true;
        }
        if ((i2 & 2) != 0) {
            i = 128;
        }
        return themeColorOrNull(lj3Var, z, i);
    }

    /* renamed from: themeColors-XO-JAsU, reason: not valid java name */
    public static final List<p81> m54themeColorsXOJAsU(lj3 lj3Var, int i, long j, boolean z, int i2) {
        lj3Var.getClass();
        ArrayList arrayListZ = a52.Z(quantize(s17.a, lj3Var, i), i2, Integer.valueOf(k75.v0(j)), z);
        ArrayList arrayList = new ArrayList(j81.r0(arrayListZ, 10));
        int size = arrayListZ.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayListZ.get(i3);
            i3++;
            arrayList.add(new p81(((Number) obj).intValue() << 32));
        }
        return arrayList;
    }

    /* renamed from: themeColors-XO-JAsU$default, reason: not valid java name */
    public static List m55themeColorsXOJAsU$default(lj3 lj3Var, int i, long j, boolean z, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = 128;
        }
        if ((i3 & 2) != 0) {
            j = -53332962556510208L;
        }
        if ((i3 & 4) != 0) {
            z = true;
        }
        if ((i3 & 8) != 0) {
            i2 = 4;
        }
        return m54themeColorsXOJAsU(lj3Var, i, j, z, i2);
    }
}
