package defpackage;

import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class l04 extends vt8 implements v13 {
    public final /* synthetic */ byte i0;
    public boolean j0;
    public final /* synthetic */ bq k0;
    public final /* synthetic */ String l0;
    public final /* synthetic */ zq5 m0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ l04(bq bqVar, String str, zq5 zq5Var, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.i0 = b;
        this.k0 = bqVar;
        this.l0 = str;
        this.m0 = zq5Var;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        im1 im1Var = (im1) obj;
        ek1 ek1Var = (ek1) obj2;
        switch (b) {
        }
        return ((l04) o(ek1Var, im1Var)).q(dj9Var);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        switch (this.i0) {
            case 0:
                return new l04(this.k0, this.l0, this.m0, ek1Var, (byte) 0);
            default:
                return new l04(this.k0, this.l0, this.m0, ek1Var, (byte) 1);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0075  */
    @Override // defpackage.t90
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object q(Object obj) {
        Object dx6Var;
        byte b = this.i0;
        String str = this.l0;
        bq bqVar = this.k0;
        jm1 jm1Var = jm1.X;
        zq5 zq5Var = this.m0;
        switch (b) {
            case 0:
                boolean z = this.j0;
                if (!z) {
                    x32.R(obj);
                    this.j0 = true;
                    Object objT = kz7.t(bqVar, str, zq5Var, this);
                    return objT == jm1Var ? jm1Var : objT;
                }
                if (z) {
                    x32.R(obj);
                    return obj;
                }
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            default:
                boolean z2 = this.j0;
                try {
                    if (!z2) {
                        x32.R(obj);
                        fk7 fk7Var = k07.a;
                        if (!(((hx6) zq5Var.getValue()) instanceof fx6)) {
                            zq5Var.setValue(ex6.a);
                        }
                        sw6 sw6Var = sw6.a;
                        this.j0 = true;
                        obj = sw6Var.c(bqVar, str, this);
                        if (obj == jm1Var) {
                            return jm1Var;
                        }
                    } else {
                        if (!z2) {
                            qi0.p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        x32.R(obj);
                    }
                    dx6Var = new fx6((h07) obj);
                } catch (CancellationException e) {
                    throw e;
                } catch (va8 e2) {
                    gb8 gb8Var = e2.X;
                    int iOrdinal = gb8Var.ordinal();
                    dx6Var = (iOrdinal == 2 || iOrdinal == 4 || iOrdinal == 5) ? gx6.a : new dx6(ua8.b(gb8Var));
                }
                if (!(dx6Var instanceof fx6)) {
                    fk7 fk7Var2 = k07.a;
                    if (!(((hx6) zq5Var.getValue()) instanceof fx6)) {
                        fk7 fk7Var3 = k07.a;
                        zq5Var.setValue(dx6Var);
                    }
                }
                return dj9.a;
        }
    }
}
