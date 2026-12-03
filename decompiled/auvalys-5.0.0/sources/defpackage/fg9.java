package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class fg9 extends vt8 implements v13 {
    public ox5[] i0;
    public ao j0;
    public md9 k0;
    public int l0;
    public int m0;
    public int n0;
    public byte o0;
    public final /* synthetic */ ox5[] p0;
    public final /* synthetic */ ao q0;
    public final /* synthetic */ md9 r0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fg9(ox5[] ox5VarArr, ao aoVar, md9 md9Var, ek1 ek1Var) {
        super(2, ek1Var);
        this.p0 = ox5VarArr;
        this.q0 = aoVar;
        this.r0 = md9Var;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        return ((fg9) o((ek1) obj2, (o86) obj)).q(dj9.a);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        return new fg9(this.p0, this.q0, this.r0, ek1Var);
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x006f, code lost:
    
        if (r7.k(r6, r12, r11) == r10) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0057, code lost:
    
        r5 = r9;
     */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0075  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x0072 -> B:27:0x0073). Please report as a decompilation issue!!! */
    @Override // defpackage.t90
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object q(Object obj) {
        int length;
        int i;
        md9 md9Var;
        ox5[] ox5VarArr;
        int i2;
        ao aoVar;
        byte b = this.o0;
        if (b == 0) {
            x32.R(obj);
            ox5[] ox5VarArr2 = this.p0;
            length = ox5VarArr2.length;
            i = 0;
            ao aoVar2 = this.q0;
            md9Var = this.r0;
            ox5VarArr = ox5VarArr2;
            i2 = 0;
            aoVar = aoVar2;
            if (i >= length) {
            }
        } else {
            if (b != 1 && b != 2) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            length = this.n0;
            i = this.m0;
            int i3 = this.l0;
            md9Var = this.k0;
            aoVar = this.j0;
            ox5VarArr = this.i0;
            x32.R(obj);
            i2 = i3;
            i++;
            if (i >= length) {
                int i4 = i2 + 1;
                int iOrdinal = ox5VarArr[i].ordinal();
                if (iOrdinal != 0) {
                    jm1 jm1Var = jm1.X;
                    if (iOrdinal != 1) {
                        if (iOrdinal != 2) {
                            k91.d();
                            return null;
                        }
                        this.i0 = ox5VarArr;
                        this.j0 = aoVar;
                        this.k0 = md9Var;
                        this.l0 = i4;
                        this.m0 = i;
                        this.n0 = length;
                        this.o0 = (byte) 2;
                        if (aoVar.l(md9Var, i2, this) != jm1Var) {
                            i3 = i4;
                            i2 = i3;
                        }
                        return jm1Var;
                    }
                    this.i0 = ox5VarArr;
                    this.j0 = aoVar;
                    this.k0 = md9Var;
                    this.l0 = i4;
                    this.m0 = i;
                    this.n0 = length;
                    this.o0 = (byte) 1;
                    i++;
                    if (i >= length) {
                        return dj9.a;
                    }
                } else {
                    i2 = i4;
                    i++;
                    if (i >= length) {
                    }
                }
            }
        }
    }
}
