package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class j0 implements f13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ s0 Y;

    public /* synthetic */ j0(s0 s0Var, byte b) {
        this.X = b;
        this.Y = s0Var;
    }

    @Override // defpackage.f13
    public final Object a() {
        b02 b02Var;
        byte b = this.X;
        s0 s0Var = this.Y;
        switch (b) {
            case 0:
                ep3 ep3Var = (ep3) dt1.M(s0Var, bp3.a);
                if (ep3Var == null) {
                    jq3.a("clickable only supports IndicationNodeFactory instances provided to LocalIndication, but Indication was provided instead. Either migrate the Indication implementation to implement IndicationNodeFactory, or use the other clickable overload that takes an Indication parameter, and explicitly pass LocalIndication.current there. The Indication instance provided here was: " + ep3Var);
                }
                ep3 ep3Var2 = s0Var.C0;
                s0Var.C0 = ep3Var;
                if (ep3Var2 != null && !tt3.o0(ep3Var, ep3Var2) && ((b02Var = s0Var.F0) != null || !s0Var.M0)) {
                    if (b02Var != null) {
                        s0Var.s1(b02Var);
                    }
                    s0Var.F0 = null;
                    s0Var.C1();
                }
                return dj9.a;
            default:
                s0Var.G1();
                return Boolean.TRUE;
        }
    }
}
