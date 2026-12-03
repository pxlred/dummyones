package defpackage;

import android.util.Pair;
import android.util.SparseArray;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import java.io.EOFException;
import java.io.InterruptedIOException;
import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class q75 implements dn2 {
    public static final byte[] k0 = {49, 10, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 32, 45, 45, 62, 32, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 10};
    public static final byte[] l0;
    public static final byte[] m0;
    public static final byte[] n0;
    public static final UUID o0;
    public static final Map p0;
    public int A;
    public long B;
    public final SparseArray C;
    public boolean D;
    public long E;
    public int F;
    public long G;
    public long H;
    public int I;
    public boolean J;
    public long K;
    public long L;
    public long M;
    public boolean N;
    public byte O;
    public long P;
    public long Q;
    public int R;
    public int S;
    public int[] T;
    public int U;
    public int V;
    public int W;
    public int X;
    public boolean Y;
    public long Z;
    public final pv1 a;
    public int a0;
    public final mo9 b;
    public int b0;
    public final SparseArray c;
    public int c0;
    public final boolean d;
    public boolean d0;
    public final boolean e;
    public boolean e0;
    public final hr8 f;
    public boolean f0;
    public final i86 g;
    public short g0;
    public final i86 h;
    public byte h0;
    public final i86 i;
    public boolean i0;
    public final i86 j;
    public fn2 j0;
    public final i86 k;
    public final i86 l;
    public final i86 m;
    public final i86 n;
    public final i86 o;
    public final i86 p;
    public ByteBuffer q;
    public long r;
    public long s;
    public long t;
    public long u;
    public long v;
    public boolean w;
    public boolean x;
    public p75 y;
    public boolean z;

    static {
        String str = ao9.a;
        l0 = "Format: Start, End, ReadOrder, Layer, Style, Name, MarginL, MarginR, MarginV, Effect, Text".getBytes(StandardCharsets.UTF_8);
        m0 = new byte[]{68, 105, 97, 108, 111, 103, 117, 101, 58, 32, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, 44};
        n0 = new byte[]{87, 69, 66, 86, 84, 84, 10, 10, 48, 48, 58, 48, 48, 58, 48, 48, 46, 48, 48, 48, 32, 45, 45, 62, 32, 48, 48, 58, 48, 48, 58, 48, 48, 46, 48, 48, 48, 10};
        o0 = new UUID(72057594037932032L, -9223371306706625679L);
        HashMap map = new HashMap();
        fo0.u(0, map, "htc_video_rotA-000", 90, "htc_video_rotA-090");
        fo0.u(180, map, "htc_video_rotA-180", 270, "htc_video_rotA-270");
        p0 = Collections.unmodifiableMap(map);
    }

    public q75(hr8 hr8Var, int i) {
        pv1 pv1Var = new pv1();
        this.s = -1L;
        this.t = -9223372036854775807L;
        this.u = -9223372036854775807L;
        this.v = -9223372036854775807L;
        this.E = -9223372036854775807L;
        this.F = -1;
        this.G = -1L;
        this.H = -1L;
        this.I = -1;
        this.K = -1L;
        this.L = -1L;
        this.M = -9223372036854775807L;
        this.a = pv1Var;
        pv1Var.d = new cj4(this);
        this.f = hr8Var;
        this.C = new SparseArray();
        this.d = (i & 1) == 0;
        this.e = (i & 2) == 0;
        this.b = new mo9();
        this.c = new SparseArray();
        this.i = new i86(4);
        this.j = new i86(ByteBuffer.allocate(4).putInt(-1).array());
        this.k = new i86(4);
        this.g = new i86(oz.u);
        this.h = new i86(4);
        this.l = new i86();
        this.m = new i86();
        this.n = new i86(8);
        this.o = new i86();
        this.p = new i86();
        this.T = new int[1];
        this.x = true;
    }

    public static byte[] j(long j, long j2, String str) {
        w02.A(j != -9223372036854775807L);
        int i = (int) (j / 3600000000L);
        long j3 = j - (i * 3600000000L);
        int i2 = (int) (j3 / 60000000);
        long j4 = j3 - (i2 * 60000000);
        int i3 = (int) (j4 / 1000000);
        String str2 = String.format(Locale.US, str, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf((int) ((j4 - (i3 * 1000000)) / j2)));
        String str3 = ao9.a;
        return str2.getBytes(StandardCharsets.UTF_8);
    }

    @Override // defpackage.dn2
    public final boolean b(en2 en2Var) throws EOFException, InterruptedIOException {
        jd1 jd1Var = new jd1((byte) 11);
        i86 i86Var = (i86) jd1Var.Z;
        aw1 aw1Var = (aw1) en2Var;
        long j = aw1Var.Z;
        long j2 = 1024;
        if (j != -1 && j <= 1024) {
            j2 = j;
        }
        int i = (int) j2;
        aw1Var.l(i86Var.a, 0, 4, false);
        long jC = i86Var.C();
        jd1Var.Y = 4;
        while (true) {
            if (jC != 440786851) {
                int i2 = jd1Var.Y + 1;
                jd1Var.Y = i2;
                if (i2 == i) {
                    break;
                }
                aw1Var.l(i86Var.a, 0, 1, false);
                jC = ((jC << 8) & (-256)) | (i86Var.a[0] & 255);
            } else {
                long jS = jd1Var.s(aw1Var);
                long j3 = jd1Var.Y;
                if (jS != Long.MIN_VALUE && (j == -1 || j3 + jS < j)) {
                    while (true) {
                        long j4 = jd1Var.Y;
                        long j5 = j3 + jS;
                        if (j4 < j5) {
                            if (jd1Var.s(aw1Var) == Long.MIN_VALUE) {
                                break;
                            }
                            long jS2 = jd1Var.s(aw1Var);
                            if (jS2 < 0 || jS2 > 2147483647L) {
                                break;
                            }
                            if (jS2 != 0) {
                                int i3 = (int) jS2;
                                aw1Var.a(i3, false);
                                jd1Var.Y += i3;
                            }
                        } else if (j4 == j5) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:756:0x0d2e, code lost:
    
        r5 = true;
        r1 = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:868:0x0f56, code lost:
    
        if (r5 == false) goto L879;
     */
    /* JADX WARN: Code restructure failed: missing block: B:869:0x0f58, code lost:
    
        r2 = r1.getPosition();
        r0 = r43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:870:0x0f60, code lost:
    
        if (r0.J == false) goto L873;
     */
    /* JADX WARN: Code restructure failed: missing block: B:871:0x0f62, code lost:
    
        r0.L = r2;
        r45.a = r0.K;
        r0.J = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:872:0x0f6e, code lost:
    
        return 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:873:0x0f6f, code lost:
    
        r35 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:874:0x0f75, code lost:
    
        if (r0.z == false) goto L929;
     */
    /* JADX WARN: Code restructure failed: missing block: B:875:0x0f77, code lost:
    
        r6 = r0.L;
     */
    /* JADX WARN: Code restructure failed: missing block: B:876:0x0f7b, code lost:
    
        if (r6 == (-1)) goto L930;
     */
    /* JADX WARN: Code restructure failed: missing block: B:877:0x0f7d, code lost:
    
        r45.a = r6;
        r0.L = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:878:0x0f83, code lost:
    
        return 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:879:0x0f84, code lost:
    
        r35 = true;
        r0 = r43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:880:0x0f8a, code lost:
    
        r4 = r35;
        r3 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:929:0x0f8a, code lost:
    
        continue;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:184:0x035e  */
    /* JADX WARN: Removed duplicated region for block: B:325:0x0523  */
    /* JADX WARN: Removed duplicated region for block: B:622:0x0a57  */
    /* JADX WARN: Removed duplicated region for block: B:627:0x0a6e  */
    /* JADX WARN: Removed duplicated region for block: B:628:0x0a71  */
    /* JADX WARN: Removed duplicated region for block: B:631:0x0a84  */
    /* JADX WARN: Removed duplicated region for block: B:632:0x0a90  */
    /* JADX WARN: Removed duplicated region for block: B:722:0x0c4f  */
    /* JADX WARN: Removed duplicated region for block: B:727:0x0c63  */
    /* JADX WARN: Removed duplicated region for block: B:728:0x0c66  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x019d  */
    /* JADX WARN: Type inference failed for: r15v2 */
    /* JADX WARN: Type inference failed for: r15v3, types: [byte] */
    /* JADX WARN: Type inference failed for: r15v4 */
    /* JADX WARN: Type inference failed for: r2v44 */
    /* JADX WARN: Type inference failed for: r2v45, types: [java.lang.RuntimeException] */
    /* JADX WARN: Type inference failed for: r2v46 */
    /* JADX WARN: Type inference failed for: r4v113 */
    /* JADX WARN: Type inference failed for: r4v23 */
    /* JADX WARN: Type inference failed for: r4v3, types: [boolean] */
    /* JADX WARN: Type inference failed for: r4v4, types: [boolean] */
    /* JADX WARN: Type inference failed for: r6v100 */
    /* JADX WARN: Type inference failed for: r6v101, types: [int] */
    /* JADX WARN: Type inference failed for: r6v103 */
    /* JADX WARN: Type inference failed for: r6v104, types: [int] */
    /* JADX WARN: Type inference failed for: r6v117 */
    /* JADX WARN: Type inference failed for: r6v118, types: [int] */
    /* JADX WARN: Type inference failed for: r6v123 */
    /* JADX WARN: Type inference failed for: r6v124 */
    /* JADX WARN: Type inference failed for: r6v125 */
    /* JADX WARN: Type inference failed for: r8v0, types: [mo9] */
    /* JADX WARN: Type inference failed for: r8v5, types: [android.util.SparseArray] */
    /* JADX WARN: Type inference failed for: r9v2, types: [android.util.SparseArray] */
    @Override // defpackage.dn2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int c(en2 en2Var, nk nkVar) throws m86 {
        boolean z;
        int i;
        boolean z2;
        ?? r15;
        String str;
        int i2;
        int iA;
        en2 en2Var2;
        char c;
        List listSingletonList;
        int iX;
        ?? r2;
        int i3;
        ArrayList arrayList;
        RuntimeException runtimeException;
        Pair pair;
        String str2;
        String str3;
        List list;
        List listN;
        String str4;
        List list2;
        List list3;
        ix2 ix2Var;
        boolean zG;
        int i4;
        v81 v81Var;
        byte[] bArr;
        int i5;
        String str5;
        ln0 ln0VarB;
        List list4;
        int i6;
        List list5;
        int i7;
        long j;
        int i8;
        long j2;
        long j3;
        li5 li5VarA;
        q75 q75Var = this;
        boolean z3 = false;
        q75Var.N = false;
        boolean z4 = true;
        boolean z5 = true;
        while (z5 && !q75Var.N) {
            pv1 pv1Var = q75Var.a;
            ?? r8 = pv1Var.c;
            ArrayDeque arrayDeque = pv1Var.b;
            pv1Var.d.getClass();
            ?? r4 = z4;
            while (true) {
                ov1 ov1Var = (ov1) arrayDeque.peek();
                if (ov1Var == null || en2Var.getPosition() < ov1Var.b) {
                    ?? r42 = z3;
                    byte b = pv1Var.e;
                    en2 en2Var3 = en2Var;
                    if (b == 0) {
                        int i9 = 4;
                        long jE = r8.e(en2Var3, true, r42, 4);
                        if (jE == -2) {
                            byte[] bArr2 = pv1Var.a;
                            en2Var3.v();
                            int i10 = r42;
                            while (true) {
                                en2Var3.z(bArr2, i10, i9);
                                byte b2 = bArr2[i10];
                                int i11 = 0;
                                while (true) {
                                    if (i11 >= 8) {
                                        i2 = -1;
                                    } else if ((mo9.d[i11] & b2) != 0) {
                                        i2 = i11 + 1;
                                    } else {
                                        i11++;
                                    }
                                }
                                if (i2 != -1 && i2 <= 4) {
                                    iA = (int) mo9.a(i2, false, bArr2);
                                    Object obj = pv1Var.d.X;
                                    if (iA == 357149030 || iA == 524531317 || iA == 475249515 || iA == 374648427) {
                                    }
                                }
                                en2Var3.w(1);
                                i9 = 4;
                                i10 = 0;
                            }
                            en2Var3.w(i2);
                            jE = iA;
                        }
                        z = true;
                        if (jE == -1) {
                            z2 = false;
                            z5 = false;
                            en2 en2Var4 = en2Var3;
                        } else {
                            pv1Var.f = (int) jE;
                            pv1Var.e = (byte) 1;
                            b = 1;
                        }
                    } else {
                        z = true;
                    }
                    if (b == z) {
                        pv1Var.g = r8.e(en2Var3, false, z, 8);
                        pv1Var.e = (byte) 2;
                    }
                    cj4 cj4Var = pv1Var.d;
                    int i12 = pv1Var.f;
                    Object obj2 = cj4Var.X;
                    switch (i12) {
                        case 131:
                        case 136:
                        case 155:
                        case 159:
                        case 176:
                        case 179:
                        case 186:
                        case 215:
                        case 231:
                        case 238:
                        case 240:
                        case 241:
                        case 247:
                        case 251:
                        case 16871:
                        case 16980:
                        case 17029:
                        case 17143:
                        case 18401:
                        case 18408:
                        case 20529:
                        case 20530:
                        case 21420:
                        case 21432:
                        case 21680:
                        case 21682:
                        case 21690:
                        case 21930:
                        case 21938:
                        case 21945:
                        case 21946:
                        case 21947:
                        case 21948:
                        case 21949:
                        case 21998:
                        case 22186:
                        case 22203:
                        case 25188:
                        case 30114:
                        case 30321:
                        case 2352003:
                        case 2807729:
                            i = 2;
                            break;
                        case 134:
                        case 17026:
                        case 21358:
                        case 2274716:
                            i = 3;
                            break;
                        case 160:
                        case 166:
                        case 174:
                        case 183:
                        case 187:
                        case 224:
                        case 225:
                        case 16868:
                        case 18407:
                        case 19899:
                        case 20532:
                        case 20533:
                        case 21936:
                        case 21968:
                        case 25152:
                        case 28032:
                        case 30113:
                        case 30320:
                        case 290298740:
                        case 357149030:
                        case 374648427:
                        case 408125543:
                        case 440786851:
                        case 475249515:
                        case 524531317:
                            i = 1;
                            break;
                        case 161:
                        case 163:
                        case 165:
                        case 16877:
                        case 16981:
                        case 18402:
                        case 21419:
                        case 25506:
                        case 30322:
                            i = 4;
                            break;
                        case 181:
                        case 17545:
                        case 21969:
                        case 21970:
                        case 21971:
                        case 21972:
                        case 21973:
                        case 21974:
                        case 21975:
                        case 21976:
                        case 21977:
                        case 21978:
                        case 30323:
                        case 30324:
                        case 30325:
                            i = 5;
                            break;
                        default:
                            i = 0;
                            break;
                    }
                    if (i == 0) {
                        en2Var3.w((int) pv1Var.g);
                        pv1Var.e = (byte) 0;
                        z3 = false;
                        r4 = 1;
                    } else if (i == 1) {
                        long position = en2Var3.getPosition();
                        arrayDeque.push(new ov1(pv1Var.f, pv1Var.g + position));
                        pv1Var.d.P(position, pv1Var.g, pv1Var.f);
                        z2 = false;
                        pv1Var.e = (byte) 0;
                        en2Var2 = en2Var3;
                    } else if (i == 2) {
                        long j4 = pv1Var.g;
                        if (j4 > 8) {
                            throw m86.a(null, "Invalid integer size: " + pv1Var.g);
                        }
                        cj4Var.A(i12, pv1Var.a(en2Var3, (int) j4));
                        z2 = false;
                        pv1Var.e = (byte) 0;
                        en2Var2 = en2Var3;
                    } else if (i == 3) {
                        long j5 = pv1Var.g;
                        if (j5 > 2147483647L) {
                            throw m86.a(null, "String element size: " + pv1Var.g);
                        }
                        int i13 = (int) j5;
                        if (i13 == 0) {
                            str = "";
                            r15 = 0;
                        } else {
                            byte[] bArr3 = new byte[i13];
                            en2Var3.readFully(bArr3, 0, i13);
                            while (i13 > 0 && bArr3[i13 - 1] == 0) {
                                i13--;
                            }
                            r15 = 0;
                            str = new String(bArr3, 0, i13);
                        }
                        cj4Var.Q(i12, str);
                        pv1Var.e = r15;
                        z2 = r15;
                        en2Var2 = en2Var3;
                    } else if (i == 4) {
                        cj4Var.v(i12, (int) pv1Var.g, en2Var3);
                        z2 = false;
                        pv1Var.e = (byte) 0;
                        en2Var2 = en2Var3;
                    } else {
                        if (i != 5) {
                            throw m86.a(null, "Invalid element type " + i);
                        }
                        long j6 = pv1Var.g;
                        if (j6 != 4 && j6 != 8) {
                            throw m86.a(null, "Invalid float size: " + pv1Var.g);
                        }
                        int i14 = (int) j6;
                        double dIntBitsToFloat = i14 == 4 ? Float.intBitsToFloat((int) r4) : Double.longBitsToDouble(pv1Var.a(en2Var3, i14));
                        q75 q75Var2 = (q75) cj4Var.X;
                        if (i12 == 181) {
                            q75Var2.h(i12);
                            q75Var2.y.S = (int) dIntBitsToFloat;
                        } else if (i12 != 17545) {
                            switch (i12) {
                                case 21969:
                                    q75Var2.h(i12);
                                    q75Var2.y.F = (float) dIntBitsToFloat;
                                    break;
                                case 21970:
                                    q75Var2.h(i12);
                                    q75Var2.y.G = (float) dIntBitsToFloat;
                                    break;
                                case 21971:
                                    q75Var2.h(i12);
                                    q75Var2.y.H = (float) dIntBitsToFloat;
                                    break;
                                case 21972:
                                    q75Var2.h(i12);
                                    q75Var2.y.I = (float) dIntBitsToFloat;
                                    break;
                                case 21973:
                                    q75Var2.h(i12);
                                    q75Var2.y.J = (float) dIntBitsToFloat;
                                    break;
                                case 21974:
                                    q75Var2.h(i12);
                                    q75Var2.y.K = (float) dIntBitsToFloat;
                                    break;
                                case 21975:
                                    q75Var2.h(i12);
                                    q75Var2.y.L = (float) dIntBitsToFloat;
                                    break;
                                case 21976:
                                    q75Var2.h(i12);
                                    q75Var2.y.M = (float) dIntBitsToFloat;
                                    break;
                                case 21977:
                                    q75Var2.h(i12);
                                    q75Var2.y.N = (float) dIntBitsToFloat;
                                    break;
                                case 21978:
                                    q75Var2.h(i12);
                                    q75Var2.y.O = (float) dIntBitsToFloat;
                                    break;
                                default:
                                    switch (i12) {
                                        case 30323:
                                            q75Var2.h(i12);
                                            q75Var2.y.u = (float) dIntBitsToFloat;
                                            break;
                                        case 30324:
                                            q75Var2.h(i12);
                                            q75Var2.y.v = (float) dIntBitsToFloat;
                                            break;
                                        case 30325:
                                            q75Var2.h(i12);
                                            q75Var2.y.w = (float) dIntBitsToFloat;
                                            break;
                                    }
                            }
                        } else {
                            q75Var2.u = (long) dIntBitsToFloat;
                        }
                        z2 = false;
                        pv1Var.e = (byte) 0;
                        en2Var2 = en2Var3;
                    }
                } else {
                    cj4 cj4Var2 = pv1Var.d;
                    int i15 = ((ov1) arrayDeque.pop()).a;
                    q75 q75Var3 = (q75) cj4Var2.X;
                    ?? r82 = q75Var3.C;
                    ?? r9 = q75Var3.c;
                    q75Var3.j0.getClass();
                    if (i15 != 160) {
                        if (i15 == 174) {
                            p75 p75Var = q75Var3.y;
                            p75Var.getClass();
                            String str6 = p75Var.c;
                            if (str6 == null) {
                                throw m86.a(null, "CodecId is missing in TrackEntry element");
                            }
                            switch (str6) {
                                case "V_MPEG4/ISO/AP":
                                case "V_MPEG4/ISO/SP":
                                case "A_MS/ACM":
                                case "A_TRUEHD":
                                case "A_VORBIS":
                                case "A_MPEG/L2":
                                case "A_MPEG/L3":
                                case "V_MS/VFW/FOURCC":
                                case "S_DVBSUB":
                                case "V_MPEG4/ISO/ASP":
                                case "V_MPEG4/ISO/AVC":
                                case "S_VOBSUB":
                                case "A_DTS/LOSSLESS":
                                case "A_AAC":
                                case "A_AC3":
                                case "A_DTS":
                                case "V_AV1":
                                case "V_VP8":
                                case "V_VP9":
                                case "S_HDMV/PGS":
                                case "V_THEORA":
                                case "A_DTS/EXPRESS":
                                case "A_PCM/FLOAT/IEEE":
                                case "A_PCM/INT/BIG":
                                case "A_PCM/INT/LIT":
                                case "S_TEXT/ASS":
                                case "S_TEXT/SSA":
                                case "V_MPEGH/ISO/HEVC":
                                case "S_TEXT/WEBVTT":
                                case "S_TEXT/UTF8":
                                case "V_MPEG2":
                                case "A_EAC3":
                                case "A_FLAC":
                                case "A_OPUS":
                                    int i16 = p75Var.d;
                                    switch (str6.hashCode()) {
                                        case -2095576542:
                                            if (str6.equals("V_MPEG4/ISO/AP")) {
                                                c = 0;
                                                break;
                                            } else {
                                                c = 65535;
                                                break;
                                            }
                                        case -2095575984:
                                            if (str6.equals("V_MPEG4/ISO/SP")) {
                                                c = 1;
                                                break;
                                            }
                                            break;
                                        case -1985379776:
                                            if (str6.equals("A_MS/ACM")) {
                                                c = 2;
                                                break;
                                            }
                                            break;
                                        case -1784763192:
                                            if (str6.equals("A_TRUEHD")) {
                                                c = 3;
                                                break;
                                            }
                                            break;
                                        case -1730367663:
                                            if (str6.equals("A_VORBIS")) {
                                                c = 4;
                                                break;
                                            }
                                            break;
                                        case -1482641358:
                                            if (str6.equals("A_MPEG/L2")) {
                                                c = 5;
                                                break;
                                            }
                                            break;
                                        case -1482641357:
                                            if (str6.equals("A_MPEG/L3")) {
                                                c = 6;
                                                break;
                                            }
                                            break;
                                        case -1373388978:
                                            if (str6.equals("V_MS/VFW/FOURCC")) {
                                                c = 7;
                                                break;
                                            }
                                            break;
                                        case -933872740:
                                            if (str6.equals("S_DVBSUB")) {
                                                c = '\b';
                                                break;
                                            }
                                            break;
                                        case -538363189:
                                            if (str6.equals("V_MPEG4/ISO/ASP")) {
                                                c = '\t';
                                                break;
                                            }
                                            break;
                                        case -538363109:
                                            if (str6.equals("V_MPEG4/ISO/AVC")) {
                                                c = '\n';
                                                break;
                                            }
                                            break;
                                        case -425012669:
                                            if (str6.equals("S_VOBSUB")) {
                                                c = 11;
                                                break;
                                            }
                                            break;
                                        case -356037306:
                                            if (str6.equals("A_DTS/LOSSLESS")) {
                                                c = '\f';
                                                break;
                                            }
                                            break;
                                        case 62923557:
                                            if (str6.equals("A_AAC")) {
                                                c = '\r';
                                                break;
                                            }
                                            break;
                                        case 62923603:
                                            if (str6.equals("A_AC3")) {
                                                c = 14;
                                                break;
                                            }
                                            break;
                                        case 62927045:
                                            if (str6.equals("A_DTS")) {
                                                c = 15;
                                                break;
                                            }
                                            break;
                                        case 82318131:
                                            if (str6.equals("V_AV1")) {
                                                c = 16;
                                                break;
                                            }
                                            break;
                                        case 82338133:
                                            if (str6.equals("V_VP8")) {
                                                c = 17;
                                                break;
                                            }
                                            break;
                                        case 82338134:
                                            if (str6.equals("V_VP9")) {
                                                c = 18;
                                                break;
                                            }
                                            break;
                                        case 99146302:
                                            if (str6.equals("S_HDMV/PGS")) {
                                                c = 19;
                                                break;
                                            }
                                            break;
                                        case 444813526:
                                            if (str6.equals("V_THEORA")) {
                                                c = 20;
                                                break;
                                            }
                                            break;
                                        case 542569478:
                                            if (str6.equals("A_DTS/EXPRESS")) {
                                                c = 21;
                                                break;
                                            }
                                            break;
                                        case 635596514:
                                            if (str6.equals("A_PCM/FLOAT/IEEE")) {
                                                c = 22;
                                                break;
                                            }
                                            break;
                                        case 725948237:
                                            if (str6.equals("A_PCM/INT/BIG")) {
                                                c = 23;
                                                break;
                                            }
                                            break;
                                        case 725957860:
                                            if (str6.equals("A_PCM/INT/LIT")) {
                                                c = 24;
                                                break;
                                            }
                                            break;
                                        case 738597099:
                                            if (str6.equals("S_TEXT/ASS")) {
                                                c = 25;
                                                break;
                                            }
                                            break;
                                        case 738614379:
                                            if (str6.equals("S_TEXT/SSA")) {
                                                c = 26;
                                                break;
                                            }
                                            break;
                                        case 855502857:
                                            if (str6.equals("V_MPEGH/ISO/HEVC")) {
                                                c = 27;
                                                break;
                                            }
                                            break;
                                        case 1045209816:
                                            if (str6.equals("S_TEXT/WEBVTT")) {
                                                c = 28;
                                                break;
                                            }
                                            break;
                                        case 1422270023:
                                            if (str6.equals("S_TEXT/UTF8")) {
                                                c = 29;
                                                break;
                                            }
                                            break;
                                        case 1809237540:
                                            if (str6.equals("V_MPEG2")) {
                                                c = 30;
                                                break;
                                            }
                                            break;
                                        case 1950749482:
                                            if (str6.equals("A_EAC3")) {
                                                c = 31;
                                                break;
                                            }
                                            break;
                                        case 1950789798:
                                            if (str6.equals("A_FLAC")) {
                                                c = ' ';
                                                break;
                                            }
                                            break;
                                        case 1951062397:
                                            if (str6.equals("A_OPUS")) {
                                                c = '!';
                                                break;
                                            }
                                            break;
                                    }
                                    String str7 = "video/x-unknown";
                                    switch (c) {
                                        case 0:
                                        case 1:
                                        case '\t':
                                            byte[] bArr4 = p75Var.l;
                                            listSingletonList = bArr4 == null ? null : Collections.singletonList(bArr4);
                                            str7 = "video/mp4v-es";
                                            listN = listSingletonList;
                                            iX = -1;
                                            i3 = -1;
                                            list4 = listN;
                                            str3 = null;
                                            list3 = list4;
                                            if (p75Var.P != null && (ln0VarB = ln0.b(new i86(p75Var.P))) != null) {
                                                str3 = ln0VarB.Y;
                                                str7 = "video/dolby-vision";
                                            }
                                            int i17 = (p75Var.Y ? 1 : 0) | (p75Var.X ? 2 : 0);
                                            ix2Var = new ix2();
                                            zG = tj5.g(str7);
                                            Map map = p0;
                                            if (zG) {
                                                ix2Var.F = p75Var.Q;
                                                ix2Var.G = p75Var.S;
                                                ix2Var.H = iX;
                                            } else if (tj5.j(str7)) {
                                                if (p75Var.s == 0) {
                                                    int i18 = p75Var.q;
                                                    i4 = -1;
                                                    if (i18 == -1) {
                                                        i18 = p75Var.n;
                                                    }
                                                    p75Var.q = i18;
                                                    int i19 = p75Var.r;
                                                    if (i19 == -1) {
                                                        i19 = p75Var.o;
                                                    }
                                                    p75Var.r = i19;
                                                } else {
                                                    i4 = -1;
                                                }
                                                float f = (p75Var.q == i4 || (i5 = p75Var.r) == i4) ? -1.0f : (p75Var.o * r0) / (p75Var.n * i5);
                                                if (p75Var.z) {
                                                    if (p75Var.F == -1.0f || p75Var.G == -1.0f || p75Var.H == -1.0f || p75Var.I == -1.0f || p75Var.J == -1.0f || p75Var.K == -1.0f || p75Var.L == -1.0f || p75Var.M == -1.0f || p75Var.N == -1.0f || p75Var.O == -1.0f) {
                                                        bArr = null;
                                                    } else {
                                                        byte[] bArr5 = new byte[25];
                                                        ByteBuffer byteBufferOrder = ByteBuffer.wrap(bArr5).order(ByteOrder.LITTLE_ENDIAN);
                                                        byteBufferOrder.put((byte) 0);
                                                        byteBufferOrder.putShort((short) ((p75Var.F * 50000.0f) + 0.5f));
                                                        byteBufferOrder.putShort((short) ((p75Var.G * 50000.0f) + 0.5f));
                                                        byteBufferOrder.putShort((short) ((p75Var.H * 50000.0f) + 0.5f));
                                                        byteBufferOrder.putShort((short) ((p75Var.I * 50000.0f) + 0.5f));
                                                        byteBufferOrder.putShort((short) ((p75Var.J * 50000.0f) + 0.5f));
                                                        byteBufferOrder.putShort((short) ((p75Var.K * 50000.0f) + 0.5f));
                                                        byteBufferOrder.putShort((short) ((p75Var.L * 50000.0f) + 0.5f));
                                                        byteBufferOrder.putShort((short) ((p75Var.M * 50000.0f) + 0.5f));
                                                        byteBufferOrder.putShort((short) (p75Var.N + 0.5f));
                                                        byteBufferOrder.putShort((short) (p75Var.O + 0.5f));
                                                        byteBufferOrder.putShort((short) p75Var.D);
                                                        byteBufferOrder.putShort((short) p75Var.E);
                                                        bArr = bArr5;
                                                    }
                                                    int i20 = p75Var.A;
                                                    int i21 = p75Var.C;
                                                    int i22 = p75Var.B;
                                                    int i23 = p75Var.p;
                                                    v81Var = new v81(i20, i21, i22, bArr, i23, i23);
                                                } else {
                                                    v81Var = null;
                                                }
                                                String str8 = p75Var.b;
                                                int iIntValue = (str8 == null || !map.containsKey(str8)) ? -1 : ((Integer) map.get(p75Var.b)).intValue();
                                                if (p75Var.t == 0 && Float.compare(p75Var.u, 0.0f) == 0 && Float.compare(p75Var.v, 0.0f) == 0) {
                                                    if (Float.compare(p75Var.w, 0.0f) == 0) {
                                                        iIntValue = 0;
                                                    } else if (Float.compare(p75Var.w, 90.0f) == 0) {
                                                        iIntValue = 90;
                                                    } else if (Float.compare(p75Var.w, -180.0f) == 0 || Float.compare(p75Var.w, 180.0f) == 0) {
                                                        iIntValue = 180;
                                                    } else if (Float.compare(p75Var.w, -90.0f) == 0) {
                                                        iIntValue = 270;
                                                    }
                                                }
                                                ix2Var.u = p75Var.n;
                                                ix2Var.v = p75Var.o;
                                                ix2Var.A = f;
                                                ix2Var.z = iIntValue;
                                                ix2Var.B = p75Var.x;
                                                ix2Var.C = p75Var.y;
                                                ix2Var.D = v81Var;
                                            } else if (!"application/x-subrip".equals(str7) && !"text/x-ssa".equals(str7) && !"text/vtt".equals(str7) && !"application/vobsub".equals(str7) && !"application/pgs".equals(str7) && !"application/dvbsubs".equals(str7)) {
                                                throw m86.a(null, "Unexpected MIME type.");
                                            }
                                            str5 = p75Var.b;
                                            if (str5 != null && !map.containsKey(str5)) {
                                                ix2Var.b = p75Var.b;
                                            }
                                            ix2Var.a = Integer.toString(i16);
                                            ix2Var.m = tj5.k(p75Var.a ? "video/webm" : "video/x-matroska");
                                            ix2Var.n = tj5.k(str7);
                                            ix2Var.o = i3;
                                            ix2Var.d = p75Var.Z;
                                            ix2Var.e = i17;
                                            ix2Var.q = list3;
                                            ix2Var.j = str3;
                                            ix2Var.r = p75Var.m;
                                            p75Var.b0 = new jx2(ix2Var);
                                            p75Var.a0 = q75Var3.j0.E(p75Var.d, p75Var.e);
                                            r9.put(p75Var.d, p75Var);
                                            break;
                                        case 2:
                                            i86 i86Var = new i86(p75Var.a(p75Var.c));
                                            try {
                                                int iT = i86Var.t();
                                                if (iT != 1) {
                                                    if (iT == 65534) {
                                                        i86Var.N(24);
                                                        long jU = i86Var.u();
                                                        UUID uuid = o0;
                                                        if (jU != uuid.getMostSignificantBits() || i86Var.u() != uuid.getLeastSignificantBits()) {
                                                        }
                                                        str7 = "audio/x-unknown";
                                                        iX = -1;
                                                        i3 = -1;
                                                        str3 = null;
                                                        list3 = null;
                                                        if (p75Var.P != null) {
                                                            str3 = ln0VarB.Y;
                                                            str7 = "video/dolby-vision";
                                                            break;
                                                        }
                                                        int i172 = (p75Var.Y ? 1 : 0) | (p75Var.X ? 2 : 0);
                                                        ix2Var = new ix2();
                                                        zG = tj5.g(str7);
                                                        Map map2 = p0;
                                                        if (zG) {
                                                        }
                                                        str5 = p75Var.b;
                                                        if (str5 != null) {
                                                            ix2Var.b = p75Var.b;
                                                            break;
                                                        }
                                                        ix2Var.a = Integer.toString(i16);
                                                        ix2Var.m = tj5.k(p75Var.a ? "video/webm" : "video/x-matroska");
                                                        ix2Var.n = tj5.k(str7);
                                                        ix2Var.o = i3;
                                                        ix2Var.d = p75Var.Z;
                                                        ix2Var.e = i172;
                                                        ix2Var.q = list3;
                                                        ix2Var.j = str3;
                                                        ix2Var.r = p75Var.m;
                                                        p75Var.b0 = new jx2(ix2Var);
                                                        p75Var.a0 = q75Var3.j0.E(p75Var.d, p75Var.e);
                                                        r9.put(p75Var.d, p75Var);
                                                    }
                                                    r55.p0("MatroskaExtractor", "Non-PCM MS/ACM is unsupported. Setting mimeType to audio/x-unknown");
                                                    str7 = "audio/x-unknown";
                                                    iX = -1;
                                                    i3 = -1;
                                                    str3 = null;
                                                    list3 = null;
                                                    if (p75Var.P != null) {
                                                    }
                                                    int i1722 = (p75Var.Y ? 1 : 0) | (p75Var.X ? 2 : 0);
                                                    ix2Var = new ix2();
                                                    zG = tj5.g(str7);
                                                    Map map22 = p0;
                                                    if (zG) {
                                                    }
                                                    str5 = p75Var.b;
                                                    if (str5 != null) {
                                                    }
                                                    ix2Var.a = Integer.toString(i16);
                                                    ix2Var.m = tj5.k(p75Var.a ? "video/webm" : "video/x-matroska");
                                                    ix2Var.n = tj5.k(str7);
                                                    ix2Var.o = i3;
                                                    ix2Var.d = p75Var.Z;
                                                    ix2Var.e = i1722;
                                                    ix2Var.q = list3;
                                                    ix2Var.j = str3;
                                                    ix2Var.r = p75Var.m;
                                                    p75Var.b0 = new jx2(ix2Var);
                                                    p75Var.a0 = q75Var3.j0.E(p75Var.d, p75Var.e);
                                                    r9.put(p75Var.d, p75Var);
                                                }
                                                int i24 = p75Var.R;
                                                String str9 = ao9.a;
                                                iX = ao9.x(i24, ByteOrder.LITTLE_ENDIAN);
                                                if (iX == 0) {
                                                    r55.p0("MatroskaExtractor", "Unsupported PCM bit depth: " + p75Var.R + ". Setting mimeType to audio/x-unknown");
                                                    str7 = "audio/x-unknown";
                                                    iX = -1;
                                                    i3 = -1;
                                                    str3 = null;
                                                    list3 = null;
                                                    if (p75Var.P != null) {
                                                    }
                                                    int i17222 = (p75Var.Y ? 1 : 0) | (p75Var.X ? 2 : 0);
                                                    ix2Var = new ix2();
                                                    zG = tj5.g(str7);
                                                    Map map222 = p0;
                                                    if (zG) {
                                                    }
                                                    str5 = p75Var.b;
                                                    if (str5 != null) {
                                                    }
                                                    ix2Var.a = Integer.toString(i16);
                                                    ix2Var.m = tj5.k(p75Var.a ? "video/webm" : "video/x-matroska");
                                                    ix2Var.n = tj5.k(str7);
                                                    ix2Var.o = i3;
                                                    ix2Var.d = p75Var.Z;
                                                    ix2Var.e = i17222;
                                                    ix2Var.q = list3;
                                                    ix2Var.j = str3;
                                                    ix2Var.r = p75Var.m;
                                                    p75Var.b0 = new jx2(ix2Var);
                                                    p75Var.a0 = q75Var3.j0.E(p75Var.d, p75Var.e);
                                                    r9.put(p75Var.d, p75Var);
                                                }
                                                str7 = "audio/raw";
                                                i3 = -1;
                                                str3 = null;
                                                list3 = null;
                                                if (p75Var.P != null) {
                                                }
                                                int i172222 = (p75Var.Y ? 1 : 0) | (p75Var.X ? 2 : 0);
                                                ix2Var = new ix2();
                                                zG = tj5.g(str7);
                                                Map map2222 = p0;
                                                if (zG) {
                                                }
                                                str5 = p75Var.b;
                                                if (str5 != null) {
                                                }
                                                ix2Var.a = Integer.toString(i16);
                                                ix2Var.m = tj5.k(p75Var.a ? "video/webm" : "video/x-matroska");
                                                ix2Var.n = tj5.k(str7);
                                                ix2Var.o = i3;
                                                ix2Var.d = p75Var.Z;
                                                ix2Var.e = i172222;
                                                ix2Var.q = list3;
                                                ix2Var.j = str3;
                                                ix2Var.r = p75Var.m;
                                                p75Var.b0 = new jx2(ix2Var);
                                                p75Var.a0 = q75Var3.j0.E(p75Var.d, p75Var.e);
                                                r9.put(p75Var.d, p75Var);
                                            } catch (ArrayIndexOutOfBoundsException unused) {
                                                throw m86.a(null, "Error parsing MS/ACM codec private");
                                            }
                                            break;
                                        case 3:
                                            p75Var.V = new ig9();
                                            str7 = "audio/true-hd";
                                            iX = -1;
                                            i3 = -1;
                                            str3 = null;
                                            list3 = null;
                                            if (p75Var.P != null) {
                                            }
                                            int i1722222 = (p75Var.Y ? 1 : 0) | (p75Var.X ? 2 : 0);
                                            ix2Var = new ix2();
                                            zG = tj5.g(str7);
                                            Map map22222 = p0;
                                            if (zG) {
                                            }
                                            str5 = p75Var.b;
                                            if (str5 != null) {
                                            }
                                            ix2Var.a = Integer.toString(i16);
                                            ix2Var.m = tj5.k(p75Var.a ? "video/webm" : "video/x-matroska");
                                            ix2Var.n = tj5.k(str7);
                                            ix2Var.o = i3;
                                            ix2Var.d = p75Var.Z;
                                            ix2Var.e = i1722222;
                                            ix2Var.q = list3;
                                            ix2Var.j = str3;
                                            ix2Var.r = p75Var.m;
                                            p75Var.b0 = new jx2(ix2Var);
                                            p75Var.a0 = q75Var3.j0.E(p75Var.d, p75Var.e);
                                            r9.put(p75Var.d, p75Var);
                                            break;
                                        case 4:
                                            byte[] bArrA = p75Var.a(str6);
                                            try {
                                                r2 = bArrA[0];
                                            } catch (ArrayIndexOutOfBoundsException unused2) {
                                                r2 = 0;
                                            }
                                            try {
                                                if (r2 != 2) {
                                                    throw m86.a(null, "Error parsing vorbis codec private");
                                                }
                                                int i25 = 0;
                                                int i26 = 1;
                                                while (true) {
                                                    int i27 = bArrA[i26] & 255;
                                                    if (i27 == 255) {
                                                        i25 += 255;
                                                        i26++;
                                                    } else {
                                                        int i28 = i26 + 1;
                                                        int i29 = i25 + i27;
                                                        int i30 = 0;
                                                        while (true) {
                                                            int i31 = bArrA[i28] & 255;
                                                            if (i31 == 255) {
                                                                i30 += 255;
                                                                i28++;
                                                            } else {
                                                                int i32 = i28 + 1;
                                                                int i33 = i30 + i31;
                                                                if (bArrA[i32] != 1) {
                                                                    throw m86.a(null, "Error parsing vorbis codec private");
                                                                }
                                                                byte[] bArr6 = new byte[i29];
                                                                System.arraycopy(bArrA, i32, bArr6, 0, i29);
                                                                int i34 = i32 + i29;
                                                                if (bArrA[i34] != 3) {
                                                                    throw m86.a(null, "Error parsing vorbis codec private");
                                                                }
                                                                int i35 = i34 + i33;
                                                                if (bArrA[i35] != 5) {
                                                                    throw m86.a(null, "Error parsing vorbis codec private");
                                                                }
                                                                byte[] bArr7 = new byte[bArrA.length - i35];
                                                                System.arraycopy(bArrA, i35, bArr7, 0, bArrA.length - i35);
                                                                ArrayList arrayList2 = new ArrayList(2);
                                                                arrayList2.add(bArr6);
                                                                arrayList2.add(bArr7);
                                                                str7 = "audio/vorbis";
                                                                i3 = 8192;
                                                                arrayList = arrayList2;
                                                                iX = -1;
                                                                list4 = arrayList;
                                                                str3 = null;
                                                                list3 = list4;
                                                                if (p75Var.P != null) {
                                                                }
                                                                int i17222222 = (p75Var.Y ? 1 : 0) | (p75Var.X ? 2 : 0);
                                                                ix2Var = new ix2();
                                                                zG = tj5.g(str7);
                                                                Map map222222 = p0;
                                                                if (zG) {
                                                                }
                                                                str5 = p75Var.b;
                                                                if (str5 != null) {
                                                                }
                                                                ix2Var.a = Integer.toString(i16);
                                                                ix2Var.m = tj5.k(p75Var.a ? "video/webm" : "video/x-matroska");
                                                                ix2Var.n = tj5.k(str7);
                                                                ix2Var.o = i3;
                                                                ix2Var.d = p75Var.Z;
                                                                ix2Var.e = i17222222;
                                                                ix2Var.q = list3;
                                                                ix2Var.j = str3;
                                                                ix2Var.r = p75Var.m;
                                                                p75Var.b0 = new jx2(ix2Var);
                                                                p75Var.a0 = q75Var3.j0.E(p75Var.d, p75Var.e);
                                                                r9.put(p75Var.d, p75Var);
                                                            }
                                                        }
                                                    }
                                                }
                                            } catch (ArrayIndexOutOfBoundsException unused3) {
                                                throw m86.a(r2, "Error parsing vorbis codec private");
                                            }
                                            break;
                                        case 5:
                                            str7 = "audio/mpeg-L2";
                                            iX = -1;
                                            i3 = 4096;
                                            str3 = null;
                                            list3 = null;
                                            if (p75Var.P != null) {
                                            }
                                            int i172222222 = (p75Var.Y ? 1 : 0) | (p75Var.X ? 2 : 0);
                                            ix2Var = new ix2();
                                            zG = tj5.g(str7);
                                            Map map2222222 = p0;
                                            if (zG) {
                                            }
                                            str5 = p75Var.b;
                                            if (str5 != null) {
                                            }
                                            ix2Var.a = Integer.toString(i16);
                                            ix2Var.m = tj5.k(p75Var.a ? "video/webm" : "video/x-matroska");
                                            ix2Var.n = tj5.k(str7);
                                            ix2Var.o = i3;
                                            ix2Var.d = p75Var.Z;
                                            ix2Var.e = i172222222;
                                            ix2Var.q = list3;
                                            ix2Var.j = str3;
                                            ix2Var.r = p75Var.m;
                                            p75Var.b0 = new jx2(ix2Var);
                                            p75Var.a0 = q75Var3.j0.E(p75Var.d, p75Var.e);
                                            r9.put(p75Var.d, p75Var);
                                            break;
                                        case 6:
                                            str7 = "audio/mpeg";
                                            iX = -1;
                                            i3 = 4096;
                                            str3 = null;
                                            list3 = null;
                                            if (p75Var.P != null) {
                                            }
                                            int i1722222222 = (p75Var.Y ? 1 : 0) | (p75Var.X ? 2 : 0);
                                            ix2Var = new ix2();
                                            zG = tj5.g(str7);
                                            Map map22222222 = p0;
                                            if (zG) {
                                            }
                                            str5 = p75Var.b;
                                            if (str5 != null) {
                                            }
                                            ix2Var.a = Integer.toString(i16);
                                            ix2Var.m = tj5.k(p75Var.a ? "video/webm" : "video/x-matroska");
                                            ix2Var.n = tj5.k(str7);
                                            ix2Var.o = i3;
                                            ix2Var.d = p75Var.Z;
                                            ix2Var.e = i1722222222;
                                            ix2Var.q = list3;
                                            ix2Var.j = str3;
                                            ix2Var.r = p75Var.m;
                                            p75Var.b0 = new jx2(ix2Var);
                                            p75Var.a0 = q75Var3.j0.E(p75Var.d, p75Var.e);
                                            r9.put(p75Var.d, p75Var);
                                            break;
                                        case 7:
                                            i86 i86Var2 = new i86(p75Var.a(p75Var.c));
                                            try {
                                                i86Var2.O(16);
                                                long jR = i86Var2.r();
                                                if (jR == 1482049860) {
                                                    try {
                                                        pair = new Pair("video/divx", null);
                                                        str2 = null;
                                                    } catch (ArrayIndexOutOfBoundsException unused4) {
                                                        runtimeException = null;
                                                        throw m86.a(runtimeException, "Error parsing FourCC private data");
                                                    }
                                                } else {
                                                    if (jR == 859189832) {
                                                        pair = new Pair("video/3gpp", null);
                                                    } else {
                                                        if (jR == 826496599) {
                                                            byte[] bArr8 = i86Var2.a;
                                                            for (int i36 = i86Var2.b + 20; i36 < bArr8.length - 4; i36++) {
                                                                if (bArr8[i36] == 0 && bArr8[i36 + 1] == 0 && bArr8[i36 + 2] == 1) {
                                                                    if (bArr8[i36 + 3] == 15) {
                                                                        pair = new Pair("video/wvc1", Collections.singletonList(Arrays.copyOfRange(bArr8, i36, bArr8.length)));
                                                                    }
                                                                }
                                                            }
                                                            runtimeException = null;
                                                            try {
                                                                throw m86.a(null, "Failed to find FourCC VC1 initialization data");
                                                            } catch (ArrayIndexOutOfBoundsException unused5) {
                                                                throw m86.a(runtimeException, "Error parsing FourCC private data");
                                                            }
                                                        }
                                                        r55.p0("MatroskaExtractor", "Unknown FourCC. Setting mimeType to video/x-unknown");
                                                        str2 = null;
                                                        pair = new Pair("video/x-unknown", null);
                                                    }
                                                    str2 = null;
                                                }
                                                str7 = (String) pair.first;
                                                str3 = str2;
                                                list = (List) pair.second;
                                                iX = -1;
                                                i3 = -1;
                                                list3 = list;
                                                if (p75Var.P != null) {
                                                }
                                                int i17222222222 = (p75Var.Y ? 1 : 0) | (p75Var.X ? 2 : 0);
                                                ix2Var = new ix2();
                                                zG = tj5.g(str7);
                                                Map map222222222 = p0;
                                                if (zG) {
                                                }
                                                str5 = p75Var.b;
                                                if (str5 != null) {
                                                }
                                                ix2Var.a = Integer.toString(i16);
                                                ix2Var.m = tj5.k(p75Var.a ? "video/webm" : "video/x-matroska");
                                                ix2Var.n = tj5.k(str7);
                                                ix2Var.o = i3;
                                                ix2Var.d = p75Var.Z;
                                                ix2Var.e = i17222222222;
                                                ix2Var.q = list3;
                                                ix2Var.j = str3;
                                                ix2Var.r = p75Var.m;
                                                p75Var.b0 = new jx2(ix2Var);
                                                p75Var.a0 = q75Var3.j0.E(p75Var.d, p75Var.e);
                                                r9.put(p75Var.d, p75Var);
                                            } catch (ArrayIndexOutOfBoundsException unused6) {
                                                runtimeException = null;
                                            }
                                            break;
                                        case '\b':
                                            byte[] bArr9 = new byte[4];
                                            System.arraycopy(p75Var.a(str6), 0, bArr9, 0, 4);
                                            listN = fm3.n(bArr9);
                                            str7 = "application/dvbsubs";
                                            iX = -1;
                                            i3 = -1;
                                            list4 = listN;
                                            str3 = null;
                                            list3 = list4;
                                            if (p75Var.P != null) {
                                            }
                                            int i172222222222 = (p75Var.Y ? 1 : 0) | (p75Var.X ? 2 : 0);
                                            ix2Var = new ix2();
                                            zG = tj5.g(str7);
                                            Map map2222222222 = p0;
                                            if (zG) {
                                            }
                                            str5 = p75Var.b;
                                            if (str5 != null) {
                                            }
                                            ix2Var.a = Integer.toString(i16);
                                            ix2Var.m = tj5.k(p75Var.a ? "video/webm" : "video/x-matroska");
                                            ix2Var.n = tj5.k(str7);
                                            ix2Var.o = i3;
                                            ix2Var.d = p75Var.Z;
                                            ix2Var.e = i172222222222;
                                            ix2Var.q = list3;
                                            ix2Var.j = str3;
                                            ix2Var.r = p75Var.m;
                                            p75Var.b0 = new jx2(ix2Var);
                                            p75Var.a0 = q75Var3.j0.E(p75Var.d, p75Var.e);
                                            r9.put(p75Var.d, p75Var);
                                            break;
                                        case DictionaryEntry.BASE_FORM /* 10 */:
                                            e70 e70VarA = e70.a(new i86(p75Var.a(p75Var.c)));
                                            ArrayList arrayList3 = e70VarA.a;
                                            p75Var.c0 = e70VarA.b;
                                            str4 = e70VarA.l;
                                            str7 = "video/avc";
                                            list2 = arrayList3;
                                            str3 = str4;
                                            list = list2;
                                            iX = -1;
                                            i3 = -1;
                                            list3 = list;
                                            if (p75Var.P != null) {
                                            }
                                            int i1722222222222 = (p75Var.Y ? 1 : 0) | (p75Var.X ? 2 : 0);
                                            ix2Var = new ix2();
                                            zG = tj5.g(str7);
                                            Map map22222222222 = p0;
                                            if (zG) {
                                            }
                                            str5 = p75Var.b;
                                            if (str5 != null) {
                                            }
                                            ix2Var.a = Integer.toString(i16);
                                            ix2Var.m = tj5.k(p75Var.a ? "video/webm" : "video/x-matroska");
                                            ix2Var.n = tj5.k(str7);
                                            ix2Var.o = i3;
                                            ix2Var.d = p75Var.Z;
                                            ix2Var.e = i1722222222222;
                                            ix2Var.q = list3;
                                            ix2Var.j = str3;
                                            ix2Var.r = p75Var.m;
                                            p75Var.b0 = new jx2(ix2Var);
                                            p75Var.a0 = q75Var3.j0.E(p75Var.d, p75Var.e);
                                            r9.put(p75Var.d, p75Var);
                                            break;
                                        case DictionaryEntry.READING /* 11 */:
                                            listN = fm3.n(p75Var.a(str6));
                                            str7 = "application/vobsub";
                                            iX = -1;
                                            i3 = -1;
                                            list4 = listN;
                                            str3 = null;
                                            list3 = list4;
                                            if (p75Var.P != null) {
                                            }
                                            int i17222222222222 = (p75Var.Y ? 1 : 0) | (p75Var.X ? 2 : 0);
                                            ix2Var = new ix2();
                                            zG = tj5.g(str7);
                                            Map map222222222222 = p0;
                                            if (zG) {
                                            }
                                            str5 = p75Var.b;
                                            if (str5 != null) {
                                            }
                                            ix2Var.a = Integer.toString(i16);
                                            ix2Var.m = tj5.k(p75Var.a ? "video/webm" : "video/x-matroska");
                                            ix2Var.n = tj5.k(str7);
                                            ix2Var.o = i3;
                                            ix2Var.d = p75Var.Z;
                                            ix2Var.e = i17222222222222;
                                            ix2Var.q = list3;
                                            ix2Var.j = str3;
                                            ix2Var.r = p75Var.m;
                                            p75Var.b0 = new jx2(ix2Var);
                                            p75Var.a0 = q75Var3.j0.E(p75Var.d, p75Var.e);
                                            r9.put(p75Var.d, p75Var);
                                            break;
                                        case DictionaryEntry.PRONUNCIATION /* 12 */:
                                            str7 = "audio/vnd.dts.hd";
                                            iX = -1;
                                            i3 = -1;
                                            str3 = null;
                                            list3 = null;
                                            if (p75Var.P != null) {
                                            }
                                            int i172222222222222 = (p75Var.Y ? 1 : 0) | (p75Var.X ? 2 : 0);
                                            ix2Var = new ix2();
                                            zG = tj5.g(str7);
                                            Map map2222222222222 = p0;
                                            if (zG) {
                                            }
                                            str5 = p75Var.b;
                                            if (str5 != null) {
                                            }
                                            ix2Var.a = Integer.toString(i16);
                                            ix2Var.m = tj5.k(p75Var.a ? "video/webm" : "video/x-matroska");
                                            ix2Var.n = tj5.k(str7);
                                            ix2Var.o = i3;
                                            ix2Var.d = p75Var.Z;
                                            ix2Var.e = i172222222222222;
                                            ix2Var.q = list3;
                                            ix2Var.j = str3;
                                            ix2Var.r = p75Var.m;
                                            p75Var.b0 = new jx2(ix2Var);
                                            p75Var.a0 = q75Var3.j0.E(p75Var.d, p75Var.e);
                                            r9.put(p75Var.d, p75Var);
                                            break;
                                        case '\r':
                                            List listSingletonList2 = Collections.singletonList(p75Var.a(str6));
                                            byte[] bArr10 = p75Var.l;
                                            f fVarS = rw.S(new bv0(bArr10.length, bArr10), false);
                                            p75Var.S = fVarS.b;
                                            p75Var.Q = fVarS.c;
                                            str7 = "audio/mp4a-latm";
                                            list = listSingletonList2;
                                            str3 = fVarS.a;
                                            iX = -1;
                                            i3 = -1;
                                            list3 = list;
                                            if (p75Var.P != null) {
                                            }
                                            int i1722222222222222 = (p75Var.Y ? 1 : 0) | (p75Var.X ? 2 : 0);
                                            ix2Var = new ix2();
                                            zG = tj5.g(str7);
                                            Map map22222222222222 = p0;
                                            if (zG) {
                                            }
                                            str5 = p75Var.b;
                                            if (str5 != null) {
                                            }
                                            ix2Var.a = Integer.toString(i16);
                                            ix2Var.m = tj5.k(p75Var.a ? "video/webm" : "video/x-matroska");
                                            ix2Var.n = tj5.k(str7);
                                            ix2Var.o = i3;
                                            ix2Var.d = p75Var.Z;
                                            ix2Var.e = i1722222222222222;
                                            ix2Var.q = list3;
                                            ix2Var.j = str3;
                                            ix2Var.r = p75Var.m;
                                            p75Var.b0 = new jx2(ix2Var);
                                            p75Var.a0 = q75Var3.j0.E(p75Var.d, p75Var.e);
                                            r9.put(p75Var.d, p75Var);
                                            break;
                                        case 14:
                                            str7 = "audio/ac3";
                                            iX = -1;
                                            i3 = -1;
                                            str3 = null;
                                            list3 = null;
                                            if (p75Var.P != null) {
                                            }
                                            int i17222222222222222 = (p75Var.Y ? 1 : 0) | (p75Var.X ? 2 : 0);
                                            ix2Var = new ix2();
                                            zG = tj5.g(str7);
                                            Map map222222222222222 = p0;
                                            if (zG) {
                                            }
                                            str5 = p75Var.b;
                                            if (str5 != null) {
                                            }
                                            ix2Var.a = Integer.toString(i16);
                                            ix2Var.m = tj5.k(p75Var.a ? "video/webm" : "video/x-matroska");
                                            ix2Var.n = tj5.k(str7);
                                            ix2Var.o = i3;
                                            ix2Var.d = p75Var.Z;
                                            ix2Var.e = i17222222222222222;
                                            ix2Var.q = list3;
                                            ix2Var.j = str3;
                                            ix2Var.r = p75Var.m;
                                            p75Var.b0 = new jx2(ix2Var);
                                            p75Var.a0 = q75Var3.j0.E(p75Var.d, p75Var.e);
                                            r9.put(p75Var.d, p75Var);
                                            break;
                                        case 15:
                                        case 21:
                                            p75Var.W = true;
                                            str7 = "audio/vnd.dts";
                                            iX = -1;
                                            i3 = -1;
                                            str3 = null;
                                            list3 = null;
                                            if (p75Var.P != null) {
                                            }
                                            int i172222222222222222 = (p75Var.Y ? 1 : 0) | (p75Var.X ? 2 : 0);
                                            ix2Var = new ix2();
                                            zG = tj5.g(str7);
                                            Map map2222222222222222 = p0;
                                            if (zG) {
                                            }
                                            str5 = p75Var.b;
                                            if (str5 != null) {
                                            }
                                            ix2Var.a = Integer.toString(i16);
                                            ix2Var.m = tj5.k(p75Var.a ? "video/webm" : "video/x-matroska");
                                            ix2Var.n = tj5.k(str7);
                                            ix2Var.o = i3;
                                            ix2Var.d = p75Var.Z;
                                            ix2Var.e = i172222222222222222;
                                            ix2Var.q = list3;
                                            ix2Var.j = str3;
                                            ix2Var.r = p75Var.m;
                                            p75Var.b0 = new jx2(ix2Var);
                                            p75Var.a0 = q75Var3.j0.E(p75Var.d, p75Var.e);
                                            r9.put(p75Var.d, p75Var);
                                            break;
                                        case 16:
                                            byte[] bArr11 = p75Var.l;
                                            listSingletonList = bArr11 == null ? null : fm3.n(bArr11);
                                            str7 = "video/av01";
                                            listN = listSingletonList;
                                            iX = -1;
                                            i3 = -1;
                                            list4 = listN;
                                            str3 = null;
                                            list3 = list4;
                                            if (p75Var.P != null) {
                                            }
                                            int i1722222222222222222 = (p75Var.Y ? 1 : 0) | (p75Var.X ? 2 : 0);
                                            ix2Var = new ix2();
                                            zG = tj5.g(str7);
                                            Map map22222222222222222 = p0;
                                            if (zG) {
                                            }
                                            str5 = p75Var.b;
                                            if (str5 != null) {
                                            }
                                            ix2Var.a = Integer.toString(i16);
                                            ix2Var.m = tj5.k(p75Var.a ? "video/webm" : "video/x-matroska");
                                            ix2Var.n = tj5.k(str7);
                                            ix2Var.o = i3;
                                            ix2Var.d = p75Var.Z;
                                            ix2Var.e = i1722222222222222222;
                                            ix2Var.q = list3;
                                            ix2Var.j = str3;
                                            ix2Var.r = p75Var.m;
                                            p75Var.b0 = new jx2(ix2Var);
                                            p75Var.a0 = q75Var3.j0.E(p75Var.d, p75Var.e);
                                            r9.put(p75Var.d, p75Var);
                                            break;
                                        case 17:
                                            str7 = "video/x-vnd.on2.vp8";
                                            iX = -1;
                                            i3 = -1;
                                            str3 = null;
                                            list3 = null;
                                            if (p75Var.P != null) {
                                            }
                                            int i17222222222222222222 = (p75Var.Y ? 1 : 0) | (p75Var.X ? 2 : 0);
                                            ix2Var = new ix2();
                                            zG = tj5.g(str7);
                                            Map map222222222222222222 = p0;
                                            if (zG) {
                                            }
                                            str5 = p75Var.b;
                                            if (str5 != null) {
                                            }
                                            ix2Var.a = Integer.toString(i16);
                                            ix2Var.m = tj5.k(p75Var.a ? "video/webm" : "video/x-matroska");
                                            ix2Var.n = tj5.k(str7);
                                            ix2Var.o = i3;
                                            ix2Var.d = p75Var.Z;
                                            ix2Var.e = i17222222222222222222;
                                            ix2Var.q = list3;
                                            ix2Var.j = str3;
                                            ix2Var.r = p75Var.m;
                                            p75Var.b0 = new jx2(ix2Var);
                                            p75Var.a0 = q75Var3.j0.E(p75Var.d, p75Var.e);
                                            r9.put(p75Var.d, p75Var);
                                            break;
                                        case 18:
                                            byte[] bArr12 = p75Var.l;
                                            listSingletonList = bArr12 == null ? null : fm3.n(bArr12);
                                            str7 = "video/x-vnd.on2.vp9";
                                            listN = listSingletonList;
                                            iX = -1;
                                            i3 = -1;
                                            list4 = listN;
                                            str3 = null;
                                            list3 = list4;
                                            if (p75Var.P != null) {
                                            }
                                            int i172222222222222222222 = (p75Var.Y ? 1 : 0) | (p75Var.X ? 2 : 0);
                                            ix2Var = new ix2();
                                            zG = tj5.g(str7);
                                            Map map2222222222222222222 = p0;
                                            if (zG) {
                                            }
                                            str5 = p75Var.b;
                                            if (str5 != null) {
                                            }
                                            ix2Var.a = Integer.toString(i16);
                                            ix2Var.m = tj5.k(p75Var.a ? "video/webm" : "video/x-matroska");
                                            ix2Var.n = tj5.k(str7);
                                            ix2Var.o = i3;
                                            ix2Var.d = p75Var.Z;
                                            ix2Var.e = i172222222222222222222;
                                            ix2Var.q = list3;
                                            ix2Var.j = str3;
                                            ix2Var.r = p75Var.m;
                                            p75Var.b0 = new jx2(ix2Var);
                                            p75Var.a0 = q75Var3.j0.E(p75Var.d, p75Var.e);
                                            r9.put(p75Var.d, p75Var);
                                            break;
                                        case 19:
                                            str7 = "application/pgs";
                                            iX = -1;
                                            i3 = -1;
                                            str3 = null;
                                            list3 = null;
                                            if (p75Var.P != null) {
                                            }
                                            int i1722222222222222222222 = (p75Var.Y ? 1 : 0) | (p75Var.X ? 2 : 0);
                                            ix2Var = new ix2();
                                            zG = tj5.g(str7);
                                            Map map22222222222222222222 = p0;
                                            if (zG) {
                                            }
                                            str5 = p75Var.b;
                                            if (str5 != null) {
                                            }
                                            ix2Var.a = Integer.toString(i16);
                                            ix2Var.m = tj5.k(p75Var.a ? "video/webm" : "video/x-matroska");
                                            ix2Var.n = tj5.k(str7);
                                            ix2Var.o = i3;
                                            ix2Var.d = p75Var.Z;
                                            ix2Var.e = i1722222222222222222222;
                                            ix2Var.q = list3;
                                            ix2Var.j = str3;
                                            ix2Var.r = p75Var.m;
                                            p75Var.b0 = new jx2(ix2Var);
                                            p75Var.a0 = q75Var3.j0.E(p75Var.d, p75Var.e);
                                            r9.put(p75Var.d, p75Var);
                                            break;
                                        case 20:
                                            iX = -1;
                                            i3 = -1;
                                            str3 = null;
                                            list3 = null;
                                            if (p75Var.P != null) {
                                            }
                                            int i17222222222222222222222 = (p75Var.Y ? 1 : 0) | (p75Var.X ? 2 : 0);
                                            ix2Var = new ix2();
                                            zG = tj5.g(str7);
                                            Map map222222222222222222222 = p0;
                                            if (zG) {
                                            }
                                            str5 = p75Var.b;
                                            if (str5 != null) {
                                            }
                                            ix2Var.a = Integer.toString(i16);
                                            ix2Var.m = tj5.k(p75Var.a ? "video/webm" : "video/x-matroska");
                                            ix2Var.n = tj5.k(str7);
                                            ix2Var.o = i3;
                                            ix2Var.d = p75Var.Z;
                                            ix2Var.e = i17222222222222222222222;
                                            ix2Var.q = list3;
                                            ix2Var.j = str3;
                                            ix2Var.r = p75Var.m;
                                            p75Var.b0 = new jx2(ix2Var);
                                            p75Var.a0 = q75Var3.j0.E(p75Var.d, p75Var.e);
                                            r9.put(p75Var.d, p75Var);
                                            break;
                                        case 22:
                                            if (p75Var.R == 32) {
                                                str7 = "audio/raw";
                                                iX = 4;
                                                i3 = -1;
                                                str3 = null;
                                                list3 = null;
                                                if (p75Var.P != null) {
                                                }
                                                int i172222222222222222222222 = (p75Var.Y ? 1 : 0) | (p75Var.X ? 2 : 0);
                                                ix2Var = new ix2();
                                                zG = tj5.g(str7);
                                                Map map2222222222222222222222 = p0;
                                                if (zG) {
                                                }
                                                str5 = p75Var.b;
                                                if (str5 != null) {
                                                }
                                                ix2Var.a = Integer.toString(i16);
                                                ix2Var.m = tj5.k(p75Var.a ? "video/webm" : "video/x-matroska");
                                                ix2Var.n = tj5.k(str7);
                                                ix2Var.o = i3;
                                                ix2Var.d = p75Var.Z;
                                                ix2Var.e = i172222222222222222222222;
                                                ix2Var.q = list3;
                                                ix2Var.j = str3;
                                                ix2Var.r = p75Var.m;
                                                p75Var.b0 = new jx2(ix2Var);
                                                p75Var.a0 = q75Var3.j0.E(p75Var.d, p75Var.e);
                                                r9.put(p75Var.d, p75Var);
                                            } else {
                                                r55.p0("MatroskaExtractor", "Unsupported floating point PCM bit depth: " + p75Var.R + ". Setting mimeType to audio/x-unknown");
                                                str7 = "audio/x-unknown";
                                                iX = -1;
                                                i3 = -1;
                                                str3 = null;
                                                list3 = null;
                                                if (p75Var.P != null) {
                                                }
                                                int i1722222222222222222222222 = (p75Var.Y ? 1 : 0) | (p75Var.X ? 2 : 0);
                                                ix2Var = new ix2();
                                                zG = tj5.g(str7);
                                                Map map22222222222222222222222 = p0;
                                                if (zG) {
                                                }
                                                str5 = p75Var.b;
                                                if (str5 != null) {
                                                }
                                                ix2Var.a = Integer.toString(i16);
                                                ix2Var.m = tj5.k(p75Var.a ? "video/webm" : "video/x-matroska");
                                                ix2Var.n = tj5.k(str7);
                                                ix2Var.o = i3;
                                                ix2Var.d = p75Var.Z;
                                                ix2Var.e = i1722222222222222222222222;
                                                ix2Var.q = list3;
                                                ix2Var.j = str3;
                                                ix2Var.r = p75Var.m;
                                                p75Var.b0 = new jx2(ix2Var);
                                                p75Var.a0 = q75Var3.j0.E(p75Var.d, p75Var.e);
                                                r9.put(p75Var.d, p75Var);
                                            }
                                            break;
                                        case 23:
                                            int i37 = p75Var.R;
                                            if (i37 == 8) {
                                                str7 = "audio/raw";
                                                iX = 3;
                                                i3 = -1;
                                                str3 = null;
                                                list3 = null;
                                                if (p75Var.P != null) {
                                                }
                                                int i17222222222222222222222222 = (p75Var.Y ? 1 : 0) | (p75Var.X ? 2 : 0);
                                                ix2Var = new ix2();
                                                zG = tj5.g(str7);
                                                Map map222222222222222222222222 = p0;
                                                if (zG) {
                                                }
                                                str5 = p75Var.b;
                                                if (str5 != null) {
                                                }
                                                ix2Var.a = Integer.toString(i16);
                                                ix2Var.m = tj5.k(p75Var.a ? "video/webm" : "video/x-matroska");
                                                ix2Var.n = tj5.k(str7);
                                                ix2Var.o = i3;
                                                ix2Var.d = p75Var.Z;
                                                ix2Var.e = i17222222222222222222222222;
                                                ix2Var.q = list3;
                                                ix2Var.j = str3;
                                                ix2Var.r = p75Var.m;
                                                p75Var.b0 = new jx2(ix2Var);
                                                p75Var.a0 = q75Var3.j0.E(p75Var.d, p75Var.e);
                                                r9.put(p75Var.d, p75Var);
                                            } else {
                                                if (i37 == 16) {
                                                    iX = 268435456;
                                                } else if (i37 == 24) {
                                                    iX = 1342177280;
                                                } else if (i37 == 32) {
                                                    iX = 1610612736;
                                                } else {
                                                    r55.p0("MatroskaExtractor", "Unsupported big endian PCM bit depth: " + p75Var.R + ". Setting mimeType to audio/x-unknown");
                                                    str7 = "audio/x-unknown";
                                                    iX = -1;
                                                    i3 = -1;
                                                    str3 = null;
                                                    list3 = null;
                                                    if (p75Var.P != null) {
                                                    }
                                                    int i172222222222222222222222222 = (p75Var.Y ? 1 : 0) | (p75Var.X ? 2 : 0);
                                                    ix2Var = new ix2();
                                                    zG = tj5.g(str7);
                                                    Map map2222222222222222222222222 = p0;
                                                    if (zG) {
                                                    }
                                                    str5 = p75Var.b;
                                                    if (str5 != null) {
                                                    }
                                                    ix2Var.a = Integer.toString(i16);
                                                    ix2Var.m = tj5.k(p75Var.a ? "video/webm" : "video/x-matroska");
                                                    ix2Var.n = tj5.k(str7);
                                                    ix2Var.o = i3;
                                                    ix2Var.d = p75Var.Z;
                                                    ix2Var.e = i172222222222222222222222222;
                                                    ix2Var.q = list3;
                                                    ix2Var.j = str3;
                                                    ix2Var.r = p75Var.m;
                                                    p75Var.b0 = new jx2(ix2Var);
                                                    p75Var.a0 = q75Var3.j0.E(p75Var.d, p75Var.e);
                                                    r9.put(p75Var.d, p75Var);
                                                }
                                                str7 = "audio/raw";
                                                i3 = -1;
                                                str3 = null;
                                                list3 = null;
                                                if (p75Var.P != null) {
                                                }
                                                int i1722222222222222222222222222 = (p75Var.Y ? 1 : 0) | (p75Var.X ? 2 : 0);
                                                ix2Var = new ix2();
                                                zG = tj5.g(str7);
                                                Map map22222222222222222222222222 = p0;
                                                if (zG) {
                                                }
                                                str5 = p75Var.b;
                                                if (str5 != null) {
                                                }
                                                ix2Var.a = Integer.toString(i16);
                                                ix2Var.m = tj5.k(p75Var.a ? "video/webm" : "video/x-matroska");
                                                ix2Var.n = tj5.k(str7);
                                                ix2Var.o = i3;
                                                ix2Var.d = p75Var.Z;
                                                ix2Var.e = i1722222222222222222222222222;
                                                ix2Var.q = list3;
                                                ix2Var.j = str3;
                                                ix2Var.r = p75Var.m;
                                                p75Var.b0 = new jx2(ix2Var);
                                                p75Var.a0 = q75Var3.j0.E(p75Var.d, p75Var.e);
                                                r9.put(p75Var.d, p75Var);
                                            }
                                            break;
                                        case 24:
                                            int i38 = p75Var.R;
                                            String str10 = ao9.a;
                                            iX = ao9.x(i38, ByteOrder.LITTLE_ENDIAN);
                                            if (iX == 0) {
                                                r55.p0("MatroskaExtractor", "Unsupported little endian PCM bit depth: " + p75Var.R + ". Setting mimeType to audio/x-unknown");
                                                str7 = "audio/x-unknown";
                                                iX = -1;
                                                i3 = -1;
                                                str3 = null;
                                                list3 = null;
                                                if (p75Var.P != null) {
                                                }
                                                int i17222222222222222222222222222 = (p75Var.Y ? 1 : 0) | (p75Var.X ? 2 : 0);
                                                ix2Var = new ix2();
                                                zG = tj5.g(str7);
                                                Map map222222222222222222222222222 = p0;
                                                if (zG) {
                                                }
                                                str5 = p75Var.b;
                                                if (str5 != null) {
                                                }
                                                ix2Var.a = Integer.toString(i16);
                                                ix2Var.m = tj5.k(p75Var.a ? "video/webm" : "video/x-matroska");
                                                ix2Var.n = tj5.k(str7);
                                                ix2Var.o = i3;
                                                ix2Var.d = p75Var.Z;
                                                ix2Var.e = i17222222222222222222222222222;
                                                ix2Var.q = list3;
                                                ix2Var.j = str3;
                                                ix2Var.r = p75Var.m;
                                                p75Var.b0 = new jx2(ix2Var);
                                                p75Var.a0 = q75Var3.j0.E(p75Var.d, p75Var.e);
                                                r9.put(p75Var.d, p75Var);
                                            }
                                            str7 = "audio/raw";
                                            i3 = -1;
                                            str3 = null;
                                            list3 = null;
                                            if (p75Var.P != null) {
                                            }
                                            int i172222222222222222222222222222 = (p75Var.Y ? 1 : 0) | (p75Var.X ? 2 : 0);
                                            ix2Var = new ix2();
                                            zG = tj5.g(str7);
                                            Map map2222222222222222222222222222 = p0;
                                            if (zG) {
                                            }
                                            str5 = p75Var.b;
                                            if (str5 != null) {
                                            }
                                            ix2Var.a = Integer.toString(i16);
                                            ix2Var.m = tj5.k(p75Var.a ? "video/webm" : "video/x-matroska");
                                            ix2Var.n = tj5.k(str7);
                                            ix2Var.o = i3;
                                            ix2Var.d = p75Var.Z;
                                            ix2Var.e = i172222222222222222222222222222;
                                            ix2Var.q = list3;
                                            ix2Var.j = str3;
                                            ix2Var.r = p75Var.m;
                                            p75Var.b0 = new jx2(ix2Var);
                                            p75Var.a0 = q75Var3.j0.E(p75Var.d, p75Var.e);
                                            r9.put(p75Var.d, p75Var);
                                            break;
                                        case 25:
                                        case 26:
                                            listN = fm3.o(l0, p75Var.a(str6));
                                            str7 = "text/x-ssa";
                                            iX = -1;
                                            i3 = -1;
                                            list4 = listN;
                                            str3 = null;
                                            list3 = list4;
                                            if (p75Var.P != null) {
                                            }
                                            int i1722222222222222222222222222222 = (p75Var.Y ? 1 : 0) | (p75Var.X ? 2 : 0);
                                            ix2Var = new ix2();
                                            zG = tj5.g(str7);
                                            Map map22222222222222222222222222222 = p0;
                                            if (zG) {
                                            }
                                            str5 = p75Var.b;
                                            if (str5 != null) {
                                            }
                                            ix2Var.a = Integer.toString(i16);
                                            ix2Var.m = tj5.k(p75Var.a ? "video/webm" : "video/x-matroska");
                                            ix2Var.n = tj5.k(str7);
                                            ix2Var.o = i3;
                                            ix2Var.d = p75Var.Z;
                                            ix2Var.e = i1722222222222222222222222222222;
                                            ix2Var.q = list3;
                                            ix2Var.j = str3;
                                            ix2Var.r = p75Var.m;
                                            p75Var.b0 = new jx2(ix2Var);
                                            p75Var.a0 = q75Var3.j0.E(p75Var.d, p75Var.e);
                                            r9.put(p75Var.d, p75Var);
                                            break;
                                        case 27:
                                            v93 v93VarA = v93.a(new i86(p75Var.a(p75Var.c)), false, null);
                                            List list6 = v93VarA.a;
                                            p75Var.c0 = v93VarA.b;
                                            str4 = v93VarA.n;
                                            str7 = "video/hevc";
                                            list2 = list6;
                                            str3 = str4;
                                            list = list2;
                                            iX = -1;
                                            i3 = -1;
                                            list3 = list;
                                            if (p75Var.P != null) {
                                            }
                                            int i17222222222222222222222222222222 = (p75Var.Y ? 1 : 0) | (p75Var.X ? 2 : 0);
                                            ix2Var = new ix2();
                                            zG = tj5.g(str7);
                                            Map map222222222222222222222222222222 = p0;
                                            if (zG) {
                                            }
                                            str5 = p75Var.b;
                                            if (str5 != null) {
                                            }
                                            ix2Var.a = Integer.toString(i16);
                                            ix2Var.m = tj5.k(p75Var.a ? "video/webm" : "video/x-matroska");
                                            ix2Var.n = tj5.k(str7);
                                            ix2Var.o = i3;
                                            ix2Var.d = p75Var.Z;
                                            ix2Var.e = i17222222222222222222222222222222;
                                            ix2Var.q = list3;
                                            ix2Var.j = str3;
                                            ix2Var.r = p75Var.m;
                                            p75Var.b0 = new jx2(ix2Var);
                                            p75Var.a0 = q75Var3.j0.E(p75Var.d, p75Var.e);
                                            r9.put(p75Var.d, p75Var);
                                            break;
                                        case 28:
                                            str7 = "text/vtt";
                                            iX = -1;
                                            i3 = -1;
                                            str3 = null;
                                            list3 = null;
                                            if (p75Var.P != null) {
                                            }
                                            int i172222222222222222222222222222222 = (p75Var.Y ? 1 : 0) | (p75Var.X ? 2 : 0);
                                            ix2Var = new ix2();
                                            zG = tj5.g(str7);
                                            Map map2222222222222222222222222222222 = p0;
                                            if (zG) {
                                            }
                                            str5 = p75Var.b;
                                            if (str5 != null) {
                                            }
                                            ix2Var.a = Integer.toString(i16);
                                            ix2Var.m = tj5.k(p75Var.a ? "video/webm" : "video/x-matroska");
                                            ix2Var.n = tj5.k(str7);
                                            ix2Var.o = i3;
                                            ix2Var.d = p75Var.Z;
                                            ix2Var.e = i172222222222222222222222222222222;
                                            ix2Var.q = list3;
                                            ix2Var.j = str3;
                                            ix2Var.r = p75Var.m;
                                            p75Var.b0 = new jx2(ix2Var);
                                            p75Var.a0 = q75Var3.j0.E(p75Var.d, p75Var.e);
                                            r9.put(p75Var.d, p75Var);
                                            break;
                                        case 29:
                                            str7 = "application/x-subrip";
                                            iX = -1;
                                            i3 = -1;
                                            str3 = null;
                                            list3 = null;
                                            if (p75Var.P != null) {
                                            }
                                            int i1722222222222222222222222222222222 = (p75Var.Y ? 1 : 0) | (p75Var.X ? 2 : 0);
                                            ix2Var = new ix2();
                                            zG = tj5.g(str7);
                                            Map map22222222222222222222222222222222 = p0;
                                            if (zG) {
                                            }
                                            str5 = p75Var.b;
                                            if (str5 != null) {
                                            }
                                            ix2Var.a = Integer.toString(i16);
                                            ix2Var.m = tj5.k(p75Var.a ? "video/webm" : "video/x-matroska");
                                            ix2Var.n = tj5.k(str7);
                                            ix2Var.o = i3;
                                            ix2Var.d = p75Var.Z;
                                            ix2Var.e = i1722222222222222222222222222222222;
                                            ix2Var.q = list3;
                                            ix2Var.j = str3;
                                            ix2Var.r = p75Var.m;
                                            p75Var.b0 = new jx2(ix2Var);
                                            p75Var.a0 = q75Var3.j0.E(p75Var.d, p75Var.e);
                                            r9.put(p75Var.d, p75Var);
                                            break;
                                        case 30:
                                            str7 = "video/mpeg2";
                                            iX = -1;
                                            i3 = -1;
                                            str3 = null;
                                            list3 = null;
                                            if (p75Var.P != null) {
                                            }
                                            int i17222222222222222222222222222222222 = (p75Var.Y ? 1 : 0) | (p75Var.X ? 2 : 0);
                                            ix2Var = new ix2();
                                            zG = tj5.g(str7);
                                            Map map222222222222222222222222222222222 = p0;
                                            if (zG) {
                                            }
                                            str5 = p75Var.b;
                                            if (str5 != null) {
                                            }
                                            ix2Var.a = Integer.toString(i16);
                                            ix2Var.m = tj5.k(p75Var.a ? "video/webm" : "video/x-matroska");
                                            ix2Var.n = tj5.k(str7);
                                            ix2Var.o = i3;
                                            ix2Var.d = p75Var.Z;
                                            ix2Var.e = i17222222222222222222222222222222222;
                                            ix2Var.q = list3;
                                            ix2Var.j = str3;
                                            ix2Var.r = p75Var.m;
                                            p75Var.b0 = new jx2(ix2Var);
                                            p75Var.a0 = q75Var3.j0.E(p75Var.d, p75Var.e);
                                            r9.put(p75Var.d, p75Var);
                                            break;
                                        case 31:
                                            str7 = "audio/eac3";
                                            iX = -1;
                                            i3 = -1;
                                            str3 = null;
                                            list3 = null;
                                            if (p75Var.P != null) {
                                            }
                                            int i172222222222222222222222222222222222 = (p75Var.Y ? 1 : 0) | (p75Var.X ? 2 : 0);
                                            ix2Var = new ix2();
                                            zG = tj5.g(str7);
                                            Map map2222222222222222222222222222222222 = p0;
                                            if (zG) {
                                            }
                                            str5 = p75Var.b;
                                            if (str5 != null) {
                                            }
                                            ix2Var.a = Integer.toString(i16);
                                            ix2Var.m = tj5.k(p75Var.a ? "video/webm" : "video/x-matroska");
                                            ix2Var.n = tj5.k(str7);
                                            ix2Var.o = i3;
                                            ix2Var.d = p75Var.Z;
                                            ix2Var.e = i172222222222222222222222222222222222;
                                            ix2Var.q = list3;
                                            ix2Var.j = str3;
                                            ix2Var.r = p75Var.m;
                                            p75Var.b0 = new jx2(ix2Var);
                                            p75Var.a0 = q75Var3.j0.E(p75Var.d, p75Var.e);
                                            r9.put(p75Var.d, p75Var);
                                            break;
                                        case ' ':
                                            listSingletonList = Collections.singletonList(p75Var.a(str6));
                                            str7 = "audio/flac";
                                            listN = listSingletonList;
                                            iX = -1;
                                            i3 = -1;
                                            list4 = listN;
                                            str3 = null;
                                            list3 = list4;
                                            if (p75Var.P != null) {
                                            }
                                            int i1722222222222222222222222222222222222 = (p75Var.Y ? 1 : 0) | (p75Var.X ? 2 : 0);
                                            ix2Var = new ix2();
                                            zG = tj5.g(str7);
                                            Map map22222222222222222222222222222222222 = p0;
                                            if (zG) {
                                            }
                                            str5 = p75Var.b;
                                            if (str5 != null) {
                                            }
                                            ix2Var.a = Integer.toString(i16);
                                            ix2Var.m = tj5.k(p75Var.a ? "video/webm" : "video/x-matroska");
                                            ix2Var.n = tj5.k(str7);
                                            ix2Var.o = i3;
                                            ix2Var.d = p75Var.Z;
                                            ix2Var.e = i1722222222222222222222222222222222222;
                                            ix2Var.q = list3;
                                            ix2Var.j = str3;
                                            ix2Var.r = p75Var.m;
                                            p75Var.b0 = new jx2(ix2Var);
                                            p75Var.a0 = q75Var3.j0.E(p75Var.d, p75Var.e);
                                            r9.put(p75Var.d, p75Var);
                                            break;
                                        case '!':
                                            ArrayList arrayList4 = new ArrayList(3);
                                            arrayList4.add(p75Var.a(p75Var.c));
                                            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8);
                                            ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
                                            arrayList4.add(byteBufferAllocate.order(byteOrder).putLong(p75Var.T).array());
                                            arrayList4.add(ByteBuffer.allocate(8).order(byteOrder).putLong(p75Var.U).array());
                                            str7 = "audio/opus";
                                            i3 = 5760;
                                            arrayList = arrayList4;
                                            iX = -1;
                                            list4 = arrayList;
                                            str3 = null;
                                            list3 = list4;
                                            if (p75Var.P != null) {
                                            }
                                            int i17222222222222222222222222222222222222 = (p75Var.Y ? 1 : 0) | (p75Var.X ? 2 : 0);
                                            ix2Var = new ix2();
                                            zG = tj5.g(str7);
                                            Map map222222222222222222222222222222222222 = p0;
                                            if (zG) {
                                            }
                                            str5 = p75Var.b;
                                            if (str5 != null) {
                                            }
                                            ix2Var.a = Integer.toString(i16);
                                            ix2Var.m = tj5.k(p75Var.a ? "video/webm" : "video/x-matroska");
                                            ix2Var.n = tj5.k(str7);
                                            ix2Var.o = i3;
                                            ix2Var.d = p75Var.Z;
                                            ix2Var.e = i17222222222222222222222222222222222222;
                                            ix2Var.q = list3;
                                            ix2Var.j = str3;
                                            ix2Var.r = p75Var.m;
                                            p75Var.b0 = new jx2(ix2Var);
                                            p75Var.a0 = q75Var3.j0.E(p75Var.d, p75Var.e);
                                            r9.put(p75Var.d, p75Var);
                                            break;
                                        default:
                                            throw m86.a(null, "Unrecognized codec identifier.");
                                    }
                                default:
                                    q75Var3.y = null;
                                    break;
                            }
                        } else if (i15 != 183) {
                            if (i15 == 19899) {
                                int i39 = q75Var3.A;
                                if (i39 != -1) {
                                    long j7 = q75Var3.B;
                                    if (j7 != -1) {
                                        if (i39 == 475249515) {
                                            q75Var3.K = j7;
                                        }
                                    }
                                }
                                throw m86.a(null, "Mandatory element SeekID or SeekPosition not found");
                            }
                            if (i15 == 25152) {
                                q75Var3.h(i15);
                                p75 p75Var2 = q75Var3.y;
                                if (p75Var2.i) {
                                    uc9 uc9Var = p75Var2.k;
                                    if (uc9Var == null) {
                                        throw m86.a(null, "Encrypted Track found but ContentEncKeyID was not found");
                                    }
                                    p75Var2.m = new z92(null, true, new y92(di0.b, null, "video/webm", uc9Var.b));
                                }
                            } else if (i15 == 28032) {
                                q75Var3.h(i15);
                                p75 p75Var3 = q75Var3.y;
                                if (p75Var3.i && p75Var3.j != null) {
                                    throw m86.a(null, "Combining encryption and compression is not supported");
                                }
                            } else if (i15 == 357149030) {
                                if (q75Var3.t == -9223372036854775807L) {
                                    q75Var3.t = 1000000L;
                                }
                                long j8 = q75Var3.u;
                                if (j8 != -9223372036854775807L) {
                                    q75Var3.v = q75Var3.n(j8);
                                }
                            } else if (i15 != 374648427) {
                                if (i15 == 475249515 && !q75Var3.z) {
                                    ?? r6 = z3;
                                    while (true) {
                                        if (r6 < r82.size()) {
                                            if (((List) r82.valueAt(r6)).isEmpty()) {
                                                r6++;
                                            } else if (q75Var3.v != -9223372036854775807L) {
                                                for (?? r62 = z3; r62 < r82.size(); r62++) {
                                                    Collections.sort((List) r82.valueAt(r62));
                                                }
                                                q75Var3.j0.H(new o75(r82, q75Var3.v, q75Var3.I, q75Var3.s, q75Var3.r));
                                            }
                                        }
                                    }
                                    q75Var3.j0.H(new h70(q75Var3.v));
                                    q75Var3.z = r4;
                                    q75Var3.D = z3;
                                    int i40 = r4;
                                    for (?? r63 = z3; r63 < r9.size(); r63 = i7 + 1) {
                                        p75 p75Var4 = (p75) r9.valueAt(r63);
                                        long j9 = q75Var3.v;
                                        long j10 = q75Var3.s;
                                        long j11 = q75Var3.r;
                                        boolean z6 = z3;
                                        int i41 = i40;
                                        if (p75Var4.e != 2 || (list5 = (List) r82.get(p75Var4.d)) == null || list5.isEmpty()) {
                                            i7 = r63;
                                        } else {
                                            if (list5.isEmpty()) {
                                                i7 = r63;
                                            } else {
                                                i7 = r63;
                                                int iMin = Math.min(list5.size(), 20);
                                                double d = 0.0d;
                                                int i42 = z6 ? 1 : 0;
                                                int i43 = -1;
                                                while (i42 < iMin) {
                                                    n75 n75Var = (n75) list5.get(i42);
                                                    long j12 = j10;
                                                    long j13 = n75Var.X;
                                                    long j14 = n75Var.Z;
                                                    long j15 = n75Var.Y;
                                                    if (j13 > 10000000) {
                                                        if (i43 == -1) {
                                                            j = ((n75) list5.get(i43)).X;
                                                        }
                                                        if (j != -9223372036854775807L) {
                                                            jx2 jx2Var = p75Var4.b0;
                                                            jx2Var.getClass();
                                                            li5 li5Var = jx2Var.l;
                                                            f99 f99Var = new f99(j);
                                                            if (li5Var == null) {
                                                                ji5[] ji5VarArr = new ji5[i41];
                                                                ji5VarArr[z6 ? 1 : 0] = f99Var;
                                                                li5VarA = new li5(ji5VarArr);
                                                            } else {
                                                                ji5[] ji5VarArr2 = new ji5[i41];
                                                                ji5VarArr2[z6 ? 1 : 0] = f99Var;
                                                                li5VarA = li5Var.a(ji5VarArr2);
                                                            }
                                                            ix2 ix2VarA = p75Var4.b0.a();
                                                            ix2VarA.k = li5VarA;
                                                            p75Var4.b0 = new jx2(ix2VarA);
                                                        }
                                                    } else {
                                                        if (i42 < list5.size() - 1) {
                                                            n75 n75Var2 = (n75) list5.get(i42 + 1);
                                                            i8 = i42;
                                                            j2 = (n75Var2.Y + n75Var2.Z) - (j15 + j14);
                                                            j3 = n75Var2.X - j13;
                                                        } else {
                                                            i8 = i42;
                                                            j2 = (j12 + j11) - (j15 + j14);
                                                            j3 = j9 - j13;
                                                        }
                                                        if (j3 > 0) {
                                                            double d2 = j2 / j3;
                                                            if (d2 > d) {
                                                                d = d2;
                                                                i43 = i8;
                                                            }
                                                        }
                                                        i42 = i8 + 1;
                                                        j10 = j12;
                                                    }
                                                }
                                                if (i43 == -1) {
                                                }
                                                if (j != -9223372036854775807L) {
                                                }
                                            }
                                            j = -9223372036854775807L;
                                            if (j != -9223372036854775807L) {
                                            }
                                        }
                                        if (!p75Var4.W) {
                                            p75Var4.a0.getClass();
                                            vc9 vc9Var = p75Var4.a0;
                                            jx2 jx2Var2 = p75Var4.b0;
                                            jx2Var2.getClass();
                                            vc9Var.g(jx2Var2);
                                        }
                                        z3 = z6 ? 1 : 0;
                                        i40 = 1;
                                    }
                                    q75Var3.k();
                                    z2 = z3;
                                }
                                en2Var2 = en2Var;
                            } else {
                                boolean z7 = z3;
                                if (r9.size() == 0) {
                                    throw m86.a(null, "No valid tracks were found");
                                }
                                boolean z8 = (!q75Var3.d || q75Var3.K == -1) ? true : z7 ? 1 : 0;
                                int i44 = -1;
                                int i45 = -1;
                                int i46 = -1;
                                int i47 = -1;
                                for (int i48 = z7 ? 1 : 0; i48 < r9.size(); i48++) {
                                    p75 p75Var5 = (p75) r9.valueAt(i48);
                                    int i49 = p75Var5.e;
                                    if (i49 == 2) {
                                        if (p75Var5.Y) {
                                            i44 = p75Var5.d;
                                        }
                                        if (i45 == -1) {
                                            i45 = p75Var5.d;
                                        }
                                    } else if (i49 == 1) {
                                        if (p75Var5.Y) {
                                            i46 = p75Var5.d;
                                        }
                                        if (i47 == -1) {
                                            i47 = p75Var5.d;
                                        }
                                    }
                                    if (z8) {
                                        p75Var5.a0.getClass();
                                        if (!p75Var5.W) {
                                            vc9 vc9Var2 = p75Var5.a0;
                                            jx2 jx2Var3 = p75Var5.b0;
                                            jx2Var3.getClass();
                                            vc9Var2.g(jx2Var3);
                                        }
                                    }
                                }
                                if (i44 != -1) {
                                    q75Var3.I = i44;
                                } else if (i45 != -1) {
                                    q75Var3.I = i45;
                                } else if (i46 != -1) {
                                    q75Var3.I = i46;
                                } else if (i47 != -1) {
                                    q75Var3.I = i47;
                                } else {
                                    q75Var3.I = r9.size() > 0 ? ((p75) r9.valueAt(z7 ? 1 : 0)).d : -1;
                                }
                                if (z8) {
                                    q75Var3.k();
                                }
                            }
                        } else if (!q75Var3.z) {
                            q75Var3.g(i15);
                            if (q75Var3.E != -9223372036854775807L && (i6 = q75Var3.F) != -1 && q75Var3.G != -1) {
                                List arrayList5 = (List) r82.get(i6);
                                if (arrayList5 == null) {
                                    arrayList5 = new ArrayList();
                                    r82.put(q75Var3.F, arrayList5);
                                }
                                arrayList5.add(new n75(q75Var3.E, q75Var3.s + q75Var3.G, q75Var3.H));
                            }
                        }
                        z2 = false;
                        en2Var2 = en2Var;
                    } else {
                        if (q75Var3.O != 2) {
                            z2 = false;
                        } else {
                            p75 p75Var6 = (p75) r9.get(q75Var3.U);
                            p75Var6.a0.getClass();
                            if (q75Var3.Z > 0 && "A_OPUS".equals(p75Var6.c)) {
                                i86 i86Var3 = q75Var3.p;
                                byte[] bArrArray = ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putLong(q75Var3.Z).array();
                                i86Var3.getClass();
                                i86Var3.L(bArrArray.length, bArrArray);
                            }
                            int i50 = 0;
                            for (int i51 = 0; i51 < q75Var3.S; i51++) {
                                i50 += q75Var3.T[i51];
                            }
                            int i52 = 0;
                            while (i52 < q75Var3.S) {
                                long j16 = q75Var3.P + ((p75Var6.f * i52) / 1000);
                                int i53 = q75Var3.W;
                                if (i52 == 0 && !q75Var3.Y) {
                                    i53 |= 1;
                                }
                                int i54 = q75Var3.T[i52];
                                int i55 = i50 - i54;
                                q75Var3.i(p75Var6, j16, i53, i54, i55);
                                i52++;
                                i50 = i55;
                            }
                            z2 = false;
                            q75Var3.O = (byte) 0;
                        }
                        en2Var2 = en2Var;
                    }
                }
            }
        }
        if (z5) {
            return 0;
        }
        int i56 = 0;
        while (true) {
            SparseArray sparseArray = q75Var.c;
            if (i56 >= sparseArray.size()) {
                return -1;
            }
            p75 p75Var7 = (p75) sparseArray.valueAt(i56);
            p75Var7.a0.getClass();
            ig9 ig9Var = p75Var7.V;
            if (ig9Var != null) {
                ig9Var.a(p75Var7.a0, p75Var7.k);
            }
            i56++;
        }
    }

    @Override // defpackage.dn2
    public final void d(long j, long j2) {
        this.M = -9223372036854775807L;
        this.O = (byte) 0;
        pv1 pv1Var = this.a;
        pv1Var.e = (byte) 0;
        pv1Var.b.clear();
        mo9 mo9Var = pv1Var.c;
        mo9Var.a = false;
        mo9Var.b = 0;
        mo9 mo9Var2 = this.b;
        mo9Var2.a = false;
        mo9Var2.b = 0;
        m();
        this.D = false;
        this.E = -9223372036854775807L;
        this.F = -1;
        this.G = -1L;
        this.H = -1L;
        if (!this.z) {
            this.C.clear();
        }
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.c;
            if (i >= sparseArray.size()) {
                return;
            }
            ig9 ig9Var = ((p75) sparseArray.valueAt(i)).V;
            if (ig9Var != null) {
                ig9Var.b = false;
                ig9Var.c = 0;
            }
            i++;
        }
    }

    @Override // defpackage.dn2
    public final void f(fn2 fn2Var) {
        if (this.e) {
            fn2Var = new eq2(fn2Var, this.f);
        }
        this.j0 = fn2Var;
    }

    public final void g(int i) {
        if (this.D) {
            return;
        }
        throw m86.a(null, "Element " + i + " must be in a Cues");
    }

    public final void h(int i) {
        if (this.y != null) {
            return;
        }
        throw m86.a(null, "Element " + i + " must be in a TrackEntry");
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x00e8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void i(p75 p75Var, long j, int i, int i2, int i3) {
        byte[] bArrJ;
        int i4;
        int i5;
        ig9 ig9Var = p75Var.V;
        if (ig9Var != null) {
            ig9Var.b(p75Var.a0, j, i, i2, i3, p75Var.k);
        } else if ("S_TEXT/UTF8".equals(p75Var.c) || "S_TEXT/ASS".equals(p75Var.c) || "S_TEXT/SSA".equals(p75Var.c) || "S_TEXT/WEBVTT".equals(p75Var.c)) {
            if (this.S > 1) {
                r55.p0("MatroskaExtractor", "Skipping subtitle sample in laced block.");
            } else {
                long j2 = this.Q;
                if (j2 == -9223372036854775807L) {
                    r55.p0("MatroskaExtractor", "Skipping subtitle sample with no duration.");
                } else {
                    String str = p75Var.c;
                    i86 i86Var = this.m;
                    byte[] bArr = i86Var.a;
                    str.getClass();
                    switch (str) {
                        case "S_TEXT/ASS":
                        case "S_TEXT/SSA":
                            bArrJ = j(j2, 10000L, "%01d:%02d:%02d:%02d");
                            i4 = 21;
                            break;
                        case "S_TEXT/WEBVTT":
                            bArrJ = j(j2, 1000L, "%02d:%02d:%02d.%03d");
                            i4 = 25;
                            break;
                        case "S_TEXT/UTF8":
                            bArrJ = j(j2, 1000L, "%02d:%02d:%02d,%03d");
                            i4 = 19;
                            break;
                        default:
                            w57.a();
                            return;
                    }
                    System.arraycopy(bArrJ, 0, bArr, i4, bArrJ.length);
                    int i6 = i86Var.b;
                    while (true) {
                        if (i6 < i86Var.c) {
                            if (i86Var.a[i6] == 0) {
                                i86Var.M(i6);
                            } else {
                                i6++;
                            }
                        }
                    }
                    p75Var.a0.e(i86Var.c, i86Var);
                    i5 = i2 + i86Var.c;
                    if ((i & 268435456) != 0) {
                        int i7 = this.S;
                        i86 i86Var2 = this.p;
                        if (i7 > 1) {
                            i86Var2.K(0);
                        } else {
                            int i8 = i86Var2.c;
                            p75Var.a0.b(i86Var2, i8, 2);
                            i5 += i8;
                        }
                    }
                    p75Var.a0.a(j, i, i5, i3, p75Var.k);
                }
            }
            i5 = i2;
            if ((i & 268435456) != 0) {
            }
            p75Var.a0.a(j, i, i5, i3, p75Var.k);
        } else {
            i5 = i2;
            if ((i & 268435456) != 0) {
            }
            p75Var.a0.a(j, i, i5, i3, p75Var.k);
        }
        this.N = true;
    }

    public final void k() {
        if (!this.x) {
            return;
        }
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.c;
            if (i >= sparseArray.size()) {
                fn2 fn2Var = this.j0;
                fn2Var.getClass();
                fn2Var.r();
                this.x = false;
                return;
            }
            if (((p75) sparseArray.valueAt(i)).W) {
                return;
            } else {
                i++;
            }
        }
    }

    public final void l(en2 en2Var, int i) {
        i86 i86Var = this.i;
        if (i86Var.c >= i) {
            return;
        }
        byte[] bArr = i86Var.a;
        if (bArr.length < i) {
            i86Var.c(Math.max(bArr.length * 2, i));
        }
        byte[] bArr2 = i86Var.a;
        int i2 = i86Var.c;
        en2Var.readFully(bArr2, i2, i - i2);
        i86Var.M(i);
    }

    public final void m() {
        this.a0 = 0;
        this.b0 = 0;
        this.c0 = 0;
        this.d0 = false;
        this.e0 = false;
        this.f0 = false;
        this.g0 = (short) 0;
        this.h0 = (byte) 0;
        this.i0 = false;
        this.l.K(0);
    }

    public final long n(long j) throws m86 {
        long j2 = this.t;
        if (j2 == -9223372036854775807L) {
            throw m86.a(null, "Can't scale timecode prior to timecodeScale being set.");
        }
        String str = ao9.a;
        return ao9.S(j, j2, 1000L, RoundingMode.DOWN);
    }

    /* JADX WARN: Removed duplicated region for block: B:80:0x01df  */
    /* JADX WARN: Type inference failed for: r8v32, types: [int, short] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int o(en2 en2Var, p75 p75Var, int i, boolean z) throws m86 {
        int iC;
        int iC2;
        int i2;
        short s;
        if ("S_TEXT/UTF8".equals(p75Var.c)) {
            p(en2Var, k0, i);
            int i3 = this.b0;
            m();
            return i3;
        }
        if ("S_TEXT/ASS".equals(p75Var.c) || "S_TEXT/SSA".equals(p75Var.c)) {
            p(en2Var, m0, i);
            int i4 = this.b0;
            m();
            return i4;
        }
        if ("S_TEXT/WEBVTT".equals(p75Var.c)) {
            p(en2Var, n0, i);
            int i5 = this.b0;
            m();
            return i5;
        }
        int i6 = 2;
        if (p75Var.W) {
            p75Var.b0.getClass();
            i86 i86Var = new i86(i);
            if (en2Var.l(i86Var.a, 0, i, true)) {
                en2Var.v();
                if (y76.C(i86Var.i()) == 1 && i86Var.a() >= 10) {
                    byte[] bArr = new byte[10];
                    i86Var.k(bArr, 0, 10);
                    i86Var.N(0);
                    int iB = y76.B(bArr);
                    if (iB > 0 && i86Var.a() >= iB + 4) {
                        i86Var.O(iB);
                        if (y76.C(i86Var.m()) == 2) {
                            ix2 ix2VarA = p75Var.b0.a();
                            ix2VarA.n = tj5.k("audio/vnd.dts.hd");
                            p75Var.b0 = new jx2(ix2VarA);
                        }
                    }
                }
            }
            p75Var.a0.g(p75Var.b0);
            p75Var.W = false;
            k();
        }
        vc9 vc9Var = p75Var.a0;
        boolean z2 = this.d0;
        i86 i86Var2 = this.l;
        if (!z2) {
            boolean z3 = p75Var.i;
            i86 i86Var3 = this.i;
            if (z3) {
                this.W &= -1073741825;
                if (!this.e0) {
                    en2Var.readFully(i86Var3.a, 0, 1);
                    this.a0++;
                    byte b = i86Var3.a[0];
                    if ((b & 128) == 128) {
                        throw m86.a(null, "Extension bit is set in signal byte");
                    }
                    this.h0 = b;
                    this.e0 = true;
                }
                byte b2 = this.h0;
                if ((b2 & 1) != 1) {
                    i2 = 2;
                } else {
                    boolean z4 = (b2 & 2) == 2;
                    this.W |= 1073741824;
                    if (!this.i0) {
                        i86 i86Var4 = this.n;
                        en2Var.readFully(i86Var4.a, 0, 8);
                        this.a0 += 8;
                        this.i0 = true;
                        i86Var3.a[0] = (byte) ((z4 ? 128 : 0) | 8);
                        i86Var3.N(0);
                        vc9Var.b(i86Var3, 1, 1);
                        this.b0++;
                        i86Var4.N(0);
                        vc9Var.b(i86Var4, 8, 1);
                        this.b0 += 8;
                    }
                    if (z4) {
                        if (!this.f0) {
                            en2Var.readFully(i86Var3.a, 0, 1);
                            this.a0++;
                            i86Var3.N(0);
                            this.g0 = i86Var3.A();
                            this.f0 = true;
                        }
                        int i7 = this.g0 * 4;
                        i86Var3.K(i7);
                        en2Var.readFully(i86Var3.a, 0, i7);
                        this.a0 += i7;
                        short s2 = (short) ((this.g0 / 2) + 1);
                        int i8 = (s2 * 6) + 2;
                        ByteBuffer byteBuffer = this.q;
                        if (byteBuffer == null || byteBuffer.capacity() < i8) {
                            this.q = ByteBuffer.allocate(i8);
                        }
                        this.q.position(0);
                        this.q.putShort(s2);
                        int i9 = 0;
                        int i10 = 0;
                        while (true) {
                            s = this.g0;
                            if (i9 >= s) {
                                break;
                            }
                            int iE = i86Var3.E();
                            int i11 = i9 % 2;
                            int i12 = i6;
                            ByteBuffer byteBuffer2 = this.q;
                            if (i11 == 0) {
                                byteBuffer2.putShort((short) (iE - i10));
                            } else {
                                byteBuffer2.putInt(iE - i10);
                            }
                            i9++;
                            i10 = iE;
                            i6 = i12;
                        }
                        i2 = i6;
                        int i13 = (i - this.a0) - i10;
                        int i14 = s % 2;
                        ByteBuffer byteBuffer3 = this.q;
                        if (i14 == 1) {
                            byteBuffer3.putInt(i13);
                        } else {
                            byteBuffer3.putShort((short) i13);
                            this.q.putInt(0);
                        }
                        byte[] bArrArray = this.q.array();
                        i86 i86Var5 = this.o;
                        i86Var5.L(i8, bArrArray);
                        vc9Var.b(i86Var5, i8, 1);
                        this.b0 += i8;
                    }
                }
            } else {
                i2 = 2;
                byte[] bArr2 = p75Var.j;
                if (bArr2 != null) {
                    i86Var2.L(bArr2.length, bArr2);
                }
            }
            if ("A_OPUS".equals(p75Var.c) ? z : p75Var.g > 0) {
                this.W |= 268435456;
                this.p.K(0);
                int i15 = (i86Var2.c + i) - this.a0;
                i86Var3.K(4);
                byte[] bArr3 = i86Var3.a;
                bArr3[0] = (byte) ((i15 >> 24) & 255);
                bArr3[1] = (byte) ((i15 >> 16) & 255);
                bArr3[i2] = (byte) ((i15 >> 8) & 255);
                bArr3[3] = (byte) (i15 & 255);
                vc9Var.b(i86Var3, 4, i2);
                this.b0 += 4;
            }
            this.d0 = true;
        }
        int i16 = i + i86Var2.c;
        if (!"V_MPEG4/ISO/AVC".equals(p75Var.c) && !"V_MPEGH/ISO/HEVC".equals(p75Var.c)) {
            if (p75Var.V != null) {
                w02.L(i86Var2.c == 0);
                p75Var.V.c(en2Var);
            }
            while (true) {
                int i17 = this.a0;
                if (i17 >= i16) {
                    break;
                }
                int i18 = i16 - i17;
                int iA = i86Var2.a();
                if (iA > 0) {
                    iC2 = Math.min(i18, iA);
                    vc9Var.e(iC2, i86Var2);
                } else {
                    iC2 = vc9Var.c(en2Var, i18, false);
                }
                this.a0 += iC2;
                this.b0 += iC2;
            }
        } else {
            i86 i86Var6 = this.h;
            byte[] bArr4 = i86Var6.a;
            bArr4[0] = 0;
            bArr4[1] = 0;
            bArr4[2] = 0;
            int i19 = p75Var.c0;
            int i20 = 4 - i19;
            while (this.a0 < i16) {
                int i21 = this.c0;
                if (i21 == 0) {
                    int iMin = Math.min(i19, i86Var2.a());
                    en2Var.readFully(bArr4, i20 + iMin, i19 - iMin);
                    if (iMin > 0) {
                        i86Var2.k(bArr4, i20, iMin);
                    }
                    this.a0 += i19;
                    i86Var6.N(0);
                    this.c0 = i86Var6.E();
                    i86 i86Var7 = this.g;
                    i86Var7.N(0);
                    vc9Var.e(4, i86Var7);
                    this.b0 += 4;
                } else {
                    int iA2 = i86Var2.a();
                    if (iA2 > 0) {
                        iC = Math.min(i21, iA2);
                        vc9Var.e(iC, i86Var2);
                    } else {
                        iC = vc9Var.c(en2Var, i21, false);
                    }
                    this.a0 += iC;
                    this.b0 += iC;
                    this.c0 -= iC;
                }
            }
        }
        if ("A_VORBIS".equals(p75Var.c)) {
            i86 i86Var8 = this.j;
            i86Var8.N(0);
            vc9Var.e(4, i86Var8);
            this.b0 += 4;
        }
        int i22 = this.b0;
        m();
        return i22;
    }

    public final void p(en2 en2Var, byte[] bArr, int i) {
        int length = bArr.length + i;
        i86 i86Var = this.m;
        byte[] bArr2 = i86Var.a;
        if (bArr2.length < length) {
            byte[] bArrCopyOf = Arrays.copyOf(bArr, length + i);
            i86Var.getClass();
            i86Var.L(bArrCopyOf.length, bArrCopyOf);
        } else {
            System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        }
        en2Var.readFully(i86Var.a, bArr.length, i);
        i86Var.N(0);
        i86Var.M(length);
    }

    @Override // defpackage.dn2
    public final void a() {
    }
}
