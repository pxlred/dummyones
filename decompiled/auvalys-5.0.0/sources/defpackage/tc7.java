package defpackage;

import android.R;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Region;
import android.hardware.camera2.params.StreamConfigurationMap;
import android.media.MediaCodec;
import android.media.metrics.EditingEndedEvent;
import android.media.metrics.EditingSession;
import android.os.Build;
import android.os.Bundle;
import android.os.Looper;
import android.util.Size;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public class tc7 implements bs2, dr8, qm7, ds8, k23, d95, qs, um9, xo, xo9, xr9 {
    public final /* synthetic */ byte X;
    public Object Y;

    public tc7(long[] jArr) {
        dq5 dq5Var;
        this.X = (byte) 5;
        if (jArr != null) {
            long[] jArrCopyOf = Arrays.copyOf(jArr, jArr.length);
            dq5Var = new dq5(jArrCopyOf.length);
            int i = dq5Var.b;
            if (i < 0) {
                ju1.m("");
                throw null;
            }
            if (jArrCopyOf.length != 0) {
                int length = jArrCopyOf.length + i;
                long[] jArrCopyOf2 = dq5Var.a;
                if (jArrCopyOf2.length < length) {
                    jArrCopyOf2 = Arrays.copyOf(jArrCopyOf2, Math.max(length, (jArrCopyOf2.length * 3) / 2));
                    dq5Var.a = jArrCopyOf2;
                }
                int i2 = dq5Var.b;
                if (i != i2) {
                    rt.z0(jArrCopyOf2, jArrCopyOf2, jArrCopyOf.length + i, i, i2);
                }
                rt.z0(jArrCopyOf, jArrCopyOf2, i, 0, jArrCopyOf.length);
                dq5Var.b += jArrCopyOf.length;
            }
        } else {
            dq5Var = new dq5(16);
        }
        this.Y = dq5Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:140:0x03b2, code lost:
    
        if (r11 == null) goto L272;
     */
    /* JADX WARN: Code restructure failed: missing block: B:142:0x03bc, code lost:
    
        if (defpackage.j79.c(defpackage.j79.h(r11), r7) == false) goto L273;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0081, code lost:
    
        if (defpackage.s38.z0(120, r2) == r8) goto L25;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0414  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0421  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x0486  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x048b  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x049f  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x04a5  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x04b3  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x04e5  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object D(vc7 vc7Var, tc7 tc7Var, ow9 ow9Var, String str, LinkedHashMap linkedHashMap, String str2, mr7 mr7Var, fk1 fk1Var) {
        vc8 vc8Var;
        tc7 tc7Var2;
        ow9 ow9Var2;
        String str3;
        LinkedHashMap linkedHashMap2;
        String str4;
        mr7 mr7Var2;
        ow9 ow9Var3;
        String str5;
        vc7 vc7Var2;
        mr7 mr7Var3;
        tc7 tc7Var3;
        String str6;
        LinkedHashMap linkedHashMap3;
        ow9 ow9Var4;
        tc7 tc7Var4;
        ur7 ur7Var;
        double dMax;
        int i;
        Integer num;
        Integer num2;
        char c;
        int i2;
        double d;
        boolean z;
        int i3;
        double d2;
        if (fk1Var instanceof vc8) {
            vc8Var = (vc8) fk1Var;
            int i4 = vc8Var.p0;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                vc8Var.p0 = i4 - Integer.MIN_VALUE;
            } else {
                vc8Var = new vc8(fk1Var);
            }
        }
        Object objI = vc8Var.o0;
        int i5 = vc8Var.p0;
        int i6 = 0;
        int i7 = 1;
        String str7 = null;
        jm1 jm1Var = jm1.X;
        if (i5 == 0) {
            x32.R(objI);
            if (vc7Var.X) {
                tc7Var2 = tc7Var;
                ow9Var2 = ow9Var;
                str3 = str;
                linkedHashMap2 = linkedHashMap;
                str4 = str2;
                mr7Var2 = mr7Var;
            } else {
                vc8Var.h0 = vc7Var;
                tc7Var2 = tc7Var;
                vc8Var.i0 = tc7Var2;
                ow9Var2 = ow9Var;
                vc8Var.j0 = ow9Var2;
                str3 = str;
                vc8Var.k0 = str3;
                linkedHashMap2 = linkedHashMap;
                vc8Var.l0 = linkedHashMap2;
                str4 = str2;
                vc8Var.m0 = str4;
                mr7Var2 = mr7Var;
                vc8Var.n0 = mr7Var2;
                vc8Var.p0 = 1;
            }
            String str8 = str4;
            ow9Var3 = ow9Var2;
            str5 = str8;
            vc7Var2 = vc7Var;
            mr7Var3 = mr7Var2;
            tc7Var3 = tc7Var2;
        } else {
            if (i5 != 1) {
                if (i5 != 2) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                mr7Var3 = vc8Var.n0;
                linkedHashMap3 = vc8Var.l0;
                str6 = vc8Var.k0;
                ow9Var4 = vc8Var.j0;
                tc7Var4 = vc8Var.i0;
                x32.R(objI);
                ur7Var = (ur7) objI;
                if (ur7Var != null) {
                    return null;
                }
                tc7Var4.getClass();
                ArrayList arrayList = new ArrayList();
                sp5 sp5Var = ur7Var.a;
                oc9 oc9Var = sp5Var instanceof oc9 ? (oc9) sp5Var : null;
                if (oc9Var != null) {
                    arrayList.add(oc9Var);
                }
                ArrayList arrayList2 = ur7Var.b;
                int size = arrayList2.size();
                int i8 = 0;
                while (i8 < size) {
                    Object obj = arrayList2.get(i8);
                    i8++;
                    for (sp5 sp5Var2 : ((m38) obj).b) {
                        if (sp5Var2 instanceof oc9) {
                            arrayList.add(sp5Var2);
                        }
                    }
                }
                HashSet hashSet = new HashSet();
                ArrayList arrayList3 = new ArrayList();
                int size2 = arrayList.size();
                int i9 = 0;
                while (i9 < size2) {
                    Object obj2 = arrayList.get(i9);
                    i9++;
                    if (hashSet.add(((oc9) obj2).a)) {
                        arrayList3.add(obj2);
                    }
                }
                if (tc8.a[mr7Var3.ordinal()] == 1) {
                    ArrayList arrayList4 = new ArrayList();
                    int size3 = arrayList3.size();
                    int i10 = 0;
                    while (i10 < size3) {
                        Object obj3 = arrayList3.get(i10);
                        i10++;
                        if (!((oc9) obj3).h) {
                            arrayList4.add(obj3);
                        }
                    }
                    if (!arrayList4.isEmpty()) {
                        arrayList3 = arrayList4;
                    }
                }
                int i11 = 10;
                Iterator it = i81.m1(arrayList3, 10).iterator();
                sc8 sc8Var = null;
                while (it.hasNext()) {
                    oc9 oc9Var2 = (oc9) it.next();
                    List list = oc9Var2.c;
                    String str9 = oc9Var2.b;
                    boolean z2 = oc9Var2.h;
                    ArrayList arrayList5 = new ArrayList(j81.r0(list, i11));
                    Iterator it2 = list.iterator();
                    while (it2.hasNext()) {
                        arrayList5.add(((fv) it2.next()).a);
                    }
                    List<String> list2 = ow9Var4.b;
                    String strL0 = v62.l0(str6, list2);
                    int i12 = i6;
                    String strL02 = v62.l0(str9, i81.b1(arrayList5, list2));
                    strL0.getClass();
                    strL02.getClass();
                    String str10 = str7;
                    String str11 = str6;
                    if (strL0.length() == 0 || strL02.length() == 0) {
                        dMax = 0.0d;
                    } else if (strL0.equals(strL02)) {
                        dMax = 1.0d;
                    } else {
                        Map map = j79.a;
                        char[] cArr = new char[i7];
                        cArr[i12] = ' ';
                        List listR0 = rp8.r0(strL0, cArr);
                        ArrayList arrayList6 = new ArrayList();
                        for (Object obj4 : listR0) {
                            if (((String) obj4).length() > 0) {
                                arrayList6.add(obj4);
                            }
                        }
                        Set setX1 = i81.x1(arrayList6);
                        char[] cArr2 = new char[i7];
                        cArr2[i12] = ' ';
                        List listR02 = rp8.r0(strL02, cArr2);
                        ArrayList arrayList7 = new ArrayList();
                        for (Object obj5 : listR02) {
                            if (((String) obj5).length() > 0) {
                                arrayList7.add(obj5);
                            }
                        }
                        dMax = Math.max((setX1.isEmpty() || i81.x1(arrayList7).isEmpty()) ? 0.0d : (i81.N0(setX1, r5).size() * 2.0d) / (r5.size() + setX1.size()), j79.g(strL0, strL02));
                        if (j79.f(strL0, strL02)) {
                            dMax = Math.max(dMax, 0.75d);
                        }
                    }
                    if (!z2) {
                        str9 = str10;
                    }
                    ArrayList arrayList8 = new ArrayList();
                    for (String str12 : list2) {
                        n81.v0(arrayList8, i81.b1(r55.Y(str12), j79.m(str12)));
                    }
                    Map map2 = j79.a;
                    ArrayList arrayList9 = new ArrayList(j81.r0(arrayList8, 10));
                    int size4 = arrayList8.size();
                    int i13 = i12;
                    while (i13 < size4) {
                        Object obj6 = arrayList8.get(i13);
                        i13++;
                        arrayList9.add(j79.h((String) obj6));
                        it = it;
                    }
                    Iterator it3 = it;
                    ArrayList arrayList10 = new ArrayList();
                    int size5 = arrayList9.size();
                    int i14 = i12;
                    while (i14 < size5) {
                        Object obj7 = arrayList9.get(i14);
                        i14++;
                        if (((String) obj7).length() > 0) {
                            arrayList10.add(obj7);
                        }
                    }
                    List listS1 = i81.s1(i81.w1(arrayList10));
                    if (listS1.isEmpty()) {
                        i = i12;
                    } else {
                        ArrayList arrayList11 = new ArrayList();
                        int size6 = arrayList5.size();
                        int i15 = i12;
                        while (i15 < size6) {
                            Object obj8 = arrayList5.get(i15);
                            i15++;
                            String str13 = (String) obj8;
                            n81.v0(arrayList11, i81.b1(r55.Y(str13), j79.m(str13)));
                            listS1 = listS1;
                        }
                        List<String> list3 = listS1;
                        ArrayList arrayList12 = new ArrayList(j81.r0(arrayList11, 10));
                        int size7 = arrayList11.size();
                        int i16 = i12;
                        while (i16 < size7) {
                            Object obj9 = arrayList11.get(i16);
                            i16++;
                            arrayList12.add(rp8.D0(rp8.n0(rp8.n0(j79.h((String) obj9), " topic"), " vevo")).toString());
                        }
                        ArrayList arrayList13 = new ArrayList();
                        int size8 = arrayList12.size();
                        int i17 = i12;
                        while (i17 < size8) {
                            Object obj10 = arrayList12.get(i17);
                            i17++;
                            if (((String) obj10).length() > 0) {
                                arrayList13.add(obj10);
                            }
                        }
                        for (String str14 : list3) {
                            int size9 = arrayList13.size();
                            int i18 = i12;
                            while (true) {
                                if (i18 >= size9) {
                                    break;
                                }
                                Object obj11 = arrayList13.get(i18);
                                i18++;
                                String str15 = (String) obj11;
                                if (j79.c(str15, str14) || j79.c(str14, str15) || j79.g(str14, str15) >= 0.8d) {
                                    break;
                                }
                            }
                            i = 1;
                        }
                        i = i12;
                    }
                    int i19 = 1;
                    if (i != 0) {
                        char[] cArr3 = new char[1];
                        cArr3[i12] = ' ';
                        List listR03 = rp8.r0(strL0, cArr3);
                        ArrayList arrayList14 = new ArrayList();
                        for (Object obj12 : listR03) {
                            if (((String) obj12).length() > 0) {
                                arrayList14.add(obj12);
                            }
                        }
                        i19 = 1;
                        char[] cArr4 = new char[1];
                        cArr4[i12] = ' ';
                        Set setX12 = i81.x1(rp8.r0(strL02, cArr4));
                        if (!arrayList14.isEmpty() && setX12.containsAll(arrayList14)) {
                            dMax = Math.max(dMax, 0.75d);
                        }
                    }
                    Integer num3 = ow9Var4.c;
                    if (num3 != null) {
                        int iIntValue = num3.intValue();
                        num = num3;
                        if (iIntValue <= 0) {
                            num = str10;
                        }
                    }
                    Integer num4 = oc9Var2.e;
                    if (num4 != null) {
                        int iIntValue2 = num4.intValue();
                        num2 = num4;
                        if (iIntValue2 <= 0) {
                            num2 = str10;
                        }
                    }
                    Integer numValueOf = (num == 0 || num2 == 0) ? str10 : Integer.valueOf(Math.abs(num.intValue() - num2.intValue()));
                    int i20 = z2 ? 15 : 10;
                    int i21 = (numValueOf == 0 || numValueOf.intValue() <= i20) ? i19 : i12;
                    if (z2 || i == 0 || numValueOf == 0) {
                        c = 2;
                    } else {
                        c = 2;
                        if (numValueOf.intValue() <= 2) {
                            i2 = i19;
                        }
                        if ((dMax >= 0.6d || ((i == 0 && dMax < 0.85d) || i21 == 0)) && i2 == 0) {
                            d = 1.0d;
                            z = i12;
                        } else {
                            d = 1.0d;
                            z = i19;
                        }
                        if (numValueOf != 0) {
                            i3 = i;
                            d2 = 0.5d;
                        } else {
                            i3 = i;
                            double dIntValue = numValueOf.intValue() / i20;
                            if (dIntValue > d) {
                                dIntValue = d;
                            }
                            d2 = d - dIntValue;
                        }
                        double d3 = (d2 * 0.2d) + (0.5d * dMax) + (i3 == 0 ? 0.3d : 0.0d) + (z2 ? 0.0d : 0.05d);
                        sc8 sc8Var2 = new sc8(oc9Var2, dMax, i3, d3, z, numValueOf);
                        linkedHashMap3.putIfAbsent(oc9Var2.a, sc8Var2);
                        if (z != 0 || (sc8Var != null && d3 <= sc8Var.d)) {
                            str6 = str11;
                            it = it3;
                            i6 = i12;
                        } else {
                            str6 = str11;
                            it = it3;
                            i6 = i12;
                            sc8Var = sc8Var2;
                        }
                        str7 = str10;
                        i11 = 10;
                        i7 = 1;
                    }
                    i2 = i12;
                    if (dMax >= 0.6d) {
                        d = 1.0d;
                        z = i12;
                    } else {
                        d = 1.0d;
                        z = i12;
                    }
                    if (numValueOf != 0) {
                    }
                    double d32 = (d2 * 0.2d) + (0.5d * dMax) + (i3 == 0 ? 0.3d : 0.0d) + (z2 ? 0.0d : 0.05d);
                    sc8 sc8Var22 = new sc8(oc9Var2, dMax, i3, d32, z, numValueOf);
                    linkedHashMap3.putIfAbsent(oc9Var2.a, sc8Var22);
                    if (z != 0) {
                        str6 = str11;
                        it = it3;
                        i6 = i12;
                    }
                    str7 = str10;
                    i11 = 10;
                    i7 = 1;
                }
                return sc8Var != null ? sc8Var.a : str7;
            }
            mr7Var3 = vc8Var.n0;
            str5 = vc8Var.m0;
            LinkedHashMap linkedHashMap4 = vc8Var.l0;
            String str16 = vc8Var.k0;
            ow9Var3 = vc8Var.j0;
            tc7Var3 = vc8Var.i0;
            vc7Var2 = vc8Var.h0;
            x32.R(objI);
            linkedHashMap2 = linkedHashMap4;
            str3 = str16;
        }
        vc7Var2.X = false;
        vc8Var.h0 = null;
        vc8Var.i0 = tc7Var3;
        vc8Var.j0 = ow9Var3;
        vc8Var.k0 = str3;
        vc8Var.l0 = linkedHashMap2;
        vc8Var.m0 = null;
        vc8Var.n0 = mr7Var3;
        vc8Var.p0 = 2;
        objI = tc7Var3.I(str5, mr7Var3, vc8Var);
        if (objI != jm1Var) {
            str6 = str3;
            linkedHashMap3 = linkedHashMap2;
            ow9Var4 = ow9Var3;
            tc7Var4 = tc7Var3;
            ur7Var = (ur7) objI;
            if (ur7Var != null) {
            }
        }
        return jm1Var;
    }

    @Override // defpackage.uo9
    public wo A(long j, wo woVar, wo woVar2, wo woVar3) {
        return ((aj0) this.Y).A(j, woVar, woVar2, woVar3);
    }

    @Override // defpackage.ds8
    public String B() {
        return ((gs8) this.Y).Y;
    }

    /* JADX WARN: Code restructure failed: missing block: B:39:0x0183, code lost:
    
        if (r1 == r15) goto L46;
     */
    /* JADX WARN: Removed duplicated region for block: B:27:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0144 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x01ac A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x01ad  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x013a -> B:31:0x0140). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:39:0x0183 -> B:41:0x0186). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object C(ow9 ow9Var, fk1 fk1Var) {
        uc8 uc8Var;
        tc7 tc7Var;
        LinkedHashMap linkedHashMap;
        ow9 ow9Var2;
        Iterator it;
        String str;
        String str2;
        uc8 uc8Var2;
        String str3;
        vc7 vc7Var;
        Iterator it2;
        LinkedHashMap linkedHashMap2;
        oc9 oc9Var;
        if (fk1Var instanceof uc8) {
            uc8Var = (uc8) fk1Var;
            int i = uc8Var.q0;
            if ((i & Integer.MIN_VALUE) != 0) {
                uc8Var.q0 = i - Integer.MIN_VALUE;
                tc7Var = this;
            } else {
                tc7Var = this;
                uc8Var = new uc8(tc7Var, fk1Var);
            }
        }
        Object objD = uc8Var.o0;
        int i2 = uc8Var.q0;
        jm1 jm1Var = jm1.X;
        if (i2 != 0) {
            if (i2 == 1) {
                it = uc8Var.n0;
                vc7Var = uc8Var.m0;
                LinkedHashMap linkedHashMap3 = uc8Var.l0;
                String str4 = uc8Var.k0;
                String str5 = uc8Var.j0;
                String str6 = uc8Var.i0;
                ow9 ow9Var3 = uc8Var.h0;
                x32.R(objD);
                uc8Var2 = uc8Var;
                str3 = str5;
                linkedHashMap = linkedHashMap3;
                ow9Var2 = ow9Var3;
                oc9 oc9Var2 = (oc9) objD;
                if (oc9Var2 == null) {
                    return oc9Var2;
                }
                tc7Var = this;
                str2 = str4;
                str = str6;
                if (it.hasNext()) {
                    it2 = i81.s1(i81.w1(r55.Z(str3, str2))).iterator();
                    if (it2.hasNext()) {
                    }
                    return jm1Var;
                }
                String str7 = (String) it.next();
                uc8Var2.h0 = ow9Var2;
                uc8Var2.i0 = str;
                uc8Var2.j0 = str3;
                uc8Var2.k0 = str2;
                uc8Var2.l0 = linkedHashMap;
                uc8Var2.m0 = vc7Var;
                uc8Var2.n0 = it;
                uc8Var2.q0 = 1;
                Object objD2 = D(vc7Var, tc7Var, ow9Var2, str, linkedHashMap, str7, mr7.SONGS, uc8Var2);
                if (objD2 != jm1Var) {
                    String str8 = str;
                    str4 = str2;
                    objD = objD2;
                    str6 = str8;
                    oc9 oc9Var22 = (oc9) objD;
                    if (oc9Var22 == null) {
                    }
                }
                return jm1Var;
            }
            if (i2 != 2) {
                if (i2 != 3) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                linkedHashMap2 = uc8Var.l0;
                x32.R(objD);
                oc9Var = (oc9) objD;
                if (oc9Var == null) {
                    return oc9Var;
                }
                Collection collectionValues = linkedHashMap2.values();
                collectionValues.getClass();
                ArrayList arrayList = new ArrayList();
                for (Object obj : collectionValues) {
                    sc8 sc8Var = (sc8) obj;
                    if (sc8Var.c && sc8Var.b >= 0.75d) {
                        arrayList.add(obj);
                    }
                }
                sc8 sc8Var2 = (sc8) i81.L0(i81.k1(arrayList, eh9.c0(new tb8((byte) 14), new tb8((byte) 15))));
                if (sc8Var2 != null) {
                    return sc8Var2.a;
                }
                return null;
            }
            it2 = uc8Var.n0;
            vc7Var = uc8Var.m0;
            LinkedHashMap linkedHashMap4 = uc8Var.l0;
            String str9 = uc8Var.j0;
            String str10 = uc8Var.i0;
            ow9 ow9Var4 = uc8Var.h0;
            x32.R(objD);
            uc8Var2 = uc8Var;
            str3 = str9;
            str = str10;
            linkedHashMap = linkedHashMap4;
            ow9Var2 = ow9Var4;
            oc9 oc9Var3 = (oc9) objD;
            if (oc9Var3 != null) {
                return oc9Var3;
            }
            if (it2.hasNext()) {
                uc8Var2.h0 = null;
                uc8Var2.i0 = null;
                uc8Var2.j0 = null;
                uc8Var2.k0 = null;
                uc8Var2.l0 = linkedHashMap;
                uc8Var2.m0 = null;
                uc8Var2.n0 = null;
                uc8Var2.q0 = 3;
                objD = D(vc7Var, this, ow9Var2, str, linkedHashMap, str3, mr7.ALL, uc8Var2);
                if (objD != jm1Var) {
                    linkedHashMap2 = linkedHashMap;
                    oc9Var = (oc9) objD;
                    if (oc9Var == null) {
                    }
                }
            } else {
                String str11 = (String) it2.next();
                uc8Var2.h0 = ow9Var2;
                uc8Var2.i0 = str;
                uc8Var2.j0 = str3;
                uc8Var2.k0 = null;
                uc8Var2.l0 = linkedHashMap;
                uc8Var2.m0 = vc7Var;
                uc8Var2.n0 = it2;
                uc8Var2.q0 = 2;
                objD = D(vc7Var, this, ow9Var2, str, linkedHashMap, str11, mr7.VIDEOS, uc8Var2);
            }
            return jm1Var;
        }
        x32.R(objD);
        Map map = j79.a;
        String str12 = ow9Var.a;
        List list = ow9Var.b;
        String strB = j79.b(str12);
        String str13 = (String) i81.L0(list);
        String strK = str13 != null ? j79.k(str13) : null;
        if (strK == null) {
            strK = "";
        }
        String string = rp8.D0(i81.Q0(r55.Z(strB, i81.Q0(i81.m1(list, 2), " ", null, null, null, 62)), " ", null, null, null, 62)).toString();
        String string2 = rp8.D0(strB + " " + strK).toString();
        String string3 = rp8.D0(ow9Var.a + " " + strK).toString();
        linkedHashMap = new LinkedHashMap();
        vc7 vc7Var2 = new vc7();
        vc7Var2.X = true;
        Iterator it3 = i81.s1(i81.w1(r55.Z(string, string2, string3))).iterator();
        ow9Var2 = ow9Var;
        it = it3;
        str = strB;
        str2 = string2;
        uc8Var2 = uc8Var;
        str3 = string;
        vc7Var = vc7Var2;
        if (it.hasNext()) {
        }
    }

    public void E(lm2 lm2Var, gm2 gm2Var) {
        EditingSession editingSession;
        zd9 zd9Var = (zd9) this.Y;
        zd9Var.c();
        zd9Var.i.g(-1, new oo1(this, lm2Var, gm2Var, (byte) 7));
        if (zd9Var.a()) {
            bz bzVar = new bz();
            if (Looper.myLooper() != zd9Var.o) {
                qi0.p("Transformer is accessed on the wrong thread.");
                return;
            }
            zv1 zv1Var = zd9Var.u;
            int i = (zv1Var == null ? 0 : zv1Var.b(bzVar)) == 2 ? bzVar.a : -1;
            if (zd9Var.y == null) {
                zd9Var.d();
            }
            ad2 ad2Var = zd9Var.y;
            ad2Var.getClass();
            zc2 zc2Var = ad2Var.e;
            EditingEndedEvent.Builder errorCode = ad2Var.a(3).setErrorCode(ad2.f.get(gm2Var.X, 1));
            if (i != -1) {
                errorCode.setFinalProgressPercent(i);
            }
            ad2Var.f(errorCode, lm2Var);
            ArrayList arrayListC = ad2.c(lm2Var.q);
            for (int i2 = 0; i2 < arrayListC.size(); i2++) {
                errorCode.addInputMediaItemInfo(up.k(arrayListC.get(i2)));
            }
            errorCode.setOutputMediaItemInfo(ad2.d(lm2Var));
            EditingEndedEvent editingEndedEventBuild = errorCode.build();
            if (!zc2Var.Y && (editingSession = zc2Var.X) != null) {
                editingSession.reportEditingEndedEvent(editingEndedEventBuild);
                zc2Var.Y = true;
            }
            try {
                fo0.y(zc2Var);
            } catch (Exception e) {
                r55.N("EditingMetricsCollector", "error while closing the metrics reporter", e);
            }
        }
        zd9Var.u = null;
    }

    @Override // defpackage.ds8
    public void F(cs8 cs8Var) {
        gs8 gs8Var = (gs8) this.Y;
        int length = gs8Var.h0.length;
        for (int i = 1; i < length; i++) {
            int i2 = gs8Var.h0[i];
            if (i2 == 1) {
                cs8Var.g(i, gs8Var.i0[i]);
            } else if (i2 == 2) {
                cs8Var.a0(gs8Var.j0[i], i);
            } else if (i2 == 3) {
                String str = gs8Var.k0[i];
                str.getClass();
                cs8Var.n(i, str);
            } else if (i2 == 4) {
                byte[] bArr = gs8Var.l0[i];
                bArr.getClass();
                cs8Var.P(i, bArr);
            } else if (i2 == 5) {
                cs8Var.h(i);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0094  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object G(rv0 rv0Var, f13 f13Var) {
        v58 v58Var;
        ex7 ex7Var;
        int i;
        if (((df1) this.Y) == null) {
            qt6.b("Called runAndWatch on a manager that has been disposed of");
        }
        df1 df1Var = (df1) this.Y;
        if ((df1Var instanceof v58) && (ex7Var = (v58Var = (v58) df1Var).f) != null && !ex7Var.equals(rv0Var)) {
            xo5 xo5Var = new xo5();
            ex7 ex7Var2 = v58Var.f;
            if (ex7Var2 == null) {
                qt6.b("promote must only be called when a manager is managing subscriptions for one channel and needs to start managing them for a second");
            }
            uq5 uq5Var = v58Var.d;
            ArrayList arrayList = xo5Var.c;
            if (uq5Var == null) {
                Object obj = v58Var.b;
                obj.getClass();
                arrayList.add(new uo5(ex7Var2, obj));
            } else {
                Object[] objArr = uq5Var.b;
                long[] jArr = uq5Var.a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i2 = 0;
                    while (true) {
                        long j = jArr[i2];
                        if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i3 = 8;
                            int i4 = 8 - ((~(i2 - length)) >>> 31);
                            int i5 = 0;
                            while (i5 < i4) {
                                if ((j & 255) < 128) {
                                    i = i3;
                                    arrayList.add(new uo5(ex7Var2, objArr[(i2 << 3) + i5]));
                                } else {
                                    i = i3;
                                }
                                j >>= i;
                                i5++;
                                i3 = i;
                            }
                            if (i4 != i3) {
                                break;
                            }
                            if (i2 == length) {
                                break;
                            }
                            i2++;
                        }
                    }
                }
            }
            xo5Var.d();
            v58Var.e();
            this.Y = xo5Var;
        }
        df1 df1Var2 = (df1) this.Y;
        df1Var2.getClass();
        z88 z88VarU = g98.h().u(df1Var2.q(rv0Var));
        df1Var2.c(rv0Var);
        try {
            z88 z88VarJ = z88VarU.j();
            try {
                Object objA = f13Var.a();
                z88VarU.c();
                df1Var2.d();
                return objA;
            } finally {
                z88.q(z88VarJ);
            }
        } catch (Throwable th) {
            z88VarU.c();
            throw th;
        }
    }

    @Override // defpackage.uo9
    public wo H(wo woVar, wo woVar2, wo woVar3) {
        return ((aj0) this.Y).H(woVar, woVar2, woVar3);
    }

    /* JADX WARN: Code restructure failed: missing block: B:42:0x0090, code lost:
    
        if (r10 != 0) goto L34;
     */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0095 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0056 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:32:0x008a -> B:33:0x008d). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object I(String str, mr7 mr7Var, fk1 fk1Var) {
        wc8 wc8Var;
        String str2;
        int i;
        mr7 mr7Var2;
        int i2;
        String str3;
        int i3;
        if (fk1Var instanceof wc8) {
            wc8Var = (wc8) fk1Var;
            int i4 = wc8Var.o0;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                wc8Var.o0 = i4 - Integer.MIN_VALUE;
            } else {
                wc8Var = new wc8(this, fk1Var);
            }
        }
        Object obj = wc8Var.m0;
        int i5 = wc8Var.o0;
        jm1 jm1Var = jm1.X;
        try {
            if (i5 == 0) {
                x32.R(obj);
                str2 = str;
                i = 0;
                mr7Var2 = mr7Var;
                i2 = 2;
                if (i < i2) {
                }
            } else {
                if (i5 != 1) {
                    if (i5 != 2) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    int i6 = wc8Var.k0;
                    int i7 = wc8Var.j0;
                    mr7 mr7Var3 = wc8Var.i0;
                    str3 = wc8Var.h0;
                    x32.R(obj);
                    mr7Var2 = mr7Var3;
                    i2 = i7;
                    i3 = i6;
                    i = i3 + 1;
                    str2 = str3;
                    if (i < i2) {
                        return null;
                    }
                    try {
                    } catch (Exception unused) {
                        str3 = str2;
                        i3 = i;
                        if (i == 0) {
                            wc8Var.h0 = str3;
                            wc8Var.i0 = mr7Var2;
                            wc8Var.j0 = i2;
                            wc8Var.k0 = i3;
                            wc8Var.l0 = i;
                            wc8Var.o0 = 2;
                            if (s38.z0(600L, wc8Var) != jm1Var) {
                                i6 = i3;
                                i7 = i2;
                                mr7Var3 = mr7Var2;
                            }
                        }
                    }
                    aj0 aj0Var = (aj0) this.Y;
                    wc8Var.h0 = str2;
                    wc8Var.i0 = mr7Var2;
                    wc8Var.j0 = i2;
                    wc8Var.k0 = i;
                    wc8Var.l0 = i;
                    wc8Var.o0 = 1;
                    Object objO1 = aj0Var.o1(str2, mr7Var2, true, wc8Var);
                    return objO1 == jm1Var ? jm1Var : objO1;
                }
                int i8 = wc8Var.l0;
                i3 = wc8Var.k0;
                i2 = wc8Var.j0;
                mr7 mr7Var4 = wc8Var.i0;
                String str4 = wc8Var.h0;
                try {
                    x32.R(obj);
                    return obj;
                } catch (Exception unused2) {
                    mr7Var2 = mr7Var4;
                    str3 = str4;
                }
            }
        } catch (CancellationException e) {
            throw e;
        }
    }

    public void J(qs3 qs3Var) {
        ((Region) this.Y).set(qs3Var.a, qs3Var.b, qs3Var.c, qs3Var.d);
    }

    public void K() {
        View viewFindViewById;
        View view = (View) this.Y;
        if (view == null) {
            return;
        }
        if (view.isInEditMode() || view.onCheckIsTextEditor()) {
            view.requestFocus();
            viewFindViewById = view;
        } else {
            viewFindViewById = view.getRootView().findFocus();
        }
        if (viewFindViewById == null) {
            viewFindViewById = view.getRootView().findViewById(R.id.content);
        }
        if (viewFindViewById == null || !viewFindViewById.hasWindowFocus()) {
            return;
        }
        viewFindViewById.post(new zm2((Object) viewFindViewById, (byte) 27));
    }

    @Override // defpackage.qm7
    public boolean N() {
        return true;
    }

    @Override // defpackage.xr9
    public void a() {
        switch (this.X) {
            case 3:
                if (py.b.getAndSet((py) this.Y, vy7.Z) == vy7.Y) {
                    throw null;
                }
                return;
            default:
                ys9 ys9Var = (ys9) this.Y;
                Bitmap bitmap = ys9Var.s;
                if (bitmap != null) {
                    bitmap.recycle();
                }
                ys9Var.s = null;
                Object obj = ys9Var.r;
                ws9 ws9Var = obj instanceof ws9 ? (ws9) obj : null;
                if (ws9Var != null) {
                    ws9Var.b.i();
                    return;
                }
                return;
        }
    }

    @Override // defpackage.xo9, defpackage.uo9
    public boolean b() {
        return false;
    }

    @Override // defpackage.uo9
    public long c(wo woVar, wo woVar2, wo woVar3) {
        return ((aj0) this.Y).c(woVar, woVar2, woVar3);
    }

    @Override // defpackage.bs2
    public float d() {
        return 0.0f;
    }

    @Override // defpackage.k23
    public void e(Object obj) {
        ((vs8) this.Y).run();
    }

    @Override // defpackage.d95
    public void f(Bundle bundle) {
        ((MediaCodec) this.Y).setParameters(bundle);
    }

    @Override // defpackage.d95
    public void g(int i, eq1 eq1Var, long j, int i2) throws MediaCodec.CryptoException {
        ((MediaCodec) this.Y).queueSecureInputBuffer(i, 0, eq1Var.i, j, i2);
    }

    @Override // defpackage.xo
    public yr2 get(int i) {
        switch (this.X) {
            case 25:
                return ((gs2[]) this.Y)[i];
            case 26:
                return (gs2) this.Y;
            default:
                return (yr2) this.Y;
        }
    }

    @Override // defpackage.d95
    public void h(int i, int i2, int i3, long j) throws MediaCodec.CryptoException {
        ((MediaCodec) this.Y).queueInputBuffer(i, 0, i2, j, i3);
    }

    @Override // defpackage.bs2
    public float j(float f, float f2, long j) {
        long j2 = j / 1000000;
        ur2 ur2VarA = ((ut) this.Y).a(f2);
        long j3 = ur2VarA.c;
        return (Math.signum(ur2VarA.a) * ur2VarA.b * hi.a(j3 > 0 ? j2 / j3 : 1.0f).a) + f;
    }

    @Override // defpackage.uo9
    public wo k(long j, wo woVar, wo woVar2, wo woVar3) {
        return ((aj0) this.Y).k(j, woVar, woVar2, woVar3);
    }

    @Override // defpackage.bs2
    public long m(float f) {
        return ((long) (Math.exp(((ut) this.Y).b(f) / (vr2.a - 1.0d)) * 1000.0d)) * 1000000;
    }

    @Override // defpackage.bs2
    public float n(float f, float f2) {
        double dB = ((ut) this.Y).b(f2);
        double d = vr2.a;
        return (Math.signum(f2) * ((float) (Math.exp((d / (d - 1.0d)) * dB) * r8.X * r8.Y))) + f;
    }

    @Override // defpackage.xr9
    public void o(Canvas canvas, float f) {
        canvas.getClass();
        ((ys9) this.Y).b(canvas, f);
    }

    @Override // defpackage.bs2
    public float p(long j, float f) {
        long j2 = j / 1000000;
        ur2 ur2VarA = ((ut) this.Y).a(f);
        long j3 = ur2VarA.c;
        return (((Math.signum(ur2VarA.a) * hi.a(j3 > 0 ? j2 / j3 : 1.0f).b) * ur2VarA.b) / j3) * 1000.0f;
    }

    @Override // defpackage.qs
    public Object q(kq7 kq7Var, Float f, Float f2, h13 h13Var, s88 s88Var) {
        float fFloatValue = f.floatValue();
        float fFloatValue2 = f2.floatValue();
        Object objL = y32.l(kq7Var, Math.signum(fFloatValue2) * Math.abs(fFloatValue), fFloatValue, oz.e(0.0f, fFloatValue2, 28), (li8) this.Y, h13Var, s88Var);
        return objL == jm1.X ? objL : (no) objL;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object r(fk1 fk1Var) {
        wy7 wy7Var;
        if (fk1Var instanceof wy7) {
            wy7Var = (wy7) fk1Var;
            int i = wy7Var.j0;
            if ((i & Integer.MIN_VALUE) != 0) {
                wy7Var.j0 = i - Integer.MIN_VALUE;
            } else {
                wy7Var = new wy7(this, fk1Var);
            }
        }
        Object obj = wy7Var.h0;
        int i2 = wy7Var.j0;
        if (i2 == 0) {
            x32.R(obj);
            throw null;
        }
        if (i2 != 1) {
            qi0.p("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        x32.R(obj);
        if (((py) this.Y).a(vy7.X, vy7.Y)) {
            return dj9.a;
        }
        throw null;
    }

    @Override // defpackage.qm7
    public pm7 s(String str) {
        str.getClass();
        bs8 bs8Var = (bs8) this.Y;
        String databaseName = bs8Var.getDatabaseName();
        if (databaseName == null) {
            if (!str.equals(":memory:")) {
                qi0.m(u06.n("This driver is configured to open an in-memory database but a file-based named '", str, "' was requested."));
                return null;
            }
        } else if (!databaseName.equals(str) && !rp8.v0('/', databaseName, databaseName).equals(rp8.v0('/', str, str))) {
            w57.k("This driver is configured to open a database named '", bs8Var.getDatabaseName(), "' but '", str, "' was requested.");
            return null;
        }
        return new as8(bs8Var.S());
    }

    public int t(int i, int[] iArr) throws uc7 {
        int[] iArr2;
        int[] iArr3;
        int iC;
        int i2;
        p33 p33Var = (p33) this.Y;
        if (iArr.length == 0) {
            w57.a();
            return 0;
        }
        int length = iArr.length;
        if (length <= 1 || iArr[0] != 0) {
            iArr2 = iArr;
        } else {
            int i3 = 1;
            while (i3 < length && iArr[i3] == 0) {
                i3++;
            }
            if (i3 == length) {
                iArr2 = new int[]{0};
            } else {
                int i4 = length - i3;
                int[] iArr4 = new int[i4];
                System.arraycopy(iArr, i3, iArr4, 0, i4);
                iArr2 = iArr4;
            }
        }
        int[] iArr5 = new int[i];
        int i5 = 0;
        boolean z = true;
        while (i5 < i) {
            int i6 = p33Var.a[(p33Var.g ? 1 : 0) + i5];
            if (i6 == 0) {
                i2 = iArr2[iArr2.length - 1];
            } else {
                if (i6 == 1) {
                    iC = 0;
                    for (int i7 : iArr2) {
                        p33 p33Var2 = p33.h;
                        iC ^= i7;
                    }
                } else {
                    iC = iArr2[0];
                    int length2 = iArr2.length;
                    for (int i8 = 1; i8 < length2; i8++) {
                        iC = p33Var.c(i6, iC) ^ iArr2[i8];
                    }
                }
                i2 = iC;
            }
            iArr5[(i - 1) - i5] = i2;
            if (i2 != 0) {
                z = false;
            }
            i5++;
            z = z;
        }
        if (z) {
            return 0;
        }
        q33 q33Var = new q33(p33Var, iArr5);
        q33 q33VarA = p33Var.a(i, 1);
        q33 q33Var2 = p33Var.c;
        if (q33VarA.d() >= q33Var.d()) {
            q33VarA = q33Var;
            q33Var = q33VarA;
        }
        q33 q33Var3 = p33Var.d;
        q33 q33Var4 = q33VarA;
        q33 q33VarA2 = q33Var;
        q33 q33Var5 = q33Var4;
        q33 q33Var6 = q33Var2;
        while (q33Var5.d() * 2 >= i) {
            if (q33Var5.e()) {
                throw new uc7("r_{i-1} was zero");
            }
            int iB = p33Var.b(q33Var5.c(q33Var5.d()));
            q33 q33VarA3 = q33Var2;
            while (q33VarA2.d() >= q33Var5.d() && !q33VarA2.e()) {
                int iD = q33VarA2.d() - q33Var5.d();
                int iC2 = p33Var.c(q33VarA2.c(q33VarA2.d()), iB);
                q33VarA3 = q33VarA3.a(p33Var.a(iD, iC2));
                q33VarA2 = q33VarA2.a(q33Var5.h(iD, iC2));
            }
            q33 q33VarA4 = q33VarA3.g(q33Var3).a(q33Var6);
            if (q33VarA2.d() >= q33Var5.d()) {
                throw new IllegalStateException("Division algorithm failed to reduce polynomial? r: " + q33VarA2 + ", rLast: " + q33Var5);
            }
            q33 q33Var7 = q33VarA2;
            q33VarA2 = q33Var5;
            q33Var5 = q33Var7;
            q33Var6 = q33Var3;
            q33Var3 = q33VarA4;
        }
        int iC3 = q33Var3.c(0);
        if (iC3 == 0) {
            throw new uc7("sigmaTilde(0) was zero");
        }
        int iB2 = p33Var.b(iC3);
        q33[] q33VarArr = {q33Var3.f(iB2), q33Var5.f(iB2)};
        q33 q33Var8 = q33VarArr[0];
        q33 q33Var9 = q33VarArr[1];
        int iD2 = q33Var8.d();
        if (iD2 == 1) {
            iArr3 = new int[]{q33Var8.c(1)};
        } else {
            int[] iArr6 = new int[iD2];
            int i9 = 0;
            for (int i10 = 1; i10 < p33Var.e && i9 < iD2; i10++) {
                if (q33Var8.b(i10) == 0) {
                    iArr6[i9] = p33Var.b(i10);
                    i9++;
                }
            }
            if (i9 != iD2) {
                throw new uc7("Error locator degree does not match number of roots");
            }
            iArr3 = iArr6;
        }
        int length3 = iArr3.length;
        int[] iArr7 = new int[length3];
        for (int i11 = 0; i11 < length3; i11++) {
            int iB3 = p33Var.b(iArr3[i11]);
            int iC4 = 1;
            for (int i12 = 0; i12 < length3; i12++) {
                if (i11 != i12) {
                    int iC5 = p33Var.c(iArr3[i12], iB3);
                    iC4 = p33Var.c(iC4, (iC5 & 1) == 0 ? iC5 | 1 : iC5 & (-2));
                }
            }
            int iC6 = p33Var.c(q33Var9.b(iB3), p33Var.b(iC4));
            iArr7[i11] = iC6;
            if (p33Var.g) {
                iArr7[i11] = p33Var.c(iC6, iB3);
            }
        }
        for (int i13 = 0; i13 < iArr3.length; i13++) {
            int length4 = iArr.length - 1;
            int i14 = iArr3[i13];
            if (i14 == 0) {
                w57.a();
                return 0;
            }
            int i15 = length4 - p33Var.b[i14];
            if (i15 < 0) {
                throw new uc7("Bad error location");
            }
            iArr[i15] = iArr[i15] ^ iArr7[i13];
        }
        return iArr3.length;
    }

    public Integer[] u() {
        StreamConfigurationMap streamConfigurationMap;
        Integer[] numArr = null;
        try {
            streamConfigurationMap = (StreamConfigurationMap) this.Y;
        } catch (IllegalArgumentException e) {
            o32.f0("StreamConfigurationMapCompatBaseImpl", "Failed to get output formats from StreamConfigurationMap", e);
        } catch (NullPointerException e2) {
            o32.f0("StreamConfigurationMapCompatBaseImpl", "Failed to get output formats from StreamConfigurationMap", e2);
        }
        int[] outputFormats = streamConfigurationMap != null ? streamConfigurationMap.getOutputFormats() : null;
        if (outputFormats != null) {
            numArr = new Integer[outputFormats.length];
            int length = outputFormats.length;
            for (int i = 0; i < length; i++) {
                numArr[i] = Integer.valueOf(outputFormats[i]);
            }
        }
        return numArr;
    }

    public long v(int i, Size size) {
        size.getClass();
        StreamConfigurationMap streamConfigurationMap = (StreamConfigurationMap) this.Y;
        if (streamConfigurationMap != null) {
            return streamConfigurationMap.getOutputMinFrameDuration(i, size);
        }
        return 0L;
    }

    public Size[] w(int i) {
        StreamConfigurationMap streamConfigurationMap = (StreamConfigurationMap) this.Y;
        if (streamConfigurationMap != null) {
            return streamConfigurationMap.getOutputSizes(i);
        }
        return null;
    }

    public void y() {
        View view = (View) this.Y;
        if (view != null) {
            ((InputMethodManager) view.getContext().getSystemService("input_method")).hideSoftInputFromWindow(view.getWindowToken(), 0);
        }
    }

    @Override // defpackage.d95
    public void flush() {
    }

    @Override // defpackage.d95
    public void l() {
    }

    @Override // defpackage.d95
    public void shutdown() {
    }

    @Override // defpackage.d95
    public void start() {
    }

    @Override // defpackage.k23
    public void i(Throwable th) {
    }

    public /* synthetic */ tc7(Object obj, byte b) {
        this.X = b;
        this.Y = obj;
    }

    public tc7(float f, float f2, wo woVar) {
        xo tc7Var;
        this.X = (byte) 28;
        int[] iArr = vo9.a;
        if (woVar == null && f == 1.0f && f2 == 1500.0f) {
            tc7Var = ux1.X;
        } else if (woVar != null) {
            tc7Var = new tc7(woVar, f, f2);
        } else {
            tc7Var = new tc7(f, f2);
        }
        this.Y = new aj0(tc7Var);
    }

    public tc7(byte b) {
        this.X = b;
        switch (b) {
            case 13:
                this.Y = new ww1();
                break;
            case 18:
                this.Y = new sw8(new zg8(this));
                break;
            default:
                this.Y = new Region();
                break;
        }
    }

    public tc7(r02 r02Var) {
        this.X = (byte) 9;
        this.Y = new ut(vf8.a, r02Var);
    }

    public tc7(aj0 aj0Var) {
        this.X = (byte) 8;
        aj0Var.getClass();
        this.Y = aj0Var;
    }

    public tc7(bs8 bs8Var) {
        this.X = (byte) 14;
        bs8Var.getClass();
        this.Y = bs8Var;
    }

    public tc7(View view) {
        this.X = (byte) 7;
        if (Build.VERSION.SDK_INT >= 30) {
            mb8 mb8Var = new mb8(view, (byte) 6);
            mb8Var.Z = view;
            this.Y = mb8Var;
            return;
        }
        this.Y = new tc7((Object) view, (byte) 6);
    }

    public tc7(lq0 lq0Var, zn0 zn0Var, rt3 rt3Var) {
        this.X = (byte) 24;
        this.Y = lq0Var;
        new sw8(new qg8((Object) this, (byte) 16));
    }

    public tc7(r55 r55Var) {
        this.X = (byte) 3;
        r55Var.getClass();
        this.Y = rw.w(vy7.X);
    }

    public /* synthetic */ tc7(byte b, boolean z) {
        this.X = b;
    }

    public tc7(xn9 xn9Var) {
        this.X = (byte) 20;
        this.Y = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60L, TimeUnit.SECONDS, new SynchronousQueue(), xn9Var);
    }

    public tc7(wo woVar, float f, float f2) {
        this.X = (byte) 25;
        int iB = woVar.b();
        gs2[] gs2VarArr = new gs2[iB];
        for (int i = 0; i < iB; i++) {
            gs2VarArr[i] = new gs2(f, f2, woVar.a(i));
        }
        this.Y = gs2VarArr;
    }

    public tc7(float f, float f2) {
        this.X = (byte) 26;
        this.Y = new gs2(f, f2);
    }
}
