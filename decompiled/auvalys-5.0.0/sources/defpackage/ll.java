package defpackage;

import android.hardware.camera2.CaptureRequest;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.ActionMode;
import android.view.View;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ll extends vt8 implements h13 {
    public final /* synthetic */ byte i0;
    public boolean j0;
    public final /* synthetic */ Object k0;
    public final /* synthetic */ Object l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ll(Object obj, Object obj2, ek1 ek1Var, byte b) {
        super(1, ek1Var);
        this.i0 = b;
        this.k0 = obj;
        this.l0 = obj2;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        Object obj2 = this.l0;
        Object obj3 = this.k0;
        ek1 ek1Var = (ek1) obj;
        switch (b) {
            case 0:
                return new ll((ml) obj3, (w39) obj2, ek1Var, (byte) 0).q(dj9Var);
            case 1:
                return new ll((qa0) obj3, (pa0) obj2, ek1Var, (byte) 1).q(dj9Var);
            case 2:
                return new ll((r61) obj3, (ArrayList) obj2, ek1Var, (byte) 2).q(dj9Var);
            case 3:
                return new ll((ks2) obj3, (ad7) obj2, ek1Var, (byte) 3).q(dj9Var);
            case 4:
                return new ll((bq) obj3, (nj6) obj2, ek1Var, (byte) 4).q(dj9Var);
            case 5:
                return new ll((bq) obj3, (bc) obj2, ek1Var, (byte) 5).q(dj9Var);
            case 6:
                return new ll((wp7) obj3, (ec) obj2, ek1Var, (byte) 6).q(dj9Var);
            case 7:
                return new ll((yp4) obj3, (h13) obj2, ek1Var, (byte) 7).q(dj9Var);
            case 8:
                return new ll((bq) obj3, (kj4) obj2, ek1Var, (byte) 8).q(dj9Var);
            case 9:
                return new ll((um) obj3, (zt5) obj2, ek1Var, (byte) 9).q(dj9Var);
            case DictionaryEntry.BASE_FORM /* 10 */:
                return new ll((bq) obj3, (oc9) obj2, ek1Var, (byte) 10).q(dj9Var);
            case DictionaryEntry.READING /* 11 */:
                return new ll((String) obj3, (String) obj2, ek1Var, (byte) 11).q(dj9Var);
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                return new ll((lj7) obj3, (h13) obj2, ek1Var, (byte) 12).q(dj9Var);
            case 13:
                return new ll((bq) obj3, (ArrayList) obj2, ek1Var, (byte) 13).q(dj9Var);
            case 14:
                return new ll((aj0) obj3, (qk7) obj2, ek1Var, (byte) 14).q(dj9Var);
            case 15:
                return new ll((bq) obj3, (byte[]) obj2, ek1Var, (byte) 15).q(dj9Var);
            case 16:
                return new ll((o09) obj3, (f09) obj2, ek1Var, (byte) 16).q(dj9Var);
            default:
                return new ll((am9) obj3, (List) obj2, ek1Var, (byte) 17).q(dj9Var);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [v98] */
    /* JADX WARN: Type inference failed for: r2v9, types: [android.os.Looper] */
    @Override // defpackage.t90
    public final Object q(Object obj) {
        jl jlVar;
        Handler handler;
        Object objA;
        Object objA2;
        Object objE1;
        Object objR;
        Object objB;
        Object objT0;
        byte b = 14;
        byte b2 = 15;
        byte b3 = 3;
        int i = 0;
        byte b4 = 1;
        dj9 dj9Var = null;
        boolean z = false;
        boolean z2 = false;
        boolean z3 = false;
        boolean z4 = false;
        switch (this.i0) {
            case 0:
                dj9 dj9Var2 = dj9.a;
                ml mlVar = (ml) this.k0;
                v98 v98VarMyLooper = mlVar.e;
                View view = mlVar.a;
                jm1 jm1Var = jm1.X;
                boolean z5 = this.j0;
                try {
                    if (!z5) {
                        x32.R(obj);
                        kl klVar = new kl();
                        w39 w39Var = (w39) this.l0;
                        jl jlVar2 = new jl(klVar, new hl(mlVar, w39Var, (byte) 0), new hl(mlVar, w39Var, (byte) 1), view);
                        h13 h13Var = mlVar.b;
                        if (h13Var != null && (jlVar = (jl) h13Var.b(jlVar2)) != null) {
                            jlVar2 = jlVar;
                        }
                        Looper looperMyLooper = Looper.myLooper();
                        Handler handler2 = view.getHandler();
                        if (looperMyLooper == (handler2 != null ? handler2.getLooper() : null)) {
                            ActionMode actionModeStartActionMode = view.startActionMode(new is2(jlVar2), 1);
                            if (actionModeStartActionMode != null) {
                                mlVar.h = actionModeStartActionMode;
                            }
                            return dj9Var2;
                        }
                        g0 g0Var = mlVar.i;
                        if (g0Var == null) {
                            g0Var = new g0(mlVar, jlVar2, klVar, b4);
                            mlVar.i = g0Var;
                        }
                        view.post(g0Var);
                        this.j0 = true;
                        Object objN = klVar.a.n(this);
                        if (objN != jm1Var) {
                            objN = dj9Var2;
                        }
                        if (objN == jm1Var) {
                            return jm1Var;
                        }
                    } else {
                        if (!z5) {
                            qi0.p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        x32.R(obj);
                    }
                    if (v98VarMyLooper != (handler != null ? handler.getLooper() : null)) {
                        Runnable x0Var = mlVar.j;
                        if (x0Var == null) {
                            x0Var = new x0(mlVar, b3);
                            mlVar.j = x0Var;
                        }
                        view.post(x0Var);
                    } else {
                        ActionMode actionMode = mlVar.h;
                        if (actionMode != null) {
                            actionMode.finish();
                        }
                    }
                    g0 g0Var2 = mlVar.i;
                    if (g0Var2 != null) {
                        view.removeCallbacks(g0Var2);
                    }
                    mlVar.h = null;
                    return dj9Var2;
                } finally {
                    v98VarMyLooper.a();
                    Looper looperMyLooper2 = Looper.myLooper();
                    Handler handler3 = view.getHandler();
                    if (looperMyLooper2 != (handler3 != null ? handler3.getLooper() : null)) {
                        Runnable x0Var2 = mlVar.j;
                        if (x0Var2 == null) {
                            x0Var2 = new x0(mlVar, b3);
                            mlVar.j = x0Var2;
                        }
                        view.post(x0Var2);
                    } else {
                        ActionMode actionMode2 = mlVar.h;
                        if (actionMode2 != null) {
                            actionMode2.finish();
                        }
                    }
                    g0 g0Var3 = mlVar.i;
                    if (g0Var3 != null) {
                        view.removeCallbacks(g0Var3);
                    }
                    mlVar.h = null;
                }
            case 1:
                dj9 dj9Var3 = dj9.a;
                pa0 pa0Var = (pa0) this.l0;
                e86 e86Var = ((qa0) this.k0).c;
                jm1 jm1Var2 = jm1.X;
                boolean z6 = this.j0;
                try {
                    if (!z6) {
                        x32.R(obj);
                        e86Var.setValue(pa0Var);
                        this.j0 = true;
                        Object objN2 = pa0Var.b.n(this);
                        if (objN2 != jm1Var2) {
                            objN2 = dj9Var3;
                        }
                        if (objN2 == jm1Var2) {
                            return jm1Var2;
                        }
                    } else {
                        if (!z6) {
                            qi0.p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        x32.R(obj);
                    }
                    e86Var.setValue(null);
                    dj9Var = dj9Var3;
                    return dj9Var;
                } catch (Throwable th) {
                    e86Var.setValue(dj9Var);
                    throw th;
                }
            case 2:
                dj9 dj9Var4 = dj9.a;
                jm1 jm1Var3 = jm1.X;
                boolean z7 = this.j0;
                if (!z7) {
                    x32.R(obj);
                    aj0 aj0Var = ((r61) this.k0).a;
                    ArrayList arrayList = (ArrayList) this.l0;
                    this.j0 = true;
                    g51 g51Var = (g51) aj0Var.Z;
                    Object objV = sd0.V(this, new p70(g51Var, arrayList, b), g51Var.a, false, true);
                    if (objV != jm1Var3) {
                        objV = dj9Var4;
                    }
                    if (objV != jm1Var3) {
                        objV = dj9Var4;
                    }
                    if (objV == jm1Var3) {
                        return jm1Var3;
                    }
                } else {
                    if (!z7) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                }
                return dj9Var4;
            case 3:
                ad7 ad7Var = (ad7) this.l0;
                jm1 jm1Var4 = jm1.X;
                boolean z8 = this.j0;
                if (!z8) {
                    x32.R(obj);
                    ks2 ks2Var = (ks2) this.k0;
                    ln0 ln0Var = sd0.k;
                    Object obj2 = ad7Var.X;
                    if (obj2 == ln0Var) {
                        obj2 = null;
                    }
                    this.j0 = true;
                    if (ks2Var.h(obj2, this) == jm1Var4) {
                        return jm1Var4;
                    }
                } else {
                    if (!z8) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                }
                ad7Var.X = null;
                return dj9.a;
            case 4:
                jm1 jm1Var5 = jm1.X;
                boolean z9 = this.j0;
                if (z9) {
                    if (z9) {
                        x32.R(obj);
                        return obj;
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj);
                aj0 aj0Var2 = ((bq) this.k0).f;
                String str = ((nj6) this.l0).a;
                this.j0 = true;
                Object objW0 = aj0Var2.W0(str, this);
                return objW0 == jm1Var5 ? jm1Var5 : objW0;
            case 5:
                jm1 jm1Var6 = jm1.X;
                boolean z10 = this.j0;
                if (z10) {
                    if (z10) {
                        x32.R(obj);
                        return obj;
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj);
                aj0 aj0Var3 = ((bq) this.k0).f;
                String str2 = ((bc) this.l0).a;
                this.j0 = true;
                Object objU = aj0Var3.U(str2, this);
                return objU == jm1Var6 ? jm1Var6 : objU;
            case 6:
                jm1 jm1Var7 = jm1.X;
                boolean z11 = this.j0;
                if (!z11) {
                    x32.R(obj);
                    zg5 zg5Var = zg5.a;
                    bq bqVar = ((wp7) this.k0).a;
                    String str3 = ((ec) this.l0).a;
                    this.j0 = true;
                    objA = zg5Var.a(bqVar, str3, this);
                    if (objA == jm1Var7) {
                        return jm1Var7;
                    }
                } else {
                    if (!z11) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                    objA = obj;
                }
                Iterable iterable = (Iterable) objA;
                ArrayList arrayList2 = new ArrayList(j81.r0(iterable, 10));
                Iterator it = iterable.iterator();
                while (it.hasNext()) {
                    arrayList2.add(n72.d0((xb8) it.next()));
                }
                return arrayList2;
            case 7:
                String str4 = ((yp4) this.k0).a;
                jm1 jm1Var8 = jm1.X;
                boolean z12 = this.j0;
                if (!z12) {
                    x32.R(obj);
                    sl4 sl4Var = sl4.a;
                    this.j0 = true;
                    objA2 = sl4Var.a(new k52(str4, b), this);
                    if (objA2 == jm1Var8) {
                        return jm1Var8;
                    }
                } else {
                    if (!z12) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                    objA2 = obj;
                }
                h13 h13Var2 = (h13) this.l0;
                if (((vr4) objA2) instanceof tr4) {
                    h13Var2.b(str4);
                }
                return objA2;
            case 8:
                jm1 jm1Var9 = jm1.X;
                boolean z13 = this.j0;
                if (!z13) {
                    x32.R(obj);
                    aj0 aj0Var4 = ((bq) this.k0).f;
                    kj4 kj4Var = (kj4) this.l0;
                    String str5 = kj4Var.d;
                    String str6 = kj4Var.c;
                    String str7 = kj4Var.b;
                    this.j0 = true;
                    objE1 = aj0.e1(aj0Var4, str5, str6, str7, this, 8);
                    if (objE1 == jm1Var9) {
                        return jm1Var9;
                    }
                } else {
                    if (!z13) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                    objE1 = obj;
                }
                return ((x17) objE1).a;
            case 9:
                jm1 jm1Var10 = jm1.X;
                boolean z14 = this.j0;
                if (!z14) {
                    x32.R(obj);
                    um umVar = (um) this.k0;
                    Float f = new Float(((zt5) this.l0).c.h());
                    li8 li8VarF0 = rw.f0(0.58f, 380.0f, null, 4);
                    this.j0 = true;
                    if (um.b(umVar, f, li8VarF0, null, null, this, 12) == jm1Var10) {
                        return jm1Var10;
                    }
                } else {
                    if (!z14) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                }
                return dj9.a;
            case DictionaryEntry.BASE_FORM /* 10 */:
                jm1 jm1Var11 = jm1.X;
                boolean z15 = this.j0;
                if (!z15) {
                    x32.R(obj);
                    s57 s57Var = s57.C0;
                    bq bqVar2 = (bq) this.k0;
                    oc9 oc9Var = (oc9) this.l0;
                    this.j0 = true;
                    objR = s57Var.R(bqVar2, oc9Var, this);
                    if (objR == jm1Var11) {
                        return jm1Var11;
                    }
                } else {
                    if (!z15) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                    objR = obj;
                }
                return r55.Y(objR);
            case DictionaryEntry.READING /* 11 */:
                dj9 dj9Var5 = dj9.a;
                jm1 jm1Var12 = jm1.X;
                boolean z16 = this.j0;
                if (!z16) {
                    x32.R(obj);
                    v2a v2aVar = sd0.s;
                    ek1 ek1Var = null;
                    v2a v2aVar2 = (v2aVar == null || !v2aVar.d()) ? null : v2aVar;
                    if (v2aVar2 != null) {
                        String str8 = (String) this.k0;
                        String string = rp8.D0((String) this.l0).toString();
                        this.j0 = true;
                        Object objE = v2aVar2.e(this, new j2a(v2aVar2, str8, string, ek1Var, (byte) 1), dj9Var5, "rename playlist");
                        if (objE != jm1Var12) {
                            objE = dj9Var5;
                        }
                        if (objE == jm1Var12) {
                            return jm1Var12;
                        }
                    }
                } else {
                    if (!z16) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                }
                return dj9Var5;
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                lj7 lj7Var = (lj7) this.k0;
                jm1 jm1Var13 = jm1.X;
                boolean z17 = this.j0;
                try {
                    if (!z17) {
                        x32.R(obj);
                        lj7Var.a();
                        lj7Var.a();
                        bz2 bz2VarS = lj7Var.f().S();
                        if (!bz2VarS.i0()) {
                            j9 j9Var = new j9(lj7Var.e(), z2 ? 1 : 0, b2);
                            Thread.interrupted();
                            yd5.K(new qd6((Object) j9Var, (ek1) (z ? 1 : 0), (byte) 23));
                        }
                        if (bz2VarS.X.isWriteAheadLoggingEnabled()) {
                            bz2VarS.j();
                        } else {
                            bz2VarS.d();
                        }
                        h13 h13Var3 = (h13) this.l0;
                        this.j0 = true;
                        objB = h13Var3.b(this);
                        if (objB == jm1Var13) {
                            return jm1Var13;
                        }
                    } else {
                        if (!z17) {
                            qi0.p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        x32.R(obj);
                        objB = obj;
                    }
                    lj7Var.f().S().y();
                    return objB;
                } finally {
                    lj7Var.f().S().l();
                    if (!lj7Var.j()) {
                        gu3 gu3VarE = lj7Var.e();
                        gu3VarE.b.h(gu3VarE.f, gu3VarE.g);
                    }
                }
            case 13:
                jm1 jm1Var14 = jm1.X;
                boolean z18 = this.j0;
                if (z18) {
                    if (z18) {
                        x32.R(obj);
                        return obj;
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj);
                bq bqVar3 = (bq) this.k0;
                ArrayList arrayList3 = (ArrayList) this.l0;
                this.j0 = true;
                if (arrayList3.isEmpty()) {
                    objT0 = ge2.X;
                } else {
                    vb8 vb8VarA = bqVar3.a().A();
                    HashSet hashSet = new HashSet();
                    ArrayList arrayList4 = new ArrayList();
                    int size = arrayList3.size();
                    while (i < size) {
                        Object obj3 = arrayList3.get(i);
                        i++;
                        if (hashSet.add(((oc9) obj3).a)) {
                            arrayList4.add(obj3);
                        }
                    }
                    objT0 = mj7.T0(bqVar3.a(), new sv(arrayList4, vb8VarA, z3 ? 1 : 0, (byte) 5), this);
                }
                return objT0 == jm1Var14 ? jm1Var14 : objT0;
            case 14:
                jm1 jm1Var15 = jm1.X;
                boolean z19 = this.j0;
                if (z19) {
                    if (z19) {
                        x32.R(obj);
                        return obj;
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj);
                aj0 aj0Var5 = (aj0) this.k0;
                qk7 qk7Var = (qk7) this.l0;
                String str9 = qk7Var.b;
                String str10 = qk7Var.c;
                this.j0 = true;
                Serializable serializableS1 = aj0Var5.s1(str9, str10, this);
                return serializableS1 == jm1Var15 ? jm1Var15 : serializableS1;
            case 15:
                jm1 jm1Var16 = jm1.X;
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
                ta8 ta8Var = ta8.a;
                bq bqVar4 = (bq) this.k0;
                byte[] bArr = (byte[]) this.l0;
                Pattern pattern = ig5.c;
                ig5 ig5VarV = k02.v("image/jpeg");
                int length = bArr.length;
                bArr.getClass();
                zn9.c(bArr.length, 0L, length);
                hf7 hf7Var = new hf7(ig5VarV, length, bArr);
                this.j0 = true;
                Object objD = ta8Var.d(bqVar4, "PUT", "/v1/users/me/avatar", hf7Var, true, null, this);
                return objD == jm1Var16 ? jm1Var16 : objD;
            case 16:
                jm1 jm1Var17 = jm1.X;
                boolean z21 = this.j0;
                if (!z21) {
                    x32.R(obj);
                    o09 o09Var = (o09) this.k0;
                    f09 f09Var = (f09) this.l0;
                    this.j0 = true;
                    if (o09Var.c(f09Var, this) == jm1Var17) {
                        return jm1Var17;
                    }
                } else {
                    if (!z21) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                }
                return dj9.a;
            default:
                am9 am9Var = (am9) this.k0;
                LinkedHashMap linkedHashMap = am9Var.k;
                List list = (List) this.l0;
                tl9 tl9Var = tl9.Y;
                jm1 jm1Var18 = jm1.X;
                boolean z22 = this.j0;
                if (z22) {
                    if (z22) {
                        x32.R(obj);
                        return obj;
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj);
                if (o32.P(3, "CXCP")) {
                    Log.d("CXCP", "UseCaseCameraRequestControlImpl#removeParametersAsync: [" + tl9Var + "] keys = " + list);
                }
                Object obj4 = linkedHashMap.get(tl9Var);
                Object obj5 = obj4;
                if (obj4 == null) {
                    wl9 wl9Var = new wl9(z4 ? 1 : 0, b2);
                    linkedHashMap.put(tl9Var, wl9Var);
                    obj5 = wl9Var;
                }
                wl9 wl9Var2 = (wl9) obj5;
                gm0 gm0Var = new gm0((byte) 0);
                gm0Var.b(wl9Var2.a.Y);
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    gm0Var.Y.z(st3.o((CaptureRequest.Key) it2.next()));
                }
                linkedHashMap.put(tl9Var, new wl9(gm0Var, q65.o0(wl9Var2.b), i81.w1(wl9Var2.c), wl9Var2.d));
                wl9 wl9VarJ = am9.j(am9Var.k);
                this.j0 = true;
                Object objM = am9Var.m(wl9VarJ, null, this);
                return objM == jm1Var18 ? jm1Var18 : objM;
        }
    }
}
