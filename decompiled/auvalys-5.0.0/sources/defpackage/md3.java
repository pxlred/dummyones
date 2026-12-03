package defpackage;

import android.content.Context;
import android.widget.Toast;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class md3 extends vt8 implements v13 {
    public final /* synthetic */ byte i0;
    public final /* synthetic */ int j0;
    public final /* synthetic */ Object k0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public md3(int i, ek1 ek1Var, Object obj) {
        super(2, ek1Var);
        this.i0 = (byte) 0;
        this.j0 = i;
        this.k0 = obj;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        switch (b) {
            case 0:
                ((md3) o((ek1) obj2, (im1) obj)).q(dj9Var);
                break;
            case 1:
                ((md3) o((ek1) obj2, (kq7) obj)).q(dj9Var);
                break;
            case 2:
                ((md3) o((ek1) obj2, (kq7) obj)).q(dj9Var);
                break;
            case 3:
                ((md3) o((ek1) obj2, (im1) obj)).q(dj9Var);
                break;
            default:
                ((md3) o((ek1) obj2, (im1) obj)).q(dj9Var);
                break;
        }
        return dj9Var;
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        byte b = this.i0;
        Object obj2 = this.k0;
        int i = this.j0;
        switch (b) {
            case 0:
                return new md3(i, ek1Var, obj2);
            case 1:
                return new md3((byte) 1, i, ek1Var, (k94) obj2);
            case 2:
                return new md3((byte) 2, i, ek1Var, (wb4) obj2);
            case 3:
                return new md3((byte) 3, i, ek1Var, (Context) obj2);
            default:
                return new md3(i, (a86) obj2, ek1Var);
        }
    }

    @Override // defpackage.t90
    public final Object q(Object obj) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        int i = this.j0;
        Object obj2 = this.k0;
        switch (b) {
            case 0:
                x32.R(obj);
                if (i == be3.m) {
                    be3.i(be3.a(be3.d(), obj2));
                    break;
                }
                break;
            case 1:
                x32.R(obj);
                ((k94) obj2).k(i);
                break;
            case 2:
                x32.R(obj);
                ((wb4) obj2).m(i);
                break;
            case 3:
                x32.R(obj);
                Toast.makeText((Context) obj2, i, 0).show();
                break;
            default:
                x32.R(obj);
                a86 a86Var = (a86) obj2;
                if (Math.abs(a86Var.h() - i) >= 1.0f) {
                    a86Var.i(i);
                    break;
                }
                break;
        }
        return dj9Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ md3(byte b, int i, ek1 ek1Var, Object obj) {
        super(2, ek1Var);
        this.i0 = b;
        this.k0 = obj;
        this.j0 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public md3(int i, a86 a86Var, ek1 ek1Var) {
        super(2, ek1Var);
        this.i0 = (byte) 4;
        this.j0 = i;
        this.k0 = a86Var;
    }
}
