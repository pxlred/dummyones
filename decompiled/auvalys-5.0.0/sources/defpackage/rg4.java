package defpackage;

import java.util.Comparator;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class rg4 extends vt8 implements y13 {
    public final /* synthetic */ byte i0;
    public /* synthetic */ boolean j0;
    public /* synthetic */ Object k0;
    public /* synthetic */ Object l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ rg4(int i, ek1 ek1Var, byte b) {
        super(i, ek1Var);
        this.i0 = b;
    }

    @Override // defpackage.y13
    public final Object j(Object obj, Object obj2, Object obj3, Object obj4) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        int i = 4;
        switch (b) {
            case 0:
                boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                rg4 rg4Var = new rg4(i, (ek1) obj4, (byte) 0);
                rg4Var.k0 = (jd8) obj;
                rg4Var.j0 = zBooleanValue;
                rg4Var.l0 = (List) obj3;
                return rg4Var.q(dj9Var);
            case 1:
                boolean zBooleanValue2 = ((Boolean) obj3).booleanValue();
                rg4 rg4Var2 = new rg4(i, (ek1) obj4, (byte) 1);
                rg4Var2.k0 = (js4) obj;
                rg4Var2.l0 = (iq4) obj2;
                rg4Var2.j0 = zBooleanValue2;
                return rg4Var2.q(dj9Var);
            case 2:
                boolean zBooleanValue3 = ((Boolean) obj3).booleanValue();
                rg4 rg4Var3 = new rg4(i, (ek1) obj4, (byte) 2);
                rg4Var3.l0 = (List) obj;
                rg4Var3.k0 = (tw4) obj2;
                rg4Var3.j0 = zBooleanValue3;
                return rg4Var3.q(dj9Var);
            default:
                boolean zBooleanValue4 = ((Boolean) obj).booleanValue();
                rg4 rg4Var4 = new rg4(i, (ek1) obj4, (byte) 3);
                rg4Var4.j0 = zBooleanValue4;
                rg4Var4.k0 = (fa3) obj2;
                rg4Var4.l0 = (fa3) obj3;
                return rg4Var4.q(dj9Var);
        }
    }

    @Override // defpackage.t90
    public final Object q(Object obj) {
        cd1 cd1Var;
        switch (this.i0) {
            case 0:
                jd8 jd8Var = (jd8) this.k0;
                boolean z = this.j0;
                List list = (List) this.l0;
                x32.R(obj);
                return new hg9(jd8Var, Boolean.valueOf(z), list);
            case 1:
                js4 js4Var = (js4) this.k0;
                iq4 iq4Var = (iq4) this.l0;
                boolean z2 = this.j0;
                x32.R(obj);
                return new hg9(js4Var, iq4Var, Boolean.valueOf(z2));
            case 2:
                List list2 = (List) this.l0;
                tw4 tw4Var = (tw4) this.k0;
                boolean z3 = this.j0;
                x32.R(obj);
                list2.getClass();
                tw4Var.getClass();
                Comparator tgVar = new tg((byte) 27);
                int iOrdinal = tw4Var.ordinal();
                if (iOrdinal != 0) {
                    if (iOrdinal == 1) {
                        cd1Var = new cd1(new tg((byte) 28), tgVar);
                    } else {
                        if (iOrdinal != 2) {
                            k91.d();
                            return null;
                        }
                        cd1Var = new cd1(new sg5((byte) 3), tgVar);
                    }
                    tgVar = cd1Var;
                }
                if (z3) {
                    tgVar = tgVar.reversed();
                }
                tgVar.getClass();
                return i81.k1(list2, tgVar);
            default:
                boolean z4 = this.j0;
                fa3 fa3Var = (fa3) this.k0;
                fa3 fa3Var2 = (fa3) this.l0;
                x32.R(obj);
                return new hg9(Boolean.valueOf(z4), fa3Var, fa3Var2);
        }
    }
}
