package defpackage;

import ai.onnxruntime.R;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class ne1 implements v13 {
    public final /* synthetic */ byte X;

    public /* synthetic */ ne1(byte b) {
        this.X = b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v102 */
    /* JADX WARN: Type inference failed for: r1v103 */
    /* JADX WARN: Type inference failed for: r1v35 */
    /* JADX WARN: Type inference failed for: r1v36, types: [kl5] */
    /* JADX WARN: Type inference failed for: r1v40 */
    /* JADX WARN: Type inference failed for: r1v41, types: [kl5] */
    /* JADX WARN: Type inference failed for: r1v42, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v43 */
    /* JADX WARN: Type inference failed for: r1v44 */
    /* JADX WARN: Type inference failed for: r1v45 */
    /* JADX WARN: Type inference failed for: r1v46 */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11, types: [dr5] */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v14, types: [dr5] */
    /* JADX WARN: Type inference failed for: r4v25 */
    /* JADX WARN: Type inference failed for: r4v26 */
    /* JADX WARN: Type inference failed for: r4v27 */
    /* JADX WARN: Type inference failed for: r4v28 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        xa1 xa1Var;
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        switch (b) {
            case 0:
                lf1 lf1Var = (lf1) obj;
                int iIntValue = ((Integer) obj2).intValue();
                b33 b33Var = (b33) lf1Var;
                if (b33Var.S(iIntValue & 1, (iIntValue & 3) != 2)) {
                    hl3 hl3Var = tq1.e;
                    e86 e86Var = di3.a;
                    fi3.a(wl1.f(hl3Var, "close"), null, null, ((k76) b33Var.k(i89.a)).e, b33Var, 48, 4);
                    break;
                } else {
                    b33Var.V();
                    break;
                }
            case 1:
                lf1 lf1Var2 = (lf1) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                b33 b33Var2 = (b33) lf1Var2;
                if (b33Var2.S(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    hl3 hl3Var2 = tq1.e;
                    e86 e86Var2 = di3.a;
                    fi3.a(wl1.f(hl3Var2, "close"), un9.i(R.string.spec_close, b33Var2), null, -4294967296L, b33Var2, 3072, 4);
                    break;
                } else {
                    b33Var2.V();
                    break;
                }
            case 2:
                lf1 lf1Var3 = (lf1) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                b33 b33Var3 = (b33) lf1Var3;
                if (b33Var3.S(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    e86 e86Var3 = di3.a;
                    fi3.a(wl1.f(null, "info"), null, l68.m(il5.b, 20.0f), ((k76) b33Var3.k(i89.a)).f, b33Var3, 432, 0);
                    break;
                } else {
                    b33Var3.V();
                    break;
                }
            case 3:
                lf1 lf1Var4 = (lf1) obj;
                int iIntValue4 = ((Integer) obj2).intValue();
                b33 b33Var4 = (b33) lf1Var4;
                if (b33Var4.S(iIntValue4 & 1, (iIntValue4 & 3) != 2)) {
                    kl8.c(0, b33Var4);
                    break;
                } else {
                    b33Var4.V();
                    break;
                }
            case 4:
                lf1 lf1Var5 = (lf1) obj;
                int iIntValue5 = ((Integer) obj2).intValue();
                b33 b33Var5 = (b33) lf1Var5;
                if (b33Var5.S(iIntValue5 & 1, (iIntValue5 & 3) != 2)) {
                    i89.a(eh9.l, b33Var5, 6);
                    break;
                } else {
                    b33Var5.V();
                    break;
                }
            case 5:
                lf1 lf1Var6 = (lf1) obj;
                int iIntValue6 = ((Integer) obj2).intValue();
                b33 b33Var6 = (b33) lf1Var6;
                if (!b33Var6.S(iIntValue6 & 1, (iIntValue6 & 3) != 2)) {
                    b33Var6.V();
                    break;
                }
                break;
            case 6:
                ((p74) ((ff1) obj)).e0((ll5) obj2);
                break;
            case 7:
                ig1 ig1Var = (ig1) obj2;
                p74 p74Var = (p74) ((ff1) obj);
                p74Var.F0 = ig1Var;
                go0 go0Var = p74Var.J0;
                rb2 rb2Var = jg1.i;
                sb6 sb6Var = (sb6) ig1Var;
                sb6Var.getClass();
                p74Var.a0((r02) tt3.H0(sb6Var, rb2Var));
                sb6 sb6Var2 = (sb6) ig1Var;
                y64 y64Var = (y64) tt3.H0(sb6Var2, jg1.o);
                if (p74Var.D0 != y64Var) {
                    p74Var.D0 = y64Var;
                    p74Var.E();
                    p74 p74VarU = p74Var.u();
                    if (p74VarU != null) {
                        p74VarU.C();
                    } else {
                        p46 p46Var = p74Var.r0;
                        if (p46Var != null) {
                            ((rg) p46Var).invalidate();
                        }
                    }
                    p74Var.D();
                    for (kl5 kl5Var = (kl5) go0Var.g; kl5Var != null; kl5Var = kl5Var.j0) {
                        kl5Var.m0();
                    }
                }
                p74Var.f0((cu9) tt3.H0(sb6Var2, jg1.v));
                kl5 kl5Var2 = (kl5) go0Var.g;
                if ((kl5Var2.h0 & 32768) != 0) {
                    while (kl5Var2 != null) {
                        if ((kl5Var2.Z & 32768) != 0) {
                            c02 c02VarT0 = kl5Var2;
                            ?? dr5Var = 0;
                            while (c02VarT0 != 0) {
                                if (c02VarT0 instanceof gg1) {
                                    kl5 kl5Var3 = ((kl5) ((gg1) c02VarT0)).X;
                                    if (kl5Var3.r0) {
                                        zv5.c(kl5Var3);
                                    } else {
                                        kl5Var3.n0 = true;
                                    }
                                } else if ((c02VarT0.Z & 32768) != 0 && (c02VarT0 instanceof c02)) {
                                    kl5 kl5Var4 = c02VarT0.t0;
                                    int i = 0;
                                    c02VarT0 = c02VarT0;
                                    dr5Var = dr5Var;
                                    while (kl5Var4 != null) {
                                        if ((kl5Var4.Z & 32768) != 0) {
                                            i++;
                                            dr5Var = dr5Var;
                                            if (i == 1) {
                                                c02VarT0 = kl5Var4;
                                            } else {
                                                if (dr5Var == 0) {
                                                    dr5Var = new dr5(new kl5[16]);
                                                }
                                                if (c02VarT0 != 0) {
                                                    dr5Var.b(c02VarT0);
                                                    c02VarT0 = 0;
                                                }
                                                dr5Var.b(kl5Var4);
                                            }
                                        }
                                        kl5Var4 = kl5Var4.j0;
                                        c02VarT0 = c02VarT0;
                                        dr5Var = dr5Var;
                                    }
                                    if (i == 1) {
                                    }
                                }
                                c02VarT0 = eh9.t0(dr5Var);
                            }
                        }
                        if ((kl5Var2.h0 & 32768) == 0) {
                            break;
                        } else {
                            kl5Var2 = kl5Var2.j0;
                        }
                    }
                    break;
                }
                break;
            case 8:
                ((p74) ((ff1) obj)).d0((b85) obj2);
                break;
            case 9:
                ((Integer) obj2).getClass();
                ((p74) ((ff1) obj)).getClass();
                break;
            case DictionaryEntry.BASE_FORM /* 10 */:
                ((Integer) obj2).getClass();
                oj1.a(o42.t0(1), (lf1) obj);
                break;
            case DictionaryEntry.READING /* 11 */:
                ((Float) obj2).floatValue();
                ((rn6) obj).a();
                break;
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                zl1 zl1Var = (zl1) obj;
                xl1 xl1Var = (xl1) obj2;
                zl1Var.getClass();
                xl1Var.getClass();
                zl1 zl1VarK = zl1Var.K(xl1Var.getKey());
                de2 de2Var = de2.X;
                if (zl1VarK != de2Var) {
                    t tVar = t.U0;
                    bm1 bm1Var = (bm1) zl1VarK.k0(tVar);
                    if (bm1Var == null) {
                        xa1Var = new xa1(xl1Var, zl1VarK);
                    } else {
                        zl1 zl1VarK2 = zl1VarK.K(tVar);
                        if (zl1VarK2 == de2Var) {
                            break;
                        } else {
                            xa1Var = new xa1(bm1Var, new xa1(xl1Var, zl1VarK2));
                        }
                    }
                    break;
                }
                break;
            case 13:
                break;
            case 14:
                break;
            case 15:
                break;
            case 16:
                ci5 ci5Var = (ci5) obj;
                Throwable cancellationException = (Throwable) obj2;
                ci5Var.getClass();
                ed1 ed1Var = ci5Var.b;
                if (cancellationException == null) {
                    cancellationException = new CancellationException("DataStore scope was cancelled before updateData could complete");
                }
                ed1Var.q0(cancellationException);
                break;
            case 17:
                kx1 kx1Var = (kx1) obj2;
                break;
            case 18:
                n92 n92Var = (n92) obj;
                h13 h13Var = (h13) obj2;
                n92Var.getClass();
                h13Var.getClass();
                h13Var.b(n92Var);
                break;
            case 19:
                break;
            case 20:
                int iIntValue7 = ((Integer) obj).intValue();
                m38 m38Var = (m38) obj2;
                m38Var.getClass();
                break;
            case 21:
                int iIntValue8 = ((Integer) obj).intValue();
                sp5 sp5Var = (sp5) obj2;
                sp5Var.getClass();
                break;
            case 22:
                break;
            case 23:
                int iIntValue9 = ((Integer) obj).intValue();
                kz2 kz2Var = (kz2) obj2;
                kz2Var.getClass();
                break;
            case 24:
                int iIntValue10 = ((Integer) obj).intValue();
                sp5 sp5Var2 = (sp5) obj2;
                sp5Var2.getClass();
                break;
            case 25:
                int iIntValue11 = ((Integer) obj).intValue();
                sp5 sp5Var3 = (sp5) obj2;
                sp5Var3.getClass();
                break;
            case 26:
                ((Integer) obj).getClass();
                pc1 pc1Var = (pc1) obj2;
                pc1Var.getClass();
                break;
            case 27:
                ((Integer) obj2).getClass();
                a52.b(o42.t0(1), (lf1) obj);
                break;
            case 28:
                ((Integer) obj2).getClass();
                qv3.g(o42.t0(1), (lf1) obj);
                break;
            default:
                ((Integer) obj2).getClass();
                cw3.b(o42.t0(1), (lf1) obj);
                break;
        }
        return dj9Var;
    }

    public /* synthetic */ ne1(int i, byte b) {
        this.X = b;
    }
}
