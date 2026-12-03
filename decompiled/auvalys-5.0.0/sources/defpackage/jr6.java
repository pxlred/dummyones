package defpackage;

import android.graphics.Camera;
import android.graphics.Matrix;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class jr6 extends sg7 implements v13 {
    public rn6 Z;
    public tp6 h0;
    public ad7 i0;
    public long j0;
    public int k0;
    public int l0;
    public byte m0;
    public /* synthetic */ Object n0;
    public final /* synthetic */ it6 o0;
    public final /* synthetic */ float p0;
    public final /* synthetic */ float q0;
    public final /* synthetic */ float r0;
    public final /* synthetic */ float s0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jr6(it6 it6Var, float f, float f2, float f3, float f4, ek1 ek1Var) {
        super(2, ek1Var);
        this.o0 = it6Var;
        this.p0 = f;
        this.q0 = f2;
        this.r0 = f3;
        this.s0 = f4;
    }

    public static final long s(float f, float f2, float f3, long j) {
        float fIntBitsToFloat = (Float.intBitsToFloat((int) (j >> 32)) - f) / f2;
        float fIntBitsToFloat2 = (Float.intBitsToFloat((int) (j & 4294967295L)) - f3) / f2;
        return (Float.floatToRawIntBits(fIntBitsToFloat) << 32) | (Float.floatToRawIntBits(fIntBitsToFloat2) & 4294967295L);
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        return ((jr6) o((ek1) obj2, (bu8) obj)).q(dj9.a);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        jr6 jr6Var = new jr6(this.o0, this.p0, this.q0, this.r0, this.s0, ek1Var);
        jr6Var.n0 = obj;
        return jr6Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x006c, code lost:
    
        if (r10 == r5) goto L92;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x02f4, code lost:
    
        if (r3 == r5) goto L92;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x02f6, code lost:
    
        return r5;
     */
    /* JADX WARN: Path cross not found for [B:19:0x008e, B:33:0x011a], limit reached: 258 */
    /* JADX WARN: Path cross not found for [B:35:0x0125, B:31:0x010e], limit reached: 258 */
    /* JADX WARN: Path cross not found for [B:69:0x024c, B:83:0x02a6], limit reached: 258 */
    /* JADX WARN: Removed duplicated region for block: B:192:0x07a9 A[LOOP:4: B:190:0x07a3->B:192:0x07a9, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:256:0x01e1 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x01b3  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x01e7  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x01f0  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:91:0x02f4 -> B:93:0x02f7). Please report as a decompilation issue!!! */
    @Override // defpackage.t90
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object q(Object obj) {
        char c;
        long j;
        int i;
        boolean z;
        Object objB;
        bu8 bu8Var;
        pp6 pp6Var;
        qp6 qp6Var;
        Object next;
        pp6 pp6Var2;
        tp6 op6Var;
        Iterator it;
        ListIterator listIterator;
        Object objPrevious;
        w69 w69Var;
        Object objPrevious2;
        tp6 tp6Var;
        ad7 ad7Var;
        rn6 rn6Var;
        int i2;
        int i3;
        long j2;
        float f;
        Object next2;
        Object objD;
        xr6 xr6VarB;
        float f2;
        float f3;
        long j3;
        qp6 qp6Var2;
        pp6 pp6Var3;
        xc7 xc7Var;
        xc7 xc7Var2;
        Iterator it2;
        jr6 jr6Var = this;
        bu8 bu8Var2 = (bu8) jr6Var.n0;
        byte b = jr6Var.m0;
        pp6 pp6Var4 = pp6.a;
        qp6 qp6Var3 = qp6.a;
        float f4 = jr6Var.s0;
        float f5 = jr6Var.r0;
        float f6 = jr6Var.q0;
        it6 it6Var = jr6Var.o0;
        jm1 jm1Var = jm1.X;
        if (b == 0) {
            c = ' ';
            j = 4294967295L;
            i = 0;
            x32.R(obj);
            jr6Var.n0 = bu8Var2;
            z = true;
            jr6Var.m0 = (byte) 1;
            objB = ly8.b(bu8Var2, jr6Var, 2);
        } else if (b == 1) {
            c = ' ';
            j = 4294967295L;
            i = 0;
            x32.R(obj);
            objB = obj;
            z = true;
        } else {
            if (b != 2) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i2 = jr6Var.l0;
            c = ' ';
            i3 = jr6Var.k0;
            j = 4294967295L;
            j2 = jr6Var.j0;
            i = 0;
            ad7Var = jr6Var.i0;
            tp6Var = jr6Var.h0;
            rn6Var = jr6Var.Z;
            x32.R(obj);
            pp6Var2 = pp6Var4;
            qp6Var = qp6Var3;
            objD = obj;
            jn6 jn6Var = (jn6) objD;
            List list = jn6Var.a;
            bu8 bu8Var3 = bu8Var2;
            ArrayList arrayList = new ArrayList();
            Iterator it3 = list.iterator();
            while (it3.hasNext()) {
                int i4 = i2;
                Object next3 = it3.next();
                Iterator it4 = it3;
                if (((rn6) next3).d) {
                    arrayList.add(next3);
                }
                i2 = i4;
                it3 = it4;
            }
            int i5 = i2;
            if (arrayList.isEmpty()) {
                if (i3 != 0) {
                    it6Var.n();
                } else {
                    it6Var.getClass();
                    tp6Var.getClass();
                    boolean z2 = tp6Var instanceof np6;
                    hu7 hu7Var = hu7.a;
                    lu7 gu7Var = z2 ? new gu7(((np6) tp6Var).a) : tp6Var instanceof rp6 ? new iu7(((rp6) tp6Var).a) : tp6Var instanceof sp6 ? new ju7(((sp6) tp6Var).a) : tp6Var instanceof op6 ? ((op6) tp6Var).a : hu7Var;
                    if (gu7Var.equals(it6Var.A()) || gu7Var.equals(hu7Var)) {
                        it6Var.i0(hu7Var);
                    } else {
                        it6Var.i0(gu7Var);
                        if (gu7Var instanceof gu7) {
                            xr6VarB = xr6.Y;
                        } else if (gu7Var instanceof iu7) {
                            xr6VarB = xr6.k0;
                        } else if (gu7Var instanceof ju7) {
                            xr6VarB = xr6.j0;
                        } else {
                            if (!gu7Var.equals(hu7Var)) {
                                k91.d();
                                return null;
                            }
                            xr6VarB = it6Var.B();
                        }
                        xr6VarB.getClass();
                        it6Var.i.setValue(xr6VarB);
                    }
                }
                if (it6Var.y) {
                    it6Var.y = false;
                    it6Var.Y();
                }
                return dj9.a;
            }
            int iG0 = r65.g0(j81.r0(arrayList, 10));
            if (iG0 < 16) {
                iG0 = 16;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap(iG0);
            int size = arrayList.size();
            jm1 jm1Var2 = jm1Var;
            int i6 = i;
            while (i6 < size) {
                ArrayList arrayList2 = arrayList;
                rn6 rn6Var2 = (rn6) arrayList.get(i6);
                linkedHashMap.put(new qn6(rn6Var2.a), new dy5(rn6Var2.c));
                size = size;
                arrayList = arrayList2;
                i6++;
                i3 = i3;
            }
            int i7 = i3;
            if (arrayList.size() >= 2) {
                i5 = 1;
            }
            LinkedHashSet<qn6> linkedHashSetN0 = i81.N0(linkedHashMap.keySet(), ((Map) ad7Var.X).keySet());
            if (linkedHashSetN0.isEmpty()) {
                f2 = f4;
                f3 = f5;
                j3 = j2;
            } else {
                long j4 = rn6Var.c;
                long j5 = rn6Var.a;
                j3 = j2;
                float fIntBitsToFloat = Float.intBitsToFloat((int) (j4 >> c));
                dy5 dy5Var = (dy5) linkedHashMap.get(new qn6(j5));
                float fIntBitsToFloat2 = fIntBitsToFloat - Float.intBitsToFloat((int) (dy5Var != null ? dy5Var.a >> c : j4 >> c));
                float fIntBitsToFloat3 = Float.intBitsToFloat((int) (j4 & j));
                float fHypot = (float) Math.hypot(fIntBitsToFloat2, fIntBitsToFloat3 - (((dy5) linkedHashMap.get(new qn6(j5))) != null ? Float.intBitsToFloat((int) (r4.a & j)) : Float.intBitsToFloat(r11)));
                if (i7 == 0 && (fHypot > jr6Var.p0 || i5 != 0)) {
                    i7 = 1;
                }
                if (i7 != 0) {
                    ArrayList arrayList3 = new ArrayList(j81.r0(linkedHashSetN0, 10));
                    for (qn6 qn6Var : linkedHashSetN0) {
                        long j6 = qn6Var.a;
                        arrayList3.add(new dy5(s(f6, f5, f4, ((dy5) q65.h0(qn6Var, (Map) ad7Var.X)).a)));
                    }
                    ArrayList arrayList4 = new ArrayList(j81.r0(linkedHashSetN0, 10));
                    for (qn6 qn6Var2 : linkedHashSetN0) {
                        long j7 = qn6Var2.a;
                        arrayList4.add(new dy5(s(f6, f5, f4, ((dy5) q65.h0(qn6Var2, linkedHashMap)).a)));
                    }
                    it6Var.getClass();
                    tp6Var.getClass();
                    if (arrayList3.isEmpty()) {
                        f2 = f4;
                        f3 = f5;
                    } else {
                        ArrayList arrayList5 = new ArrayList(j81.r0(arrayList4, 10));
                        int size2 = arrayList4.size();
                        int i8 = i;
                        while (i8 < size2) {
                            Object obj2 = arrayList4.get(i8);
                            i8++;
                            arrayList5.add(Float.valueOf(Float.intBitsToFloat((int) (((dy5) obj2).a >> c))));
                            f4 = f4;
                            f5 = f5;
                        }
                        f2 = f4;
                        f3 = f5;
                        float fB0 = (float) i81.B0(arrayList5);
                        ArrayList arrayList6 = new ArrayList(j81.r0(arrayList3, 10));
                        int size3 = arrayList3.size();
                        int i9 = i;
                        while (i9 < size3) {
                            Object obj3 = arrayList3.get(i9);
                            i9++;
                            arrayList6.add(Float.valueOf(Float.intBitsToFloat((int) (((dy5) obj3).a >> c))));
                        }
                        float fB02 = fB0 - ((float) i81.B0(arrayList6));
                        ArrayList arrayList7 = new ArrayList(j81.r0(arrayList4, 10));
                        int size4 = arrayList4.size();
                        int i10 = i;
                        while (i10 < size4) {
                            Object obj4 = arrayList4.get(i10);
                            i10++;
                            arrayList7.add(Float.valueOf(Float.intBitsToFloat((int) (((dy5) obj4).a & j))));
                        }
                        float fB03 = (float) i81.B0(arrayList7);
                        ArrayList arrayList8 = new ArrayList(j81.r0(arrayList3, 10));
                        int size5 = arrayList3.size();
                        int i11 = i;
                        while (i11 < size5) {
                            Object obj5 = arrayList3.get(i11);
                            i11++;
                            arrayList8.add(Float.valueOf(Float.intBitsToFloat((int) (((dy5) obj5).a & j))));
                        }
                        float fB04 = fB03 - ((float) i81.B0(arrayList8));
                        xc7 xc7Var3 = new xc7();
                        xc7Var3.X = 1.0f;
                        xc7 xc7Var4 = new xc7();
                        if (arrayList3.size() < 2 || arrayList4.size() < 2) {
                            xc7Var = xc7Var3;
                            xc7Var2 = xc7Var4;
                        } else {
                            float fHypot2 = (float) Math.hypot(Float.intBitsToFloat((int) (((dy5) arrayList3.get(1)).a >> c)) - Float.intBitsToFloat((int) (((dy5) arrayList3.get(i)).a >> c)), Float.intBitsToFloat((int) (((dy5) arrayList3.get(1)).a & j)) - Float.intBitsToFloat((int) (((dy5) arrayList3.get(0)).a & j)));
                            float fHypot3 = (float) Math.hypot(Float.intBitsToFloat((int) (((dy5) arrayList4.get(1)).a >> c)) - Float.intBitsToFloat((int) (((dy5) arrayList4.get(0)).a >> c)), Float.intBitsToFloat((int) (((dy5) arrayList4.get(1)).a & j)) - Float.intBitsToFloat((int) (((dy5) arrayList4.get(0)).a & j)));
                            if (fHypot2 > 1.0f) {
                                xc7Var3.X = fHypot3 / fHypot2;
                            }
                            xc7Var = xc7Var3;
                            xc7Var2 = xc7Var4;
                            xc7Var2.X = (float) Math.toDegrees(((float) Math.atan2(Float.intBitsToFloat((int) (((dy5) arrayList4.get(1)).a & j)) - Float.intBitsToFloat((int) (((dy5) arrayList4.get(0)).a & j)), Float.intBitsToFloat((int) (((dy5) arrayList4.get(1)).a >> c)) - Float.intBitsToFloat((int) (((dy5) arrayList4.get(0)).a >> c)))) - ((float) Math.atan2(Float.intBitsToFloat((int) (((dy5) arrayList3.get(1)).a & j)) - Float.intBitsToFloat((int) (((dy5) arrayList3.get(0)).a & j)), Float.intBitsToFloat((int) (((dy5) arrayList3.get(1)).a >> c)) - Float.intBitsToFloat((int) (((dy5) arrayList3.get(0)).a >> c)))));
                        }
                        if (tp6Var instanceof op6) {
                            long j8 = ((dy5) arrayList3.get(0)).a;
                            long j9 = ((dy5) arrayList4.get(0)).a;
                            lu7 lu7Var = ((op6) tp6Var).a;
                            if (lu7Var instanceof ju7) {
                                it6Var.p0(((ju7) lu7Var).a, true, new x5((byte) 4, j8, j9));
                            } else if (lu7Var instanceof iu7) {
                                it6Var.o0(((iu7) lu7Var).a, true, new x5((byte) 5, j8, j9));
                            }
                        } else if (tp6Var instanceof sp6) {
                            String str = ((sp6) tp6Var).a;
                            it6Var.i0(new ju7(str));
                            it6Var.p0(str, true, new mp6(fB02, fB04, xc7Var, xc7Var2, (byte) 0));
                        } else {
                            xc7 xc7Var5 = xc7Var2;
                            if (tp6Var instanceof rp6) {
                                String str2 = ((rp6) tp6Var).a;
                                it6Var.i0(new iu7(str2));
                                it6Var.o0(str2, true, new mp6(fB02, fB04, xc7Var, xc7Var5, (byte) 1));
                            } else if (tp6Var instanceof np6) {
                                lu7 lu7VarA = it6Var.A();
                                int i12 = ((np6) tp6Var).a;
                                if (!tt3.o0(lu7VarA, new gu7(i12))) {
                                    it6Var.i0(new gu7(i12));
                                }
                                it6Var.C(new oc(i12, it6Var, new mp6(fB02, fB04, xc7Var, xc7Var5, (byte) 2)));
                            } else {
                                qp6Var2 = qp6Var;
                                xc7 xc7Var6 = xc7Var;
                                if (tp6Var.equals(qp6Var2)) {
                                    it6Var.n0(new ms5(fB02, fB04, xc7Var6), true);
                                    pp6Var3 = pp6Var2;
                                    it2 = jn6Var.a.iterator();
                                    while (it2.hasNext()) {
                                        ((rn6) it2.next()).a();
                                    }
                                    ad7Var.X = linkedHashMap;
                                    jr6Var = this;
                                    bu8Var2 = bu8Var3;
                                    qp6Var = qp6Var2;
                                    pp6Var2 = pp6Var3;
                                    i2 = i5;
                                    jm1Var = jm1Var2;
                                    f4 = f2;
                                    f5 = f3;
                                    i3 = i7;
                                    j2 = j3;
                                    i = 0;
                                    jr6Var.n0 = bu8Var2;
                                    jr6Var.Z = rn6Var;
                                    jr6Var.h0 = tp6Var;
                                    jr6Var.i0 = ad7Var;
                                    jr6Var.j0 = j2;
                                    jr6Var.k0 = i3;
                                    jr6Var.l0 = i2;
                                    jr6Var.m0 = (byte) 2;
                                    objD = bu8Var2.d(kn6.Y, jr6Var);
                                } else {
                                    pp6Var3 = pp6Var2;
                                    if (!tp6Var.equals(pp6Var3)) {
                                        k91.d();
                                        return null;
                                    }
                                    it2 = jn6Var.a.iterator();
                                    while (it2.hasNext()) {
                                    }
                                    ad7Var.X = linkedHashMap;
                                    jr6Var = this;
                                    bu8Var2 = bu8Var3;
                                    qp6Var = qp6Var2;
                                    pp6Var2 = pp6Var3;
                                    i2 = i5;
                                    jm1Var = jm1Var2;
                                    f4 = f2;
                                    f5 = f3;
                                    i3 = i7;
                                    j2 = j3;
                                    i = 0;
                                    jr6Var.n0 = bu8Var2;
                                    jr6Var.Z = rn6Var;
                                    jr6Var.h0 = tp6Var;
                                    jr6Var.i0 = ad7Var;
                                    jr6Var.j0 = j2;
                                    jr6Var.k0 = i3;
                                    jr6Var.l0 = i2;
                                    jr6Var.m0 = (byte) 2;
                                    objD = bu8Var2.d(kn6.Y, jr6Var);
                                }
                            }
                        }
                        qp6Var2 = qp6Var;
                        pp6Var3 = pp6Var2;
                        it2 = jn6Var.a.iterator();
                        while (it2.hasNext()) {
                        }
                        ad7Var.X = linkedHashMap;
                        jr6Var = this;
                        bu8Var2 = bu8Var3;
                        qp6Var = qp6Var2;
                        pp6Var2 = pp6Var3;
                        i2 = i5;
                        jm1Var = jm1Var2;
                        f4 = f2;
                        f5 = f3;
                        i3 = i7;
                        j2 = j3;
                        i = 0;
                        jr6Var.n0 = bu8Var2;
                        jr6Var.Z = rn6Var;
                        jr6Var.h0 = tp6Var;
                        jr6Var.i0 = ad7Var;
                        jr6Var.j0 = j2;
                        jr6Var.k0 = i3;
                        jr6Var.l0 = i2;
                        jr6Var.m0 = (byte) 2;
                        objD = bu8Var2.d(kn6.Y, jr6Var);
                    }
                    qp6Var2 = qp6Var;
                    pp6Var3 = pp6Var2;
                    it2 = jn6Var.a.iterator();
                    while (it2.hasNext()) {
                    }
                    ad7Var.X = linkedHashMap;
                    jr6Var = this;
                    bu8Var2 = bu8Var3;
                    qp6Var = qp6Var2;
                    pp6Var2 = pp6Var3;
                    i2 = i5;
                    jm1Var = jm1Var2;
                    f4 = f2;
                    f5 = f3;
                    i3 = i7;
                    j2 = j3;
                    i = 0;
                    jr6Var.n0 = bu8Var2;
                    jr6Var.Z = rn6Var;
                    jr6Var.h0 = tp6Var;
                    jr6Var.i0 = ad7Var;
                    jr6Var.j0 = j2;
                    jr6Var.k0 = i3;
                    jr6Var.l0 = i2;
                    jr6Var.m0 = (byte) 2;
                    objD = bu8Var2.d(kn6.Y, jr6Var);
                } else {
                    f2 = f4;
                    f3 = f5;
                }
            }
            qp6Var2 = qp6Var;
            pp6Var3 = pp6Var2;
            ad7Var.X = linkedHashMap;
            jr6Var = this;
            bu8Var2 = bu8Var3;
            qp6Var = qp6Var2;
            pp6Var2 = pp6Var3;
            i2 = i5;
            jm1Var = jm1Var2;
            f4 = f2;
            f5 = f3;
            i3 = i7;
            j2 = j3;
            i = 0;
            jr6Var.n0 = bu8Var2;
            jr6Var.Z = rn6Var;
            jr6Var.h0 = tp6Var;
            jr6Var.i0 = ad7Var;
            jr6Var.j0 = j2;
            jr6Var.k0 = i3;
            jr6Var.l0 = i2;
            jr6Var.m0 = (byte) 2;
            objD = bu8Var2.d(kn6.Y, jr6Var);
        }
        rn6 rn6Var3 = (rn6) objB;
        if (it6Var.y != z) {
            it6Var.y = z;
            it6Var.Y();
        }
        long jS = s(f6, f5, f4, rn6Var3.c);
        fp6 fp6VarS = it6Var.s();
        lu7 lu7VarA2 = it6Var.A();
        if (lu7VarA2 instanceof ju7) {
            Iterator it5 = fp6VarS.k.iterator();
            while (true) {
                if (!it5.hasNext()) {
                    f = 64.0f;
                    next2 = null;
                    break;
                }
                next2 = it5.next();
                f = 64.0f;
                if (tt3.o0(((w69) next2).a, ((ju7) lu7VarA2).a)) {
                    break;
                }
            }
            w69 w69Var2 = (w69) next2;
            if (w69Var2 != null) {
                long jF0 = a52.f0(it6Var, w69Var2);
                bu8Var = bu8Var2;
                pp6Var = pp6Var4;
                qp6Var = qp6Var3;
                long jT = a52.t(w69Var2.e, w69Var2.f, Float.intBitsToFloat((int) (jF0 >> c)), Float.intBitsToFloat((int) (jF0 & j)), w69Var2.h);
                if (((float) Math.hypot(Float.intBitsToFloat((int) (jS >> c)) - Float.intBitsToFloat((int) (jT >> c)), Float.intBitsToFloat((int) (jS & j)) - Float.intBitsToFloat((int) (jT & j)))) <= f) {
                    op6Var = new op6(lu7VarA2);
                    pp6Var2 = pp6Var;
                    ad7 ad7Var2 = new ad7();
                    Map mapSingletonMap = Collections.singletonMap(new qn6(rn6Var3.a), new dy5(rn6Var3.c));
                    mapSingletonMap.getClass();
                    ad7Var2.X = mapSingletonMap;
                    tp6Var = op6Var;
                    ad7Var = ad7Var2;
                    rn6Var = rn6Var3;
                    i2 = i;
                    i3 = i2;
                    j2 = jS;
                    bu8Var2 = bu8Var;
                    jr6Var.n0 = bu8Var2;
                    jr6Var.Z = rn6Var;
                    jr6Var.h0 = tp6Var;
                    jr6Var.i0 = ad7Var;
                    jr6Var.j0 = j2;
                    jr6Var.k0 = i3;
                    jr6Var.l0 = i2;
                    jr6Var.m0 = (byte) 2;
                    objD = bu8Var2.d(kn6.Y, jr6Var);
                }
                pp6Var2 = pp6Var;
                List list2 = fp6VarS.k;
                List list3 = fp6VarS.c;
                it = i81.A0(list2).iterator();
                while (true) {
                    listIterator = (ListIterator) ((xh7) it).Y;
                    if (listIterator.hasPrevious()) {
                        objPrevious = null;
                        break;
                    }
                    objPrevious = listIterator.previous();
                    w69 w69Var3 = (w69) objPrevious;
                    long jF02 = a52.f0(it6Var, w69Var3);
                    if (a52.Y(w69Var3.e, w69Var3.f, Float.intBitsToFloat((int) (jF02 >> c)), Float.intBitsToFloat((int) (jF02 & j)), w69Var3.h, jS)) {
                        break;
                    }
                }
                w69Var = (w69) objPrevious;
                if (w69Var == null) {
                    op6Var = new sp6(w69Var.a);
                } else {
                    Iterator it6 = i81.A0(fp6VarS.j).iterator();
                    while (true) {
                        ListIterator listIterator2 = (ListIterator) ((xh7) it6).Y;
                        if (!listIterator2.hasPrevious()) {
                            objPrevious2 = null;
                            break;
                        }
                        objPrevious2 = listIterator2.previous();
                        dm8 dm8Var = (dm8) objPrevious2;
                        long jE0 = a52.e0(it6Var, dm8Var);
                        if (a52.Y(dm8Var.d, dm8Var.e, Float.intBitsToFloat((int) (jE0 >> c)), Float.intBitsToFloat((int) (jE0 & j)), dm8Var.g, jS)) {
                            break;
                        }
                    }
                    dm8 dm8Var2 = (dm8) objPrevious2;
                    if (dm8Var2 != null) {
                        op6Var = new rp6(dm8Var2.a);
                    } else {
                        int size6 = list3.size() - 1;
                        if (size6 >= 0) {
                            while (true) {
                                int i13 = size6 - 1;
                                Matrix matrix = new Matrix();
                                Camera camera = su0.a;
                                if (su0.f((vu0) list3.get(size6), fp6VarS.e, 440, 660, 0.0f).invert(matrix)) {
                                    float fIntBitsToFloat4 = Float.intBitsToFloat((int) (jS >> c));
                                    float fIntBitsToFloat5 = Float.intBitsToFloat((int) (jS & j));
                                    float[] fArr = new float[2];
                                    fArr[i] = fIntBitsToFloat4;
                                    fArr[1] = fIntBitsToFloat5;
                                    matrix.mapPoints(fArr);
                                    float f7 = fArr[i];
                                    if (0.0f <= f7 && f7 <= 440.0f) {
                                        float f8 = fArr[1];
                                        if (0.0f <= f8 && f8 <= 660.0f) {
                                            op6Var = new np6(size6);
                                            break;
                                        }
                                    }
                                }
                                if (i13 < 0) {
                                    break;
                                }
                                size6 = i13;
                            }
                        }
                        op6Var = (it6Var.u() && fp6VarS.f == j80.Y) ? qp6Var : pp6Var2;
                    }
                }
                ad7 ad7Var22 = new ad7();
                Map mapSingletonMap2 = Collections.singletonMap(new qn6(rn6Var3.a), new dy5(rn6Var3.c));
                mapSingletonMap2.getClass();
                ad7Var22.X = mapSingletonMap2;
                tp6Var = op6Var;
                ad7Var = ad7Var22;
                rn6Var = rn6Var3;
                i2 = i;
                i3 = i2;
                j2 = jS;
                bu8Var2 = bu8Var;
                jr6Var.n0 = bu8Var2;
                jr6Var.Z = rn6Var;
                jr6Var.h0 = tp6Var;
                jr6Var.i0 = ad7Var;
                jr6Var.j0 = j2;
                jr6Var.k0 = i3;
                jr6Var.l0 = i2;
                jr6Var.m0 = (byte) 2;
                objD = bu8Var2.d(kn6.Y, jr6Var);
            } else {
                bu8Var = bu8Var2;
                qp6Var = qp6Var3;
                pp6Var2 = pp6Var4;
                List list22 = fp6VarS.k;
                List list32 = fp6VarS.c;
                it = i81.A0(list22).iterator();
                while (true) {
                    listIterator = (ListIterator) ((xh7) it).Y;
                    if (listIterator.hasPrevious()) {
                    }
                }
                w69Var = (w69) objPrevious;
                if (w69Var == null) {
                }
                ad7 ad7Var222 = new ad7();
                Map mapSingletonMap22 = Collections.singletonMap(new qn6(rn6Var3.a), new dy5(rn6Var3.c));
                mapSingletonMap22.getClass();
                ad7Var222.X = mapSingletonMap22;
                tp6Var = op6Var;
                ad7Var = ad7Var222;
                rn6Var = rn6Var3;
                i2 = i;
                i3 = i2;
                j2 = jS;
                bu8Var2 = bu8Var;
                jr6Var.n0 = bu8Var2;
                jr6Var.Z = rn6Var;
                jr6Var.h0 = tp6Var;
                jr6Var.i0 = ad7Var;
                jr6Var.j0 = j2;
                jr6Var.k0 = i3;
                jr6Var.l0 = i2;
                jr6Var.m0 = (byte) 2;
                objD = bu8Var2.d(kn6.Y, jr6Var);
            }
        } else {
            bu8Var = bu8Var2;
            pp6Var = pp6Var4;
            qp6Var = qp6Var3;
            if (lu7VarA2 instanceof iu7) {
                Iterator it7 = fp6VarS.j.iterator();
                while (true) {
                    if (!it7.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it7.next();
                    if (tt3.o0(((dm8) next).a, ((iu7) lu7VarA2).a)) {
                        break;
                    }
                }
                dm8 dm8Var3 = (dm8) next;
                if (dm8Var3 != null) {
                    long jE02 = a52.e0(it6Var, dm8Var3);
                    pp6Var2 = pp6Var;
                    long jT2 = a52.t(dm8Var3.d, dm8Var3.e, Float.intBitsToFloat((int) (jE02 >> c)), Float.intBitsToFloat((int) (jE02 & j)), dm8Var3.g);
                    if (((float) Math.hypot(Float.intBitsToFloat((int) (jS >> c)) - Float.intBitsToFloat((int) (jT2 >> c)), Float.intBitsToFloat((int) (jS & j)) - Float.intBitsToFloat((int) (jT2 & j)))) <= 64.0f) {
                        op6Var = new op6(lu7VarA2);
                    }
                    ad7 ad7Var2222 = new ad7();
                    Map mapSingletonMap222 = Collections.singletonMap(new qn6(rn6Var3.a), new dy5(rn6Var3.c));
                    mapSingletonMap222.getClass();
                    ad7Var2222.X = mapSingletonMap222;
                    tp6Var = op6Var;
                    ad7Var = ad7Var2222;
                    rn6Var = rn6Var3;
                    i2 = i;
                    i3 = i2;
                    j2 = jS;
                    bu8Var2 = bu8Var;
                    jr6Var.n0 = bu8Var2;
                    jr6Var.Z = rn6Var;
                    jr6Var.h0 = tp6Var;
                    jr6Var.i0 = ad7Var;
                    jr6Var.j0 = j2;
                    jr6Var.k0 = i3;
                    jr6Var.l0 = i2;
                    jr6Var.m0 = (byte) 2;
                    objD = bu8Var2.d(kn6.Y, jr6Var);
                }
                List list222 = fp6VarS.k;
                List list322 = fp6VarS.c;
                it = i81.A0(list222).iterator();
                while (true) {
                    listIterator = (ListIterator) ((xh7) it).Y;
                    if (listIterator.hasPrevious()) {
                    }
                }
                w69Var = (w69) objPrevious;
                if (w69Var == null) {
                }
                ad7 ad7Var22222 = new ad7();
                Map mapSingletonMap2222 = Collections.singletonMap(new qn6(rn6Var3.a), new dy5(rn6Var3.c));
                mapSingletonMap2222.getClass();
                ad7Var22222.X = mapSingletonMap2222;
                tp6Var = op6Var;
                ad7Var = ad7Var22222;
                rn6Var = rn6Var3;
                i2 = i;
                i3 = i2;
                j2 = jS;
                bu8Var2 = bu8Var;
                jr6Var.n0 = bu8Var2;
                jr6Var.Z = rn6Var;
                jr6Var.h0 = tp6Var;
                jr6Var.i0 = ad7Var;
                jr6Var.j0 = j2;
                jr6Var.k0 = i3;
                jr6Var.l0 = i2;
                jr6Var.m0 = (byte) 2;
                objD = bu8Var2.d(kn6.Y, jr6Var);
            }
            pp6Var2 = pp6Var;
            List list2222 = fp6VarS.k;
            List list3222 = fp6VarS.c;
            it = i81.A0(list2222).iterator();
            while (true) {
                listIterator = (ListIterator) ((xh7) it).Y;
                if (listIterator.hasPrevious()) {
                }
            }
            w69Var = (w69) objPrevious;
            if (w69Var == null) {
            }
            ad7 ad7Var222222 = new ad7();
            Map mapSingletonMap22222 = Collections.singletonMap(new qn6(rn6Var3.a), new dy5(rn6Var3.c));
            mapSingletonMap22222.getClass();
            ad7Var222222.X = mapSingletonMap22222;
            tp6Var = op6Var;
            ad7Var = ad7Var222222;
            rn6Var = rn6Var3;
            i2 = i;
            i3 = i2;
            j2 = jS;
            bu8Var2 = bu8Var;
            jr6Var.n0 = bu8Var2;
            jr6Var.Z = rn6Var;
            jr6Var.h0 = tp6Var;
            jr6Var.i0 = ad7Var;
            jr6Var.j0 = j2;
            jr6Var.k0 = i3;
            jr6Var.l0 = i2;
            jr6Var.m0 = (byte) 2;
            objD = bu8Var2.d(kn6.Y, jr6Var);
        }
    }
}
