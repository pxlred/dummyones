package defpackage;

import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class wd3 extends vt8 implements v13 {
    public final /* synthetic */ byte i0;
    public final /* synthetic */ bq j0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ wd3(bq bqVar, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.i0 = b;
        this.j0 = bqVar;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        im1 im1Var = (im1) obj;
        ek1 ek1Var = (ek1) obj2;
        switch (b) {
            case 0:
                ((wd3) o(ek1Var, im1Var)).q(dj9Var);
                break;
            case 1:
                ((wd3) o(ek1Var, im1Var)).q(dj9Var);
                break;
            case 2:
                ((wd3) o(ek1Var, im1Var)).q(dj9Var);
                break;
            case 3:
                ((wd3) o(ek1Var, im1Var)).q(dj9Var);
                break;
            default:
                ((wd3) o(ek1Var, im1Var)).q(dj9Var);
                break;
        }
        return dj9Var;
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        switch (this.i0) {
            case 0:
                return new wd3(this.j0, ek1Var, (byte) 0);
            case 1:
                return new wd3(this.j0, ek1Var, (byte) 1);
            case 2:
                return new wd3(this.j0, ek1Var, (byte) 2);
            case 3:
                return new wd3(this.j0, ek1Var, (byte) 3);
            default:
                return new wd3(this.j0, ek1Var, (byte) 4);
        }
    }

    @Override // defpackage.t90
    public final Object q(Object obj) {
        ek1 ek1Var = null;
        switch (this.i0) {
            case 0:
                x32.R(obj);
                if (be3.e()) {
                    bq bqVar = this.j0;
                    ny0 ny0VarC = be3.c();
                    if (ny0VarC != null) {
                        be3.g(bqVar, ny0VarC, false);
                    }
                    be3.f(bqVar, jd3.Z);
                }
                break;
            case 1:
                x32.R(obj);
                e86 e86Var = be3.a;
                bq bqVar2 = this.j0;
                ny0 ny0VarC2 = be3.c();
                if (ny0VarC2 != null) {
                    be3.g(bqVar2, ny0VarC2, false);
                }
                be3.f(bqVar2, jd3.Z);
                break;
            case 2:
                x32.R(obj);
                e86 e86Var2 = be3.a;
                be3.k(this.j0);
                break;
            case 3:
                x32.R(obj);
                AtomicBoolean atomicBoolean = ae4.a;
                bq bqVar3 = this.j0;
                bqVar3.getClass();
                if (ae4.a.compareAndSet(false, true)) {
                    rr5.Y(bqVar3.b, null, null, new zd4(bqVar3, null), 3);
                }
                break;
            default:
                x32.R(obj);
                nl6 nl6Var = nl6.a;
                bq bqVar4 = this.j0;
                bqVar4.getClass();
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (jCurrentTimeMillis - nl6.g >= 60000) {
                    nl6.g = jCurrentTimeMillis;
                    rr5.Y(bqVar4.b, null, null, new gb((Object) bqVar4, ek1Var, (byte) 20), 3);
                }
                break;
        }
        return dj9.a;
    }
}
