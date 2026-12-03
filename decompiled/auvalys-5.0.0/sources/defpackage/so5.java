package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class so5 implements y13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ nu7 Y;

    public /* synthetic */ so5(nu7 nu7Var, byte b) {
        this.X = b;
        this.Y = nu7Var;
    }

    @Override // defpackage.y13
    public final Object j(Object obj, Object obj2, Object obj3, Object obj4) {
        byte b = this.X;
        nu7 nu7Var = this.Y;
        switch (b) {
            case 0:
                zt7 zt7Var = (zt7) obj;
                boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                int iIntValue = ((Integer) obj3).intValue();
                ((Boolean) obj4).getClass();
                boolean z = nu7Var.c;
                return zBooleanValue ? z ? zt7Var.c(iIntValue, 0) : zt7Var.c(iIntValue, zt7Var.f.a.a.Y.length()) : z ? zt7Var.c(zt7Var.f.a.a.Y.length(), iIntValue) : zt7Var.c(0, iIntValue);
            default:
                boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
                ((Integer) obj3).getClass();
                boolean zBooleanValue3 = ((Boolean) obj4).booleanValue();
                nu7 nu7VarD = ((zo5) obj).d();
                if (nu7VarD == null) {
                    return null;
                }
                fu7 fu7Var = nu7VarD.b;
                fu7 fu7Var2 = nu7VarD.a;
                if (zBooleanValue2) {
                    fu7 fu7Var3 = nu7Var.a;
                    return zBooleanValue3 ? new nu7(fu7Var3, fu7Var2, true) : new nu7(fu7Var3, fu7Var, false);
                }
                fu7 fu7Var4 = nu7Var.b;
                return zBooleanValue3 ? new nu7(fu7Var, fu7Var4, true) : new nu7(fu7Var2, fu7Var4, false);
        }
    }
}
