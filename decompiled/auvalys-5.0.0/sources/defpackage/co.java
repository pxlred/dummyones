package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class co implements p08 {
    public final /* synthetic */ fo a;

    public co(fo foVar) {
        this.a = foVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0044  */
    /* JADX WARN: Type inference failed for: r1v1, types: [fk7, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v2, types: [fk7, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v7, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v8, types: [java.lang.Object] */
    @Override // defpackage.p08
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final m52 a(long j, y64 y64Var, r02 r02Var) {
        fk7 fk7Var;
        fo foVar = this.a;
        float fFloatValue = ((Number) foVar.d.e()).floatValue();
        fk7 fk7Var2 = foVar.f;
        if (fFloatValue != foVar.e || fk7Var2 == null) {
            ?? r1 = foVar.b;
            ?? r2 = foVar.c;
            if (tt3.o0(r1, r2)) {
                fk7Var = r1;
                if (fFloatValue >= 0.5f) {
                    fk7Var = r2;
                }
                fk7Var.getClass();
                fk7Var2 = fk7Var;
                foVar.e = fFloatValue;
                foVar.f = fk7Var2;
            } else {
                ?? C = r1 != 0 ? r1.c(fFloatValue, r2) : null;
                if (C == null && r2 != 0) {
                    C = r2.c(1.0f - fFloatValue, r1);
                }
                if (C == null) {
                    fk7Var = r1;
                    if (fFloatValue >= 0.5f) {
                    }
                } else {
                    fk7Var = C;
                }
                fk7Var.getClass();
                fk7Var2 = fk7Var;
                foVar.e = fFloatValue;
                foVar.f = fk7Var2;
            }
        }
        return fk7Var2.a(j, y64Var, r02Var);
    }
}
