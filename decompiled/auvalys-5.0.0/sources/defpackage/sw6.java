package defpackage;

import android.content.Context;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class sw6 {
    public static final sw6 a = new sw6();
    public static final vn b = new vn(16, 0.75f, true, (byte) 8);

    /* JADX WARN: Removed duplicated region for block: B:47:0x00ca A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(bq bqVar, String str, boolean z, fk1 fk1Var) {
        nw6 nw6Var;
        ia8 ia8VarE;
        boolean z2;
        hb8 hb8Var;
        hb8 hb8Var2;
        hb8 hb8Var3;
        hb8 hb8Var4;
        vn vnVar;
        bq bqVar2 = bqVar;
        if (fk1Var instanceof nw6) {
            nw6Var = (nw6) fk1Var;
            int i = nw6Var.o0;
            if ((i & Integer.MIN_VALUE) != 0) {
                nw6Var.o0 = i - Integer.MIN_VALUE;
            } else {
                nw6Var = new nw6(this, fk1Var);
            }
        }
        Object objB = nw6Var.m0;
        jm1 jm1Var = jm1.X;
        int i2 = nw6Var.o0;
        if (i2 == 0) {
            x32.R(objB);
            oa8 oa8Var = oa8.a;
            ia8VarE = oa8.e(str);
            fb8 fb8Var = fb8.a;
            Context context = bqVar2.a;
            nw6Var.h0 = bqVar2;
            nw6Var.i0 = ia8VarE;
            z2 = z;
            nw6Var.l0 = z2;
            nw6Var.o0 = 1;
            objB = fb8Var.b(context, nw6Var);
            if (objB != jm1Var) {
            }
            return jm1Var;
        }
        if (i2 == 1) {
            boolean z3 = nw6Var.l0;
            ia8VarE = nw6Var.i0;
            bq bqVar3 = nw6Var.h0;
            x32.R(objB);
            z2 = z3;
            bqVar2 = bqVar3;
        } else {
            if (i2 != 2) {
                if (i2 != 3) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hb8Var2 = nw6Var.k0;
                hb8Var3 = nw6Var.j0;
                x32.R(objB);
                hb8Var = hb8Var2;
                hb8Var4 = hb8Var3;
                String str2 = hb8Var4.a;
                str2.getClass();
                vnVar = b;
                synchronized (vnVar) {
                    vnVar.remove(str2);
                }
                return hb8Var;
            }
            hb8Var4 = nw6Var.j0;
            x32.R(objB);
            hb8Var = (hb8) objB;
            String str22 = hb8Var4.a;
            str22.getClass();
            vnVar = b;
            synchronized (vnVar) {
            }
        }
        hb8Var = (hb8) objB;
        if (hb8Var == null) {
            return null;
        }
        if (ia8VarE != null && tt3.o0(ia8VarE.a, hb8Var.a)) {
            oa8 oa8Var2 = oa8.a;
            nw6Var.h0 = null;
            nw6Var.i0 = null;
            nw6Var.j0 = hb8Var;
            nw6Var.l0 = z2;
            nw6Var.o0 = 2;
            objB = oa8Var2.a(bqVar2, ia8VarE, true, nw6Var);
            if (objB != jm1Var) {
                hb8Var4 = hb8Var;
                hb8Var = (hb8) objB;
                String str222 = hb8Var4.a;
                str222.getClass();
                vnVar = b;
                synchronized (vnVar) {
                }
            }
        } else if (z2) {
            hb8 hb8VarB = hb8.b(hb8Var, null, null, null, null, 7);
            fb8 fb8Var2 = fb8.a;
            Context context2 = bqVar2.a;
            nw6Var.h0 = null;
            nw6Var.i0 = null;
            nw6Var.j0 = hb8Var;
            nw6Var.k0 = hb8VarB;
            nw6Var.l0 = z2;
            nw6Var.o0 = 3;
            if (fb8Var2.c(context2, hb8VarB, nw6Var) != jm1Var) {
                hb8Var2 = hb8VarB;
                hb8Var3 = hb8Var;
                hb8Var = hb8Var2;
                hb8Var4 = hb8Var3;
                String str2222 = hb8Var4.a;
                str2222.getClass();
                vnVar = b;
                synchronized (vnVar) {
                }
            }
        } else {
            hb8Var4 = hb8Var;
            String str22222 = hb8Var4.a;
            str22222.getClass();
            vnVar = b;
            synchronized (vnVar) {
            }
        }
        return jm1Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(bq bqVar, fk1 fk1Var) {
        ow6 ow6Var;
        bq bqVar2;
        if (fk1Var instanceof ow6) {
            ow6Var = (ow6) fk1Var;
            int i = ow6Var.k0;
            if ((i & Integer.MIN_VALUE) != 0) {
                ow6Var.k0 = i - Integer.MIN_VALUE;
            } else {
                ow6Var = new ow6(this, fk1Var);
            }
        }
        ow6 ow6Var2 = ow6Var;
        Object objA = ow6Var2.i0;
        int i2 = ow6Var2.k0;
        Object obj = jm1.X;
        if (i2 == 0) {
            x32.R(objA);
            ta8 ta8Var = ta8.a;
            ow6Var2.h0 = bqVar;
            ow6Var2.k0 = 1;
            objA = ta8.a(bqVar, "DELETE", "/v1/users/me/avatar", null, null, ow6Var2, 56);
            if (objA != obj) {
                bqVar2 = bqVar;
            }
        }
        if (i2 != 1) {
            if (i2 == 2) {
                x32.R(objA);
                return objA;
            }
            qi0.p("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        bqVar2 = ow6Var2.h0;
        x32.R(objA);
        oa8 oa8Var = oa8.a;
        oa8.d(true);
        String str = ((pa8) objA).b;
        ow6Var2.h0 = null;
        ow6Var2.k0 = 2;
        Object objA2 = a(bqVar2, str, true, ow6Var2);
        return objA2 == obj ? obj : objA2;
    }

    /* JADX WARN: Removed duplicated region for block: B:82:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(bq bqVar, String str, fk1 fk1Var) throws va8 {
        pw6 pw6Var;
        Object tg7Var;
        Object tg7Var2;
        py6 py6Var;
        String strA0;
        gy6 gy6Var;
        String string;
        if (fk1Var instanceof pw6) {
            pw6Var = (pw6) fk1Var;
            int i = pw6Var.j0;
            if ((i & Integer.MIN_VALUE) != 0) {
                pw6Var.j0 = i - Integer.MIN_VALUE;
            } else {
                pw6Var = new pw6(this, fk1Var);
            }
        }
        pw6 pw6Var2 = pw6Var;
        Object objA = pw6Var2.h0;
        jm1 jm1Var = jm1.X;
        int i2 = pw6Var2.j0;
        h07 h07Var = null;
        gy6 gy6VarA = null;
        h07Var = null;
        h07Var = null;
        h07Var = null;
        h07Var = null;
        h07Var = null;
        if (i2 == 0) {
            x32.R(objA);
            p34 p34Var = cx6.a;
            str.getClass();
            if (str.length() > 0 && str.length() <= 64) {
                for (int i3 = 0; i3 < str.length(); i3++) {
                    char cCharAt = str.charAt(i3);
                    if ((Character.isLetterOrDigit(cCharAt) && cCharAt < 128) || cCharAt == '_' || cCharAt == '-') {
                    }
                }
                ta8 ta8Var = ta8.a;
                String strN = u06.n("/v1/users/", str, "/profile");
                pw6Var2.j0 = 1;
                objA = ta8.a(bqVar, "GET", strN, null, null, pw6Var2, 56);
                if (objA == jm1Var) {
                    return jm1Var;
                }
            }
            throw new va8(gb8.j0, 0, 14);
        }
        if (i2 != 1) {
            qi0.p("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        x32.R(objA);
        pa8 pa8Var = (pa8) objA;
        p34 p34Var2 = cx6.a;
        String str2 = pa8Var.b;
        p34 p34Var3 = cx6.a;
        if (!rp8.e0(str2) && str2.length() <= 256000) {
            try {
                Object objD = p34Var3.d(str2);
                tg7Var = objD instanceof x34 ? (x34) objD : null;
            } catch (Throwable th) {
                tg7Var = new tg7(th);
            }
            if (tg7Var instanceof tg7) {
                tg7Var = null;
            }
            x34 x34Var = (x34) tg7Var;
            if (x34Var != null) {
                try {
                    tg7Var2 = (bx6) p34Var3.a(bx6.Companion.serializer(), x34Var);
                } catch (Throwable th2) {
                    tg7Var2 = new tg7(th2);
                }
                boolean z = tg7Var2 instanceof tg7;
                Object obj = tg7Var2;
                if (z) {
                    obj = null;
                }
                bx6 bx6Var = (bx6) obj;
                if (bx6Var != null && (py6Var = bx6Var.a) != null) {
                    if (rp8.e0(py6Var.a)) {
                        py6Var = null;
                    }
                    if (py6Var != null) {
                        String strA02 = rp8.A0(60, rp8.D0(py6Var.b).toString());
                        String str3 = py6Var.c;
                        if (str3 == null || (string = rp8.D0(str3).toString()) == null) {
                            strA0 = null;
                            py6 py6VarA = py6.a(py6Var, strA02, strA0, rw.C(py6Var.d), 49);
                            gy6Var = bx6Var.b;
                            if (gy6Var != null) {
                                p34 p34Var4 = cx6.a;
                                int i4 = gy6Var.a;
                                int i5 = i4 < 0 ? 0 : i4;
                                int iMax = Math.max(gy6Var.b, i4);
                                int i6 = iMax < 0 ? 0 : iMax;
                                long j = gy6Var.c;
                                long j2 = j < 0 ? 0L : j;
                                long j3 = gy6Var.d;
                                long j4 = j3 < 0 ? 0L : j3;
                                long j5 = gy6Var.e;
                                long j6 = j5 < 0 ? 0L : j5;
                                long j7 = gy6Var.f;
                                long j8 = j7 < 0 ? 0L : j7;
                                List list = gy6Var.g;
                                ArrayList arrayList = new ArrayList();
                                for (Object obj2 : list) {
                                    if (!rp8.e0(((sx6) obj2).a)) {
                                        arrayList.add(obj2);
                                    }
                                }
                                List<sx6> listM1 = i81.m1(arrayList, 5);
                                ArrayList arrayList2 = new ArrayList(j81.r0(listM1, 10));
                                for (sx6 sx6Var : listM1) {
                                    String str4 = sx6Var.b;
                                    if (rp8.e0(str4)) {
                                        str4 = sx6Var.a;
                                    }
                                    arrayList2.add(sx6.a(sx6Var, str4, cx6.a(sx6Var.d), 21));
                                }
                                List list2 = gy6Var.h;
                                ArrayList arrayList3 = new ArrayList();
                                for (Object obj3 : list2) {
                                    if (!rp8.e0(((vw6) obj3).a)) {
                                        arrayList3.add(obj3);
                                    }
                                }
                                List<vw6> listM12 = i81.m1(arrayList3, 5);
                                ArrayList arrayList4 = new ArrayList(j81.r0(listM12, 10));
                                for (vw6 vw6Var : listM12) {
                                    arrayList4.add(vw6.a(vw6Var, cx6.a(vw6Var.b)));
                                }
                                gy6VarA = gy6.a(gy6Var, i5, i6, j2, j4, j6, j8, arrayList2, arrayList4, 256);
                            }
                            h07Var = new h07(py6VarA, gy6VarA);
                        } else {
                            if (string.length() <= 0) {
                                string = null;
                            }
                            if (string != null) {
                                strA0 = rp8.A0(40, string);
                            }
                            py6 py6VarA2 = py6.a(py6Var, strA02, strA0, rw.C(py6Var.d), 49);
                            gy6Var = bx6Var.b;
                            if (gy6Var != null) {
                            }
                            h07Var = new h07(py6VarA2, gy6VarA);
                        }
                    }
                }
            }
        }
        if (h07Var == null) {
            throw new va8(gb8.s0, pa8Var.a, 12);
        }
        oa8 oa8Var = oa8.a;
        oa8.d(true);
        vn vnVar = b;
        synchronized (vnVar) {
            vnVar.put(h07Var.a.a, new mw6(h07Var, System.currentTimeMillis()));
        }
        return h07Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(bq bqVar, String str, fk1 fk1Var) throws va8 {
        qw6 qw6Var;
        if (fk1Var instanceof qw6) {
            qw6Var = (qw6) fk1Var;
            int i = qw6Var.j0;
            if ((i & Integer.MIN_VALUE) != 0) {
                qw6Var.j0 = i - Integer.MIN_VALUE;
            } else {
                qw6Var = new qw6(this, fk1Var);
            }
        }
        qw6 qw6Var2 = qw6Var;
        Object obj = qw6Var2.h0;
        int i2 = qw6Var2.j0;
        try {
            if (i2 == 0) {
                x32.R(obj);
                ta8 ta8Var = ta8.a;
                qw6Var2.j0 = 1;
                Object objA = ta8.a(bqVar, "PUT", "/v1/users/me/stats", str, null, qw6Var2, 48);
                jm1 jm1Var = jm1.X;
                if (objA == jm1Var) {
                    return jm1Var;
                }
            } else {
                if (i2 != 1) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj);
            }
            oa8 oa8Var = oa8.a;
            oa8.d(true);
            return dj9.a;
        } catch (va8 e) {
            if (e.X != gb8.j0) {
                throw e;
            }
            oa8 oa8Var2 = oa8.a;
            oa8.d(false);
            throw e;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0076 A[Catch: va8 -> 0x003d, TRY_LEAVE, TryCatch #2 {va8 -> 0x003d, blocks: (B:47:0x0094, B:19:0x0039, B:34:0x0071, B:36:0x0076, B:24:0x0041, B:30:0x005c, B:27:0x0048), top: B:58:0x0023 }] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x007c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(bq bqVar, byte[] bArr, fk1 fk1Var) throws va8 {
        rw6 rw6Var;
        bq bqVar2;
        hb8 hb8Var;
        Object obj;
        Object objF;
        if (fk1Var instanceof rw6) {
            rw6Var = (rw6) fk1Var;
            int i = rw6Var.l0;
            if ((i & Integer.MIN_VALUE) != 0) {
                rw6Var.l0 = i - Integer.MIN_VALUE;
            } else {
                rw6Var = new rw6(this, fk1Var);
            }
        }
        Object objB = rw6Var.j0;
        int i2 = rw6Var.l0;
        ek1 ek1Var = null;
        Object obj2 = jm1.X;
        try {
            if (i2 == 0) {
                x32.R(objB);
                ta8 ta8Var = ta8.a;
                rw6Var.h0 = bqVar;
                rw6Var.l0 = 1;
                objB = ta8Var.b(bqVar, true, new ll(bqVar, bArr, ek1Var, (byte) 15), rw6Var);
                if (objB == obj2) {
                }
                return obj2;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 3) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    obj = rw6Var.i0;
                    try {
                        x32.R(objB);
                    } catch (Throwable unused) {
                    }
                    objB = obj;
                    return (hb8) objB;
                }
                bqVar2 = rw6Var.h0;
                x32.R(objB);
                hb8Var = (hb8) objB;
                if ((hb8Var == null ? hb8Var.g : null) == null) {
                    try {
                        oa8 oa8Var = oa8.a;
                        rw6Var.h0 = null;
                        rw6Var.i0 = objB;
                        rw6Var.l0 = 3;
                        objF = oa8Var.f(bqVar2, rw6Var);
                    } catch (Throwable unused2) {
                        obj = objB;
                    }
                    if (objF != obj2) {
                        Object obj3 = objB;
                        objB = objF;
                        obj = obj3;
                        objB = obj;
                    }
                    return obj2;
                }
                return (hb8) objB;
            }
            bqVar = rw6Var.h0;
            x32.R(objB);
            oa8 oa8Var2 = oa8.a;
            oa8.d(true);
            String str = ((pa8) objB).b;
            rw6Var.h0 = bqVar;
            rw6Var.l0 = 2;
            objB = a(bqVar, str, false, rw6Var);
            if (objB == obj2) {
                return obj2;
            }
            bqVar2 = bqVar;
            hb8Var = (hb8) objB;
            if ((hb8Var == null ? hb8Var.g : null) == null) {
            }
            return (hb8) objB;
        } catch (va8 e) {
            if (e.X == gb8.j0) {
                oa8 oa8Var3 = oa8.a;
                oa8.d(false);
            }
            throw e;
        }
    }
}
