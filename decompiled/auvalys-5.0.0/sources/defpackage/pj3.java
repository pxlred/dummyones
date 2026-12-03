package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Objects;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class pj3 implements jy7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ pj3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // defpackage.jy7
    public final void a(ly7 ly7Var) {
        byte b = this.a;
        int i = 0;
        Object obj = this.b;
        switch (b) {
            case 0:
                tj3 tj3Var = (tj3) obj;
                if (tj3Var.d() != null) {
                    yx8 yx8Var = tj3Var.B;
                    yx8Var.getClass();
                    kl8.h();
                    yx8Var.h0 = true;
                    tj3Var.G(true);
                    String strF = tj3Var.f();
                    uj3 uj3Var = (uj3) tj3Var.h;
                    z30 z30Var = tj3Var.i;
                    z30Var.getClass();
                    hy7 hy7VarH = tj3Var.H(strF, uj3Var, z30Var);
                    tj3Var.z = hy7VarH;
                    Object[] objArr = {hy7VarH.c()};
                    ArrayList arrayList = new ArrayList(1);
                    Object obj2 = objArr[0];
                    Objects.requireNonNull(obj2);
                    arrayList.add(obj2);
                    tj3Var.E(Collections.unmodifiableList(arrayList));
                    tj3Var.p();
                    yx8 yx8Var2 = tj3Var.B;
                    yx8Var2.getClass();
                    kl8.h();
                    yx8Var2.h0 = false;
                    yx8Var2.b();
                    break;
                }
                break;
            case 1:
                lv6 lv6Var = (lv6) obj;
                if (lv6Var.d() != null) {
                    o32.e0("Preview", "SessionConfig onError: error = SESSION_ERROR_SURFACE_NEEDS_RESET");
                    mv6 mv6Var = (mv6) lv6Var.h;
                    z30 z30Var2 = lv6Var.i;
                    Objects.requireNonNull(z30Var2);
                    lv6Var.I(mv6Var, z30Var2);
                    lv6Var.p();
                    break;
                }
                break;
            default:
                ArrayList arrayList2 = ((ky7) obj).n;
                int size = arrayList2.size();
                while (i < size) {
                    Object obj3 = arrayList2.get(i);
                    i++;
                    ((jy7) obj3).a(ly7Var);
                }
                break;
        }
    }
}
