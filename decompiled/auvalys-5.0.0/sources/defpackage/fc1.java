package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class fc1 implements f13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ sp5 Y;

    public /* synthetic */ fc1(sp5 sp5Var, byte b) {
        this.X = b;
        this.Y = sp5Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0029  */
    @Override // defpackage.f13
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a() {
        boolean z;
        fc5 fc5VarC;
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        sp5 sp5Var = this.Y;
        switch (b) {
            case 0:
                if (b14.a()) {
                    b14.b(sp5Var);
                }
                return dj9Var;
            case 1:
                b14.c(sp5Var);
                return dj9Var;
            default:
                if (sp5Var instanceof oc9) {
                    th6 th6VarA = yw5.a();
                    if (tt3.o0((th6VarA == null || (fc5VarC = th6VarA.c()) == null) ? null : fc5VarC.a, ((oc9) sp5Var).a)) {
                        z = true;
                    }
                } else {
                    z = false;
                }
                return Boolean.valueOf(z);
        }
    }
}
