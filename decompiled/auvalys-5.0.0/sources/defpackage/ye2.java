package defpackage;

import android.graphics.Bitmap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ye2 implements bt3 {
    public final p77 a;
    public final fl b;
    public final xd5 c;
    public final cj4 d;

    public ye2(p77 p77Var, fl flVar, xd5 xd5Var) {
        this.a = p77Var;
        this.b = flVar;
        this.c = xd5Var;
        cj4 cj4Var = new cj4();
        cj4Var.X = p77Var;
        this.d = cj4Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x001c  */
    @Override // defpackage.bt3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(r77 r77Var, ek1 ek1Var) throws Throwable {
        xe2 xe2Var;
        r77 r77Var2 = r77Var;
        cj4 cj4Var = this.d;
        if (ek1Var instanceof xe2) {
            xe2Var = (xe2) ek1Var;
            int i = xe2Var.k0;
            if ((i & Integer.MIN_VALUE) != 0) {
                xe2Var.k0 = i - Integer.MIN_VALUE;
            } else {
                xe2Var = new xe2(this, (fk1) ek1Var);
            }
        }
        xe2 xe2Var2 = xe2Var;
        Object obj = xe2Var2.i0;
        int i2 = xe2Var2.k0;
        if (i2 == 0) {
            x32.R(obj);
            try {
                yk3 yk3Var = (yk3) r77Var2.h0;
                Object obj2 = yk3Var.b;
                e68 e68Var = (e68) r77Var2.j0;
                u02 u02Var = (u02) r77Var2.k0;
                j26 j26VarB = this.c.B(yk3Var, e68Var);
                zo7 zo7Var = j26VarB.c;
                List list = this.a.d.b;
                int size = list.size();
                for (int i3 = 0; i3 < size; i3++) {
                    g76 g76Var = (g76) list.get(i3);
                    cm cmVar = (cm) g76Var.X;
                    if (((k21) g76Var.Y).d(obj2)) {
                        cmVar.getClass();
                        el9 el9VarA = cmVar.a(obj2, j26VarB);
                        if (el9VarA != null) {
                            obj2 = el9VarA;
                        }
                    }
                }
                lg5 lg5VarB = cj4Var.B(yk3Var, obj2, j26VarB, u02Var);
                mg5 mg5VarX = lg5VarB != null ? cj4Var.x(yk3Var, lg5VarB, e68Var, zo7Var) : null;
                if (mg5VarX == null) {
                    zl1 zl1Var = yk3Var.g;
                    un unVar = new un(this, yk3Var, obj2, j26VarB, u02Var, lg5VarB, r77Var2, (ek1) null);
                    xe2Var2.h0 = r77Var2;
                    xe2Var2.k0 = 1;
                    Object objX0 = rr5.x0(zl1Var, unVar, xe2Var2);
                    jm1 jm1Var = jm1.X;
                    return objX0 == jm1Var ? jm1Var : objX0;
                }
                Map map = mg5VarX.b;
                ti3 ti3Var = mg5VarX.a;
                zr1 zr1Var = zr1.X;
                Object obj3 = map.get("coil#disk_cache_key");
                String str = obj3 instanceof String ? (String) obj3 : null;
                Object obj4 = map.get("coil#is_sampled");
                Boolean bool = obj4 instanceof Boolean ? (Boolean) obj4 : null;
                return new lr8(ti3Var, yk3Var, zr1Var, lg5VarB, str, bool != null ? bool.booleanValue() : false, r77Var2.Y);
            } catch (Throwable th) {
                th = th;
            }
        } else {
            if (i2 != 1) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            r77 r77Var3 = xe2Var2.h0;
            try {
                x32.R(obj);
                return obj;
            } catch (Throwable th2) {
                th = th2;
                r77Var2 = r77Var3;
            }
        }
        if (th instanceof CancellationException) {
            throw th;
        }
        return qp8.a((yk3) r77Var2.h0, th);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0073 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x009f -> B:27:0x00a2). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(ee8 ee8Var, zd1 zd1Var, yk3 yk3Var, Object obj, j26 j26Var, u02 u02Var, fk1 fk1Var) throws Throwable {
        ue2 ue2Var;
        int i;
        int size;
        g76 g76Var;
        if (fk1Var instanceof ue2) {
            ue2Var = (ue2) fk1Var;
            int i2 = ue2Var.q0;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                ue2Var.q0 = i2 - Integer.MIN_VALUE;
            } else {
                ue2Var = new ue2(this, fk1Var);
            }
        }
        Object objA = ue2Var.o0;
        int i3 = ue2Var.q0;
        if (i3 == 0) {
            x32.R(objA);
            i = 0;
            size = ((List) zd1Var.g.getValue()).size();
            while (true) {
                if (i >= size) {
                }
                i++;
            }
            if (g76Var != null) {
            }
        } else {
            if (i3 != 1) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            int i4 = ue2Var.n0;
            u02 u02Var2 = ue2Var.m0;
            j26 j26Var2 = ue2Var.l0;
            obj = ue2Var.k0;
            yk3 yk3Var2 = ue2Var.j0;
            zd1 zd1Var2 = ue2Var.i0;
            ee8 ee8Var2 = ue2Var.h0;
            x32.R(objA);
            u02Var = u02Var2;
            zd1Var = zd1Var2;
            j26Var = j26Var2;
            yk3Var = yk3Var2;
            nt1 nt1Var = (nt1) objA;
            u02Var.getClass();
            if (nt1Var == null) {
                ti3 ti3Var = nt1Var.a;
                boolean z = nt1Var.b;
                zr1 zr1Var = ee8Var2.c;
                el3 el3Var = ee8Var2.a;
                qo2 qo2Var = el3Var instanceof qo2 ? (qo2) el3Var : null;
                return new te2(ti3Var, z, zr1Var, qo2Var != null ? qo2Var.Z : null);
            }
            i = i4;
            ee8Var = ee8Var2;
            size = ((List) zd1Var.g.getValue()).size();
            while (true) {
                if (i >= size) {
                    g76Var = null;
                    break;
                }
                fc0 fc0VarA = ((ot1) ((List) zd1Var.g.getValue()).get(i)).a(ee8Var, j26Var);
                if (fc0VarA != null) {
                    g76Var = new g76(fc0VarA, Integer.valueOf(i));
                    break;
                }
                i++;
            }
            if (g76Var != null) {
                df5.l("Unable to create a decoder that supports: ", obj);
                return null;
            }
            fc0 fc0Var = (fc0) g76Var.X;
            int iIntValue = ((Number) g76Var.Y).intValue() + 1;
            u02Var.getClass();
            ue2Var.h0 = ee8Var;
            ue2Var.i0 = zd1Var;
            ue2Var.j0 = yk3Var;
            ue2Var.k0 = obj;
            ue2Var.l0 = j26Var;
            ue2Var.m0 = u02Var;
            ue2Var.n0 = iIntValue;
            ue2Var.q0 = 1;
            objA = fc0Var.a(ue2Var);
            jm1 jm1Var = jm1.X;
            if (objA == jm1Var) {
                return jm1Var;
            }
            ee8Var2 = ee8Var;
            i4 = iIntValue;
            nt1 nt1Var2 = (nt1) objA;
            u02Var.getClass();
            if (nt1Var2 == null) {
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:59:0x0140, code lost:
    
        if (r1 == r12) goto L60;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0016  */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v3, types: [int] */
    /* JADX WARN: Type inference failed for: r2v6 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(yk3 yk3Var, Object obj, j26 j26Var, u02 u02Var, fk1 fk1Var) throws Throwable {
        ve2 ve2Var;
        ee8 ee8Var;
        el3 el3Var;
        ad7 ad7Var;
        ve2 ve2Var2;
        yk3 yk3Var2;
        Object obj2;
        ad7 ad7Var2;
        ad7 ad7Var3;
        ad7 ad7Var4;
        u02 u02Var2;
        ad7 ad7Var5;
        te2 te2Var;
        ad7 ad7Var6;
        u02 u02Var3;
        ee8 ee8Var2;
        el3 el3Var2;
        if (fk1Var instanceof ve2) {
            ve2Var = (ve2) fk1Var;
            int i = ve2Var.q0;
            if ((i & Integer.MIN_VALUE) != 0) {
                ve2Var.q0 = i - Integer.MIN_VALUE;
            } else {
                ve2Var = new ve2(this, fk1Var);
            }
        }
        ve2 ve2Var3 = ve2Var;
        Object objD = ve2Var3.o0;
        ad7 ad7Var7 = ve2Var3.q0;
        Object obj3 = jm1.X;
        try {
            if (ad7Var7 == 0) {
                ad7 ad7VarE = yf9.e(objD);
                ad7VarE.X = j26Var;
                ad7Var = new ad7();
                ad7Var.X = this.a.d;
                ad7 ad7Var8 = new ad7();
                try {
                    ad7VarE.X = this.c.R((j26) ad7VarE.X);
                    yk3Var.getClass();
                    zd1 zd1Var = (zd1) ad7Var.X;
                    j26 j26Var2 = (j26) ad7VarE.X;
                    ve2Var3.h0 = yk3Var;
                    ve2Var3.i0 = obj;
                    ve2Var3.j0 = u02Var;
                    ve2Var3.k0 = ad7VarE;
                    ve2Var3.l0 = ad7Var;
                    ve2Var3.m0 = ad7Var8;
                    ve2Var3.n0 = ad7Var8;
                    ve2Var3.q0 = 1;
                    objD = d(zd1Var, yk3Var, obj, j26Var2, u02Var, ve2Var3);
                    ve2Var2 = ve2Var3;
                    if (objD != obj3) {
                        yk3Var2 = yk3Var;
                        obj2 = obj;
                        ad7Var2 = ad7VarE;
                        ad7Var3 = ad7Var8;
                        ad7Var4 = ad7Var3;
                        u02Var2 = u02Var;
                    }
                    return obj3;
                } catch (Throwable th) {
                    th = th;
                    ad7Var7 = ad7Var8;
                    Object obj4 = ad7Var7.X;
                    if (obj4 instanceof ee8) {
                    }
                    if (ee8Var != null) {
                        yf9.h(el3Var);
                    }
                    throw th;
                }
            }
            if (ad7Var7 == 1) {
                ad7Var3 = ve2Var3.n0;
                ad7Var4 = ve2Var3.m0;
                ad7 ad7Var9 = ve2Var3.l0;
                ad7 ad7Var10 = ve2Var3.k0;
                u02Var2 = ve2Var3.j0;
                Object obj5 = ve2Var3.i0;
                yk3 yk3Var3 = ve2Var3.h0;
                try {
                    x32.R(objD);
                    ve2Var2 = ve2Var3;
                    ad7Var2 = ad7Var10;
                    obj2 = obj5;
                    ad7Var = ad7Var9;
                    yk3Var2 = yk3Var3;
                } catch (Throwable th2) {
                    th = th2;
                    ad7Var7 = ad7Var4;
                    Object obj42 = ad7Var7.X;
                    ee8Var = obj42 instanceof ee8 ? (ee8) obj42 : null;
                    if (ee8Var != null && (el3Var = ee8Var.a) != null) {
                        try {
                            yf9.h(el3Var);
                        } catch (RuntimeException e) {
                            throw e;
                        } catch (Exception unused) {
                        }
                    }
                    throw th;
                }
            } else {
                if (ad7Var7 != 2) {
                    if (ad7Var7 != 3) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(objD);
                    te2 te2Var2 = (te2) objD;
                    ti3 ti3Var = te2Var2.a;
                    Bitmap.Config[] configArr = fo9.a;
                    if (ti3Var instanceof jc0) {
                        ((jc0) ti3Var).a.prepareToDraw();
                    }
                    return te2Var2;
                }
                ad7Var5 = ve2Var3.m0;
                ad7Var6 = ve2Var3.k0;
                u02Var3 = ve2Var3.j0;
                yk3Var2 = ve2Var3.h0;
                x32.R(objD);
                ve2Var2 = ve2Var3;
                te2Var = (te2) objD;
                ad7Var2 = ad7Var6;
                u02Var2 = u02Var3;
                Object obj6 = ad7Var5.X;
                ee8Var2 = obj6 instanceof ee8 ? (ee8) obj6 : null;
                if (ee8Var2 != null && (el3Var2 = ee8Var2.a) != null) {
                    try {
                        yf9.h(el3Var2);
                    } catch (RuntimeException e2) {
                        throw e2;
                    } catch (Exception unused2) {
                    }
                }
                j26 j26Var3 = (j26) ad7Var2.X;
                ve2Var2.h0 = null;
                ve2Var2.i0 = null;
                ve2Var2.j0 = null;
                ve2Var2.k0 = null;
                ve2Var2.l0 = null;
                ve2Var2.m0 = null;
                ve2Var2.n0 = null;
                ve2Var2.q0 = 3;
                objD = k02.T(te2Var, yk3Var2, j26Var3, u02Var2, ve2Var2);
            }
            ad7Var3.X = objD;
            Object obj7 = ad7Var4.X;
            fo2 fo2Var = (fo2) obj7;
            if (fo2Var instanceof ee8) {
                zl1 zl1Var = yk3Var2.h;
                ad7Var5 = ad7Var4;
                un unVar = new un(this, ad7Var5, ad7Var, yk3Var2, obj2, ad7Var2, u02Var2, (ek1) null);
                ve2Var2.h0 = yk3Var2;
                ve2Var2.i0 = null;
                ve2Var2.j0 = u02Var2;
                ve2Var2.k0 = ad7Var2;
                ve2Var2.l0 = null;
                ve2Var2.m0 = ad7Var5;
                ve2Var2.n0 = null;
                ve2Var2.q0 = 2;
                objD = rr5.x0(zl1Var, unVar, ve2Var2);
                if (objD == obj3) {
                    return obj3;
                }
                ad7Var6 = ad7Var2;
                u02Var3 = u02Var2;
                te2Var = (te2) objD;
                ad7Var2 = ad7Var6;
                u02Var2 = u02Var3;
                Object obj62 = ad7Var5.X;
                if (obj62 instanceof ee8) {
                }
                if (ee8Var2 != null) {
                    yf9.h(el3Var2);
                }
                j26 j26Var32 = (j26) ad7Var2.X;
                ve2Var2.h0 = null;
                ve2Var2.i0 = null;
                ve2Var2.j0 = null;
                ve2Var2.k0 = null;
                ve2Var2.l0 = null;
                ve2Var2.m0 = null;
                ve2Var2.n0 = null;
                ve2Var2.q0 = 3;
                objD = k02.T(te2Var, yk3Var2, j26Var32, u02Var2, ve2Var2);
            } else {
                ad7Var5 = ad7Var4;
                if (!(fo2Var instanceof yj3)) {
                    throw new id1();
                }
                te2Var = new te2(((yj3) obj7).a, ((yj3) obj7).b, ((yj3) obj7).c, null);
                Object obj622 = ad7Var5.X;
                if (obj622 instanceof ee8) {
                }
                if (ee8Var2 != null) {
                }
                j26 j26Var322 = (j26) ad7Var2.X;
                ve2Var2.h0 = null;
                ve2Var2.i0 = null;
                ve2Var2.j0 = null;
                ve2Var2.k0 = null;
                ve2Var2.l0 = null;
                ve2Var2.m0 = null;
                ve2Var2.n0 = null;
                ve2Var2.q0 = 3;
                objD = k02.T(te2Var, yk3Var2, j26Var322, u02Var2, ve2Var2);
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00b9 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0088 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x00af -> B:28:0x00b2). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(zd1 zd1Var, yk3 yk3Var, Object obj, j26 j26Var, u02 u02Var, fk1 fk1Var) {
        we2 we2Var;
        int i;
        int size;
        g76 g76Var;
        el3 el3Var;
        if (fk1Var instanceof we2) {
            we2Var = (we2) fk1Var;
            int i2 = we2Var.p0;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                we2Var.p0 = i2 - Integer.MIN_VALUE;
            } else {
                we2Var = new we2(this, fk1Var);
            }
        }
        Object objA = we2Var.n0;
        int i3 = we2Var.p0;
        if (i3 == 0) {
            x32.R(objA);
            i = 0;
            size = ((List) zd1Var.f.getValue()).size();
            while (true) {
                if (i < size) {
                }
                i++;
            }
            if (g76Var != null) {
            }
        } else {
            if (i3 != 1) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            int i4 = we2Var.m0;
            u02 u02Var2 = we2Var.l0;
            j26 j26Var2 = we2Var.k0;
            Object obj2 = we2Var.j0;
            yk3 yk3Var2 = we2Var.i0;
            zd1 zd1Var2 = we2Var.h0;
            x32.R(objA);
            int iIntValue = i4;
            zd1Var = zd1Var2;
            u02Var = u02Var2;
            yk3Var = yk3Var2;
            j26Var = j26Var2;
            obj = obj2;
            fo2 fo2Var = (fo2) objA;
            try {
                u02Var.getClass();
                if (fo2Var == null) {
                    return fo2Var;
                }
                i = iIntValue;
                size = ((List) zd1Var.f.getValue()).size();
                while (true) {
                    if (i < size) {
                        g76Var = null;
                        break;
                    }
                    g76 g76Var2 = (g76) ((List) zd1Var.f.getValue()).get(i);
                    go2 go2Var = (go2) g76Var2.X;
                    if (((k21) g76Var2.Y).d(obj)) {
                        go2Var.getClass();
                        ho2 ho2VarA = go2Var.a(obj, j26Var, this.a);
                        if (ho2VarA != null) {
                            g76Var = new g76(ho2VarA, Integer.valueOf(i));
                            break;
                        }
                    }
                    i++;
                }
                if (g76Var != null) {
                    df5.l("Unable to create a fetcher that supports: ", obj);
                    return null;
                }
                ho2 ho2Var = (ho2) g76Var.X;
                iIntValue = ((Number) g76Var.Y).intValue() + 1;
                u02Var.getClass();
                we2Var.h0 = zd1Var;
                we2Var.i0 = yk3Var;
                we2Var.j0 = obj;
                we2Var.k0 = j26Var;
                we2Var.l0 = u02Var;
                we2Var.m0 = iIntValue;
                we2Var.p0 = 1;
                objA = ho2Var.a(we2Var);
                jm1 jm1Var = jm1.X;
                if (objA == jm1Var) {
                    return jm1Var;
                }
                fo2 fo2Var2 = (fo2) objA;
                u02Var.getClass();
                if (fo2Var2 == null) {
                }
            } catch (Throwable th) {
                ee8 ee8Var = fo2Var2 instanceof ee8 ? (ee8) fo2Var2 : null;
                if (ee8Var != null && (el3Var = ee8Var.a) != null) {
                    try {
                        yf9.h(el3Var);
                    } catch (RuntimeException e) {
                        throw e;
                    } catch (Exception unused) {
                    }
                }
                throw th;
            }
        }
    }
}
