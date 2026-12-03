package defpackage;

import ai.onnxruntime.R;
import android.content.Context;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class nl6 {
    public static final nl6 a = new nl6();
    public static final e86 b = n62.N(null);
    public static final e86 c = n62.N(null);
    public static final sj8 d;
    public static final sj8 e;
    public static final e86 f;
    public static volatile long g;

    static {
        sj8 sj8VarK = k75.k(le2.X);
        d = sj8VarK;
        e = sj8VarK;
        f = n62.N(null);
    }

    public static void a() {
        b.setValue(null);
        f.setValue(null);
    }

    public static void b(bq bqVar, String str, m18 m18Var) {
        int iB;
        if (m18Var == m18.k0) {
            if (tt3.o0(c(), str)) {
                a();
                return;
            }
            return;
        }
        if (tt3.o0(c(), str)) {
            f.setValue(new g76(str, m18Var));
            return;
        }
        e86 e86Var = jb9.a;
        Context context = bqVar.a;
        switch (m18Var.ordinal()) {
            case 0:
                iB = R.string.share_pl_err_too_old;
                break;
            case 1:
                iB = R.string.share_pl_gone_line;
                break;
            case 2:
                iB = R.string.social_err_offline;
                break;
            case 3:
                iB = R.string.share_pl_err_failed;
                break;
            case 4:
                iB = R.string.share_pl_err_limit;
                break;
            case 5:
                iB = R.string.share_pl_err_rate;
                break;
            case 6:
                p34 p34Var = ua8.a;
                iB = ua8.b(gb8.p0);
                break;
            case 7:
                p34 p34Var2 = ua8.a;
                iB = ua8.b(gb8.h0);
                break;
            case 8:
                p34 p34Var3 = ua8.a;
                iB = ua8.b(gb8.t0);
                break;
            case 9:
                iB = R.string.share_pl_none_shareable;
                break;
            case DictionaryEntry.BASE_FORM /* 10 */:
                iB = R.string.share_pl_err_rejected;
                break;
            default:
                k91.d();
                return;
        }
        wl1.x(context, iB, null);
    }

    public static String c() {
        return (String) b.getValue();
    }

    public static void d(bq bqVar, String str, boolean z) {
        bqVar.getClass();
        str.getClass();
        if (((Set) d.getValue()).contains(str)) {
            return;
        }
        f.setValue(null);
        ck1 ck1Var = bqVar.b;
        px1 px1Var = w32.a;
        rr5.Y(ck1Var, q55.a, null, new ll6(str, bqVar, z, null, (byte) 1), 2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x02af  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x02b4  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x02bc  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x01a1  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x01a5  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0240  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x027a  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x027d  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0283  */
    /* JADX WARN: Type inference failed for: r16v4, types: [u28] */
    /* JADX WARN: Type inference failed for: r23v1, types: [java.lang.String, java.lang.Throwable] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Serializable e(bq bqVar, String str, fk1 fk1Var) throws z08 {
        ml6 ml6Var;
        bq bqVar2;
        fk6 fk6Var;
        bq bqVar3;
        String strF;
        ArrayList arrayList;
        int size;
        int i;
        wl6 wl6Var;
        fk6 fk6Var2;
        wl6 wl6Var2;
        ArrayList arrayList2;
        Integer u28Var;
        int iIntValue;
        Long l;
        Object objA;
        fk6 fk6Var3;
        dm6 dm6Var;
        String str2 = str;
        if (fk1Var instanceof ml6) {
            ml6Var = (ml6) fk1Var;
            int i2 = ml6Var.p0;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                ml6Var.p0 = i2 - Integer.MIN_VALUE;
            } else {
                ml6Var = new ml6(this, fk1Var);
            }
        }
        Object objF = ml6Var.n0;
        int i3 = ml6Var.p0;
        int i4 = 10;
        jm1 jm1Var = jm1.X;
        Integer num = null;
        if (i3 == 0) {
            x32.R(objF);
            tj6 tj6VarW = bqVar.a().w();
            bqVar2 = bqVar;
            ml6Var.h0 = bqVar2;
            ml6Var.i0 = str2;
            ml6Var.p0 = 1;
            objF = tj6VarW.f(str2, ml6Var);
            if (objF != jm1Var) {
            }
            return jm1Var;
        }
        if (i3 != 1) {
            if (i3 != 2) {
                if (i3 != 3) {
                    if (i3 != 4) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    dm6Var = ml6Var.m0;
                    fk6Var3 = ml6Var.j0;
                    x32.R(objF);
                    return new g76(fk6Var3, dm6Var);
                }
                wl6Var2 = ml6Var.l0;
                strF = ml6Var.k0;
                fk6Var2 = ml6Var.j0;
                bqVar3 = ml6Var.h0;
                x32.R(objF);
                q18 q18Var = (q18) objF;
                String str3 = q18Var.a;
                String strB = xl6.b(xl6.a, fk6Var2.b);
                int i5 = wl6Var2.b;
                l = new Long(q18Var.c);
                if (l.longValue() <= 0) {
                    l = null;
                }
                dm6 dm6Var2 = new dm6(i5, l == null ? l.longValue() : System.currentTimeMillis(), str3, strB);
                im6 im6Var = im6.a;
                Context context = bqVar3.a;
                ml6Var.h0 = null;
                ml6Var.i0 = null;
                ml6Var.j0 = fk6Var2;
                ml6Var.k0 = null;
                ml6Var.l0 = null;
                ml6Var.m0 = dm6Var2;
                ml6Var.p0 = 4;
                objA = im6Var.a(context, new z66(strF, dm6Var2, (byte) 10), ml6Var);
                if (objA != jm1Var) {
                    objA = dj9.a;
                }
                if (objA != jm1Var) {
                    fk6Var3 = fk6Var2;
                    dm6Var = dm6Var2;
                    return new g76(fk6Var3, dm6Var);
                }
                return jm1Var;
            }
            fk6Var = ml6Var.j0;
            bqVar2 = ml6Var.h0;
            x32.R(objF);
            bqVar3 = bqVar2;
            xl6 xl6Var = xl6.a;
            strF = xl6.f(fk6Var.a);
            String str4 = fk6Var.b;
            vl6 vl6VarJ = xl6.j((List) objF);
            str4.getClass();
            ArrayList arrayList3 = vl6VarJ.a;
            arrayList = new ArrayList();
            size = arrayList3.size();
            i = 0;
            while (i < size) {
                Object obj = arrayList3.get(i);
                i++;
                Integer num2 = num;
                xb8 xb8Var = (xb8) obj;
                xl6 xl6Var2 = xl6.a;
                xb8Var.getClass();
                String str5 = xb8Var.a;
                str5.getClass();
                if (xl6.b.d(str5)) {
                    String str6 = xb8Var.a;
                    String string = rp8.D0(xb8Var.b).toString();
                    if (string.length() != 0) {
                        str5 = string;
                    }
                    String strA0 = rp8.A0(200, str5);
                    List listS0 = rp8.s0(xb8Var.c, new String[]{", "}, 6);
                    ArrayList arrayList4 = new ArrayList(j81.r0(listS0, i4));
                    Iterator it = listS0.iterator();
                    while (it.hasNext()) {
                        arrayList4.add(rp8.A0(100, rp8.D0((String) it.next()).toString()));
                    }
                    ArrayList arrayList5 = new ArrayList();
                    int size2 = arrayList4.size();
                    int i6 = 0;
                    while (i6 < size2) {
                        ArrayList arrayList6 = arrayList3;
                        Object obj2 = arrayList4.get(i6);
                        i6++;
                        if (((String) obj2).length() > 0) {
                            arrayList5.add(obj2);
                        }
                        arrayList3 = arrayList6;
                    }
                    arrayList2 = arrayList3;
                    List listM1 = i81.m1(arrayList5, 3);
                    String strE = xl6.e(xb8Var.h);
                    Integer num3 = xb8Var.g;
                    u28Var = new u28(str6, strA0, listM1, strE, (num3 == null || 1 > (iIntValue = num3.intValue()) || iIntValue >= 86401) ? num2 : num3);
                } else {
                    arrayList2 = arrayList3;
                    u28Var = num2;
                }
                if (u28Var != null) {
                    arrayList.add(u28Var);
                }
                num = num2;
                arrayList3 = arrayList2;
                i4 = 10;
            }
            ?? r23 = num;
            if (arrayList.isEmpty()) {
                String strA = xl6.a(strF, str4, arrayList);
                byte[] bytes = strA.getBytes(cx0.a);
                bytes.getClass();
                List listSubList = arrayList;
                if (bytes.length > 250000) {
                    ArrayList arrayList7 = new ArrayList(j81.r0(arrayList, 10));
                    int size3 = arrayList.size();
                    int i7 = 0;
                    int i8 = 0;
                    while (i8 < size3) {
                        Object obj3 = arrayList.get(i8);
                        i8++;
                        int i9 = i7 + 1;
                        if (i7 < 0) {
                            r55.l0();
                            throw r23;
                        }
                        u28 u28Var2 = (u28) obj3;
                        if (i7 >= 4) {
                            String str7 = u28Var2.a;
                            String str8 = u28Var2.b;
                            List list = u28Var2.c;
                            Integer num4 = u28Var2.e;
                            str7.getClass();
                            u28Var2 = new u28(str7, str8, list, null, num4);
                        }
                        arrayList7.add(u28Var2);
                        i7 = i9;
                    }
                    listSubList = arrayList7;
                    strA = xl6.a(strF, str4, arrayList7);
                }
                while (true) {
                    byte[] bytes2 = strA.getBytes(cx0.a);
                    bytes2.getClass();
                    if (bytes2.length <= 250000 || listSubList.size() <= 1) {
                        break;
                    }
                    listSubList = listSubList.subList(0, v62.B((listSubList.size() * 9) / 10, 1, listSubList.size() - 1));
                    strA = xl6.a(strF, str4, listSubList);
                }
                wl6Var = new wl6(strA, listSubList.size());
            } else {
                wl6Var = r23;
            }
            if (wl6Var != null) {
                throw new z08(m18.n0);
            }
            js5 js5Var = js5.E0;
            ml6Var.h0 = bqVar3;
            ml6Var.i0 = r23;
            ml6Var.j0 = fk6Var;
            ml6Var.k0 = strF;
            ml6Var.l0 = wl6Var;
            ml6Var.p0 = 3;
            objF = js5Var.T(bqVar3, wl6Var, ml6Var);
            if (objF != jm1Var) {
                fk6Var2 = fk6Var;
                wl6Var2 = wl6Var;
                q18 q18Var2 = (q18) objF;
                String str32 = q18Var2.a;
                String strB2 = xl6.b(xl6.a, fk6Var2.b);
                int i52 = wl6Var2.b;
                l = new Long(q18Var2.c);
                if (l.longValue() <= 0) {
                }
                dm6 dm6Var22 = new dm6(i52, l == null ? l.longValue() : System.currentTimeMillis(), str32, strB2);
                im6 im6Var2 = im6.a;
                Context context2 = bqVar3.a;
                ml6Var.h0 = null;
                ml6Var.i0 = null;
                ml6Var.j0 = fk6Var2;
                ml6Var.k0 = null;
                ml6Var.l0 = null;
                ml6Var.m0 = dm6Var22;
                ml6Var.p0 = 4;
                objA = im6Var2.a(context2, new z66(strF, dm6Var22, (byte) 10), ml6Var);
                if (objA != jm1Var) {
                }
                if (objA != jm1Var) {
                }
            }
            return jm1Var;
        }
        str2 = ml6Var.i0;
        bqVar2 = ml6Var.h0;
        x32.R(objF);
        fk6 fk6Var4 = (fk6) objF;
        if (fk6Var4 == null) {
            throw new z08(m18.h0);
        }
        lt2 lt2VarI = bqVar2.a().w().i(str2);
        ml6Var.h0 = bqVar2;
        ml6Var.i0 = null;
        ml6Var.j0 = fk6Var4;
        ml6Var.p0 = 2;
        Object objU = y12.U(lt2VarI, ml6Var);
        if (objU != jm1Var) {
            objF = objU;
            fk6Var = fk6Var4;
            bqVar3 = bqVar2;
            xl6 xl6Var3 = xl6.a;
            strF = xl6.f(fk6Var.a);
            String str42 = fk6Var.b;
            vl6 vl6VarJ2 = xl6.j((List) objF);
            str42.getClass();
            ArrayList arrayList32 = vl6VarJ2.a;
            arrayList = new ArrayList();
            size = arrayList32.size();
            i = 0;
            while (i < size) {
            }
            ?? r232 = num;
            if (arrayList.isEmpty()) {
            }
            if (wl6Var != null) {
            }
        }
        return jm1Var;
    }
}
