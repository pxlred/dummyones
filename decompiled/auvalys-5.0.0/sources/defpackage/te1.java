package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class te1 extends sg7 implements v13 {
    public int Z;
    public int h0;
    public int i0;
    public boolean j0;
    public /* synthetic */ Object k0;
    public final /* synthetic */ ue1 l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public te1(ue1 ue1Var, ek1 ek1Var) {
        super(2, ek1Var);
        this.l0 = ue1Var;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        return ((te1) o((ek1) obj2, (kx7) obj)).q(dj9.a);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        te1 te1Var = new te1(this.l0, ek1Var);
        te1Var.k0 = obj;
        return te1Var;
    }

    @Override // defpackage.t90
    public final Object q(Object obj) {
        kx7 kx7Var;
        int i;
        int i2;
        int i3;
        String strJ;
        int i4;
        int i5;
        String str;
        ue1 ue1Var = this.l0;
        lq5 lq5Var = ue1Var.X;
        xp5 xp5Var = ue1Var.Z;
        boolean z = this.j0;
        if (!z) {
            x32.R(obj);
            kx7Var = (kx7) this.k0;
            i = 0;
            i2 = 0;
            i3 = 0;
        } else {
            if (!z) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i = this.i0;
            i2 = this.h0;
            i3 = this.Z;
            kx7Var = (kx7) this.k0;
            x32.R(obj);
        }
        if (i3 >= Math.min(ue1Var.h0 + 10, xp5Var.b)) {
            return dj9.a;
        }
        int i6 = i3 + 1;
        int iC = xp5Var.c(i3);
        switch (iC) {
            case 0:
                strJ = "up";
                break;
            case 1:
                Object objG = lq5Var.g(i2);
                i2++;
                strJ = "down " + objG;
                break;
            case 2:
                strJ = u06.j(xp5Var.c(i6), xp5Var.c(i3 + 2), "remove ", " ");
                i6 = i3 + 3;
                break;
            case 3:
                int iC2 = xp5Var.c(i6);
                int iC3 = xp5Var.c(i3 + 2);
                int iC4 = xp5Var.c(i3 + 3);
                StringBuilder sbU = u06.u("move ", iC2, " ", iC3, " ");
                sbU.append(iC4);
                strJ = sbU.toString();
                i6 = i3 + 4;
                break;
            case 4:
                strJ = "clear";
                break;
            case 5:
                i4 = i3 + 2;
                int iC5 = xp5Var.c(i6);
                i5 = i2 + 1;
                str = "insertBottomUp " + iC5 + " " + lq5Var.g(i2);
                int i7 = i4;
                strJ = str;
                i6 = i7;
                i2 = i5;
                break;
            case 6:
                i4 = i3 + 2;
                int iC6 = xp5Var.c(i6);
                i5 = i2 + 1;
                str = "insertTopDown " + iC6 + " " + lq5Var.g(i2);
                int i72 = i4;
                strJ = str;
                i6 = i72;
                i2 = i5;
                break;
            case 7:
                Object objG2 = lq5Var.g(i2);
                objG2.getClass();
                eh9.U(2, objG2);
                i2 += 2;
                strJ = "apply " + ((v13) objG2);
                break;
            case 8:
                strJ = "reuse " + ue1Var.Y.g(i);
                i++;
                break;
            case 9:
                strJ = "recompose pending";
                break;
            default:
                strJ = u06.k(iC, "unknown op: ");
                break;
        }
        this.k0 = kx7Var;
        this.Z = i6;
        this.h0 = i2;
        this.i0 = i;
        this.j0 = true;
        kx7Var.b(this, i3 + ": " + strJ);
        return jm1.X;
    }
}
