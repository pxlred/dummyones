package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ae7 {
    public static final ae7 a = new ae7();
    public static final Set b;

    static {
        Set setSynchronizedSet = Collections.synchronizedSet(new HashSet());
        setSynchronizedSet.getClass();
        b = setSynchronizedSet;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(bq bqVar, String str, fk1 fk1Var) {
        wd7 wd7Var;
        List list;
        if (fk1Var instanceof wd7) {
            wd7Var = (wd7) fk1Var;
            int i = wd7Var.l0;
            if ((i & Integer.MIN_VALUE) != 0) {
                wd7Var.l0 = i - Integer.MIN_VALUE;
            } else {
                wd7Var = new wd7(this, fk1Var);
            }
        }
        Object objJ1 = wd7Var.j0;
        int i2 = wd7Var.l0;
        Object obj = jm1.X;
        try {
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            fo0.B("home: ", e2.getClass().getSimpleName(), ": ", e2.getMessage(), "Auvalys");
            list = null;
        }
        if (i2 == 0) {
            x32.R(objJ1);
            b.add(str);
            aj0 aj0Var = bqVar.f;
            wd7Var.h0 = bqVar;
            wd7Var.i0 = str;
            wd7Var.l0 = 1;
            objJ1 = aj0Var.j1(str, wd7Var);
            if (objJ1 == obj) {
            }
        } else {
            if (i2 != 1) {
                if (i2 == 2) {
                    x32.R(objJ1);
                    return objJ1;
                }
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            str = wd7Var.i0;
            bqVar = wd7Var.h0;
            x32.R(objJ1);
        }
        list = (List) objJ1;
        if (list == null) {
            return ge2.X;
        }
        wd7Var.h0 = null;
        wd7Var.i0 = null;
        wd7Var.l0 = 2;
        Object objC = c(bqVar, str, list, wd7Var);
        return objC == obj ? obj : objC;
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0083, code lost:
    
        if (r11 == r10) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0105, code lost:
    
        if (defpackage.s38.z0(400, r2) != r10) goto L15;
     */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:37:0x00cb -> B:25:0x008f). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:46:0x0105 -> B:15:0x003c). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(bq bqVar, fk1 fk1Var) {
        xd7 xd7Var;
        id3 id3VarD;
        bq bqVar2;
        Object objB;
        Iterator it;
        bq bqVar3;
        id3 id3Var;
        bq bqVar4;
        id3 id3Var2;
        Iterator it2;
        String str;
        if (fk1Var instanceof xd7) {
            xd7Var = (xd7) fk1Var;
            int i = xd7Var.n0;
            if ((i & Integer.MIN_VALUE) != 0) {
                xd7Var.n0 = i - Integer.MIN_VALUE;
            } else {
                xd7Var = new xd7(this, fk1Var);
            }
        }
        Object objV = xd7Var.l0;
        int i2 = xd7Var.n0;
        Set set = b;
        Object obj = jm1.X;
        if (i2 == 0) {
            x32.R(objV);
            id3VarD = bqVar.a().D();
            bqVar2 = bqVar;
            xd7Var.h0 = bqVar2;
            xd7Var.i0 = id3VarD;
            xd7Var.n0 = 1;
            objB = id3VarD.b(20, xd7Var);
        } else if (i2 == 1) {
            id3VarD = xd7Var.i0;
            bq bqVar5 = xd7Var.h0;
            x32.R(objV);
            objB = objV;
            bqVar2 = bqVar5;
        } else if (i2 == 2) {
            str = xd7Var.k0;
            it = xd7Var.j0;
            id3Var = xd7Var.i0;
            bqVar3 = xd7Var.h0;
            x32.R(objV);
            if (!((Boolean) objV).booleanValue()) {
            }
        } else {
            if (i2 != 3) {
                if (i2 != 4) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                it2 = xd7Var.j0;
                id3Var2 = xd7Var.i0;
                bqVar4 = xd7Var.h0;
                x32.R(objV);
                bqVar3 = bqVar4;
                id3Var = id3Var2;
                it = it2;
                while (it.hasNext()) {
                    str = (String) it.next();
                    if (!xk1.c(str) && !set.contains(str)) {
                        xd7Var.h0 = bqVar3;
                        xd7Var.i0 = id3Var;
                        xd7Var.j0 = it;
                        xd7Var.k0 = str;
                        xd7Var.n0 = 2;
                        objV = sd0.V(xd7Var, new k52(str, (byte) 6), id3Var.a, true, false);
                        if (objV != obj) {
                            if (!((Boolean) objV).booleanValue()) {
                                if (((Boolean) xh1.b.getValue()).booleanValue()) {
                                    xd7Var.h0 = bqVar3;
                                    xd7Var.i0 = id3Var;
                                    xd7Var.j0 = it;
                                    xd7Var.k0 = null;
                                    xd7Var.n0 = 3;
                                    if (a(bqVar3, str, xd7Var) != obj) {
                                        it2 = it;
                                        id3Var2 = id3Var;
                                        bqVar4 = bqVar3;
                                        xd7Var.h0 = bqVar4;
                                        xd7Var.i0 = id3Var2;
                                        xd7Var.j0 = it2;
                                        xd7Var.k0 = null;
                                        xd7Var.n0 = 4;
                                    }
                                }
                                return dj9.a;
                            }
                            set.add(str);
                            while (it.hasNext()) {
                            }
                        }
                        return obj;
                    }
                }
                return dj9.a;
            }
            it2 = xd7Var.j0;
            id3Var2 = xd7Var.i0;
            bqVar4 = xd7Var.h0;
            x32.R(objV);
            xd7Var.h0 = bqVar4;
            xd7Var.i0 = id3Var2;
            xd7Var.j0 = it2;
            xd7Var.k0 = null;
            xd7Var.n0 = 4;
        }
        it = ((List) objB).iterator();
        bqVar3 = bqVar2;
        id3Var = id3VarD;
        while (it.hasNext()) {
        }
        return dj9.a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:59:0x014a, code lost:
    
        if (r0 != r5) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0176, code lost:
    
        if (r0 != r5) goto L74;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0113 A[Catch: Exception -> 0x012a, CancellationException -> 0x0181, TryCatch #0 {CancellationException -> 0x0181, blocks: (B:19:0x0047, B:24:0x005a, B:45:0x00f4, B:46:0x010d, B:48:0x0113, B:50:0x011b, B:53:0x012c, B:54:0x012f, B:55:0x0130, B:58:0x0148, B:42:0x00db), top: B:71:0x002a }] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0148 A[Catch: Exception -> 0x012a, CancellationException -> 0x0181, TRY_LEAVE, TryCatch #0 {CancellationException -> 0x0181, blocks: (B:19:0x0047, B:24:0x005a, B:45:0x00f4, B:46:0x010d, B:48:0x0113, B:50:0x011b, B:53:0x012c, B:54:0x012f, B:55:0x0130, B:58:0x0148, B:42:0x00db), top: B:71:0x002a }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /* JADX WARN: Type inference failed for: r0v9, types: [uk5] */
    /* JADX WARN: Type inference failed for: r1v10, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v7, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v1, types: [int] */
    /* JADX WARN: Type inference failed for: r4v10, types: [java.lang.Iterable, java.util.List] */
    /* JADX WARN: Type inference failed for: r4v11, types: [ge2, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v12, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r4v14, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r4v15 */
    /* JADX WARN: Type inference failed for: r4v18 */
    /* JADX WARN: Type inference failed for: r4v19 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(bq bqVar, String str, List list, fk1 fk1Var) {
        zd7 zd7Var;
        ?? r4;
        bq bqVar2;
        bq bqVar3;
        ?? r1;
        Object objV;
        bq bqVar4 = bqVar;
        String str2 = str;
        if (fk1Var instanceof zd7) {
            zd7Var = (zd7) fk1Var;
            int i = zd7Var.m0;
            if ((i & Integer.MIN_VALUE) != 0) {
                zd7Var.m0 = i - Integer.MIN_VALUE;
            } else {
                zd7Var = new zd7(this, fk1Var);
            }
        }
        Object obj = zd7Var.k0;
        ?? r42 = zd7Var.m0;
        Object obj2 = jm1.X;
        byte b2 = 2;
        byte b3 = 1;
        ek1 ek1Var = null;
        try {
            try {
            } catch (CancellationException e) {
                throw e;
            }
        } catch (Throwable unused) {
        }
        if (r42 == 0) {
            x32.R(obj);
            boolean zC = xk1.c(str2);
            ?? arrayList = ge2.X;
            if (zC) {
                return arrayList;
            }
            list.getClass();
            u42 u42Var = new u42(new tp2(new tp2(new rr2(new tt(list, (byte) 1), new mc7(b3), rx7.l0), true, jk.n0), true, new sj6(str2, (byte) 22)).iterator(), new mc7(b2));
            if (u42Var.hasNext()) {
                Object next = u42Var.next();
                if (u42Var.hasNext()) {
                    arrayList = new ArrayList();
                    arrayList.add(next);
                    while (u42Var.hasNext()) {
                        arrayList.add(u42Var.next());
                    }
                } else {
                    arrayList = r55.Y(next);
                }
            }
            if (arrayList.isEmpty()) {
                return arrayList;
            }
            try {
                zd7Var.h0 = bqVar4;
                zd7Var.i0 = str2;
                zd7Var.j0 = arrayList;
                zd7Var.m0 = 1;
                px1 px1Var = w32.a;
                Object objX0 = rr5.x0(mw1.Z, new el8(bqVar4, arrayList, ek1Var, b3), zd7Var);
                bqVar2 = bqVar4;
                r4 = arrayList;
                if (objX0 != obj2) {
                    id3 id3VarD = bqVar2.a().D();
                    ArrayList arrayList2 = new ArrayList(j81.r0(r4, 10));
                    int i2 = 0;
                    while (r11.hasNext()) {
                    }
                    zd7Var.h0 = bqVar2;
                    zd7Var.i0 = str2;
                    zd7Var.j0 = r4;
                    zd7Var.m0 = 2;
                    objV = sd0.V(zd7Var, new jr2(id3VarD, arrayList2, (byte) 16), id3VarD.a, false, true);
                    if (objV == obj2) {
                    }
                }
            } catch (Exception e2) {
                e = e2;
                bqVar2 = bqVar4;
                r4 = arrayList;
                fo0.B("home: ", e.getClass().getSimpleName(), ": ", e.getMessage(), "Auvalys");
                Object obj3 = r4;
                bqVar3 = bqVar2;
                r1 = obj3;
                ?? r0 = uk5.a;
                zd7Var.h0 = null;
                zd7Var.i0 = str2;
                zd7Var.j0 = r1;
                zd7Var.m0 = 3;
                Object objB = r0.b(bqVar3, str2, r1, zd7Var);
                bqVar4 = r1;
            }
            return obj2;
        }
        try {
        } catch (Exception e3) {
            e = e3;
            r4 = bqVar4;
            bqVar2 = r42;
            fo0.B("home: ", e.getClass().getSimpleName(), ": ", e.getMessage(), "Auvalys");
            Object obj32 = r4;
            bqVar3 = bqVar2;
            r1 = obj32;
            ?? r02 = uk5.a;
            zd7Var.h0 = null;
            zd7Var.i0 = str2;
            zd7Var.j0 = r1;
            zd7Var.m0 = 3;
            Object objB2 = r02.b(bqVar3, str2, r1, zd7Var);
            bqVar4 = r1;
        }
        if (r42 == 1) {
            List list2 = zd7Var.j0;
            str2 = zd7Var.i0;
            bq bqVar5 = zd7Var.h0;
            x32.R(obj);
            r4 = list2;
            bqVar2 = bqVar5;
            id3 id3VarD2 = bqVar2.a().D();
            ArrayList arrayList22 = new ArrayList(j81.r0(r4, 10));
            int i22 = 0;
            for (Object obj4 : r4) {
                int i3 = i22 + 1;
                if (i22 < 0) {
                    r55.l0();
                    throw null;
                }
                arrayList22.add(new vd7(str2, i22, ((oc9) obj4).a));
                i22 = i3;
            }
            zd7Var.h0 = bqVar2;
            zd7Var.i0 = str2;
            zd7Var.j0 = r4;
            zd7Var.m0 = 2;
            objV = sd0.V(zd7Var, new jr2(id3VarD2, arrayList22, (byte) 16), id3VarD2.a, false, true);
            if (objV == obj2) {
                objV = dj9.a;
            }
        } else {
            if (r42 != 2) {
                if (r42 != 3) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ?? r12 = zd7Var.j0;
                str2 = zd7Var.i0;
                x32.R(obj);
                bqVar4 = r12;
                b.add(str2);
                return bqVar4;
            }
            List list3 = zd7Var.j0;
            str2 = zd7Var.i0;
            bqVar3 = zd7Var.h0;
            x32.R(obj);
            r1 = list3;
        }
        ?? r022 = uk5.a;
        zd7Var.h0 = null;
        zd7Var.i0 = str2;
        zd7Var.j0 = r1;
        zd7Var.m0 = 3;
        Object objB22 = r022.b(bqVar3, str2, r1, zd7Var);
        bqVar4 = r1;
    }
}
