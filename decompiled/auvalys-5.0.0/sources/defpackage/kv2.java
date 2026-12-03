package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class kv2 {
    public static final kv2 b = new kv2();
    public static final kv2 c = new kv2();
    public static final kv2 d = new kv2();
    public final dr5 a = new dr5(new mv2[16]);

    /* JADX WARN: Code restructure failed: missing block: B:69:0x004b, code lost:
    
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void a(kv2 kv2Var) {
        kv2Var.getClass();
        if (kv2Var == b) {
            qi0.p("\n    Please check whether the focusRequester is FocusRequester.Cancel or FocusRequester.Default\n    before invoking any functions on the focusRequester.\n");
            return;
        }
        if (kv2Var == c) {
            qi0.p("\n    Please check whether the focusRequester is FocusRequester.Cancel or FocusRequester.Default\n    before invoking any functions on the focusRequester.\n");
            return;
        }
        dr5 dr5Var = kv2Var.a;
        int i = dr5Var.Z;
        if (i == 0) {
            System.out.println((Object) "FocusRelatedWarning: \n   FocusRequester is not initialized. Here are some possible fixes:\n\n   1. Remember the FocusRequester: val focusRequester = remember { FocusRequester() }\n   2. Did you forget to add a Modifier.focusRequester() ?\n   3. Are you attempting to request focus during composition? Focus requests should be made in\n   response to some event. Eg Modifier.clickable { focusRequester.requestFocus() }\n");
            return;
        }
        Object[] objArr = dr5Var.X;
        for (int i2 = 0; i2 < i; i2++) {
            b02 b02Var = (mv2) objArr[i2];
            if (!((kl5) b02Var).X.r0) {
                gq3.b("visitChildren called on an unattached node");
            }
            dr5 dr5Var2 = new dr5(new kl5[16]);
            kl5 kl5Var = ((kl5) b02Var).X;
            kl5 kl5Var2 = kl5Var.j0;
            if (kl5Var2 == null) {
                eh9.N(dr5Var2, kl5Var);
            } else {
                dr5Var2.b(kl5Var2);
            }
            while (true) {
                int i3 = dr5Var2.Z;
                if (i3 != 0) {
                    kl5 kl5VarT0 = (kl5) dr5Var2.k(i3 - 1);
                    if ((kl5VarT0.h0 & 1024) == 0) {
                        eh9.N(dr5Var2, kl5VarT0);
                    } else {
                        while (true) {
                            if (kl5VarT0 == null) {
                                break;
                            }
                            if ((kl5VarT0.Z & 1024) != 0) {
                                dr5 dr5Var3 = null;
                                while (kl5VarT0 != null) {
                                    if (kl5VarT0 instanceof sv2) {
                                        if (((sv2) kl5VarT0).y1(7)) {
                                            break;
                                        }
                                    } else if ((kl5VarT0.Z & 1024) != 0 && (kl5VarT0 instanceof c02)) {
                                        int i4 = 0;
                                        for (kl5 kl5Var3 = ((c02) kl5VarT0).t0; kl5Var3 != null; kl5Var3 = kl5Var3.j0) {
                                            if ((kl5Var3.Z & 1024) != 0) {
                                                i4++;
                                                if (i4 == 1) {
                                                    kl5VarT0 = kl5Var3;
                                                } else {
                                                    if (dr5Var3 == null) {
                                                        dr5Var3 = new dr5(new kl5[16]);
                                                    }
                                                    if (kl5VarT0 != null) {
                                                        dr5Var3.b(kl5VarT0);
                                                        kl5VarT0 = null;
                                                    }
                                                    dr5Var3.b(kl5Var3);
                                                }
                                            }
                                        }
                                        if (i4 == 1) {
                                        }
                                    }
                                    kl5VarT0 = eh9.t0(dr5Var3);
                                }
                            } else {
                                kl5VarT0 = kl5VarT0.j0;
                            }
                        }
                    }
                }
            }
        }
    }
}
