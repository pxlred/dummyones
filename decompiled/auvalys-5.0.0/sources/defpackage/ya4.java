package defpackage;

import android.content.Context;
import android.graphics.Rect;
import android.media.LoudnessCodecController;
import android.media.MediaCodec;
import android.media.MediaFormat;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.RemoteException;
import android.util.Log;
import android.util.Pair;
import android.util.Range;
import android.util.Size;
import android.util.SparseArray;
import android.view.Surface;
import android.view.View;
import android.view.autofill.AutofillManager;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import java.io.IOException;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.TreeSet;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public class ya4 implements g26, nj0, to7, yw, k23, b95, us7 {
    public Object X;
    public Object Y;

    public ya4(byte b) {
        switch (b) {
            case 9:
                this.X = new tq5();
                this.Y = new tq5();
                break;
            case DictionaryEntry.BASE_FORM /* 10 */:
                this.X = new dr5(new p74[16]);
                break;
            case 15:
                this.X = new LinkedHashMap();
                this.Y = new LinkedHashMap();
                break;
            case 28:
                this.X = new dr5(new Reference[16]);
                this.Y = new ReferenceQueue();
                break;
            default:
                bh9 bh9Var = mj7.n;
                Float fValueOf = Float.valueOf(0.0f);
                this.Y = new ro(bh9Var, fValueOf, (wo) bh9Var.a.b(fValueOf), Long.MIN_VALUE, Long.MIN_VALUE, false);
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [kl5] */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4, types: [kl5] */
    /* JADX WARN: Type inference failed for: r4v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [dr5] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [dr5] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    public static void H(p74 p74Var) {
        if (p74Var.T0 > 0) {
            if (p74Var.K0.d == l74.i0 && !p74Var.p() && !p74Var.q() && !p74Var.U0 && p74Var.I()) {
                kl5 kl5Var = (kl5) p74Var.J0.g;
                if ((kl5Var.h0 & 256) != 0) {
                    while (kl5Var != null) {
                        if ((kl5Var.Z & 256) != 0) {
                            c02 c02VarT0 = kl5Var;
                            ?? dr5Var = 0;
                            while (c02VarT0 != 0) {
                                if (c02VarT0 instanceof d53) {
                                    d53 d53Var = (d53) c02VarT0;
                                    d53Var.A0(eh9.x0(d53Var, 256));
                                } else if ((c02VarT0.Z & 256) != 0 && (c02VarT0 instanceof c02)) {
                                    kl5 kl5Var2 = c02VarT0.t0;
                                    int i = 0;
                                    c02VarT0 = c02VarT0;
                                    dr5Var = dr5Var;
                                    while (kl5Var2 != null) {
                                        if ((kl5Var2.Z & 256) != 0) {
                                            i++;
                                            dr5Var = dr5Var;
                                            if (i == 1) {
                                                c02VarT0 = kl5Var2;
                                            } else {
                                                if (dr5Var == 0) {
                                                    dr5Var = new dr5(new kl5[16]);
                                                }
                                                if (c02VarT0 != 0) {
                                                    dr5Var.b(c02VarT0);
                                                    c02VarT0 = 0;
                                                }
                                                dr5Var.b(kl5Var2);
                                            }
                                        }
                                        kl5Var2 = kl5Var2.j0;
                                        c02VarT0 = c02VarT0;
                                        dr5Var = dr5Var;
                                    }
                                    if (i == 1) {
                                    }
                                }
                                c02VarT0 = eh9.t0(dr5Var);
                            }
                        }
                        if ((kl5Var.h0 & 256) == 0) {
                            break;
                        } else {
                            kl5Var = kl5Var.j0;
                        }
                    }
                }
            }
            p74Var.S0 = false;
            dr5 dr5VarZ = p74Var.z();
            Object[] objArr = dr5VarZ.X;
            int i2 = dr5VarZ.Z;
            for (int i3 = 0; i3 < i2; i3++) {
                H((p74) objArr[i3]);
            }
        }
    }

    public static Object J(ya4 ya4Var, String str, Map map, long j, fk1 fk1Var, int i) {
        r81 r81Var;
        Map map2 = (i & 2) != 0 ? he2.X : map;
        long j2 = (i & 4) != 0 ? 6000L : j;
        long j3 = (i & 8) != 0 ? 3000L : 10000L;
        long j4 = (i & 16) != 0 ? j2 : 15000L;
        long j5 = (i & 32) != 0 ? 2097152L : 12582912L;
        ya4Var.getClass();
        try {
            r81Var = new r81((byte) 14);
            r81Var.P(str);
            r81Var.z("User-Agent", "Auvalys (Android)");
            for (Map.Entry entry : map2.entrySet()) {
                r81Var.z((String) entry.getKey(), (String) entry.getValue());
            }
        } catch (IllegalArgumentException unused) {
            r81Var = null;
        }
        int i2 = 0;
        if (r81Var == null) {
            return new pg3(i2);
        }
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) ya4Var.Y;
        StringBuilder sb = new StringBuilder();
        sb.append(j2);
        sb.append("/");
        sb.append(j3);
        String strR = u06.r(sb, "/", j4, "/true");
        Object obj = concurrentHashMap.get(strR);
        byte b = 1;
        if (obj == null) {
            ry5 ry5VarA = ((sy5) ya4Var.X).a();
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            ry5VarA.a(j2, timeUnit);
            ry5VarA.c(j3, timeUnit);
            ry5VarA.d(j4, timeUnit);
            ry5VarA.e(j4, timeUnit);
            ry5VarA.h = true;
            ry5VarA.i = true;
            sy5 sy5Var = new sy5(ry5VarA);
            Object objPutIfAbsent = concurrentHashMap.putIfAbsent(strR, sy5Var);
            obj = objPutIfAbsent == null ? sy5Var : objPutIfAbsent;
        }
        r81Var.t();
        df7 df7VarM = r81Var.m();
        dt0 dt0Var = new dt0(1, a52.N(fk1Var));
        dt0Var.q();
        e77 e77Var = new e77((sy5) obj, df7VarM, false);
        dt0Var.s(new vj0(e77Var, b));
        e77Var.d(new yp(dt0Var, ya4Var, j5));
        return dt0Var.o();
    }

    public static rg3 N(kg7 kg7Var, long j) {
        int i = kg7Var.h0;
        i93 i93Var = kg7Var.j0;
        if (i == 429 || i >= 500) {
            return new og3(u06.k(i, "HTTP "));
        }
        t77 t77Var = kg7Var.k0;
        if (t77Var == null) {
            return new pg3(i);
        }
        if (t77Var.l() > j) {
            return new pg3(i);
        }
        lg0 lg0VarS0 = t77Var.s0();
        lg0VarS0.Z(1 + j);
        if (lg0VarS0.c().Y > j) {
            return new pg3(i);
        }
        String strU = lg0VarS0.c().U(cx0.a);
        if (200 > i || i >= 300) {
            return new pg3(i, rp8.A0(2000, strU));
        }
        if (rp8.e0(strU)) {
            return new pg3(i);
        }
        HashMap map = new HashMap();
        Comparator comparator = String.CASE_INSENSITIVE_ORDER;
        comparator.getClass();
        TreeSet treeSet = new TreeSet(comparator);
        int size = i93Var.size();
        for (int i2 = 0; i2 < size; i2++) {
            treeSet.add(i93Var.b(i2));
        }
        Set<String> setUnmodifiableSet = Collections.unmodifiableSet(treeSet);
        setUnmodifiableSet.getClass();
        for (String str : setUnmodifiableSet) {
            String lowerCase = str.toLowerCase(Locale.ROOT);
            lowerCase.getClass();
            String strA = i93Var.a(str);
            if (strA == null) {
                strA = "";
            }
            map.put(lowerCase, strA);
        }
        return new qg3(i, strU, map);
    }

    @Override // defpackage.b95
    public void A(ArrayList arrayList) {
        ((MediaCodec) this.X).subscribeToVendorParameters(arrayList);
    }

    @Override // defpackage.b95
    public void B(t95 t95Var, Handler handler) {
        ((MediaCodec) this.X).setOnFrameRenderedListener(new cy(this, t95Var, (byte) 1), handler);
    }

    @Override // defpackage.yw
    public ax C(vc2 vc2Var, Looper looper, zw zwVar, oj2 oj2Var) {
        return vc2.d(vc2Var.a) ? new hx7((jx7) this.Y, vc2Var.d) : ((yw) this.X).C(vc2Var, looper, zwVar, oj2Var);
    }

    @Override // defpackage.b95
    public void D(ArrayList arrayList) {
        ((MediaCodec) this.X).unsubscribeFromVendorParameters(arrayList);
    }

    /* JADX WARN: Removed duplicated region for block: B:115:0x03bb  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x045a  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0465  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0485  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x04ad  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x04fc  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0518  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x054a  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0581  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x05a9  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x05ae  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x05bb A[LOOP:17: B:197:0x05b9->B:198:0x05bb, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:201:0x05d5 A[LOOP:18: B:200:0x05d3->B:201:0x05d5, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:204:0x0611  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x0613  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x061d  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x063d  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x0661  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x069c  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x069f  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x06c0  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x06db  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x06f4  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x0774  */
    /* JADX WARN: Removed duplicated region for block: B:275:0x07a5  */
    /* JADX WARN: Removed duplicated region for block: B:283:0x07d3  */
    /* JADX WARN: Removed duplicated region for block: B:354:0x0526 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:367:0x0671 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0302  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x031e  */
    /* JADX WARN: Type inference failed for: r2v21, types: [boolean, int] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public go8 E(int i, cp0 cp0Var, ArrayList arrayList, ArrayList arrayList2, kn0 kn0Var, Range range, boolean z) {
        Pair pair;
        int i2;
        Rect rectO;
        ms8 ms8Var;
        boolean z2;
        boolean z3;
        LinkedHashMap linkedHashMap;
        List list;
        LinkedHashMap linkedHashMap2;
        ArrayList arrayList3;
        Iterator it;
        int size;
        int i3;
        int size2;
        int i4;
        boolean z4;
        int size3;
        int i5;
        boolean z5;
        Iterator it2;
        int size4;
        int i6;
        int size5;
        Range rangeN;
        int i7;
        boolean z6;
        boolean z7;
        Iterator it3;
        int i8;
        ks8 ks8Var;
        int iOrdinal;
        pt8 pt8VarO;
        LinkedHashMap linkedHashMap3;
        ls8 ls8VarA;
        LinkedHashMap linkedHashMap4;
        Iterator it4;
        int size6;
        int i9;
        ms8 ms8Var2;
        cp0Var.getClass();
        kn0Var.getClass();
        range.getClass();
        ArrayList arrayList4 = new ArrayList();
        String strI = cp0Var.i();
        strI.getClass();
        LinkedHashMap linkedHashMap5 = new LinkedHashMap();
        LinkedHashMap linkedHashMap6 = new LinkedHashMap();
        int size7 = arrayList2.size();
        int i10 = 0;
        while (i10 < size7) {
            Object obj = arrayList2.get(i10);
            int i11 = i10 + 1;
            jl9 jl9Var = (jl9) obj;
            z30 z30Var = jl9Var.i;
            if (z30Var == null) {
                qi0.n("Attached stream spec cannot be null for already attached use cases.");
                return null;
            }
            kr0 kr0Var = (kr0) this.Y;
            if (kr0Var == null) {
                qi0.p("Required value was null.");
                return null;
            }
            int iB = jl9Var.h.b();
            int i12 = size7;
            Size sizeC = jl9Var.c();
            if (sizeC == null) {
                qi0.n("Attached surface resolution cannot be null for already attached use cases.");
                return null;
            }
            bp8 bp8VarN = jl9Var.h.n();
            d6.q("No such camera id in supported combination list: ".concat(strI), kr0Var.e.containsKey(strI));
            synchronized (kr0Var.c) {
                ms8Var2 = (ms8) kr0Var.e.get(strI);
            }
            if (ms8Var2 == null) {
                qi0.n("No such camera id in supported combination list: ".concat(strI));
                return null;
            }
            rs8 rs8VarP = ms8Var2.p(i, iB, sizeC, bp8VarN);
            int iB2 = jl9Var.h.b();
            Size sizeC2 = jl9Var.c();
            sizeC2.getClass();
            sb2 sb2Var = z30Var.c;
            ArrayList arrayList5 = new ArrayList();
            if (jl9Var instanceof eo8) {
                Iterator it5 = ((eo8) jl9Var).v.X.iterator();
                while (it5.hasNext()) {
                    arrayList5.add(((jl9) it5.next()).h.o());
                }
            } else {
                arrayList5.add(jl9Var.h.o());
            }
            wg1 wg1Var = z30Var.f;
            int iIntValue = ((Integer) jl9Var.h.a(im9.S, 0)).intValue();
            Range range2 = (Range) jl9Var.h.a(im9.T, z30.h);
            if (range2 == null) {
                qi0.n("Required value was null.");
                return null;
            }
            Boolean bool = (Boolean) jl9Var.h.a(im9.U, Boolean.FALSE);
            Objects.requireNonNull(bool);
            boolean zBooleanValue = bool.booleanValue();
            im9 im9Var = jl9Var.h;
            Size sizeC3 = jl9Var.c();
            sizeC3.getClass();
            d30 d30Var = new d30(rs8VarP, iB2, sizeC2, sb2Var, arrayList5, wg1Var, iIntValue, range2, zBooleanValue, im9Var.r(sizeC3));
            arrayList4.add(d30Var);
            linkedHashMap6.put(d30Var, jl9Var);
            linkedHashMap5.put(jl9Var, z30Var);
            size7 = i12;
            i10 = i11;
        }
        Pair pair2 = new Pair(linkedHashMap5, linkedHashMap6);
        Object obj2 = pair2.second;
        obj2.getClass();
        Map map = (Map) obj2;
        HashMap mapX = wr0.x(arrayList, (lm9) kn0Var.a(kn0.c, lm9.a), (xr0) this.X, range, null);
        String strI2 = cp0Var.i();
        strI2.getClass();
        LinkedHashMap linkedHashMap7 = new LinkedHashMap();
        if (arrayList.isEmpty()) {
            pair = pair2;
            i2 = Integer.MAX_VALUE;
        } else {
            LinkedHashMap linkedHashMap8 = new LinkedHashMap();
            LinkedHashMap linkedHashMap9 = new LinkedHashMap();
            try {
                rectO = cp0Var.o();
            } catch (NullPointerException unused) {
                rectO = null;
            }
            z44 z44Var = new z44(cp0Var, rectO != null ? rd9.f(rectO) : null);
            int size8 = arrayList.size();
            int i13 = 0;
            while (i13 < size8) {
                Object obj3 = arrayList.get(i13);
                i13++;
                jl9 jl9Var2 = (jl9) obj3;
                Object obj4 = mapX.get(jl9Var2);
                if (obj4 == null) {
                    qi0.n("Required value was null.");
                    return null;
                }
                sr0 sr0Var = (sr0) obj4;
                int i14 = size8;
                im9 im9VarO = jl9Var2.o(cp0Var, sr0Var.a, sr0Var.b);
                im9VarO.getClass();
                linkedHashMap8.put(im9VarO, jl9Var2);
                linkedHashMap9.put(im9VarO, z44Var.B(im9VarO));
                size8 = i14;
            }
            mt9 mt9VarI = jp8.i(arrayList, new rm8((Object) mapX, (Object) cp0Var, (byte) 1));
            kr0 kr0Var2 = (kr0) this.Y;
            if (kr0Var2 == null) {
                qi0.p("Required value was null.");
                return null;
            }
            ArrayList arrayList6 = new ArrayList(map.keySet());
            boolean zA = jp8.a(arrayList);
            d6.q("No such camera id in supported combination list: ".concat(strI2), kr0Var2.e.containsKey(strI2));
            synchronized (kr0Var2.c) {
                ms8Var = (ms8) kr0Var2.e.get(strI2);
            }
            if (ms8Var == null) {
                qi0.n("No such camera id in supported combination list: ".concat(strI2));
                return null;
            }
            b42 b42Var = ms8Var.y;
            synchronized (b42Var.d) {
                b42Var.g = b42Var.a();
            }
            if (ms8Var.v == null) {
                ms8Var.b();
            } else {
                ms8Var.v = new e40(ms8Var.l().a, ms8Var.l().b, ms8Var.y.c(), ms8Var.l().d, ms8Var.l().e, ms8Var.l().f, ms8Var.l().g, ms8Var.l().h, ms8Var.l().i);
            }
            Range range3 = ia3.f;
            Set setKeySet = linkedHashMap9.keySet();
            setKeySet.getClass();
            ArrayList arrayList7 = new ArrayList(j81.r0(arrayList6, 10));
            int size9 = arrayList6.size();
            int i15 = 0;
            while (i15 < size9) {
                Object obj5 = arrayList6.get(i15);
                i15++;
                arrayList7.add(Integer.valueOf(((d30) obj5).g));
            }
            Set set = setKeySet;
            ArrayList arrayList8 = new ArrayList(j81.r0(set, 10));
            Iterator it6 = set.iterator();
            while (it6.hasNext()) {
                Integer num = (Integer) ((im9) it6.next()).a(im9.S, 0);
                num.getClass();
                arrayList8.add(num);
            }
            ArrayList arrayListB1 = i81.b1(arrayList7, arrayList8);
            if (arrayListB1.isEmpty()) {
                z2 = false;
                if (z2 && !arrayListB1.isEmpty()) {
                    size6 = arrayListB1.size();
                    i9 = 0;
                    while (i9 < size6) {
                        Object obj6 = arrayListB1.get(i9);
                        i9++;
                        if (((Number) obj6).intValue() != 1) {
                            qi0.n("All sessionTypes should be high-speed when any of them is high-speed");
                            return null;
                        }
                    }
                }
                if (z2) {
                    z3 = zA;
                    linkedHashMap = linkedHashMap9;
                } else {
                    ia3 ia3Var = ms8Var.C;
                    ia3Var.getClass();
                    List listA = ia3.a(i81.s1(linkedHashMap9.values()));
                    ArrayList arrayList9 = new ArrayList();
                    for (Object obj7 : listA) {
                        boolean z8 = zA;
                        if (((List) ia3Var.e.getValue()).contains((Size) obj7)) {
                            arrayList9.add(obj7);
                        }
                        zA = z8;
                    }
                    z3 = zA;
                    linkedHashMap = new LinkedHashMap(r65.g0(linkedHashMap9.size()));
                    Iterator it7 = linkedHashMap9.entrySet().iterator();
                    while (it7.hasNext()) {
                        Map.Entry entry = (Map.Entry) it7.next();
                        Object key = entry.getKey();
                        List list2 = (List) entry.getValue();
                        ArrayList arrayList10 = new ArrayList();
                        Iterator it8 = list2.iterator();
                        while (it8.hasNext()) {
                            Iterator it9 = it7;
                            Object next = it8.next();
                            Iterator it10 = it8;
                            if (arrayList9.contains((Size) next)) {
                                arrayList10.add(next);
                            }
                            it7 = it9;
                            it8 = it10;
                        }
                        linkedHashMap.put(key, arrayList10);
                    }
                }
                i30 i30Var = cp8.a;
                boolean zA2 = cp8.a(arrayList6, i81.s1(linkedHashMap9.keySet()));
                list = ms8Var.D;
                if (list.isEmpty() && zA2) {
                    LinkedHashMap linkedHashMap10 = new LinkedHashMap(r65.g0(linkedHashMap.size()));
                    Iterator it11 = linkedHashMap.entrySet().iterator();
                    while (it11.hasNext()) {
                        Map.Entry entry2 = (Map.Entry) it11.next();
                        Object key2 = entry2.getKey();
                        im9 im9Var2 = (im9) entry2.getKey();
                        List list3 = (List) entry2.getValue();
                        if (im9Var2 instanceof uj3) {
                            uj3 uj3Var = (uj3) im9Var2;
                            i30 i30Var2 = uj3.Y;
                            if (uj3Var.g(i30Var2)) {
                                it4 = it11;
                                if (((Integer) uj3Var.d(i30Var2)).intValue() == 2 && !((Boolean) uj3Var.a(im9.W, Boolean.FALSE)).booleanValue()) {
                                    ArrayList arrayList11 = new ArrayList();
                                    for (Object obj8 : list3) {
                                        if (list.contains((Size) obj8)) {
                                            arrayList11.add(obj8);
                                        }
                                    }
                                    list3 = arrayList11;
                                }
                            } else {
                                it4 = it11;
                            }
                        }
                        linkedHashMap10.put(key2, list3);
                        it11 = it4;
                    }
                    linkedHashMap2 = linkedHashMap10;
                } else {
                    linkedHashMap2 = linkedHashMap;
                }
                List<im9> listS1 = i81.s1(linkedHashMap2.keySet());
                arrayList3 = new ArrayList();
                ArrayList arrayList12 = new ArrayList();
                it = listS1.iterator();
                while (it.hasNext()) {
                    Integer num2 = (Integer) ((im9) it.next()).a(im9.R, 0);
                    num2.getClass();
                    if (!arrayList12.contains(num2)) {
                        arrayList12.add(num2);
                    }
                }
                m81.t0(arrayList12);
                Collections.reverse(arrayList12);
                size = arrayList12.size();
                i3 = 0;
                while (i3 < size) {
                    Object obj9 = arrayList12.get(i3);
                    i3++;
                    int iIntValue2 = ((Number) obj9).intValue();
                    for (im9 im9Var3 : listS1) {
                        ArrayList arrayList13 = arrayList12;
                        int i16 = size;
                        if (iIntValue2 == ((Integer) im9Var3.a(im9.R, 0)).intValue()) {
                            arrayList3.add(Integer.valueOf(listS1.indexOf(im9Var3)));
                        }
                        arrayList12 = arrayList13;
                        size = i16;
                    }
                }
                LinkedHashMap linkedHashMapU = ms8Var.B.u(arrayList6, listS1, arrayList3);
                if (o32.P(3, "CXCP")) {
                    Log.d("CXCP", "resolvedDynamicRanges = " + linkedHashMapU);
                }
                size2 = arrayList6.size();
                i4 = 0;
                while (true) {
                    if (i4 >= size2) {
                        Object obj10 = arrayList6.get(i4);
                        i4++;
                        if (((d30) obj10).b == 4101) {
                            break;
                        }
                    } else {
                        Iterator it12 = linkedHashMap2.keySet().iterator();
                        while (it12.hasNext()) {
                            if (((im9) it12.next()).b() == 4101) {
                            }
                        }
                        z4 = false;
                    }
                }
                z4 = true;
                size3 = arrayList6.size();
                Boolean boolValueOf = null;
                i5 = 0;
                while (i5 < size3) {
                    Object obj11 = arrayList6.get(i5);
                    i5++;
                    boolean z9 = ((d30) obj11).i;
                    boolean z10 = z4;
                    if (boolValueOf != null && !boolValueOf.equals(Boolean.valueOf(z9))) {
                        qi0.p("All isStrictFpsRequired should be the same");
                        return null;
                    }
                    boolValueOf = Boolean.valueOf(z9);
                    z4 = z10;
                }
                z5 = z4;
                it2 = listS1.iterator();
                while (it2.hasNext()) {
                    Boolean bool2 = (Boolean) ((im9) it2.next()).a(im9.U, Boolean.FALSE);
                    Objects.requireNonNull(bool2);
                    if (boolValueOf != null && !boolValueOf.equals(bool2)) {
                        qi0.p("All isStrictFpsRequired should be the same");
                        return null;
                    }
                    boolValueOf = bool2;
                }
                boolean zBooleanValue2 = boolValueOf == null ? boolValueOf.booleanValue() : false;
                Range rangeN2 = z30.h;
                rangeN2.getClass();
                size4 = arrayList6.size();
                i6 = 0;
                while (i6 < size4) {
                    Object obj12 = arrayList6.get(i6);
                    i6++;
                    Range range4 = ((d30) obj12).h;
                    range4.getClass();
                    rangeN2 = ms8.n(range4, rangeN2, zBooleanValue2);
                }
                size5 = arrayList3.size();
                rangeN = rangeN2;
                i7 = 0;
                while (i7 < size5) {
                    Object obj13 = arrayList3.get(i7);
                    i7++;
                    List list4 = listS1;
                    Range range5 = (Range) ((im9) listS1.get(((Number) obj13).intValue())).a(im9.T, z30.h);
                    range5.getClass();
                    rangeN = ms8.n(range5, rangeN, zBooleanValue2);
                    listS1 = list4;
                    linkedHashMapU = linkedHashMapU;
                }
                List list5 = listS1;
                LinkedHashMap linkedHashMap11 = linkedHashMapU;
                boolean zBooleanValue3 = Boolean.valueOf(zBooleanValue2).booleanValue();
                z6 = mt9VarI != mt9.i0;
                if (o32.P(3, "CXCP")) {
                    z7 = z;
                } else {
                    boolean z11 = ms8Var.t;
                    StringBuilder sb = new StringBuilder("getSuggestedStreamSpecifications: isPreviewStabilizationSupported = ");
                    sb.append(z11);
                    sb.append(", isFeatureComboInvocation = ");
                    z7 = z;
                    sb.append(z7);
                    Log.d("CXCP", sb.toString());
                }
                if (!z6 && !ms8Var.t && z7) {
                    qi0.n("Preview stabilization is not supported by the camera.");
                    return null;
                }
                rangeN.getClass();
                it3 = linkedHashMap11.values().iterator();
                while (true) {
                    if (it3.hasNext()) {
                        i8 = 8;
                        break;
                    }
                    i8 = 10;
                    if (((sb2) it3.next()).b == 10) {
                        break;
                    }
                }
                ArrayList arrayList14 = arrayList3;
                pair = pair2;
                List list6 = list5;
                LinkedHashMap linkedHashMap12 = linkedHashMap11;
                ArrayList arrayList15 = arrayList6;
                ms8 ms8Var3 = ms8Var;
                ls8 ls8Var = new ls8(i, i8, z3, mt9VarI, z5, z2, z7, false, rangeN, zBooleanValue3);
                ms8Var3.s(ls8Var);
                Collection collectionValues = linkedHashMap12.values();
                if (z) {
                    ks8Var = ks8.X;
                } else {
                    ?? Contains = collectionValues.contains(sb2.e);
                    Integer num3 = (Integer) rangeN.getUpper();
                    int i17 = Contains;
                    if (num3 != null) {
                        i17 = Contains;
                        if (num3.intValue() == 60) {
                            i17 = Contains + 1;
                        }
                    }
                    if (mt9VarI != mt9.h0) {
                        int i18 = i17;
                        if (mt9VarI == mt9.i0) {
                            i18 = i17 + 1;
                        }
                        if (z5) {
                            i18++;
                        }
                        ks8Var = i18 > 1 ? ks8.Y : i18 == 1 ? ks8.Z : ks8.X;
                    }
                }
                if (o32.P(3, "CXCP")) {
                    Log.d("CXCP", "resolveSpecsByCheckingMethod: checkingMethod = " + ks8Var);
                }
                iOrdinal = ks8Var.ordinal();
                if (iOrdinal != 0) {
                    ls8 ls8VarA2 = ls8.a(ls8Var, false, null, 895);
                    ms8Var3.s(ls8VarA2);
                    pt8VarO = ms8Var3.o(ls8VarA2, arrayList15, linkedHashMap2, list6, arrayList14, linkedHashMap12);
                } else if (iOrdinal == 1) {
                    LinkedHashMap linkedHashMap13 = linkedHashMap2;
                    if (z) {
                        Range range6 = z30.h;
                    }
                    ls8 ls8VarA3 = ls8.a(ls8Var, true, rangeN, 639);
                    ms8Var3.s(ls8VarA3);
                    pt8VarO = ms8Var3.o(ls8VarA3, arrayList15, linkedHashMap13, list6, arrayList14, linkedHashMap12);
                } else {
                    if (iOrdinal != 2) {
                        k91.d();
                        return null;
                    }
                    try {
                        ls8VarA = ls8.a(ls8Var, false, null, 895);
                        ms8Var3.s(ls8VarA);
                        linkedHashMap4 = linkedHashMap2;
                    } catch (IllegalArgumentException e) {
                        e = e;
                        linkedHashMap3 = linkedHashMap2;
                    }
                    try {
                        pt8VarO = ms8Var3.o(ls8VarA, arrayList15, linkedHashMap4, list6, arrayList14, linkedHashMap12);
                    } catch (IllegalArgumentException e2) {
                        e = e2;
                        ms8Var3 = ms8Var3;
                        arrayList15 = arrayList15;
                        linkedHashMap3 = linkedHashMap4;
                        list6 = list6;
                        arrayList14 = arrayList14;
                        linkedHashMap12 = linkedHashMap12;
                        if (o32.P(3, "CXCP")) {
                            Log.d("CXCP", "Failed to find a supported combination without feature combo, trying again with feature combo", e);
                        }
                        ls8 ls8VarA4 = ls8.a(ls8Var, true, null, 895);
                        ms8Var3.s(ls8VarA4);
                        pt8VarO = ms8Var3.o(ls8VarA4, arrayList15, linkedHashMap3, list6, arrayList14, linkedHashMap12);
                        LinkedHashMap linkedHashMap14 = pt8VarO.a;
                        LinkedHashMap linkedHashMap15 = pt8VarO.b;
                        i2 = pt8VarO.c;
                        while (r3.hasNext()) {
                        }
                        while (r1.hasNext()) {
                        }
                        Object obj14 = pair.first;
                        obj14.getClass();
                        return new go8(q65.j0((Map) obj14, linkedHashMap7), i2);
                    }
                }
                LinkedHashMap linkedHashMap142 = pt8VarO.a;
                LinkedHashMap linkedHashMap152 = pt8VarO.b;
                i2 = pt8VarO.c;
                for (Map.Entry entry3 : linkedHashMap8.entrySet()) {
                    Object value = entry3.getValue();
                    Object obj15 = linkedHashMap142.get(entry3.getKey());
                    if (obj15 == null) {
                        qi0.n("Required value was null.");
                        return null;
                    }
                    linkedHashMap7.put(value, obj15);
                }
                for (Map.Entry entry4 : linkedHashMap152.entrySet()) {
                    if (map.containsKey(entry4.getKey())) {
                        Object obj16 = map.get(entry4.getKey());
                        if (obj16 == null) {
                            qi0.n("Required value was null.");
                            return null;
                        }
                        linkedHashMap7.put(obj16, entry4.getValue());
                    }
                }
            } else {
                int size10 = arrayListB1.size();
                int i19 = 0;
                while (i19 < size10) {
                    Object obj17 = arrayListB1.get(i19);
                    i19++;
                    if (((Number) obj17).intValue() == 1) {
                        z2 = true;
                        break;
                    }
                }
                z2 = false;
                if (z2) {
                    size6 = arrayListB1.size();
                    i9 = 0;
                    while (i9 < size6) {
                    }
                }
                if (z2) {
                }
                i30 i30Var3 = cp8.a;
                boolean zA22 = cp8.a(arrayList6, i81.s1(linkedHashMap9.keySet()));
                list = ms8Var.D;
                if (list.isEmpty()) {
                    linkedHashMap2 = linkedHashMap;
                    List<im9> listS12 = i81.s1(linkedHashMap2.keySet());
                    arrayList3 = new ArrayList();
                    ArrayList arrayList122 = new ArrayList();
                    it = listS12.iterator();
                    while (it.hasNext()) {
                    }
                    m81.t0(arrayList122);
                    Collections.reverse(arrayList122);
                    size = arrayList122.size();
                    i3 = 0;
                    while (i3 < size) {
                    }
                    LinkedHashMap linkedHashMapU2 = ms8Var.B.u(arrayList6, listS12, arrayList3);
                    if (o32.P(3, "CXCP")) {
                    }
                    size2 = arrayList6.size();
                    i4 = 0;
                    while (true) {
                        if (i4 >= size2) {
                        }
                    }
                    z4 = true;
                    size3 = arrayList6.size();
                    Boolean boolValueOf2 = null;
                    i5 = 0;
                    while (i5 < size3) {
                    }
                    z5 = z4;
                    it2 = listS12.iterator();
                    while (it2.hasNext()) {
                    }
                    if (boolValueOf2 == null) {
                    }
                    Range rangeN22 = z30.h;
                    rangeN22.getClass();
                    size4 = arrayList6.size();
                    i6 = 0;
                    while (i6 < size4) {
                    }
                    size5 = arrayList3.size();
                    rangeN = rangeN22;
                    i7 = 0;
                    while (i7 < size5) {
                    }
                    List list52 = listS12;
                    LinkedHashMap linkedHashMap112 = linkedHashMapU2;
                    boolean zBooleanValue32 = Boolean.valueOf(zBooleanValue2).booleanValue();
                    if (mt9VarI != mt9.i0) {
                    }
                    if (o32.P(3, "CXCP")) {
                    }
                    if (!z6) {
                    }
                    rangeN.getClass();
                    it3 = linkedHashMap112.values().iterator();
                    while (true) {
                        if (it3.hasNext()) {
                        }
                    }
                    ArrayList arrayList142 = arrayList3;
                    pair = pair2;
                    List list62 = list52;
                    LinkedHashMap linkedHashMap122 = linkedHashMap112;
                    ArrayList arrayList152 = arrayList6;
                    ms8 ms8Var32 = ms8Var;
                    ls8 ls8Var2 = new ls8(i, i8, z3, mt9VarI, z5, z2, z7, false, rangeN, zBooleanValue32);
                    ms8Var32.s(ls8Var2);
                    Collection collectionValues2 = linkedHashMap122.values();
                    if (z) {
                    }
                    if (o32.P(3, "CXCP")) {
                    }
                    iOrdinal = ks8Var.ordinal();
                    if (iOrdinal != 0) {
                    }
                    LinkedHashMap linkedHashMap1422 = pt8VarO.a;
                    LinkedHashMap linkedHashMap1522 = pt8VarO.b;
                    i2 = pt8VarO.c;
                    while (r3.hasNext()) {
                    }
                    while (r1.hasNext()) {
                    }
                }
            }
        }
        Object obj142 = pair.first;
        obj142.getClass();
        return new go8(q65.j0((Map) obj142, linkedHashMap7), i2);
    }

    public Bundle F(String str) {
        xb5 xb5Var = (xb5) this.X;
        if (!xb5Var.b) {
            qi0.p("You can 'consumeRestoredStateForKey' only after the corresponding component has moved to the 'CREATED' state");
            return null;
        }
        Bundle bundle = (Bundle) xb5Var.h;
        if (bundle == null) {
            return null;
        }
        Bundle bundleZ = bundle.containsKey(str) ? t32.z(str, bundle) : null;
        bundle.remove(str);
        if (bundle.isEmpty()) {
            xb5Var.h = null;
        }
        return bundleZ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:6:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void G() {
        Object[] objArr;
        dr5 dr5Var = (dr5) this.X;
        Arrays.sort(dr5Var.X, 0, dr5Var.Z, vv2.h0);
        int i = dr5Var.Z;
        p74[] p74VarArr = (p74[]) this.Y;
        if (p74VarArr != null) {
            int length = p74VarArr.length;
            objArr = p74VarArr;
            if (length < i) {
                objArr = new p74[Math.max(16, i)];
            }
        }
        this.Y = null;
        for (int i2 = 0; i2 < i; i2++) {
            objArr[i2] = dr5Var.X[i2];
        }
        dr5Var.g();
        while (true) {
            i--;
            if (-1 >= i) {
                this.Y = objArr;
                return;
            }
            p74 p74Var = objArr[i];
            p74Var.getClass();
            if (p74Var.S0) {
                H(p74Var);
            }
            objArr[i] = 0;
        }
    }

    public void I() {
        db5 db5Var = (db5) this.Y;
        ph3 ph3Var = db5Var.D;
        if (ph3Var == null || !ph3Var.asBinder().isBinderAlive()) {
            return;
        }
        try {
            db5Var.D.n0(db5Var.c);
        } catch (RemoteException e) {
            r55.q0("MCImplBase", "Error in sending flushCommandQueue", e);
        }
    }

    public AutofillManager K() {
        AutofillManager autofillManager = (AutofillManager) this.Y;
        if (autofillManager != null) {
            return autofillManager;
        }
        AutofillManager autofillManager2 = (AutofillManager) ((Context) this.X).getSystemService(AutofillManager.class);
        if (autofillManager2 != null) {
            this.Y = autofillManager2;
            return autofillManager2;
        }
        qi0.p("Could not locate AutofillManager from context");
        return null;
    }

    public po7 L(String str) {
        po7 po7Var;
        xb5 xb5Var = (xb5) this.X;
        synchronized (((jm8) xb5Var.f)) {
            Iterator it = ((LinkedHashMap) xb5Var.g).entrySet().iterator();
            do {
                po7Var = null;
                if (!it.hasNext()) {
                    break;
                }
                Map.Entry entry = (Map.Entry) it.next();
                String str2 = (String) entry.getKey();
                po7 po7Var2 = (po7) entry.getValue();
                if (tt3.o0(str2, str)) {
                    po7Var = po7Var2;
                }
            } while (po7Var == null);
        }
        return po7Var;
    }

    public void M(View view, int i, boolean z) {
        if (Build.VERSION.SDK_INT >= 27) {
            K().notifyViewVisibilityChanged(view, i, z);
        }
    }

    public void O(String str, po7 po7Var) {
        xb5 xb5Var = (xb5) this.X;
        synchronized (((jm8) xb5Var.f)) {
            if (((LinkedHashMap) xb5Var.g).containsKey(str)) {
                throw new IllegalArgumentException("SavedStateProvider with the given key is already registered");
            }
            ((LinkedHashMap) xb5Var.g).put(str, po7Var);
        }
    }

    public void P() {
        if (!((xb5) this.X).c) {
            qi0.p("Can not perform this action after onSaveInstanceState");
            return;
        }
        oc7 oc7Var = (oc7) this.Y;
        if (oc7Var == null) {
            oc7Var = new oc7(this);
        }
        this.Y = oc7Var;
        try {
            pc4.class.getDeclaredConstructor(null);
            oc7 oc7Var2 = (oc7) this.Y;
            if (oc7Var2 != null) {
                oc7Var2.a.add(pc4.class.getName());
            }
        } catch (NoSuchMethodException e) {
            throw new IllegalArgumentException("Class " + pc4.class.getSimpleName() + " must have default constructor in order to be automatically recreated", e);
        }
    }

    public List Q(CharSequence charSequence) {
        charSequence.getClass();
        wf8 wf8Var = new wf8((tc7) this.Y, this, charSequence);
        ArrayList arrayList = new ArrayList();
        while (wf8Var.hasNext()) {
            arrayList.add((String) wf8Var.next());
        }
        return Collections.unmodifiableList(arrayList);
    }

    public void R() {
        yi8 yi8Var = (yi8) this.X;
        if (yi8Var != null) {
            yi8Var.j(null);
        }
        this.Y = new ro(mj7.n, Float.valueOf(0.0f), null, 60);
    }

    public void S(float f, r02 r02Var, im1 im1Var) {
        if (f <= r02Var.D0(1.0f)) {
            return;
        }
        z88 z88VarC = ww6.c();
        ek1 ek1Var = null;
        h13 h13VarE = z88VarC != null ? z88VarC.e() : null;
        z88 z88VarG = ww6.g(z88VarC);
        try {
            float fFloatValue = ((Number) ((ro) this.Y).Y.getValue()).floatValue();
            yi8 yi8Var = (yi8) this.X;
            if (yi8Var != null) {
                yi8Var.j(null);
            }
            ro roVar = (ro) this.Y;
            if (roVar.j0) {
                this.Y = oz.f0(roVar, fFloatValue - f, 0.0f, 30);
            } else {
                this.Y = new ro(mj7.n, Float.valueOf(-f), null, 60);
            }
            this.X = rr5.Y(im1Var, null, null, new j9(this, ek1Var, (byte) 17), 3);
            ww6.v(z88VarC, z88VarG, h13VarE);
        } catch (Throwable th) {
            ww6.v(z88VarC, z88VarG, h13VarE);
            throw th;
        }
    }

    public void T(boolean z, boolean z2) {
        Context context = (Context) this.X;
        boolean z3 = false;
        if (z && ((WifiManager.WifiLock) this.Y) == null) {
            if (context.checkSelfPermission("android.permission.WAKE_LOCK") != 0) {
                r55.p0("WifiLockManager", "WAKE_LOCK permission not granted, can't acquire wake lock for playback");
                return;
            }
            WifiManager wifiManager = (WifiManager) context.getApplicationContext().getSystemService("wifi");
            if (wifiManager == null) {
                r55.p0("WifiLockManager", "WifiManager is null, therefore not creating the WifiLock.");
                return;
            } else {
                WifiManager.WifiLock wifiLockCreateWifiLock = wifiManager.createWifiLock(3, "ExoPlayer:WifiLockManager");
                this.Y = wifiLockCreateWifiLock;
                wifiLockCreateWifiLock.setReferenceCounted(false);
            }
        }
        WifiManager.WifiLock wifiLock = (WifiManager.WifiLock) this.Y;
        if (wifiLock == null) {
            return;
        }
        if (z && z2) {
            z3 = true;
        }
        if (z3) {
            wifiLock.acquire();
        } else {
            wifiLock.release();
        }
    }

    public void U(it9 it9Var) {
        Handler handler = (Handler) this.X;
        if (handler != null) {
            handler.post(new vl5((Object) this, (Object) it9Var, (byte) 25));
        }
    }

    @Override // defpackage.b95
    public void a() {
        ka4 ka4Var = (ka4) this.Y;
        MediaCodec mediaCodec = (MediaCodec) this.X;
        try {
            int i = Build.VERSION.SDK_INT;
            if (i >= 30 && i < 33) {
                mediaCodec.stop();
            }
            if (i >= 35 && ka4Var != null) {
                ka4Var.f0(mediaCodec);
            }
            mediaCodec.release();
        } catch (Throwable th) {
            if (Build.VERSION.SDK_INT >= 35 && ka4Var != null) {
                ka4Var.f0(mediaCodec);
            }
            mediaCodec.release();
            throw th;
        }
    }

    @Override // defpackage.us7
    public void b(i86 i86Var) {
        ng9 ng9Var = (ng9) this.Y;
        SparseArray sparseArray = ng9Var.g;
        bv0 bv0Var = (bv0) this.X;
        if (i86Var.A() == 0 && (i86Var.A() & 128) != 0) {
            i86Var.O(6);
            int iA = i86Var.a() / 4;
            for (int i = 0; i < iA; i++) {
                i86Var.k(bv0Var.b, 0, 4);
                bv0Var.m(0);
                int iG = bv0Var.g(16);
                bv0Var.o(3);
                if (iG == 0) {
                    bv0Var.o(13);
                } else {
                    int iG2 = bv0Var.g(13);
                    if (sparseArray.get(iG2) == null) {
                        sparseArray.put(iG2, new vs7(new cd9(ng9Var, iG2)));
                        ng9Var.m++;
                    }
                }
            }
            sparseArray.remove(0);
        }
    }

    @Override // defpackage.b95
    public MediaFormat d() {
        return ((MediaCodec) this.X).getOutputFormat();
    }

    @Override // defpackage.k23
    public void e(Object obj) {
        d6.w(null, ((qj0) this.X).a(null));
    }

    @Override // defpackage.b95
    public void f(Bundle bundle) {
        ((MediaCodec) this.X).setParameters(bundle);
    }

    @Override // defpackage.b95
    public void flush() {
        ((MediaCodec) this.X).flush();
    }

    @Override // defpackage.b95
    public void g(int i, eq1 eq1Var, long j, int i2) throws MediaCodec.CryptoException {
        ((MediaCodec) this.X).queueSecureInputBuffer(i, 0, eq1Var.i, j, i2);
    }

    @Override // defpackage.b95
    public void h(int i, int i2, int i3, long j) throws MediaCodec.CryptoException {
        ((MediaCodec) this.X).queueInputBuffer(i, 0, i2, j, i3);
    }

    @Override // defpackage.k23
    public void i(Throwable th) {
        if (th instanceof mt8) {
            d6.w(null, ((tj0) this.Y).cancel(false));
        } else {
            d6.w(null, ((qj0) this.X).a(null));
        }
    }

    @Override // defpackage.b95
    public void j(int i) {
        ((MediaCodec) this.X).releaseOutputBuffer(i, false);
    }

    @Override // defpackage.to7
    public Object m(Object obj) {
        return ((h13) this.Y).b(obj);
    }

    @Override // defpackage.b95
    public void n() {
        ((MediaCodec) this.X).detachOutputSurface();
    }

    @Override // defpackage.b95
    public void o(int i, long j) {
        ((MediaCodec) this.X).releaseOutputBuffer(i, j);
    }

    @Override // defpackage.b95
    public int p() {
        return ((MediaCodec) this.X).dequeueInputBuffer(0L);
    }

    @Override // defpackage.to7
    public Object q(mn7 mn7Var, Object obj) {
        return ((v13) this.X).l(mn7Var, obj);
    }

    @Override // defpackage.b95
    public int r(MediaCodec.BufferInfo bufferInfo) {
        int iDequeueOutputBuffer;
        do {
            iDequeueOutputBuffer = ((MediaCodec) this.X).dequeueOutputBuffer(bufferInfo, 0L);
        } while (iDequeueOutputBuffer == -3);
        return iDequeueOutputBuffer;
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00e4 A[PHI: r10 r12 r14
      0x00e4: PHI (r10v4 java.lang.Integer) = (r10v3 java.lang.Integer), (r10v8 java.lang.Integer) binds: [B:54:0x0111, B:36:0x00da] A[DONT_GENERATE, DONT_INLINE]
      0x00e4: PHI (r12v7 java.lang.Integer) = (r12v5 java.lang.Integer), (r12v3 java.lang.Integer) binds: [B:54:0x0111, B:36:0x00da] A[DONT_GENERATE, DONT_INLINE]
      0x00e4: PHI (r14v15 boolean) = (r14v9 boolean), (r14v18 boolean) binds: [B:54:0x0111, B:36:0x00da] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0161  */
    @Override // defpackage.nj0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void s(e77 e77Var, kg7 kg7Var) throws IOException {
        i93 i93Var;
        int i;
        String strSubstring;
        fl flVar = kg7Var.q0;
        try {
            ((b87) this.X).a(kg7Var, flVar);
            h77 h77VarC = flVar.c();
            i93 i93Var2 = kg7Var.j0;
            int size = i93Var2.size();
            int i2 = 0;
            int i3 = 0;
            boolean z = false;
            boolean z2 = false;
            boolean z3 = false;
            boolean z4 = false;
            Integer numO = null;
            Integer numO2 = null;
            while (i3 < size) {
                if (zp8.G(i93Var2.b(i3), "Sec-WebSocket-Extensions")) {
                    String strF = i93Var2.f(i3);
                    int i4 = i2;
                    while (i4 < strF.length()) {
                        int i5 = 1;
                        int iH = zn9.h(strF, ',', i4, i2, 4);
                        int iG = zn9.g(strF, ';', i4, iH);
                        int iN = zn9.n(i4, iG, strF);
                        String strSubstring2 = strF.substring(iN, zn9.o(iN, iG, strF));
                        i4 = iG + 1;
                        if (strSubstring2.equalsIgnoreCase("permessage-deflate")) {
                            if (z) {
                                z4 = true;
                            }
                            while (i4 < iH) {
                                int iG2 = zn9.g(strF, ';', i4, iH);
                                int iG3 = zn9.g(strF, '=', i4, iG2);
                                int iN2 = zn9.n(i4, iG3, strF);
                                String strSubstring3 = strF.substring(iN2, zn9.o(iN2, iG3, strF));
                                if (iG3 < iG2) {
                                    int iN3 = zn9.n(iG3 + 1, iG2, strF);
                                    String strSubstring4 = strF.substring(iN3, zn9.o(iN3, iG2, strF));
                                    i93Var = i93Var2;
                                    i = size;
                                    strSubstring = (strSubstring4.length() >= 2 && zp8.N(strSubstring4, "\"", false) && rp8.V(strSubstring4, "\"")) ? strSubstring4.substring(i5, strSubstring4.length() - 1) : strSubstring4;
                                } else {
                                    i93Var = i93Var2;
                                    i = size;
                                    strSubstring = null;
                                }
                                i4 = iG2 + 1;
                                if (strSubstring3.equalsIgnoreCase("client_max_window_bits")) {
                                    if (numO != null) {
                                        z4 = true;
                                    }
                                    numO = strSubstring != null ? zp8.O(10, strSubstring) : null;
                                    if (numO == null) {
                                        i93Var2 = i93Var;
                                        size = i;
                                        z4 = true;
                                    } else {
                                        i93Var2 = i93Var;
                                        size = i;
                                    }
                                } else if (strSubstring3.equalsIgnoreCase("client_no_context_takeover")) {
                                    if (z2) {
                                        z4 = true;
                                    }
                                    if (strSubstring != null) {
                                        z4 = true;
                                    }
                                    i93Var2 = i93Var;
                                    size = i;
                                    z2 = true;
                                } else {
                                    if (strSubstring3.equalsIgnoreCase("server_max_window_bits")) {
                                        if (numO2 != null) {
                                            z4 = true;
                                        }
                                        numO2 = strSubstring != null ? zp8.O(10, strSubstring) : null;
                                        if (numO2 == null) {
                                        }
                                    } else if (strSubstring3.equalsIgnoreCase("server_no_context_takeover")) {
                                        if (z3) {
                                            z4 = true;
                                        }
                                        if (strSubstring != null) {
                                            z4 = true;
                                        }
                                        i93Var2 = i93Var;
                                        size = i;
                                        z3 = true;
                                    }
                                    i93Var2 = i93Var;
                                    size = i;
                                    z4 = true;
                                }
                                i5 = 1;
                            }
                            i2 = 0;
                            z = true;
                        } else {
                            i2 = 0;
                            z4 = true;
                        }
                    }
                }
                i3++;
                i2 = i2;
                i93Var2 = i93Var2;
                size = size;
            }
            ((b87) this.X).d = new ax9(z, numO, z2, numO2, z3, z4);
            if (!z4 && numO == null) {
                if (numO2 != null) {
                    ps3 ps3Var = new ps3(8, 15, 1);
                    int iIntValue = numO2.intValue();
                    if (8 > iIntValue || iIntValue > ps3Var.Y) {
                        b87 b87Var = (b87) this.X;
                        synchronized (b87Var) {
                            b87Var.o.clear();
                            b87Var.b(1010, "unexpected Sec-WebSocket-Extensions in response header");
                        }
                    }
                }
            }
            try {
                ((b87) this.X).d(zn9.g + " WebSocket " + ((df7) this.Y).a.g(), h77VarC);
                ((b87) this.X).e();
            } catch (Exception e) {
                ((b87) this.X).c(e, null);
            }
        } catch (IOException e2) {
            ((b87) this.X).c(e2, kg7Var);
            zn9.d(kg7Var);
            if (flVar != null) {
                flVar.a(true, true, null);
            }
        }
    }

    @Override // defpackage.b95
    public void t(int i) {
        ((MediaCodec) this.X).setVideoScalingMode(i);
    }

    @Override // defpackage.g26
    public List u(Integer num) {
        List listU = ((g26) this.X).u(null);
        r78 r78Var = (r78) this.Y;
        int i = r78Var.v;
        return i < 0 ? listU : i81.b1(l80.A(r78Var, num, i, Integer.valueOf(r78Var.D(i, r78Var.b))), listU);
    }

    @Override // defpackage.b95
    public ByteBuffer v(int i) {
        return ((MediaCodec) this.X).getInputBuffer(i);
    }

    @Override // defpackage.b95
    public void w(Surface surface) {
        ((MediaCodec) this.X).setOutputSurface(surface);
    }

    @Override // defpackage.b95
    public ByteBuffer x(int i) {
        return ((MediaCodec) this.X).getOutputBuffer(i);
    }

    @Override // defpackage.nj0
    public void y(e77 e77Var, IOException iOException) {
        ((b87) this.X).c(iOException, null);
    }

    @Override // defpackage.g26
    public boolean z() {
        return ((g26) this.X).z();
    }

    @Override // defpackage.us7
    public void c(ta9 ta9Var, fn2 fn2Var, pg9 pg9Var) {
    }

    public /* synthetic */ ya4(Object obj, Object obj2) {
        this.X = obj;
        this.Y = obj2;
    }

    public /* synthetic */ ya4(Object obj) {
        this.X = obj;
    }

    public ya4(MediaCodec mediaCodec, ka4 ka4Var) {
        this.X = mediaCodec;
        this.Y = ka4Var;
        if (Build.VERSION.SDK_INT < 35 || ka4Var == null) {
            return;
        }
        LoudnessCodecController loudnessCodecController = (LoudnessCodecController) ka4Var.Z;
        if (loudnessCodecController == null || loudnessCodecController.addMediaCodec(mediaCodec)) {
            w02.L(((HashSet) ka4Var.Y).add(mediaCodec));
        }
    }

    public ya4(tc7 tc7Var) {
        rw0 rw0Var = rw0.j0;
        this.Y = tc7Var;
        this.X = rw0Var;
    }

    public ya4(String str, Bundle bundle) {
        if (str != null) {
            this.X = str;
            this.Y = bundle;
        } else {
            qi0.n("The root id in BrowserRoot cannot be null. Use null for BrowserRoot instead");
            throw null;
        }
    }
}
