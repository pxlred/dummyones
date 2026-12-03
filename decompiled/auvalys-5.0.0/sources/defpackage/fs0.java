package defpackage;

import ai.onnxruntime.R;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class fs0 implements v13 {
    public final /* synthetic */ byte X = 1;
    public final /* synthetic */ pj8 Y;

    public /* synthetic */ fs0(pj8 pj8Var) {
        this.Y = pj8Var;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        hl3 hl3VarA;
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        pj8 pj8Var = this.Y;
        lf1 lf1Var = (lf1) obj;
        Integer num = (Integer) obj2;
        switch (b) {
            case 0:
                num.getClass();
                y06.u(pj8Var, lf1Var, o42.t0(7));
                break;
            default:
                int iIntValue = num.intValue();
                b33 b33Var = (b33) lf1Var;
                if (!b33Var.S(iIntValue & 1, (iIntValue & 3) != 2)) {
                    b33Var.V();
                    break;
                } else {
                    if (((Boolean) pj8Var.getValue()).booleanValue()) {
                        hl3 hl3Var = cd4.a;
                        e86 e86Var = di3.a;
                        hl3VarA = di3.a("lock", new bd4((byte) 7));
                    } else {
                        hl3 hl3Var2 = cd4.a;
                        e86 e86Var2 = di3.a;
                        hl3VarA = di3.a("unlock", new bd4((byte) 4));
                    }
                    fi3.a(hl3VarA, un9.i(((Boolean) pj8Var.getValue()).booleanValue() ? R.string.playlists_unlock : R.string.playlists_lock, b33Var), l68.m(il5.b, 24.0f), ((k76) b33Var.k(i89.a)).e, b33Var, 384, 0);
                    break;
                }
        }
        return dj9Var;
    }

    public /* synthetic */ fs0(pj8 pj8Var, int i) {
        this.Y = pj8Var;
    }
}
