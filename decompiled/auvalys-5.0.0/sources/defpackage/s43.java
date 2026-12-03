package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class s43 implements h13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ long Y;
    public final /* synthetic */ boolean Z;
    public final /* synthetic */ long h0;
    public final /* synthetic */ Object i0;

    public /* synthetic */ s43(Object obj, long j, boolean z, long j2, byte b) {
        this.X = b;
        this.i0 = obj;
        this.Y = j;
        this.Z = z;
        this.h0 = j2;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) throws Throwable {
        eq eqVar;
        long j;
        byte b = this.X;
        Object obj2 = this.i0;
        switch (b) {
            case 0:
                ni0 ni0Var = (ni0) obj;
                ni0Var.getClass();
                return ni0Var.j(new s43(w43.d(((fk7) obj2).a(ni0Var.X.b(), ni0Var.X.getLayoutDirection(), ni0Var)), this.Y, this.Z, this.h0, (byte) 1));
            default:
                sj sjVar = (sj) obj2;
                long j2 = this.Y;
                long j3 = this.h0;
                r74 r74Var = (r74) obj;
                r74Var.getClass();
                lt0 lt0Var = r74Var.X;
                eq eqVar2 = lt0Var.Y;
                long jF = eqVar2.F();
                eqVar2.z().i();
                try {
                    ((n85) eqVar2.Y).w(sjVar);
                    eqVar = eqVar2;
                    try {
                        n92.I0(r74Var, j2, 0L, 0L, 0.0f, null, 0, 126);
                        if (this.Z) {
                            float fIntBitsToFloat = Float.intBitsToFloat((int) (lt0Var.b() >> 32));
                            float fD0 = r74Var.D0(1.0f);
                            n92.I0(r74Var, j3, 0L, (Float.floatToRawIntBits(fIntBitsToFloat) << 32) | (Float.floatToRawIntBits(fD0) & 4294967295L), 0.0f, null, 0, 122);
                        }
                        eqVar.z().q();
                        eqVar.R(jF);
                        r74Var.d();
                        return dj9.a;
                    } catch (Throwable th) {
                        th = th;
                        j = jF;
                        wl1.t(eqVar, j);
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    eqVar = eqVar2;
                    j = jF;
                }
        }
    }
}
