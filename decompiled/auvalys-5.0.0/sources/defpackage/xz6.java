package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class xz6 {
    public final gc4 a;

    public xz6(f13 f13Var) {
        this.a = new gc4(f13Var);
    }

    public abstract zz6 a(Object obj);

    public jo9 b() {
        return this.a;
    }

    public final zz6 c(h13 h13Var) {
        return new zz6(this, null, false, null, h13Var, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0034 A[PHI: r4
      0x0034: PHI (r4v2 ac2) = (r4v6 ac2), (r4v7 ac2) binds: [B:21:0x0040, B:16:0x0032] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final jo9 d(zz6 zz6Var, jo9 jo9Var) {
        ac2 ac2Var;
        ac2 ac2Var2 = null;
        if (jo9Var instanceof ac2) {
            if (zz6Var.e) {
                ac2Var2 = (ac2) jo9Var;
                ac2Var2.a.setValue(zz6Var.a());
            }
        } else if (jo9Var instanceof ik8) {
            if ((zz6Var.b || zz6Var.f != null) && !zz6Var.e) {
                ik8 ik8Var = (ik8) jo9Var;
                boolean zO0 = tt3.o0(zz6Var.a(), ik8Var.a);
                ac2Var = ik8Var;
                if (zO0) {
                    ac2Var2 = ac2Var;
                }
            }
        } else if (jo9Var instanceof og1) {
            h13 h13Var = zz6Var.d;
            og1 og1Var = (og1) jo9Var;
            h13 h13Var2 = og1Var.a;
            ac2Var = og1Var;
            if (h13Var == h13Var2) {
            }
        }
        if (ac2Var2 != null) {
            return ac2Var2;
        }
        if (!zz6Var.e) {
            h13 h13Var3 = zz6Var.d;
            return h13Var3 != null ? new og1(h13Var3) : new ik8(zz6Var.a());
        }
        Object obj = zz6Var.f;
        n98 n98Var = zz6Var.c;
        if (n98Var == null) {
            n98Var = s57.J0;
        }
        return new ac2(new e86(obj, n98Var));
    }
}
