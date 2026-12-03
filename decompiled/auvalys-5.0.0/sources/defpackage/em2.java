package defpackage;

import java.util.List;
import java.util.Set;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class em2 implements f13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ Object Y;
    public final /* synthetic */ Object Z;
    public final /* synthetic */ Object h0;

    public em2(f67 f67Var, String str, wp7 wp7Var) {
        this.X = (byte) 4;
        this.Z = f67Var;
        this.h0 = str;
        this.Y = wp7Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.f13
    public final Object a() {
        byte b = this.X;
        Object[] objArr = 0;
        dj9 dj9Var = dj9.a;
        Object obj = this.Y;
        Object obj2 = this.h0;
        Object obj3 = this.Z;
        switch (b) {
            case 0:
                wp7 wp7Var = (wp7) obj;
                ny3 ny3Var = wp7Var.c;
                th6 th6Var = wp7Var.b;
                sp5 sp5Var = (sp5) obj3;
                List list = (List) obj2;
                if (!(sp5Var instanceof oc9)) {
                    ny3Var.b.b(sp5Var);
                    break;
                } else {
                    fc5 fc5VarC = th6Var.c();
                    if (!tt3.o0(fc5VarC != null ? fc5VarC.a : null, ((oc9) sp5Var).a)) {
                        ny3Var.a.l(sp5Var, list);
                        break;
                    } else {
                        th6Var.u();
                        break;
                    }
                }
            case 1:
                ((de6) ((z83) obj)).a(0);
                zq5 zq5Var = (zq5) obj2;
                rb2 rb2Var = o47.a;
                zq5Var.setValue(kz7.t0((Set) zq5Var.getValue(), Integer.valueOf(((s27) obj3).a)));
                break;
            case 2:
                rr5.Y((im1) obj, null, null, new vs4((v13) obj3, (za7) obj2, objArr == true ? 1 : 0, (byte) 29), 3);
                break;
            case 3:
                ((h13) obj).b(v62.X((m38) obj3, (String) obj2));
                break;
            default:
                f67 f67Var = (f67) obj3;
                boolean zO0 = tt3.o0(f67Var.a.a, (String) obj2);
                th6 th6Var2 = ((wp7) obj).b;
                if (!zO0) {
                    th6Var2.l(f67Var.f);
                    break;
                } else {
                    th6Var2.u();
                    break;
                }
        }
        return dj9Var;
    }

    public /* synthetic */ em2(Object obj, Object obj2, Object obj3, byte b) {
        this.X = b;
        this.Y = obj;
        this.Z = obj2;
        this.h0 = obj3;
    }
}
