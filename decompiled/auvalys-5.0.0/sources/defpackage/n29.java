package defpackage;

import android.content.Context;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class n29 {
    public static final n29 a = new n29();
    public static final sj8 b;
    public static final sj8 c;
    public static final sj8 d;
    public static final sj8 e;
    public static final or5 f;
    public static volatile boolean g;
    public static final HashMap h;

    static {
        sj8 sj8VarK = k75.k(new x19((List) null, (gb8) null, 6));
        b = sj8VarK;
        c = sj8VarK;
        sj8 sj8VarK2 = k75.k(he2.X);
        d = sj8VarK2;
        e = sj8VarK2;
        f = new or5();
        h = new HashMap();
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x005b, code lost:
    
        if (r5 == r4) goto L23;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(Context context, String str, fk1 fk1Var) {
        y19 y19Var;
        if (fk1Var instanceof y19) {
            y19Var = (y19) fk1Var;
            int i = y19Var.j0;
            if ((i & Integer.MIN_VALUE) != 0) {
                y19Var.j0 = i - Integer.MIN_VALUE;
            } else {
                y19Var = new y19(this, fk1Var);
            }
        }
        Object objX0 = y19Var.h0;
        int i2 = y19Var.j0;
        byte b2 = 2;
        ek1 ek1Var = null;
        jm1 jm1Var = jm1.X;
        if (i2 == 0) {
            x32.R(objX0);
            px1 px1Var = w32.a;
            mw1 mw1Var = mw1.Z;
            gm6 gm6Var = new gm6(context, str, ek1Var, b2);
            y19Var.j0 = 1;
            objX0 = rr5.x0(mw1Var, gm6Var, y19Var);
            if (objX0 != jm1Var) {
            }
            return jm1Var;
        }
        if (i2 != 1) {
            if (i2 == 2) {
                x32.R(objX0);
                return (p09) objX0;
            }
            qi0.p("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        x32.R(objX0);
        String str2 = (String) objX0;
        if (str2 == null) {
            return null;
        }
        px1 px1Var2 = w32.a;
        y20 y20Var = new y20(str2, ek1Var, b2);
        y19Var.j0 = 2;
        objX0 = rr5.x0(px1Var2, y20Var, y19Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Context context, fk1 fk1Var) {
        z19 z19Var;
        if (fk1Var instanceof z19) {
            z19Var = (z19) fk1Var;
            int i = z19Var.j0;
            if ((i & Integer.MIN_VALUE) != 0) {
                z19Var.j0 = i - Integer.MIN_VALUE;
            } else {
                z19Var = new z19(this, fk1Var);
            }
        }
        Object obj = z19Var.h0;
        jm1 jm1Var = jm1.X;
        int i2 = z19Var.j0;
        ek1 ek1Var = null;
        if (i2 == 0) {
            x32.R(obj);
            px1 px1Var = w32.a;
            mw1 mw1Var = mw1.Z;
            v7 v7Var = new v7(context, ek1Var, (byte) 15);
            z19Var.j0 = 1;
            if (rr5.x0(mw1Var, v7Var, z19Var) == jm1Var) {
                return jm1Var;
            }
        } else {
            if (i2 != 1) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            x32.R(obj);
        }
        sj8 sj8Var = b;
        x19 x19Var = new x19(ge2.X, (gb8) null, 6);
        sj8Var.getClass();
        sj8Var.n(null, x19Var);
        sj8 sj8Var2 = d;
        he2 he2Var = he2.X;
        sj8Var2.getClass();
        sj8Var2.n(null, he2Var);
        HashMap map = h;
        synchronized (map) {
            map.clear();
        }
        g = true;
        return dj9.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(bq bqVar, fk1 fk1Var) throws va8 {
        a29 a29Var;
        bq bqVar2;
        if (fk1Var instanceof a29) {
            a29Var = (a29) fk1Var;
            int i = a29Var.l0;
            if ((i & Integer.MIN_VALUE) != 0) {
                a29Var.l0 = i - Integer.MIN_VALUE;
            } else {
                a29Var = new a29(this, fk1Var);
            }
        }
        a29 a29Var2 = a29Var;
        Object objA = a29Var2.j0;
        int i2 = a29Var2.l0;
        Object obj = jm1.X;
        if (i2 == 0) {
            x32.R(objA);
            ta8 ta8Var = ta8.a;
            a29Var2.h0 = bqVar;
            a29Var2.l0 = 1;
            objA = ta8.a(bqVar, "POST", "/v1/temu", "{}", null, a29Var2, 48);
            if (objA != obj) {
                bqVar2 = bqVar;
            }
        }
        if (i2 != 1) {
            if (i2 != 2) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            s09 s09Var = a29Var2.i0;
            x32.R(objA);
            return s09Var;
        }
        bqVar2 = a29Var2.h0;
        x32.R(objA);
        pa8 pa8Var = (pa8) objA;
        p34 p34Var = z09.a;
        s09 s09VarC = z09.c(pa8Var.b);
        if (s09VarC == null) {
            throw new va8(gb8.s0, pa8Var.a, 12);
        }
        Context context = bqVar2.a;
        a29Var2.h0 = null;
        a29Var2.i0 = s09VarC;
        a29Var2.l0 = 2;
        return k(context, s09VarC, a29Var2) == obj ? obj : s09VarC;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0113 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:116:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:117:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:118:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:120:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:122:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:124:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x01ed  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x01f0  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x01f7  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x023a  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0242  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0267 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0268 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0269  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001e  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0285  */
    /* JADX WARN: Type inference failed for: r25v0, types: [n29] */
    /* JADX WARN: Type inference failed for: r2v24, types: [java.lang.Object, java.util.Map] */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v10, types: [bq, g76, java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v14, types: [bq, g76, java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v18 */
    /* JADX WARN: Type inference failed for: r4v19, types: [bq, ek1, g76, java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v23 */
    /* JADX WARN: Type inference failed for: r4v24, types: [android.content.Context, bq, g76, java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v26 */
    /* JADX WARN: Type inference failed for: r4v27 */
    /* JADX WARN: Type inference failed for: r4v28 */
    /* JADX WARN: Type inference failed for: r4v29 */
    /* JADX WARN: Type inference failed for: r4v30 */
    /* JADX WARN: Type inference failed for: r4v31 */
    /* JADX WARN: Type inference failed for: r4v32 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6, types: [android.content.Context, bq, g76, java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v7, types: [bq, ek1, g76] */
    /* JADX WARN: Type inference failed for: r4v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(bq bqVar, String str, fk1 fk1Var) throws va8 {
        b29 b29Var;
        Context context;
        Object objX0;
        g76 g76Var;
        ?? r4;
        jm1 jm1Var;
        String str2;
        Context context2;
        String str3;
        int i;
        int i2;
        Object objA;
        gb8 gb8Var;
        pa8 pa8Var;
        Object objX02;
        Context context3;
        pa8 pa8Var2;
        String str4;
        ?? r42;
        p09 p09Var;
        Context context4;
        String str5;
        ?? r43;
        s09 s09Var;
        ?? r44;
        String strE;
        b39 b39Var;
        p09 p09Var2;
        String str6;
        String str7;
        Context context5;
        ?? r45;
        Map map;
        LinkedHashMap linkedHashMap;
        bq bqVar2 = bqVar;
        String str8 = str;
        if (fk1Var instanceof b29) {
            b29Var = (b29) fk1Var;
            int i3 = b29Var.s0;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                b29Var.s0 = i3 - Integer.MIN_VALUE;
            } else {
                b29Var = new b29(this, fk1Var);
            }
        }
        b29 b29Var2 = b29Var;
        Object obj = b29Var2.q0;
        int i4 = b29Var2.s0;
        byte b2 = 3;
        gb8 gb8Var2 = gb8.j0;
        sj8 sj8Var = d;
        ek1 ek1Var = null;
        jm1 jm1Var2 = jm1.X;
        switch (i4) {
            case 0:
                x32.R(obj);
                context = bqVar2.a;
                p34 p34Var = z09.a;
                str8.getClass();
                if (!z09.b.d(str8)) {
                    throw new va8(gb8Var2, 0, 14);
                }
                px1 px1Var = w32.a;
                mw1 mw1Var = mw1.Z;
                gm6 gm6Var = new gm6(context, str8, ek1Var, b2);
                b29Var2.h0 = bqVar2;
                b29Var2.i0 = str8;
                b29Var2.j0 = context;
                b29Var2.s0 = 1;
                objX0 = rr5.x0(mw1Var, gm6Var, b29Var2);
                if (objX0 == jm1Var2) {
                    return jm1Var2;
                }
                g76Var = (g76) objX0;
                try {
                    ta8 ta8Var = ta8.a;
                    String str9 = "/v1/temu/" + str8;
                    if (g76Var == null) {
                        try {
                            str3 = (String) g76Var.Y;
                        } catch (va8 e2) {
                            e = e2;
                            str2 = str8;
                            context2 = context;
                            r4 = 0;
                            jm1Var = jm1Var2;
                            gb8Var = e.X;
                            if (gb8Var == gb8Var2) {
                            }
                            b29Var2.h0 = r4;
                            b29Var2.i0 = r4;
                            b29Var2.j0 = r4;
                            b29Var2.k0 = r4;
                            b29Var2.l0 = e;
                            b29Var2.s0 = 3;
                            if (e(context2, str2, b29Var2) != jm1Var) {
                            }
                        }
                    } else {
                        str3 = null;
                    }
                    b29Var2.h0 = null;
                    b29Var2.i0 = str8;
                    b29Var2.j0 = context;
                    b29Var2.k0 = g76Var;
                    b29Var2.s0 = 2;
                    i = 1;
                    r4 = 0;
                    jm1Var = jm1Var2;
                    bq bqVar3 = bqVar2;
                    i2 = 0;
                } catch (va8 e3) {
                    e = e3;
                    r4 = 0;
                    jm1Var = jm1Var2;
                }
                try {
                    objA = ta8.a(bqVar3, "GET", str9, null, str3, b29Var2, 24);
                    if (objA != jm1Var) {
                        return jm1Var;
                    }
                    str2 = str8;
                    context2 = context;
                    obj = objA;
                    r4 = r4;
                    try {
                        pa8Var = (pa8) obj;
                        if (pa8Var.a == 304 || g76Var == null) {
                            i2 = i;
                        }
                        String str10 = i2 == 0 ? pa8Var.b : (String) g76Var.X;
                        px1 px1Var2 = w32.a;
                        y20 y20Var = new y20(str10, r4, b2);
                        b29Var2.h0 = r4;
                        b29Var2.i0 = str2;
                        b29Var2.j0 = context2;
                        b29Var2.k0 = r4;
                        b29Var2.l0 = pa8Var;
                        b29Var2.m0 = str10;
                        b29Var2.p0 = i2;
                        b29Var2.s0 = 4;
                        objX02 = rr5.x0(px1Var2, y20Var, b29Var2);
                        if (objX02 != jm1Var) {
                            return jm1Var;
                        }
                        context3 = context2;
                        pa8Var2 = pa8Var;
                        str4 = str10;
                        obj = objX02;
                        r42 = r4;
                        String str11 = str2;
                        p09Var = (p09) obj;
                        if (p09Var != null) {
                            throw new va8(gb8.s0, pa8Var2.a, 12);
                        }
                        if (i2 != 0) {
                            px1 px1Var3 = w32.a;
                            mw1 mw1Var2 = mw1.Z;
                            h71 h71Var = new h71(context3, str11, str4, pa8Var2, null, (byte) 15);
                            context4 = context3;
                            str5 = str11;
                            b29Var2.h0 = r42;
                            b29Var2.i0 = str5;
                            b29Var2.j0 = context4;
                            b29Var2.k0 = r42;
                            b29Var2.l0 = r42;
                            b29Var2.m0 = r42;
                            b29Var2.n0 = p09Var;
                            b29Var2.p0 = i2;
                            b29Var2.s0 = 5;
                            r43 = r42;
                            if (rr5.x0(mw1Var2, h71Var, b29Var2) == jm1Var) {
                                return jm1Var;
                            }
                        } else {
                            context4 = context3;
                            str5 = str11;
                            r43 = r42;
                        }
                        s09Var = p09Var.a;
                        b29Var2.h0 = r43;
                        b29Var2.i0 = str5;
                        b29Var2.j0 = context4;
                        b29Var2.k0 = r43;
                        b29Var2.l0 = r43;
                        b29Var2.m0 = r43;
                        b29Var2.n0 = p09Var;
                        b29Var2.p0 = i2;
                        b29Var2.s0 = 6;
                        r44 = r43;
                        if (k(context4, s09Var, b29Var2) == jm1Var) {
                            return jm1Var;
                        }
                        p34 p34Var2 = z09.a;
                        strE = z09.e(p09Var.a);
                        b39Var = (b39) ((Map) sj8Var.getValue()).get(str5);
                        if (tt3.o0(b39Var != null ? b39Var.a : r44, strE)) {
                            return p09Var;
                        }
                        px1 px1Var4 = w32.a;
                        nj8 nj8Var = new nj8((Object) p09Var, (ek1) r44, (byte) 6);
                        b29Var2.h0 = r44;
                        b29Var2.i0 = str5;
                        b29Var2.j0 = context4;
                        b29Var2.k0 = r44;
                        b29Var2.l0 = r44;
                        b29Var2.m0 = r44;
                        b29Var2.n0 = p09Var;
                        b29Var2.o0 = strE;
                        b29Var2.p0 = i2;
                        b29Var2.s0 = 7;
                        Object objX03 = rr5.x0(px1Var4, nj8Var, b29Var2);
                        if (objX03 == jm1Var) {
                            return jm1Var;
                        }
                        Context context6 = context4;
                        p09Var2 = p09Var;
                        str6 = strE;
                        obj = objX03;
                        str7 = str5;
                        context5 = context6;
                        r45 = r44;
                        map = (Map) sj8Var.getValue();
                        b39 b39Var2 = new b39((Integer) obj, str6);
                        map.getClass();
                        if (map.isEmpty()) {
                            ?? SingletonMap = Collections.singletonMap(str7, b39Var2);
                            SingletonMap.getClass();
                            linkedHashMap = SingletonMap;
                        } else {
                            LinkedHashMap linkedHashMap2 = new LinkedHashMap(map);
                            linkedHashMap2.put(str7, b39Var2);
                            linkedHashMap = linkedHashMap2;
                        }
                        b29Var2.h0 = r45;
                        b29Var2.i0 = r45;
                        b29Var2.j0 = r45;
                        b29Var2.k0 = r45;
                        b29Var2.l0 = r45;
                        b29Var2.m0 = r45;
                        b29Var2.n0 = p09Var2;
                        b29Var2.o0 = r45;
                        b29Var2.p0 = i2;
                        b29Var2.s0 = 8;
                        return n(context5, linkedHashMap, b29Var2) == jm1Var ? jm1Var : p09Var2;
                    } catch (va8 e4) {
                        e = e4;
                        gb8Var = e.X;
                        if (gb8Var == gb8Var2) {
                        }
                        b29Var2.h0 = r4;
                        b29Var2.i0 = r4;
                        b29Var2.j0 = r4;
                        b29Var2.k0 = r4;
                        b29Var2.l0 = e;
                        b29Var2.s0 = 3;
                        if (e(context2, str2, b29Var2) != jm1Var) {
                        }
                    }
                } catch (va8 e5) {
                    e = e5;
                    str2 = str8;
                    context2 = context;
                    gb8Var = e.X;
                    if (gb8Var == gb8Var2) {
                        break;
                    }
                    b29Var2.h0 = r4;
                    b29Var2.i0 = r4;
                    b29Var2.j0 = r4;
                    b29Var2.k0 = r4;
                    b29Var2.l0 = e;
                    b29Var2.s0 = 3;
                    if (e(context2, str2, b29Var2) != jm1Var) {
                    }
                }
                break;
            case 1:
                Context context7 = b29Var2.j0;
                str8 = b29Var2.i0;
                bq bqVar4 = b29Var2.h0;
                x32.R(obj);
                context = context7;
                bqVar2 = bqVar4;
                objX0 = obj;
                g76Var = (g76) objX0;
                ta8 ta8Var2 = ta8.a;
                String str92 = "/v1/temu/" + str8;
                if (g76Var == null) {
                }
                b29Var2.h0 = null;
                b29Var2.i0 = str8;
                b29Var2.j0 = context;
                b29Var2.k0 = g76Var;
                b29Var2.s0 = 2;
                i = 1;
                r4 = 0;
                jm1Var = jm1Var2;
                bq bqVar32 = bqVar2;
                i2 = 0;
                objA = ta8.a(bqVar32, "GET", str92, null, str3, b29Var2, 24);
                if (objA != jm1Var) {
                }
                break;
            case 2:
                g76 g76Var2 = b29Var2.k0;
                context2 = b29Var2.j0;
                String str12 = b29Var2.i0;
                try {
                    x32.R(obj);
                    g76Var = g76Var2;
                    str2 = str12;
                    i = 1;
                    r4 = 0;
                    jm1Var = jm1Var2;
                    i2 = 0;
                    pa8Var = (pa8) obj;
                    if (pa8Var.a == 304) {
                        i2 = i;
                        if (i2 == 0) {
                        }
                        px1 px1Var22 = w32.a;
                        y20 y20Var2 = new y20(str10, r4, b2);
                        b29Var2.h0 = r4;
                        b29Var2.i0 = str2;
                        b29Var2.j0 = context2;
                        b29Var2.k0 = r4;
                        b29Var2.l0 = pa8Var;
                        b29Var2.m0 = str10;
                        b29Var2.p0 = i2;
                        b29Var2.s0 = 4;
                        objX02 = rr5.x0(px1Var22, y20Var2, b29Var2);
                        if (objX02 != jm1Var) {
                        }
                    }
                    map = (Map) sj8Var.getValue();
                    b39 b39Var22 = new b39((Integer) obj, str6);
                    map.getClass();
                    if (map.isEmpty()) {
                    }
                    b29Var2.h0 = r45;
                    b29Var2.i0 = r45;
                    b29Var2.j0 = r45;
                    b29Var2.k0 = r45;
                    b29Var2.l0 = r45;
                    b29Var2.m0 = r45;
                    b29Var2.n0 = p09Var2;
                    b29Var2.o0 = r45;
                    b29Var2.p0 = i2;
                    b29Var2.s0 = 8;
                    if (n(context5, linkedHashMap, b29Var2) == jm1Var) {
                    }
                } catch (va8 e6) {
                    e = e6;
                    str2 = str12;
                    r4 = 0;
                    jm1Var = jm1Var2;
                    gb8Var = e.X;
                    if (gb8Var == gb8Var2 && gb8Var != gb8.i0) {
                        throw e;
                    }
                    b29Var2.h0 = r4;
                    b29Var2.i0 = r4;
                    b29Var2.j0 = r4;
                    b29Var2.k0 = r4;
                    b29Var2.l0 = e;
                    b29Var2.s0 = 3;
                    if (e(context2, str2, b29Var2) != jm1Var) {
                        return jm1Var;
                    }
                    throw e;
                }
                break;
            case 3:
                va8 va8Var = (va8) b29Var2.l0;
                x32.R(obj);
                throw va8Var;
            case 4:
                i2 = b29Var2.p0;
                String str13 = b29Var2.m0;
                pa8 pa8Var3 = (pa8) b29Var2.l0;
                Context context8 = b29Var2.j0;
                str2 = b29Var2.i0;
                x32.R(obj);
                str4 = str13;
                pa8Var2 = pa8Var3;
                context3 = context8;
                r42 = 0;
                jm1Var = jm1Var2;
                String str112 = str2;
                p09Var = (p09) obj;
                if (p09Var != null) {
                }
                break;
            case 5:
                i2 = b29Var2.p0;
                p09Var = b29Var2.n0;
                Context context9 = b29Var2.j0;
                String str14 = b29Var2.i0;
                x32.R(obj);
                str5 = str14;
                jm1Var = jm1Var2;
                context4 = context9;
                r43 = 0;
                s09Var = p09Var.a;
                b29Var2.h0 = r43;
                b29Var2.i0 = str5;
                b29Var2.j0 = context4;
                b29Var2.k0 = r43;
                b29Var2.l0 = r43;
                b29Var2.m0 = r43;
                b29Var2.n0 = p09Var;
                b29Var2.p0 = i2;
                b29Var2.s0 = 6;
                r44 = r43;
                if (k(context4, s09Var, b29Var2) == jm1Var) {
                }
                p34 p34Var22 = z09.a;
                strE = z09.e(p09Var.a);
                b39Var = (b39) ((Map) sj8Var.getValue()).get(str5);
                if (tt3.o0(b39Var != null ? b39Var.a : r44, strE)) {
                }
                break;
            case 6:
                i2 = b29Var2.p0;
                p09Var = b29Var2.n0;
                Context context10 = b29Var2.j0;
                String str15 = b29Var2.i0;
                x32.R(obj);
                str5 = str15;
                jm1Var = jm1Var2;
                context4 = context10;
                r44 = 0;
                p34 p34Var222 = z09.a;
                strE = z09.e(p09Var.a);
                b39Var = (b39) ((Map) sj8Var.getValue()).get(str5);
                if (tt3.o0(b39Var != null ? b39Var.a : r44, strE)) {
                }
                break;
            case 7:
                i2 = b29Var2.p0;
                str6 = b29Var2.o0;
                p09 p09Var3 = b29Var2.n0;
                Context context11 = b29Var2.j0;
                String str16 = b29Var2.i0;
                x32.R(obj);
                str7 = str16;
                jm1Var = jm1Var2;
                context5 = context11;
                p09Var2 = p09Var3;
                r45 = 0;
                map = (Map) sj8Var.getValue();
                b39 b39Var222 = new b39((Integer) obj, str6);
                map.getClass();
                if (map.isEmpty()) {
                }
                b29Var2.h0 = r45;
                b29Var2.i0 = r45;
                b29Var2.j0 = r45;
                b29Var2.k0 = r45;
                b29Var2.l0 = r45;
                b29Var2.m0 = r45;
                b29Var2.n0 = p09Var2;
                b29Var2.o0 = r45;
                b29Var2.p0 = i2;
                b29Var2.s0 = 8;
                if (n(context5, linkedHashMap, b29Var2) == jm1Var) {
                }
                break;
            case 8:
                p09 p09Var4 = b29Var2.n0;
                x32.R(obj);
                return p09Var4;
            default:
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x013d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(Context context, String str, fk1 fk1Var) {
        c29 c29Var;
        Object value;
        x19 x19Var;
        Context context2;
        String str2;
        sj8 sj8Var;
        String str3;
        HashMap map;
        if (fk1Var instanceof c29) {
            c29Var = (c29) fk1Var;
            int i = c29Var.l0;
            if ((i & Integer.MIN_VALUE) != 0) {
                c29Var.l0 = i - Integer.MIN_VALUE;
            } else {
                c29Var = new c29(this, fk1Var);
            }
        }
        Object obj = c29Var.j0;
        Object obj2 = jm1.X;
        int i2 = c29Var.l0;
        ek1 ek1Var = null;
        if (i2 == 0) {
            x32.R(obj);
            List list = ((x19) b.getValue()).a;
            if (list != null && !list.isEmpty()) {
                Iterator it = list.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    if (tt3.o0(((s09) it.next()).a, str)) {
                        ArrayList arrayList = new ArrayList();
                        for (Object obj3 : list) {
                            if (!tt3.o0(((s09) obj3).a, str)) {
                                arrayList.add(obj3);
                            }
                        }
                        sj8 sj8Var2 = b;
                        do {
                            value = sj8Var2.getValue();
                            x19Var = (x19) value;
                        } while (!sj8Var2.l(value, new x19(arrayList, x19Var.b, x19Var.c)));
                        px1 px1Var = w32.a;
                        mw1 mw1Var = mw1.Z;
                        d29 d29Var = new d29(context, arrayList, ek1Var, (byte) 0);
                        c29Var.h0 = context;
                        c29Var.i0 = str;
                        c29Var.l0 = 1;
                        if (rr5.x0(mw1Var, d29Var, c29Var) != obj2) {
                            break;
                        }
                    }
                }
            }
            map = h;
            synchronized (map) {
            }
        } else if (i2 == 1) {
            str = c29Var.i0;
            context = c29Var.h0;
            x32.R(obj);
        } else {
            if (i2 != 2) {
                if (i2 != 3) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                str3 = c29Var.i0;
                x32.R(obj);
                str2 = str3;
                map = h;
                synchronized (map) {
                }
                return dj9.a;
            }
            str2 = c29Var.i0;
            context2 = c29Var.h0;
            x32.R(obj);
            sj8Var = d;
            if (((Map) sj8Var.getValue()).containsKey(str2)) {
                Map map2 = (Map) sj8Var.getValue();
                map2.getClass();
                LinkedHashMap linkedHashMap = new LinkedHashMap(map2);
                linkedHashMap.remove(str2);
                int size = linkedHashMap.size();
                Map map3 = linkedHashMap;
                if (size == 0) {
                    map3 = he2.X;
                } else if (size == 1) {
                    Map.Entry entry = (Map.Entry) linkedHashMap.entrySet().iterator().next();
                    Map mapSingletonMap = Collections.singletonMap(entry.getKey(), entry.getValue());
                    mapSingletonMap.getClass();
                    map3 = mapSingletonMap;
                }
                c29Var.h0 = null;
                c29Var.i0 = str2;
                c29Var.l0 = 3;
                if (n(context2, map3, c29Var) != obj2) {
                    str3 = str2;
                    str2 = str3;
                }
                return obj2;
            }
            map = h;
            synchronized (map) {
            }
        }
        px1 px1Var2 = w32.a;
        mw1 mw1Var2 = mw1.Z;
        gm6 gm6Var = new gm6(context, str, ek1Var, (byte) 4);
        c29Var.h0 = context;
        c29Var.i0 = str;
        c29Var.l0 = 2;
        if (rr5.x0(mw1Var2, gm6Var, c29Var) != obj2) {
            String str4 = str;
            context2 = context;
            str2 = str4;
            sj8Var = d;
            if (((Map) sj8Var.getValue()).containsKey(str2)) {
            }
            map = h;
            synchronized (map) {
            }
        }
        return obj2;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(Context context, fk1 fk1Var) throws Throwable {
        e29 e29Var;
        if (fk1Var instanceof e29) {
            e29Var = (e29) fk1Var;
            int i = e29Var.j0;
            if ((i & Integer.MIN_VALUE) != 0) {
                e29Var.j0 = i - Integer.MIN_VALUE;
            } else {
                e29Var = new e29(this, fk1Var);
            }
        }
        Object obj = e29Var.h0;
        int i2 = e29Var.j0;
        if (i2 == 0) {
            x32.R(obj);
            e29Var.j0 = 1;
            Object objJ = j(context, e29Var);
            Object obj2 = jm1.X;
            if (objJ == obj2) {
                return obj2;
            }
        } else {
            if (i2 != 1) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            x32.R(obj);
        }
        List list = ((x19) b.getValue()).a;
        return new Integer(list != null ? list.size() : 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g(bq bqVar, String str, fk1 fk1Var) {
        f29 f29Var;
        Object tg7Var;
        if (fk1Var instanceof f29) {
            f29Var = (f29) fk1Var;
            int i = f29Var.j0;
            if ((i & Integer.MIN_VALUE) != 0) {
                f29Var.j0 = i - Integer.MIN_VALUE;
            } else {
                f29Var = new f29(this, fk1Var);
            }
        }
        f29 f29Var2 = f29Var;
        Object objA = f29Var2.h0;
        int i2 = f29Var2.j0;
        v09 v09Var = null;
        if (i2 == 0) {
            x32.R(objA);
            ta8 ta8Var = ta8.a;
            String strM = u06.m("/v1/invites/", str);
            f29Var2.j0 = 1;
            objA = ta8.a(bqVar, "GET", strM, null, null, f29Var2, 56);
            jm1 jm1Var = jm1.X;
            if (objA == jm1Var) {
                return jm1Var;
            }
        } else {
            if (i2 != 1) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            x32.R(objA);
        }
        pa8 pa8Var = (pa8) objA;
        p34 p34Var = z09.a;
        String str2 = pa8Var.b;
        if (rp8.e0(str2)) {
            tg7Var = null;
        } else {
            try {
                tg7Var = (v09) z09.a.b(v09.Companion.serializer(), str2);
            } catch (Throwable th) {
                tg7Var = new tg7(th);
            }
            if (tg7Var instanceof tg7) {
            }
        }
        v09 v09Var2 = (v09) tg7Var;
        if (v09Var2 != null && !rp8.e0(v09Var2.a)) {
            v09Var = v09Var2;
        }
        if (v09Var != null) {
            return v09Var;
        }
        throw new va8(gb8.s0, pa8Var.a, 12);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object h(bq bqVar, String str, fk1 fk1Var) throws va8 {
        g29 g29Var;
        bq bqVar2;
        if (fk1Var instanceof g29) {
            g29Var = (g29) fk1Var;
            int i = g29Var.l0;
            if ((i & Integer.MIN_VALUE) != 0) {
                g29Var.l0 = i - Integer.MIN_VALUE;
            } else {
                g29Var = new g29(this, fk1Var);
            }
        }
        g29 g29Var2 = g29Var;
        Object objA = g29Var2.j0;
        int i2 = g29Var2.l0;
        Object obj = jm1.X;
        if (i2 == 0) {
            x32.R(objA);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            c44 c44VarB = i34.b(str);
            c44VarB.getClass();
            String string = new x34(linkedHashMap).toString();
            ta8 ta8Var = ta8.a;
            g29Var2.h0 = bqVar;
            g29Var2.l0 = 1;
            objA = ta8.a(bqVar, "POST", "/v1/temu/join", string, null, g29Var2, 48);
            if (objA != obj) {
                bqVar2 = bqVar;
            }
        }
        if (i2 != 1) {
            if (i2 != 2) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            s09 s09Var = g29Var2.i0;
            x32.R(objA);
            return s09Var;
        }
        bqVar2 = g29Var2.h0;
        x32.R(objA);
        pa8 pa8Var = (pa8) objA;
        p34 p34Var = z09.a;
        s09 s09VarC = z09.c(pa8Var.b);
        if (s09VarC == null) {
            throw new va8(gb8.s0, pa8Var.a, 12);
        }
        Context context = bqVar2.a;
        g29Var2.h0 = null;
        g29Var2.i0 = s09VarC;
        g29Var2.l0 = 2;
        return k(context, s09VarC, g29Var2) == obj ? obj : s09VarC;
    }

    /* JADX WARN: Code restructure failed: missing block: B:39:0x008c, code lost:
    
        if (e(r13, r14, r7) == r11) goto L40;
     */
    /* JADX WARN: Removed duplicated region for block: B:34:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object i(bq bqVar, String str, fk1 fk1Var) throws va8 {
        h29 h29Var;
        String str2;
        va8 va8Var;
        gb8 gb8Var;
        gb8 gb8Var2;
        if (fk1Var instanceof h29) {
            h29Var = (h29) fk1Var;
            int i = h29Var.l0;
            if ((i & Integer.MIN_VALUE) != 0) {
                h29Var.l0 = i - Integer.MIN_VALUE;
            } else {
                h29Var = new h29(this, fk1Var);
            }
        }
        h29 h29Var2 = h29Var;
        Object obj = h29Var2.j0;
        int i2 = h29Var2.l0;
        Object obj2 = jm1.X;
        if (i2 == 0) {
            x32.R(obj);
            try {
                ta8 ta8Var = ta8.a;
                str2 = "/v1/temu/" + str + "/leave";
                h29Var2.h0 = bqVar;
                h29Var2.i0 = str;
                h29Var2.l0 = 1;
            } catch (va8 e2) {
                e = e2;
                va8Var = e;
                gb8Var = gb8.j0;
                gb8Var2 = va8Var.X;
                if (gb8Var2 != gb8Var && gb8Var2 != gb8.i0) {
                    throw va8Var;
                }
                Context context = bqVar.a;
                h29Var2.h0 = null;
                h29Var2.i0 = null;
                h29Var2.l0 = 2;
            }
            try {
                if (ta8.a(bqVar, "POST", str2, null, null, h29Var2, 56) != obj2) {
                    bqVar = bqVar;
                }
            } catch (va8 e3) {
                va8Var = e3;
                bqVar = bqVar;
                gb8Var = gb8.j0;
                gb8Var2 = va8Var.X;
                if (gb8Var2 != gb8Var) {
                }
                Context context2 = bqVar.a;
                h29Var2.h0 = null;
                h29Var2.i0 = null;
                h29Var2.l0 = 2;
            }
            return obj2;
        }
        if (i2 != 1) {
            if (i2 == 2) {
                x32.R(obj);
                return dj9.a;
            }
            qi0.p("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        str = h29Var2.i0;
        bqVar = h29Var2.h0;
        try {
            x32.R(obj);
        } catch (va8 e4) {
            e = e4;
            va8Var = e;
            gb8Var = gb8.j0;
            gb8Var2 = va8Var.X;
            if (gb8Var2 != gb8Var) {
                throw va8Var;
            }
            Context context22 = bqVar.a;
            h29Var2.h0 = null;
            h29Var2.i0 = null;
            h29Var2.l0 = 2;
        }
        Context context222 = bqVar.a;
        h29Var2.h0 = null;
        h29Var2.i0 = null;
        h29Var2.l0 = 2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:39:0x0095, code lost:
    
        if (r9 != r11) goto L41;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /* JADX WARN: Type inference failed for: r10v0, types: [android.content.Context] */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v11, types: [mr5] */
    /* JADX WARN: Type inference failed for: r10v13 */
    /* JADX WARN: Type inference failed for: r10v14 */
    /* JADX WARN: Type inference failed for: r10v2, types: [mr5] */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r10v8, types: [mr5] */
    /* JADX WARN: Type inference failed for: r10v9, types: [mr5] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object j(Context context, fk1 fk1Var) throws Throwable {
        i29 i29Var;
        or5 or5Var;
        Context context2;
        or5 or5Var2;
        Context context3;
        dj9 dj9Var = dj9.a;
        if (fk1Var instanceof i29) {
            i29Var = (i29) fk1Var;
            int i = i29Var.l0;
            if ((i & Integer.MIN_VALUE) != 0) {
                i29Var.l0 = i - Integer.MIN_VALUE;
            } else {
                i29Var = new i29(this, fk1Var);
            }
        }
        Object objX0 = i29Var.j0;
        jm1 jm1Var = jm1.X;
        int i2 = i29Var.l0;
        try {
        } catch (Throwable th) {
            th = th;
        }
        try {
            if (i2 == 0) {
                x32.R(objX0);
                if (g) {
                    return dj9Var;
                }
                or5Var = f;
                i29Var.h0 = context;
                i29Var.i0 = or5Var;
                i29Var.l0 = 1;
                context2 = context;
                if (or5Var.d(i29Var) != jm1Var) {
                }
                return jm1Var;
            }
            if (i2 == 1) {
                ?? r10 = i29Var.i0;
                Context context4 = i29Var.h0;
                x32.R(objX0);
                or5Var = r10;
                context2 = context4;
            } else {
                if (i2 != 2) {
                    if (i2 != 3) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    mr5 mr5Var = i29Var.i0;
                    x32.R(objX0);
                    context = mr5Var;
                    g76 g76Var = (g76) objX0;
                    List list = (List) g76Var.X;
                    Map map = (Map) g76Var.Y;
                    sj8 sj8Var = b;
                    if (((x19) sj8Var.getValue()).a == null) {
                        sj8Var.n(null, new x19(list, (gb8) null, 6));
                    }
                    sj8 sj8Var2 = d;
                    if (((Map) sj8Var2.getValue()).isEmpty()) {
                        sj8Var2.m(map);
                    }
                    g = true;
                    context.j(null);
                    return dj9Var;
                }
                ?? r102 = i29Var.i0;
                context3 = i29Var.h0;
                x32.R(objX0);
                or5Var2 = r102;
                px1 px1Var = w32.a;
                mw1 mw1Var = mw1.Z;
                db8 db8Var = new db8((hb8) objX0, context3, (ek1) null);
                i29Var.h0 = null;
                i29Var.i0 = or5Var2;
                i29Var.l0 = 3;
                objX0 = rr5.x0(mw1Var, db8Var, i29Var);
                context = or5Var2;
            }
            if (g) {
                or5Var.j(null);
                return dj9Var;
            }
            fb8 fb8Var = fb8.a;
            i29Var.h0 = context2;
            i29Var.i0 = or5Var;
            i29Var.l0 = 2;
            Object objB = fb8Var.b(context2, i29Var);
            if (objB != jm1Var) {
                Context context5 = context2;
                or5Var2 = or5Var;
                objX0 = objB;
                context3 = context5;
                px1 px1Var2 = w32.a;
                mw1 mw1Var2 = mw1.Z;
                db8 db8Var2 = new db8((hb8) objX0, context3, (ek1) null);
                i29Var.h0 = null;
                i29Var.i0 = or5Var2;
                i29Var.l0 = 3;
                objX0 = rr5.x0(mw1Var2, db8Var2, i29Var);
                context = or5Var2;
            }
            return jm1Var;
        } catch (Throwable th2) {
            context = or5Var;
            th = th2;
            context.j(null);
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object k(Context context, s09 s09Var, fk1 fk1Var) {
        j29 j29Var;
        ArrayList arrayListB1;
        Object value;
        x19 x19Var;
        if (fk1Var instanceof j29) {
            j29Var = (j29) fk1Var;
            int i = j29Var.l0;
            if ((i & Integer.MIN_VALUE) != 0) {
                j29Var.l0 = i - Integer.MIN_VALUE;
            } else {
                j29Var = new j29(this, fk1Var);
            }
        }
        Object obj = j29Var.j0;
        int i2 = j29Var.l0;
        dj9 dj9Var = dj9.a;
        byte b2 = 1;
        ek1 ek1Var = null;
        Object obj2 = jm1.X;
        if (i2 == 0) {
            x32.R(obj);
            j29Var.h0 = context;
            j29Var.i0 = s09Var;
            j29Var.l0 = 1;
            if (j(context, j29Var) != obj2) {
            }
            return obj2;
        }
        if (i2 != 1) {
            if (i2 == 2) {
                x32.R(obj);
                return dj9Var;
            }
            qi0.p("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        s09Var = j29Var.i0;
        context = j29Var.h0;
        x32.R(obj);
        sj8 sj8Var = b;
        List list = ((x19) sj8Var.getValue()).a;
        if (list == null) {
            list = ge2.X;
        }
        Iterator it = list.iterator();
        int i3 = 0;
        while (true) {
            if (!it.hasNext()) {
                i3 = -1;
                break;
            }
            if (tt3.o0(((s09) it.next()).a, s09Var.a)) {
                break;
            }
            i3++;
        }
        if (i3 < 0 || !tt3.o0(list.get(i3), s09Var)) {
            if (i3 >= 0) {
                arrayListB1 = new ArrayList(list);
                arrayListB1.set(i3, s09Var);
            } else {
                arrayListB1 = i81.b1(r55.Y(s09Var), list);
            }
            do {
                value = sj8Var.getValue();
                x19Var = (x19) value;
            } while (!sj8Var.l(value, new x19(arrayListB1, x19Var.b, x19Var.c)));
            px1 px1Var = w32.a;
            mw1 mw1Var = mw1.Z;
            d29 d29Var = new d29(context, arrayListB1, ek1Var, b2);
            j29Var.h0 = null;
            j29Var.i0 = null;
            j29Var.l0 = 2;
            if (rr5.x0(mw1Var, d29Var, j29Var) == obj2) {
                return obj2;
            }
        }
        return dj9Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0091 A[PHI: r1 r14 r15
      0x0091: PHI (r1v7 bq) = (r1v5 bq), (r1v8 bq) binds: [B:33:0x008d, B:26:0x005b] A[DONT_GENERATE, DONT_INLINE]
      0x0091: PHI (r14v9 android.content.Context) = (r14v7 android.content.Context), (r14v11 android.content.Context) binds: [B:33:0x008d, B:26:0x005b] A[DONT_GENERATE, DONT_INLINE]
      0x0091: PHI (r15v6 java.lang.Object) = (r15v5 java.lang.Object), (r15v1 java.lang.Object) binds: [B:33:0x008d, B:26:0x005b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00de A[Catch: va8 -> 0x0031, TryCatch #1 {va8 -> 0x0031, blocks: (B:13:0x002d, B:18:0x003c, B:75:0x01a3, B:76:0x01a5, B:78:0x01ad, B:79:0x01ae, B:85:0x01c2, B:86:0x01c3, B:21:0x0047, B:50:0x00fc, B:51:0x0112, B:53:0x0118, B:54:0x0124, B:56:0x0136, B:59:0x0140, B:60:0x0144, B:62:0x014a, B:64:0x0156, B:65:0x016b, B:67:0x0171, B:69:0x0183, B:70:0x018f, B:24:0x0053, B:44:0x00d2, B:46:0x00de, B:87:0x01c4, B:88:0x01cf, B:41:0x00b9, B:77:0x01a6), top: B:100:0x0024, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0118 A[Catch: va8 -> 0x0031, LOOP:0: B:51:0x0112->B:53:0x0118, LOOP_END, TryCatch #1 {va8 -> 0x0031, blocks: (B:13:0x002d, B:18:0x003c, B:75:0x01a3, B:76:0x01a5, B:78:0x01ad, B:79:0x01ae, B:85:0x01c2, B:86:0x01c3, B:21:0x0047, B:50:0x00fc, B:51:0x0112, B:53:0x0118, B:54:0x0124, B:56:0x0136, B:59:0x0140, B:60:0x0144, B:62:0x014a, B:64:0x0156, B:65:0x016b, B:67:0x0171, B:69:0x0183, B:70:0x018f, B:24:0x0053, B:44:0x00d2, B:46:0x00de, B:87:0x01c4, B:88:0x01cf, B:41:0x00b9, B:77:0x01a6), top: B:100:0x0024, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0140 A[Catch: va8 -> 0x0031, TryCatch #1 {va8 -> 0x0031, blocks: (B:13:0x002d, B:18:0x003c, B:75:0x01a3, B:76:0x01a5, B:78:0x01ad, B:79:0x01ae, B:85:0x01c2, B:86:0x01c3, B:21:0x0047, B:50:0x00fc, B:51:0x0112, B:53:0x0118, B:54:0x0124, B:56:0x0136, B:59:0x0140, B:60:0x0144, B:62:0x014a, B:64:0x0156, B:65:0x016b, B:67:0x0171, B:69:0x0183, B:70:0x018f, B:24:0x0053, B:44:0x00d2, B:46:0x00de, B:87:0x01c4, B:88:0x01cf, B:41:0x00b9, B:77:0x01a6), top: B:100:0x0024, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x014a A[Catch: va8 -> 0x0031, TryCatch #1 {va8 -> 0x0031, blocks: (B:13:0x002d, B:18:0x003c, B:75:0x01a3, B:76:0x01a5, B:78:0x01ad, B:79:0x01ae, B:85:0x01c2, B:86:0x01c3, B:21:0x0047, B:50:0x00fc, B:51:0x0112, B:53:0x0118, B:54:0x0124, B:56:0x0136, B:59:0x0140, B:60:0x0144, B:62:0x014a, B:64:0x0156, B:65:0x016b, B:67:0x0171, B:69:0x0183, B:70:0x018f, B:24:0x0053, B:44:0x00d2, B:46:0x00de, B:87:0x01c4, B:88:0x01cf, B:41:0x00b9, B:77:0x01a6), top: B:100:0x0024, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01c4 A[Catch: va8 -> 0x0031, TryCatch #1 {va8 -> 0x0031, blocks: (B:13:0x002d, B:18:0x003c, B:75:0x01a3, B:76:0x01a5, B:78:0x01ad, B:79:0x01ae, B:85:0x01c2, B:86:0x01c3, B:21:0x0047, B:50:0x00fc, B:51:0x0112, B:53:0x0118, B:54:0x0124, B:56:0x0136, B:59:0x0140, B:60:0x0144, B:62:0x014a, B:64:0x0156, B:65:0x016b, B:67:0x0171, B:69:0x0183, B:70:0x018f, B:24:0x0053, B:44:0x00d2, B:46:0x00de, B:87:0x01c4, B:88:0x01cf, B:41:0x00b9, B:77:0x01a6), top: B:100:0x0024, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x01a6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Enum l(bq bqVar, fk1 fk1Var) throws va8 {
        k29 k29Var;
        Object value;
        x19 x19Var;
        gb8 gb8Var;
        bq bqVar2;
        Context context;
        Object value2;
        List listD;
        bq bqVar3;
        Context context2;
        List list;
        HashSet hashSet;
        Iterator it;
        Set setKeySet;
        Iterator it2;
        HashSet hashSet2;
        HashMap map;
        if (fk1Var instanceof k29) {
            k29Var = (k29) fk1Var;
            int i = k29Var.n0;
            if ((i & Integer.MIN_VALUE) != 0) {
                k29Var.n0 = i - Integer.MIN_VALUE;
            } else {
                k29Var = new k29(this, fk1Var);
            }
        }
        k29 k29Var2 = k29Var;
        Object objB = k29Var2.l0;
        jm1 jm1Var = jm1.X;
        ek1 ek1Var = null;
        try {
            switch (k29Var2.n0) {
                case 0:
                    x32.R(objB);
                    Context context3 = bqVar.a;
                    k29Var2.h0 = bqVar;
                    k29Var2.i0 = context3;
                    k29Var2.n0 = 1;
                    if (j(context3, k29Var2) != jm1Var) {
                        bqVar2 = bqVar;
                        context = context3;
                        fb8 fb8Var = fb8.a;
                        k29Var2.h0 = bqVar2;
                        k29Var2.i0 = context;
                        k29Var2.n0 = 2;
                        objB = fb8Var.b(context, k29Var2);
                        if (objB != jm1Var) {
                            if (objB != null) {
                                sj8 sj8Var = b;
                                x19 x19Var2 = new x19(ge2.X, (gb8) null, 6);
                                sj8Var.getClass();
                                sj8Var.n(null, x19Var2);
                                return null;
                            }
                            sj8 sj8Var2 = b;
                            do {
                                value2 = sj8Var2.getValue();
                            } while (!sj8Var2.l(value2, new x19(((x19) value2).a, (gb8) null, 4)));
                            ta8 ta8Var = ta8.a;
                            k29Var2.h0 = bqVar2;
                            k29Var2.i0 = context;
                            k29Var2.n0 = 3;
                            objB = ta8.a(bqVar2, "GET", "/v1/temu", null, null, k29Var2, 56);
                            if (objB != jm1Var) {
                                bq bqVar4 = bqVar2;
                                Context context4 = context;
                                pa8 pa8Var = (pa8) objB;
                                p34 p34Var = z09.a;
                                listD = z09.d(pa8Var.b);
                                if (listD != null) {
                                    throw new va8(gb8.s0, pa8Var.a, 12);
                                }
                                px1 px1Var = w32.a;
                                mw1 mw1Var = mw1.Z;
                                nj8 nj8Var = new nj8(context4, listD, ek1Var, (byte) 7);
                                k29Var2.h0 = bqVar4;
                                k29Var2.i0 = context4;
                                k29Var2.j0 = listD;
                                k29Var2.n0 = 4;
                                if (rr5.x0(mw1Var, nj8Var, k29Var2) != jm1Var) {
                                    bqVar3 = bqVar4;
                                    context2 = context4;
                                    list = listD;
                                    sj8 sj8Var3 = b;
                                    x19 x19Var3 = new x19(list, (gb8) null, 6);
                                    sj8Var3.getClass();
                                    sj8Var3.n(null, x19Var3);
                                    hashSet = new HashSet();
                                    it = list.iterator();
                                    while (it.hasNext()) {
                                        hashSet.add(((s09) it.next()).a);
                                    }
                                    setKeySet = ((Map) d.getValue()).keySet();
                                    if ((setKeySet instanceof Collection) || !setKeySet.isEmpty()) {
                                        it2 = setKeySet.iterator();
                                        while (it2.hasNext()) {
                                            if (!hashSet.contains((String) it2.next())) {
                                                Map map2 = (Map) d.getValue();
                                                LinkedHashMap linkedHashMap = new LinkedHashMap();
                                                for (Map.Entry entry : map2.entrySet()) {
                                                    if (hashSet.contains((String) entry.getKey())) {
                                                        linkedHashMap.put(entry.getKey(), entry.getValue());
                                                    }
                                                }
                                                k29Var2.h0 = bqVar3;
                                                k29Var2.i0 = null;
                                                k29Var2.j0 = list;
                                                k29Var2.k0 = hashSet;
                                                k29Var2.n0 = 5;
                                                if (n(context2, linkedHashMap, k29Var2) != jm1Var) {
                                                    hashSet2 = hashSet;
                                                    hashSet = hashSet2;
                                                }
                                            }
                                        }
                                    }
                                    map = h;
                                    synchronized (map) {
                                        map.keySet().retainAll(hashSet);
                                    }
                                    k29Var2.h0 = null;
                                    k29Var2.i0 = null;
                                    k29Var2.j0 = null;
                                    k29Var2.k0 = null;
                                    k29Var2.n0 = 6;
                                    if (m(bqVar3, list, k29Var2) != jm1Var) {
                                        return null;
                                    }
                                }
                            }
                        }
                    }
                    return jm1Var;
                case 1:
                    context = k29Var2.i0;
                    bqVar2 = k29Var2.h0;
                    x32.R(objB);
                    fb8 fb8Var2 = fb8.a;
                    k29Var2.h0 = bqVar2;
                    k29Var2.i0 = context;
                    k29Var2.n0 = 2;
                    objB = fb8Var2.b(context, k29Var2);
                    if (objB != jm1Var) {
                    }
                    return jm1Var;
                case 2:
                    context = k29Var2.i0;
                    bqVar2 = k29Var2.h0;
                    x32.R(objB);
                    if (objB != null) {
                    }
                    break;
                case 3:
                    context = k29Var2.i0;
                    bqVar2 = k29Var2.h0;
                    x32.R(objB);
                    bq bqVar42 = bqVar2;
                    Context context42 = context;
                    pa8 pa8Var2 = (pa8) objB;
                    p34 p34Var2 = z09.a;
                    listD = z09.d(pa8Var2.b);
                    if (listD != null) {
                    }
                    break;
                case 4:
                    List list2 = k29Var2.j0;
                    Context context5 = k29Var2.i0;
                    bqVar3 = k29Var2.h0;
                    x32.R(objB);
                    list = list2;
                    context2 = context5;
                    sj8 sj8Var32 = b;
                    x19 x19Var32 = new x19(list, (gb8) null, 6);
                    sj8Var32.getClass();
                    sj8Var32.n(null, x19Var32);
                    hashSet = new HashSet();
                    it = list.iterator();
                    while (it.hasNext()) {
                    }
                    setKeySet = ((Map) d.getValue()).keySet();
                    if (setKeySet instanceof Collection) {
                        it2 = setKeySet.iterator();
                        while (it2.hasNext()) {
                        }
                        map = h;
                        synchronized (map) {
                        }
                        break;
                    }
                    return jm1Var;
                case 5:
                    hashSet2 = k29Var2.k0;
                    list = k29Var2.j0;
                    bqVar3 = k29Var2.h0;
                    x32.R(objB);
                    hashSet = hashSet2;
                    map = h;
                    synchronized (map) {
                    }
                    break;
                case 6:
                    x32.R(objB);
                    return null;
                default:
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
            }
        } catch (va8 e2) {
            sj8 sj8Var4 = b;
            do {
                value = sj8Var4.getValue();
                x19Var = (x19) value;
                gb8Var = e2.X;
            } while (!sj8Var4.l(value, new x19(gb8Var == gb8.h0 ? ge2.X : x19Var.a, gb8Var, 2)));
            return e2.X;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:55:0x00b9 -> B:19:0x003d). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m(bq bqVar, List list, fk1 fk1Var) {
        l29 l29Var;
        bq bqVar2;
        Iterator it;
        if (fk1Var instanceof l29) {
            l29Var = (l29) fk1Var;
            int i = l29Var.l0;
            if ((i & Integer.MIN_VALUE) != 0) {
                l29Var.l0 = i - Integer.MIN_VALUE;
            } else {
                l29Var = new l29(this, fk1Var);
            }
        }
        Object obj = l29Var.j0;
        int i2 = l29Var.l0;
        if (i2 == 0) {
            x32.R(obj);
            Iterator it2 = list.iterator();
            bqVar2 = bqVar;
            it = it2;
        } else {
            if (i2 != 1) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            it = l29Var.i0;
            bqVar2 = l29Var.h0;
            try {
                x32.R(obj);
            } catch (va8 e2) {
                gb8 gb8Var = gb8.X;
                gb8 gb8Var2 = e2.X;
                if (gb8Var2 != gb8Var && gb8Var2 != gb8.Y && gb8Var2 != gb8.r0) {
                }
            }
        }
        while (it.hasNext()) {
            s09 s09Var = (s09) it.next();
            List list2 = s09Var.e;
            String str = s09Var.a;
            if (list2.size() >= 2) {
                List list3 = s09Var.e;
                int i3 = 0;
                if (list3 == null || !list3.isEmpty()) {
                    Iterator it3 = list3.iterator();
                    while (it3.hasNext()) {
                        if (((h19) it3.next()).d != null && (i3 = i3 + 1) < 0) {
                            r55.k0();
                            throw null;
                        }
                    }
                }
                if (i3 >= 2) {
                    b39 b39Var = (b39) ((Map) d.getValue()).get(str);
                    if (tt3.o0(b39Var != null ? b39Var.a : null, z09.e(s09Var))) {
                        continue;
                    } else {
                        l29Var.h0 = bqVar2;
                        l29Var.i0 = it;
                        l29Var.l0 = 1;
                        Object objD = d(bqVar2, str, l29Var);
                        Object obj2 = jm1.X;
                        if (objD == obj2) {
                            return obj2;
                        }
                    }
                } else {
                    continue;
                }
            }
        }
        return dj9.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object n(Context context, Map map, fk1 fk1Var) {
        m29 m29Var;
        if (fk1Var instanceof m29) {
            m29Var = (m29) fk1Var;
            int i = m29Var.j0;
            if ((i & Integer.MIN_VALUE) != 0) {
                m29Var.j0 = i - Integer.MIN_VALUE;
            } else {
                m29Var = new m29(this, fk1Var);
            }
        }
        Object obj = m29Var.h0;
        int i2 = m29Var.j0;
        ek1 ek1Var = null;
        if (i2 == 0) {
            x32.R(obj);
            d.m(map);
            px1 px1Var = w32.a;
            mw1 mw1Var = mw1.Z;
            ht6 ht6Var = new ht6((Object) context, (Object) map, ek1Var, (byte) 19);
            m29Var.j0 = 1;
            Object objX0 = rr5.x0(mw1Var, ht6Var, m29Var);
            jm1 jm1Var = jm1.X;
            if (objX0 == jm1Var) {
                return jm1Var;
            }
        } else {
            if (i2 != 1) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            x32.R(obj);
        }
        return dj9.a;
    }
}
