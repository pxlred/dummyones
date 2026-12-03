package defpackage;

import ai.onnxruntime.R;
import android.content.Context;
import android.net.Uri;
import android.view.textclassifier.TextClassifier;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import com.auvalys.music.playback.PlaybackService;
import java.util.List;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class vs4 extends vt8 implements v13 {
    public final /* synthetic */ byte i0;
    public boolean j0;
    public /* synthetic */ Object k0;
    public final /* synthetic */ Object l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ vs4(Object obj, Object obj2, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.i0 = b;
        this.k0 = obj;
        this.l0 = obj2;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) throws Throwable {
        byte b = this.i0;
        jm1 jm1Var = jm1.X;
        dj9 dj9Var = dj9.a;
        switch (b) {
            case 0:
                return ((vs4) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 1:
                return ((vs4) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 2:
                return ((vs4) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 3:
                ((vs4) o((ek1) obj2, (im1) obj)).q(dj9Var);
                return jm1Var;
            case 4:
                return ((vs4) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 5:
                return ((vs4) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 6:
                return ((vs4) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 7:
                return ((vs4) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 8:
                ((vs4) o((ek1) obj2, (im1) obj)).q(dj9Var);
                return jm1Var;
            case 9:
                return ((vs4) o((ek1) obj2, (bv5) obj)).q(dj9Var);
            case DictionaryEntry.BASE_FORM /* 10 */:
                return ((vs4) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case DictionaryEntry.READING /* 11 */:
                return ((vs4) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                return ((vs4) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 13:
                return ((vs4) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 14:
                return ((vs4) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 15:
                return ((vs4) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 16:
                return ((vs4) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 17:
                return ((vs4) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 18:
                return ((vs4) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 19:
                return ((vs4) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 20:
                return ((vs4) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 21:
                ((vs4) o((ek1) obj2, (im1) obj)).q(dj9Var);
                return jm1Var;
            case 22:
                return ((vs4) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 23:
                return ((vs4) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 24:
                return ((vs4) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 25:
                return ((vs4) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 26:
                return ((vs4) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 27:
                return ((vs4) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 28:
                ((vs4) o((ek1) obj2, (im1) obj)).q(dj9Var);
                return jm1Var;
            default:
                return ((vs4) o((ek1) obj2, (im1) obj)).q(dj9Var);
        }
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        byte b = this.i0;
        Object obj2 = this.l0;
        switch (b) {
            case 0:
                return new vs4((iq4) this.k0, (c86) obj2, ek1Var, (byte) 0);
            case 1:
                return new vs4((Context) this.k0, (zq5) obj2, ek1Var, (byte) 1);
            case 2:
                return new vs4((wp7) this.k0, (fk6) obj2, ek1Var, (byte) 2);
            case 3:
                return new vs4((th6) this.k0, (c86) obj2, ek1Var, (byte) 3);
            case 4:
                return new vs4((yz7) this.k0, (zq5) obj2, ek1Var, (byte) 4);
            case 5:
                return new vs4((o45) this.k0, (yc8) obj2, ek1Var, (byte) 5);
            case 6:
                return new vs4((u15) this.k0, (ej6) obj2, ek1Var, (byte) 6);
            case 7:
                return new vs4((k35) this.k0, (rc8) obj2, ek1Var, (byte) 7);
            case 8:
                return new vs4((qj8) this.k0, (nm5) obj2, ek1Var, (byte) 8);
            case 9:
                vs4 vs4Var = new vs4((yu5) obj2, ek1Var, (byte) 9);
                vs4Var.k0 = obj;
                return vs4Var;
            case DictionaryEntry.BASE_FORM /* 10 */:
                return new vs4((qd5) this.k0, (v13) obj2, ek1Var, (byte) 10);
            case DictionaryEntry.READING /* 11 */:
                vs4 vs4Var2 = new vs4((hg0) obj2, ek1Var, (byte) 11);
                vs4Var2.k0 = obj;
                return vs4Var2;
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                return new vs4((v13) this.k0, (r86) obj2, ek1Var, (byte) 12);
            case 13:
                return new vs4((TextClassifier) this.k0, (v13) obj2, ek1Var, (byte) 13);
            case 14:
                return new vs4((nc7) this.k0, (xf6) obj2, ek1Var, (byte) 14);
            case 15:
                return new vs4((PlaybackService) this.k0, (ad7) obj2, ek1Var, (byte) 15);
            case 16:
                return new vs4((PlaybackService) this.k0, (String) obj2, ek1Var, (byte) 16);
            case 17:
                return new vs4((ej6) this.k0, (j38) obj2, ek1Var, (byte) 17);
            case 18:
                return new vs4((sf6) this.k0, (ej6) obj2, ek1Var, (byte) 18);
            case 19:
                vs4 vs4Var3 = new vs4((kv2) obj2, ek1Var, (byte) 19);
                vs4Var3.k0 = obj;
                return vs4Var3;
            case 20:
                return new vs4((Boolean) this.k0, (Context) obj2, ek1Var, (byte) 20);
            case 21:
                return new vs4((it6) this.k0, (Context) obj2, ek1Var, (byte) 21);
            case 22:
                return new vs4((wb4) this.k0, (it6) obj2, ek1Var, (byte) 22);
            case 23:
                return new vs4((mr6) this.k0, (it6) obj2, ek1Var, (byte) 23);
            case 24:
                return new vs4((it6) this.k0, (gp6) obj2, ek1Var, (byte) 24);
            case 25:
                return new vs4((Context) this.k0, (String) obj2, ek1Var, (byte) 25);
            case 26:
                vs4 vs4Var4 = new vs4((wp7) obj2, ek1Var, (byte) 26);
                vs4Var4.k0 = obj;
                return vs4Var4;
            case 27:
                return new vs4((vc7) this.k0, (zq5) obj2, ek1Var, (byte) 27);
            case 28:
                return new vs4((ad7) this.k0, (xa7) obj2, ek1Var, (byte) 28);
            default:
                return new vs4((v13) this.k0, (za7) obj2, ek1Var, (byte) 29);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:389:0x0698  */
    /* JADX WARN: Removed duplicated region for block: B:394:0x06b1  */
    /* JADX WARN: Removed duplicated region for block: B:397:0x06b7  */
    /* JADX WARN: Removed duplicated region for block: B:408:0x06d0  */
    /* JADX WARN: Removed duplicated region for block: B:410:0x06d3  */
    /* JADX WARN: Removed duplicated region for block: B:511:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v14, types: [t14] */
    /* JADX WARN: Type inference failed for: r1v17, types: [t14] */
    /* JADX WARN: Type inference failed for: r1v66 */
    /* JADX WARN: Type inference failed for: r1v67 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:390:0x069e -> B:392:0x06a2). Please report as a decompilation issue!!! */
    @Override // defpackage.t90
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object q(Object obj) throws Throwable {
        long j;
        long j2;
        Integer num;
        Integer num2;
        Object objB;
        Object objH;
        Object objN;
        String str;
        int i;
        Object objX0;
        Object tg7Var;
        Object objV;
        byte b = this.i0;
        ?? r1 = 500;
        int i2 = 2;
        byte b2 = 3;
        byte b3 = 6;
        byte b4 = 0;
        dj9 dj9Var = dj9.a;
        Object obj2 = this.l0;
        jm1 jm1Var = jm1.X;
        byte b5 = 1;
        ek1 ek1Var = null;
        switch (b) {
            case 0:
                c86 c86Var = (c86) obj2;
                iq4 iq4Var = (iq4) this.k0;
                boolean z = this.j0;
                if (!z) {
                    x32.R(obj);
                    if (iq4Var == null) {
                        return dj9Var;
                    }
                    ln4 ln4Var = ln4.a;
                    long jH = ln4.h();
                    j = 1000;
                    long j3 = iq4Var.b;
                    if (j3 < 0) {
                        j3 = 0;
                    }
                    j2 = 0;
                    if (iq4Var.c) {
                        long j4 = jH - iq4Var.e;
                        if (j4 < 0) {
                            j4 = 0;
                        }
                        j3 += j4;
                    }
                    mt4 mt4Var = iq4Var.a;
                    if (mt4Var != null && (num = mt4Var.e) != null) {
                        if (num.intValue() <= 0) {
                            num = null;
                        }
                        if (num != null) {
                            long jIntValue = num.intValue() * 1000;
                            if (j3 > jIntValue) {
                                j3 = jIntValue;
                            }
                        }
                    }
                    c30 c30Var = ws4.a;
                    c86Var.i(j3);
                    if (iq4Var.c) {
                    }
                } else {
                    if (!z) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                    j2 = 0;
                    j = 1000;
                    ln4 ln4Var2 = ln4.a;
                    long jH2 = ln4.h();
                    iq4Var.getClass();
                    long j5 = iq4Var.b;
                    if (j5 < j2) {
                        j5 = j2;
                    }
                    if (iq4Var.c) {
                        long j6 = jH2 - iq4Var.e;
                        if (j6 < j2) {
                            j6 = j2;
                        }
                        j5 += j6;
                    }
                    mt4 mt4Var2 = iq4Var.a;
                    if (mt4Var2 != null && (num2 = mt4Var2.e) != null) {
                        if (num2.intValue() <= 0) {
                            num2 = null;
                        }
                        if (num2 != null) {
                            long jIntValue2 = num2.intValue() * j;
                            if (j5 > jIntValue2) {
                                j5 = jIntValue2;
                            }
                        }
                    }
                    c30 c30Var2 = ws4.a;
                    c86Var.i(j5);
                    if (iq4Var.c) {
                        this.j0 = true;
                        if (s38.z0(500L, this) == jm1Var) {
                            return jm1Var;
                        }
                        ln4 ln4Var22 = ln4.a;
                        long jH22 = ln4.h();
                        iq4Var.getClass();
                        long j52 = iq4Var.b;
                        if (j52 < j2) {
                        }
                        if (iq4Var.c) {
                        }
                        mt4 mt4Var22 = iq4Var.a;
                        if (mt4Var22 != null) {
                            if (num2.intValue() <= 0) {
                            }
                            if (num2 != null) {
                            }
                        }
                        c30 c30Var22 = ws4.a;
                        c86Var.i(j52);
                        if (iq4Var.c) {
                            return dj9Var;
                        }
                    }
                }
                break;
            case 1:
                boolean z2 = this.j0;
                if (!z2) {
                    x32.R(obj);
                    xt4 xt4Var = xt4.a;
                    Context context = (Context) this.k0;
                    wr4 wr4Var = new wr4((byte) 13);
                    this.j0 = true;
                    if (xt4Var.d(context, wr4Var, this) == jm1Var) {
                        return jm1Var;
                    }
                } else {
                    if (!z2) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                }
                ((zq5) obj2).setValue(zo4.i0);
                return dj9Var;
            case 2:
                boolean z3 = this.j0;
                if (!z3) {
                    x32.R(obj);
                    this.j0 = true;
                    return d6.X((wp7) this.k0, (fk6) obj2, this) == jm1Var ? jm1Var : dj9Var;
                }
                if (z3) {
                    x32.R(obj);
                    return dj9Var;
                }
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 3:
                boolean z4 = this.j0;
                if (z4 && !z4) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj);
                do {
                    ((c86) obj2).i(((th6) this.k0).m());
                    this.j0 = true;
                } while (s38.z0(500L, this) != jm1Var);
                return jm1Var;
            case 4:
                boolean z5 = this.j0;
                if (!z5) {
                    x32.R(obj);
                    this.j0 = true;
                    if (s38.z0(150L, this) == jm1Var) {
                        return jm1Var;
                    }
                } else {
                    if (!z5) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                }
                zy4 zy4Var = zy4.a;
                ((zq5) obj2).setValue(Boolean.FALSE);
                ((yz7) this.k0).a.e.b(new pk7("look_theme", 2));
                return dj9Var;
            case 5:
                boolean z6 = this.j0;
                try {
                    if (!z6) {
                        x32.R(obj);
                        this.j0 = true;
                        objB = ((o45) this.k0).b((yc8) obj2, this);
                        if (objB == jm1Var) {
                            return jm1Var;
                        }
                    } else {
                        if (!z6) {
                            qi0.p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        x32.R(obj);
                        objB = obj;
                    }
                    return (de8) objB;
                } catch (CancellationException e) {
                    throw e;
                } catch (Exception e2) {
                    return new ce8(e2.getClass().getSimpleName());
                }
            case 6:
                boolean z7 = this.j0;
                if (z7) {
                    if (z7) {
                        x32.R(obj);
                        return dj9Var;
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj);
                u15 u15Var = (u15) this.k0;
                boolean zA = u15Var.a();
                this.j0 = true;
                return u15Var.c((ej6) obj2, zA, this) == jm1Var ? jm1Var : dj9Var;
            case 7:
                boolean z8 = this.j0;
                if (z8) {
                    if (z8) {
                        x32.R(obj);
                        return dj9Var;
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj);
                k35 k35Var = (k35) this.k0;
                String str2 = ((rc8) obj2).a;
                this.j0 = true;
                return k35Var.m(str2, null, null, null, this) == jm1Var ? jm1Var : dj9Var;
            case 8:
                boolean z9 = this.j0;
                if (!z9) {
                    x32.R(obj);
                    qj8 qj8Var = (qj8) this.k0;
                    bj bjVar = new bj(obj2, (byte) 10);
                    this.j0 = true;
                    if (qj8Var.a(bjVar, this) == jm1Var) {
                        return jm1Var;
                    }
                } else {
                    if (!z9) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                }
                ju1.j();
                return null;
            case 9:
                yu5 yu5Var = (yu5) obj2;
                bv5 bv5Var = (bv5) this.k0;
                boolean z10 = this.j0;
                if (z10) {
                    if (!z10) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                    objH = obj;
                    return new ee8((el3) objH, yu5.d(yu5Var.a, bv5Var.d.a()), zr1.h0);
                }
                x32.R(obj);
                je8 je8Var = bv5Var.e;
                if (je8Var == null) {
                    qi0.p("body == null");
                    return null;
                }
                this.k0 = bv5Var;
                this.j0 = true;
                objH = yu5Var.h(je8Var, this);
                if (objH == jm1Var) {
                    return jm1Var;
                }
                return new ee8((el3) objH, yu5.d(yu5Var.a, bv5Var.d.a()), zr1.h0);
            case DictionaryEntry.BASE_FORM /* 10 */:
                boolean z11 = this.j0;
                if (!z11) {
                    x32.R(obj);
                    this.j0 = true;
                    return ((er7) ((qd5) this.k0).b).g(fr5.Y, (v13) obj2, this) == jm1Var ? jm1Var : dj9Var;
                }
                if (z11) {
                    x32.R(obj);
                    return dj9Var;
                }
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            case DictionaryEntry.READING /* 11 */:
                boolean z12 = this.j0;
                try {
                    if (!z12) {
                        x32.R(obj);
                        yi8 yi8VarY = rr5.Y((im1) this.k0, null, null, new m40(i2, ek1Var, b3), 3);
                        this.k0 = yi8VarY;
                        this.j0 = true;
                        objN = ((hg0) obj2).n(this);
                        r1 = yi8VarY;
                        if (objN == jm1Var) {
                            return jm1Var;
                        }
                    } else {
                        if (!z12) {
                            qi0.p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        t14 t14Var = (t14) this.k0;
                        x32.R(obj);
                        objN = obj;
                        r1 = t14Var;
                    }
                    r1.j(null);
                    return objN;
                } catch (Throwable th) {
                    r1.j(null);
                    throw th;
                }
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                boolean z13 = this.j0;
                if (!z13) {
                    x32.R(obj);
                    this.j0 = true;
                    Object objL = ((v13) this.k0).l((r86) obj2, this);
                    return objL == jm1Var ? jm1Var : objL;
                }
                if (z13) {
                    x32.R(obj);
                    return obj;
                }
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 13:
                boolean z14 = this.j0;
                if (z14) {
                    if (z14) {
                        x32.R(obj);
                        return obj;
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj);
                TextClassifier textClassifier = (TextClassifier) this.k0;
                if (textClassifier == null) {
                    return null;
                }
                this.j0 = true;
                Object objL2 = ((v13) obj2).l(textClassifier, this);
                return objL2 == jm1Var ? jm1Var : objL2;
            case 14:
                nc7 nc7Var = (nc7) this.k0;
                boolean z15 = this.j0;
                if (!z15) {
                    x32.R(obj);
                    long j7 = nc7Var.a;
                    this.j0 = true;
                    if (s38.z0(j7, this) == jm1Var) {
                        return jm1Var;
                    }
                } else {
                    if (!z15) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                }
                xf6 xf6Var = (xf6) obj2;
                el2 el2Var = (el2) xf6Var.d.a();
                fc5 fc5VarA = el2Var.a();
                if (fc5VarA == null || (str = fc5VarA.a) == null) {
                    return dj9Var;
                }
                if (nc7Var.b) {
                    xf6Var.b.g.g(str, nc7Var.d);
                }
                if (nc7Var.c) {
                    qb8.a.h(xf6Var.a, str);
                }
                if (el2Var.i() != 1) {
                    return dj9Var;
                }
                el2Var.c();
                return dj9Var;
            case 15:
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
                js2 js2VarF = l80.F(new p41(fv5.c, b3));
                ng6 ng6Var = new ng6((PlaybackService) this.k0, (ad7) obj2, b5);
                this.j0 = true;
                Object objA = js2VarF.a(new dk0(new yc7(), ng6Var, b2), this);
                if (objA != jm1Var) {
                    objA = dj9Var;
                }
                return objA == jm1Var ? jm1Var : dj9Var;
            case 16:
                PlaybackService playbackService = (PlaybackService) this.k0;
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
                js2 js2VarF2 = l80.F(new id(y76.D(playbackService).a().A().g((String) obj2), (byte) 9));
                ig6 ig6Var = new ig6(playbackService, (byte) 5);
                this.j0 = true;
                return js2VarF2.a(ig6Var, this) == jm1Var ? jm1Var : dj9Var;
            case 17:
                boolean z18 = this.j0;
                if (z18) {
                    if (z18) {
                        x32.R(obj);
                        return dj9Var;
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj);
                m6 m6VarO = m52.O(new gq((ej6) this.k0, (byte) 15));
                bj bjVar2 = new bj(obj2, (byte) 11);
                this.j0 = true;
                return m6VarO.a(bjVar2, this) == jm1Var ? jm1Var : dj9Var;
            case 18:
                boolean z19 = this.j0;
                if (!z19) {
                    x32.R(obj);
                    cj6 cj6Var = new cj6((ej6) obj2, ek1Var, b4);
                    this.j0 = true;
                    if (k02.u(this, cj6Var) == jm1Var) {
                        return jm1Var;
                    }
                } else {
                    if (!z19) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                }
                ((sf6) this.k0).a();
                return dj9Var;
            case 19:
                im1 im1Var = (im1) this.k0;
                boolean z20 = this.j0;
                if (!z20) {
                    x32.R(obj);
                    this.k0 = im1Var;
                    this.j0 = true;
                    if (s38.z0(300L, this) == jm1Var) {
                        return jm1Var;
                    }
                } else {
                    if (!z20) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                }
                try {
                    kv2.a((kv2) obj2);
                    return dj9Var;
                } catch (Throwable unused) {
                    return dj9Var;
                }
            case 20:
                boolean z21 = this.j0;
                if (z21) {
                    if (z21) {
                        x32.R(obj);
                        return dj9Var;
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj);
                if (!tt3.o0((Boolean) this.k0, Boolean.TRUE)) {
                    return dj9Var;
                }
                this.j0 = true;
                return im6.a.b((Context) obj2, this) == jm1Var ? jm1Var : dj9Var;
            case 21:
                boolean z22 = this.j0;
                if (z22) {
                    if (z22) {
                        throw wl1.d(obj);
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj);
                f28 f28Var = ((it6) this.k0).F;
                u62 u62Var = new u62((Context) obj2, b5);
                this.j0 = true;
                f28Var.getClass();
                f28.n(f28Var, u62Var, this);
                return jm1Var;
            case 22:
                it6 it6Var = (it6) obj2;
                wb4 wb4Var = (wb4) this.k0;
                boolean z23 = this.j0;
                if (z23) {
                    if (z23) {
                        x32.R(obj);
                        return dj9Var;
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj);
                List<rb4> list = wb4Var.j().l;
                if (!list.isEmpty()) {
                    for (rb4 rb4Var : list) {
                        if (rb4Var.a == it6Var.B().ordinal() && (i = rb4Var.p) >= 0 && i + rb4Var.q <= wb4Var.j().n) {
                            return dj9Var;
                        }
                    }
                }
                int iOrdinal = it6Var.B().ordinal();
                this.j0 = true;
                return wb4Var.f(iOrdinal, this) == jm1Var ? jm1Var : dj9Var;
            case 23:
                boolean z24 = this.j0;
                if (!z24) {
                    x32.R(obj);
                    this.j0 = true;
                    if (s38.z0(300L, this) == jm1Var) {
                        return jm1Var;
                    }
                } else {
                    if (!z24) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                }
                mr6 mr6Var = (mr6) this.k0;
                fp6 fp6VarS = ((it6) obj2).s();
                mr6Var.getClass();
                fp6VarS.getClass();
                mr6Var.d("doc.json", mr6.b.c(fp6.Companion.serializer(), fp6VarS));
                return dj9Var;
            case 24:
                gp6 gp6Var = (gp6) obj2;
                it6 it6Var2 = (it6) this.k0;
                boolean z25 = this.j0;
                if (!z25) {
                    x32.R(obj);
                    px1 px1Var = w32.a;
                    mw1 mw1Var = mw1.Z;
                    qd6 qd6Var = new qd6(it6Var2, gp6Var, ek1Var, (byte) 7);
                    this.j0 = true;
                    objX0 = rr5.x0(mw1Var, qd6Var, this);
                    if (objX0 == jm1Var) {
                        return jm1Var;
                    }
                } else {
                    if (!z25) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                    objX0 = obj;
                }
                Uri uri = (Uri) objX0;
                if (uri != null) {
                    it6Var2.b0(false);
                }
                it6Var2.E.i(new Integer(uri == null ? R.string.poster_msg_save_failed : gp6Var.a == tm5.Y ? R.string.poster_msg_video_saved : R.string.poster_msg_saved));
                return dj9Var;
            case 25:
                boolean z26 = this.j0;
                if (z26) {
                    if (z26) {
                        x32.R(obj);
                        return obj;
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj);
                Context context2 = (Context) this.k0;
                String strQ0 = o42.q0(new e99((String) obj2, 0, 0), 96);
                this.j0 = true;
                Object objI = k02.I(context2, strQ0, 48, this);
                return objI == jm1Var ? jm1Var : objI;
            case 26:
                boolean z27 = this.j0;
                try {
                    if (!z27) {
                        x32.R(obj);
                        f2a f2aVarG = ((wp7) obj2).a.a().G();
                        this.k0 = null;
                        this.j0 = true;
                        objV = sd0.V(this, new xu9((byte) 20), f2aVarG.a, true, false);
                        if (objV == jm1Var) {
                            return jm1Var;
                        }
                    } else {
                        if (!z27) {
                            qi0.p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        x32.R(obj);
                        objV = obj;
                    }
                    tg7Var = (List) objV;
                } catch (Throwable th2) {
                    tg7Var = new tg7(th2);
                }
                if (tg7Var instanceof tg7) {
                    tg7Var = ge2.X;
                }
                return tg7Var;
            case 27:
                boolean z28 = this.j0;
                if (!z28) {
                    x32.R(obj);
                    this.j0 = true;
                    if (s38.z0(180L, this) == jm1Var) {
                        return jm1Var;
                    }
                } else {
                    if (!z28) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                }
                ((vc7) this.k0).X = true;
                ((zq5) obj2).setValue(Boolean.TRUE);
                return dj9Var;
            case 28:
                boolean z29 = this.j0;
                if (z29 && !z29) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj);
                do {
                    if (((aj5) ((ad7) this.k0).X) != null) {
                        ((xa7) obj2).e.i(((Number) r0.b.getValue()).intValue() / r0.a.length);
                    }
                    this.j0 = true;
                } while (s38.z0(100L, this) != jm1Var);
                return jm1Var;
            default:
                boolean z30 = this.j0;
                if (!z30) {
                    x32.R(obj);
                    this.j0 = true;
                    return ((v13) this.k0).l((za7) obj2, this) == jm1Var ? jm1Var : dj9Var;
                }
                if (z30) {
                    x32.R(obj);
                    return dj9Var;
                }
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ vs4(Object obj, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.i0 = b;
        this.l0 = obj;
    }
}
