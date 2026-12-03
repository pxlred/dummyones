package defpackage;

import android.os.Process;
import android.os.SystemClock;
import android.util.Log;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ld3 extends vt8 implements v13 {
    public final /* synthetic */ byte i0 = 0;
    public final /* synthetic */ int j0;
    public final /* synthetic */ Object k0;
    public final /* synthetic */ Object l0;
    public final /* synthetic */ Object m0;
    public final /* synthetic */ Serializable n0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ld3(int i, ek1 ek1Var, jc3 jc3Var, List list, ug7 ug7Var, jd3 jd3Var) {
        super(2, ek1Var);
        this.j0 = i;
        this.k0 = jc3Var;
        this.l0 = list;
        this.m0 = ug7Var;
        this.n0 = jd3Var;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        im1 im1Var = (im1) obj;
        ek1 ek1Var = (ek1) obj2;
        switch (b) {
            case 0:
                ((ld3) o(ek1Var, im1Var)).q(dj9Var);
                return dj9Var;
            default:
                return ((ld3) o(ek1Var, im1Var)).q(dj9Var);
        }
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        byte b = this.i0;
        Serializable serializable = this.n0;
        Object obj2 = this.m0;
        Object obj3 = this.l0;
        Object obj4 = this.k0;
        switch (b) {
            case 0:
                return new ld3(this.j0, ek1Var, (jc3) obj4, (List) obj3, (ug7) obj2, (jd3) serializable);
            default:
                return new ld3((vn3) obj4, (gq1) obj3, (et) obj2, (zc7) serializable, this.j0, ek1Var);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v4, types: [boolean] */
    /* JADX WARN: Type inference failed for: r9v12, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r9v13, types: [ge2] */
    /* JADX WARN: Type inference failed for: r9v8, types: [java.util.ArrayList] */
    @Override // defpackage.t90
    public final Object q(Object obj) {
        ?? arrayList;
        String strA;
        byte b = this.i0;
        int i = this.j0;
        Serializable serializable = this.n0;
        Object obj2 = this.m0;
        Object obj3 = this.l0;
        Object obj4 = this.k0;
        switch (b) {
            case 0:
                ug7 ug7Var = (ug7) obj2;
                x32.R(obj);
                if (i == be3.m) {
                    jc3 jc3Var = (jc3) obj4;
                    cd3 cd3VarA = cd3.a(be3.d(), jc3Var.a, jc3Var.b, jc3Var.c, null, null, null, null, null, null, null, 1016);
                    List list = (List) obj3;
                    if (list != null) {
                        cd3VarA = cd3.a(cd3VarA, null, null, null, null, null, list, null, null, null, null, 991);
                    }
                    cd3 cd3VarA2 = cd3VarA;
                    if (ug7Var != null) {
                        cd3VarA2 = be3.a(cd3VarA2, ug7Var.X);
                    }
                    be3.i(cd3VarA2);
                    if (!be3.e() && ((jd3) serializable) == jd3.X) {
                        Log.i("AuvalysPerf", "home first content " + (SystemClock.elapsedRealtime() - Process.getStartElapsedRealtime()) + " ms after process start (feed " + (ug7Var != null ? "ready" : "late") + ")");
                    }
                    be3.b.setValue(Boolean.TRUE);
                    be3.j(false);
                }
                return dj9.a;
            default:
                x32.R(obj);
                hq1 hq1Var = ((vn3) obj4).a;
                gq1 gq1Var = (gq1) obj3;
                r rVar = new r((et) obj2, (zc7) serializable, i, (byte) 9);
                int i2 = gq1Var.b;
                ArrayList arrayList2 = new ArrayList();
                ?? r4 = gq1Var.d;
                int size = hq1Var.b.size();
                for (int i3 = r4; i3 < size; i3++) {
                    String strA2 = hq1Var.a(i3, i2);
                    if (zp8.N(strA2, "'", false) && rw.Z(strA2.substring(1))) {
                        strA2 = strA2.substring(1);
                    }
                    String string = rp8.D0(strA2).toString();
                    if (string.length() != 0) {
                        int i4 = gq1Var.a;
                        if (i4 == i2) {
                            arrayList = ge2.X;
                        } else {
                            String strA3 = hq1Var.a(i3, i4);
                            if (zp8.N(strA3, "'", false) && rw.Z(strA3.substring(1))) {
                                strA3 = strA3.substring(1);
                            }
                            List listR0 = rp8.S(strA3, ';') ? rp8.r0(strA3, new char[]{';'}) : rp8.r0(strA3, new char[]{','});
                            ArrayList arrayList3 = new ArrayList(j81.r0(listR0, 10));
                            Iterator it = listR0.iterator();
                            while (it.hasNext()) {
                                um2.u((String) it.next(), arrayList3);
                            }
                            arrayList = new ArrayList();
                            int size2 = arrayList3.size();
                            int i5 = 0;
                            while (i5 < size2) {
                                Object obj5 = arrayList3.get(i5);
                                i5++;
                                String str = (String) obj5;
                                if (str.length() > 0) {
                                    gd7 gd7Var = df6.a;
                                    String lowerCase = str.toLowerCase(Locale.ROOT);
                                    lowerCase.getClass();
                                    if (!rp8.R(lowerCase, "kali diputar", false) && !rp8.R(lowerCase, "ditonton", false)) {
                                        gd7 gd7Var2 = df6.b;
                                        gd7Var2.getClass();
                                        if (gd7Var2.X.matcher(lowerCase).find()) {
                                            gd7 gd7Var3 = df6.a;
                                            gd7Var3.getClass();
                                            if (gd7Var3.X.matcher(lowerCase).find()) {
                                            }
                                        }
                                        arrayList.add(obj5);
                                    }
                                }
                            }
                        }
                        Integer num = gq1Var.c;
                        if (num != null) {
                            int iIntValue = num.intValue();
                            gd7 gd7Var4 = tr9.a;
                            strA = tr9.a(hq1Var.a(i3, iIntValue));
                        } else {
                            strA = null;
                        }
                        if (!arrayList.isEmpty() || strA != null) {
                            pn3 pn3Var = new pn3(string, strA, arrayList);
                            arrayList2.add(pn3Var);
                            rVar.l(Integer.valueOf(i3), pn3Var);
                        }
                    }
                }
                return arrayList2;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ld3(vn3 vn3Var, gq1 gq1Var, et etVar, zc7 zc7Var, int i, ek1 ek1Var) {
        super(2, ek1Var);
        this.k0 = vn3Var;
        this.l0 = gq1Var;
        this.m0 = etVar;
        this.n0 = zc7Var;
        this.j0 = i;
    }
}
