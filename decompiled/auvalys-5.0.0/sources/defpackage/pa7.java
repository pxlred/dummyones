package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class pa7 extends vt8 implements v13 {
    public byte i0;
    public final /* synthetic */ boolean j0;
    public final /* synthetic */ long k0;
    public final /* synthetic */ um l0;
    public final /* synthetic */ short m0;
    public final /* synthetic */ short n0;
    public final /* synthetic */ f13 o0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public pa7(boolean z, long j, um umVar, int i, int i2, f13 f13Var, ek1 ek1Var) {
        super(2, ek1Var);
        this.j0 = z;
        this.k0 = j;
        this.l0 = umVar;
        this.m0 = i;
        this.n0 = i2;
        this.o0 = f13Var;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        return ((pa7) o((ek1) obj2, (im1) obj)).q(dj9.a);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        return new pa7(this.j0, this.k0, this.l0, this.m0, this.n0, this.o0, ek1Var);
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x006e, code lost:
    
        if (defpackage.um.b(r11.l0, r1, r2, null, null, r11, 12) != r8) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x007d, code lost:
    
        if (r1.g(r11, r1) == r8) goto L28;
     */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0057  */
    @Override // defpackage.t90
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object q(Object obj) {
        float fFloatValue;
        byte b = this.i0;
        um umVar = this.l0;
        long j = this.k0;
        jm1 jm1Var = jm1.X;
        if (b == 0) {
            x32.R(obj);
            if (!this.j0 || j <= 0) {
                Float f = new Float(j);
                this.i0 = (byte) 1;
            } else {
                long j2 = this.m0;
                this.i0 = (byte) 2;
                if (s38.z0(j2, this) != jm1Var) {
                    Float f2 = new Float(j);
                    fFloatValue = ((Number) umVar.e()).floatValue();
                    int i = this.n0;
                    if (fFloatValue != 0.0f) {
                    }
                    zg9 zg9VarH0 = rw.h0(i, 0, sa7.b, 2);
                    this.i0 = (byte) 3;
                }
            }
            return jm1Var;
        }
        if (b != 1) {
            if (b == 2) {
                x32.R(obj);
                Float f22 = new Float(j);
                fFloatValue = ((Number) umVar.e()).floatValue();
                int i2 = this.n0;
                if (fFloatValue != 0.0f) {
                    i2 = (i2 * 2) / 3;
                }
                zg9 zg9VarH02 = rw.h0(i2, 0, sa7.b, 2);
                this.i0 = (byte) 3;
            } else if (b != 3) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
        }
        x32.R(obj);
        this.o0.a();
        return dj9.a;
    }
}
