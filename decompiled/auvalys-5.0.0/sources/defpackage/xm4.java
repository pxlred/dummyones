package defpackage;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class xm4 implements PointerInputEventHandler {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ float b;
    public final /* synthetic */ float c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public xm4(um umVar, float f, float f2, f13 f13Var, im1 im1Var) {
        this.d = umVar;
        this.b = f;
        this.c = f2;
        this.e = f13Var;
        this.f = im1Var;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(vn6 vn6Var, ek1 ek1Var) {
        byte b = this.a;
        dj9 dj9Var = dj9.a;
        jm1 jm1Var = jm1.X;
        Object obj = this.f;
        Object obj2 = this.e;
        Object obj3 = this.d;
        switch (b) {
            case 0:
                Object objG = r55.G(new wm4(vn6Var, (eu8) obj3, (zq5) obj2, this.b, this.c, (z83) obj, null), ek1Var);
                return objG == jm1Var ? objG : dj9Var;
            default:
                final ad7 ad7Var = new ad7();
                ad7Var.X = new jp9();
                eg egVar = new eg(ad7Var, (byte) 3);
                final um umVar = (um) obj3;
                final f13 f13Var = (f13) obj2;
                final im1 im1Var = (im1) obj;
                final float f = this.b;
                final float f2 = this.c;
                Object objW = kz7.W(vn6Var, egVar, new f13() { // from class: kx4
                    @Override // defpackage.f13
                    public final Object a() {
                        float fC = gp9.c(((jp9) ad7Var.X).b());
                        um umVar2 = umVar;
                        if ((-((Number) umVar2.e()).floatValue()) >= f || (fC < -1600.0f && (-((Number) umVar2.e()).floatValue()) > f2)) {
                            f13Var.a();
                        }
                        rr5.Y(im1Var, null, null, new o60(umVar2, null, (byte) 14), 3);
                        return dj9.a;
                    }
                }, new kc1(im1Var, umVar, (byte) 1), new fc3(ad7Var, umVar, f, im1Var), ek1Var);
                return objW == jm1Var ? objW : dj9Var;
        }
    }

    public xm4(eu8 eu8Var, zq5 zq5Var, float f, float f2, z83 z83Var) {
        this.d = eu8Var;
        this.e = zq5Var;
        this.b = f;
        this.c = f2;
        this.f = z83Var;
    }
}
