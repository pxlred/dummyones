package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class i15 extends vt8 implements v13 {
    public Object[] i0;
    public k67[] j0;
    public rv0 k0;
    public List l0;
    public int m0;
    public int n0;
    public int o0;
    public long p0;
    public long q0;
    public byte r0;
    public /* synthetic */ Object s0;
    public final /* synthetic */ fe8 t0;
    public final /* synthetic */ lu1 u0;
    public final /* synthetic */ yc8 v0;
    public final /* synthetic */ fq2 w0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i15(fe8 fe8Var, lu1 lu1Var, yc8 yc8Var, fq2 fq2Var, ek1 ek1Var) {
        super(2, ek1Var);
        this.t0 = fe8Var;
        this.u0 = lu1Var;
        this.v0 = yc8Var;
        this.w0 = fq2Var;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        return ((i15) o((ek1) obj2, (im1) obj)).q(dj9.a);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        i15 i15Var = new i15(this.t0, this.u0, this.v0, this.w0, ek1Var);
        i15Var.s0 = obj;
        return i15Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:80:0x01e1, code lost:
    
        r2 = ((java.lang.Number) ((defpackage.f13) r31.u0.Y).a()).longValue();
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Path cross not found for [B:70:0x01cb, B:83:0x01f9], limit reached: 282 */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0249  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0255 A[LOOP:3: B:112:0x024f->B:114:0x0255, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:118:0x027b  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x02a6 A[LOOP:5: B:126:0x02a4->B:127:0x02a6, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:130:0x02d5 A[LOOP:6: B:129:0x02d3->B:130:0x02d5, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:133:0x02f1  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x031a  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x0469  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x04a1  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x04a7  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x04aa  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x04c7  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01c5  */
    /* JADX WARN: Type inference failed for: r0v59, types: [int] */
    /* JADX WARN: Type inference failed for: r10v10, types: [int] */
    /* JADX WARN: Type inference failed for: r11v9, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r21v2 */
    /* JADX WARN: Type inference failed for: r21v3 */
    /* JADX WARN: Type inference failed for: r21v4 */
    /* JADX WARN: Type inference failed for: r21v6 */
    /* JADX WARN: Type inference failed for: r21v8 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:64:0x01be -> B:66:0x01c1). Please report as a decompilation issue!!! */
    @Override // defpackage.t90
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object q(Object obj) {
        long j;
        boolean z;
        boolean z2;
        Object objB;
        ArrayList arrayList;
        int size;
        int i;
        long jLongValue;
        long jLongValue2;
        int i2;
        boolean z3;
        int i3;
        k67[] k67VarArr;
        de8[] de8VarArr;
        rv0 rv0Var;
        ?? r21;
        ArrayList arrayList2;
        Iterator it;
        ja2 ja2Var;
        int size2;
        int i4;
        int size3;
        int i5;
        ArrayList arrayList3;
        int size4;
        int i6;
        int size5;
        int i7;
        k67 k67Var;
        ArrayList arrayList4;
        int i8;
        int i9;
        g76 g76Var;
        c67 c67Var;
        boolean z4;
        int i10;
        os3 os3Var;
        c67 c67Var2;
        im1 im1Var = (im1) this.s0;
        jm1 jm1Var = jm1.X;
        byte b = this.r0;
        if (b == 0) {
            j = 0;
            x32.R(obj);
            fe8 fe8Var = this.t0;
            if (fe8Var != null && ((LinkedHashMap) this.u0.Z).containsKey(fe8Var) && kz7.O(this.t0, this.v0)) {
                lu1 lu1Var = this.u0;
                yc8 yc8Var = this.v0;
                fe8 fe8Var2 = this.t0;
                this.s0 = im1Var;
                this.m0 = 0;
                this.r0 = (byte) 1;
                z = true;
                objB = lu1Var.b(yc8Var, fe8Var2, 7000L, true, this);
                if (objB == jm1Var) {
                    return jm1Var;
                }
                z2 = false;
            } else {
                z = true;
                z2 = false;
                ArrayList arrayListA = this.w0.a(this.v0);
                lu1 lu1Var2 = this.u0;
                arrayList = new ArrayList();
                size = arrayListA.size();
                i = 0;
                while (i < size) {
                    Object obj2 = arrayListA.get(i);
                    i++;
                    if (((LinkedHashMap) lu1Var2.Z).containsKey((fe8) obj2)) {
                        arrayList.add(obj2);
                    }
                }
                if (!arrayList.isEmpty()) {
                    return new aq2(z2 ? z : false);
                }
                int size6 = arrayList.size();
                de8[] de8VarArr2 = new de8[size6];
                k67[] k67VarArr2 = new k67[size6];
                hg0 hg0VarC = rr5.c(size6, null, null, 6);
                lu1 lu1Var3 = this.u0;
                yc8 yc8Var2 = this.v0;
                ArrayList arrayList5 = new ArrayList(j81.r0(arrayList, 10));
                int size7 = arrayList.size();
                int i11 = 0;
                int i12 = 0;
                while (i11 < size7) {
                    Object obj3 = arrayList.get(i11);
                    i11++;
                    int i13 = i12 + 1;
                    if (i12 < 0) {
                        r55.l0();
                        throw null;
                    }
                    de8[] de8VarArr3 = de8VarArr2;
                    k67[] k67VarArr3 = k67VarArr2;
                    arrayList5.add(rr5.Y(im1Var, null, null, new h15(lu1Var3, yc8Var2, (fe8) obj3, k67VarArr3, i12, de8VarArr3, hg0VarC, null), 3));
                    k67VarArr2 = k67VarArr3;
                    de8VarArr2 = de8VarArr3;
                    i12 = i13;
                }
                de8[] de8VarArr4 = de8VarArr2;
                k67[] k67VarArr4 = k67VarArr2;
                jLongValue = ((Number) ((f13) this.u0.Y).a()).longValue();
                jLongValue2 = -1;
                i2 = size6;
                z3 = z2;
                i3 = 0;
                k67VarArr = k67VarArr4;
                de8VarArr = de8VarArr4;
                rv0Var = hg0VarC;
                arrayList2 = arrayList5;
                r21 = z;
                if (i3 >= i2) {
                }
                boolean z5 = z;
                it = arrayList2.iterator();
                while (it.hasNext()) {
                }
                k67VarArr.getClass();
                ArrayList arrayList6 = new ArrayList();
                ja2Var = new ja2(new u1(k67VarArr));
                while (ja2Var.Y.hasNext()) {
                }
                ArrayList arrayList7 = new ArrayList(j81.r0(arrayList6, 10));
                size2 = arrayList6.size();
                i4 = 0;
                while (i4 < size2) {
                }
                ArrayList arrayList8 = new ArrayList(j81.r0(arrayList7, 10));
                size3 = arrayList7.size();
                i5 = 0;
                while (i5 < size3) {
                }
                arrayList3 = new ArrayList();
                size4 = arrayList8.size();
                i6 = 0;
                while (i6 < size4) {
                }
                if (arrayList3.size() >= 3) {
                }
                Set setX1 = i81.x1(arrayList8);
                ArrayList arrayList9 = new ArrayList();
                size5 = arrayList7.size();
                i7 = 0;
                while (i7 < size5) {
                }
                vz4 vz4Var = new vz4((byte) 14);
                vz4 vz4Var2 = new vz4((byte) 15);
                h13[] h13VarArr = new h13[2];
                h13VarArr[0] = vz4Var;
                h13VarArr[r21] = vz4Var2;
                g76 g76Var2 = (g76) i81.Y0(arrayList9, eh9.c0(h13VarArr));
                if (g76Var2 == null) {
                }
                if (k67Var == null) {
                }
            }
        } else {
            if (b != 1) {
                if (b != 2) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                i3 = this.o0;
                jLongValue2 = this.q0;
                jLongValue = this.p0;
                i2 = this.n0;
                j = 0;
                ?? r10 = this.m0;
                ?? r11 = this.l0;
                rv0Var = this.k0;
                k67[] k67VarArr5 = this.j0;
                de8VarArr = (de8[]) this.i0;
                x32.R(obj);
                jm1 jm1Var2 = jm1Var;
                boolean z6 = r10;
                r21 = 1;
                k67VarArr = k67VarArr5;
                Object objX = obj;
                arrayList2 = r11;
                if (((Integer) objX) != null) {
                    int i14 = i3 + 1;
                    if (jLongValue2 < j) {
                        int length = k67VarArr.length;
                        int i15 = 0;
                        while (i15 < length) {
                            k67 k67Var2 = k67VarArr[i15];
                            if (k67Var2 != null && (c67Var2 = k67Var2.b) != null) {
                                i10 = i14;
                                if (c67Var2 == c67.X || c67Var2 == c67.Y) {
                                    break;
                                }
                            } else {
                                i10 = i14;
                            }
                            i15++;
                            i14 = i10;
                        }
                    }
                    i10 = i14;
                    int length2 = k67VarArr.length;
                    int i16 = 0;
                    while (true) {
                        if (i16 >= length2) {
                            i16 = -1;
                            break;
                        }
                        k67 k67Var3 = k67VarArr[i16];
                        if ((k67Var3 != null ? k67Var3.b : null) == c67.X) {
                            break;
                        }
                        i16++;
                    }
                    if (i16 >= 0) {
                        Iterable iterableN0 = v62.n0(0, i16);
                        if (!(iterableN0 instanceof Collection) || !((Collection) iterableN0).isEmpty()) {
                            Iterator it2 = iterableN0.iterator();
                            do {
                                os3Var = (os3) it2;
                                if (!os3Var.Z) {
                                    break;
                                }
                            } while (de8VarArr[os3Var.nextInt()] != null);
                        }
                    }
                    jm1 jm1Var3 = jm1Var2;
                    z3 = z6 ? 1 : 0;
                    jm1Var = jm1Var3;
                    z = r21 == true ? 1 : 0;
                    i3 = i10;
                    arrayList2 = arrayList2;
                    r21 = z;
                    if (i3 >= i2) {
                        long jLongValue3 = ((Number) ((f13) this.u0.Y).a()).longValue();
                        long jMin = jLongValue + 10000;
                        if (jLongValue2 >= j) {
                            z4 = z3;
                            jMin = Math.min(jMin, jLongValue2 + 2500);
                        } else {
                            z4 = z3;
                        }
                        if (jLongValue3 < jMin) {
                            long j2 = jMin - jLongValue3;
                            jm1 jm1Var4 = jm1Var;
                            j9 j9Var = new j9(rv0Var, null, (byte) 23);
                            this.s0 = null;
                            this.i0 = de8VarArr;
                            this.j0 = k67VarArr;
                            this.k0 = rv0Var;
                            this.l0 = arrayList2;
                            z6 = z4;
                            this.m0 = z6 ? 1 : 0;
                            this.n0 = i2;
                            this.p0 = jLongValue;
                            this.q0 = jLongValue2;
                            this.o0 = i3;
                            this.r0 = (byte) 2;
                            objX = c0a.x(j2, j9Var, this);
                            jm1Var2 = jm1Var4;
                            arrayList2 = arrayList2;
                            r21 = r21;
                            if (objX == jm1Var2) {
                                return jm1Var2;
                            }
                            if (((Integer) objX) != null) {
                            }
                        } else {
                            z6 = z4;
                        }
                    } else {
                        z6 = z3;
                    }
                }
                boolean z52 = z6;
                it = arrayList2.iterator();
                while (it.hasNext()) {
                    ((t14) it.next()).j(null);
                }
                k67VarArr.getClass();
                ArrayList arrayList62 = new ArrayList();
                ja2Var = new ja2(new u1(k67VarArr));
                while (ja2Var.Y.hasNext()) {
                    Object next = ja2Var.next();
                    k67 k67Var4 = (k67) ((xo3) next).b;
                    if (k67Var4 != null && (c67Var = k67Var4.b) != null && c67Var != c67.k0) {
                        arrayList62.add(next);
                    }
                }
                ArrayList arrayList72 = new ArrayList(j81.r0(arrayList62, 10));
                size2 = arrayList62.size();
                i4 = 0;
                while (i4 < size2) {
                    Object obj4 = arrayList62.get(i4);
                    i4++;
                    xo3 xo3Var = (xo3) obj4;
                    Integer num = new Integer(xo3Var.a);
                    Object obj5 = xo3Var.b;
                    obj5.getClass();
                    arrayList72.add(new g76(num, obj5));
                }
                ArrayList arrayList82 = new ArrayList(j81.r0(arrayList72, 10));
                size3 = arrayList72.size();
                i5 = 0;
                while (i5 < size3) {
                    Object obj6 = arrayList72.get(i5);
                    i5++;
                    arrayList82.add((k67) ((g76) obj6).Y);
                }
                arrayList3 = new ArrayList();
                size4 = arrayList82.size();
                i6 = 0;
                while (i6 < size4) {
                    Object obj7 = arrayList82.get(i6);
                    i6++;
                    k67 k67Var5 = (k67) obj7;
                    c67 c67Var3 = k67Var5.b;
                    c67Var3.getClass();
                    if (c67Var3 != c67.k0 && k67Var5.a.b.b()) {
                        arrayList3.add(obj7);
                    }
                }
                if (arrayList3.size() >= 3) {
                    HashSet hashSet = new HashSet();
                    int size8 = arrayList3.size();
                    int i17 = 0;
                    while (i17 < size8) {
                        Object obj8 = arrayList3.get(i17);
                        int i18 = i17 + 1;
                        k67 k67Var6 = (k67) obj8;
                        ArrayList arrayList10 = new ArrayList();
                        int size9 = arrayList3.size();
                        int i19 = 0;
                        while (i19 < size9) {
                            Object obj9 = arrayList3.get(i19);
                            i19++;
                            if (((k67) obj9) != k67Var6) {
                                arrayList10.add(obj9);
                            }
                        }
                        int size10 = arrayList10.size();
                        int i20 = 0;
                        while (true) {
                            if (i20 >= size10) {
                                arrayList4 = arrayList3;
                                i8 = size8;
                                i9 = i18;
                                g76Var = null;
                                break;
                            }
                            int i21 = i20 + 1;
                            int size11 = arrayList10.size();
                            arrayList4 = arrayList3;
                            int i22 = i21;
                            while (i22 < size11) {
                                i8 = size8;
                                k67 k67Var7 = (k67) arrayList10.get(i20);
                                int i23 = i22;
                                k67 k67Var8 = (k67) arrayList10.get(i22);
                                if (Math.abs(n72.x(k67Var7) - n72.x(k67Var8)) <= 3000) {
                                    i9 = i18;
                                    if (Math.abs(k67Var7.a.b.a() - k67Var8.a.b.a()) <= 3000) {
                                        g76Var = new g76(k67Var7, k67Var8);
                                        break;
                                    }
                                } else {
                                    i9 = i18;
                                }
                                i22 = i23 + 1;
                                i18 = i9;
                                size8 = i8;
                            }
                            i20 = i21;
                            arrayList3 = arrayList4;
                        }
                        if (g76Var != null) {
                            k67 k67Var9 = (k67) g76Var.X;
                            k67 k67Var10 = (k67) g76Var.Y;
                            long jX = (n72.x(k67Var10) + n72.x(k67Var9)) / 2;
                            long jA = (k67Var10.a.b.a() + k67Var9.a.b.a()) / 2;
                            if (Math.abs(n72.x(k67Var6) - jX) > 4000 && Math.abs(k67Var6.a.b.a() - jA) > 4000) {
                                hashSet.add(k67Var6);
                            }
                        }
                        arrayList3 = arrayList4;
                        i17 = i9;
                        size8 = i8;
                    }
                    if (!hashSet.isEmpty()) {
                        ArrayList arrayList11 = new ArrayList();
                        int size12 = arrayList82.size();
                        int i24 = 0;
                        while (i24 < size12) {
                            Object obj10 = arrayList82.get(i24);
                            i24++;
                            if (!hashSet.contains((k67) obj10)) {
                                arrayList11.add(obj10);
                            }
                        }
                        if (!arrayList11.isEmpty()) {
                            int size13 = arrayList11.size();
                            int i25 = 0;
                            while (true) {
                                if (i25 >= size13) {
                                    break;
                                }
                                Object obj11 = arrayList11.get(i25);
                                i25++;
                                c67 c67Var4 = ((k67) obj11).b;
                                c67Var4.getClass();
                                if (c67Var4 != c67.k0) {
                                    arrayList82 = arrayList11;
                                    break;
                                }
                            }
                        }
                    }
                }
                Set setX12 = i81.x1(arrayList82);
                ArrayList arrayList92 = new ArrayList();
                size5 = arrayList72.size();
                i7 = 0;
                while (i7 < size5) {
                    Object obj12 = arrayList72.get(i7);
                    i7++;
                    if (setX12.contains(((g76) obj12).Y)) {
                        arrayList92.add(obj12);
                    }
                }
                vz4 vz4Var3 = new vz4((byte) 14);
                vz4 vz4Var22 = new vz4((byte) 15);
                h13[] h13VarArr2 = new h13[2];
                h13VarArr2[0] = vz4Var3;
                h13VarArr2[r21] = vz4Var22;
                g76 g76Var22 = (g76) i81.Y0(arrayList92, eh9.c0(h13VarArr2));
                k67Var = g76Var22 == null ? (k67) g76Var22.Y : null;
                if (k67Var == null) {
                    lu1 lu1Var4 = this.u0;
                    Object obj13 = lu1Var4.h0;
                    yc8 yc8Var3 = this.v0;
                    synchronized (obj13) {
                        ((vn) lu1Var4.j0).put(yc8Var3.c(), k67Var);
                    }
                    return new yp2(k67Var, false);
                }
                int i26 = 0;
                for (de8 de8Var : de8VarArr) {
                    if ((de8Var instanceof ae8) || tt3.o0(de8Var, be8.a)) {
                        i26++;
                    }
                }
                if (i26 * 2 >= i2) {
                    return new aq2(z52 ? r21 : false);
                }
                return zp2.a;
            }
            j = 0;
            ?? r0 = this.m0;
            x32.R(obj);
            z = true;
            z2 = r0;
            objB = obj;
        }
        de8 de8Var2 = (de8) objB;
        if (de8Var2 instanceof ae8) {
            k67 k67VarM = n72.m(this.v0, de8Var2);
            if (k67VarM != null) {
                return new yp2(k67VarM, z);
            }
        } else if (tt3.o0(de8Var2, be8.a)) {
            z2 = z;
        } else if (!(de8Var2 instanceof ce8)) {
            k91.d();
            return null;
        }
        ArrayList arrayListA2 = this.w0.a(this.v0);
        lu1 lu1Var22 = this.u0;
        arrayList = new ArrayList();
        size = arrayListA2.size();
        i = 0;
        while (i < size) {
        }
        if (!arrayList.isEmpty()) {
        }
    }
}
