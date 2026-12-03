package defpackage;

import android.view.autofill.AutofillValue;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class sw7 {
    public final p74 a;
    public final je2 b;
    public final ks3 c;
    public final lq5 d = new lq5(2);

    public sw7(p74 p74Var, je2 je2Var, yp5 yp5Var) {
        this.a = p74Var;
        this.b = je2Var;
        this.c = yp5Var;
    }

    public final qw7 a() {
        return new qw7(this.b, false, this.a, new lw7());
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x008f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(p74 p74Var, lw7 lw7Var) {
        hh hhVar;
        hh hhVar2;
        tb9 tb9Var;
        tb9 tb9Var2;
        fi fiVar;
        fi fiVar2;
        lq5 lq5Var = this.d;
        Object[] objArr = lq5Var.a;
        int i = lq5Var.b;
        for (int i2 = 0; i2 < i; i2++) {
            mf mfVar = (mf) objArr[i2];
            mfVar.getClass();
            lw7 lw7VarW = p74Var.w();
            int i3 = p74Var.Y;
            ya4 ya4Var = mfVar.X;
            rg rgVar = mfVar.Z;
            if (lw7Var != null) {
                Object objG = lw7Var.X.g(tw7.s);
                if (objG == null) {
                    objG = null;
                }
                hhVar = (hh) objG;
            } else {
                hhVar = null;
            }
            if (lw7VarW != null) {
                Object objG2 = lw7VarW.X.g(tw7.s);
                if (objG2 == null) {
                    objG2 = null;
                }
                hhVar2 = (hh) objG2;
            } else {
                hhVar2 = null;
            }
            hh hhVar3 = t.R0;
            if (!tt3.o0(hhVar2, hhVar3)) {
                if (tt3.o0(hhVar, hhVar3) && !tt3.o0(hhVar2, hhVar3)) {
                    ya4Var.M(rgVar, i3, true);
                }
                if (lw7Var != null) {
                    Object objG3 = lw7Var.X.g(tw7.G);
                    if (objG3 == null) {
                        objG3 = null;
                    }
                    cp cpVar = (cp) objG3;
                    String str = cpVar != null ? cpVar.Y : null;
                    if (lw7VarW != null) {
                        Object objG4 = lw7VarW.X.g(tw7.G);
                        if (objG4 == null) {
                            objG4 = null;
                        }
                        cp cpVar2 = (cp) objG4;
                        String str2 = cpVar2 != null ? cpVar2.Y : null;
                        if (str != str2) {
                            if (str == null) {
                                ya4Var.M(rgVar, i3, true);
                            } else if (str2 == null) {
                                ya4Var.M(rgVar, i3, false);
                            } else if (tt3.o0(hhVar2, t.S0)) {
                                ya4Var.K().notifyValueChanged(rgVar, i3, AutofillValue.forText(rr5.v0(str2)));
                            }
                        }
                        if (lw7Var != null) {
                            Object objG5 = lw7Var.X.g(tw7.M);
                            if (objG5 == null) {
                                objG5 = null;
                            }
                            tb9Var = (tb9) objG5;
                        } else {
                            tb9Var = null;
                        }
                        if (lw7VarW != null) {
                            Object objG6 = lw7VarW.X.g(tw7.M);
                            if (objG6 == null) {
                                objG6 = null;
                            }
                            tb9Var2 = (tb9) objG6;
                        } else {
                            tb9Var2 = null;
                        }
                        if (tb9Var != tb9Var2) {
                            if (tb9Var == null) {
                                ya4Var.M(rgVar, i3, true);
                            } else if (tb9Var2 == null) {
                                ya4Var.M(rgVar, i3, false);
                            } else if (tt3.o0(hhVar2, t.T0)) {
                                int iOrdinal = tb9Var2.ordinal();
                                Boolean bool = iOrdinal != 0 ? iOrdinal != 1 ? null : Boolean.FALSE : Boolean.TRUE;
                                if (bool != null) {
                                    ya4Var.K().notifyValueChanged(rgVar, i3, AutofillValue.forToggle(bool.booleanValue()));
                                }
                            }
                        }
                        if (lw7Var != null) {
                            Object objG7 = lw7Var.X.g(tw7.t);
                            if (objG7 == null) {
                                objG7 = null;
                            }
                            fiVar = (fi) objG7;
                        } else {
                            fiVar = null;
                        }
                        if (lw7VarW != null) {
                            Object objG8 = lw7VarW.X.g(tw7.t);
                            if (objG8 == null) {
                                objG8 = null;
                            }
                            fiVar2 = (fi) objG8;
                        } else {
                            fiVar2 = null;
                        }
                        if (!tt3.o0(fiVar, fiVar2)) {
                            if (fiVar == null) {
                                ya4Var.M(rgVar, i3, true);
                            } else if (fiVar2 == null) {
                                ya4Var.M(rgVar, i3, false);
                            } else {
                                ya4Var.K().notifyValueChanged(rgVar, i3, fiVar2.a);
                            }
                        }
                    }
                }
            } else if (!tt3.o0(hhVar, hhVar3)) {
                ya4Var.M(rgVar, i3, false);
            }
            boolean z = lw7Var != null && lw7Var.X.b(tw7.r);
            boolean z2 = lw7VarW != null && lw7VarW.X.b(tw7.r);
            if (z != z2) {
                zp5 zp5Var = mfVar.l0;
                if (z2) {
                    zp5Var.a(i3);
                } else {
                    zp5Var.f(i3);
                }
            }
        }
    }
}
