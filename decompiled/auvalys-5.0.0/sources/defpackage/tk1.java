package defpackage;

import android.graphics.Bitmap;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class tk1 implements PointerInputEventHandler {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public tk1(im1 im1Var, um umVar, f13 f13Var, a86 a86Var) {
        this.b = im1Var;
        this.c = umVar;
        this.d = f13Var;
        this.e = a86Var;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(vn6 vn6Var, ek1 ek1Var) {
        byte b = this.a;
        byte b2 = 0;
        jm1 jm1Var = jm1.X;
        Object obj = this.c;
        Object obj2 = this.e;
        Object obj3 = this.b;
        Object obj4 = this.d;
        dj9 dj9Var = dj9.a;
        switch (b) {
            case 0:
                xc7 xc7Var = new xc7();
                zq5 zq5Var = (zq5) obj3;
                Object objU = kz7.U(vn6Var, new p70((Object) xc7Var, (Object) zq5Var, (byte) 16), new qh((Object) xc7Var, obj2, (Object) zq5Var, obj, obj4, (byte) 4), new za0(zq5Var, (byte) 17), new sk1(xc7Var, (byte) 0), ek1Var);
                return objU == jm1Var ? objU : dj9Var;
            case 1:
                Object objK = n72.k(vn6Var, new od9(new e03((Bitmap) obj, (a86) obj4, (zq5) obj3, (a86) obj2, (byte) 1), null), ek1Var);
                if (objK != jm1Var) {
                    objK = dj9Var;
                }
                return objK == jm1Var ? objK : dj9Var;
            case 2:
                im1 im1Var = (im1) obj3;
                um umVar = (um) obj;
                a86 a86Var = (a86) obj2;
                Object objU2 = kz7.U(vn6Var, new o22((byte) 14), new ii6((Object) im1Var, (Object) umVar, obj4, (Object) a86Var, (byte) 11), new kc1(im1Var, umVar, (byte) 3), new oc8(im1Var, umVar, a86Var, b2), ek1Var);
                return objU2 == jm1Var ? objU2 : dj9Var;
            default:
                q59 q59Var = new q59((im1) obj4, (zq5) obj3, (aq5) obj2, null);
                xq7 xq7Var = new xq7((zq5) obj, (byte) 25);
                a92 a92Var = ly8.a;
                Object objG = r55.G(new cj((Object) vn6Var, (Object) q59Var, (Object) xq7Var, (Object) new ev6(vn6Var), (ek1) null, (byte) 27), ek1Var);
                if (objG != jm1Var) {
                    objG = dj9Var;
                }
                return objG == jm1Var ? objG : dj9Var;
        }
    }

    public tk1(im1 im1Var, zq5 zq5Var, aq5 aq5Var, zq5 zq5Var2) {
        this.d = im1Var;
        this.b = zq5Var;
        this.e = aq5Var;
        this.c = zq5Var2;
    }

    public tk1(zq5 zq5Var, z83 z83Var, zq5 zq5Var2, zq5 zq5Var3) {
        this.b = zq5Var;
        this.e = z83Var;
        this.c = zq5Var2;
        this.d = zq5Var3;
    }

    public tk1(Bitmap bitmap, a86 a86Var, zq5 zq5Var, a86 a86Var2) {
        this.c = bitmap;
        this.d = a86Var;
        this.b = zq5Var;
        this.e = a86Var2;
    }
}
