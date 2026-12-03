package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class pr6 implements h13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ boolean Y;
    public final /* synthetic */ it6 Z;

    public /* synthetic */ pr6(boolean z, it6 it6Var, byte b) {
        this.X = b;
        this.Y = z;
        this.Z = it6Var;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        it6 it6Var = this.Z;
        boolean z = this.Y;
        switch (b) {
            case 0:
                int iIntValue = ((Integer) obj).intValue();
                if (!z) {
                    it6Var.f0(iIntValue);
                    it6Var.S();
                    break;
                }
                break;
            case 1:
                Integer num = (Integer) obj;
                int iIntValue2 = num.intValue();
                if (!z) {
                    it6Var.m0.i(iIntValue2);
                    y76.D(it6Var.b).e.c1(us9.d, num);
                    it6Var.S();
                    break;
                }
                break;
            case 2:
                vr6 vr6Var = (vr6) obj;
                vr6Var.getClass();
                if (!z) {
                    it6Var.g0(new rq6(vr6Var, (byte) 1));
                    it6Var.S();
                    break;
                }
                break;
            case 3:
                int iIntValue3 = ((Integer) obj).intValue();
                if (!z) {
                    it6Var.g0(new hg(iIntValue3, (byte) 11));
                    it6Var.S();
                    break;
                }
                break;
            case 4:
                Integer num2 = (Integer) obj;
                int iIntValue4 = num2.intValue();
                if (!z) {
                    it6Var.l0.i(iIntValue4);
                    y76.D(it6Var.b).e.c1(us9.c, num2);
                    it6Var.S();
                    break;
                }
                break;
            case 5:
                tm5 tm5Var = (tm5) obj;
                tm5Var.getClass();
                if (!z) {
                    it6Var.getClass();
                    it6Var.g0(new xn6(tm5Var, (byte) 8));
                    it6Var.S();
                    break;
                }
                break;
            default:
                im2 im2Var = (im2) obj;
                im2Var.getClass();
                if (!z) {
                    it6Var.getClass();
                    fp6 fp6VarS = it6Var.s();
                    fp6VarS.getClass();
                    fp6 fp6VarA = fp6.a(fp6VarS, null, null, null, null, null, null, 0.0f, null, null, null, null, im2Var, 0, null, null, 30719);
                    if (!fp6VarA.equals(fp6VarS)) {
                        fp6 fp6Var = it6Var.I;
                        if (fp6Var != null) {
                            fp6VarS = fp6Var;
                        }
                        it6Var.M(fp6VarS);
                        it6Var.I = null;
                        it6Var.c0(fp6VarA);
                        it6Var.f();
                    }
                    it6Var.S();
                    break;
                }
                break;
        }
        return dj9Var;
    }
}
