package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class h15 extends vt8 implements v13 {
    public byte i0;
    public final /* synthetic */ lu1 j0;
    public final /* synthetic */ yc8 k0;
    public final /* synthetic */ fe8 l0;
    public final /* synthetic */ k67[] m0;
    public final /* synthetic */ int n0;
    public final /* synthetic */ de8[] o0;
    public final /* synthetic */ hg0 p0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h15(lu1 lu1Var, yc8 yc8Var, fe8 fe8Var, k67[] k67VarArr, int i, de8[] de8VarArr, hg0 hg0Var, ek1 ek1Var) {
        super(2, ek1Var);
        this.j0 = lu1Var;
        this.k0 = yc8Var;
        this.l0 = fe8Var;
        this.m0 = k67VarArr;
        this.n0 = i;
        this.o0 = de8VarArr;
        this.p0 = hg0Var;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        return ((h15) o((ek1) obj2, (im1) obj)).q(dj9.a);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        return new h15(this.j0, this.k0, this.l0, this.m0, this.n0, this.o0, this.p0, ek1Var);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0051, code lost:
    
        if (r10.p0.a(r10, r11) == r3) goto L15;
     */
    @Override // defpackage.t90
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object q(Object obj) {
        h15 h15Var;
        byte b = this.i0;
        jm1 jm1Var = jm1.X;
        if (b == 0) {
            x32.R(obj);
            this.i0 = (byte) 1;
            h15Var = this;
            obj = this.j0.b(this.k0, this.l0, 7000L, true, h15Var);
            if (obj != jm1Var) {
            }
            return jm1Var;
        }
        if (b != 1) {
            if (b == 2) {
                x32.R(obj);
                return dj9.a;
            }
            qi0.p("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        x32.R(obj);
        h15Var = this;
        de8 de8Var = (de8) obj;
        k67 k67VarM = n72.m(h15Var.k0, de8Var);
        k67[] k67VarArr = h15Var.m0;
        int i = h15Var.n0;
        k67VarArr[i] = k67VarM;
        h15Var.o0[i] = de8Var;
        Integer num = new Integer(i);
        h15Var.i0 = (byte) 2;
    }
}
