package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class m6 implements js2 {
    public final /* synthetic */ byte X;
    public final Object Y;

    public /* synthetic */ m6(Object obj, byte b) {
        this.X = b;
        this.Y = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x01a5  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x01e1  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0022  */
    @Override // defpackage.js2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(ks2 ks2Var, ek1 ek1Var) throws Throwable {
        j6 j6Var;
        j41 j41Var;
        bh4 bh4Var;
        dh4 dh4Var;
        jg6 jg6Var;
        c1 c1Var;
        tm7 tm7Var;
        Throwable th;
        hj8 hj8Var;
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        ek1 ek1Var2 = null;
        Object obj = this.Y;
        jm1 jm1Var = jm1.X;
        switch (b) {
            case 0:
                if (ek1Var instanceof j6) {
                    j6Var = (j6) ek1Var;
                    int i = j6Var.i0;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        j6Var.i0 = i - Integer.MIN_VALUE;
                    } else {
                        j6Var = new j6(this, ek1Var);
                    }
                }
                Object obj2 = j6Var.h0;
                int i2 = j6Var.i0;
                if (i2 == 0) {
                    x32.R(obj2);
                    l6 l6Var = new l6(ks2Var, (byte) 0);
                    j6Var.i0 = 1;
                    return ((p41) obj).a(l6Var, j6Var) == jm1Var ? jm1Var : dj9Var;
                }
                if (i2 == 1) {
                    x32.R(obj2);
                    return dj9Var;
                }
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 1:
                if (ek1Var instanceof j41) {
                    j41Var = (j41) ek1Var;
                    int i3 = j41Var.i0;
                    if ((i3 & Integer.MIN_VALUE) != 0) {
                        j41Var.i0 = i3 - Integer.MIN_VALUE;
                    } else {
                        j41Var = new j41(this, ek1Var);
                    }
                }
                Object obj3 = j41Var.h0;
                int i4 = j41Var.i0;
                if (i4 == 0) {
                    x32.R(obj3);
                    l6 l6Var2 = new l6(ks2Var, (byte) 2);
                    j41Var.i0 = 1;
                    return ((p41) obj).a(l6Var2, j41Var) == jm1Var ? jm1Var : dj9Var;
                }
                if (i4 == 1) {
                    x32.R(obj3);
                    return dj9Var;
                }
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 2:
                Object objA = ((us2) obj).a(new l6(ks2Var, (byte) 7), ek1Var);
                return objA == jm1Var ? objA : dj9Var;
            case 3:
                m0 m0Var = new m0(obj, (Object) ks2Var, ek1Var2, (byte) 28);
                ls2 ls2Var = new ls2(ek1Var, ek1Var.z());
                Object objH = ur8.h(ls2Var, true, ls2Var, m0Var);
                return objH == jm1Var ? objH : dj9Var;
            case 4:
                Object objH2 = ks2Var.h(obj, ek1Var);
                return objH2 == jm1Var ? objH2 : dj9Var;
            case 5:
                if (ek1Var instanceof bh4) {
                    bh4Var = (bh4) ek1Var;
                    int i5 = bh4Var.i0;
                    if ((i5 & Integer.MIN_VALUE) != 0) {
                        bh4Var.i0 = i5 - Integer.MIN_VALUE;
                    } else {
                        bh4Var = new bh4(this, ek1Var);
                    }
                }
                Object obj4 = bh4Var.h0;
                int i6 = bh4Var.i0;
                if (i6 != 0) {
                    if (i6 == 1) {
                        x32.R(obj4);
                        return dj9Var;
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj4);
                l6 l6Var3 = new l6(ks2Var, (byte) 15);
                bh4Var.i0 = 1;
                ((sj8) obj).a(l6Var3, bh4Var);
                return jm1Var;
            case 6:
                if (ek1Var instanceof dh4) {
                    dh4Var = (dh4) ek1Var;
                    int i7 = dh4Var.i0;
                    if ((i7 & Integer.MIN_VALUE) != 0) {
                        dh4Var.i0 = i7 - Integer.MIN_VALUE;
                    } else {
                        dh4Var = new dh4(this, ek1Var);
                    }
                }
                Object obj5 = dh4Var.h0;
                int i8 = dh4Var.i0;
                if (i8 == 0) {
                    x32.R(obj5);
                    l6 l6Var4 = new l6(ks2Var, (byte) 16);
                    dh4Var.i0 = 1;
                    return ((m6) obj).a(l6Var4, dh4Var) == jm1Var ? jm1Var : dj9Var;
                }
                if (i8 == 1) {
                    x32.R(obj5);
                    return dj9Var;
                }
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 7:
                if (ek1Var instanceof jg6) {
                    jg6Var = (jg6) ek1Var;
                    int i9 = jg6Var.i0;
                    if ((i9 & Integer.MIN_VALUE) != 0) {
                        jg6Var.i0 = i9 - Integer.MIN_VALUE;
                    } else {
                        jg6Var = new jg6(this, ek1Var);
                    }
                }
                Object obj6 = jg6Var.h0;
                int i10 = jg6Var.i0;
                if (i10 != 0) {
                    if (i10 == 1) {
                        x32.R(obj6);
                        return dj9Var;
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj6);
                js2[] js2VarArr = (js2[]) obj;
                lr lrVar = new lr(js2VarArr, (byte) 4);
                kg6 kg6Var = new kg6(3, null);
                jg6Var.i0 = 1;
                return y76.s(jg6Var, ks2Var, lrVar, kg6Var, js2VarArr) == jm1Var ? jm1Var : dj9Var;
            case 8:
                if (ek1Var instanceof c1) {
                    c1Var = (c1) ek1Var;
                    int i11 = c1Var.k0;
                    if ((i11 & Integer.MIN_VALUE) != 0) {
                        c1Var.k0 = i11 - Integer.MIN_VALUE;
                    } else {
                        c1Var = new c1(this, ek1Var);
                    }
                }
                Object obj7 = c1Var.i0;
                int i12 = c1Var.k0;
                if (i12 != 0) {
                    if (i12 != 1) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    tm7Var = c1Var.h0;
                    try {
                        x32.R(obj7);
                        tm7Var.r();
                        return dj9Var;
                    } catch (Throwable th2) {
                        th = th2;
                        tm7Var.r();
                        throw th;
                    }
                }
                x32.R(obj7);
                zl1 zl1Var = c1Var.Y;
                zl1Var.getClass();
                tm7 tm7Var2 = new tm7(ks2Var, zl1Var);
                try {
                    c1Var.h0 = tm7Var2;
                    c1Var.k0 = 1;
                    Object objL = ((v13) obj).l(tm7Var2, c1Var);
                    if (objL != jm1Var) {
                        objL = dj9Var;
                    }
                    if (objL == jm1Var) {
                        return jm1Var;
                    }
                    tm7Var = tm7Var2;
                    tm7Var.r();
                    return dj9Var;
                } catch (Throwable th3) {
                    tm7Var = tm7Var2;
                    th = th3;
                    tm7Var.r();
                    throw th;
                }
            default:
                if (ek1Var instanceof hj8) {
                    hj8Var = (hj8) ek1Var;
                    int i13 = hj8Var.i0;
                    if ((i13 & Integer.MIN_VALUE) != 0) {
                        hj8Var.i0 = i13 - Integer.MIN_VALUE;
                    } else {
                        hj8Var = new hj8(this, ek1Var);
                    }
                }
                Object obj8 = hj8Var.h0;
                int i14 = hj8Var.i0;
                if (i14 != 0) {
                    if (i14 == 1) {
                        throw wl1.d(obj8);
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj8);
                dk0 dk0Var = new dk0(new vc7(), ks2Var, (byte) 17);
                hj8Var.i0 = 1;
                ((zq8) obj).a(dk0Var, hj8Var);
                return jm1Var;
        }
    }
}
