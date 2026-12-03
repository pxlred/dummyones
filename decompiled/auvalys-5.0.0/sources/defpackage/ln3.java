package defpackage;

import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ln3 extends vt8 implements v13 {
    public pn3 i0;
    public bx7 j0;
    public bq k0;
    public byte l0;
    public /* synthetic */ Object m0;
    public final /* synthetic */ List n0;
    public final /* synthetic */ int o0;
    public final /* synthetic */ bx7 p0;
    public final /* synthetic */ oc9[] q0;
    public final /* synthetic */ v13 r0;
    public final /* synthetic */ yc7 s0;
    public final /* synthetic */ bq t0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ln3(List list, int i, bx7 bx7Var, oc9[] oc9VarArr, v13 v13Var, yc7 yc7Var, bq bqVar, ek1 ek1Var) {
        super(2, ek1Var);
        this.n0 = list;
        this.o0 = i;
        this.p0 = bx7Var;
        this.q0 = oc9VarArr;
        this.r0 = v13Var;
        this.s0 = yc7Var;
        this.t0 = bqVar;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        return ((ln3) o((ek1) obj2, (im1) obj)).q(dj9.a);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        ln3 ln3Var = new ln3(this.n0, this.o0, this.p0, this.q0, this.r0, this.s0, this.t0, ek1Var);
        ln3Var.m0 = obj;
        return ln3Var;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(8:0|2|(1:(1:(13:6|55|7|22|27|(1:29)(1:30)|31|32|8a|36|(1:40)|41|42)(2:11|12))(1:13))(3:14|(1:17)|20)|53|18|(7:21|22|27|(0)(0)|31|32|8a)|20|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x006c, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x006d, code lost:
    
        r1 = r8;
        r8 = r0;
        r0 = r2;
     */
    /* JADX WARN: Removed duplicated region for block: B:29:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x008b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // defpackage.t90
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object q(Object obj) {
        pn3 pn3Var;
        bx7 bx7Var;
        bq bqVar;
        pn3 pn3Var2;
        bx7 bx7Var2;
        Object tg7Var;
        oc9[] oc9VarArr;
        im1 im1Var = (im1) this.m0;
        jm1 jm1Var = jm1.X;
        byte b = this.l0;
        Object obj2 = null;
        if (b == 0) {
            x32.R(obj);
            pn3Var = (pn3) this.n0.get(this.o0);
            bx7Var = this.p0;
            bq bqVar2 = this.t0;
            this.m0 = im1Var;
            this.i0 = pn3Var;
            this.j0 = bx7Var;
            this.k0 = bqVar2;
            this.l0 = (byte) 1;
            if (bx7Var.a(this) != jm1Var) {
                bqVar = bqVar2;
            }
            return jm1Var;
        }
        if (b != 1) {
            if (b != 2) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            bx7Var2 = this.j0;
            pn3Var2 = this.i0;
            try {
                x32.R(obj);
                tg7Var = (oc9) obj;
            } catch (Throwable th) {
                Throwable th2 = th;
                try {
                    tg7Var = new tg7(th2);
                    if (tg7Var instanceof tg7) {
                    }
                    oc9 oc9Var = (oc9) obj2;
                    bx7Var2.c();
                    oc9VarArr = this.q0;
                    oc9VarArr[this.o0] = oc9Var;
                    yc7 yc7Var = this.s0;
                    synchronized (oc9VarArr) {
                    }
                } catch (Throwable th3) {
                    bx7Var2.c();
                    throw th3;
                }
            }
            if (tg7Var instanceof tg7) {
                obj2 = tg7Var;
            }
            oc9 oc9Var2 = (oc9) obj2;
            bx7Var2.c();
            oc9VarArr = this.q0;
            oc9VarArr[this.o0] = oc9Var2;
            yc7 yc7Var2 = this.s0;
            synchronized (oc9VarArr) {
                yc7Var2.X++;
            }
            v13 v13Var = this.r0;
            Integer num = new Integer(this.s0.X);
            String str = pn3Var2.a;
            if (rp8.e0(str) && (str = pn3Var2.c) == null) {
                str = "";
            }
            v13Var.l(num, str);
            return dj9.a;
        }
        bqVar = this.k0;
        bx7Var = this.j0;
        pn3 pn3Var3 = this.i0;
        x32.R(obj);
        pn3Var = pn3Var3;
        nn3 nn3Var = nn3.a;
        this.m0 = null;
        this.i0 = pn3Var;
        this.j0 = bx7Var;
        this.k0 = null;
        this.l0 = (byte) 2;
        Object objA = nn3Var.a(bqVar, pn3Var, this);
        if (objA != jm1Var) {
            pn3Var2 = pn3Var;
            obj = objA;
            bx7Var2 = bx7Var;
            tg7Var = (oc9) obj;
            if (tg7Var instanceof tg7) {
            }
            oc9 oc9Var22 = (oc9) obj2;
            bx7Var2.c();
            oc9VarArr = this.q0;
            oc9VarArr[this.o0] = oc9Var22;
            yc7 yc7Var22 = this.s0;
            synchronized (oc9VarArr) {
            }
        }
        return jm1Var;
    }
}
