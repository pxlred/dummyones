package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class qa8 extends vt8 implements h13 {
    public boolean i0;
    public final /* synthetic */ bq j0;
    public final /* synthetic */ String k0;
    public final /* synthetic */ String l0;
    public final /* synthetic */ String m0;
    public final /* synthetic */ boolean n0;
    public final /* synthetic */ String o0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qa8(bq bqVar, String str, String str2, String str3, boolean z, String str4, ek1 ek1Var) {
        super(1, ek1Var);
        this.j0 = bqVar;
        this.k0 = str;
        this.l0 = str2;
        this.m0 = str3;
        this.n0 = z;
        this.o0 = str4;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        boolean z = this.n0;
        String str = this.o0;
        return new qa8(this.j0, this.k0, this.l0, this.m0, z, str, (ek1) obj).q(dj9.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x004e, code lost:
    
        r12 = null;
     */
    @Override // defpackage.t90
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object q(Object obj) {
        hf7 hf7Var;
        boolean z = this.i0;
        if (z) {
            if (z) {
                x32.R(obj);
                return obj;
            }
            qi0.p("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        x32.R(obj);
        ta8 ta8Var = ta8.a;
        this.i0 = true;
        String str = this.k0;
        String str2 = this.m0;
        if (str2 == null) {
            str2 = (r12 = str.hashCode()) != 79599 ? "{}" : "{}";
        }
        if (str2 != null) {
            byte[] bytes = str2.getBytes(cx0.a);
            bytes.getClass();
            ig5 ig5Var = ta8.b;
            int length = bytes.length;
            zn9.c(bytes.length, 0L, length);
            hf7Var = new hf7(ig5Var, length, bytes);
        } else {
            hf7Var = null;
        }
        Object objD = ta8Var.d(this.j0, str, this.l0, hf7Var, this.n0, this.o0, this);
        jm1 jm1Var = jm1.X;
        return objD == jm1Var ? jm1Var : objD;
    }
}
