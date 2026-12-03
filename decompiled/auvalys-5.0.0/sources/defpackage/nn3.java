package defpackage;

import android.util.Log;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class nn3 {
    public static final nn3 a = new nn3();
    public static final gd7 b = new gd7("[^\\p{L}\\p{N}]+");

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:24:0x006b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(bq bqVar, pn3 pn3Var, fk1 fk1Var) {
        in3 in3Var;
        pn3 pn3Var2;
        pn3 pn3Var3;
        String str;
        oc9 oc9Var;
        List list;
        if (fk1Var instanceof in3) {
            in3Var = (in3) fk1Var;
            int i = in3Var.l0;
            if ((i & Integer.MIN_VALUE) != 0) {
                in3Var.l0 = i - Integer.MIN_VALUE;
            } else {
                in3Var = new in3(this, fk1Var);
            }
        }
        Object objC = in3Var.j0;
        int i2 = in3Var.l0;
        byte b2 = 1;
        Object obj = null;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        if (i2 == 0) {
            x32.R(objC);
            String str2 = pn3Var.c;
            String strN = pn3Var.a;
            Object obj2 = jm1.X;
            if (str2 != null) {
                jn3 jn3Var = new jn3(bqVar, str2, objArr2 == true ? 1 : 0, (byte) 0);
                in3Var.h0 = pn3Var;
                in3Var.i0 = str2;
                in3Var.l0 = 1;
                Object objC2 = a.c(jn3Var, in3Var);
                if (objC2 != obj2) {
                    pn3Var3 = pn3Var;
                    str = str2;
                    objC = objC2;
                    oc9Var = (oc9) objC;
                    if (oc9Var == null) {
                    }
                }
            } else if (!rp8.e0(strN)) {
                if (!pn3Var.b.isEmpty()) {
                    strN = u06.n(strN, " - ", i81.Q0(pn3Var.b, ", ", null, null, null, 62));
                }
                h13 jn3Var2 = new jn3(bqVar, strN, objArr == true ? 1 : 0, b2);
                in3Var.h0 = pn3Var;
                in3Var.i0 = null;
                in3Var.l0 = 2;
                objC = c(jn3Var2, in3Var);
                if (objC != obj2) {
                    pn3Var2 = pn3Var;
                    list = (List) objC;
                    if (list == null) {
                    }
                    if (!list.isEmpty()) {
                    }
                }
            }
            return obj2;
        }
        if (i2 == 1) {
            String str3 = in3Var.i0;
            pn3Var3 = in3Var.h0;
            x32.R(objC);
            str = str3;
            oc9Var = (oc9) objC;
            if (oc9Var == null) {
                return oc9Var;
            }
            if (!rp8.e0(pn3Var3.a)) {
                String str4 = pn3Var3.a;
                List list2 = pn3Var3.b;
                ArrayList arrayList = new ArrayList(j81.r0(list2, 10));
                Iterator it = list2.iterator();
                while (it.hasNext()) {
                    arrayList.add(new fv((String) it.next(), null));
                }
                return new oc9(str, str4, arrayList, null, null, null, false, false, null, null, false, null, null, 131064);
            }
        } else {
            if (i2 != 2) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            pn3Var2 = in3Var.h0;
            x32.R(objC);
            list = (List) objC;
            if (list == null) {
                list = ge2.X;
            }
            if (!list.isEmpty()) {
                String str5 = pn3Var2.a;
                str5.getClass();
                String strA = j39.a(str5);
                gd7 gd7Var = b;
                String string = rp8.D0(gd7Var.f(strA, " ")).toString();
                Iterator it2 = list.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    Object next = it2.next();
                    String str6 = ((oc9) next).b;
                    str6.getClass();
                    if (tt3.o0(rp8.D0(gd7Var.f(j39.a(str6), " ")).toString(), string)) {
                        obj = next;
                        break;
                    }
                }
                oc9 oc9Var2 = (oc9) obj;
                return oc9Var2 == null ? (oc9) i81.J0(list) : oc9Var2;
            }
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /* JADX WARN: Type inference failed for: r6v2, types: [v13] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(bq bqVar, List list, zn3 zn3Var, fk1 fk1Var) {
        kn3 kn3Var;
        oc9[] oc9VarArr;
        bq bqVar2;
        List list2;
        zn3 zn3Var2;
        bx7 bx7Var;
        yc7 yc7Var;
        Iterator it;
        if (fk1Var instanceof kn3) {
            kn3Var = (kn3) fk1Var;
            int i = kn3Var.q0;
            if ((i & Integer.MIN_VALUE) != 0) {
                kn3Var.q0 = i - Integer.MIN_VALUE;
            } else {
                kn3Var = new kn3(this, fk1Var);
            }
        }
        Object obj = kn3Var.o0;
        int i2 = kn3Var.q0;
        if (i2 == 0) {
            x32.R(obj);
            oc9[] oc9VarArr2 = new oc9[list.size()];
            int i3 = cx7.a;
            bx7 bx7Var2 = new bx7(4);
            oc9VarArr = oc9VarArr2;
            bqVar2 = bqVar;
            list2 = list;
            zn3Var2 = zn3Var;
            bx7Var = bx7Var2;
            yc7Var = new yc7();
            it = i81.C0(r55.Q(list), 15).iterator();
        } else {
            if (i2 != 1) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            it = kn3Var.n0;
            yc7 yc7Var2 = kn3Var.m0;
            bx7 bx7Var3 = kn3Var.l0;
            oc9[] oc9VarArr3 = kn3Var.k0;
            ?? r6 = kn3Var.j0;
            list2 = kn3Var.i0;
            bq bqVar3 = kn3Var.h0;
            x32.R(obj);
            yc7Var = yc7Var2;
            oc9VarArr = oc9VarArr3;
            zn3Var2 = r6;
            bqVar2 = bqVar3;
            bx7Var = bx7Var3;
        }
        while (it.hasNext()) {
            zq0 zq0Var = new zq0((List) it.next(), list2, bx7Var, oc9VarArr, zn3Var2, yc7Var, bqVar2, null);
            kn3Var.h0 = bqVar2;
            kn3Var.i0 = list2;
            kn3Var.j0 = zn3Var2;
            kn3Var.k0 = oc9VarArr;
            kn3Var.l0 = bx7Var;
            kn3Var.m0 = yc7Var;
            kn3Var.n0 = it;
            kn3Var.q0 = 1;
            Object objG = r55.G(zq0Var, kn3Var);
            jm1 jm1Var = jm1.X;
            if (objG == jm1Var) {
                return jm1Var;
            }
        }
        return rt.g1(oc9VarArr);
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00a4 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0050 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x0096 -> B:34:0x0099). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:35:0x009d -> B:36:0x009e). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(h13 h13Var, fk1 fk1Var) {
        mn3 mn3Var;
        int i;
        h13 h13Var2;
        int i2;
        int i3;
        Exception e;
        h13 h13Var3;
        int i4;
        int i5;
        int i6;
        h13 h13Var4;
        if (fk1Var instanceof mn3) {
            mn3Var = (mn3) fk1Var;
            int i7 = mn3Var.n0;
            if ((i7 & Integer.MIN_VALUE) != 0) {
                mn3Var.n0 = i7 - Integer.MIN_VALUE;
            } else {
                mn3Var = new mn3(this, fk1Var);
            }
        }
        Object obj = mn3Var.l0;
        int i8 = mn3Var.n0;
        jm1 jm1Var = jm1.X;
        try {
            if (i8 == 0) {
                x32.R(obj);
                i = 0;
                h13Var2 = h13Var;
                i2 = 2;
                if (i < i2) {
                }
            } else {
                if (i8 != 1) {
                    if (i8 != 2) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    i5 = mn3Var.j0;
                    i6 = mn3Var.i0;
                    h13Var4 = mn3Var.h0;
                    x32.R(obj);
                    h13Var2 = h13Var4;
                    i4 = i6;
                    i3 = i5;
                    i = i3 + 1;
                    i2 = i4;
                    if (i < i2) {
                        return null;
                    }
                    try {
                    } catch (Exception e2) {
                        h13Var3 = h13Var2;
                        e = e2;
                        i4 = i2;
                        i3 = i;
                        Log.w("AuvalysImport", "lookup failed (try " + (i + 1) + ")", e);
                        if (i != 0) {
                        }
                    }
                    mn3Var.h0 = h13Var2;
                    mn3Var.i0 = i2;
                    mn3Var.j0 = i;
                    mn3Var.k0 = i;
                    mn3Var.n0 = 1;
                    Object objB = h13Var2.b(mn3Var);
                    return objB == jm1Var ? jm1Var : objB;
                }
                i = mn3Var.k0;
                i3 = mn3Var.j0;
                i4 = mn3Var.i0;
                h13Var3 = mn3Var.h0;
                try {
                    x32.R(obj);
                    return obj;
                } catch (Exception e3) {
                    e = e3;
                    Log.w("AuvalysImport", "lookup failed (try " + (i + 1) + ")", e);
                    if (i != 0) {
                        mn3Var.h0 = h13Var3;
                        mn3Var.i0 = i4;
                        mn3Var.j0 = i3;
                        mn3Var.k0 = i;
                        mn3Var.n0 = 2;
                        if (s38.z0(600L, mn3Var) != jm1Var) {
                            i5 = i3;
                            i6 = i4;
                            h13Var4 = h13Var3;
                            h13Var2 = h13Var4;
                            i4 = i6;
                            i3 = i5;
                            i = i3 + 1;
                            i2 = i4;
                            if (i < i2) {
                            }
                        }
                    }
                    h13Var2 = h13Var3;
                    i = i3 + 1;
                    i2 = i4;
                    if (i < i2) {
                    }
                }
            }
        } catch (CancellationException e4) {
            throw e4;
        }
    }
}
