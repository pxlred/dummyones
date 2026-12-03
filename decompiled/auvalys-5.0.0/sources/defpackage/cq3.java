package defpackage;

import java.util.Arrays;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class cq3 extends tm6 {
    public final boolean l;

    public cq3(String str, dq3 dq3Var) {
        super(str, dq3Var, 1);
        this.l = true;
    }

    @Override // defpackage.tm6
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof cq3) {
            tx7 tx7Var = (tx7) obj;
            if (this.a.equals(tx7Var.a())) {
                cq3 cq3Var = (cq3) obj;
                if (cq3Var.l && Arrays.equals((tx7[]) this.j.getValue(), (tx7[]) cq3Var.j.getValue())) {
                    int iF = tx7Var.f();
                    int i = this.c;
                    if (i == iF) {
                        for (int i2 = 0; i2 < i; i2++) {
                            if (tt3.o0(j(i2).a(), tx7Var.j(i2).a()) && tt3.o0(j(i2).e(), tx7Var.j(i2).e())) {
                            }
                        }
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override // defpackage.tx7
    public final boolean h() {
        return this.l;
    }

    @Override // defpackage.tm6
    public final int hashCode() {
        return super.hashCode() * 31;
    }
}
