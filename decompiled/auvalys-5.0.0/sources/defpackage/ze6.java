package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class ze6 {
    public static final rb2 a = new rb2(new ou5(16), (byte) 1);

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void a(jc4 jc4Var, yb ybVar, fk1 fk1Var) {
        xe6 xe6Var;
        if (fk1Var instanceof xe6) {
            xe6Var = (xe6) fk1Var;
            int i = xe6Var.i0;
            if ((i & Integer.MIN_VALUE) != 0) {
                xe6Var.i0 = i - Integer.MIN_VALUE;
            } else {
                xe6Var = new xe6(fk1Var);
            }
        }
        Object obj = xe6Var.h0;
        int i2 = xe6Var.i0;
        if (i2 != 0) {
            if (i2 == 1) {
                throw wl1.d(obj);
            }
            qi0.p("call to 'resume' before 'invoke' with coroutine");
            return;
        }
        x32.R(obj);
        if (!jc4Var.X.r0) {
            qi0.n("establishTextInputSession called from an unattached node");
            return;
        }
        p46 p46VarB0 = eh9.B0(jc4Var);
        sb6 sb6Var = (sb6) eh9.A0(jc4Var).F0;
        sb6Var.getClass();
        if (tt3.H0(sb6Var, a) != null) {
            df5.b();
        } else {
            xe6Var.i0 = 1;
            b(p46VarB0, ybVar, xe6Var);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void b(p46 p46Var, v13 v13Var, fk1 fk1Var) {
        ye6 ye6Var;
        if (fk1Var instanceof ye6) {
            ye6Var = (ye6) fk1Var;
            int i = ye6Var.i0;
            if ((i & Integer.MIN_VALUE) != 0) {
                ye6Var.i0 = i - Integer.MIN_VALUE;
            } else {
                ye6Var = new ye6(fk1Var);
            }
        }
        Object obj = ye6Var.h0;
        int i2 = ye6Var.i0;
        if (i2 == 0) {
            x32.R(obj);
            ye6Var.i0 = 1;
            ((rg) p46Var).I(v13Var, ye6Var);
        } else {
            if (i2 == 1) {
                throw wl1.d(obj);
            }
            if (i2 == 2) {
                throw wl1.d(obj);
            }
            qi0.p("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
