package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import android.os.Handler;
import android.os.Looper;
import android.text.TextPaint;
import android.util.Pair;
import android.util.Rational;
import android.util.Size;
import androidx.media3.session.MediaSessionService;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class z44 implements xi0, us7, pn7, k23, ar8 {
    public final /* synthetic */ byte X;
    public Object Y;
    public Object Z;
    public Object h0;

    public z44(eq2 eq2Var, np9 np9Var, mk5 mk5Var) {
        gl5 gl5Var;
        int i;
        int i2;
        this.X = (byte) 5;
        this.h0 = eq2Var;
        this.Y = new ArrayList();
        mk5 mk5Var2 = mk5Var;
        int i3 = 0;
        int i4 = 0;
        while (true) {
            gl5Var = gl5.ECI;
            if (mk5Var2 == null) {
                break;
            }
            int i5 = mk5Var2.c;
            int i6 = i3 + mk5Var2.d;
            mk5 mk5Var3 = mk5Var2.e;
            int i7 = i4;
            gl5 gl5Var2 = mk5Var2.a;
            boolean z = (gl5Var2 == gl5.BYTE && mk5Var3 == null && i5 != 0) || !(mk5Var3 == null || i5 == mk5Var3.c);
            i = z ? 1 : i7;
            if (mk5Var3 == null || mk5Var3.a != gl5Var2 || z) {
                ((ArrayList) this.Y).add(0, new nk5(this, gl5Var2, mk5Var2.b, i5, i6));
                i2 = 0;
            } else {
                i2 = i6;
            }
            if (z) {
                ((ArrayList) this.Y).add(0, new nk5(this, gl5Var, mk5Var2.b, mk5Var2.c, 0));
            }
            i4 = i;
            mk5Var2 = mk5Var3;
            i3 = i2;
        }
        int i8 = i4;
        boolean z2 = eq2Var.X;
        ni2 ni2Var = (ni2) eq2Var.h0;
        if (z2) {
            nk5 nk5Var = (nk5) ((ArrayList) this.Y).get(0);
            if (nk5Var != null && nk5Var.a != gl5Var && i8 != 0) {
                ((ArrayList) this.Y).add(0, new nk5(this, gl5Var, 0, 0, 0));
            }
            ((ArrayList) this.Y).add(((nk5) ((ArrayList) this.Y).get(0)).a == gl5Var ? 1 : 0, new nk5(this, gl5.FNC1_FIRST_POSITION, 0, 0, 0));
        }
        int i9 = np9Var.a;
        int i10 = 26;
        int iD = wl1.D(i9 <= 9 ? 1 : i9 <= 26 ? 2 : 3);
        if (iD == 0) {
            i10 = 9;
        } else if (iD != 1) {
            i = 27;
            i10 = 40;
        } else {
            i = 10;
        }
        int iA = A(np9Var);
        while (i9 < i10 && !oe2.c(iA, np9.c(i9), ni2Var)) {
            i9++;
        }
        while (i9 > i && oe2.c(iA, np9.c(i9 - 1), ni2Var)) {
            i9--;
        }
        this.Z = np9.c(i9);
    }

    public static Rational F(int i, boolean z) {
        if (i == -1 || i == 0) {
            return z ? vw.a : vw.b;
        }
        if (i == 1) {
            return z ? vw.c : vw.d;
        }
        o32.D("SupportedOutputSizesCollector", "Undefined target aspect ratio: " + i);
        return null;
    }

    public static HashMap H(ArrayList arrayList) {
        HashMap map = new HashMap();
        ArrayList arrayListZ = z(arrayList);
        int size = arrayListZ.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayListZ.get(i2);
            i2++;
            map.put((Rational) obj, new ArrayList());
        }
        int size2 = arrayList.size();
        while (i < size2) {
            Object obj2 = arrayList.get(i);
            i++;
            Size size3 = (Size) obj2;
            for (Rational rational : map.keySet()) {
                if (vw.a(rational, size3)) {
                    ((List) map.get(rational)).add(size3);
                }
            }
        }
        return map;
    }

    public static void O(List list, Size size, boolean z) {
        ArrayList arrayList = new ArrayList();
        for (int size2 = list.size() - 1; size2 >= 0; size2--) {
            Size size3 = (Size) list.get(size2);
            if (size3.getWidth() >= size.getWidth() && size3.getHeight() >= size.getHeight()) {
                break;
            }
            arrayList.add(0, size3);
        }
        list.removeAll(arrayList);
        Collections.reverse(list);
        if (z) {
            list.addAll(arrayList);
        }
    }

    public static void P(List list, Size size, boolean z) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            Size size2 = (Size) list.get(i);
            if (size2.getWidth() <= size.getWidth() && size2.getHeight() <= size.getHeight()) {
                break;
            }
            arrayList.add(0, size2);
        }
        list.removeAll(arrayList);
        if (z) {
            list.addAll(arrayList);
        }
    }

    public static ArrayList z(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(vw.a);
        arrayList2.add(vw.c);
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            Size size2 = (Size) obj;
            Rational rational = new Rational(size2.getWidth(), size2.getHeight());
            if (!arrayList2.contains(rational)) {
                int size3 = arrayList2.size();
                int i2 = 0;
                while (true) {
                    if (i2 >= size3) {
                        arrayList2.add(rational);
                        break;
                    }
                    Object obj2 = arrayList2.get(i2);
                    i2++;
                    if (vw.a((Rational) obj2, size2)) {
                        break;
                    }
                }
            }
        }
        return arrayList2;
    }

    public int A(np9 np9Var) {
        ArrayList arrayList = (ArrayList) this.Y;
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            nk5 nk5Var = (nk5) obj;
            int i3 = nk5Var.d;
            gl5 gl5Var = nk5Var.a;
            int iA = gl5Var.a(np9Var);
            int iA2 = iA + 4;
            int iOrdinal = gl5Var.ordinal();
            if (iOrdinal != 1) {
                if (iOrdinal == 2) {
                    iA2 = ((i3 / 2) * 11) + iA2 + (i3 % 2 != 1 ? 0 : 6);
                } else if (iOrdinal == 4) {
                    iA2 += nk5Var.a() * 8;
                } else if (iOrdinal == 5) {
                    iA2 = iA + 12;
                } else if (iOrdinal == 6) {
                    iA2 += i3 * 13;
                }
            } else {
                int i4 = ((i3 / 3) * 10) + iA2;
                int i5 = i3 % 3;
                iA2 = i4 + (i5 != 1 ? i5 == 2 ? 7 : 0 : 4);
            }
            i += iA2;
        }
        return i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00cd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ArrayList B(im9 im9Var) {
        Size[] sizeArr;
        Rational rational;
        cp0 cp0Var = (cp0) this.Y;
        gk3 gk3Var = (gk3) im9Var;
        List list = (List) gk3Var.a(gk3.C, null);
        ArrayList arrayList = list != null ? new ArrayList(list) : null;
        if (arrayList != null) {
            return arrayList;
        }
        wf7 wf7Var = (wf7) gk3Var.a(gk3.B, null);
        List<Pair> list2 = (List) gk3Var.a(gk3.A, null);
        int iB = im9Var.b();
        if (list2 != null) {
            for (Pair pair : list2) {
                if (((Integer) pair.first).intValue() == iB) {
                    sizeArr = (Size[]) pair.second;
                    break;
                }
            }
            sizeArr = null;
        } else {
            sizeArr = null;
        }
        List listAsList = sizeArr == null ? null : Arrays.asList(sizeArr);
        if (listAsList == null) {
            listAsList = cp0Var.F(iB);
        }
        ArrayList arrayList2 = new ArrayList(listAsList);
        Collections.sort(arrayList2, new xc1(true));
        if (arrayList2.isEmpty()) {
            o32.e0("SupportedOutputSizesCollector", "The retrieved supported resolutions from camera info internal is empty. Format is " + iB + ".");
        }
        int i = 0;
        if (wf7Var != null) {
            Size size = (Size) ((gk3) im9Var).a(gk3.z, null);
            gk3Var.u(0);
            if (!((Boolean) im9Var.a(im9.a0, Boolean.FALSE)).booleanValue()) {
                im9Var.b();
            }
            o32.z("SupportedOutputSizesCollector", "useCaseConfig = " + im9Var + ", candidateSizes = " + arrayList2);
            wf7 wf7Var2 = (wf7) gk3Var.d(gk3.B);
            Rational rational2 = (Rational) this.Z;
            t tVar = wf7Var2.a;
            HashMap mapH = H(arrayList2);
            boolean z = rational2 == null || rational2.getNumerator() >= rational2.getDenominator();
            tVar.getClass();
            Rational rationalF = F(0, z);
            ArrayList arrayList3 = new ArrayList(mapH.keySet());
            Collections.sort(arrayList3, new uw(rationalF, rational2));
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            int size2 = arrayList3.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj = arrayList3.get(i2);
                i2++;
                Rational rational3 = (Rational) obj;
                linkedHashMap.put(rational3, (List) mapH.get(rational3));
            }
            if (size != null) {
                Size size3 = p68.a;
                int height = size.getHeight() * size.getWidth();
                Iterator it = linkedHashMap.keySet().iterator();
                while (it.hasNext()) {
                    List<Size> list3 = (List) linkedHashMap.get((Rational) it.next());
                    ArrayList arrayList4 = new ArrayList();
                    for (Size size4 : list3) {
                        if (p68.a(size4) <= height) {
                            arrayList4.add(size4);
                        }
                    }
                    list3.clear();
                    list3.addAll(arrayList4);
                }
            }
            xf7 xf7Var = wf7Var2.b;
            if (xf7Var != null) {
                Iterator it2 = linkedHashMap.keySet().iterator();
                while (it2.hasNext()) {
                    List list4 = (List) linkedHashMap.get((Rational) it2.next());
                    if (!list4.isEmpty()) {
                        boolean z2 = xf7Var.b;
                        if (xf7Var != xf7.c) {
                            Size size5 = xf7Var.a;
                            if (z2 == 0) {
                                boolean zContains = list4.contains(size5);
                                list4.clear();
                                if (zContains) {
                                    list4.add(size5);
                                }
                            } else if (z2 == 1) {
                                O(list4, size5, true);
                            } else if (z2 == 2) {
                                O(list4, size5, false);
                            } else if (z2 == 3) {
                                P(list4, size5, true);
                            } else if (z2 == 4) {
                                P(list4, size5, false);
                            }
                        }
                    }
                }
            }
            ArrayList arrayList5 = new ArrayList();
            Iterator it3 = linkedHashMap.values().iterator();
            while (it3.hasNext()) {
                for (Size size6 : (List) it3.next()) {
                    if (!arrayList5.contains(size6)) {
                        arrayList5.add(size6);
                    }
                }
            }
            return arrayList5;
        }
        b83 b83Var = (b83) this.h0;
        if (arrayList2.isEmpty()) {
            return arrayList2;
        }
        ArrayList arrayList6 = new ArrayList(arrayList2);
        Collections.sort(arrayList6, new xc1(true));
        ArrayList arrayList7 = new ArrayList();
        gk3 gk3Var2 = (gk3) im9Var;
        Size size7 = (Size) gk3Var2.a(gk3.z, null);
        Size size8 = (Size) arrayList6.get(0);
        if (size7 != null) {
            if (p68.a(size8) < size7.getHeight() * size7.getWidth()) {
                size7 = size8;
            }
        }
        Size sizeA = b83Var.a(gk3Var2);
        Size size9 = p68.b;
        int iA = p68.a(size9);
        if (p68.a(size7) < iA) {
            size9 = p68.a;
        } else if (sizeA != null) {
            if (sizeA.getHeight() * sizeA.getWidth() < iA) {
                size9 = sizeA;
            }
        }
        int size10 = arrayList6.size();
        int i3 = 0;
        while (i3 < size10) {
            Object obj2 = arrayList6.get(i3);
            i3++;
            Size size11 = (Size) obj2;
            if (p68.a(size11) <= size7.getHeight() * size7.getWidth()) {
                if (size11.getHeight() * size11.getWidth() >= p68.a(size9) && !arrayList7.contains(size11)) {
                    arrayList7.add(size11);
                }
            }
        }
        if (arrayList7.isEmpty()) {
            throw new IllegalArgumentException("All supported output sizes are filtered out according to current resolution selection settings. \nminSize = " + size9 + "\nmaxSize = " + size7 + "\ninitial size list: " + arrayList6);
        }
        i30 i30Var = gk3.t;
        if (gk3Var2.g(i30Var)) {
            rational = F(((Integer) gk3Var2.d(i30Var)).intValue(), b83Var.c);
        } else {
            Size sizeA2 = b83Var.a(gk3Var2);
            if (sizeA2 != null) {
                ArrayList arrayListZ = z(arrayList7);
                int size12 = arrayListZ.size();
                int i4 = 0;
                while (true) {
                    if (i4 >= size12) {
                        rational = new Rational(sizeA2.getWidth(), sizeA2.getHeight());
                        break;
                    }
                    Object obj3 = arrayListZ.get(i4);
                    i4++;
                    Rational rational4 = (Rational) obj3;
                    if (vw.a(rational4, sizeA2)) {
                        rational = rational4;
                        break;
                    }
                }
            } else {
                rational = null;
            }
        }
        if (sizeA == null) {
            sizeA = (Size) gk3Var2.a(gk3.y, null);
        }
        ArrayList arrayList8 = new ArrayList();
        new HashMap();
        if (rational == null) {
            arrayList8.addAll(arrayList7);
            if (sizeA != null) {
                O(arrayList8, sizeA, true);
                return arrayList8;
            }
        } else {
            HashMap mapH2 = H(arrayList7);
            if (sizeA != null) {
                Iterator it4 = mapH2.keySet().iterator();
                while (it4.hasNext()) {
                    O((List) mapH2.get((Rational) it4.next()), sizeA, true);
                }
            }
            ArrayList arrayList9 = new ArrayList(mapH2.keySet());
            Collections.sort(arrayList9, new uw(rational, (Rational) b83Var.d));
            int size13 = arrayList9.size();
            while (i < size13) {
                Object obj4 = arrayList9.get(i);
                i++;
                for (Size size14 : (List) mapH2.get((Rational) obj4)) {
                    if (!arrayList8.contains(size14)) {
                        arrayList8.add(size14);
                    }
                }
            }
        }
        return arrayList8;
    }

    @Override // defpackage.xi0
    public void C(int[] iArr) {
        iArr[0] = n();
    }

    @Override // defpackage.xi0
    public int D() {
        return x().r.size() + x().a.size() + x().q.size();
    }

    @Override // defpackage.xi0
    public void E(int[] iArr) {
        if (x().a.isEmpty()) {
            iArr[0] = 0;
            return;
        }
        int i = ((f85) i81.J0(x().a)).j + (-x().f);
        if (i > 0) {
            i = 0;
        }
        iArr[0] = Math.abs(i);
    }

    @Override // defpackage.xi0
    public Object G(int i) {
        int size = x().q.size();
        int size2 = x().a.size();
        return i < size ? ((f85) x().q.get(i)).d : (i < size || i >= size + size2) ? i >= size + size2 ? ((f85) x().r.get((i - size) - size2)).d : cj0.c : ((f85) x().a.get(i - size)).d;
    }

    public boolean I() {
        if (((pj8) this.Y).getValue() != this.h0) {
            return true;
        }
        z44 z44Var = (z44) this.Z;
        return z44Var != null && z44Var.I();
    }

    public String J(String str) {
        str.getClass();
        HashMap map = (HashMap) this.Y;
        Object objW = map.get(str);
        if (objW == null) {
            gd7 gd7Var = ku.d;
            objW = y06.W(str);
            map.put(str, objW);
        }
        return (String) objW;
    }

    @Override // defpackage.xi0
    public int K() {
        if (x().a.isEmpty()) {
            return -1;
        }
        long j = ((f85) i81.J0(x().a)).a - x().h;
        if (j < 0) {
            j = 0;
        }
        return (int) j;
    }

    public void L(nh4 nh4Var) {
        cy7 cy7Var = (cy7) this.h0;
        if (cy7Var != null) {
            cy7Var.run();
        }
        cy7 cy7Var2 = new cy7((ei4) this.Y, nh4Var);
        this.h0 = cy7Var2;
        ((Handler) this.Z).postAtFrontOfQueue(cy7Var2);
    }

    public TextPaint M(kp6 kp6Var, float f, float f2) {
        kp6Var.getClass();
        TextPaint textPaint = (TextPaint) this.Z;
        Typeface typeface = (Typeface) ((LinkedHashMap) this.Y).get(kp6Var);
        if (typeface == null) {
            typeface = Typeface.DEFAULT;
        }
        textPaint.setTypeface(typeface);
        textPaint.setTextSize(f);
        textPaint.setLetterSpacing(f2);
        textPaint.setFontFeatureSettings(kp6Var.Y ? "tnum" : null);
        textPaint.setFontVariationSettings(kp6Var.Z == null ? u06.k(kp6Var.X, "'wght' ") : null);
        return textPaint;
    }

    public void N(Object obj) {
        long jD = jl8.d();
        if (jD == w89.a) {
            this.h0 = obj;
            return;
        }
        synchronized (this.Z) {
            s89 s89Var = (s89) ((AtomicReference) this.Y).get();
            int iA = s89Var.a(jD);
            if (iA < 0) {
                ((AtomicReference) this.Y).set(s89Var.b(jD, obj));
            } else {
                s89Var.c[iA] = obj;
            }
        }
    }

    public void Q() {
        tq5 tq5Var = (tq5) this.Y;
        String str = (String) this.Z;
        List list = (List) tq5Var.k(str);
        if (list != null) {
            list.remove((f13) this.h0);
        }
        if (list == null || list.isEmpty()) {
            return;
        }
        tq5Var.m(str, list);
    }

    @Override // defpackage.xi0
    public r02 a() {
        return x().t;
    }

    @Override // defpackage.us7
    public void b(i86 i86Var) {
        long jD;
        long j;
        ((ta9) this.Z).getClass();
        String str = ao9.a;
        ta9 ta9Var = (ta9) this.Z;
        synchronized (ta9Var) {
            try {
                long j2 = ta9Var.c;
                jD = j2 != -9223372036854775807L ? j2 + ta9Var.b : ta9Var.d();
            } finally {
            }
        }
        ta9 ta9Var2 = (ta9) this.Z;
        synchronized (ta9Var2) {
            j = ta9Var2.b;
        }
        if (jD == -9223372036854775807L || j == -9223372036854775807L) {
            return;
        }
        jx2 jx2Var = (jx2) this.Y;
        if (j != jx2Var.t) {
            ix2 ix2VarA = jx2Var.a();
            ix2VarA.s = j;
            jx2 jx2Var2 = new jx2(ix2VarA);
            this.Y = jx2Var2;
            ((vc9) this.h0).g(jx2Var2);
        }
        int iA = i86Var.a();
        ((vc9) this.h0).e(iA, i86Var);
        ((vc9) this.h0).a(jD, 1, iA, 0, null);
    }

    @Override // defpackage.us7
    public void c(ta9 ta9Var, fn2 fn2Var, pg9 pg9Var) {
        this.Z = ta9Var;
        pg9Var.a();
        pg9Var.b();
        vc9 vc9VarE = fn2Var.E(pg9Var.d, 5);
        this.h0 = vc9VarE;
        vc9VarE.g((jx2) this.Y);
    }

    @Override // defpackage.xi0
    public boolean d() {
        return !x().a.isEmpty();
    }

    @Override // defpackage.k23
    public void e(Object obj) {
        r55.e0(true, (tk4) this.Y, (qj0) this.Z, a32.a());
    }

    @Override // defpackage.ar8
    public int f(long j) {
        long[] jArr = (long[]) this.h0;
        int iA = ao9.a(jArr, j, false);
        if (iA < jArr.length) {
            return iA;
        }
        return -1;
    }

    @Override // defpackage.xi0
    public int g() {
        if (x().a.isEmpty()) {
            return -1;
        }
        return o() - 1;
    }

    @Override // defpackage.xi0
    public int h(int i) {
        return x().b;
    }

    @Override // defpackage.k23
    public void i(Throwable th) {
        boolean z = th instanceof CancellationException;
        qj0 qj0Var = (qj0) this.Z;
        if (z) {
            d6.w(null, qj0Var.c(new mt8(((String) this.h0).concat(" cancelled."), th)));
        } else {
            qj0Var.a(null);
        }
    }

    @Override // defpackage.xi0
    public int j() {
        return e32.s(x());
    }

    @Override // defpackage.ar8
    public long k(int i) {
        long[] jArr = (long[]) this.h0;
        w02.A(i >= 0);
        w02.A(i < jArr.length);
        return jArr[i];
    }

    @Override // defpackage.ar8
    public List l(long j) {
        List list = (List) this.Y;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            long[] jArr = (long[]) this.Z;
            int i2 = i * 2;
            if (jArr[i2] <= j && j < jArr[i2 + 1]) {
                jx9 jx9Var = (jx9) list.get(i);
                kq1 kq1Var = jx9Var.a;
                if (kq1Var.e == -3.4028235E38f) {
                    arrayList2.add(jx9Var);
                } else {
                    arrayList.add(kq1Var);
                }
            }
        }
        Collections.sort(arrayList2, new vj6((byte) 10));
        for (int i3 = 0; i3 < arrayList2.size(); i3++) {
            kq1 kq1Var2 = ((jx9) arrayList2.get(i3)).a;
            arrayList.add(new kq1(kq1Var2.a, kq1Var2.b, kq1Var2.c, kq1Var2.d, (-1) - i3, 1, kq1Var2.g, kq1Var2.h, kq1Var2.i, kq1Var2.n, kq1Var2.o, kq1Var2.j, kq1Var2.k, kq1Var2.l, kq1Var2.m, kq1Var2.p, kq1Var2.q, kq1Var2.r));
        }
        return arrayList;
    }

    @Override // defpackage.xi0
    public void m(int[] iArr) {
        iArr[0] = K();
    }

    @Override // defpackage.xi0
    public int n() {
        if (x().a.isEmpty()) {
            return -1;
        }
        long j = ((f85) i81.R0(x().a)).a + x().h;
        long jO = o() - 1;
        if (j > jO) {
            j = jO;
        }
        return (int) j;
    }

    @Override // defpackage.xi0
    public int o() {
        return ((Number) ((v03) this.Y).a()).intValue();
    }

    @Override // defpackage.xi0
    public List p(int i, h13 h13Var) {
        long j = x().u;
        xa4 xa4Var = (xa4) this.h0;
        if (xa4Var != null) {
            return r55.Y(xa4Var.a(i, j, true, new ac4(h13Var, this, (byte) 24)));
        }
        tt3.N0("state");
        throw null;
    }

    @Override // defpackage.ar8
    public int q() {
        return ((long[]) this.h0).length;
    }

    public void r(at8 at8Var, Map.Entry entry) {
        at8 at8Var2 = (at8) entry.getValue();
        o32.z("SurfaceProcessorNode", "     -> outputEdge = " + at8Var2);
        a40 a40Var = null;
        a40 a40Var2 = new a40(at8Var.g.a, ((u30) entry.getKey()).d, at8Var.c ? (ep0) this.Z : null, ((u30) entry.getKey()).f, ((u30) entry.getKey()).g);
        int i = ((u30) entry.getKey()).c;
        at8Var2.getClass();
        kl8.h();
        at8Var2.a();
        d6.w("Consumer can only be linked once.", !at8Var2.j);
        at8Var2.j = true;
        zs8 zs8Var = at8Var2.l;
        nv0 nv0VarN0 = r55.n0(zs8Var.c(), new ys8(at8Var2, zs8Var, i, a40Var2, a40Var), s55.B());
        nv0VarN0.a(new n23(nv0VarN0, new ka4(this, at8Var2), (byte) 0), s55.B());
    }

    public Object s() {
        long jD = jl8.d();
        if (jD == w89.a) {
            return this.h0;
        }
        s89 s89Var = (s89) ((AtomicReference) this.Y).get();
        int iA = s89Var.a(jD);
        if (iA >= 0) {
            return s89Var.c[iA];
        }
        return null;
    }

    @Override // defpackage.xi0
    public int t(int i) {
        int size = x().q.size();
        int size2 = x().a.size();
        if (i < size) {
            return ((f85) x().q.get(i)).a;
        }
        if (i >= size && i < size + size2) {
            return ((f85) x().a.get(i - size)).a;
        }
        if (i >= size + size2) {
            return ((f85) x().r.get((i - size) - size2)).a;
        }
        return -1;
    }

    public String toString() {
        switch (this.X) {
            case 5:
                StringBuilder sb = new StringBuilder();
                ArrayList arrayList = (ArrayList) this.Y;
                int size = arrayList.size();
                nk5 nk5Var = null;
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    nk5 nk5Var2 = (nk5) obj;
                    if (nk5Var != null) {
                        sb.append(",");
                    }
                    sb.append(nk5Var2.toString());
                    nk5Var = nk5Var2;
                }
                return sb.toString();
            case 6:
                StringBuilder sb2 = new StringBuilder(32);
                sb2.append((String) this.Y);
                sb2.append('{');
                ya4 ya4Var = (ya4) ((ya4) this.Z).Y;
                String str = "";
                while (ya4Var != null) {
                    Object obj2 = ya4Var.X;
                    sb2.append(str);
                    if (obj2 == null || !obj2.getClass().isArray()) {
                        sb2.append(obj2);
                    } else {
                        String strDeepToString = Arrays.deepToString(new Object[]{obj2});
                        sb2.append((CharSequence) strDeepToString, 1, strDeepToString.length() - 1);
                    }
                    ya4Var = (ya4) ya4Var.Y;
                    str = ", ";
                }
                sb2.append('}');
                return sb2.toString();
            default:
                return super.toString();
        }
    }

    public long v(long j) {
        long[] jArr = (long[]) this.Z;
        w02.A((j == -9223372036854775807L || j == Long.MIN_VALUE) ? false : true);
        w02.A(j >= 0);
        int iD = ao9.d(jArr, j, true);
        return ao9.y(j - jArr[iD], ((float[]) this.h0)[iD]) + ((long[]) this.Y)[iD];
    }

    @Override // defpackage.xi0
    public void w(int[] iArr) {
        if (x().a.isEmpty()) {
            iArr[0] = 0;
        } else {
            iArr[0] = Math.abs(((((f85) i81.R0(x().a)).j + x().b) + x().c) - x().g);
        }
    }

    public n66 x() {
        n66 n66Var = (n66) this.Z;
        if (n66Var != null) {
            return n66Var;
        }
        tt3.N0("layoutInfo");
        throw null;
    }

    public long y(long j) {
        long[] jArr = (long[]) this.Y;
        w02.A((j == -9223372036854775807L || j == Long.MIN_VALUE) ? false : true);
        w02.A(j >= 0);
        int iD = ao9.d(jArr, j, true);
        return ao9.w(j - jArr[iD], ((float[]) this.h0)[iD]) + ((long[]) this.Z)[iD];
    }

    @Override // defpackage.xi0
    public int u(int i) {
        return i;
    }

    public z44(byte b) {
        this.X = b;
        switch (b) {
            case 3:
                break;
            case DictionaryEntry.READING /* 11 */:
                long[] jArr = jp7.a;
                this.Y = new tq5();
                break;
            case 16:
                this.Y = new AtomicReference(sg0.r);
                this.Z = new Object();
                break;
            case 24:
                this.Y = new WeakHashMap();
                this.Z = new WeakHashMap();
                this.h0 = new WeakHashMap();
                break;
            default:
                this.Y = new HashMap();
                this.Z = new HashMap();
                this.h0 = new HashMap();
                break;
        }
    }

    public z44(ac7 ac7Var) {
        this.X = (byte) 7;
        this.Y = new ny(0);
        this.Z = new r81((byte) 1);
        this.h0 = new ra4(this, ac7Var, (byte) 23);
    }

    public z44(MediaSessionService mediaSessionService) {
        this.X = (byte) 14;
        this.Y = new ei4(mediaSessionService, true);
        this.Z = new Handler(Looper.getMainLooper());
    }

    public z44(i36 i36Var) {
        this.X = (byte) 15;
        this.Y = i36Var;
        this.Z = rw.u(1);
        this.h0 = rw.w(b41.a);
    }

    public z44(ArrayList arrayList) {
        this.X = (byte) 25;
        this.Y = Collections.unmodifiableList(new ArrayList(arrayList));
        this.Z = new long[arrayList.size() * 2];
        for (int i = 0; i < arrayList.size(); i++) {
            jx9 jx9Var = (jx9) arrayList.get(i);
            int i2 = i * 2;
            long[] jArr = (long[]) this.Z;
            jArr[i2] = jx9Var.b;
            jArr[i2 + 1] = jx9Var.c;
        }
        long[] jArr2 = (long[]) this.Z;
        long[] jArrCopyOf = Arrays.copyOf(jArr2, jArr2.length);
        this.h0 = jArrCopyOf;
        Arrays.sort(jArrCopyOf);
    }

    public z44(v03 v03Var) {
        this.X = (byte) 8;
        this.Y = v03Var;
    }

    public z44(cp0 cp0Var, Size size) {
        Rational rational;
        this.X = (byte) 18;
        this.Y = cp0Var;
        cp0Var.f();
        cp0Var.t();
        if (size != null) {
            rational = new Rational(size.getWidth(), size.getHeight());
        } else {
            List listF = cp0Var.F(256);
            if (listF.isEmpty()) {
                rational = null;
            } else {
                Size size2 = (Size) Collections.max(listF, new xc1(false));
                rational = new Rational(size2.getWidth(), size2.getHeight());
            }
        }
        this.Z = rational;
        b83 b83Var = new b83();
        b83Var.a = cp0Var.f();
        b83Var.b = cp0Var.t();
        b83Var.d = rational;
        b83Var.c = rational == null || rational.getNumerator() >= rational.getDenominator();
        this.h0 = b83Var;
    }

    public z44(xd5 xd5Var) {
        this.X = (byte) 21;
        this.Y = xd5Var;
        List list = (List) xd5Var.Y;
        this.Z = new hs3(list.size(), (byte) 3);
        this.h0 = new double[list.size()];
    }

    public z44(ep0 ep0Var, yx1 yx1Var) {
        this.X = (byte) 19;
        this.Z = ep0Var;
        this.Y = yx1Var;
    }

    public z44(s57 s57Var) {
        this.X = (byte) 17;
        long[] jArrCopyOf = new long[32];
        long[] jArrCopyOf2 = new long[32];
        ArrayList arrayList = new ArrayList();
        float fZ = s57Var.z(0L);
        jArrCopyOf = jArrCopyOf.length == 0 ? Arrays.copyOf(jArrCopyOf, 0 * 2) : jArrCopyOf;
        long[] jArr = jArrCopyOf;
        int i = 0 + 1;
        jArrCopyOf[0] = 0;
        jArrCopyOf2 = jArrCopyOf2.length == 0 ? Arrays.copyOf(jArrCopyOf2, 0 * 2) : jArrCopyOf2;
        long[] jArrCopyOf3 = jArrCopyOf2;
        int i2 = 0 + 1;
        jArrCopyOf2[0] = 0;
        arrayList.add(Float.valueOf(fZ));
        long jY = s57Var.y(0L);
        w02.L(fZ > 0.0f);
        int i3 = i;
        int i4 = i2;
        float fZ2 = fZ;
        long[] jArrCopyOf4 = jArr;
        long j = 0;
        long jY2 = 0;
        long jY3 = jY;
        while (jY3 != -9223372036854775807L) {
            w02.L(jY3 > j);
            w02.L(fZ2 > 0.0f);
            jY2 += ao9.y(jY3 - j, fZ2);
            fZ2 = s57Var.z(jY3);
            jArrCopyOf4 = i3 == jArrCopyOf4.length ? Arrays.copyOf(jArrCopyOf4, i3 * 2) : jArrCopyOf4;
            long[] jArr2 = jArrCopyOf4;
            int i5 = i3 + 1;
            jArrCopyOf4[i3] = jY2;
            if (i4 == jArrCopyOf3.length) {
                jArrCopyOf3 = Arrays.copyOf(jArrCopyOf3, i4 * 2);
            }
            jArrCopyOf3[i4] = jY3;
            arrayList.add(Float.valueOf(fZ2));
            jArrCopyOf4 = jArr2;
            i3 = i5;
            j = jY3;
            jY3 = s57Var.y(jY3);
            jArrCopyOf3 = jArrCopyOf3;
            i4++;
        }
        this.Y = Arrays.copyOf(jArrCopyOf4, i3);
        this.Z = Arrays.copyOf(jArrCopyOf3, i4);
        Object[] array = arrayList.toArray();
        int length = array.length;
        float[] fArr = new float[length];
        for (int i6 = 0; i6 < length; i6++) {
            Object obj = array[i6];
            obj.getClass();
            fArr[i6] = ((Number) obj).floatValue();
        }
        this.h0 = fArr;
    }

    public z44(Context context) {
        Typeface typefaceH;
        this.X = (byte) 12;
        context.getClass();
        dg2 dg2Var = kp6.n0;
        int iG0 = r65.g0(j81.r0(dg2Var, 10));
        LinkedHashMap linkedHashMap = new LinkedHashMap(iG0 < 16 ? 16 : iG0);
        u1 u1Var = new u1(dg2Var, (byte) 0);
        while (u1Var.hasNext()) {
            Object next = u1Var.next();
            kp6 kp6Var = (kp6) next;
            String str = kp6Var.Z;
            short s = kp6Var.X;
            if (str != null) {
                typefaceH = x33.h(x33.a, context, str, s);
            } else {
                typefaceH = x33.h(x33.a, context, "plus_jakarta_sans", s);
            }
            linkedHashMap.put(next, typefaceH);
        }
        this.Y = linkedHashMap;
        this.Z = new TextPaint(129);
        this.h0 = new dp5(this, (byte) 3);
    }

    public z44(String str, byte b) {
        this.X = b;
        switch (b) {
            case 9:
                ix2 ix2Var = new ix2();
                ix2Var.m = tj5.k("video/mp2t");
                ix2Var.n = tj5.k(str);
                this.Y = new jx2(ix2Var);
                break;
            default:
                ya4 ya4Var = new ya4();
                this.Z = ya4Var;
                this.h0 = ya4Var;
                this.Y = str;
                break;
        }
    }

    public z44(qh9 qh9Var, z44 z44Var) {
        this.X = (byte) 23;
        this.Y = qh9Var;
        this.Z = z44Var;
        this.h0 = qh9Var.getValue();
    }

    public z44(int i) {
        this.X = (byte) 22;
        this.Y = i != 1 ? new l78(i) : null;
    }

    public /* synthetic */ z44(Object obj, Object obj2, Object obj3, byte b) {
        this.X = b;
        this.Y = obj;
        this.Z = obj2;
        this.h0 = obj3;
    }

    public z44(jb5 jb5Var) {
        this.X = (byte) 2;
        this.h0 = jb5Var;
        this.Y = new k85(this);
    }

    public z44(jc5 jc5Var) {
        this.X = (byte) 4;
        this.Z = jc5Var;
    }
}
