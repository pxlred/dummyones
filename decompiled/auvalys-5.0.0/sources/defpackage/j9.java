package defpackage;

import android.os.Build;
import android.util.Log;
import android.webkit.WebView;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import com.auvalys.music.AuvalysApp;
import com.auvalys.music.MainActivity;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class j9 extends vt8 implements v13 {
    public final /* synthetic */ byte i0;
    public boolean j0;
    public final /* synthetic */ Object k0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ j9(Object obj, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.i0 = b;
        this.k0 = obj;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) throws Exception {
        byte b = this.i0;
        jm1 jm1Var = jm1.X;
        dj9 dj9Var = dj9.a;
        switch (b) {
            case 0:
                return ((j9) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 1:
                return ((j9) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 2:
                return ((j9) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 3:
                return ((j9) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 4:
                return ((j9) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 5:
                return ((j9) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 6:
                return ((j9) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 7:
                return ((j9) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 8:
                return ((j9) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 9:
                return ((j9) o((ek1) obj2, (ks2) obj)).q(dj9Var);
            case DictionaryEntry.BASE_FORM /* 10 */:
                return ((j9) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case DictionaryEntry.READING /* 11 */:
                return ((j9) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                return ((j9) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 13:
                return ((j9) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 14:
                return ((j9) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 15:
                return ((j9) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 16:
                return ((j9) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 17:
                return ((j9) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 18:
                return ((j9) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 19:
                return ((j9) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 20:
                ((j9) o((ek1) obj2, (im1) obj)).q(dj9Var);
                return jm1Var;
            case 21:
                ((j9) o((ek1) obj2, (im1) obj)).q(dj9Var);
                return jm1Var;
            case 22:
                return ((j9) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 23:
                return ((j9) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 24:
                return ((j9) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 25:
                return ((j9) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 26:
                return ((j9) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 27:
                return ((j9) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 28:
                return ((j9) o((ek1) obj2, (im1) obj)).q(dj9Var);
            default:
                return ((j9) o((ek1) obj2, (im1) obj)).q(dj9Var);
        }
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        byte b = this.i0;
        Object obj2 = this.k0;
        switch (b) {
            case 0:
                return new j9((k9) obj2, ek1Var, (byte) 0);
            case 1:
                return new j9((zt5) obj2, ek1Var, (byte) 1);
            case 2:
                return new j9((uv) obj2, ek1Var, (byte) 2);
            case 3:
                return new j9((wk0) obj2, ek1Var, (byte) 3);
            case 4:
                return new j9((pm0) obj2, ek1Var, (byte) 4);
            case 5:
                return new j9((vf) obj2, ek1Var, (byte) 5);
            case 6:
                return new j9((nt8) obj2, ek1Var, (byte) 6);
            case 7:
                return new j9((q31) obj2, ek1Var, (byte) 7);
            case 8:
                return new j9((lq7) obj2, ek1Var, (byte) 8);
            case 9:
                return new j9((xs1) obj2, ek1Var, (byte) 9);
            case DictionaryEntry.BASE_FORM /* 10 */:
                return new j9((dv1) obj2, ek1Var, (byte) 10);
            case DictionaryEntry.READING /* 11 */:
                return new j9((ss2) obj2, ek1Var, (byte) 11);
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                return new j9((xv2) obj2, ek1Var, (byte) 12);
            case 13:
                return new j9((fx) obj2, ek1Var, (byte) 13);
            case 14:
                return new j9((aj0) obj2, ek1Var, (byte) 14);
            case 15:
                return new j9((gu3) obj2, ek1Var, (byte) 15);
            case 16:
                return new j9((e14) obj2, ek1Var, (byte) 16);
            case 17:
                return new j9((ya4) obj2, ek1Var, (byte) 17);
            case 18:
                return new j9((eu8) obj2, ek1Var, (byte) 18);
            case 19:
                return new j9((gn4) obj2, ek1Var, (byte) 19);
            case 20:
                return new j9((AuvalysApp) obj2, ek1Var, (byte) 20);
            case 21:
                return new j9((c86) obj2, ek1Var, (byte) 21);
            case 22:
                return new j9((zx4) obj2, ek1Var, (byte) 22);
            case 23:
                return new j9((rv0) obj2, ek1Var, (byte) 23);
            case 24:
                return new j9((if9) obj2, ek1Var, (byte) 24);
            case 25:
                return new j9((k35) obj2, ek1Var, (byte) 25);
            case 26:
                return new j9((MainActivity) obj2, ek1Var, (byte) 26);
            case 27:
                return new j9((v65) obj2, ek1Var, (byte) 27);
            case 28:
                return new j9((ln5) obj2, ek1Var, (byte) 28);
            default:
                return new j9((r81) obj2, ek1Var, (byte) 29);
        }
    }

    @Override // defpackage.t90
    public final Object q(Object obj) throws Exception {
        Object objV;
        Object tg7Var;
        Object objD0;
        Object objM0;
        long jH;
        byte b = this.i0;
        byte b2 = 4;
        byte b3 = 19;
        byte b4 = 3;
        byte b5 = 0;
        byte b6 = 2;
        Object tg7Var2 = dj9.a;
        Object obj2 = this.k0;
        jm1 jm1Var = jm1.X;
        byte b7 = 1;
        ek1 ek1Var = null;
        switch (b) {
            case 0:
                k9 k9Var = (k9) obj2;
                boolean z = this.j0;
                if (!z) {
                    x32.R(obj);
                    sj8 sj8Var = k9Var.a.v;
                    i9 i9Var = new i9(b6, ek1Var, b5);
                    this.j0 = true;
                    if (y12.V(sj8Var, i9Var, this) == jm1Var) {
                        return jm1Var;
                    }
                } else {
                    if (!z) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                }
                k9Var.d.a();
                return tg7Var2;
            case 1:
                zt5 zt5Var = (zt5) obj2;
                boolean z2 = this.j0;
                if (z2) {
                    if (z2) {
                        x32.R(obj);
                        return tg7Var2;
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj);
                m6 m6VarO = m52.O(new yq(zt5Var, (byte) 7));
                bj bjVar = new bj(zt5Var, b7);
                this.j0 = true;
                return m6VarO.a(bjVar, this) == jm1Var ? jm1Var : tg7Var2;
            case 2:
                boolean z3 = this.j0;
                if (z3) {
                    if (z3) {
                        x32.R(obj);
                        return obj;
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj);
                uv uvVar = (uv) obj2;
                aj0 aj0Var = uvVar.b.f;
                String str = uvVar.c;
                this.j0 = true;
                Object objW = aj0Var.W(str, this);
                return objW == jm1Var ? jm1Var : objW;
            case 3:
                boolean z4 = this.j0;
                if (z4) {
                    if (z4) {
                        x32.R(obj);
                        return tg7Var2;
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj);
                wk0 wk0Var = (wk0) obj2;
                pj0 pj0Var = wk0Var.n0;
                bj bjVar2 = new bj(wk0Var, b4);
                this.j0 = true;
                return pj0Var.a(bjVar2, this) == jm1Var ? jm1Var : tg7Var2;
            case 4:
                boolean z5 = this.j0;
                if (z5) {
                    if (z5) {
                        x32.R(obj);
                        return tg7Var2;
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj);
                this.j0 = true;
                Log.d("CXCP", "CameraBackends#shutdown");
                LinkedHashMap linkedHashMap = ((pm0) obj2).c;
                ArrayList arrayList = new ArrayList(linkedHashMap.size());
                Iterator it = linkedHashMap.entrySet().iterator();
                while (it.hasNext()) {
                    bk0 bk0Var = (bk0) ((Map.Entry) it.next()).getValue();
                    bk0Var.getClass();
                    Log.d("CXCP", "Camera2Backend#shutdownAsync");
                    r55.B(bk0Var.b.f, null);
                    arrayList.add(rr5.v(bk0Var.a.a, null, new gb(bk0Var, ek1Var, b4), 3));
                }
                Object objT0 = oz.t0(arrayList, this);
                if (objT0 != jm1Var) {
                    objT0 = tg7Var2;
                }
                return objT0 == jm1Var ? jm1Var : tg7Var2;
            case 5:
                vf vfVar = (vf) obj2;
                boolean z6 = this.j0;
                if (!z6) {
                    x32.R(obj);
                    sj8 sj8Var2 = vfVar.v;
                    i9 i9Var2 = new i9(b6, ek1Var, b6);
                    this.j0 = true;
                    objV = y12.V(sj8Var2, i9Var2, this);
                    if (objV == jm1Var) {
                        return jm1Var;
                    }
                } else {
                    if (!z6) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                    objV = obj;
                }
                qq0 qq0Var = (qq0) objV;
                if (qq0Var instanceof vq0) {
                    return new w06(vfVar, null, 2);
                }
                if (qq0Var instanceof uq0) {
                    vfVar.b();
                    return new w06(null, ((uq0) qq0Var).a, 1);
                }
                if (qq0Var instanceof tq0) {
                    vfVar.b();
                    return new w06(null, ((tq0) qq0Var).i, 1);
                }
                if (qq0Var instanceof br0) {
                    vfVar.b();
                    df5.t("Unexpected CameraState: ", qq0Var);
                } else {
                    k91.d();
                }
                return null;
            case 6:
                boolean z7 = this.j0;
                try {
                    if (!z7) {
                        x32.R(obj);
                        this.j0 = true;
                        s38.q0(this);
                        return jm1Var;
                    }
                    if (!z7) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                    throw new id1();
                } catch (CancellationException e) {
                    String message = e.getMessage();
                    if (message == null || !rp8.R(message, "Surface replaced", false)) {
                        return tg7Var2;
                    }
                    nt8 nt8Var = (nt8) obj2;
                    nt8Var.c();
                    nt8Var.i.a(null);
                    return tg7Var2;
                }
            case 7:
                q31 q31Var = (q31) obj2;
                boolean z8 = this.j0;
                if (z8) {
                    if (z8) {
                        x32.R(obj);
                        return tg7Var2;
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj);
                if (q31Var.v0) {
                    q31Var.u0.g(1);
                }
                xe xeVar = q31Var.u0;
                qo qoVar = q31Var.x0;
                this.j0 = true;
                ek1 ek1Var2 = null;
                Object objG = r55.G(new pv((Object) fr5.Z, (Object) xeVar.p0, (Object) new ve(xeVar, xeVar.n(xeVar.X.j() == 0 ? xeVar.m0 : xeVar.n0), qoVar, ek1Var2, (byte) 1), ek1Var2, (byte) 5), this);
                if (objG != jm1Var) {
                    objG = tg7Var2;
                }
                return objG == jm1Var ? jm1Var : tg7Var2;
            case 8:
                lq7 lq7Var = (lq7) obj2;
                boolean z9 = this.j0;
                if (z9) {
                    if (z9) {
                        x32.R(obj);
                        return tg7Var2;
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj);
                m6 m6VarO2 = m52.O(new gp1(lq7Var, (byte) 0));
                bj bjVar3 = new bj(lq7Var, b2);
                this.j0 = true;
                return m6VarO2.a(bjVar3, this) == jm1Var ? jm1Var : tg7Var2;
            case 9:
                boolean z10 = this.j0;
                if (!z10) {
                    x32.R(obj);
                    this.j0 = true;
                    return ((xs1) obj2).d(this) == jm1Var ? jm1Var : tg7Var2;
                }
                if (z10) {
                    x32.R(obj);
                    return tg7Var2;
                }
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            case DictionaryEntry.BASE_FORM /* 10 */:
                boolean z11 = this.j0;
                if (z11) {
                    if (z11) {
                        x32.R(obj);
                        return tg7Var2;
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj);
                yc7 yc7Var = new yc7();
                yc7 yc7Var2 = new yc7();
                yc7 yc7Var3 = new yc7();
                dv1 dv1Var = (dv1) obj2;
                f28 f28Var = dv1Var.s0.a;
                aw0 aw0Var = new aw0(yc7Var, yc7Var2, yc7Var3, dv1Var, (byte) 2);
                this.j0 = true;
                f28Var.a(aw0Var, this);
                return jm1Var;
            case DictionaryEntry.READING /* 11 */:
                boolean z12 = this.j0;
                if (z12) {
                    if (z12) {
                        x32.R(obj);
                        return tg7Var2;
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj);
                this.j0 = true;
                Object objA = ((ss2) obj2).a(lw5.X, this);
                if (objA != jm1Var) {
                    objA = tg7Var2;
                }
                return objA == jm1Var ? jm1Var : tg7Var2;
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                boolean z13 = this.j0;
                if (!z13) {
                    x32.R(obj);
                    this.j0 = true;
                    return s55.s((xv2) obj2, null, this) == jm1Var ? jm1Var : tg7Var2;
                }
                if (z13) {
                    x32.R(obj);
                    return tg7Var2;
                }
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 13:
                boolean z14 = this.j0;
                if (!z14) {
                    x32.R(obj);
                    this.j0 = true;
                    return ((fx) obj2).a(this) == jm1Var ? jm1Var : tg7Var2;
                }
                if (z14) {
                    x32.R(obj);
                    return tg7Var2;
                }
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 14:
                boolean z15 = this.j0;
                try {
                    if (!z15) {
                        x32.R(obj);
                        aj0 aj0Var2 = (aj0) obj2;
                        this.j0 = true;
                        objD0 = aj0Var2.D0(null, this);
                        if (objD0 == jm1Var) {
                            return jm1Var;
                        }
                    } else {
                        if (!z15) {
                            qi0.p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        x32.R(obj);
                        objD0 = obj;
                    }
                    tg7Var = (de3) objD0;
                } catch (CancellationException e2) {
                    throw e2;
                } catch (Exception e3) {
                    tg7Var = new tg7(e3);
                }
                return new ug7(tg7Var);
            case 15:
                boolean z16 = this.j0;
                if (z16) {
                    if (z16) {
                        x32.R(obj);
                        return tg7Var2;
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj);
                gu3 gu3Var = (gu3) obj2;
                this.j0 = true;
                i52.Y(gu3Var.a);
                Object objM = gu3Var.b.m(this);
                if (objM != jm1Var) {
                    objM = tg7Var2;
                }
                return objM == jm1Var ? jm1Var : tg7Var2;
            case 16:
                e14 e14Var = (e14) obj2;
                e86 e86Var = e14Var.c;
                wp7 wp7Var = e14Var.b;
                boolean z17 = this.j0;
                try {
                    if (!z17) {
                        x32.R(obj);
                        aj0 aj0Var3 = wp7Var.a.f;
                        String str2 = (String) wp7Var.d.get("id");
                        if (str2 == null) {
                            str2 = "";
                        }
                        String str3 = (String) wp7Var.d.get("params");
                        this.j0 = true;
                        objM0 = aj0Var3.M0(str2, str3, this);
                        if (objM0 == jm1Var) {
                            return jm1Var;
                        }
                    } else {
                        if (!z17) {
                            qi0.p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        x32.R(obj);
                        objM0 = obj;
                    }
                    d14 d14Var = (d14) objM0;
                    String str4 = (String) e86Var.getValue();
                    if (str4 == null) {
                        str4 = d14Var.a;
                    }
                    e86Var.setValue(str4);
                    e14Var.d.setValue(d14Var.b);
                    e14Var.g = d14Var.c;
                    e14Var.f.setValue(Boolean.TRUE);
                    return tg7Var2;
                } catch (CancellationException e4) {
                    throw e4;
                } catch (Exception e5) {
                    e14Var.e.setValue(e5);
                    return tg7Var2;
                }
            case 17:
                boolean z18 = this.j0;
                if (z18) {
                    if (z18) {
                        x32.R(obj);
                        return tg7Var2;
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj);
                ro roVar = (ro) ((ya4) obj2).Y;
                Float f = new Float(0.0f);
                li8 li8VarF0 = rw.f0(0.0f, 400.0f, new Float(0.5f), 1);
                this.j0 = true;
                return ut8.g(roVar, f, li8VarF0, true, null, this, 8) == jm1Var ? jm1Var : tg7Var2;
            case 18:
                eu8 eu8Var = (eu8) obj2;
                boolean z19 = this.j0;
                if (z19) {
                    if (z19) {
                        x32.R(obj);
                        return tg7Var2;
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj);
                float fH = eu8Var.a.h();
                li8 li8VarF02 = rw.f0(0.82f, 520.0f, null, 4);
                w0 w0Var = new w0(eu8Var, (byte) 24);
                this.j0 = true;
                return ut8.d(fH, 0.0f, li8VarF02, w0Var, this, 4) == jm1Var ? jm1Var : tg7Var2;
            case 19:
                boolean z20 = this.j0;
                if (z20) {
                    if (z20) {
                        x32.R(obj);
                        return obj;
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj);
                ed1 ed1Var = ((gn4) obj2).c;
                this.j0 = true;
                Object objG2 = ed1Var.g(this);
                return objG2 == jm1Var ? jm1Var : objG2;
            case 20:
                boolean z21 = this.j0;
                if (z21) {
                    if (z21) {
                        throw wl1.d(obj);
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj);
                f28 f28Var2 = gs4.s;
                qr qrVar = new qr((AuvalysApp) obj2, b7);
                this.j0 = true;
                f28Var2.a(qrVar, this);
                return jm1Var;
            case 21:
                c86 c86Var = (c86) obj2;
                boolean z22 = this.j0;
                if (z22 && !z22) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj);
                do {
                    c86Var.i(System.currentTimeMillis());
                    jH = 60050 - (c86Var.h() % 60000);
                    this.j0 = true;
                } while (s38.z0(jH, this) != jm1Var);
                return jm1Var;
            case 22:
                boolean z23 = this.j0;
                if (z23) {
                    if (z23) {
                        x32.R(obj);
                        return obj;
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj);
                fy4 fy4Var = fy4.a;
                WebView webView = ((zx4) obj2).a;
                this.j0 = true;
                dt0 dt0Var = new dt0(1, a52.N(this));
                dt0Var.q();
                try {
                    webView.evaluateJavascript("\n(function(){\n  var s = window.__auRead || (window.__auRead = {rows:{}, sent:{}, sweep:0, steps:[0.8,0.5,0.35,0.25], idle:0});\n  function txt(e){ return e ? (e.textContent || '').replace(/\\s+/g,' ').trim() : ''; }\n  var total = null;\n  var body = document.body ? (document.body.innerText || '') : '';\n  var m = body.match(/([0-9][0-9.,]*)\\s+(songs|song|lagu)/i);\n  if (m) total = parseInt(m[1].replace(/[.,]/g, ''), 10);\n  var grid = document.querySelector('[data-testid=\"playlist-tracklist\"]') || document.querySelector('[role=\"grid\"]');\n  if (!grid) return JSON.stringify({grid:false, total:total});\n  var fresh = [];\n  var rows = grid.querySelectorAll('[role=\"row\"]');\n  for (var k = 0; k < rows.length; k++) {\n    var r = rows[k];\n    var idx = parseInt(r.getAttribute('aria-rowindex') || '0', 10);\n    var link = r.querySelector('a[href*=\"/track/\"]');\n    if (!idx || !link || s.rows[idx]) continue;\n    var title = txt(link.querySelector('div')) || txt(link);\n    var as = r.querySelectorAll('a[href*=\"/artist/\"]');\n    var artists = [];\n    for (var j = 0; j < as.length; j++) { var t = txt(as[j]); if (t && artists.indexOf(t) < 0) artists.push(t); }\n    var dur = null;\n    var cells = r.querySelectorAll('[role=\"gridcell\"]');\n    for (var c = cells.length - 1; c >= 0; c--) {\n      var mm = txt(cells[c]).match(/^(\\d+):(\\d\\d)$/);\n      if (mm) { dur = parseInt(mm[1], 10) * 60 + parseInt(mm[2], 10); break; }\n    }\n    s.rows[idx] = 1;\n    fresh.push({n: idx, t: title, a: artists, d: dur});\n  }\n  var sc = grid;\n  while (sc && sc !== document.body && sc !== document.documentElement) {\n    var st = window.getComputedStyle(sc);\n    if ((st.overflowY === 'auto' || st.overflowY === 'scroll') && sc.scrollHeight > sc.clientHeight + 10) break;\n    sc = sc.parentElement;\n  }\n  if (!sc || sc === document.body || sc === document.documentElement) {\n    sc = document.scrollingElement;\n    if (!sc || sc.scrollHeight <= sc.clientHeight + 10) return JSON.stringify({grid:true, scroller:false, rows:fresh, total:total});\n  }\n  var atEnd = sc.scrollTop + sc.clientHeight >= sc.scrollHeight - 4;\n  if (fresh.length === 0 && atEnd) s.idle++; else s.idle = 0;\n  var done = false;\n  if (s.idle >= 2) {\n    s.idle = 0;\n    s.sweep++;\n    if (s.sweep >= s.steps.length) done = true; else sc.scrollTop = 0;\n  } else {\n    sc.scrollTop = sc.scrollTop + Math.max(80, Math.floor(sc.clientHeight * s.steps[Math.min(s.sweep, s.steps.length - 1)]));\n  }\n  return JSON.stringify({grid:true, scroller:true, rows:fresh, total:total, endOfSweep: s.idle === 0 && atEnd, sweeps: s.sweep, done: done});\n})()\n", new cy4(dt0Var, b5));
                } catch (Throwable th) {
                    tg7Var2 = new tg7(th);
                }
                if (ug7.a(tg7Var2) != null && (dt0Var.p() instanceof mw5)) {
                    dt0Var.u(null);
                }
                Object objO = dt0Var.o();
                return objO == jm1Var ? jm1Var : objO;
            case 23:
                boolean z24 = this.j0;
                if (!z24) {
                    x32.R(obj);
                    this.j0 = true;
                    Object objN = ((rv0) obj2).n(this);
                    return objN == jm1Var ? jm1Var : objN;
                }
                if (z24) {
                    x32.R(obj);
                    return obj;
                }
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 24:
                boolean z25 = this.j0;
                if (!z25) {
                    x32.R(obj);
                    this.j0 = true;
                    if (s38.z0(3000L, this) == jm1Var) {
                        return jm1Var;
                    }
                } else {
                    if (!z25) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                }
                if (((if9) jf9.a.getValue()) != ((if9) obj2)) {
                    return tg7Var2;
                }
                jf9.a(null);
                return tg7Var2;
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
                us2 us2Var = new us2(((k35) obj2).d, new b7(b6, ek1Var, b3), b7);
                b7 b7Var = new b7(b6, ek1Var, (byte) 20);
                this.j0 = true;
                Object objV2 = y12.V(us2Var, b7Var, this);
                return objV2 == jm1Var ? jm1Var : objV2;
            case 26:
                boolean z27 = this.j0;
                if (!z27) {
                    x32.R(obj);
                    m6 m6VarO3 = m52.O(new bv4(b3));
                    b7 b7Var2 = new b7(b6, ek1Var, (byte) 21);
                    this.j0 = true;
                    if (y12.V(m6VarO3, b7Var2, this) == jm1Var) {
                        return jm1Var;
                    }
                } else {
                    if (!z27) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                }
                if (Build.VERSION.SDK_INT < 33) {
                    return tg7Var2;
                }
                ((MainActivity) obj2).A0.T("android.permission.POST_NOTIFICATIONS");
                return tg7Var2;
            case 27:
                v65 v65Var = (v65) obj2;
                boolean z28 = this.j0;
                if (z28) {
                    if (z28) {
                        x32.R(obj);
                        return tg7Var2;
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj);
                m6 m6VarO4 = m52.O(new il1(v65Var, (byte) 25));
                gb gbVar = new gb((Object) v65Var, ek1Var, (byte) 16);
                this.j0 = true;
                return k02.p(m6VarO4, gbVar, this) == jm1Var ? jm1Var : tg7Var2;
            case 28:
                boolean z29 = this.j0;
                if (z29) {
                    if (z29) {
                        x32.R(obj);
                        return obj;
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj);
                hg0 hg0Var = ((ln5) obj2).i;
                this.j0 = true;
                Object objG3 = r55.G(new vs4(hg0Var, ek1Var, (byte) 11), this);
                return objG3 == jm1Var ? jm1Var : objG3;
            default:
                boolean z30 = this.j0;
                if (!z30) {
                    x32.R(obj);
                    this.j0 = true;
                    ((r81) obj2).G(this);
                    return jm1Var;
                }
                if (z30) {
                    x32.R(obj);
                    return tg7Var2;
                }
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }
}
