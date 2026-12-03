package defpackage;

import android.hardware.camera2.CameraCaptureSession;
import android.util.Log;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class cm2 extends vt8 implements h13 {
    public final /* synthetic */ byte i0;
    public boolean j0;
    public final /* synthetic */ Object k0;
    public final /* synthetic */ Object l0;
    public final /* synthetic */ Object m0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cm2(String str, String str2, String str3, ek1 ek1Var) {
        super(1, ek1Var);
        this.i0 = (byte) 3;
        this.l0 = str;
        this.m0 = str2;
        this.k0 = str3;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        Object obj2 = this.m0;
        Object obj3 = this.l0;
        Object obj4 = this.k0;
        switch (b) {
            case 0:
                return new cm2((wp7) obj4, (String) obj3, (String) obj2, (ek1) obj, (byte) 0).q(dj9Var);
            case 1:
                return new cm2((bq) obj4, (oc9) obj3, (zq5) obj2, (ek1) obj, (byte) 1).q(dj9Var);
            case 2:
                return new cm2((r86) obj4, (ld9) obj3, (v13) obj2, (ek1) obj, (byte) 2).q(dj9Var);
            case 3:
                return new cm2((String) obj3, (String) obj2, (String) obj4, (ek1) obj).q(dj9Var);
            case 4:
                return new cm2((j27) obj4, (String) obj3, (a27) obj2, (ek1) obj, (byte) 4).q(dj9Var);
            case 5:
                return new cm2((am9) obj4, (Map) obj3, (vg1) obj2, (ek1) obj, (byte) 5).q(dj9Var);
            case 6:
                return new cm2((hm0) obj4, (am9) obj3, (Map) obj2, (ek1) obj, (byte) 6).q(dj9Var);
            default:
                return new cm2((v2a) obj4, (String) obj3, (ArrayList) obj2, (ek1) obj, (byte) 7).q(dj9Var);
        }
    }

    @Override // defpackage.t90
    public final Object q(Object obj) throws v4a {
        int i = 0;
        switch (this.i0) {
            case 0:
                jm1 jm1Var = jm1.X;
                boolean z = this.j0;
                if (z) {
                    if (z) {
                        x32.R(obj);
                        return obj;
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj);
                aj0 aj0Var = ((wp7) this.k0).a.f;
                String str = (String) this.l0;
                String str2 = (String) this.m0;
                this.j0 = true;
                Object objZ = aj0Var.Z(str, str2, this);
                return objZ == jm1Var ? jm1Var : objZ;
            case 1:
                jm1 jm1Var2 = jm1.X;
                boolean z2 = this.j0;
                if (!z2) {
                    x32.R(obj);
                    bq bqVar = (bq) this.k0;
                    oc9 oc9Var = (oc9) this.l0;
                    zq5 zq5Var = (zq5) this.m0;
                    this.j0 = true;
                    obj = kz7.C(bqVar, oc9Var, zq5Var, this);
                    if (obj == jm1Var2) {
                        return jm1Var2;
                    }
                } else {
                    if (!z2) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                }
                return r55.Y(obj);
            case 2:
                jm1 jm1Var3 = jm1.X;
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
                r86 r86Var = (r86) this.k0;
                ld9 ld9Var = (ld9) this.l0;
                v13 v13Var = (v13) this.m0;
                this.j0 = true;
                Object objE = r86Var.e(ld9Var, v13Var, this);
                return objE == jm1Var3 ? jm1Var3 : objE;
            case 3:
                dj9 dj9Var = dj9.a;
                jm1 jm1Var4 = jm1.X;
                boolean z4 = this.j0;
                if (!z4) {
                    x32.R(obj);
                    v2a v2aVar = sd0.s;
                    v2a v2aVar2 = (v2aVar == null || !v2aVar.d()) ? null : v2aVar;
                    if (v2aVar2 != null) {
                        String str3 = (String) this.l0;
                        String str4 = (String) this.m0;
                        String str5 = (String) this.k0;
                        this.j0 = true;
                        Object objE2 = v2aVar2.e(this, new f10((byte) 7, null, v2aVar2, str4, str5, str3), dj9Var, "move in playlist");
                        if (objE2 != jm1Var4) {
                            objE2 = dj9Var;
                        }
                        if (objE2 == jm1Var4) {
                            return jm1Var4;
                        }
                    }
                } else {
                    if (!z4) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                }
                return dj9Var;
            case 4:
                jm1 jm1Var5 = jm1.X;
                boolean z5 = this.j0;
                if (z5) {
                    if (z5) {
                        x32.R(obj);
                        return obj;
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj);
                aj0 aj0Var2 = ((j27) this.k0).b.f;
                String str6 = (String) this.l0;
                String str7 = ((z17) ((a27) this.m0)).e;
                this.j0 = true;
                Serializable serializableF1 = aj0Var2.f1(str6, str7, this);
                return serializableF1 == jm1Var5 ? jm1Var5 : serializableF1;
            case 5:
                jm1 jm1Var6 = jm1.X;
                boolean z6 = this.j0;
                if (z6) {
                    if (z6) {
                        x32.R(obj);
                        return obj;
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj);
                am9 am9Var = (am9) this.k0;
                tl9 tl9Var = tl9.Y;
                Map map = (Map) this.l0;
                vg1 vg1Var = (vg1) this.m0;
                this.j0 = true;
                ed1 ed1Var = am9.l;
                Object objL = am9Var.l(tl9Var, map, vg1Var, this);
                return objL == jm1Var6 ? jm1Var6 : objL;
            case 6:
                am9 am9Var2 = (am9) this.l0;
                hm0 hm0Var = (hm0) this.k0;
                jm1 jm1Var7 = jm1.X;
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
                if (o32.P(3, "CXCP")) {
                    Log.d("CXCP", "UseCaseCameraRequestControlImpl#updateCamera2ConfigAsync");
                }
                hm0 hm0Var2 = new hm0(hm0Var, (byte) 22);
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                CameraCaptureSession.CaptureCallback captureCallbackM = hm0.M(hm0Var2);
                if (captureCallbackM != null) {
                    List listY = r55.Y(new rr0(captureCallbackM));
                    a32 a32VarA = a32.a();
                    a32VarA.getClass();
                    xm0 xm0Var = new xm0();
                    Iterator it = listY.iterator();
                    while (it.hasNext()) {
                        xm0Var.a((ym0) it.next(), a32VarA);
                    }
                    linkedHashSet.add(xm0Var);
                }
                CameraCaptureSession.CaptureCallback captureCallbackN = hm0.N(hm0Var2);
                if (captureCallbackN != null) {
                    List listY2 = r55.Y(new rr0(captureCallbackN));
                    a32 a32VarA2 = a32.a();
                    a32VarA2.getClass();
                    xm0 xm0Var2 = new xm0();
                    Iterator it2 = listY2.iterator();
                    while (it2.hasNext()) {
                        xm0Var2.a((ym0) it2.next(), a32VarA2);
                    }
                    linkedHashSet.add(xm0Var2);
                }
                tf7 tf7Var = hm0Var.g(hm0.l0) ? new tf7(hm0Var2.L(-1)) : null;
                LinkedHashMap linkedHashMap = am9Var2.k;
                tl9 tl9Var2 = tl9.Z;
                ed1 ed1Var2 = am9.l;
                gm0 gm0Var = new gm0((byte) 0);
                gm0Var.b(hm0Var);
                linkedHashMap.put(tl9Var2, new wl9(gm0Var, new LinkedHashMap((Map) this.m0), linkedHashSet, tf7Var));
                wl9 wl9VarJ = am9.j(am9Var2.k);
                this.j0 = true;
                Object objM = am9Var2.m(wl9VarJ, null, this);
                return objM == jm1Var7 ? jm1Var7 : objM;
            default:
                jm1 jm1Var8 = jm1.X;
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
                v2a v2aVar3 = (v2a) this.k0;
                Map map2 = v2a.c;
                aj0 aj0Var3 = v2aVar3.a.f;
                String str8 = (String) this.l0;
                ArrayList arrayList = (ArrayList) this.m0;
                ArrayList arrayList2 = new ArrayList();
                int size = arrayList.size();
                while (i < size) {
                    Object obj2 = arrayList.get(i);
                    i++;
                    if (!xk1.c((String) obj2)) {
                        arrayList2.add(obj2);
                    }
                }
                this.j0 = true;
                Object objF0 = aj0Var3.f0(str8, "", arrayList2, this);
                return objF0 == jm1Var8 ? jm1Var8 : objF0;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ cm2(Object obj, Object obj2, Object obj3, ek1 ek1Var, byte b) {
        super(1, ek1Var);
        this.i0 = b;
        this.k0 = obj;
        this.l0 = obj2;
        this.m0 = obj3;
    }
}
