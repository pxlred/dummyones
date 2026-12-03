package defpackage;

import android.util.Pair;
import android.util.SparseArray;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.math.RoundingMode;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.PriorityQueue;
import java.util.UUID;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class by2 implements dn2 {
    public static final byte[] M = {-94, 57, 79, 82, 90, -101, 79, 20, -94, 68, 108, 66, 124, 100, -115, -12};
    public static final jx2 N;
    public ay2 A;
    public int B;
    public int C;
    public int D;
    public boolean E;
    public boolean F;
    public fn2 G;
    public vc9[] H;
    public vc9[] I;
    public boolean J;
    public boolean K;
    public long L;
    public final hr8 a;
    public final int b;
    public final List c;
    public final SparseArray d;
    public final i86 e;
    public final i86 f;
    public final i86 g;
    public final byte[] h;
    public final i86 i;
    public final yq3 j;
    public final i86 k;
    public final ArrayDeque l;
    public final ArrayDeque m;
    public final o80 n;
    public final e21 o;
    public jd7 p;
    public byte q;
    public int r;
    public long s;
    public int t;
    public i86 u;
    public long v;
    public int w;
    public long x;
    public long y;
    public long z;

    static {
        ix2 ix2Var = new ix2();
        ix2Var.n = tj5.k("application/x-emsg");
        N = new jx2(ix2Var);
    }

    public by2(hr8 hr8Var, int i) {
        xt2 xt2Var = fm3.Y;
        jd7 jd7Var = jd7.i0;
        this.a = hr8Var;
        this.b = i;
        this.c = Collections.unmodifiableList(jd7Var);
        this.j = new yq3((byte) 22);
        this.k = new i86(16);
        this.e = new i86(oz.u);
        this.f = new i86(6);
        this.g = new i86();
        byte[] bArr = new byte[16];
        this.h = bArr;
        this.i = new i86(bArr);
        this.l = new ArrayDeque();
        this.m = new ArrayDeque();
        this.d = new SparseArray();
        this.p = jd7Var;
        this.y = -9223372036854775807L;
        this.x = -9223372036854775807L;
        this.z = -9223372036854775807L;
        this.G = fn2.o;
        this.H = new vc9[0];
        this.I = new vc9[0];
        this.n = new o80(new vl1(this, (byte) 17));
        this.o = new e21((byte) 0);
        this.L = -1L;
    }

    public static z92 h(ArrayList arrayList) {
        int size = arrayList.size();
        ArrayList arrayList2 = null;
        for (int i = 0; i < size; i++) {
            vn5 vn5Var = (vn5) arrayList.get(i);
            if (vn5Var.Y == 1886614376) {
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList();
                }
                byte[] bArr = vn5Var.Z.a;
                g07 g07VarQ = f72.Q(bArr);
                UUID uuid = g07VarQ == null ? null : g07VarQ.a;
                if (uuid == null) {
                    r55.p0("FragmentedMp4Extractor", "Skipped pssh atom (failed to extract uuid)");
                } else {
                    arrayList2.add(new y92(uuid, null, "video/mp4", bArr));
                }
            }
        }
        if (arrayList2 == null) {
            return null;
        }
        return new z92(null, false, (y92[]) arrayList2.toArray(new y92[0]));
    }

    public static void i(i86 i86Var, int i, rc9 rc9Var) throws m86 {
        i86Var.N(i + 8);
        int iM = i86Var.m();
        byte[] bArr = ne0.a;
        if ((iM & 1) != 0) {
            throw m86.b("Overriding TrackEncryptionBox parameters is unsupported.");
        }
        boolean z = (iM & 2) != 0;
        int iE = i86Var.E();
        if (iE == 0) {
            Arrays.fill(rc9Var.l, 0, rc9Var.e, false);
            return;
        }
        int i2 = rc9Var.e;
        i86 i86Var2 = rc9Var.n;
        if (iE != i2) {
            StringBuilder sbN = um2.n("Senc sample count ", iE, " is different from fragment sample count");
            sbN.append(rc9Var.e);
            throw m86.a(null, sbN.toString());
        }
        Arrays.fill(rc9Var.l, 0, iE, z);
        i86Var2.K(i86Var.a());
        rc9Var.k = true;
        rc9Var.o = true;
        i86Var.k(i86Var2.a, 0, i86Var2.c);
        i86Var2.N(0);
        rc9Var.o = false;
    }

    public static Pair j(long j, i86 i86Var) throws m86 {
        long jG;
        long jG2;
        i86 i86Var2 = i86Var;
        i86Var2.N(8);
        int iE = ne0.e(i86Var2.m());
        i86Var2.O(4);
        long jC = i86Var2.C();
        if (iE == 0) {
            jG = i86Var2.C();
            jG2 = i86Var2.C();
        } else {
            jG = i86Var2.G();
            jG2 = i86Var2.G();
        }
        long j2 = jG2 + j;
        String str = ao9.a;
        long jS = ao9.S(jG, 1000000L, jC, RoundingMode.DOWN);
        i86Var2.O(2);
        int iH = i86Var2.H();
        int[] iArr = new int[iH];
        long[] jArr = new long[iH];
        long[] jArr2 = new long[iH];
        long[] jArr3 = new long[iH];
        long j3 = j2;
        long j4 = jS;
        int i = 0;
        while (i < iH) {
            int iM = i86Var2.m();
            if ((Integer.MIN_VALUE & iM) != 0) {
                throw m86.a(null, "Unhandled indirect reference");
            }
            long jC2 = i86Var2.C();
            iArr[i] = iM & Integer.MAX_VALUE;
            jArr[i] = j3;
            jArr3[i] = j4;
            jG += jC2;
            long[] jArr4 = jArr2;
            long[] jArr5 = jArr3;
            long jS2 = ao9.S(jG, 1000000L, jC, RoundingMode.DOWN);
            jArr4[i] = jS2 - jArr5[i];
            i86Var2.O(4);
            j3 += iArr[i];
            i++;
            iH = iH;
            i86Var2 = i86Var;
            j4 = jS2;
            jArr2 = jArr4;
            jArr3 = jArr5;
        }
        return Pair.create(Long.valueOf(jS), new d21(iArr, jArr, jArr2, jArr3));
    }

    @Override // defpackage.dn2
    public final boolean b(en2 en2Var) {
        jd7 jd7VarN;
        x98 x98VarL = bi1.L(en2Var, true, false);
        if (x98VarL != null) {
            jd7VarN = fm3.n(x98VarL);
        } else {
            xt2 xt2Var = fm3.Y;
            jd7VarN = jd7.i0;
        }
        this.p = jd7VarN;
        return x98VarL == null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:101:0x01de, code lost:
    
        if (r31.E != false) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x01e0, code lost:
    
        r2 = defpackage.oz.v0(r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x01f0, code lost:
    
        if ((r4 + r2) > (r31.B - r31.C)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x01f2, code lost:
    
        r2 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x01f5, code lost:
    
        r2 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x01f6, code lost:
    
        r1.readFully(r8, r12, r4 + r2);
        r6.N(0);
        r20 = r6.m();
     */
    /* JADX WARN: Code restructure failed: missing block: B:107:0x0203, code lost:
    
        if (r20 < 0) goto L520;
     */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x0205, code lost:
    
        r31.D = r20 - r2;
        r13 = r31.e;
        r20 = r4;
        r13.N(0);
        r9.e(4, r13);
        r31.C += 4;
        r31.B += r12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x0222, code lost:
    
        if (r31.I.length <= 0) goto L140;
     */
    /* JADX WARN: Code restructure failed: missing block: B:110:0x0224, code lost:
    
        if (r2 <= 0) goto L140;
     */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x0226, code lost:
    
        r4 = defpackage.oz.q0(r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x022a, code lost:
    
        if (r4 != null) goto L114;
     */
    /* JADX WARN: Code restructure failed: missing block: B:115:0x0231, code lost:
    
        switch(r4.hashCode()) {
            case -1662541442: goto L125;
            case 1331836730: goto L121;
            case 1331856911: goto L117;
            default: goto L116;
        };
     */
    /* JADX WARN: Code restructure failed: missing block: B:116:0x0234, code lost:
    
        r4 = 65535;
     */
    /* JADX WARN: Code restructure failed: missing block: B:118:0x023c, code lost:
    
        if (r4.equals("video/vvc") != false) goto L120;
     */
    /* JADX WARN: Code restructure failed: missing block: B:120:0x023f, code lost:
    
        r4 = r19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:122:0x0246, code lost:
    
        if (r4.equals("video/avc") != false) goto L124;
     */
    /* JADX WARN: Code restructure failed: missing block: B:124:0x0249, code lost:
    
        r4 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:126:0x024f, code lost:
    
        if (r4.equals("video/hevc") != false) goto L128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:128:0x0252, code lost:
    
        r4 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:129:0x0253, code lost:
    
        switch(r4) {
            case 0: goto L137;
            case 1: goto L134;
            case 2: goto L131;
            default: goto L140;
        };
     */
    /* JADX WARN: Code restructure failed: missing block: B:132:0x0262, code lost:
    
        if (((r8[5] & 248) >> 3) != 23) goto L140;
     */
    /* JADX WARN: Code restructure failed: missing block: B:135:0x026c, code lost:
    
        if ((r8[4] & 31) != 6) goto L140;
     */
    /* JADX WARN: Code restructure failed: missing block: B:138:0x027c, code lost:
    
        if (((r8[4] & 126) >> 1) != 39) goto L140;
     */
    /* JADX WARN: Code restructure failed: missing block: B:139:0x027e, code lost:
    
        r4 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:140:0x0280, code lost:
    
        r4 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:141:0x0281, code lost:
    
        r31.F = r4;
        r9.e(r2, r6);
        r31.C += r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:142:0x028b, code lost:
    
        if (r2 <= 0) goto L148;
     */
    /* JADX WARN: Code restructure failed: missing block: B:144:0x028f, code lost:
    
        if (r31.E != false) goto L148;
     */
    /* JADX WARN: Code restructure failed: missing block: B:146:0x0295, code lost:
    
        if (defpackage.oz.r0(r8, r2, r5) == false) goto L148;
     */
    /* JADX WARN: Code restructure failed: missing block: B:147:0x0297, code lost:
    
        r31.E = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:148:0x029a, code lost:
    
        r2 = r17;
        r4 = r20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:150:0x02a7, code lost:
    
        throw defpackage.m86.a(null, "Invalid NAL length");
     */
    /* JADX WARN: Code restructure failed: missing block: B:151:0x02a8, code lost:
    
        r20 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:152:0x02ac, code lost:
    
        if (r31.F == false) goto L165;
     */
    /* JADX WARN: Code restructure failed: missing block: B:153:0x02ae, code lost:
    
        r4 = r31.g;
        r4.K(r2);
        r24 = r6;
        r1.readFully(r4.a, 0, r31.D);
        r9.e(r31.D, r4);
        r2 = r31.D;
        r2 = defpackage.oz.Q0(r4.c, r4.a);
        r4.N(0);
        r4.M(r2);
        r2 = r5.q;
     */
    /* JADX WARN: Code restructure failed: missing block: B:154:0x02d7, code lost:
    
        if (r2 != (-1)) goto L158;
     */
    /* JADX WARN: Code restructure failed: missing block: B:156:0x02db, code lost:
    
        if (r7.a == 0) goto L161;
     */
    /* JADX WARN: Code restructure failed: missing block: B:157:0x02dd, code lost:
    
        r7.f(0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:159:0x02e3, code lost:
    
        if (r7.a == r2) goto L161;
     */
    /* JADX WARN: Code restructure failed: missing block: B:160:0x02e5, code lost:
    
        r7.f(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:161:0x02e8, code lost:
    
        r7.a(r14, r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:162:0x02f4, code lost:
    
        if ((r17.a() & 4) == 0) goto L164;
     */
    /* JADX WARN: Code restructure failed: missing block: B:163:0x02f6, code lost:
    
        r7.b(0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:164:0x02f9, code lost:
    
        r2 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:165:0x02fc, code lost:
    
        r24 = r6;
        r2 = r9.c(r1, r2, false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:166:0x0305, code lost:
    
        r31.C += r2;
        r31.D -= r2;
        r2 = r17;
        r4 = r20;
        r6 = r24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:167:0x0317, code lost:
    
        r17 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:168:0x0319, code lost:
    
        r2 = r31.C;
        r4 = r31.B;
     */
    /* JADX WARN: Code restructure failed: missing block: B:169:0x031d, code lost:
    
        if (r2 >= r4) goto L529;
     */
    /* JADX WARN: Code restructure failed: missing block: B:170:0x031f, code lost:
    
        r31.C += r9.c(r1, r4 - r2, false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:171:0x032b, code lost:
    
        r1 = r17.a();
     */
    /* JADX WARN: Code restructure failed: missing block: B:172:0x0331, code lost:
    
        if (r31.E != false) goto L174;
     */
    /* JADX WARN: Code restructure failed: missing block: B:173:0x0333, code lost:
    
        r1 = r1 | 67108864;
     */
    /* JADX WARN: Code restructure failed: missing block: B:174:0x0336, code lost:
    
        r12 = r1;
        r1 = r17.b();
     */
    /* JADX WARN: Code restructure failed: missing block: B:175:0x033b, code lost:
    
        if (r1 == null) goto L177;
     */
    /* JADX WARN: Code restructure failed: missing block: B:176:0x033d, code lost:
    
        r10 = r14;
        r15 = r1.c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:177:0x0342, code lost:
    
        r10 = r14;
        r15 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:178:0x0344, code lost:
    
        r9.a(r10, r12, r31.B, 0, r15);
     */
    /* JADX WARN: Code restructure failed: missing block: B:180:0x034e, code lost:
    
        if (r3.isEmpty() != false) goto L525;
     */
    /* JADX WARN: Code restructure failed: missing block: B:181:0x0350, code lost:
    
        r1 = (defpackage.zx2) r3.removeFirst();
        r31.w -= r1.c;
        r4 = r1.a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:182:0x0361, code lost:
    
        if (r1.b == false) goto L184;
     */
    /* JADX WARN: Code restructure failed: missing block: B:183:0x0363, code lost:
    
        r4 = r4 + r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:184:0x0364, code lost:
    
        r25 = r4;
        r2 = r31.H;
        r4 = r2.length;
        r5 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:185:0x036a, code lost:
    
        if (r5 >= r4) goto L528;
     */
    /* JADX WARN: Code restructure failed: missing block: B:186:0x036c, code lost:
    
        r2[r5].a(r25, 1, r1.c, r31.w, null);
        r5 = r5 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:188:0x0384, code lost:
    
        if (r17.c() != false) goto L190;
     */
    /* JADX WARN: Code restructure failed: missing block: B:189:0x0386, code lost:
    
        r31.A = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:190:0x0389, code lost:
    
        r31.q = 3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:191:0x038e, code lost:
    
        return 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:299:0x0657, code lost:
    
        throw defpackage.m86.b("Atom size less than header length (unsupported).");
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00c8, code lost:
    
        r9 = r2.a;
        r5 = r2.b;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00d5, code lost:
    
        if (r31.q != 3) goto L87;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00d9, code lost:
    
        if (r2.m != false) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00db, code lost:
    
        r6 = r2.d.d[r2.f];
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00e4, code lost:
    
        r6 = r5.h[r2.f];
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00ea, code lost:
    
        r31.B = r6;
        r6 = r2.d.a.g;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00f8, code lost:
    
        if (java.util.Objects.equals(r6.o, "video/avc") == false) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00fc, code lost:
    
        if ((r4 & 64) == 0) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x00fe, code lost:
    
        r4 = r22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x0101, code lost:
    
        r4 = r21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x010a, code lost:
    
        if (java.util.Objects.equals(r6.o, "video/hevc") == false) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x010e, code lost:
    
        if ((r4 & 128) == 0) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0111, code lost:
    
        r31.E = r4 ^ 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x0119, code lost:
    
        if (r2.f >= r2.i) goto L79;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x011b, code lost:
    
        r1.w(r31.B);
        r1 = r2.b();
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0124, code lost:
    
        if (r1 != null) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x0127, code lost:
    
        r3 = r5.n;
        r1 = r1.d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x012b, code lost:
    
        if (r1 == 0) goto L69;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x012d, code lost:
    
        r3.O(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x0130, code lost:
    
        r1 = r2.f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x0134, code lost:
    
        if (r5.k == false) goto L74;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x013a, code lost:
    
        if (r5.l[r1] == false) goto L74;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x013c, code lost:
    
        r3.O(r3.H() * 6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x0148, code lost:
    
        if (r2.c() != false) goto L77;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x014a, code lost:
    
        r31.A = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x014d, code lost:
    
        r31.q = 3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x0150, code lost:
    
        return r21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x0159, code lost:
    
        if (r2.d.a.h != r22) goto L82;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x015b, code lost:
    
        r31.B -= 8;
        r1.w(r20);
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x0166, code lost:
    
        r4 = "audio/ac4".equals(r2.d.a.g.o);
        r6 = r31.B;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x0176, code lost:
    
        if (r4 == false) goto L85;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x0178, code lost:
    
        r31.C = r2.d(r6, 7);
        defpackage.bi1.s(r31.B, r8);
        r9.e(7, r8);
        r6 = r31.C + 7;
        r31.C = r6;
        r4 = r21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x018f, code lost:
    
        r4 = r21;
        r6 = r2.d(r6, r4);
        r31.C = r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x0197, code lost:
    
        r31.B += r6;
        r31.q = 4;
        r31.D = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x01a0, code lost:
    
        r4 = r2.d;
        r6 = r4.a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x01a6, code lost:
    
        if (r2.m != false) goto L90;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x01a8, code lost:
    
        r14 = r4.f[r2.f];
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x01af, code lost:
    
        r14 = r5.i[r2.f];
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x01b5, code lost:
    
        r4 = r6.k;
        r5 = r6.g;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x01b9, code lost:
    
        if (r4 == 0) goto L167;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x01bb, code lost:
    
        r6 = r31.f;
        r8 = r6.a;
        r8[0] = 0;
        r8[1] = 0;
        r8[r19] = 0;
        r12 = 4 - r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x01cb, code lost:
    
        r17 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x01d1, code lost:
    
        if (r31.C >= r31.B) goto L518;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x01d3, code lost:
    
        r2 = r31.D;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x01d5, code lost:
    
        if (r2 != 0) goto L519;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x01da, code lost:
    
        if (r31.I.length > 0) goto L102;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.dn2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int c(en2 en2Var, nk nkVar) throws IOException {
        char c;
        int i;
        int i2;
        int i3;
        String strV;
        String strV2;
        long jS;
        long jC;
        long j;
        long j2;
        int i4;
        en2 en2Var2 = en2Var;
        while (true) {
            byte b = this.q;
            ArrayDeque arrayDeque = this.l;
            o80 o80Var = this.n;
            i86 i86Var = this.i;
            e21 e21Var = this.o;
            SparseArray sparseArray = this.d;
            int i5 = 1;
            if (b != 0) {
                ArrayDeque arrayDeque2 = this.m;
                int i6 = this.b;
                if (b != 1) {
                    long j3 = Long.MAX_VALUE;
                    if (b != 2) {
                        ay2 ay2Var = this.A;
                        if (ay2Var != null) {
                            c = 2;
                            i = 1;
                            i2 = 8;
                            i3 = 0;
                            break;
                        }
                        int size = sparseArray.size();
                        c = 2;
                        ay2 ay2Var2 = null;
                        int i7 = 0;
                        while (i7 < size) {
                            ay2 ay2Var3 = (ay2) sparseArray.valueAt(i7);
                            boolean z = ay2Var3.m;
                            int i8 = i5;
                            rc9 rc9Var = ay2Var3.b;
                            if ((z || ay2Var3.f != ay2Var3.d.b) && (!z || ay2Var3.h != rc9Var.d)) {
                                long j4 = !z ? ay2Var3.d.c[ay2Var3.f] : rc9Var.f[ay2Var3.h];
                                if (j4 < j3) {
                                    j3 = j4;
                                    ay2Var2 = ay2Var3;
                                }
                            }
                            i7++;
                            i5 = i8;
                        }
                        i = i5;
                        i2 = 8;
                        i3 = 0;
                        if (ay2Var2 == null) {
                            int position = (int) (this.v - en2Var2.getPosition());
                            if (position < 0) {
                                throw m86.a(null, "Offset to end of mdat was negative.");
                            }
                            en2Var2.w(position);
                            g();
                        } else {
                            int position2 = (int) ((!ay2Var2.m ? ay2Var2.d.c[ay2Var2.f] : ay2Var2.b.f[ay2Var2.h]) - en2Var2.getPosition());
                            if (position2 < 0) {
                                r55.p0("FragmentedMp4Extractor", "Ignoring negative offset to sample data.");
                                position2 = 0;
                            }
                            en2Var2.w(position2);
                            this.A = ay2Var2;
                            ay2Var = ay2Var2;
                        }
                    } else {
                        int size2 = sparseArray.size();
                        ay2 ay2Var4 = null;
                        for (int i9 = 0; i9 < size2; i9++) {
                            rc9 rc9Var2 = ((ay2) sparseArray.valueAt(i9)).b;
                            if (rc9Var2.o) {
                                long j5 = rc9Var2.c;
                                if (j5 < j3) {
                                    ay2Var4 = (ay2) sparseArray.valueAt(i9);
                                    j3 = j5;
                                }
                            }
                        }
                        if (ay2Var4 == null) {
                            this.q = (byte) 3;
                        } else {
                            int position3 = (int) (j3 - en2Var2.getPosition());
                            if (position3 < 0) {
                                throw m86.a(null, "Offset to encryption data was negative.");
                            }
                            en2Var2.w(position3);
                            rc9 rc9Var3 = ay2Var4.b;
                            i86 i86Var2 = rc9Var3.n;
                            en2Var2.readFully(i86Var2.a, 0, i86Var2.c);
                            i86Var2.N(0);
                            rc9Var3.o = false;
                        }
                    }
                } else {
                    int i10 = (int) (this.s - this.t);
                    i86 i86Var3 = this.u;
                    if (i86Var3 != null) {
                        en2Var2.readFully(i86Var3.a, 8, i10);
                        int i11 = this.r;
                        vn5 vn5Var = new vn5(i11, i86Var3);
                        if (!arrayDeque.isEmpty()) {
                            ((un5) arrayDeque.peek()).h0.add(vn5Var);
                        } else if (i11 == 1936286840) {
                            Pair pairJ = j(en2Var2.getPosition(), i86Var3);
                            e21Var.a((d21) pairJ.second);
                            LinkedHashMap linkedHashMap = e21Var.X;
                            this.z = ((Long) pairJ.first).longValue();
                            if (this.K) {
                                i4 = 1;
                            } else {
                                i4 = 1;
                                this.G.H(linkedHashMap.size() == 1 ? (ht7) pairJ.second : e21Var.b());
                                this.J = true;
                            }
                            if ((i6 & 256) != 0 && !this.K && linkedHashMap.size() > i4) {
                                this.L = en2Var2.getPosition();
                            }
                        } else if (i11 == 1701671783 && this.H.length != 0) {
                            i86Var3.N(8);
                            int iE = ne0.e(i86Var3.m());
                            long j6 = -9223372036854775807L;
                            if (iE == 0) {
                                strV = i86Var3.v();
                                strV.getClass();
                                strV2 = i86Var3.v();
                                strV2.getClass();
                                long jC2 = i86Var3.C();
                                long jC3 = i86Var3.C();
                                RoundingMode roundingMode = RoundingMode.DOWN;
                                long jS2 = ao9.S(jC3, 1000000L, jC2, roundingMode);
                                long j7 = this.z;
                                long j8 = j7 != -9223372036854775807L ? j7 + jS2 : -9223372036854775807L;
                                jS = ao9.S(i86Var3.C(), 1000L, jC2, roundingMode);
                                jC = i86Var3.C();
                                j = -9223372036854775807L;
                                j6 = jS2;
                                j2 = j8;
                            } else if (iE != 1) {
                                wl1.z("Skipping unsupported emsg version: ", iE, "FragmentedMp4Extractor");
                            } else {
                                long jC4 = i86Var3.C();
                                long jG = i86Var3.G();
                                RoundingMode roundingMode2 = RoundingMode.DOWN;
                                long jS3 = ao9.S(jG, 1000000L, jC4, roundingMode2);
                                jS = ao9.S(i86Var3.C(), 1000L, jC4, roundingMode2);
                                jC = i86Var3.C();
                                strV = i86Var3.v();
                                strV.getClass();
                                strV2 = i86Var3.v();
                                strV2.getClass();
                                j2 = jS3;
                                j = -9223372036854775807L;
                            }
                            byte[] bArr = new byte[i86Var3.a()];
                            long j9 = j;
                            i86Var3.k(bArr, 0, i86Var3.a());
                            yq3 yq3Var = this.j;
                            DataOutputStream dataOutputStream = (DataOutputStream) yq3Var.Z;
                            ByteArrayOutputStream byteArrayOutputStream = (ByteArrayOutputStream) yq3Var.Y;
                            byteArrayOutputStream.reset();
                            try {
                                dataOutputStream.writeBytes(strV);
                                dataOutputStream.writeByte(0);
                                dataOutputStream.writeBytes(strV2);
                                dataOutputStream.writeByte(0);
                                dataOutputStream.writeLong(jS);
                                dataOutputStream.writeLong(jC);
                                dataOutputStream.write(bArr);
                                dataOutputStream.flush();
                                i86 i86Var4 = new i86(byteArrayOutputStream.toByteArray());
                                int iA = i86Var4.a();
                                for (vc9 vc9Var : this.H) {
                                    i86Var4.N(0);
                                    vc9Var.e(iA, i86Var4);
                                }
                                if (j2 == j9) {
                                    arrayDeque2.addLast(new zx2(iA, j6, true));
                                    this.w += iA;
                                } else if (arrayDeque2.isEmpty()) {
                                    for (vc9 vc9Var2 : this.H) {
                                        vc9Var2.a(j2, 1, iA, 0, null);
                                    }
                                } else {
                                    arrayDeque2.addLast(new zx2(iA, j2, false));
                                    this.w += iA;
                                }
                            } catch (IOException e) {
                                throw new RuntimeException(e);
                            }
                        }
                        en2Var2 = en2Var;
                    } else {
                        en2Var2.w(i10);
                    }
                    k(en2Var2.getPosition());
                }
            } else {
                int i12 = this.t;
                i86 i86Var5 = this.k;
                if (i12 == 0) {
                    if (!en2Var2.i(i86Var5.a, 0, 8, true)) {
                        long j10 = this.L;
                        if (j10 == -1) {
                            o80Var.b(0);
                            return -1;
                        }
                        nkVar.a = j10;
                        this.L = -1L;
                        this.G.H(e21Var.b());
                        this.K = true;
                        return 1;
                    }
                    this.t = 8;
                    i86Var5.N(0);
                    this.s = i86Var5.C();
                    this.r = i86Var5.m();
                }
                long j11 = this.s;
                if (j11 == 1) {
                    en2Var2.readFully(i86Var5.a, 8, 8);
                    this.t += 8;
                    this.s = i86Var5.G();
                } else if (j11 == 0) {
                    long jF = en2Var2.f();
                    if (jF == -1 && !arrayDeque.isEmpty()) {
                        jF = ((un5) arrayDeque.peek()).Z;
                    }
                    if (jF != -1) {
                        this.s = (jF - en2Var2.getPosition()) + this.t;
                    }
                }
                long j12 = this.s;
                int i13 = this.t;
                long j13 = i13;
                if (j12 < j13) {
                    if (this.r != 1718773093 || i13 != 8) {
                        break;
                    }
                    this.s = j13;
                    j12 = j13;
                }
                if (this.L != -1) {
                    if (this.r == 1936286840) {
                        i86Var.K((int) j12);
                        System.arraycopy(i86Var5.a, 0, i86Var.a, 0, 8);
                        en2Var2.readFully(i86Var.a, 8, (int) (this.s - this.t));
                        e21Var.a((d21) j(en2Var2.m(), i86Var).second);
                    } else {
                        en2Var2.k((int) (j12 - j13), true);
                    }
                    g();
                } else {
                    long position4 = en2Var2.getPosition() - this.t;
                    int i14 = this.r;
                    if ((i14 == 1836019558 || i14 == 1835295092) && !this.J) {
                        this.G.H(new h70(this.y, position4));
                        this.J = true;
                    }
                    if (this.r == 1836019558) {
                        int size3 = sparseArray.size();
                        for (int i15 = 0; i15 < size3; i15++) {
                            rc9 rc9Var4 = ((ay2) sparseArray.valueAt(i15)).b;
                            rc9Var4.getClass();
                            rc9Var4.c = position4;
                            rc9Var4.b = position4;
                        }
                    }
                    int i16 = this.r;
                    if (i16 == 1835295092) {
                        this.A = null;
                        this.v = position4 + this.s;
                        this.q = (byte) 2;
                    } else if (i16 == 1836019574 || i16 == 1953653099 || i16 == 1835297121 || i16 == 1835626086 || i16 == 1937007212 || i16 == 1836019558 || i16 == 1953653094 || i16 == 1836475768 || i16 == 1701082227 || i16 == 1835365473) {
                        long position5 = en2Var2.getPosition();
                        long j14 = this.s;
                        long j15 = (position5 + j14) - 8;
                        if (j14 != this.t && this.r == 1835365473) {
                            i86Var.K(8);
                            en2Var2.z(i86Var.a, 0, 8);
                            ne0.a(i86Var);
                            en2Var2.w(i86Var.b);
                            en2Var2.v();
                        }
                        arrayDeque.push(new un5(this.r, j15));
                        if (this.s == this.t) {
                            k(j15);
                        } else {
                            g();
                        }
                    } else if (i16 == 1751411826 || i16 == 1835296868 || i16 == 1836476516 || i16 == 1936286840 || i16 == 1937011556 || i16 == 1937011827 || i16 == 1668576371 || i16 == 1937011555 || i16 == 1937011578 || i16 == 1937013298 || i16 == 1937007471 || i16 == 1668232756 || i16 == 1937011571 || i16 == 1952867444 || i16 == 1952868452 || i16 == 1953196132 || i16 == 1953654136 || i16 == 1953658222 || i16 == 1886614376 || i16 == 1935763834 || i16 == 1935763823 || i16 == 1936027235 || i16 == 1970628964 || i16 == 1935828848 || i16 == 1936158820 || i16 == 1701606260 || i16 == 1835362404 || i16 == 1701671783 || i16 == 1969517665 || i16 == 1801812339 || i16 == 1768715124) {
                        if (this.t != 8) {
                            throw m86.b("Leaf atom defines extended atom size (unsupported).");
                        }
                        if (this.s > 2147483647L) {
                            throw m86.b("Leaf atom with length > 2147483647 (unsupported).");
                        }
                        i86 i86Var6 = new i86((int) this.s);
                        System.arraycopy(i86Var5.a, 0, i86Var6.a, 0, 8);
                        this.u = i86Var6;
                        this.q = (byte) 1;
                    } else {
                        if (this.s > 2147483647L) {
                            throw m86.b("Skipping atom with length > 2147483647 (unsupported).");
                        }
                        this.u = null;
                        this.q = (byte) 1;
                    }
                }
            }
        }
    }

    @Override // defpackage.dn2
    public final void d(long j, long j2) {
        SparseArray sparseArray = this.d;
        int size = sparseArray.size();
        for (int i = 0; i < size; i++) {
            ((ay2) sparseArray.valueAt(i)).e();
        }
        this.m.clear();
        this.w = 0;
        ((PriorityQueue) this.n.e).clear();
        this.x = j2;
        this.l.clear();
        g();
    }

    @Override // defpackage.dn2
    public final List e() {
        return this.p;
    }

    @Override // defpackage.dn2
    public final void f(fn2 fn2Var) {
        int i;
        int i2 = this.b;
        if ((i2 & 32) == 0) {
            fn2Var = new eq2(fn2Var, this.a);
        }
        this.G = fn2Var;
        g();
        vc9[] vc9VarArr = new vc9[2];
        this.H = vc9VarArr;
        int i3 = 100;
        int i4 = 0;
        if ((i2 & 4) != 0) {
            vc9VarArr[0] = this.G.E(100, 5);
            i = 1;
            i3 = 101;
        } else {
            i = 0;
        }
        vc9[] vc9VarArr2 = (vc9[]) ao9.N(i, this.H);
        this.H = vc9VarArr2;
        for (vc9 vc9Var : vc9VarArr2) {
            vc9Var.g(N);
        }
        List list = this.c;
        this.I = new vc9[list.size()];
        while (i4 < this.I.length) {
            vc9 vc9VarE = this.G.E(i3, 3);
            vc9VarE.g((jx2) list.get(i4));
            this.I[i4] = vc9VarE;
            i4++;
            i3++;
        }
    }

    public final void g() {
        this.q = (byte) 0;
        this.t = 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:345:0x0802, code lost:
    
        g();
     */
    /* JADX WARN: Code restructure failed: missing block: B:346:0x0805, code lost:
    
        return;
     */
    /* JADX WARN: Removed duplicated region for block: B:272:0x066b  */
    /* JADX WARN: Removed duplicated region for block: B:308:0x0718  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void k(long j) throws m86 {
        li5 li5Var;
        int i;
        long j2;
        ox1 ox1Var;
        int i2;
        ox1 ox1Var2;
        ArrayList arrayList;
        int i3;
        int i4;
        ArrayList arrayList2;
        ArrayList arrayList3;
        int i5;
        int iM;
        int i6;
        int size;
        int i7;
        byte[] bArr;
        int i8;
        boolean z;
        int i9;
        ArrayList arrayList4;
        ArrayList arrayList5;
        int i10;
        int i11;
        boolean z2;
        boolean z3;
        int iM2;
        int i12;
        int iM3;
        while (true) {
            ArrayDeque arrayDeque = this.l;
            if (arrayDeque.isEmpty() || ((un5) arrayDeque.peek()).Z != j) {
                break;
            }
            un5 un5Var = (un5) arrayDeque.pop();
            int i13 = un5Var.Y;
            ArrayList arrayList6 = un5Var.i0;
            ArrayList arrayList7 = un5Var.h0;
            int i14 = this.b;
            int i15 = 12;
            SparseArray sparseArray = this.d;
            if (i13 == 1836019574) {
                z92 z92VarH = h(arrayList7);
                un5 un5VarD = un5Var.d(1836475768);
                un5VarD.getClass();
                SparseArray sparseArray2 = new SparseArray();
                ArrayList arrayList8 = un5VarD.h0;
                int size2 = arrayList8.size();
                int i16 = 0;
                long jC = -9223372036854775807L;
                while (i16 < size2) {
                    vn5 vn5Var = (vn5) arrayList8.get(i16);
                    int i17 = vn5Var.Y;
                    i86 i86Var = vn5Var.Z;
                    if (i17 == 1953654136) {
                        i86Var.N(i15);
                        arrayList = arrayList8;
                        Pair pairCreate = Pair.create(Integer.valueOf(i86Var.m()), new ox1(i86Var.m() - 1, i86Var.m(), i86Var.m(), i86Var.m()));
                        sparseArray2.put(((Integer) pairCreate.first).intValue(), (ox1) pairCreate.second);
                    } else {
                        arrayList = arrayList8;
                        if (i17 == 1835362404) {
                            i86Var.N(8);
                            jC = ne0.e(i86Var.m()) == 0 ? i86Var.C() : i86Var.G();
                        }
                    }
                    i16++;
                    arrayList8 = arrayList;
                    i15 = 12;
                }
                int i18 = 0;
                un5 un5VarD2 = un5Var.d(1835365473);
                li5 li5VarF = un5VarD2 != null ? ne0.f(un5VarD2) : null;
                g33 g33Var = new g33();
                vn5 vn5VarE = un5Var.e(1969517665);
                if (vn5VarE != null) {
                    li5 li5VarK = ne0.k(vn5VarE);
                    g33Var.b(li5VarK);
                    li5Var = li5VarK;
                } else {
                    li5Var = null;
                }
                vn5 vn5VarE2 = un5Var.e(1836476516);
                vn5VarE2.getClass();
                li5 li5Var2 = new li5(ne0.g(vn5VarE2.Z));
                ArrayList arrayListJ = ne0.j(un5Var, g33Var, jC, z92VarH, (i14 & 16) != 0, false, new xg0(this), false);
                int size3 = arrayListJ.size();
                if (sparseArray.size() == 0) {
                    String strK = o32.K(arrayListJ);
                    int i19 = 0;
                    while (i19 < size3) {
                        wc9 wc9Var = (wc9) arrayListJ.get(i19);
                        pc9 pc9Var = wc9Var.a;
                        fn2 fn2Var = this.G;
                        int i20 = pc9Var.b;
                        int i21 = pc9Var.a;
                        String str = strK;
                        jx2 jx2Var = pc9Var.g;
                        long j3 = pc9Var.e;
                        vc9 vc9VarE = fn2Var.E(i19, i20);
                        vc9VarE.d(j3);
                        int i22 = i19;
                        ix2 ix2VarA = jx2Var.a();
                        ArrayList arrayList9 = arrayListJ;
                        ix2VarA.m = tj5.k(str);
                        if (i20 == 1) {
                            int i23 = g33Var.a;
                            i = size3;
                            j2 = j3;
                            if (i23 != -1 && (i2 = g33Var.b) != -1) {
                                ix2VarA.I = i23;
                                ix2VarA.J = i2;
                            }
                        } else {
                            i = size3;
                            j2 = j3;
                        }
                        s22.k0(i20, li5VarF, ix2VarA, jx2Var.l, li5Var, li5Var2);
                        if (sparseArray2.size() == 1) {
                            ox1Var = (ox1) sparseArray2.valueAt(i18);
                        } else {
                            ox1Var = (ox1) sparseArray2.get(i21);
                            ox1Var.getClass();
                        }
                        sparseArray.put(i21, new ay2(vc9VarE, wc9Var, ox1Var, new jx2(ix2VarA)));
                        this.y = Math.max(this.y, j2);
                        i19 = i22 + 1;
                        strK = str;
                        arrayListJ = arrayList9;
                        size3 = i;
                        i18 = 0;
                    }
                    this.G.r();
                } else {
                    ArrayList arrayList10 = arrayListJ;
                    w02.L(sparseArray.size() == size3);
                    int i24 = 0;
                    while (i24 < size3) {
                        ArrayList arrayList11 = arrayList10;
                        wc9 wc9Var2 = (wc9) arrayList11.get(i24);
                        int i25 = wc9Var2.a.a;
                        ay2 ay2Var = (ay2) sparseArray.get(i25);
                        if (sparseArray2.size() == 1) {
                            ox1Var2 = (ox1) sparseArray2.valueAt(0);
                        } else {
                            ox1Var2 = (ox1) sparseArray2.get(i25);
                            ox1Var2.getClass();
                        }
                        ay2Var.d = wc9Var2;
                        ay2Var.e = ox1Var2;
                        ay2Var.a.g(ay2Var.j);
                        ay2Var.e();
                        i24++;
                        arrayList10 = arrayList11;
                    }
                }
            } else if (i13 == 1836019558) {
                int size4 = arrayList6.size();
                int i26 = 0;
                while (i26 < size4) {
                    un5 un5Var2 = (un5) arrayList6.get(i26);
                    if (un5Var2.Y == 1953653094) {
                        vn5 vn5VarE3 = un5Var2.e(1952868452);
                        ArrayList arrayList12 = un5Var2.h0;
                        vn5VarE3.getClass();
                        i86 i86Var2 = vn5VarE3.Z;
                        i86Var2.N(8);
                        int iM4 = i86Var2.m();
                        byte[] bArr2 = ne0.a;
                        ay2 ay2Var2 = (ay2) sparseArray.get(i86Var2.m());
                        if (ay2Var2 == null) {
                            i3 = size4;
                            ay2Var2 = null;
                        } else {
                            rc9 rc9Var = ay2Var2.b;
                            if ((iM4 & 1) != 0) {
                                long jG = i86Var2.G();
                                rc9Var.b = jG;
                                rc9Var.c = jG;
                            }
                            ox1 ox1Var3 = ay2Var2.e;
                            int iM5 = (iM4 & 2) != 0 ? i86Var2.m() - 1 : ox1Var3.a;
                            int iM6 = (iM4 & 8) != 0 ? i86Var2.m() : ox1Var3.b;
                            if ((iM4 & 16) != 0) {
                                i3 = size4;
                                iM = i86Var2.m();
                            } else {
                                i3 = size4;
                                iM = ox1Var3.c;
                            }
                            rc9Var.a = new ox1(iM5, iM6, iM, (iM4 & 32) != 0 ? i86Var2.m() : ox1Var3.d);
                        }
                        if (ay2Var2 == null) {
                            i4 = i26;
                            arrayList2 = arrayList6;
                            arrayList3 = arrayList7;
                            i5 = i14;
                        } else {
                            rc9 rc9Var2 = ay2Var2.b;
                            long j4 = rc9Var2.p;
                            boolean z4 = rc9Var2.q;
                            ay2Var2.e();
                            ay2Var2.m = true;
                            vn5 vn5VarE4 = un5Var2.e(1952867444);
                            if (vn5VarE4 == null || (i14 & 2) != 0) {
                                rc9Var2.p = j4;
                                rc9Var2.q = z4;
                            } else {
                                i86 i86Var3 = vn5VarE4.Z;
                                i86Var3.N(8);
                                rc9Var2.p = ne0.e(i86Var3.m()) == 1 ? i86Var3.G() : i86Var3.C();
                                rc9Var2.q = true;
                            }
                            int size5 = arrayList12.size();
                            int i27 = 0;
                            int i28 = 0;
                            int i29 = 0;
                            while (true) {
                                i6 = 1953658222;
                                if (i27 >= size5) {
                                    break;
                                }
                                vn5 vn5Var2 = (vn5) arrayList12.get(i27);
                                int i30 = i26;
                                if (vn5Var2.Y == 1953658222) {
                                    i86 i86Var4 = vn5Var2.Z;
                                    i86Var4.N(12);
                                    int iE = i86Var4.E();
                                    if (iE > 0) {
                                        i29 += iE;
                                        i28++;
                                    }
                                }
                                i27++;
                                i26 = i30;
                            }
                            i4 = i26;
                            ay2Var2.h = 0;
                            ay2Var2.g = 0;
                            ay2Var2.f = 0;
                            rc9Var2.d = i28;
                            rc9Var2.e = i29;
                            if (rc9Var2.g.length < i28) {
                                rc9Var2.f = new long[i28];
                                rc9Var2.g = new int[i28];
                            }
                            if (rc9Var2.h.length < i29) {
                                int i31 = (i29 * 125) / 100;
                                rc9Var2.h = new int[i31];
                                rc9Var2.i = new long[i31];
                                rc9Var2.j = new boolean[i31];
                                rc9Var2.l = new boolean[i31];
                            }
                            int i32 = 0;
                            int i33 = 0;
                            int i34 = 0;
                            while (true) {
                                long j5 = 0;
                                if (i32 < size5) {
                                    vn5 vn5Var3 = (vn5) arrayList12.get(i32);
                                    if (vn5Var3.Y == i6) {
                                        int i35 = i33 + 1;
                                        i86 i86Var5 = vn5Var3.Z;
                                        i86Var5.N(8);
                                        int iM7 = i86Var5.m();
                                        byte[] bArr3 = ne0.a;
                                        i9 = i32;
                                        pc9 pc9Var2 = ay2Var2.d.a;
                                        arrayList4 = arrayList6;
                                        ox1 ox1Var4 = rc9Var2.a;
                                        String str2 = ao9.a;
                                        arrayList5 = arrayList7;
                                        rc9Var2.g[i33] = i86Var5.E();
                                        long[] jArr = rc9Var2.f;
                                        i10 = size5;
                                        i11 = i14;
                                        long j6 = rc9Var2.b;
                                        jArr[i33] = j6;
                                        if ((iM7 & 1) != 0) {
                                            jArr[i33] = j6 + i86Var5.m();
                                        }
                                        boolean z5 = (iM7 & 4) != 0;
                                        int iM8 = ox1Var4.d;
                                        if (z5) {
                                            iM8 = i86Var5.m();
                                        }
                                        boolean z6 = (iM7 & 256) != 0;
                                        boolean z7 = z5;
                                        boolean z8 = (iM7 & 512) != 0;
                                        boolean z9 = (iM7 & 1024) != 0;
                                        boolean z10 = (iM7 & 2048) != 0;
                                        boolean z11 = z9;
                                        long[] jArr2 = pc9Var2.i;
                                        int i36 = iM8;
                                        long[] jArr3 = pc9Var2.j;
                                        if (jArr2 == null || jArr2.length != 1 || jArr3 == null) {
                                            z2 = z6;
                                        } else {
                                            long j7 = jArr2[0];
                                            if (j7 == 0) {
                                                z2 = z6;
                                            } else {
                                                z2 = z6;
                                                long j8 = pc9Var2.d;
                                                RoundingMode roundingMode = RoundingMode.DOWN;
                                                if (ao9.S(j7, 1000000L, j8, roundingMode) + ao9.S(jArr3[0], 1000000L, pc9Var2.c, roundingMode) >= pc9Var2.e) {
                                                }
                                            }
                                            j5 = jArr3[0];
                                        }
                                        int[] iArr = rc9Var2.h;
                                        long[] jArr4 = rc9Var2.i;
                                        boolean z12 = z2;
                                        boolean[] zArr = rc9Var2.j;
                                        boolean z13 = pc9Var2.b == 2 && (i11 & 1) != 0;
                                        int i37 = rc9Var2.g[i33] + i34;
                                        int i38 = i34;
                                        long j9 = pc9Var2.c;
                                        boolean z14 = z10;
                                        long j10 = rc9Var2.p;
                                        int i39 = i38;
                                        while (i39 < i37) {
                                            int iM9 = z12 ? i86Var5.m() : ox1Var4.b;
                                            boolean z15 = z14;
                                            if (iM9 < 0) {
                                                throw m86.a(null, "Unexpected negative value: " + iM9);
                                            }
                                            if (z8) {
                                                z3 = z13;
                                                iM2 = i86Var5.m();
                                            } else {
                                                z3 = z13;
                                                iM2 = ox1Var4.c;
                                            }
                                            if (iM2 < 0) {
                                                throw m86.a(null, "Unexpected negative value: " + iM2);
                                            }
                                            int iM10 = z11 ? i86Var5.m() : (i39 == 0 && z7) ? i36 : ox1Var4.d;
                                            if (z15) {
                                                i12 = iM10;
                                                iM3 = i86Var5.m();
                                            } else {
                                                i12 = iM10;
                                                iM3 = 0;
                                            }
                                            int i40 = i37;
                                            long[] jArr5 = jArr4;
                                            long jS = ao9.S((iM3 + j10) - j5, 1000000L, j9, RoundingMode.DOWN);
                                            jArr5[i39] = jS;
                                            if (!rc9Var2.q) {
                                                jArr5[i39] = jS + ay2Var2.d.i;
                                            }
                                            iArr[i39] = iM2;
                                            zArr[i39] = ((i12 >> 16) & 1) == 0 && (!z3 || i39 == 0);
                                            j10 += iM9;
                                            i39++;
                                            z14 = z15;
                                            z13 = z3;
                                            jArr4 = jArr5;
                                            i37 = i40;
                                        }
                                        rc9Var2.p = j10;
                                        i33 = i35;
                                        i34 = i37;
                                    } else {
                                        i9 = i32;
                                        arrayList4 = arrayList6;
                                        arrayList5 = arrayList7;
                                        i10 = size5;
                                        i11 = i14;
                                    }
                                    i32 = i9 + 1;
                                    arrayList6 = arrayList4;
                                    arrayList7 = arrayList5;
                                    i14 = i11;
                                    size5 = i10;
                                    i6 = 1953658222;
                                } else {
                                    arrayList2 = arrayList6;
                                    arrayList3 = arrayList7;
                                    i5 = i14;
                                    pc9 pc9Var3 = ay2Var2.d.a;
                                    ox1 ox1Var5 = rc9Var2.a;
                                    ox1Var5.getClass();
                                    qc9 qc9Var = pc9Var3.l[ox1Var5.a];
                                    vn5 vn5VarE5 = un5Var2.e(1935763834);
                                    if (vn5VarE5 != null) {
                                        qc9Var.getClass();
                                        i86 i86Var6 = vn5VarE5.Z;
                                        short s = qc9Var.d;
                                        i86Var6.N(8);
                                        int iM11 = i86Var6.m();
                                        byte[] bArr4 = ne0.a;
                                        if ((iM11 & 1) == 1) {
                                            i86Var6.O(8);
                                        }
                                        int iA = i86Var6.A();
                                        int iE2 = i86Var6.E();
                                        if (iE2 > rc9Var2.e) {
                                            StringBuilder sbN = um2.n("Saiz sample count ", iE2, " is greater than fragment sample count");
                                            sbN.append(rc9Var2.e);
                                            throw m86.a(null, sbN.toString());
                                        }
                                        if (iA == 0) {
                                            boolean[] zArr2 = rc9Var2.l;
                                            i8 = 0;
                                            for (int i41 = 0; i41 < iE2; i41++) {
                                                int iA2 = i86Var6.A();
                                                i8 += iA2;
                                                zArr2[i41] = iA2 > s;
                                            }
                                            z = false;
                                        } else {
                                            boolean z16 = iA > s;
                                            i8 = iA * iE2;
                                            z = false;
                                            Arrays.fill(rc9Var2.l, 0, iE2, z16);
                                        }
                                        Arrays.fill(rc9Var2.l, iE2, rc9Var2.e, z);
                                        if (i8 > 0) {
                                            rc9Var2.n.K(i8);
                                            rc9Var2.k = true;
                                            rc9Var2.o = true;
                                        }
                                    }
                                    vn5 vn5VarE6 = un5Var2.e(1935763823);
                                    if (vn5VarE6 != null) {
                                        i86 i86Var7 = vn5VarE6.Z;
                                        i86Var7.N(8);
                                        int iM12 = i86Var7.m();
                                        byte[] bArr5 = ne0.a;
                                        if ((iM12 & 1) == 1) {
                                            i86Var7.O(8);
                                        }
                                        int iE3 = i86Var7.E();
                                        if (iE3 != 1) {
                                            throw m86.a(null, "Unexpected saio entry count: " + iE3);
                                        }
                                        rc9Var2.c += ne0.e(iM12) == 0 ? i86Var7.C() : i86Var7.G();
                                    }
                                    vn5 vn5VarE7 = un5Var2.e(1936027235);
                                    if (vn5VarE7 != null) {
                                        i(vn5VarE7.Z, 0, rc9Var2);
                                    }
                                    String str3 = qc9Var != null ? qc9Var.b : null;
                                    i86 i86Var8 = null;
                                    i86 i86Var9 = null;
                                    for (int i42 = 0; i42 < arrayList12.size(); i42++) {
                                        vn5 vn5Var4 = (vn5) arrayList12.get(i42);
                                        i86 i86Var10 = vn5Var4.Z;
                                        int i43 = vn5Var4.Y;
                                        if (i43 == 1935828848) {
                                            i86Var10.N(12);
                                            if (i86Var10.m() == 1936025959) {
                                                i86Var8 = i86Var10;
                                            }
                                        } else if (i43 == 1936158820) {
                                            i86Var10.N(12);
                                            if (i86Var10.m() == 1936025959) {
                                                i86Var9 = i86Var10;
                                            }
                                        }
                                    }
                                    if (i86Var8 == null || i86Var9 == null) {
                                        size = arrayList12.size();
                                        for (i7 = 0; i7 < size; i7++) {
                                            vn5 vn5Var5 = (vn5) arrayList12.get(i7);
                                            if (vn5Var5.Y == 1970628964) {
                                                i86 i86Var11 = vn5Var5.Z;
                                                i86Var11.N(8);
                                                byte[] bArr6 = this.h;
                                                i86Var11.k(bArr6, 0, 16);
                                                if (Arrays.equals(bArr6, M)) {
                                                    i(i86Var11, 16, rc9Var2);
                                                }
                                            }
                                        }
                                    } else {
                                        i86Var8.N(8);
                                        int iE4 = ne0.e(i86Var8.m());
                                        i86Var8.O(4);
                                        if (iE4 == 1) {
                                            i86Var8.O(4);
                                        }
                                        if (i86Var8.m() != 1) {
                                            throw m86.b("Entry count in sbgp != 1 (unsupported).");
                                        }
                                        i86Var9.N(8);
                                        int iE5 = ne0.e(i86Var9.m());
                                        i86Var9.O(4);
                                        if (iE5 == 1) {
                                            if (i86Var9.C() == 0) {
                                                throw m86.b("Variable length description in sgpd found (unsupported)");
                                            }
                                        } else if (iE5 >= 2) {
                                            i86Var9.O(4);
                                        }
                                        if (i86Var9.C() != 1) {
                                            throw m86.b("Entry count in sgpd != 1 (unsupported).");
                                        }
                                        i86Var9.O(1);
                                        int iA3 = i86Var9.A();
                                        int i44 = (iA3 & 240) >> 4;
                                        int i45 = iA3 & 15;
                                        boolean z17 = i86Var9.A() == 1;
                                        if (z17) {
                                            int iA4 = i86Var9.A();
                                            byte[] bArr7 = new byte[16];
                                            i86Var9.k(bArr7, 0, 16);
                                            if (iA4 == 0) {
                                                int iA5 = i86Var9.A();
                                                byte[] bArr8 = new byte[iA5];
                                                i86Var9.k(bArr8, 0, iA5);
                                                bArr = bArr8;
                                            } else {
                                                bArr = null;
                                            }
                                            rc9Var2.k = true;
                                            rc9Var2.m = new qc9(z17, str3, iA4, bArr7, i44, i45, bArr);
                                        }
                                        size = arrayList12.size();
                                        while (i7 < size) {
                                        }
                                    }
                                }
                            }
                        }
                    } else {
                        i3 = size4;
                        i4 = i26;
                        arrayList2 = arrayList6;
                        arrayList3 = arrayList7;
                        i5 = i14;
                    }
                    i26 = i4 + 1;
                    size4 = i3;
                    arrayList6 = arrayList2;
                    arrayList7 = arrayList3;
                    i14 = i5;
                }
                z92 z92VarH2 = h(arrayList7);
                if (z92VarH2 != null) {
                    int size6 = sparseArray.size();
                    for (int i46 = 0; i46 < size6; i46++) {
                        ay2 ay2Var3 = (ay2) sparseArray.valueAt(i46);
                        pc9 pc9Var4 = ay2Var3.d.a;
                        ox1 ox1Var6 = ay2Var3.b.a;
                        String str4 = ao9.a;
                        qc9 qc9Var2 = pc9Var4.l[ox1Var6.a];
                        z92 z92VarA = z92VarH2.a(qc9Var2 != null ? qc9Var2.b : null);
                        ix2 ix2VarA2 = ay2Var3.j.a();
                        ix2VarA2.r = z92VarA;
                        ay2Var3.a.g(new jx2(ix2VarA2));
                    }
                }
                if (this.x != -9223372036854775807L) {
                    int size7 = sparseArray.size();
                    for (int i47 = 0; i47 < size7; i47++) {
                        ay2 ay2Var4 = (ay2) sparseArray.valueAt(i47);
                        long j11 = this.x;
                        int i48 = ay2Var4.f;
                        while (true) {
                            rc9 rc9Var3 = ay2Var4.b;
                            if (i48 >= rc9Var3.e || rc9Var3.i[i48] > j11) {
                                break;
                            }
                            if (rc9Var3.j[i48]) {
                                ay2Var4.i = i48;
                            }
                            i48++;
                        }
                    }
                    this.x = -9223372036854775807L;
                }
            } else if (!arrayDeque.isEmpty()) {
                ((un5) arrayDeque.peek()).i0.add(un5Var);
            }
        }
    }

    @Override // defpackage.dn2
    public final void a() {
    }
}
