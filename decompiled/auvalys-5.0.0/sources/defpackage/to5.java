package defpackage;

import java.util.ArrayList;
import java.util.NoSuchElementException;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class to5 implements kv7 {
    public final cq5 a;
    public final ArrayList b;
    public final int c;
    public final int d;
    public final boolean e;
    public final nu7 f;
    public eq5 g;

    public to5(cq5 cq5Var, ArrayList arrayList, int i, int i2, boolean z, nu7 nu7Var) {
        this.a = cq5Var;
        this.b = arrayList;
        this.c = i;
        this.d = i2;
        this.e = z;
        this.f = nu7Var;
        if (arrayList.size() > 1) {
            return;
        }
        jq3.c("MultiSelectionLayout requires an infoList size greater than 1, was " + arrayList.size() + ".");
    }

    @Override // defpackage.kv7
    public final boolean a() {
        return this.e;
    }

    @Override // defpackage.kv7
    public final zt7 b() {
        return this.e ? k() : i();
    }

    @Override // defpackage.kv7
    public final int c() {
        return this.b.size();
    }

    @Override // defpackage.kv7
    public final zt7 d(long j) {
        eq5 eq5Var = this.g;
        if (eq5Var == null) {
            eq5Var = new eq5();
            ArrayList arrayList = this.b;
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                zt7 zt7Var = (zt7) arrayList.get(i);
                long j2 = zt7Var.a;
                int iC = eq5Var.c(j2);
                Object[] objArr = eq5Var.c;
                Object obj = objArr[iC];
                eq5Var.b[iC] = j2;
                objArr[iC] = zt7Var;
            }
            this.g = eq5Var;
        }
        return (zt7) eq5Var.e(j);
    }

    @Override // defpackage.kv7
    public final nu7 e() {
        return this.f;
    }

    @Override // defpackage.kv7
    public final zt7 f() {
        return j() == vp1.X ? i() : k();
    }

    @Override // defpackage.kv7
    public final void g(k72 k72Var) {
        int iO = o(f().a);
        int iO2 = o((j() == vp1.X ? k() : i()).a);
        int i = iO + 1;
        if (i >= iO2) {
            return;
        }
        while (i < iO2) {
            k72Var.b(this.b.get(i));
            i++;
        }
    }

    @Override // defpackage.kv7
    public final int h() {
        return this.d;
    }

    @Override // defpackage.kv7
    public final zt7 i() {
        return (zt7) this.b.get(p(this.d, false));
    }

    @Override // defpackage.kv7
    public final vp1 j() {
        int i = this.c;
        int i2 = this.d;
        if (i < i2) {
            return vp1.Y;
        }
        if (i > i2) {
            return vp1.X;
        }
        return ((zt7) this.b.get(i / 2)).b();
    }

    @Override // defpackage.kv7
    public final zt7 k() {
        return (zt7) this.b.get(p(this.c, true));
    }

    @Override // defpackage.kv7
    public final int l() {
        return this.c;
    }

    @Override // defpackage.kv7
    public final boolean m(kv7 kv7Var) {
        if (this.f != null && kv7Var != null && (kv7Var instanceof to5)) {
            to5 to5Var = (to5) kv7Var;
            ArrayList arrayList = to5Var.b;
            if (this.e == to5Var.e && this.c == to5Var.c && this.d == to5Var.d) {
                ArrayList arrayList2 = this.b;
                if (arrayList2.size() == arrayList.size()) {
                    int size = arrayList2.size();
                    for (int i = 0; i < size; i++) {
                        zt7 zt7Var = (zt7) arrayList2.get(i);
                        zt7 zt7Var2 = (zt7) arrayList.get(i);
                        if (zt7Var.a != zt7Var2.a || zt7Var.c != zt7Var2.c || zt7Var.d != zt7Var2.d) {
                            return true;
                        }
                    }
                    return false;
                }
            }
        }
        return true;
    }

    @Override // defpackage.kv7
    public final eq5 n(nu7 nu7Var) {
        return o32.y(nu7Var, this.b, new lj5((byte) 8), new gk5(nu7Var, (byte) 1), new so5(nu7Var, (byte) 0));
    }

    public final int o(long j) {
        try {
            return this.a.c(j);
        } catch (NoSuchElementException e) {
            throw new IllegalStateException(um2.i("Invalid selectableId: ", j), e);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int p(int i, boolean z) {
        int iOrdinal = j().ordinal();
        int i2 = z;
        if (iOrdinal == 0) {
            i2 = z == 0 ? 1 : 0;
        } else if (iOrdinal != 1) {
            if (iOrdinal != 2) {
                k91.d();
                return 0;
            }
        }
        return (i - (i2 ^ 1)) / 2;
    }

    public final String toString() {
        boolean z = true;
        float f = (this.c + 1) / 2.0f;
        float f2 = (this.d + 1) / 2.0f;
        vp1 vp1VarJ = j();
        StringBuilder sb = new StringBuilder("[\n\t");
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            zt7 zt7Var = (zt7) arrayList.get(i);
            if (z) {
                z = false;
            } else {
                sb.append(",\n\t");
            }
            i++;
            sb.append(i + " -> " + zt7Var);
        }
        sb.append("\n]");
        String string = sb.toString();
        StringBuilder sb2 = new StringBuilder("MultiSelectionLayout(isStartHandle=");
        sb2.append(this.e);
        sb2.append(", startPosition=");
        sb2.append(f);
        sb2.append(", endPosition=");
        sb2.append(f2);
        sb2.append(", crossed=");
        sb2.append(vp1VarJ);
        sb2.append(", infos=");
        return u06.s(sb2, string, ")");
    }
}
