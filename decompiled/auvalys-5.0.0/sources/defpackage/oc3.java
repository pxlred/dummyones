package defpackage;

import android.graphics.Bitmap;
import java.util.ArrayList;
import java.util.Collection;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class oc3 extends vt8 implements v13 {
    public final /* synthetic */ byte i0 = 1;
    public byte j0;
    public final /* synthetic */ boolean k0;
    public Object l0;
    public Object m0;
    public final /* synthetic */ Object n0;
    public final /* synthetic */ Object o0;
    public final /* synthetic */ Object p0;
    public final /* synthetic */ Object q0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oc3(ew3 ew3Var, tw3 tw3Var, tw3 tw3Var2, zq5 zq5Var, Bitmap bitmap, uw3 uw3Var, boolean z, ek1 ek1Var) {
        super(2, ek1Var);
        this.l0 = ew3Var;
        this.m0 = tw3Var;
        this.n0 = tw3Var2;
        this.o0 = zq5Var;
        this.p0 = bitmap;
        this.q0 = uw3Var;
        this.k0 = z;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        im1 im1Var = (im1) obj;
        ek1 ek1Var = (ek1) obj2;
        switch (b) {
        }
        return ((oc3) o(ek1Var, im1Var)).q(dj9Var);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        byte b = this.i0;
        Object obj2 = this.q0;
        Object obj3 = this.o0;
        Object obj4 = this.n0;
        Object obj5 = this.p0;
        switch (b) {
            case 0:
                return new oc3((r81) obj3, (xb8) obj5, (bq) obj4, (id3) obj2, this.k0, ek1Var);
            case 1:
                return new oc3((ew3) this.l0, (tw3) this.m0, (tw3) obj4, (zq5) obj3, (Bitmap) obj5, (uw3) obj2, this.k0, ek1Var);
            default:
                return new oc3(this.k0, (bq) this.m0, (xb8) obj5, (zq5) obj4, (zq5) obj3, (zq5) obj2, ek1Var);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0081, code lost:
    
        if (r1 == r9) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00f9, code lost:
    
        if (r1 == r9) goto L40;
     */
    /* JADX WARN: Removed duplicated region for block: B:128:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:129:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01ef  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0216  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0218  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x022a  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x022c  */
    @Override // defpackage.t90
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object q(Object obj) {
        Boolean bool;
        bd3 bd3Var;
        bq bqVar;
        Object objV;
        Object obj2;
        Object objH;
        Object objV2;
        Object objX0;
        xb8 xb8Var;
        zq5 zq5Var;
        Object objX02;
        byte b = this.i0;
        int i = 0;
        boolean z = this.k0;
        dj9 dj9Var = dj9.a;
        Object obj3 = this.q0;
        Object obj4 = this.o0;
        Object obj5 = this.n0;
        jm1 jm1Var = jm1.X;
        Object obj6 = this.p0;
        ek1 ek1Var = null;
        switch (b) {
            case 0:
                id3 id3Var = (id3) obj3;
                xb8 xb8Var2 = (xb8) obj6;
                byte b2 = this.j0;
                byte b3 = 5;
                try {
                } catch (CancellationException e) {
                    throw e;
                } catch (Exception e2) {
                    fo0.B("home: ", e2.getClass().getSimpleName(), ": ", e2.getMessage(), "Auvalys");
                    bool = null;
                }
                if (b2 == 0) {
                    x32.R(obj);
                    String str = xb8Var2.a;
                    this.j0 = (byte) 1;
                    objV2 = sd0.V(this, new k52(str, (byte) 6), id3Var.a, true, false);
                    if (objV2 == jm1Var) {
                        return jm1Var;
                    }
                } else if (b2 == 1) {
                    x32.R(obj);
                    objV2 = obj;
                } else if (b2 == 2) {
                    x32.R(obj);
                    bd3Var = bd3.a;
                    bqVar = (bq) obj5;
                    String str2 = xb8Var2.a;
                    this.l0 = bd3Var;
                    this.m0 = bqVar;
                    this.j0 = (byte) 3;
                    objV = sd0.V(this, new k52(str2, b3), id3Var.a, true, false);
                    if (objV == jm1Var) {
                        return jm1Var;
                    }
                    obj2 = null;
                    this.l0 = null;
                    this.m0 = null;
                    this.j0 = (byte) 4;
                    bd3 bd3Var2 = bd3.a;
                    objH = bd3Var.h(bqVar, (Collection) objV, this);
                    if (objH == jm1Var) {
                    }
                    ArrayList arrayList = new ArrayList();
                    while (r0.hasNext()) {
                    }
                    x57 x57Var = y57.X;
                    xb8 xb8Var3 = (xb8) (!arrayList.isEmpty() ? obj2 : arrayList.get(y57.Y.e(arrayList.size())));
                    if (xb8Var3 != null) {
                    }
                } else {
                    if (b2 != 3) {
                        if (b2 != 4) {
                            qi0.p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        x32.R(obj);
                        objH = obj;
                        obj2 = null;
                        ArrayList arrayList2 = new ArrayList();
                        for (Object obj7 : (Iterable) objH) {
                            xb8 xb8Var4 = (xb8) obj7;
                            if (!xb8Var4.i && (!z || !xb8Var4.j)) {
                                if (!tt3.o0(xb8Var4.a, xb8Var2.a)) {
                                    arrayList2.add(obj7);
                                }
                            }
                        }
                        x57 x57Var2 = y57.X;
                        xb8 xb8Var32 = (xb8) (!arrayList2.isEmpty() ? obj2 : arrayList2.get(y57.Y.e(arrayList2.size())));
                        return xb8Var32 != null ? obj2 : new kz2(xk1.k(xb8Var32), xk1.k(xb8Var2), y57.Y.e(5), xb8Var32.m);
                    }
                    bqVar = (bq) this.m0;
                    bd3Var = (bd3) this.l0;
                    x32.R(obj);
                    objV = obj;
                    obj2 = null;
                    this.l0 = null;
                    this.m0 = null;
                    this.j0 = (byte) 4;
                    bd3 bd3Var22 = bd3.a;
                    objH = bd3Var.h(bqVar, (Collection) objV, this);
                    if (objH == jm1Var) {
                        return jm1Var;
                    }
                    ArrayList arrayList22 = new ArrayList();
                    while (r0.hasNext()) {
                    }
                    x57 x57Var22 = y57.X;
                    xb8 xb8Var322 = (xb8) (!arrayList22.isEmpty() ? obj2 : arrayList22.get(y57.Y.e(arrayList22.size())));
                    if (xb8Var322 != null) {
                    }
                }
                bool = (Boolean) objV2;
                bool.getClass();
                if (!tt3.o0(bool, Boolean.TRUE)) {
                    pz1 pz1VarJ = ((r81) obj4).J(xb8Var2.a);
                    this.j0 = (byte) 2;
                    if (pz1VarJ.h0(this) == jm1Var) {
                        return jm1Var;
                    }
                }
                bd3Var = bd3.a;
                bqVar = (bq) obj5;
                String str22 = xb8Var2.a;
                this.l0 = bd3Var;
                this.m0 = bqVar;
                this.j0 = (byte) 3;
                objV = sd0.V(this, new k52(str22, b3), id3Var.a, true, false);
                if (objV == jm1Var) {
                }
                obj2 = null;
                this.l0 = null;
                this.m0 = null;
                this.j0 = (byte) 4;
                bd3 bd3Var222 = bd3.a;
                objH = bd3Var.h(bqVar, (Collection) objV, this);
                if (objH == jm1Var) {
                }
                ArrayList arrayList222 = new ArrayList();
                while (r0.hasNext()) {
                }
                x57 x57Var222 = y57.X;
                xb8 xb8Var3222 = (xb8) (!arrayList222.isEmpty() ? obj2 : arrayList222.get(y57.Y.e(arrayList222.size())));
                if (xb8Var3222 != null) {
                }
                break;
            case 1:
                zq5 zq5Var2 = (zq5) obj4;
                tw3 tw3Var = (tw3) obj5;
                tw3 tw3Var2 = (tw3) this.m0;
                byte b4 = this.j0;
                if (b4 == 0) {
                    x32.R(obj);
                    if (((ew3) this.l0).b == ly3.i0) {
                        this.j0 = (byte) 1;
                        if (s38.z0(90L, this) != jm1Var) {
                        }
                        return jm1Var;
                    }
                    tw3[] tw3VarArr = {tw3Var2, tw3Var};
                    while (i < 2) {
                        tw3 tw3Var3 = tw3VarArr[i];
                        tw3Var3.k = null;
                        tw3Var3.l = null;
                        i++;
                    }
                    ArrayList arrayList3 = ky3.a;
                    zq5Var2.setValue(null);
                    return dj9Var;
                }
                if (b4 != 1) {
                    if (b4 != 2) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                    objX0 = obj;
                    fk4 fk4Var = (fk4) objX0;
                    if (fk4Var == null) {
                        return dj9Var;
                    }
                    tw3[] tw3VarArr2 = {tw3Var2, tw3Var};
                    while (i < 2) {
                        tw3 tw3Var4 = tw3VarArr2[i];
                        tw3Var4.k = fk4Var.a;
                        tw3Var4.l = fk4Var.b;
                        tw3Var4.o = 1.0f;
                        i++;
                    }
                    Boolean boolValueOf = Boolean.valueOf(fk4Var.c);
                    ArrayList arrayList4 = ky3.a;
                    zq5Var2.setValue(boolValueOf);
                    return dj9Var;
                }
                x32.R(obj);
                px1 px1Var = w32.a;
                lw3 lw3Var = new lw3((Bitmap) obj6, (uw3) obj3, (ew3) this.l0, this.k0, null, (byte) 1);
                this.j0 = (byte) 2;
                objX0 = rr5.x0(px1Var, lw3Var, this);
                break;
            default:
                xb8 xb8Var5 = (xb8) obj6;
                byte b5 = this.j0;
                if (b5 == 0) {
                    x32.R(obj);
                    if (z) {
                        return dj9Var;
                    }
                    px1 px1Var2 = w32.a;
                    mw1 mw1Var = mw1.Z;
                    bn bnVar = new bn(this.m0, (Object) xb8Var5, (zq5) obj5, (zq5) obj4, (ek1) null, (byte) 7);
                    xb8Var = xb8Var5;
                    this.j0 = (byte) 1;
                    if (rr5.x0(mw1Var, bnVar, this) != jm1Var) {
                    }
                    return jm1Var;
                }
                if (b5 != 1) {
                    if (b5 != 2) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    zq5Var = (zq5) this.l0;
                    x32.R(obj);
                    objX02 = obj;
                    zq5Var.setValue((hg9) objX02);
                    return dj9Var;
                }
                x32.R(obj);
                xb8Var = xb8Var5;
                zq5Var = (zq5) obj3;
                px1 px1Var3 = w32.a;
                mw1 mw1Var2 = mw1.Z;
                as asVar = new as(xb8Var, (bq) this.m0, ek1Var, (byte) 21);
                this.l0 = zq5Var;
                this.j0 = (byte) 2;
                objX02 = rr5.x0(mw1Var2, asVar, this);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oc3(r81 r81Var, xb8 xb8Var, bq bqVar, id3 id3Var, boolean z, ek1 ek1Var) {
        super(2, ek1Var);
        this.o0 = r81Var;
        this.p0 = xb8Var;
        this.n0 = bqVar;
        this.q0 = id3Var;
        this.k0 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oc3(boolean z, bq bqVar, xb8 xb8Var, zq5 zq5Var, zq5 zq5Var2, zq5 zq5Var3, ek1 ek1Var) {
        super(2, ek1Var);
        this.k0 = z;
        this.m0 = bqVar;
        this.p0 = xb8Var;
        this.n0 = zq5Var;
        this.o0 = zq5Var2;
        this.q0 = zq5Var3;
    }
}
