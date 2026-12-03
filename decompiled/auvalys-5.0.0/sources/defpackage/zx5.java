package defpackage;

import android.content.Context;
import android.net.Uri;
import java.io.File;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class zx5 implements bt3 {
    public final Context a;

    public zx5(Context context) {
        this.a = context;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.bt3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(r77 r77Var, ek1 ek1Var) {
        yx5 yx5Var;
        String string;
        if (ek1Var instanceof yx5) {
            yx5Var = (yx5) ek1Var;
            int i = yx5Var.k0;
            if ((i & Integer.MIN_VALUE) != 0) {
                yx5Var.k0 = i - Integer.MIN_VALUE;
            } else {
                yx5Var = new yx5(this, (fk1) ek1Var);
            }
        }
        Object objH = yx5Var.i0;
        int i2 = yx5Var.k0;
        jm1 jm1Var = jm1.X;
        if (i2 == 0) {
            x32.R(objH);
            yx5Var.h0 = r77Var;
            yx5Var.k0 = 1;
            objH = r77Var.h(yx5Var);
            if (objH != jm1Var) {
            }
        }
        if (i2 != 1) {
            if (i2 == 2) {
                x32.R(objH);
                return objH;
            }
            qi0.p("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        r77Var = yx5Var.h0;
        x32.R(objH);
        cl3 cl3Var = (cl3) objH;
        if (!(cl3Var instanceof pi2)) {
            return cl3Var;
        }
        Object obj = ((yk3) r77Var.h0).b;
        if (obj instanceof String) {
            string = (String) obj;
        } else {
            if (!(obj instanceof Uri)) {
                if (obj instanceof el9) {
                    string = ((el9) obj).a;
                }
                return cl3Var;
            }
            string = ((Uri) obj).toString();
            string.getClass();
        }
        cy5 cy5Var = cy5.a;
        File fileC = cy5.c(this.a, string);
        if (fileC != null) {
            vk3 vk3VarA = yk3.a((yk3) r77Var.h0);
            vk3VarA.c = fileC;
            yk3 yk3VarA = vk3VarA.a();
            int i3 = r77Var.X;
            if (i3 > 0) {
                r77Var.d(yk3VarA, (bt3) ((List) r77Var.i0).get(i3 - 1));
            }
            r77 r77VarE = r77.e(r77Var, 0, yk3VarA, null, 5);
            yx5Var.h0 = null;
            yx5Var.k0 = 2;
            Object objH2 = r77VarE.h(yx5Var);
            return objH2 == jm1Var ? jm1Var : objH2;
        }
        return cl3Var;
    }
}
