package defpackage;

import android.graphics.Bitmap;
import android.os.SystemClock;
import android.util.Log;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ey4 extends vt8 implements v13 {
    public final /* synthetic */ byte i0 = 1;
    public long j0;
    public byte k0;
    public /* synthetic */ Object l0;
    public Object m0;
    public Object n0;
    public final /* synthetic */ Object o0;
    public final /* synthetic */ Object p0;
    public final /* synthetic */ Object q0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ey4(zx4 zx4Var, ad7 ad7Var, v13 v13Var, HashMap map, ad7 ad7Var2, ek1 ek1Var) {
        super(2, ek1Var);
        this.m0 = zx4Var;
        this.n0 = ad7Var;
        this.p0 = v13Var;
        this.q0 = map;
        this.o0 = ad7Var2;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        im1 im1Var = (im1) obj;
        ek1 ek1Var = (ek1) obj2;
        switch (b) {
        }
        return ((ey4) o(ek1Var, im1Var)).q(dj9Var);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        byte b = this.i0;
        Object obj2 = this.q0;
        Object obj3 = this.p0;
        Object obj4 = this.o0;
        switch (b) {
            case 0:
                ey4 ey4Var = new ey4((zx4) this.m0, (ad7) this.n0, (v13) obj3, (HashMap) obj2, (ad7) obj4, ek1Var);
                ey4Var.l0 = obj;
                return ey4Var;
            default:
                ey4 ey4Var2 = new ey4((it6) obj4, (hc6) obj3, (Bitmap) obj2, ek1Var);
                ey4Var2.l0 = obj;
                return ey4Var2;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:102:0x0289, code lost:
    
        if (r0 == r7) goto L103;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x0161, code lost:
    
        if (defpackage.rr5.x0(r4, r6, r38) == r8) goto L82;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x01a4, code lost:
    
        if (r0 == r8) goto L82;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0265  */
    /* JADX WARN: Removed duplicated region for block: B:101:0x026f  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x038a  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x017b A[PHI: r0 r2 r13 r20
      0x017b: PHI (r0v86 android.graphics.Bitmap) = (r0v85 android.graphics.Bitmap), (r0v108 android.graphics.Bitmap) binds: [B:76:0x0178, B:12:0x0034] A[DONT_GENERATE, DONT_INLINE]
      0x017b: PHI (r2v76 long) = (r2v75 long), (r2v89 long) binds: [B:76:0x0178, B:12:0x0034] A[DONT_GENERATE, DONT_INLINE]
      0x017b: PHI (r13v24 ek1) = (r13v31 ek1), (r13v30 ek1) binds: [B:76:0x0178, B:12:0x0034] A[DONT_GENERATE, DONT_INLINE]
      0x017b: PHI (r20v16 dj9) = (r20v15 dj9), (r20v24 dj9) binds: [B:76:0x0178, B:12:0x0034] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x025d A[PHI: r3 r4 r5 r8
      0x025d: PHI (r3v1 byte) = (r3v2 byte), (r3v0 byte) binds: [B:96:0x025a, B:93:0x0241] A[DONT_GENERATE, DONT_INLINE]
      0x025d: PHI (r4v2 ek1) = (r4v4 ek1), (r4v0 ek1) binds: [B:96:0x025a, B:93:0x0241] A[DONT_GENERATE, DONT_INLINE]
      0x025d: PHI (r5v1 byte) = (r5v2 byte), (r5v0 byte) binds: [B:96:0x025a, B:93:0x0241] A[DONT_GENERATE, DONT_INLINE]
      0x025d: PHI (r8v1 long) = (r8v2 long), (r8v5 long) binds: [B:96:0x025a, B:93:0x0241] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Type inference failed for: r0v110 */
    /* JADX WARN: Type inference failed for: r0v113 */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v13, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v53 */
    /* JADX WARN: Type inference failed for: r0v54, types: [c44] */
    /* JADX WARN: Type inference failed for: r0v71 */
    /* JADX WARN: Type inference failed for: r0v72, types: [dr1] */
    /* JADX WARN: Type inference failed for: r0v84, types: [dr1] */
    /* JADX WARN: Type inference failed for: r12v18 */
    /* JADX WARN: Type inference failed for: r12v5 */
    /* JADX WARN: Type inference failed for: r12v6, types: [x34] */
    /* JADX WARN: Type inference failed for: r13v19, types: [ek1, hc6, java.lang.Float, java.lang.Object, java.util.concurrent.CancellationException] */
    /* JADX WARN: Type inference failed for: r13v3 */
    /* JADX WARN: Type inference failed for: r13v34 */
    /* JADX WARN: Type inference failed for: r13v35 */
    /* JADX WARN: Type inference failed for: r13v38 */
    /* JADX WARN: Type inference failed for: r13v4, types: [c44] */
    /* JADX WARN: Type inference failed for: r14v21 */
    /* JADX WARN: Type inference failed for: r14v22 */
    /* JADX WARN: Type inference failed for: r14v3 */
    /* JADX WARN: Type inference failed for: r14v4, types: [c44] */
    /* JADX WARN: Type inference failed for: r14v6, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r14v7 */
    /* JADX WARN: Type inference failed for: r15v11 */
    /* JADX WARN: Type inference failed for: r15v4 */
    /* JADX WARN: Type inference failed for: r15v5, types: [w24] */
    /* JADX WARN: Type inference failed for: r2v10, types: [c44] */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14, types: [c44] */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v20, types: [w24] */
    /* JADX WARN: Type inference failed for: r2v45, types: [boolean] */
    /* JADX WARN: Type inference failed for: r2v50, types: [p34, u24] */
    /* JADX WARN: Type inference failed for: r2v61, types: [t14] */
    /* JADX WARN: Type inference failed for: r2v63, types: [it6] */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r2v92 */
    /* JADX WARN: Type inference failed for: r2v93 */
    /* JADX WARN: Type inference failed for: r2v94 */
    /* JADX WARN: Type inference failed for: r2v95 */
    /* JADX WARN: Type inference failed for: r2v97 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:102:0x0289 -> B:104:0x028e). Please report as a decompilation issue!!! */
    @Override // defpackage.t90
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object q(Object obj) {
        long jCurrentTimeMillis;
        String str;
        ?? r0;
        Object tg7Var;
        Integer numE;
        String strA;
        ArrayList arrayList;
        byte b;
        String strA2;
        Integer numE2;
        Object tg7Var2;
        long jUptimeMillis;
        yi8 yi8VarY;
        dj9 dj9Var;
        px1 px1Var;
        as asVar;
        long j;
        Object objX0;
        ?? r02;
        ?? r13;
        ?? r2;
        Bitmap bitmap;
        long j2;
        it6 it6Var;
        Object objX02;
        byte b2 = 0;
        ek1 ek1Var = null;
        byte b3 = 1;
        switch (this.i0) {
            case 0:
                im1 im1Var = (im1) this.l0;
                jm1 jm1Var = jm1.X;
                byte b4 = this.k0;
                if (b4 == 0) {
                    x32.R(obj);
                    jCurrentTimeMillis = System.currentTimeMillis();
                    this.l0 = im1Var;
                    this.j0 = jCurrentTimeMillis;
                    this.k0 = b3;
                    if (s38.z0(400L, this) != jm1Var) {
                    }
                    return jm1Var;
                }
                if (b4 != 1) {
                    if (b4 != 2) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    jCurrentTimeMillis = this.j0;
                    x32.R(obj);
                    Object objX03 = obj;
                    String str2 = (String) objX03;
                    if (str2 != null) {
                        fy4 fy4Var = fy4.a;
                        if (str2.equals("null") || rp8.e0(str2)) {
                            r0 = ek1Var;
                        } else {
                            try {
                            } catch (Throwable th) {
                                tg7Var2 = new tg7(th);
                            }
                            h34 h34VarD = fy4.b.d(str2);
                            ?? r03 = h34VarD instanceof c44 ? (c44) h34VarD : ek1Var;
                            tg7Var2 = r03 != 0 ? r03.a() : ek1Var;
                            boolean z = tg7Var2 instanceof tg7;
                            Object obj2 = tg7Var2;
                            if (z) {
                                obj2 = ek1Var;
                            }
                            r0 = (String) obj2;
                        }
                        if (r0 != 0) {
                            try {
                            } catch (Throwable th2) {
                                tg7Var = new tg7(th2);
                            }
                            Object objD = fy4.b.d(r0);
                            tg7Var = objD instanceof x34 ? (x34) objD : ek1Var;
                            boolean z2 = tg7Var instanceof tg7;
                            Object obj3 = tg7Var;
                            if (z2) {
                                obj3 = ek1Var;
                            }
                            x34 x34Var = (x34) obj3;
                            if (x34Var != null) {
                                Object obj4 = x34Var.get("total");
                                ?? r22 = obj4 instanceof c44 ? (c44) obj4 : ek1Var;
                                if (r22 != 0 && (numE2 = i34.e(r22)) != null) {
                                    ((ad7) this.o0).X = new Integer(numE2.intValue());
                                }
                                Object obj5 = x34Var.get("grid");
                                ?? r23 = obj5 instanceof c44 ? (c44) obj5 : ek1Var;
                                if ((r23 != 0 ? tt3.o0(i34.d(r23), Boolean.TRUE) : b2) != 0) {
                                    jCurrentTimeMillis = System.currentTimeMillis();
                                    Object obj6 = x34Var.get("rows");
                                    ?? r24 = obj6 instanceof w24 ? (w24) obj6 : ek1Var;
                                    if (r24 != 0) {
                                        HashMap map = (HashMap) this.q0;
                                        for (h34 h34Var : r24.X) {
                                            ?? r12 = h34Var instanceof x34 ? (x34) h34Var : ek1Var;
                                            if (r12 == 0) {
                                                b = b3;
                                            } else {
                                                Object obj7 = r12.get("n");
                                                ?? r132 = obj7 instanceof c44 ? (c44) obj7 : ek1Var;
                                                if (r132 != 0 && (numE = i34.e(r132)) != null) {
                                                    int iIntValue = numE.intValue();
                                                    Object obj8 = r12.get("t");
                                                    ?? r14 = obj8 instanceof c44 ? (c44) obj8 : ek1Var;
                                                    if (r14 != 0 && (strA = r14.a()) != null) {
                                                        boolean zE0 = rp8.e0(strA);
                                                        ?? r142 = strA;
                                                        if (zE0) {
                                                            r142 = ek1Var;
                                                        }
                                                        if (r142 != 0) {
                                                            Object obj9 = r12.get("a");
                                                            ?? r15 = obj9 instanceof w24 ? (w24) obj9 : ek1Var;
                                                            if (r15 != 0) {
                                                                arrayList = new ArrayList();
                                                                for (h34 h34Var2 : r15.X) {
                                                                    byte b5 = b3;
                                                                    c44 c44Var = h34Var2 instanceof c44 ? (c44) h34Var2 : null;
                                                                    if (c44Var == null || (strA2 = c44Var.a()) == null || rp8.e0(strA2)) {
                                                                        strA2 = null;
                                                                    }
                                                                    if (strA2 != null) {
                                                                        arrayList.add(strA2);
                                                                    }
                                                                    b3 = b5;
                                                                }
                                                            } else {
                                                                arrayList = null;
                                                            }
                                                            b = b3;
                                                            List list = arrayList;
                                                            if (arrayList == null) {
                                                                list = ge2.X;
                                                            }
                                                            Integer num = new Integer(iIntValue);
                                                            Object obj10 = r12.get("d");
                                                            c44 c44Var2 = obj10 instanceof c44 ? (c44) obj10 : null;
                                                            map.put(num, new ay4(iIntValue, r142, list, c44Var2 != null ? i34.e(c44Var2) : null));
                                                        }
                                                    }
                                                }
                                            }
                                            b3 = b;
                                            ek1Var = null;
                                        }
                                    }
                                    byte b6 = b3;
                                    ((v13) this.p0).l(new Integer(((HashMap) this.q0).size()), ((ad7) this.o0).X);
                                    Integer num2 = (Integer) ((ad7) this.o0).X;
                                    if (num2 != null && ((HashMap) this.q0).size() >= num2.intValue()) {
                                        return Boolean.TRUE;
                                    }
                                    Object obj11 = x34Var.get("scroller");
                                    c44 c44Var3 = obj11 instanceof c44 ? (c44) obj11 : null;
                                    if (c44Var3 != null ? tt3.o0(i34.d(c44Var3), Boolean.FALSE) : false) {
                                        if (((HashMap) this.q0).isEmpty()) {
                                            ((ad7) this.n0).X = "No scrolling area was found on the page.";
                                        }
                                        return Boolean.valueOf(!((HashMap) this.q0).isEmpty());
                                    }
                                    Object obj12 = x34Var.get("done");
                                    c44 c44Var4 = obj12 instanceof c44 ? (c44) obj12 : null;
                                    if (c44Var4 != null ? tt3.o0(i34.d(c44Var4), Boolean.TRUE) : false) {
                                        return Boolean.TRUE;
                                    }
                                    b3 = b6;
                                    b2 = 0;
                                    ek1Var = null;
                                } else if (((zx4) this.m0).d && System.currentTimeMillis() - jCurrentTimeMillis > 15000) {
                                    ((ad7) this.n0).X = "The page layout changed: no song table was found.";
                                    return Boolean.FALSE;
                                }
                            }
                        }
                    }
                    this.l0 = im1Var;
                    this.j0 = jCurrentTimeMillis;
                    this.k0 = b3;
                    if (s38.z0(400L, this) != jm1Var) {
                        str = ((zx4) this.m0).c;
                        if (str == null) {
                            ((ad7) this.n0).X = str;
                            return Boolean.FALSE;
                        }
                        px1 px1Var2 = w32.a;
                        q83 q83Var = q55.a;
                        j9 j9Var = new j9((zx4) this.m0, ek1Var, (byte) 22);
                        this.l0 = im1Var;
                        this.j0 = jCurrentTimeMillis;
                        this.k0 = (byte) 2;
                        objX03 = rr5.x0(q83Var, j9Var, this);
                        break;
                    }
                    return jm1Var;
                }
                jCurrentTimeMillis = this.j0;
                x32.R(obj);
                str = ((zx4) this.m0).c;
                if (str == null) {
                }
                break;
            default:
                dj9 dj9Var2 = dj9.a;
                im1 im1Var2 = (im1) this.l0;
                jm1 jm1Var2 = jm1.X;
                byte b7 = this.k0;
                ek1 ek1Var2 = null;
                ek1 ek1Var3 = null;
                ek1 ek1Var4 = null;
                ek1Var2 = null;
                ek1Var2 = null;
                ek1Var2 = null;
                ek1Var2 = null;
                if (b7 == 0) {
                    x32.R(obj);
                    jUptimeMillis = SystemClock.uptimeMillis();
                    yi8VarY = rr5.Y(im1Var2, null, null, new qs6((it6) this.o0, ek1Var2, b3), 3);
                    try {
                        px1Var = w32.a;
                        try {
                            try {
                                dj9Var = dj9Var2;
                                j = jUptimeMillis;
                            } catch (CancellationException unused) {
                                dj9Var = dj9Var2;
                                j = jUptimeMillis;
                            } catch (Throwable th3) {
                                th = th3;
                                dj9Var = dj9Var2;
                                j = jUptimeMillis;
                            }
                        } catch (CancellationException unused2) {
                            dj9Var = dj9Var2;
                            ek1Var2 = null;
                        } catch (Throwable th4) {
                            th = th4;
                            dj9Var = dj9Var2;
                            ek1Var2 = null;
                        }
                    } catch (CancellationException unused3) {
                        dj9Var = dj9Var2;
                    } catch (Throwable th5) {
                        th = th5;
                        dj9Var = dj9Var2;
                    }
                    try {
                        asVar = new as((it6) this.o0, (Bitmap) this.q0, (hc6) this.p0, ek1Var2, (byte) 29);
                        ek1Var2 = null;
                    } catch (CancellationException unused4) {
                        ek1Var2 = null;
                        jUptimeMillis = j;
                        r02 = ek1Var2;
                        r2 = yi8VarY;
                        r13 = ek1Var2;
                        r2.j(r13);
                        ((it6) this.o0).a0(r13);
                        ((it6) this.o0).b0 = r13;
                        if (!((hc6) this.p0).a) {
                        }
                        return dj9Var;
                    } catch (Throwable th6) {
                        th = th6;
                        ek1Var2 = null;
                        jUptimeMillis = j;
                        Log.w("AuvalysPoster", "cut-out failed", th);
                        r02 = ek1Var2;
                        r2 = yi8VarY;
                        r13 = ek1Var2;
                        r2.j(r13);
                        ((it6) this.o0).a0(r13);
                        ((it6) this.o0).b0 = r13;
                        if (!((hc6) this.p0).a) {
                        }
                        return dj9Var;
                    }
                    try {
                        this.l0 = null;
                        this.m0 = yi8VarY;
                        this.j0 = j;
                        this.k0 = (byte) 1;
                        objX0 = rr5.x0(px1Var, asVar, this);
                    } catch (CancellationException unused5) {
                        jUptimeMillis = j;
                        r02 = ek1Var2;
                        r2 = yi8VarY;
                        r13 = ek1Var2;
                        r2.j(r13);
                        ((it6) this.o0).a0(r13);
                        ((it6) this.o0).b0 = r13;
                        if (!((hc6) this.p0).a) {
                        }
                        return dj9Var;
                    } catch (Throwable th7) {
                        th = th7;
                        jUptimeMillis = j;
                        Log.w("AuvalysPoster", "cut-out failed", th);
                        r02 = ek1Var2;
                        r2 = yi8VarY;
                        r13 = ek1Var2;
                        r2.j(r13);
                        ((it6) this.o0).a0(r13);
                        ((it6) this.o0).b0 = r13;
                        if (!((hc6) this.p0).a) {
                        }
                        return dj9Var;
                    }
                    if (objX0 != jm1Var2) {
                        jUptimeMillis = j;
                        yi8VarY = yi8VarY;
                        ek1Var2 = ek1Var2;
                        r02 = (dr1) objX0;
                        r2 = yi8VarY;
                        r13 = ek1Var2;
                        r2.j(r13);
                        ((it6) this.o0).a0(r13);
                        ((it6) this.o0).b0 = r13;
                        if (!((hc6) this.p0).a) {
                        }
                    }
                    return jm1Var2;
                }
                if (b7 == 1) {
                    jUptimeMillis = this.j0;
                    yi8VarY = (yi8) this.m0;
                    try {
                        x32.R(obj);
                        objX0 = obj;
                        dj9Var = dj9Var2;
                        yi8VarY = yi8VarY;
                    } catch (CancellationException unused6) {
                        dj9Var = dj9Var2;
                        r02 = ek1Var2;
                        r2 = yi8VarY;
                        r13 = ek1Var2;
                        r2.j(r13);
                        ((it6) this.o0).a0(r13);
                        ((it6) this.o0).b0 = r13;
                        if (!((hc6) this.p0).a) {
                        }
                        return dj9Var;
                    } catch (Throwable th8) {
                        th = th8;
                        dj9Var = dj9Var2;
                        Log.w("AuvalysPoster", "cut-out failed", th);
                        r02 = ek1Var2;
                        r2 = yi8VarY;
                        r13 = ek1Var2;
                        r2.j(r13);
                        ((it6) this.o0).a0(r13);
                        ((it6) this.o0).b0 = r13;
                        if (!((hc6) this.p0).a) {
                        }
                        return dj9Var;
                    }
                    try {
                        r02 = (dr1) objX0;
                        r2 = yi8VarY;
                        r13 = ek1Var2;
                    } catch (CancellationException unused7) {
                        r02 = ek1Var2;
                        r2 = yi8VarY;
                        r13 = ek1Var2;
                        r2.j(r13);
                        ((it6) this.o0).a0(r13);
                        ((it6) this.o0).b0 = r13;
                        if (!((hc6) this.p0).a) {
                        }
                        return dj9Var;
                    } catch (Throwable th9) {
                        th = th9;
                        Log.w("AuvalysPoster", "cut-out failed", th);
                        r02 = ek1Var2;
                        r2 = yi8VarY;
                        r13 = ek1Var2;
                        r2.j(r13);
                        ((it6) this.o0).a0(r13);
                        ((it6) this.o0).b0 = r13;
                        if (!((hc6) this.p0).a) {
                        }
                        return dj9Var;
                    }
                    r2.j(r13);
                    ((it6) this.o0).a0(r13);
                    ((it6) this.o0).b0 = r13;
                    if (!((hc6) this.p0).a) {
                        Bitmap bitmap2 = r02 != null ? r02.a : r13;
                        it6 it6Var2 = (it6) this.o0;
                        if (bitmap2 == null) {
                            f28 f28Var = it6Var2.E;
                            cr1 cr1Var = r13;
                            if (r02 != null) {
                                cr1Var = r02.b;
                            }
                            f28Var.i(new Integer(it6.l(cr1Var, false)));
                        } else if (it6Var2.L == ((Bitmap) this.q0)) {
                            Log.i("AuvalysPoster", "cut-out took " + (SystemClock.uptimeMillis() - jUptimeMillis) + " ms");
                            mr6 mr6Var = ((it6) this.o0).c;
                            if (mr6Var != null) {
                                px1 px1Var3 = w32.a;
                                mw1 mw1Var = mw1.Z;
                                ct6 ct6Var = new ct6(bitmap2, mr6Var, r13, b2);
                                this.l0 = r13;
                                this.m0 = r13;
                                this.n0 = bitmap2;
                                this.j0 = jUptimeMillis;
                                this.k0 = (byte) 2;
                                break;
                            }
                            bitmap = bitmap2;
                            j2 = jUptimeMillis;
                            ek1Var4 = r13;
                            it6Var = (it6) this.o0;
                            this.l0 = ek1Var4;
                            this.m0 = ek1Var4;
                            this.n0 = bitmap;
                            this.j0 = j2;
                            this.k0 = (byte) 3;
                            ek1Var3 = ek1Var4;
                            if (it6Var.g(bitmap, this) != jm1Var2) {
                            }
                            return jm1Var2;
                        }
                    }
                } else {
                    if (b7 == 2) {
                        j2 = this.j0;
                        bitmap = (Bitmap) this.n0;
                        x32.R(obj);
                        dj9Var = dj9Var2;
                        it6Var = (it6) this.o0;
                        this.l0 = ek1Var4;
                        this.m0 = ek1Var4;
                        this.n0 = bitmap;
                        this.j0 = j2;
                        this.k0 = (byte) 3;
                        ek1Var3 = ek1Var4;
                        if (it6Var.g(bitmap, this) != jm1Var2) {
                            if (!((it6) this.o0).s().e.m) {
                            }
                            ((it6) this.o0).b0(true);
                            ((it6) this.o0).R();
                        }
                        return jm1Var2;
                    }
                    if (b7 == 3) {
                        j2 = this.j0;
                        bitmap = (Bitmap) this.n0;
                        x32.R(obj);
                        dj9Var = dj9Var2;
                        if (!((it6) this.o0).s().e.m) {
                            px1 px1Var4 = w32.a;
                            ls6 ls6Var = new ls6((Bitmap) this.q0, bitmap, ek1Var3, (byte) 2);
                            this.l0 = ek1Var3;
                            this.m0 = ek1Var3;
                            this.n0 = ek1Var3;
                            this.j0 = j2;
                            this.k0 = (byte) 4;
                            objX02 = rr5.x0(px1Var4, ls6Var, this);
                            break;
                        }
                        ((it6) this.o0).b0(true);
                        ((it6) this.o0).R();
                    } else {
                        if (b7 != 4) {
                            qi0.p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        x32.R(obj);
                        objX02 = obj;
                        dj9Var = dj9Var2;
                        float fA = 90.0f - (v62.A(((Number) objX02).floatValue() / 0.15f, -1.0f, 1.0f) * 50.0f);
                        it6 it6Var3 = (it6) this.o0;
                        it6Var3.c0(fp6.a(it6Var3.s(), null, null, null, null, c53.a(((it6) this.o0).s().e, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, fA, null, 7167), null, 0.0f, null, null, null, null, null, 0, null, null, 32751));
                        ((it6) this.o0).H();
                        ((it6) this.o0).b0(true);
                        ((it6) this.o0).R();
                    }
                }
                return dj9Var;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ey4(it6 it6Var, hc6 hc6Var, Bitmap bitmap, ek1 ek1Var) {
        super(2, ek1Var);
        this.o0 = it6Var;
        this.p0 = hc6Var;
        this.q0 = bitmap;
    }
}
