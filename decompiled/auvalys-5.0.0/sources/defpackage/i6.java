package defpackage;

import ai.onnxruntime.R;
import android.content.Context;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class i6 extends vt8 implements v13 {
    public final /* synthetic */ byte i0;
    public boolean j0;
    public final /* synthetic */ bq k0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ i6(bq bqVar, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.i0 = b;
        this.k0 = bqVar;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) throws Throwable {
        byte b = this.i0;
        jm1 jm1Var = jm1.X;
        dj9 dj9Var = dj9.a;
        im1 im1Var = (im1) obj;
        ek1 ek1Var = (ek1) obj2;
        switch (b) {
            case 9:
                ((i6) o(ek1Var, im1Var)).q(dj9Var);
                break;
            case 13:
                ((i6) o(ek1Var, im1Var)).q(dj9Var);
                break;
            case 21:
                ((i6) o(ek1Var, im1Var)).q(dj9Var);
                break;
        }
        return ((i6) o(ek1Var, im1Var)).q(dj9Var);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        byte b = this.i0;
        bq bqVar = this.k0;
        switch (b) {
            case 0:
                return new i6(bqVar, ek1Var, (byte) 0);
            case 1:
                return new i6(bqVar, ek1Var, (byte) 1);
            case 2:
                return new i6(bqVar, ek1Var, (byte) 2);
            case 3:
                return new i6(bqVar, ek1Var, (byte) 3);
            case 4:
                return new i6(bqVar, ek1Var, (byte) 4);
            case 5:
                return new i6(bqVar, ek1Var, (byte) 5);
            case 6:
                return new i6(bqVar, ek1Var, (byte) 6);
            case 7:
                return new i6(bqVar, ek1Var, (byte) 7);
            case 8:
                return new i6(bqVar, ek1Var, (byte) 8);
            case 9:
                return new i6(bqVar, ek1Var, (byte) 9);
            case DictionaryEntry.BASE_FORM /* 10 */:
                return new i6(bqVar, ek1Var, (byte) 10);
            case DictionaryEntry.READING /* 11 */:
                return new i6(bqVar, ek1Var, (byte) 11);
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                return new i6(bqVar, ek1Var, (byte) 12);
            case 13:
                return new i6(bqVar, ek1Var, (byte) 13);
            case 14:
                return new i6(bqVar, ek1Var, (byte) 14);
            case 15:
                return new i6(bqVar, ek1Var, (byte) 15);
            case 16:
                return new i6(bqVar, ek1Var, (byte) 16);
            case 17:
                return new i6(bqVar, ek1Var, (byte) 17);
            case 18:
                return new i6(bqVar, ek1Var, (byte) 18);
            case 19:
                return new i6(bqVar, ek1Var, (byte) 19);
            case 20:
                return new i6(bqVar, ek1Var, (byte) 20);
            case 21:
                return new i6(bqVar, ek1Var, (byte) 21);
            case 22:
                return new i6(bqVar, ek1Var, (byte) 22);
            case 23:
                return new i6(bqVar, ek1Var, (byte) 23);
            case 24:
                return new i6(bqVar, ek1Var, (byte) 24);
            case 25:
                return new i6(bqVar, ek1Var, (byte) 25);
            case 26:
                return new i6(bqVar, ek1Var, (byte) 26);
            case 27:
                return new i6(bqVar, ek1Var, (byte) 27);
            case 28:
                return new i6(bqVar, ek1Var, (byte) 28);
            default:
                return new i6(bqVar, ek1Var, (byte) 29);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.t90
    public final Object q(Object obj) throws Throwable {
        int iP;
        byte b = this.i0;
        byte b2 = 7;
        byte b3 = 8;
        byte b4 = 10;
        byte b5 = 3;
        boolean z = false;
        Object[] objArr = 0;
        dj9 dj9Var = dj9.a;
        bq bqVar = this.k0;
        jm1 jm1Var = jm1.X;
        byte b6 = 1;
        ek1 ek1Var = null;
        switch (b) {
            case 0:
                boolean z2 = this.j0;
                if (z2) {
                    if (z2) {
                        x32.R(obj);
                        return dj9Var;
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj);
                js2 js2VarQ0 = bqVar.e.q0(l7.b);
                h6 h6Var = new h6(bqVar, (byte) (objArr == true ? 1 : 0));
                this.j0 = true;
                return js2VarQ0.a(h6Var, this) == jm1Var ? jm1Var : dj9Var;
            case 1:
                boolean z3 = this.j0;
                if (!z3) {
                    x32.R(obj);
                    fb3 fb3Var = fb3.a;
                    this.j0 = true;
                    obj = fb3Var.c(bqVar, true, this);
                    if (obj == jm1Var) {
                        return jm1Var;
                    }
                } else {
                    if (!z3) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                }
                Integer num = (Integer) obj;
                if (num == null || num.intValue() <= 0) {
                    return dj9Var;
                }
                Context context = bqVar.a;
                String quantityString = context.getResources().getQuantityString(R.plurals.account_merged, num.intValue(), num);
                quantityString.getClass();
                x32.Q(context, quantityString);
                return dj9Var;
            case 2:
                boolean z4 = this.j0;
                if (!z4) {
                    x32.R(obj);
                    this.j0 = true;
                    return dt1.c0(bqVar, true, this) == jm1Var ? jm1Var : dj9Var;
                }
                if (z4) {
                    x32.R(obj);
                    return dj9Var;
                }
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 3:
                boolean z5 = this.j0;
                if (!z5) {
                    x32.R(obj);
                    this.j0 = true;
                    return dt1.c0(bqVar, false, this) == jm1Var ? jm1Var : dj9Var;
                }
                if (z5) {
                    x32.R(obj);
                    return dj9Var;
                }
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 4:
                boolean z6 = this.j0;
                if (z6) {
                    if (z6) {
                        x32.R(obj);
                        return dj9Var;
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj);
                b8 b8Var = b8.a;
                Context context2 = bqVar.a;
                this.j0 = true;
                px1 px1Var = w32.a;
                return rr5.x0(mw1.Z, new v7(context2, ek1Var, b6), this) == jm1Var ? jm1Var : dj9Var;
            case 5:
                boolean z7 = this.j0;
                if (z7) {
                    if (z7) {
                        x32.R(obj);
                        return obj;
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj);
                p41 p41Var = new p41((y67) bqVar.e.Z, (byte) 2);
                this.j0 = true;
                Object objU = y12.U(p41Var, this);
                return objU == jm1Var ? jm1Var : objU;
            case 6:
                boolean z8 = this.j0;
                if (z8) {
                    if (z8) {
                        x32.R(obj);
                        return obj;
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj);
                q41 q41Var = q41.a;
                this.j0 = true;
                Object objB = q41Var.b(bqVar, this);
                return objB == jm1Var ? jm1Var : objB;
            case 7:
                boolean z9 = this.j0;
                if (z9) {
                    if (z9) {
                        x32.R(obj);
                        return dj9Var;
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj);
                if (q41.d.e()) {
                    return dj9Var;
                }
                q41 q41Var2 = q41.a;
                this.j0 = true;
                return q41Var2.a(bqVar, false, this) == jm1Var ? jm1Var : dj9Var;
            case 8:
                boolean z10 = this.j0;
                if (z10) {
                    if (z10) {
                        x32.R(obj);
                        return dj9Var;
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj);
                bw0 bw0VarA = dt2.a(l80.F(new p41(b8.d, (byte) 0)), new m41(bqVar, null));
                h6 h6Var2 = new h6(bqVar, b5);
                this.j0 = true;
                return bw0VarA.a(h6Var2, this) == jm1Var ? jm1Var : dj9Var;
            case 9:
                boolean z11 = this.j0;
                if (z11) {
                    if (z11) {
                        throw wl1.d(obj);
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj);
                sj8 sj8Var = xh1.b;
                h6 h6Var3 = new h6(bqVar, (byte) 4);
                this.j0 = true;
                sj8Var.a(h6Var3, this);
                return jm1Var;
            case DictionaryEntry.BASE_FORM /* 10 */:
                boolean z12 = this.j0;
                try {
                    if (!z12) {
                        x32.R(obj);
                        x51 x51Var = x51.a;
                        this.j0 = true;
                        if (x51Var.d(bqVar, false, this) == jm1Var) {
                            return jm1Var;
                        }
                    } else {
                        if (!z12) {
                            qi0.p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        x32.R(obj);
                    }
                    return dj9Var;
                } finally {
                    x51 x51Var2 = x51.a;
                    x51.h(false);
                }
            case DictionaryEntry.READING /* 11 */:
                boolean z13 = this.j0;
                if (!z13) {
                    x32.R(obj);
                    x51 x51Var3 = x51.a;
                    this.j0 = true;
                    return x51Var3.d(bqVar, true, this) == jm1Var ? jm1Var : dj9Var;
                }
                if (z13) {
                    x32.R(obj);
                    return dj9Var;
                }
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                boolean z14 = this.j0;
                if (z14) {
                    if (z14) {
                        x32.R(obj);
                        return dj9Var;
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj);
                x51 x51Var4 = x51.a;
                new File(bqVar.a.getCacheDir(), "account-restore.json.gz").delete();
                this.j0 = true;
                return x51Var4.e(bqVar, this) == jm1Var ? jm1Var : dj9Var;
            case 13:
                boolean z15 = this.j0;
                if (z15) {
                    if (z15) {
                        throw wl1.d(obj);
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj);
                vc7 vc7Var = new vc7();
                sj8 sj8Var2 = xh1.b;
                vc7Var.X = ((Boolean) sj8Var2.getValue()).booleanValue();
                dk0 dk0Var = new dk0(vc7Var, bqVar, b2);
                this.j0 = true;
                sj8Var2.a(dk0Var, this);
                return jm1Var;
            case 14:
                boolean z16 = this.j0;
                if (z16) {
                    if (z16) {
                        x32.R(obj);
                        return dj9Var;
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj);
                js2 js2VarF = l80.F(new p41(k5a.c, (byte) 3));
                h6 h6Var4 = new h6(bqVar, (byte) 6);
                this.j0 = true;
                Object objA = js2VarF.a(new dk0(new yc7(), h6Var4, b5), this);
                if (objA != jm1Var) {
                    objA = dj9Var;
                }
                return objA == jm1Var ? jm1Var : dj9Var;
            case 15:
                boolean z17 = this.j0;
                if (z17) {
                    if (z17) {
                        x32.R(obj);
                        return dj9Var;
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj);
                js2 js2VarQ02 = bqVar.e.q0(ij1.j);
                h6 h6Var5 = new h6(bqVar, b2);
                this.j0 = true;
                Object objA2 = js2VarQ02.a(new dk0(new yc7(), h6Var5, b5), this);
                if (objA2 != jm1Var) {
                    objA2 = dj9Var;
                }
                return objA2 == jm1Var ? jm1Var : dj9Var;
            case 16:
                boolean z18 = this.j0;
                if (!z18) {
                    x32.R(obj);
                    sl4 sl4Var = sl4.a;
                    this.j0 = true;
                    obj = sl4Var.i(this);
                    if (obj == jm1Var) {
                        return jm1Var;
                    }
                } else {
                    if (!z18) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                }
                vr4 vr4Var = (vr4) obj;
                if (vr4Var instanceof ur4) {
                    ur4 ur4Var = (ur4) vr4Var;
                    String str = ur4Var.a;
                    Long l = ur4Var.b;
                    str.getClass();
                    iP = (str.equals("bad_request") || str.equals("not_in_room")) ? R.string.live_chat_invite_failed : a52.p(str, l, true);
                } else {
                    iP = R.string.live_chat_invite_sent;
                }
                e86 e86Var = jb9.a;
                wl1.x(bqVar.a, iP, null);
                return dj9Var;
            case 17:
                boolean z19 = this.j0;
                if (!z19) {
                    x32.R(obj);
                    ln4 ln4Var = ln4.a;
                    this.j0 = true;
                    return ln4Var.f(bqVar, this) == jm1Var ? jm1Var : dj9Var;
                }
                if (z19) {
                    x32.R(obj);
                    return dj9Var;
                }
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 18:
                boolean z20 = this.j0;
                if (!z20) {
                    x32.R(obj);
                    ln4 ln4Var2 = ln4.a;
                    this.j0 = true;
                    return ln4Var2.f(bqVar, this) == jm1Var ? jm1Var : dj9Var;
                }
                if (z20) {
                    x32.R(obj);
                    return dj9Var;
                }
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 19:
                boolean z21 = this.j0;
                if (!z21) {
                    x32.R(obj);
                    ln4 ln4Var3 = ln4.a;
                    this.j0 = true;
                    return ln4Var3.f(bqVar, this) == jm1Var ? jm1Var : dj9Var;
                }
                if (z21) {
                    x32.R(obj);
                    return dj9Var;
                }
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 20:
                boolean z22 = this.j0;
                if (z22) {
                    if (z22) {
                        x32.R(obj);
                        return dj9Var;
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj);
                xt4 xt4Var = xt4.a;
                Context context3 = bqVar.a;
                this.j0 = true;
                return xt4Var.c(context3, this) == jm1Var ? jm1Var : dj9Var;
            case 21:
                boolean z23 = this.j0;
                if (z23) {
                    if (z23) {
                        throw wl1.d(obj);
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj);
                sj8 sj8Var3 = fb8.d;
                h6 h6Var6 = new h6(bqVar, b3);
                this.j0 = true;
                sj8Var3.a(h6Var6, this);
                return jm1Var;
            case 22:
                boolean z24 = this.j0;
                if (z24) {
                    if (z24) {
                        x32.R(obj);
                        return dj9Var;
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj);
                y67 y67Var = (y67) bqVar.e.Z;
                a7 a7Var = a7.p0;
                this.j0 = true;
                Object objA3 = y67Var.X.a(new l6(a7Var, b3), this);
                if (objA3 != jm1Var) {
                    objA3 = dj9Var;
                }
                return objA3 == jm1Var ? jm1Var : dj9Var;
            case 23:
                boolean z25 = this.j0;
                if (z25) {
                    if (z25) {
                        x32.R(obj);
                        return obj;
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj);
                p41 p41Var2 = new p41((y67) bqVar.e.Z, (byte) 2);
                this.j0 = true;
                Object objU2 = y12.U(p41Var2, this);
                return objU2 == jm1Var ? jm1Var : objU2;
            case 24:
                boolean z26 = this.j0;
                if (!z26) {
                    x32.R(obj);
                    um6 um6VarF = bqVar.a().F();
                    this.j0 = true;
                    obj = sd0.V(this, new vg6((byte) 20), um6VarF.a, true, false);
                    if (obj == jm1Var) {
                        return jm1Var;
                    }
                } else {
                    if (!z26) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                }
                Iterable iterable = (Iterable) obj;
                ArrayList arrayList = new ArrayList(j81.r0(iterable, 10));
                Iterator it = iterable.iterator();
                while (it.hasNext()) {
                    arrayList.add(xk1.k((xb8) it.next()));
                }
                return arrayList;
            case 25:
                boolean z27 = this.j0;
                try {
                    try {
                        try {
                            if (!z27) {
                                x32.R(obj);
                                sw6 sw6Var = sw6.a;
                                this.j0 = true;
                                if (sw6Var.b(bqVar, this) == jm1Var) {
                                    return jm1Var;
                                }
                            } else {
                                if (!z27) {
                                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                                    return null;
                                }
                                x32.R(obj);
                            }
                        } finally {
                            sj8 sj8Var4 = ox6.a;
                            Boolean bool = Boolean.FALSE;
                            sj8Var4.getClass();
                            sj8Var4.n(null, bool);
                        }
                    } catch (va8 e) {
                        sj8 sj8Var5 = ox6.a;
                        int iA = ox6.a(e.X);
                        e86 e86Var2 = jb9.a;
                        String string = bqVar.a.getString(iA);
                        string.getClass();
                        jb9.b(string, null);
                    }
                    return dj9Var;
                } catch (CancellationException e2) {
                    throw e2;
                }
            case 26:
                boolean z28 = this.j0;
                if (!z28) {
                    x32.R(obj);
                    ay6 ay6Var = ay6.a;
                    this.j0 = true;
                    return ay6Var.a(bqVar, this, true) == jm1Var ? jm1Var : dj9Var;
                }
                if (z28) {
                    x32.R(obj);
                    return dj9Var;
                }
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 27:
                boolean z29 = this.j0;
                if (z29) {
                    if (z29) {
                        x32.R(obj);
                        return dj9Var;
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj);
                js2 js2VarQ03 = bqVar.e.q0(px6.a);
                h6 h6Var7 = new h6(bqVar, b4);
                this.j0 = true;
                Object objA4 = js2VarQ03.a(new dk0(new yc7(), h6Var7, b5), this);
                if (objA4 != jm1Var) {
                    objA4 = dj9Var;
                }
                return objA4 == jm1Var ? jm1Var : dj9Var;
            case 28:
                boolean z30 = this.j0;
                if (!z30) {
                    x32.R(obj);
                    fb3 fb3Var2 = fb3.a;
                    this.j0 = true;
                    return fb3Var2.c(bqVar, false, this) == jm1Var ? jm1Var : dj9Var;
                }
                if (z30) {
                    x32.R(obj);
                    return dj9Var;
                }
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            default:
                boolean z31 = this.j0;
                if (z31) {
                    if (z31) {
                        x32.R(obj);
                        return obj;
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj);
                aj0 aj0Var = bqVar.f;
                this.j0 = true;
                Object objJ = aj0Var.J(this);
                return objJ == jm1Var ? jm1Var : objJ;
        }
    }
}
