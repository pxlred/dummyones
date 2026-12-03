package defpackage;

import com.auvalys.music.playback.PlaybackService;
import java.util.Arrays;
import java.util.Base64;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.zip.CRC32;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class sg6 extends vt8 implements v13 {
    public final /* synthetic */ byte i0 = 0;
    public long j0;
    public int k0;
    public byte l0;
    public Object m0;
    public final /* synthetic */ Object n0;
    public final /* synthetic */ Object o0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sg6(PlaybackService playbackService, fc5 fc5Var, long j, ek1 ek1Var) {
        super(2, ek1Var);
        this.n0 = playbackService;
        this.o0 = fc5Var;
        this.j0 = j;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        im1 im1Var = (im1) obj;
        ek1 ek1Var = (ek1) obj2;
        switch (b) {
        }
        return ((sg6) o(ek1Var, im1Var)).q(dj9Var);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        byte b = this.i0;
        Object obj2 = this.o0;
        Object obj3 = this.n0;
        switch (b) {
            case 0:
                return new sg6((PlaybackService) obj3, (fc5) obj2, this.j0, ek1Var);
            default:
                return new sg6((i00) obj3, (g38) obj2, ek1Var);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:118:0x0403, code lost:
    
        if (r6.j(r1, r38) == r5) goto L128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:120:0x0406, code lost:
    
        r0 = r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:127:0x0422, code lost:
    
        if (r6.h(r4, r2, r38) == r5) goto L128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x0340, code lost:
    
        if (r3.l(r4, r38) == r1) goto L86;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0428  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x042a  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0278 A[PHI: r5 r6 r10 r16
      0x0278: PHI (r5v13 int) = (r5v14 int), (r5v17 int) binds: [B:54:0x0274, B:13:0x0041] A[DONT_GENERATE, DONT_INLINE]
      0x0278: PHI (r6v39 long) = (r6v40 long), (r6v43 long) binds: [B:54:0x0274, B:13:0x0041] A[DONT_GENERATE, DONT_INLINE]
      0x0278: PHI (r10v3 java.lang.String) = (r10v4 java.lang.String), (r10v7 java.lang.String) binds: [B:54:0x0274, B:13:0x0041] A[DONT_GENERATE, DONT_INLINE]
      0x0278: PHI (r16v2 long) = (r16v3 long), (r16v5 long) binds: [B:54:0x0274, B:13:0x0041] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x029c A[PHI: r2 r5 r6 r10 r16
      0x029c: PHI (r2v41 java.lang.Object) = (r2v50 java.lang.Object), (r2v55 java.lang.Object) binds: [B:57:0x0298, B:12:0x002f] A[DONT_GENERATE, DONT_INLINE]
      0x029c: PHI (r5v12 int) = (r5v13 int), (r5v18 int) binds: [B:57:0x0298, B:12:0x002f] A[DONT_GENERATE, DONT_INLINE]
      0x029c: PHI (r6v28 long) = (r6v39 long), (r6v44 long) binds: [B:57:0x0298, B:12:0x002f] A[DONT_GENERATE, DONT_INLINE]
      0x029c: PHI (r10v2 java.lang.String) = (r10v3 java.lang.String), (r10v9 java.lang.String) binds: [B:57:0x0298, B:12:0x002f] A[DONT_GENERATE, DONT_INLINE]
      0x029c: PHI (r16v1 long) = (r16v2 long), (r16v6 long) binds: [B:57:0x0298, B:12:0x002f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x02a2  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0322  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:85:0x0340 -> B:87:0x0344). Please report as a decompilation issue!!! */
    @Override // defpackage.t90
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object q(Object obj) throws bb7 {
        vb8 vb8VarA;
        int i;
        Object objC;
        long j;
        jb7 jb7Var;
        String str;
        long j2;
        int i2;
        Object objC2;
        c38 c38Var;
        g38 g38Var;
        int i3 = 0;
        switch (this.i0) {
            case 0:
                long j3 = this.j0;
                fc5 fc5Var = (fc5) this.o0;
                String str2 = fc5Var.a;
                jm1 jm1Var = jm1.X;
                byte b = this.l0;
                if (b == 0) {
                    x32.R(obj);
                    vb8VarA = y76.D((PlaybackService) this.n0).a().A();
                    str2.getClass();
                    this.m0 = vb8VarA;
                    i = 1;
                    this.l0 = (byte) 1;
                    objC = vb8VarA.c(str2, this);
                    if (objC != jm1Var) {
                    }
                    return jm1Var;
                }
                if (b != 1) {
                    if (b != 2 && b != 3) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    int i4 = this.k0;
                    x32.R(obj);
                    i = 1;
                    return Boolean.valueOf(i4 == 0 ? i : 0);
                }
                vb8VarA = (vb8) this.m0;
                x32.R(obj);
                objC = obj;
                i = 1;
                xb8 xb8Var = (xb8) objC;
                int i5 = (xb8Var != null ? xb8Var.k : null) == null ? i : 0;
                if (xb8Var != null) {
                    str2.getClass();
                    Long l = i5 != 0 ? new Long(j3) : null;
                    this.m0 = null;
                    this.k0 = i5;
                    this.l0 = (byte) 3;
                    break;
                } else {
                    xb8 xb8VarA = xb8.a(n72.c0(fc5Var), null, null, null, null, null, null, null, false, false, new Long(j3), null, null, false, false, false, 523263);
                    this.m0 = null;
                    this.k0 = i5;
                    this.l0 = (byte) 2;
                    break;
                }
                return Boolean.valueOf(i4 == 0 ? i : 0);
            default:
                jm1 jm1Var2 = jm1.X;
                byte b2 = this.l0;
                if (b2 == 0) {
                    x32.R(obj);
                    i00 i00Var = (i00) this.n0;
                    Base64.Encoder encoder = Base64.getEncoder();
                    Object obj2 = q48.a.get(16000);
                    if (obj2 != null) {
                        int iIntValue = ((Number) obj2).intValue();
                        jd1 jd1Var = new jd1((byte) 3, false);
                        jd1Var.Z = new byte[256];
                        jd1Var.o(-889313920);
                        int i6 = jd1Var.Y;
                        jd1Var.o(0);
                        int i7 = jd1Var.Y;
                        jd1Var.o(0);
                        jd1Var.o(-1810785280);
                        jd1Var.k(12);
                        j = 300000;
                        jd1Var.Y += 12;
                        jd1Var.o(iIntValue << 27);
                        char c = '\b';
                        jd1Var.k(8);
                        jd1Var.Y += 8;
                        jd1Var.o(3840 + i00Var.a);
                        jd1Var.o(8126464);
                        jd1Var.o(1073741824);
                        int i8 = jd1Var.Y;
                        jd1Var.o(0);
                        dg2 dg2Var = p48.j0;
                        dg2Var.getClass();
                        u1 u1Var = new u1(dg2Var, (byte) 0);
                        while (u1Var.hasNext()) {
                            p48 p48Var = (p48) u1Var.next();
                            char c2 = c;
                            List list = (List) i00Var.b.get(p48Var);
                            if (list == null) {
                                list = ge2.X;
                            }
                            if (list.isEmpty()) {
                                c = c2;
                            } else {
                                jd1Var.o(p48Var.ordinal() + 1610809408);
                                int i9 = jd1Var.Y;
                                jd1Var.o(i3);
                                int i10 = jd1Var.Y;
                                char c3 = 4;
                                Iterator it = i81.k1(list, new sp7((byte) 4)).iterator();
                                int i11 = i3;
                                while (it.hasNext()) {
                                    char c4 = c3;
                                    r48 r48Var = (r48) it.next();
                                    int i12 = r48Var.a;
                                    Iterator it2 = it;
                                    if (i12 - i11 >= 255) {
                                        jd1Var.k(1);
                                        byte[] bArr = (byte[]) jd1Var.Z;
                                        int i13 = jd1Var.Y;
                                        jd1Var.Y = i13 + 1;
                                        bArr[i13] = -1;
                                        jd1Var.o(i12);
                                        i11 = i12;
                                    }
                                    int i14 = i12 - i11;
                                    jd1Var.k(1);
                                    byte[] bArr2 = (byte[]) jd1Var.Z;
                                    int i15 = jd1Var.Y;
                                    jd1Var.Y = i15 + 1;
                                    bArr2[i15] = (byte) i14;
                                    int iB = v62.B(r48Var.b, 0, 65535);
                                    jd1Var.k(2);
                                    byte[] bArr3 = (byte[]) jd1Var.Z;
                                    int i16 = jd1Var.Y;
                                    int i17 = i16 + 1;
                                    jd1Var.Y = i17;
                                    bArr3[i16] = (byte) iB;
                                    jd1Var.Y = i16 + 2;
                                    bArr3[i17] = (byte) (iB >>> 8);
                                    int iB2 = v62.B(r48Var.c, 0, 65535);
                                    jd1Var.k(2);
                                    byte[] bArr4 = (byte[]) jd1Var.Z;
                                    int i18 = jd1Var.Y;
                                    int i19 = i18 + 1;
                                    jd1Var.Y = i19;
                                    bArr4[i18] = (byte) iB2;
                                    jd1Var.Y = i18 + 2;
                                    bArr4[i19] = (byte) (iB2 >>> 8);
                                    i11 = i12;
                                    c3 = c4;
                                    it = it2;
                                }
                                jd1Var.p(i9, jd1Var.Y - i10);
                                while (jd1Var.Y % 4 != 0) {
                                    jd1Var.k(1);
                                    byte[] bArr5 = (byte[]) jd1Var.Z;
                                    int i20 = jd1Var.Y;
                                    jd1Var.Y = i20 + 1;
                                    bArr5[i20] = 0;
                                }
                                c = c2;
                                i3 = 0;
                            }
                        }
                        int i21 = jd1Var.Y;
                        int i22 = i21 - 48;
                        jd1Var.p(i7, i22);
                        jd1Var.p(i8, i22);
                        byte[] bArrCopyOf = Arrays.copyOf((byte[]) jd1Var.Z, jd1Var.Y);
                        CRC32 crc32 = new CRC32();
                        int i23 = i6 + 4;
                        crc32.update(bArrCopyOf, i23, i21 - i23);
                        jd1Var.p(i6, (int) crc32.getValue());
                        String strM = u06.m("data:audio/vnd.shazam.sig;base64,", encoder.encodeToString(Arrays.copyOf((byte[]) jd1Var.Z, jd1Var.Y)));
                        g38 g38Var2 = (g38) this.o0;
                        ig5 ig5Var = g38.i;
                        synchronized (g38Var2.h) {
                            try {
                                g76 g76Var = (g76) g38Var2.h.get(strM);
                                if (g76Var == null) {
                                    jb7Var = null;
                                } else if (((Number) g38Var2.b.a()).longValue() - ((Number) g76Var.X).longValue() > 300000) {
                                    g38Var2.h.remove(strM);
                                    jb7Var = null;
                                } else {
                                    jb7Var = (jb7) g76Var.Y;
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                        if (jb7Var != null) {
                            return jb7Var;
                        }
                        str = strM;
                        j2 = 2000;
                        i2 = 1;
                        g38Var = (g38) this.o0;
                        this.m0 = str;
                        this.j0 = j2;
                        this.k0 = i2;
                        this.l0 = (byte) 1;
                        ig5 ig5Var2 = g38.i;
                        if (g38Var.a(this) != jm1Var2) {
                        }
                        return jm1Var2;
                    }
                    qi0.n("the format has no code for 16000 Hz");
                } else {
                    if (b2 == 1) {
                        i2 = this.k0;
                        j2 = this.j0;
                        str = (String) this.m0;
                        x32.R(obj);
                        j = 300000;
                        this.m0 = str;
                        this.j0 = j2;
                        this.k0 = i2;
                        this.l0 = (byte) 2;
                        ig5 ig5Var3 = g38.i;
                        objC2 = ((g38) this.o0).c(str, (((i00) this.n0).a * 1000) / 16000, this);
                        if (objC2 != jm1Var2) {
                        }
                        return jm1Var2;
                    }
                    if (b2 == 2) {
                        i2 = this.k0;
                        j2 = this.j0;
                        str = (String) this.m0;
                        x32.R(obj);
                        objC2 = obj;
                        j = 300000;
                        c38Var = (c38) objC2;
                        if (!(c38Var instanceof b38)) {
                        }
                    } else {
                        if (b2 == 3) {
                            i2 = this.k0;
                            j2 = this.j0;
                            str = (String) this.m0;
                            x32.R(obj);
                            j = 300000;
                            j2 *= 2;
                            i2++;
                            g38Var = (g38) this.o0;
                            this.m0 = str;
                            this.j0 = j2;
                            this.k0 = i2;
                            this.l0 = (byte) 1;
                            ig5 ig5Var22 = g38.i;
                            if (g38Var.a(this) != jm1Var2) {
                                this.m0 = str;
                                this.j0 = j2;
                                this.k0 = i2;
                                this.l0 = (byte) 2;
                                ig5 ig5Var32 = g38.i;
                                objC2 = ((g38) this.o0).c(str, (((i00) this.n0).a * 1000) / 16000, this);
                                if (objC2 != jm1Var2) {
                                    c38Var = (c38) objC2;
                                    if (!(c38Var instanceof b38)) {
                                        if ((c38Var instanceof a38) && i2 < 3) {
                                            v13 v13Var = ((g38) this.o0).c;
                                            Long l2 = new Long(j2);
                                            this.m0 = str;
                                            this.j0 = j2;
                                            this.k0 = i2;
                                            this.l0 = (byte) 3;
                                            break;
                                        } else {
                                            throw new bb7(ab7.Y, "recognition answered HTTP 429");
                                        }
                                    } else {
                                        g38 g38Var3 = (g38) this.o0;
                                        b38 b38Var = (b38) c38Var;
                                        jb7 jb7Var2 = b38Var.a;
                                        ig5 ig5Var4 = g38.i;
                                        synchronized (g38Var3.h) {
                                            try {
                                                long jLongValue = ((Number) g38Var3.b.a()).longValue();
                                                Set setEntrySet = g38Var3.h.entrySet();
                                                setEntrySet.getClass();
                                                Iterator it3 = setEntrySet.iterator();
                                                while (it3.hasNext()) {
                                                    Map.Entry entry = (Map.Entry) it3.next();
                                                    entry.getClass();
                                                    if (jLongValue - ((Number) ((g76) entry.getValue()).X).longValue() > j) {
                                                        it3.remove();
                                                    }
                                                }
                                                while (true) {
                                                    int size = g38Var3.h.size();
                                                    LinkedHashMap linkedHashMap = g38Var3.h;
                                                    if (size >= 20) {
                                                        Set setKeySet = linkedHashMap.keySet();
                                                        setKeySet.getClass();
                                                        linkedHashMap.remove(i81.I0(setKeySet));
                                                    } else {
                                                        linkedHashMap.put(str, new g76(Long.valueOf(jLongValue), jb7Var2));
                                                    }
                                                }
                                            } catch (Throwable th2) {
                                                throw th2;
                                            }
                                        }
                                        return b38Var.a;
                                    }
                                }
                            }
                            return jm1Var2;
                        }
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                    }
                }
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sg6(i00 i00Var, g38 g38Var, ek1 ek1Var) {
        super(2, ek1Var);
        this.n0 = i00Var;
        this.o0 = g38Var;
    }
}
