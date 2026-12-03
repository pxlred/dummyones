package defpackage;

import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class bo implements b85 {
    public final ko a;
    public boolean b;

    public bo(ko koVar) {
        this.a = koVar;
    }

    @Override // defpackage.b85
    public final int a(kt3 kt3Var, List list, int i) {
        if (list.isEmpty()) {
            return 0;
        }
        int iP = ((x75) list.get(0)).P(i);
        int i2 = 1;
        int size = list.size() - 1;
        if (1 <= size) {
            while (true) {
                int iP2 = ((x75) list.get(i2)).P(i);
                if (iP2 > iP) {
                    iP = iP2;
                }
                if (i2 == size) {
                    break;
                }
                i2++;
            }
        }
        return iP;
    }

    @Override // defpackage.b85
    public final c85 b(e85 e85Var, List list, long j) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        int iMax = 0;
        int iMax2 = 0;
        for (int i = 0; i < size; i++) {
            ud6 ud6VarS = ((x75) list.get(i)).S(j);
            iMax = Math.max(iMax, ud6VarS.X);
            iMax2 = Math.max(iMax2, ud6VarS.Y);
            arrayList.add(ud6VarS);
        }
        boolean zY0 = e85Var.y0();
        ko koVar = this.a;
        if (zY0) {
            this.b = true;
            koVar.a.setValue(new us3((iMax2 & 4294967295L) | (iMax << 32)));
        } else if (!this.b) {
            koVar.a.setValue(new us3((iMax2 & 4294967295L) | (iMax << 32)));
        }
        return e85Var.c0(iMax, iMax2, he2.X, new sh(arrayList, (byte) 1));
    }

    @Override // defpackage.b85
    public final int c(kt3 kt3Var, List list, int i) {
        if (list.isEmpty()) {
            return 0;
        }
        int iE = ((x75) list.get(0)).E(i);
        int i2 = 1;
        int size = list.size() - 1;
        if (1 <= size) {
            while (true) {
                int iE2 = ((x75) list.get(i2)).E(i);
                if (iE2 > iE) {
                    iE = iE2;
                }
                if (i2 == size) {
                    break;
                }
                i2++;
            }
        }
        return iE;
    }

    @Override // defpackage.b85
    public final int d(kt3 kt3Var, List list, int i) {
        if (list.isEmpty()) {
            return 0;
        }
        int iJ = ((x75) list.get(0)).j(i);
        int i2 = 1;
        int size = list.size() - 1;
        if (1 <= size) {
            while (true) {
                int iJ2 = ((x75) list.get(i2)).j(i);
                if (iJ2 > iJ) {
                    iJ = iJ2;
                }
                if (i2 == size) {
                    break;
                }
                i2++;
            }
        }
        return iJ;
    }

    @Override // defpackage.b85
    public final int e(kt3 kt3Var, List list, int i) {
        if (list.isEmpty()) {
            return 0;
        }
        int iS0 = ((x75) list.get(0)).s0(i);
        int i2 = 1;
        int size = list.size() - 1;
        if (1 <= size) {
            while (true) {
                int iS02 = ((x75) list.get(i2)).s0(i);
                if (iS02 > iS0) {
                    iS0 = iS02;
                }
                if (i2 == size) {
                    break;
                }
                i2++;
            }
        }
        return iS0;
    }
}
