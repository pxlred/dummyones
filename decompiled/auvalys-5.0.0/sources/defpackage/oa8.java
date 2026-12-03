package defpackage;

import android.content.Context;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class oa8 {
    public static final oa8 a = new oa8();
    public static final p34 b = o32.e(new fs7((byte) 27));
    public static final sj8 c;
    public static final sj8 d;

    static {
        sj8 sj8VarK = k75.k(null);
        c = sj8VarK;
        d = sj8VarK;
    }

    public static String c(String str) {
        String string = str != null ? rp8.D0(str).toString() : null;
        if (string == null) {
            string = "";
        }
        if (string.length() != 0) {
            int iCharCount = 0;
            if (string.codePointCount(0, string.length()) <= 30) {
                boolean z = false;
                while (true) {
                    if (iCharCount < string.length()) {
                        int iCodePointAt = string.codePointAt(iCharCount);
                        int type = Character.getType(iCodePointAt);
                        if (type == 15 || iCodePointAt == 1564 || iCodePointAt == 8206 || iCodePointAt == 8207 || ((8234 <= iCodePointAt && iCodePointAt < 8239) || (8294 <= iCodePointAt && iCodePointAt < 8298))) {
                            break;
                        }
                        if (type != 16 && !Character.isWhitespace(iCodePointAt) && !Character.isSpaceChar(iCodePointAt)) {
                            z = true;
                        }
                        iCharCount += Character.charCount(iCodePointAt);
                    } else if (z) {
                        return string;
                    }
                }
            }
        }
        return null;
    }

    public static void d(boolean z) {
        Boolean boolValueOf = Boolean.valueOf(z);
        sj8 sj8Var = c;
        sj8Var.getClass();
        sj8Var.n(null, boolValueOf);
    }

    public static ia8 e(String str) {
        Object tg7Var;
        if (str == null) {
            return null;
        }
        try {
            tg7Var = (ia8) b.b(ia8.Companion.serializer(), str);
        } catch (Throwable th) {
            tg7Var = new tg7(th);
        }
        if (tg7Var instanceof tg7) {
            tg7Var = null;
        }
        ia8 ia8Var = (ia8) tg7Var;
        if (ia8Var == null || rp8.e0(ia8Var.a)) {
            return null;
        }
        return ia8Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(bq bqVar, ia8 ia8Var, boolean z, fk1 fk1Var) {
        ja8 ja8Var;
        boolean z2;
        ia8 ia8Var2;
        String str;
        hb8 hb8Var;
        fb8 fb8Var;
        Context context;
        bq bqVar2 = bqVar;
        if (fk1Var instanceof ja8) {
            ja8Var = (ja8) fk1Var;
            int i = ja8Var.n0;
            if ((i & Integer.MIN_VALUE) != 0) {
                ja8Var.n0 = i - Integer.MIN_VALUE;
            } else {
                ja8Var = new ja8(this, fk1Var);
            }
        }
        Object objB = ja8Var.l0;
        int i2 = ja8Var.n0;
        jm1 jm1Var = jm1.X;
        if (i2 == 0) {
            x32.R(objB);
            fb8 fb8Var2 = fb8.a;
            Context context2 = bqVar2.a;
            ja8Var.h0 = bqVar2;
            ja8Var.i0 = ia8Var;
            z2 = z;
            ja8Var.k0 = z2;
            ja8Var.n0 = 1;
            objB = fb8Var2.b(context2, ja8Var);
            if (objB != jm1Var) {
                ia8Var2 = ia8Var;
            }
            return jm1Var;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hb8 hb8Var2 = ja8Var.j0;
            x32.R(objB);
            return hb8Var2;
        }
        boolean z3 = ja8Var.k0;
        ia8Var2 = ja8Var.i0;
        bq bqVar3 = ja8Var.h0;
        x32.R(objB);
        z2 = z3;
        bqVar2 = bqVar3;
        hb8 hb8Var3 = (hb8) objB;
        if (hb8Var3 == null) {
            return null;
        }
        String str2 = hb8Var3.g;
        String str3 = hb8Var3.f;
        String str4 = hb8Var3.b;
        if (!tt3.o0(ia8Var2.a, hb8Var3.a)) {
            return hb8Var3;
        }
        String str5 = ia8Var2.b;
        String str6 = rp8.e0(str5) ? str4 : str5;
        String str7 = ia8Var2.c;
        String str8 = (str7 == null || rp8.e0(str7)) ? null : str7;
        String str9 = ia8Var2.d;
        if (str9 == null) {
            str = str3;
            String strC = !z2 ? rw.C(ia8Var2.f) : str2;
            str6.getClass();
            str.getClass();
            hb8Var = new hb8(hb8Var3.a, str6, hb8Var3.c, hb8Var3.d, str8, str, strC);
            String str10 = str8;
            String str11 = str;
            String str12 = strC;
            if (tt3.o0(str6, str4) || !tt3.o0(str10, hb8Var3.e) || !tt3.o0(str11, str3) || !tt3.o0(str12, str2)) {
                fb8Var = fb8.a;
                context = bqVar2.a;
                ja8Var.h0 = null;
                ja8Var.i0 = null;
                ja8Var.j0 = hb8Var;
                ja8Var.k0 = z2;
                ja8Var.n0 = 2;
                if (fb8Var.c(context, hb8Var, ja8Var) != jm1Var) {
                }
            }
            return hb8Var;
        }
        if (rp8.e0(str9)) {
            str9 = null;
        }
        if (str9 != null) {
            str = str9;
        }
        if (!z2) {
        }
        str6.getClass();
        str.getClass();
        hb8Var = new hb8(hb8Var3.a, str6, hb8Var3.c, hb8Var3.d, str8, str, strC);
        String str102 = str8;
        String str112 = str;
        String str122 = strC;
        if (tt3.o0(str6, str4)) {
        }
        fb8Var = fb8.a;
        context = bqVar2.a;
        ja8Var.h0 = null;
        ja8Var.i0 = null;
        ja8Var.j0 = hb8Var;
        ja8Var.k0 = z2;
        ja8Var.n0 = 2;
        if (fb8Var.c(context, hb8Var, ja8Var) != jm1Var) {
            return hb8Var;
        }
        return jm1Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(bq bqVar, String str, fk1 fk1Var) throws va8 {
        ka8 ka8Var;
        Object tg7Var;
        if (fk1Var instanceof ka8) {
            ka8Var = (ka8) fk1Var;
            int i = ka8Var.k0;
            if ((i & Integer.MIN_VALUE) != 0) {
                ka8Var.k0 = i - Integer.MIN_VALUE;
            } else {
                ka8Var = new ka8(this, fk1Var);
            }
        }
        ka8 ka8Var2 = ka8Var;
        Object objA = ka8Var2.i0;
        int i2 = ka8Var2.k0;
        ca8 ca8Var = ca8.h0;
        List listM1 = ge2.X;
        ba8 ba8Var = null;
        if (i2 == 0) {
            x32.R(objA);
            sn9 sn9VarC = tn9.c(str);
            if (sn9VarC != null && sn9VarC != sn9.k0) {
                return new ba8(ca8Var, listM1);
            }
            ta8 ta8Var = ta8.a;
            String strConcat = "/v1/usernames/".concat(str);
            ka8Var2.h0 = str;
            ka8Var2.k0 = 1;
            objA = ta8.a(bqVar, "GET", strConcat, null, null, ka8Var2, 56);
            jm1 jm1Var = jm1.X;
            if (objA == jm1Var) {
                return jm1Var;
            }
        } else {
            if (i2 != 1) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            str = ka8Var2.h0;
            x32.R(objA);
        }
        pa8 pa8Var = (pa8) objA;
        String str2 = pa8Var.b;
        str.getClass();
        try {
            tg7Var = (aa8) b.b(aa8.Companion.serializer(), str2);
        } catch (Throwable th) {
            tg7Var = new tg7(th);
        }
        if (tg7Var instanceof tg7) {
            tg7Var = null;
        }
        aa8 aa8Var = (aa8) tg7Var;
        if (aa8Var != null) {
            String str3 = aa8Var.c;
            boolean z = aa8Var.b;
            ca8 ca8Var2 = ca8.X;
            if (z) {
                ca8Var = ca8Var2;
            } else if (tt3.o0(str3, "taken")) {
                ca8Var = ca8.Y;
            } else if (tt3.o0(str3, "reserved")) {
                ca8Var = ca8.Z;
            }
            if (ca8Var != ca8Var2) {
                List list = aa8Var.d;
                if (list != null) {
                    listM1 = list;
                }
                ArrayList arrayList = new ArrayList(j81.r0(listM1, 10));
                Iterator it = listM1.iterator();
                while (it.hasNext()) {
                    arrayList.add(tn9.b((String) it.next()));
                }
                ArrayList arrayList2 = new ArrayList();
                int size = arrayList.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj = arrayList.get(i3);
                    i3++;
                    String str4 = (String) obj;
                    if (!tt3.o0(str4, str) && tn9.c(str4) == null) {
                        arrayList2.add(obj);
                    }
                }
                listM1 = i81.m1(i81.s1(i81.w1(arrayList2)), 3);
            }
            ba8Var = new ba8(ca8Var, listM1);
        }
        if (ba8Var != null) {
            return ba8Var;
        }
        throw new va8(gb8.s0, pa8Var.a, 12);
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00e1 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(bq bqVar, fk1 fk1Var) {
        la8 la8Var;
        bq bqVar2;
        ia8 ia8VarE;
        Object tg7Var;
        String str;
        bq bqVar3;
        boolean z;
        hb8 hb8Var;
        if (fk1Var instanceof la8) {
            la8Var = (la8) fk1Var;
            int i = la8Var.n0;
            if ((i & Integer.MIN_VALUE) != 0) {
                la8Var.n0 = i - Integer.MIN_VALUE;
            } else {
                la8Var = new la8(this, fk1Var);
            }
        }
        la8 la8Var2 = la8Var;
        Object objA = la8Var2.l0;
        int i2 = la8Var2.n0;
        Object obj = jm1.X;
        if (i2 == 0) {
            x32.R(objA);
            ta8 ta8Var = ta8.a;
            la8Var2.h0 = bqVar;
            la8Var2.n0 = 1;
            objA = ta8.a(bqVar, "GET", "/v1/users/me", null, null, la8Var2, 56);
            if (objA != obj) {
                bqVar2 = bqVar;
            }
        }
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 == 3) {
                    x32.R(objA);
                    return objA;
                }
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            z = la8Var2.k0;
            str = la8Var2.j0;
            ia8VarE = la8Var2.i0;
            bqVar3 = la8Var2.h0;
            x32.R(objA);
            hb8Var = (hb8) objA;
            if (tt3.o0(str, hb8Var == null ? hb8Var.a : null)) {
                d(z);
            }
            la8Var2.h0 = null;
            la8Var2.i0 = null;
            la8Var2.j0 = null;
            la8Var2.k0 = z;
            la8Var2.n0 = 3;
            Object objA2 = a(bqVar3, ia8VarE, z, la8Var2);
            return objA2 != obj ? obj : objA2;
        }
        bqVar2 = la8Var2.h0;
        x32.R(objA);
        pa8 pa8Var = (pa8) objA;
        ia8VarE = e(pa8Var.b);
        if (ia8VarE == null) {
            return null;
        }
        String str2 = pa8Var.b;
        if (str2.length() < 64000) {
            try {
                Object objD = b.d(str2);
                tg7Var = objD instanceof x34 ? (x34) objD : null;
            } catch (Throwable th) {
                tg7Var = new tg7(th);
            }
            if (tg7Var instanceof tg7) {
                tg7Var = null;
            }
            x34 x34Var = (x34) tg7Var;
            boolean z2 = x34Var != null && x34Var.containsKey("avatar");
            str = ia8VarE.a;
            fb8 fb8Var = fb8.a;
            Context context = bqVar2.a;
            la8Var2.h0 = bqVar2;
            la8Var2.i0 = ia8VarE;
            la8Var2.j0 = str;
            la8Var2.k0 = z2;
            la8Var2.n0 = 2;
            objA = fb8Var.b(context, la8Var2);
            if (objA != obj) {
                bqVar3 = bqVar2;
                z = z2;
                hb8Var = (hb8) objA;
                if (tt3.o0(str, hb8Var == null ? hb8Var.a : null)) {
                }
                la8Var2.h0 = null;
                la8Var2.i0 = null;
                la8Var2.j0 = null;
                la8Var2.k0 = z;
                la8Var2.n0 = 3;
                Object objA22 = a(bqVar3, ia8VarE, z, la8Var2);
                if (objA22 != obj) {
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x010e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g(bq bqVar, String str, fk1 fk1Var) throws va8 {
        ma8 ma8Var;
        String str2;
        bq bqVar2;
        hb8 hb8Var;
        Object tg7Var;
        fa8 fa8Var;
        String str3;
        hb8 hb8VarB;
        fb8 fb8Var;
        Context context;
        String str4;
        bq bqVar3 = bqVar;
        if (fk1Var instanceof ma8) {
            ma8Var = (ma8) fk1Var;
            int i = ma8Var.n0;
            if ((i & Integer.MIN_VALUE) != 0) {
                ma8Var.n0 = i - Integer.MIN_VALUE;
            } else {
                ma8Var = new ma8(this, fk1Var);
            }
        }
        ma8 ma8Var2 = ma8Var;
        Object obj = ma8Var2.l0;
        int i2 = ma8Var2.n0;
        jm1 jm1Var = jm1.X;
        if (i2 == 0) {
            x32.R(obj);
            String strC = c(str);
            if (strC == null) {
                throw new va8(gb8.Z, 0, 14);
            }
            fb8 fb8Var2 = fb8.a;
            Context context2 = bqVar3.a;
            ma8Var2.h0 = bqVar3;
            ma8Var2.i0 = strC;
            ma8Var2.n0 = 1;
            Object objB = fb8Var2.b(context2, ma8Var2);
            if (objB != jm1Var) {
                str2 = strC;
                obj = objB;
            }
            return jm1Var;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hb8 hb8Var2 = ma8Var2.k0;
                x32.R(obj);
                return hb8Var2;
            }
            hb8 hb8Var3 = ma8Var2.j0;
            str2 = ma8Var2.i0;
            bqVar2 = ma8Var2.h0;
            x32.R(obj);
            hb8Var = hb8Var3;
            try {
                tg7Var = (fa8) b.b(fa8.Companion.serializer(), ((pa8) obj).b);
            } catch (Throwable th) {
                tg7Var = new tg7(th);
            }
            if (tg7Var instanceof tg7) {
                tg7Var = null;
            }
            fa8Var = (fa8) tg7Var;
            if (fa8Var != null || (str4 = fa8Var.b) == null) {
                str3 = str2;
                hb8VarB = hb8.b(hb8Var, str3, null, null, null, 14);
                fb8Var = fb8.a;
                context = bqVar2.a;
                ma8Var2.h0 = null;
                ma8Var2.i0 = null;
                ma8Var2.j0 = null;
                ma8Var2.k0 = hb8VarB;
                ma8Var2.n0 = 3;
                if (fb8Var.c(context, hb8VarB, ma8Var2) != jm1Var) {
                    return hb8VarB;
                }
            } else {
                if (rp8.e0(str4)) {
                    str4 = null;
                }
                if (str4 != null) {
                    str3 = str4;
                }
                hb8VarB = hb8.b(hb8Var, str3, null, null, null, 14);
                fb8Var = fb8.a;
                context = bqVar2.a;
                ma8Var2.h0 = null;
                ma8Var2.i0 = null;
                ma8Var2.j0 = null;
                ma8Var2.k0 = hb8VarB;
                ma8Var2.n0 = 3;
                if (fb8Var.c(context, hb8VarB, ma8Var2) != jm1Var) {
                }
            }
            return jm1Var;
        }
        String str5 = ma8Var2.i0;
        bq bqVar4 = ma8Var2.h0;
        x32.R(obj);
        str2 = str5;
        bqVar3 = bqVar4;
        hb8 hb8Var4 = (hb8) obj;
        if (hb8Var4 == null) {
            throw new va8(gb8.h0, 0, 14);
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        c44 c44VarB = i34.b(str2);
        c44VarB.getClass();
        String string = new x34(linkedHashMap).toString();
        ta8 ta8Var = ta8.a;
        ma8Var2.h0 = bqVar3;
        ma8Var2.i0 = str2;
        ma8Var2.j0 = hb8Var4;
        ma8Var2.n0 = 2;
        bqVar2 = bqVar3;
        Object objA = ta8.a(bqVar2, "PATCH", "/v1/users/me", string, null, ma8Var2, 48);
        if (objA != jm1Var) {
            hb8Var = hb8Var4;
            obj = objA;
            tg7Var = (fa8) b.b(fa8.Companion.serializer(), ((pa8) obj).b);
            if (tg7Var instanceof tg7) {
            }
            fa8Var = (fa8) tg7Var;
            if (fa8Var != null) {
                str3 = str2;
                hb8VarB = hb8.b(hb8Var, str3, null, null, null, 14);
                fb8Var = fb8.a;
                context = bqVar2.a;
                ma8Var2.h0 = null;
                ma8Var2.i0 = null;
                ma8Var2.j0 = null;
                ma8Var2.k0 = hb8VarB;
                ma8Var2.n0 = 3;
                if (fb8Var.c(context, hb8VarB, ma8Var2) != jm1Var) {
                }
            }
        }
        return jm1Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0100 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object h(bq bqVar, String str, fk1 fk1Var) throws va8 {
        na8 na8Var;
        String str2;
        hb8 hb8Var;
        bq bqVar2;
        ia8 ia8VarE;
        String str3;
        String str4;
        hb8 hb8VarB;
        fb8 fb8Var;
        Context context;
        String str5;
        if (fk1Var instanceof na8) {
            na8Var = (na8) fk1Var;
            int i = na8Var.n0;
            if ((i & Integer.MIN_VALUE) != 0) {
                na8Var.n0 = i - Integer.MIN_VALUE;
            } else {
                na8Var = new na8(this, fk1Var);
            }
        }
        na8 na8Var2 = na8Var;
        Object obj = na8Var2.l0;
        int i2 = na8Var2.n0;
        jm1 jm1Var = jm1.X;
        if (i2 == 0) {
            x32.R(obj);
            String strB = tn9.b(str);
            if (tn9.c(strB) != null) {
                throw new va8(gb8.Z, 0, 14);
            }
            fb8 fb8Var2 = fb8.a;
            Context context2 = bqVar.a;
            na8Var2.h0 = bqVar;
            na8Var2.i0 = strB;
            na8Var2.n0 = 1;
            Object objB = fb8Var2.b(context2, na8Var2);
            if (objB != jm1Var) {
                str2 = strB;
                obj = objB;
            }
            return jm1Var;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hb8 hb8Var2 = na8Var2.k0;
                x32.R(obj);
                return hb8Var2;
            }
            hb8 hb8Var3 = na8Var2.j0;
            str2 = na8Var2.i0;
            bqVar2 = na8Var2.h0;
            x32.R(obj);
            hb8Var = hb8Var3;
            ia8VarE = e(((pa8) obj).b);
            if (ia8VarE != null || (str5 = ia8VarE.c) == null) {
                str3 = str2;
                if (ia8VarE == null || (str4 = ia8VarE.d) == null) {
                    str4 = hb8Var.f;
                    hb8VarB = hb8.b(hb8Var, null, str3, str4, null, 9);
                    fb8Var = fb8.a;
                    context = bqVar2.a;
                    na8Var2.h0 = null;
                    na8Var2.i0 = null;
                    na8Var2.j0 = null;
                    na8Var2.k0 = hb8VarB;
                    na8Var2.n0 = 3;
                    if (fb8Var.c(context, hb8VarB, na8Var2) != jm1Var) {
                        return hb8VarB;
                    }
                } else {
                    if (rp8.e0(str4)) {
                        str4 = null;
                    }
                    if (str4 == null) {
                    }
                    hb8VarB = hb8.b(hb8Var, null, str3, str4, null, 9);
                    fb8Var = fb8.a;
                    context = bqVar2.a;
                    na8Var2.h0 = null;
                    na8Var2.i0 = null;
                    na8Var2.j0 = null;
                    na8Var2.k0 = hb8VarB;
                    na8Var2.n0 = 3;
                    if (fb8Var.c(context, hb8VarB, na8Var2) != jm1Var) {
                    }
                }
            } else {
                if (rp8.e0(str5)) {
                    str5 = null;
                }
                if (str5 != null) {
                    str3 = str5;
                }
                if (ia8VarE == null) {
                    str4 = hb8Var.f;
                    hb8VarB = hb8.b(hb8Var, null, str3, str4, null, 9);
                    fb8Var = fb8.a;
                    context = bqVar2.a;
                    na8Var2.h0 = null;
                    na8Var2.i0 = null;
                    na8Var2.j0 = null;
                    na8Var2.k0 = hb8VarB;
                    na8Var2.n0 = 3;
                    if (fb8Var.c(context, hb8VarB, na8Var2) != jm1Var) {
                    }
                }
            }
            return jm1Var;
        }
        String str6 = na8Var2.i0;
        bq bqVar3 = na8Var2.h0;
        x32.R(obj);
        str2 = str6;
        bqVar = bqVar3;
        hb8 hb8Var4 = (hb8) obj;
        if (hb8Var4 == null) {
            throw new va8(gb8.h0, 0, 14);
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        c44 c44VarB = i34.b(str2);
        c44VarB.getClass();
        String string = new x34(linkedHashMap).toString();
        ta8 ta8Var = ta8.a;
        na8Var2.h0 = bqVar;
        na8Var2.i0 = str2;
        na8Var2.j0 = hb8Var4;
        na8Var2.n0 = 2;
        bq bqVar4 = bqVar;
        Object objA = ta8.a(bqVar4, "PUT", "/v1/users/me/username", string, null, na8Var2, 48);
        if (objA != jm1Var) {
            hb8Var = hb8Var4;
            obj = objA;
            bqVar2 = bqVar4;
            ia8VarE = e(((pa8) obj).b);
            if (ia8VarE != null) {
                str3 = str2;
                if (ia8VarE == null) {
                }
            }
        }
        return jm1Var;
    }
}
