package defpackage;

import ai.onnxruntime.R;
import android.content.Context;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ln9 {
    public final bq a;
    public final e86 b;
    public final e86 c;
    public final e86 d;
    public final e86 e;
    public final e86 f;
    public final e86 g;
    public final c86 h;

    public ln9(bq bqVar) {
        bqVar.getClass();
        this.a = bqVar;
        this.b = n62.N("");
        this.c = n62.N(fn9.a);
        this.d = n62.N(ge2.X);
        Boolean bool = Boolean.FALSE;
        this.e = n62.N(bool);
        this.f = n62.N(bool);
        this.g = n62.N(null);
        this.h = new c86(0L);
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00c2 A[Catch: va8 -> 0x0035, CancellationException -> 0x00f8, TRY_LEAVE, TryCatch #0 {CancellationException -> 0x00f8, blocks: (B:12:0x0030, B:39:0x00a4, B:47:0x00b9, B:48:0x00be, B:49:0x00bf, B:50:0x00c2, B:34:0x008d), top: B:65:0x0028 }] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00f0 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(fk1 fk1Var) {
        hn9 hn9Var;
        String str;
        va8 e;
        List list;
        int iOrdinal;
        if (fk1Var instanceof hn9) {
            hn9Var = (hn9) fk1Var;
            int i = hn9Var.l0;
            if ((i & Integer.MIN_VALUE) != 0) {
                hn9Var.l0 = i - Integer.MIN_VALUE;
            } else {
                hn9Var = new hn9(this, fk1Var);
            }
        }
        Object obj = hn9Var.j0;
        int i2 = hn9Var.l0;
        sn9 sn9Var = sn9.k0;
        e86 e86Var = this.b;
        e86 e86Var2 = this.d;
        gn9 zm9Var = an9.a;
        dj9 dj9Var = dj9.a;
        try {
            if (i2 == 0) {
                x32.R(obj);
                Set set = tn9.a;
                String strB = tn9.b((String) e86Var.getValue());
                int length = strB.length();
                ge2 ge2Var = ge2.X;
                if (length == 0) {
                    i(fn9.a);
                    e86Var2.setValue(ge2Var);
                    return dj9Var;
                }
                sn9 sn9VarC = tn9.c(strB);
                if (sn9VarC != null) {
                    sn9 sn9Var2 = sn9VarC != sn9Var ? sn9VarC : null;
                    if (sn9Var2 != null) {
                        i(new bn9(sn9Var2));
                        e86Var2.setValue(ge2Var);
                        return dj9Var;
                    }
                }
                if (strB.equals(d())) {
                    i(cn9.a);
                    e86Var2.setValue(ge2Var);
                    return dj9Var;
                }
                i(ym9.a);
                try {
                    oa8 oa8Var = oa8.a;
                    bq bqVar = this.a;
                    hn9Var.h0 = strB;
                    hn9Var.i0 = ge2Var;
                    hn9Var.l0 = 1;
                    Object objB = oa8Var.b(bqVar, strB, hn9Var);
                    jm1 jm1Var = jm1.X;
                    if (objB == jm1Var) {
                        return jm1Var;
                    }
                    str = strB;
                    obj = objB;
                    ba8 ba8Var = (ba8) obj;
                    list = ba8Var.b;
                    iOrdinal = ba8Var.a.ordinal();
                    if (iOrdinal != 0) {
                    }
                } catch (va8 e2) {
                    str = strB;
                    e = e2;
                    list = ge2Var;
                    if (tn9.c(str) != sn9Var) {
                        p34 p34Var = ua8.a;
                        zm9Var = new zm9(ua8.b(e.X));
                    }
                    Set set2 = tn9.a;
                    if (!tt3.o0(str, tn9.b((String) e86Var.getValue()))) {
                    }
                }
            } else {
                if (i2 != 1) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                list = hn9Var.i0;
                str = hn9Var.h0;
                try {
                    x32.R(obj);
                    ba8 ba8Var2 = (ba8) obj;
                    list = ba8Var2.b;
                    iOrdinal = ba8Var2.a.ordinal();
                    if (iOrdinal != 0) {
                        zm9Var = xm9.a;
                    } else if (iOrdinal == 1) {
                        zm9Var = dn9.a;
                    } else if (iOrdinal != 2 && iOrdinal != 3) {
                        throw new id1();
                    }
                } catch (va8 e3) {
                    e = e3;
                    if (tn9.c(str) != sn9Var) {
                    }
                    Set set22 = tn9.a;
                    if (!tt3.o0(str, tn9.b((String) e86Var.getValue()))) {
                    }
                }
            }
            Set set222 = tn9.a;
            if (!tt3.o0(str, tn9.b((String) e86Var.getValue()))) {
                return dj9Var;
            }
            i(zm9Var);
            e86Var2.setValue(list);
            return dj9Var;
        } catch (CancellationException e4) {
            throw e4;
        }
    }

    public final boolean b() {
        return ((Boolean) this.e.getValue()).booleanValue();
    }

    public final boolean c() {
        if (!e() || b()) {
            return false;
        }
        Set set = tn9.a;
        if (tn9.c(tn9.b((String) this.b.getValue())) != null) {
            return false;
        }
        gn9 gn9VarF = f();
        return tt3.o0(gn9VarF, xm9.a) || tt3.o0(gn9VarF, cn9.a) || (gn9VarF instanceof zm9);
    }

    public final String d() {
        return (String) this.g.getValue();
    }

    public final boolean e() {
        return ((Boolean) this.f.getValue()).booleanValue();
    }

    public final gn9 f() {
        return (gn9) this.c.getValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00d2 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g(Context context, fk1 fk1Var) {
        in9 in9Var;
        q7 q7Var;
        String strD;
        String str;
        Iterator it;
        Object next;
        String str2;
        if (fk1Var instanceof in9) {
            in9Var = (in9) fk1Var;
            int i = in9Var.l0;
            if ((i & Integer.MIN_VALUE) != 0) {
                in9Var.l0 = i - Integer.MIN_VALUE;
            } else {
                in9Var = new in9(this, fk1Var);
            }
        }
        Object objC = in9Var.j0;
        int i2 = in9Var.l0;
        Object obj = null;
        jm1 jm1Var = jm1.X;
        if (i2 == 0) {
            x32.R(objC);
            b8 b8Var = b8.a;
            in9Var.h0 = context;
            in9Var.l0 = 1;
            objC = b8Var.c(context, in9Var);
            if (objC != jm1Var) {
            }
            return jm1Var;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            q7Var = in9Var.i0;
            x32.R(objC);
            hb8 hb8Var = (hb8) objC;
            this.g.setValue(hb8Var == null ? hb8Var.e : null);
            this.h.i(q7Var == null ? q7Var.n : 0L);
            strD = d();
            if (strD == null) {
                Set set = tn9.a;
                String str3 = q7Var != null ? q7Var.c : null;
                if (q7Var == null || (str = q7Var.b) == null) {
                    str = hb8Var != null ? hb8Var.b : null;
                    String strA = tn9.a(str3 == null ? rp8.w0(str3, '@') : null);
                    String strA2 = tn9.a(str);
                    it = r55.Z(strA, strA2).iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            next = it.next();
                            String str4 = (String) next;
                            if (str4.length() >= 3 && tn9.c(str4) == null) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    str2 = (String) next;
                    if (str2 != null) {
                        Iterator it2 = r55.Z(strA, strA2).iterator();
                        while (true) {
                            if (!it2.hasNext()) {
                                break;
                            }
                            Object next2 = it2.next();
                            if (((String) next2).length() >= 3) {
                                obj = next2;
                                break;
                            }
                        }
                        String str5 = (String) obj;
                        strD = str5 == null ? "" : str5;
                    } else {
                        strD = str2;
                    }
                } else {
                    if (rp8.e0(str)) {
                        str = null;
                    }
                    if (str == null) {
                    }
                    String strA3 = tn9.a(str3 == null ? rp8.w0(str3, '@') : null);
                    String strA22 = tn9.a(str);
                    it = r55.Z(strA3, strA22).iterator();
                    while (true) {
                        if (!it.hasNext()) {
                        }
                    }
                    str2 = (String) next;
                    if (str2 != null) {
                    }
                }
            }
            this.b.setValue(strD);
            this.f.setValue(Boolean.TRUE);
            return dj9.a;
        }
        context = in9Var.h0;
        x32.R(objC);
        q7 q7Var2 = (q7) objC;
        fb8 fb8Var = fb8.a;
        in9Var.h0 = null;
        in9Var.i0 = q7Var2;
        in9Var.l0 = 2;
        Object objB = fb8Var.b(context, in9Var);
        if (objB != jm1Var) {
            objC = objB;
            q7Var = q7Var2;
            hb8 hb8Var2 = (hb8) objC;
            this.g.setValue(hb8Var2 == null ? hb8Var2.e : null);
            this.h.i(q7Var == null ? q7Var.n : 0L);
            strD = d();
            if (strD == null) {
            }
            this.b.setValue(strD);
            this.f.setValue(Boolean.TRUE);
            return dj9.a;
        }
        return jm1Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object h(long j, fk1 fk1Var) throws Throwable {
        jn9 jn9Var;
        if (fk1Var instanceof jn9) {
            jn9Var = (jn9) fk1Var;
            int i = jn9Var.j0;
            if ((i & Integer.MIN_VALUE) != 0) {
                jn9Var.j0 = i - Integer.MIN_VALUE;
            } else {
                jn9Var = new jn9(this, fk1Var);
            }
        }
        Object obj = jn9Var.h0;
        int i2 = jn9Var.j0;
        if (i2 == 0) {
            x32.R(obj);
            this.h.i(j);
            b8 b8Var = b8.a;
            Context context = this.a.a;
            y5 y5Var = new y5(j, (byte) 24);
            jn9Var.j0 = 1;
            Object objG = b8Var.g(context, y5Var, jn9Var);
            jm1 jm1Var = jm1.X;
            if (objG == jm1Var) {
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

    public final void i(gn9 gn9Var) {
        this.c.setValue(gn9Var);
    }

    /* JADX WARN: Code restructure failed: missing block: B:101:0x01c8, code lost:
    
        if (r0 == r15) goto L102;
     */
    /* JADX WARN: Removed duplicated region for block: B:100:0x01b6 A[Catch: all -> 0x01d4, TRY_ENTER, TryCatch #2 {all -> 0x01d4, blocks: (B:15:0x0039, B:103:0x01cb, B:100:0x01b6), top: B:111:0x002d }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x01aa A[Catch: all -> 0x0051, TryCatch #0 {all -> 0x0051, blocks: (B:104:0x01d4, B:20:0x004c, B:95:0x019f, B:98:0x01ad, B:25:0x0056, B:67:0x0126, B:70:0x0133, B:72:0x013b, B:73:0x013e, B:75:0x014d, B:76:0x0150, B:81:0x0164, B:83:0x016a, B:85:0x0172, B:90:0x017e, B:91:0x0187, B:96:0x01a7, B:97:0x01aa, B:107:0x01da, B:32:0x006f, B:56:0x00fa, B:62:0x0114, B:59:0x010e, B:53:0x00ea), top: B:111:0x002d, inners: #4 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object j(fk1 fk1Var) {
        kn9 kn9Var;
        String strB;
        long jLongValue;
        String strD;
        va8 e;
        gn9 zm9Var;
        String str;
        ln9 ln9Var;
        long j;
        va8 va8Var;
        int iB;
        ln9 ln9Var2 = this;
        if (fk1Var instanceof kn9) {
            kn9Var = (kn9) fk1Var;
            int i = kn9Var.p0;
            if ((i & Integer.MIN_VALUE) != 0) {
                kn9Var.p0 = i - Integer.MIN_VALUE;
            } else {
                kn9Var = new kn9(ln9Var2, fk1Var);
            }
        }
        Object objB = kn9Var.n0;
        int i2 = kn9Var.p0;
        e86 e86Var = ln9Var2.e;
        bq bqVar = ln9Var2.a;
        jm1 jm1Var = jm1.X;
        try {
            try {
                try {
                } finally {
                    e86Var.setValue(Boolean.FALSE);
                }
            } catch (Throwable unused) {
            }
            if (i2 == 0) {
                x32.R(objB);
                Set set = tn9.a;
                e86 e86Var2 = ln9Var2.b;
                strB = tn9.b((String) e86Var2.getValue());
                jLongValue = 2592000000L;
                if (strB.equals(ln9Var2.d())) {
                    return Boolean.TRUE;
                }
                if (!ln9Var2.c()) {
                    return Boolean.FALSE;
                }
                if (!tn9.b((String) e86Var2.getValue()).equals(ln9Var2.d())) {
                    c86 c86Var = ln9Var2.h;
                    long jH = c86Var.h();
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    if (ln9Var2.d() != null && jH > jCurrentTimeMillis) {
                        ln9Var2.i(new en9(c86Var.h()));
                        return Boolean.FALSE;
                    }
                }
                e86Var.setValue(Boolean.TRUE);
                strD = ln9Var2.d();
                try {
                    oa8 oa8Var = oa8.a;
                    kn9Var.h0 = strB;
                    kn9Var.i0 = strD;
                    kn9Var.p0 = 1;
                    if (oa8Var.h(bqVar, strB, kn9Var) == jm1Var) {
                    }
                } catch (va8 e2) {
                    e = e2;
                }
                return jm1Var;
            }
            if (i2 == 1) {
                String str2 = kn9Var.i0;
                String str3 = kn9Var.h0;
                try {
                    x32.R(objB);
                    strD = str2;
                    strB = str3;
                    jLongValue = 2592000000L;
                } catch (va8 e3) {
                    e = e3;
                    strB = str3;
                }
            } else {
                if (i2 != 2) {
                    if (i2 != 3) {
                        if (i2 != 4) {
                            qi0.p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        ln9Var2 = kn9Var.l0;
                        x32.R(objB);
                        ln9Var2.d.setValue(((ba8) objB).b);
                        Boolean bool = Boolean.FALSE;
                        e86Var.setValue(bool);
                        return bool;
                    }
                    j = kn9Var.m0;
                    ln9Var = kn9Var.k0;
                    va8Var = kn9Var.j0;
                    str = kn9Var.h0;
                    x32.R(objB);
                    zm9Var = new en9(j);
                    e = va8Var;
                    ln9Var.i(zm9Var);
                    if (e.X == gb8.m0) {
                        oa8 oa8Var2 = oa8.a;
                        kn9Var.h0 = null;
                        kn9Var.i0 = null;
                        kn9Var.j0 = null;
                        kn9Var.k0 = null;
                        kn9Var.l0 = ln9Var2;
                        kn9Var.p0 = 4;
                        objB = oa8Var2.b(bqVar, str, kn9Var);
                    }
                    Boolean bool2 = Boolean.FALSE;
                    e86Var.setValue(bool2);
                    return bool2;
                }
                strB = kn9Var.h0;
                try {
                    x32.R(objB);
                    jLongValue = 2592000000L;
                    ln9Var2.i(cn9.a);
                    return Boolean.TRUE;
                } catch (va8 e4) {
                    e = e4;
                }
            }
            jLongValue = 2592000000L;
            int iOrdinal = e.X.ordinal();
            if (iOrdinal != 2) {
                switch (iOrdinal) {
                    case 8:
                        zm9Var = dn9.a;
                        str = strB;
                        ln9Var = ln9Var2;
                        ln9Var.i(zm9Var);
                        if (e.X == gb8.m0) {
                        }
                        break;
                    case 9:
                        zm9Var = an9.a;
                        str = strB;
                        ln9Var = ln9Var2;
                        ln9Var.i(zm9Var);
                        if (e.X == gb8.m0) {
                        }
                        break;
                    case DictionaryEntry.BASE_FORM /* 10 */:
                        long jCurrentTimeMillis2 = System.currentTimeMillis();
                        Long l = e.Z;
                        if (l != null) {
                            if (l.longValue() <= 0) {
                                l = null;
                            }
                            if (l != null) {
                                jLongValue = l.longValue() * 1000;
                            }
                        }
                        j = jCurrentTimeMillis2 + jLongValue;
                        kn9Var.h0 = strB;
                        kn9Var.i0 = null;
                        kn9Var.j0 = e;
                        kn9Var.k0 = ln9Var2;
                        kn9Var.m0 = j;
                        kn9Var.p0 = 3;
                        if (ln9Var2.h(j, kn9Var) == jm1Var) {
                            return jm1Var;
                        }
                        va8Var = e;
                        str = strB;
                        ln9Var = ln9Var2;
                        zm9Var = new en9(j);
                        e = va8Var;
                        ln9Var.i(zm9Var);
                        if (e.X == gb8.m0) {
                        }
                        break;
                    default:
                        oa8 oa8Var3 = oa8.a;
                        gb8 gb8Var = e.X;
                        gb8Var.getClass();
                        int iOrdinal2 = gb8Var.ordinal();
                        if (iOrdinal2 != 2) {
                            switch (iOrdinal2) {
                                case 8:
                                    iB = R.string.social_err_username_taken;
                                    break;
                                case 9:
                                    iB = R.string.social_err_username_reserved;
                                    break;
                                case DictionaryEntry.BASE_FORM /* 10 */:
                                    iB = R.string.social_err_username_too_soon;
                                    break;
                                default:
                                    iB = ua8.b(gb8Var);
                                    break;
                            }
                        } else {
                            iB = R.string.social_err_username_invalid;
                        }
                        zm9Var = new zm9(iB);
                        str = strB;
                        ln9Var = ln9Var2;
                        ln9Var.i(zm9Var);
                        if (e.X == gb8.m0) {
                        }
                        break;
                }
            }
            Boolean bool22 = Boolean.FALSE;
            e86Var.setValue(bool22);
            return bool22;
            ln9Var2.g.setValue(strB);
            long jCurrentTimeMillis3 = System.currentTimeMillis();
            strB.getClass();
            long j2 = tt3.o0(strD, strB) ? 0L : jCurrentTimeMillis3 + jLongValue;
            if (j2 > 0) {
                kn9Var.h0 = strB;
                kn9Var.i0 = null;
                kn9Var.m0 = j2;
                kn9Var.p0 = 2;
                if (ln9Var2.h(j2, kn9Var) == jm1Var) {
                    return jm1Var;
                }
            }
            ln9Var2.i(cn9.a);
            return Boolean.TRUE;
        } catch (CancellationException e5) {
            throw e5;
        }
    }
}
