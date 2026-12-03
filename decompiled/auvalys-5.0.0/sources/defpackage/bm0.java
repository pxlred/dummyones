package defpackage;

import android.util.Log;
import com.auvalys.music.feature.recognition.RecognitionActivity;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class bm0 extends h23 implements v13 {
    public final /* synthetic */ byte l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ bm0(int i, Object obj, Class cls, String str, String str2, int i2, byte b) {
        super(i, obj, cls, str, str2, i2);
        this.l0 = b;
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x01c4  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x0300  */
    /* JADX WARN: Removed duplicated region for block: B:286:0x04ff  */
    /* JADX WARN: Removed duplicated region for block: B:319:0x05ca  */
    /* JADX WARN: Removed duplicated region for block: B:330:0x0601  */
    /* JADX WARN: Removed duplicated region for block: B:434:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0180  */
    @Override // defpackage.v13
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object l(Object obj, Object obj2) {
        int iNextIndex;
        boolean zContains;
        boolean z;
        Integer numValueOf;
        boolean zContains2;
        boolean zB;
        boolean zB2;
        int size;
        int size2;
        int i;
        int i2;
        Object objW;
        long j;
        long j2;
        byte b = this.l0;
        jm1 jm1Var = jm1.X;
        dj9 dj9Var = dj9.a;
        ta4 ta4Var = null;
        boolean z2 = false;
        Object obj3 = this.Y;
        switch (b) {
            case 0:
                List<nq0> list = (List) obj;
                nq0 nq0Var = (nq0) obj2;
                list.getClass();
                ((dm0) obj3).getClass();
                ArrayList arrayList = new ArrayList();
                for (Object obj4 : list) {
                    if (((nq0) obj4) instanceof if7) {
                        arrayList.add(obj4);
                    }
                }
                list.removeAll(arrayList);
                Iterator it = i81.f1(arrayList).iterator();
                while (it.hasNext()) {
                    list.add(0, (nq0) it.next());
                }
                ListIterator listIterator = list.listIterator(list.size());
                while (true) {
                    if (!listIterator.hasPrevious()) {
                        iNextIndex = -1;
                    } else if (((nq0) listIterator.previous()) instanceof jf7) {
                        iNextIndex = listIterator.nextIndex();
                    }
                }
                if (iNextIndex > 0) {
                    Object obj5 = list.get(iNextIndex);
                    obj5.getClass();
                    jf7 jf7Var = (jf7) obj5;
                    for (int i3 = 0; i3 < iNextIndex; i3++) {
                        nq0 nq0Var2 = (nq0) list.remove(0);
                        ed1 ed1Var = nq0Var2 instanceof kf7 ? ((kf7) nq0Var2).b : nq0Var2 instanceof jf7 ? ((jf7) nq0Var2).a : null;
                        if (ed1Var != null) {
                            jf7Var.a.n0(new nl0(ed1Var, (byte) 0));
                        }
                        if (nq0Var2 instanceof sf7) {
                            ((sf7) nq0Var2).a.a(null);
                        }
                    }
                }
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                int i4 = 0;
                for (nq0 nq0Var3 : list) {
                    int i5 = i4 + 1;
                    if (nq0Var3 instanceof sf7) {
                        sf7 sf7Var = (sf7) nq0Var3;
                        String str = sf7Var.a.a;
                        Set setX1 = i81.x1(i81.a1(new vo0(str), sf7Var.b));
                        int size3 = list.size();
                        for (int i6 = i5; i6 < size3; i6++) {
                            nq0 nq0Var4 = (nq0) list.get(i6);
                            if (nq0Var4 instanceof kf7) {
                                zContains2 = setX1.contains(new vo0(((kf7) nq0Var4).a));
                            } else if (nq0Var4 instanceof sf7) {
                                sf7 sf7Var2 = (sf7) nq0Var4;
                                String str2 = sf7Var2.a.a;
                                zContains2 = tt3.o0(str, str2) || !setX1.equals(i81.x1(i81.a1(new vo0(str2), sf7Var2.b)));
                            }
                            if (zContains2) {
                                numValueOf = Integer.valueOf(i6);
                            }
                        }
                        numValueOf = null;
                    } else if (nq0Var3 instanceof kf7) {
                        int size4 = list.size();
                        for (int i7 = i5; i7 < size4; i7++) {
                            nq0 nq0Var5 = (nq0) list.get(i7);
                            if ((nq0Var5 instanceof kf7) && tt3.o0(((kf7) nq0Var5).a, ((kf7) nq0Var3).a)) {
                                numValueOf = Integer.valueOf(i7);
                            }
                        }
                        numValueOf = null;
                    } else {
                        numValueOf = null;
                    }
                    if (numValueOf != null) {
                        nq0 nq0Var6 = (nq0) list.get(numValueOf.intValue());
                        Log.d("CXCP", nq0Var3 + " is pruned by " + nq0Var6);
                        linkedHashSet.add(Integer.valueOf(i4));
                        if ((nq0Var3 instanceof kf7) && (nq0Var6 instanceof kf7)) {
                            ((kf7) nq0Var6).b.n0(new t0((kf7) nq0Var3, (byte) 15));
                        }
                    }
                    i4 = i5;
                }
                ArrayList arrayList2 = new ArrayList();
                Iterator it2 = i81.j1(linkedHashSet).iterator();
                while (it2.hasNext()) {
                    arrayList2.add(list.remove(((Number) it2.next()).intValue() - arrayList2.size()));
                }
                int size5 = arrayList2.size();
                int i8 = 0;
                while (i8 < size5) {
                    Object obj6 = arrayList2.get(i8);
                    i8++;
                    nq0 nq0Var7 = (nq0) obj6;
                    if (nq0Var7 instanceof sf7) {
                        ((sf7) nq0Var7).a.a(null);
                    }
                }
                if (nq0Var != null && (nq0Var instanceof sf7)) {
                    sf7 sf7Var3 = (sf7) nq0Var;
                    String str3 = sf7Var3.a.a;
                    Set setX12 = i81.x1(i81.a1(new vo0(str3), sf7Var3.b));
                    if (list.isEmpty()) {
                        z = false;
                    } else {
                        for (nq0 nq0Var8 : list) {
                            if (!(nq0Var8 instanceof jf7)) {
                                if (nq0Var8 instanceof kf7) {
                                    zContains = setX12.contains(new vo0(((kf7) nq0Var8).a));
                                } else {
                                    if (nq0Var8 instanceof sf7) {
                                        sf7 sf7Var4 = (sf7) nq0Var8;
                                        uv9 uv9Var = sf7Var4.a;
                                        List list2 = sf7Var4.b;
                                        boolean zIsEmpty = list2.isEmpty();
                                        String str4 = uv9Var.a;
                                        if (!zIsEmpty ? !setX12.equals(i81.x1(i81.a1(new vo0(str4), list2))) : !tt3.o0(str3, str4)) {
                                            zContains = true;
                                        }
                                    }
                                    zContains = false;
                                }
                                if (zContains) {
                                    z = true;
                                }
                            }
                        }
                        z = false;
                    }
                }
                return Boolean.valueOf(z);
            case 1:
                ov2 ov2Var = (ov2) obj;
                ov2 ov2Var2 = (ov2) obj2;
                qv2 qv2Var = (qv2) obj3;
                if (qv2Var.r0 && (zB = ov2Var2.b()) != ov2Var.b()) {
                    if (zB) {
                        ad7 ad7Var = new ad7();
                        f72.P(qv2Var, new by1(ad7Var, qv2Var, (byte) 8));
                        ta4 ta4Var2 = (ta4) ad7Var.X;
                        if (ta4Var2 != null) {
                            ta4Var2.a();
                            ta4Var = ta4Var2;
                        }
                        qv2Var.v0 = ta4Var;
                    } else {
                        ta4 ta4Var3 = qv2Var.v0;
                        if (ta4Var3 != null) {
                            ta4Var3.b();
                        }
                        qv2Var.v0 = null;
                    }
                }
                return dj9Var;
            case 2:
                ov2 ov2Var3 = (ov2) obj;
                ov2 ov2Var4 = (ov2) obj2;
                xv2 xv2Var = (xv2) obj3;
                if (xv2Var.r0 && (zB2 = ov2Var4.b()) != ov2Var3.b()) {
                    h13 h13Var = xv2Var.v0;
                    if (h13Var != null) {
                        h13Var.b(Boolean.valueOf(zB2));
                    }
                    if (zB2) {
                        rr5.Y(xv2Var.f1(), null, lm1.h0, new j9(xv2Var, z2 ? 1 : 0, (byte) 12), 1);
                        ad7 ad7Var2 = new ad7();
                        f72.P(xv2Var, new by1(ad7Var2, xv2Var, (byte) 10));
                        ta4 ta4Var4 = (ta4) ad7Var2.X;
                        if (ta4Var4 != null) {
                            ta4Var4.a();
                        } else {
                            ta4Var4 = null;
                        }
                        xv2Var.x0 = ta4Var4;
                    } else {
                        ta4 ta4Var5 = xv2Var.x0;
                        if (ta4Var5 != null) {
                            ta4Var5.b();
                        }
                        xv2Var.x0 = null;
                    }
                    y32.L(xv2Var);
                    aq5 aq5Var = xv2Var.u0;
                    if (aq5Var != null) {
                        nu2 nu2Var = xv2Var.w0;
                        if (zB2) {
                            if (nu2Var != null) {
                                xv2Var.u1(aq5Var, new ou2(nu2Var));
                                xv2Var.w0 = null;
                            }
                            nu2 nu2Var2 = new nu2();
                            xv2Var.u1(aq5Var, nu2Var2);
                            xv2Var.w0 = nu2Var2;
                        } else if (nu2Var != null) {
                            xv2Var.u1(aq5Var, new ou2(nu2Var));
                            xv2Var.w0 = null;
                        }
                    }
                }
                return dj9Var;
            case 3:
                List list3 = (List) obj;
                ek1 ek1Var = (ek1) obj2;
                e63 e63Var = (e63) obj3;
                e63Var.getClass();
                q53 q53Var = q53.c;
                q53 q53Var2 = q53.b;
                q53 q53Var3 = q53.a;
                q53 q53Var4 = q53.d;
                if (list3.size() != 1) {
                    size = list3.size() - 1;
                    if (size >= 0) {
                        int i9 = -1;
                        while (true) {
                            int i10 = size - 1;
                            x53 x53Var = (x53) list3.get(size);
                            if (!tt3.o0(x53Var, q53Var3) && !tt3.o0(x53Var, q53Var2) && !tt3.o0(x53Var, q53Var4) && !tt3.o0(x53Var, q53Var)) {
                                if ((x53Var instanceof v53) && i9 < 0) {
                                    i9 = size;
                                }
                                if (i10 < 0) {
                                    size = i9;
                                } else {
                                    size = i10;
                                }
                            }
                        }
                    } else {
                        size = -1;
                    }
                    if (size < 0) {
                        int size6 = list3.size();
                        size = -1;
                        int i11 = -1;
                        for (int i12 = 0; i12 < size6; i12++) {
                            x53 x53Var2 = (x53) list3.get(i12);
                            if (x53Var2 instanceof t53) {
                                size = i12;
                            } else if (x53Var2 instanceof s53) {
                                i11 = i12;
                            } else if (!(x53Var2 instanceof u53)) {
                                if (size < 0) {
                                    if (i11 >= 0) {
                                        size = i11;
                                    } else if (e63Var.s0 == null || !e63Var.r0.b()) {
                                        size2 = list3.size();
                                        i2 = -1;
                                        for (i = 0; i < size2 && (((x53) list3.get(i)) instanceof u53); i++) {
                                            i2 = i;
                                        }
                                        size = i2 < 0 ? i2 : 0;
                                    } else {
                                        int size7 = list3.size();
                                        size = 0;
                                        while (size < size7) {
                                            x53 x53Var3 = (x53) list3.get(size);
                                            if (!(x53Var3 instanceof r53) && !(x53Var3 instanceof w53)) {
                                                size++;
                                            }
                                        }
                                        size2 = list3.size();
                                        i2 = -1;
                                        while (i < size2) {
                                            i2 = i;
                                        }
                                        if (i2 < 0) {
                                        }
                                    }
                                }
                            }
                        }
                        if (size < 0) {
                        }
                    }
                }
                x53 x53Var4 = (x53) list3.get(size);
                if (!tt3.o0(x53Var4, q53Var2)) {
                    if (tt3.o0(x53Var4, q53Var)) {
                        objW = e63Var.y(list3, ek1Var);
                        if (objW != jm1Var) {
                        }
                    } else if (tt3.o0(x53Var4, q53Var3)) {
                        cd9 cd9Var = e63Var.x0;
                        if (cd9Var != null) {
                            cd9Var.a();
                        }
                        e63Var.s0 = null;
                        list3.remove(size);
                        int i13 = 0;
                        while (i13 < size) {
                            x53 x53Var5 = (x53) list3.get(i13);
                            if (!tt3.o0(x53Var5, q53Var4) && !tt3.o0(x53Var5, q53Var3) && !(x53Var5 instanceof u53) && !(x53Var5 instanceof w53)) {
                                if (x53Var5 instanceof r53) {
                                    e63Var.d(null);
                                } else {
                                    i13++;
                                }
                            }
                            list3.remove(i13);
                            size--;
                        }
                    } else if (tt3.o0(x53Var4, q53Var4)) {
                        cd9 cd9Var2 = e63Var.x0;
                        if (cd9Var2 != null) {
                            cd9Var2.F();
                        }
                        e63Var.s0 = null;
                        list3.remove(size);
                        int i14 = 0;
                        while (i14 < size) {
                            x53 x53Var6 = (x53) list3.get(i14);
                            if (tt3.o0(x53Var6, q53Var4) || (x53Var6 instanceof u53)) {
                                list3.remove(i14);
                                size--;
                            } else {
                                i14++;
                            }
                        }
                    } else if (x53Var4 instanceof v53) {
                        objW = e63Var.w(list3, size, (v53) x53Var4, ek1Var);
                        if (objW != jm1Var) {
                        }
                    } else if (x53Var4 instanceof r53) {
                        e63Var.p(list3, size, (r53) x53Var4, true);
                    } else if (x53Var4 instanceof w53) {
                        e63Var.B(list3, size, (w53) x53Var4);
                    } else if (x53Var4 instanceof t53) {
                        t53 t53Var = (t53) x53Var4;
                        Map mapB = e63Var.Z;
                        e63Var.t0 = t53Var.a;
                        Map map = t53Var.b;
                        e63Var.u0 = map;
                        if (!map.isEmpty()) {
                            a65 a65Var = new a65();
                            a65Var.putAll(map);
                            a65Var.putAll(mapB);
                            mapB = a65Var.b();
                        }
                        e63Var.v0 = mapB;
                        list3.remove(size);
                        int i15 = 0;
                        while (i15 < size) {
                            if (((x53) list3.get(i15)) instanceof t53) {
                                list3.remove(i15);
                                size--;
                            } else {
                                i15++;
                            }
                        }
                        e63Var.E();
                    } else if (x53Var4 instanceof s53) {
                        e63Var.w0 = i81.s1(i81.w1(i81.b1(null, e63Var.h0)));
                        list3.remove(size);
                        int i16 = 0;
                        while (i16 < size) {
                            if (((x53) list3.get(i16)) instanceof s53) {
                                list3.remove(i16);
                                size--;
                            } else {
                                i16++;
                            }
                        }
                        e63Var.E();
                    } else {
                        if (!(x53Var4 instanceof u53)) {
                            k91.d();
                            return null;
                        }
                        e63Var.s(list3, size, true);
                    }
                    return objW != jm1Var ? objW : dj9Var;
                }
                list3.remove(size);
                objW = dj9Var;
                if (objW != jm1Var) {
                }
                break;
            case 4:
                tx7 tx7Var = (tx7) obj;
                int iIntValue = ((Number) obj2).intValue();
                tx7Var.getClass();
                j34 j34Var = (j34) obj3;
                j34Var.getClass();
                boolean z3 = !tx7Var.k(iIntValue) && tx7Var.j(iIntValue).c();
                j34Var.b = z3;
                return Boolean.valueOf(z3);
            case 5:
                ((h13) obj3).b((qq5) obj);
                return dj9Var;
            case 6:
                int i17 = RecognitionActivity.D0;
                Object objI = ((RecognitionActivity) obj3).i((za7) obj, (ek1) obj2);
                return objI == jm1Var ? objI : dj9Var;
            case 7:
                int i18 = RecognitionActivity.D0;
                Object objI2 = ((RecognitionActivity) obj3).i((za7) obj, (ek1) obj2);
                return objI2 == jm1Var ? objI2 : dj9Var;
            case 8:
                return mj7.o0((lj7) obj3, (h13) obj, (ek1) obj2);
            case 9:
                return mj7.o0((lj7) obj3, (h13) obj, (ek1) obj2);
            default:
                String str5 = (String) obj;
                String str6 = (String) obj2;
                str5.getClass();
                str6.getClass();
                k19 k19Var = (k19) obj3;
                r81 r81Var = k19Var.a;
                if (str5.equals(str6)) {
                    return Float.valueOf(1.0f);
                }
                xd5 xd5Var = (xd5) r81Var.Z;
                int iU = xd5Var.u(str5);
                int iU2 = xd5Var.u(str6);
                if (iU < 0 || iU2 < 0) {
                    return null;
                }
                if (iU < iU2) {
                    j = iU << 32;
                    j2 = iU2;
                } else {
                    j = iU2 << 32;
                    j2 = iU;
                }
                long j3 = j | j2;
                HashMap map2 = k19Var.b;
                Long lValueOf = Long.valueOf(j3);
                Object obj7 = map2.get(lValueOf);
                Object obj8 = obj7;
                if (obj7 == null) {
                    Float fValueOf = Float.valueOf((float) r81Var.I(iU, iU2));
                    map2.put(lValueOf, fValueOf);
                    obj8 = fValueOf;
                }
                float fFloatValue = ((Number) obj8).floatValue();
                if (fFloatValue < 0.0f) {
                    return null;
                }
                return Float.valueOf(fFloatValue);
        }
    }
}
