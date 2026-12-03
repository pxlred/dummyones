package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class s42 implements ks2 {
    public final /* synthetic */ byte X = 1;
    public final /* synthetic */ ks2 Y;
    public final /* synthetic */ ad7 Z;

    public s42(t42 t42Var, ad7 ad7Var, ks2 ks2Var) {
        this.Z = ad7Var;
        this.Y = ks2Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    @Override // defpackage.ks2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object h(Object obj, ek1 ek1Var) {
        r42 r42Var;
        xs2 xs2Var;
        byte b = this.X;
        ad7 ad7Var = this.Z;
        Object obj2 = dj9.a;
        ks2 ks2Var = this.Y;
        Object obj3 = jm1.X;
        switch (b) {
            case 0:
                if (ek1Var instanceof r42) {
                    r42Var = (r42) ek1Var;
                    int i = r42Var.j0;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        r42Var.j0 = i - Integer.MIN_VALUE;
                    } else {
                        r42Var = new r42(this, ek1Var);
                    }
                }
                Object obj4 = r42Var.h0;
                int i2 = r42Var.j0;
                if (i2 != 0) {
                    if (i2 == 1) {
                        x32.R(obj4);
                        return obj2;
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj4);
                Object obj5 = ad7Var.X;
                if (obj5 != sd0.k && tt3.o0(obj5, obj)) {
                    return obj2;
                }
                ad7Var.X = obj;
                r42Var.j0 = 1;
                return ks2Var.h(obj, r42Var) == obj3 ? obj3 : obj2;
            default:
                if (ek1Var instanceof xs2) {
                    xs2Var = (xs2) ek1Var;
                    int i3 = xs2Var.j0;
                    if ((i3 & Integer.MIN_VALUE) != 0) {
                        xs2Var.j0 = i3 - Integer.MIN_VALUE;
                    } else {
                        xs2Var = new xs2(this, ek1Var);
                    }
                }
                Object obj6 = xs2Var.h0;
                int i4 = xs2Var.j0;
                try {
                    if (i4 == 0) {
                        x32.R(obj6);
                        xs2Var.j0 = 1;
                        if (ks2Var.h(obj, xs2Var) == obj3) {
                            obj2 = obj3;
                        }
                    } else {
                        if (i4 != 1) {
                            qi0.p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        x32.R(obj6);
                    }
                    return obj2;
                } catch (Throwable th) {
                    ad7Var.X = th;
                    throw th;
                }
        }
    }

    public s42(ks2 ks2Var, ad7 ad7Var) {
        this.Y = ks2Var;
        this.Z = ad7Var;
    }
}
