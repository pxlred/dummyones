package defpackage;

import android.app.Application;
import android.graphics.Bitmap;
import android.net.Uri;
import java.io.File;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class c01 extends vt8 implements v13 {
    public final /* synthetic */ byte i0 = 1;
    public boolean j0;
    public final /* synthetic */ long k0;
    public final /* synthetic */ long l0;
    public Object m0;
    public final /* synthetic */ Object n0;
    public final /* synthetic */ Object o0;
    public final /* synthetic */ Object p0;
    public final /* synthetic */ Object q0;
    public final /* synthetic */ Object r0;
    public final /* synthetic */ Object s0;
    public final /* synthetic */ Object t0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c01(it6 it6Var, cs6 cs6Var, long j, long j2, Bitmap bitmap, ad7 ad7Var, File file, br1 br1Var, hc6 hc6Var, z66 z66Var, ek1 ek1Var) {
        super(2, ek1Var);
        this.m0 = it6Var;
        this.n0 = cs6Var;
        this.k0 = j;
        this.l0 = j2;
        this.o0 = bitmap;
        this.p0 = ad7Var;
        this.q0 = file;
        this.r0 = br1Var;
        this.s0 = hc6Var;
        this.t0 = z66Var;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        im1 im1Var = (im1) obj;
        ek1 ek1Var = (ek1) obj2;
        switch (b) {
        }
        return ((c01) o(ek1Var, im1Var)).q(dj9Var);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        byte b = this.i0;
        Object obj2 = this.t0;
        Object obj3 = this.s0;
        Object obj4 = this.r0;
        Object obj5 = this.q0;
        Object obj6 = this.p0;
        Object obj7 = this.o0;
        Object obj8 = this.n0;
        switch (b) {
            case 0:
                return new c01((zq5) obj8, (zq5) obj7, (v05) obj4, this.k0, this.l0, (r02) obj3, (String[]) obj2, (zq5) obj6, (zq5) obj5, ek1Var);
            default:
                return new c01((it6) this.m0, (cs6) obj8, this.k0, this.l0, (Bitmap) obj7, (ad7) obj6, (File) obj5, (br1) obj4, (hc6) obj3, (z66) obj2, ek1Var);
        }
    }

    @Override // defpackage.t90
    public final Object q(Object obj) throws Throwable {
        zq5 zq5Var;
        Object objX0;
        zq5 zq5Var2;
        byte b = this.i0;
        Object obj2 = this.t0;
        Object obj3 = this.s0;
        Object obj4 = this.r0;
        Object obj5 = this.q0;
        Object obj6 = this.p0;
        Object obj7 = this.o0;
        jm1 jm1Var = jm1.X;
        Object obj8 = this.n0;
        g76 g76Var = null;
        switch (b) {
            case 0:
                boolean z = this.j0;
                if (!z) {
                    x32.R(obj);
                    ty0 ty0Var = (ty0) ((zq5) obj7).getValue();
                    zq5Var = (zq5) obj8;
                    if (ty0Var != null) {
                        px1 px1Var = w32.a;
                        b01 b01Var = new b01((v05) obj4, ty0Var, this.k0, this.l0, (r02) obj3, (String[]) obj2, (zq5) obj6, (zq5) obj5, null);
                        this.m0 = zq5Var;
                        this.j0 = true;
                        objX0 = rr5.x0(px1Var, b01Var, this);
                        if (objX0 == jm1Var) {
                            return jm1Var;
                        }
                        zq5Var2 = zq5Var;
                    }
                    zq5Var.setValue(g76Var);
                    return dj9.a;
                }
                if (!z) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                zq5Var2 = (zq5) this.m0;
                x32.R(obj);
                objX0 = obj;
                g76Var = (g76) objX0;
                zq5Var = zq5Var2;
                zq5Var.setValue(g76Var);
                return dj9.a;
            default:
                cs6 cs6Var = (cs6) obj8;
                it6 it6Var = (it6) this.m0;
                boolean z2 = this.j0;
                if (z2) {
                    if (z2) {
                        x32.R(obj);
                        return obj;
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj);
                iq9 iq9Var = iq9.a;
                Application application = it6Var.b;
                Uri uri = Uri.parse(cs6Var.a);
                uri.getClass();
                int i = cs6Var.c;
                int i2 = cs6Var.d;
                List list = cp6.a;
                long j = this.k0;
                dt6 dt6Var = new dt6((z66) obj2, (byte) 0);
                this.j0 = true;
                Object objC = iq9Var.c(application, uri, i, i2, j, this.l0, Math.min(400L, Math.max(0L, j)), (Bitmap) obj7, (Bitmap) ((ad7) obj6).X, (File) obj5, it6Var.x(), (br1) obj4, (hc6) obj3, dt6Var, this);
                return objC == jm1Var ? jm1Var : objC;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c01(zq5 zq5Var, zq5 zq5Var2, v05 v05Var, long j, long j2, r02 r02Var, String[] strArr, zq5 zq5Var3, zq5 zq5Var4, ek1 ek1Var) {
        super(2, ek1Var);
        this.n0 = zq5Var;
        this.o0 = zq5Var2;
        this.r0 = v05Var;
        this.k0 = j;
        this.l0 = j2;
        this.s0 = r02Var;
        this.t0 = strArr;
        this.p0 = zq5Var3;
        this.q0 = zq5Var4;
    }
}
