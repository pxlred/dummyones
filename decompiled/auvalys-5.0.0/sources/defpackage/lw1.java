package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class lw1 implements x75 {
    public final /* synthetic */ byte X;
    public final x75 Y;
    public final Enum Z;
    public final Enum h0;

    public /* synthetic */ lw1(x75 x75Var, Enum r2, Enum r3, byte b) {
        this.X = b;
        this.Y = x75Var;
        this.Z = r2;
        this.h0 = r3;
    }

    @Override // defpackage.x75
    public final int E(int i) {
        switch (this.X) {
        }
        return this.Y.E(i);
    }

    @Override // defpackage.x75
    public final int P(int i) {
        switch (this.X) {
        }
        return this.Y.P(i);
    }

    @Override // defpackage.x75
    public final ud6 S(long j) {
        byte b = this.X;
        Enum r1 = this.Z;
        Enum r2 = this.h0;
        x75 x75Var = this.Y;
        switch (b) {
            case 0:
                pt3 pt3Var = (pt3) r2;
                lt3 lt3Var = (lt3) r1;
                lt3 lt3Var2 = lt3.Y;
                if (pt3Var == pt3.X) {
                    return new pq2(lt3Var == lt3Var2 ? x75Var.P(qi1.g(j)) : x75Var.E(qi1.g(j)), qi1.c(j) ? qi1.g(j) : 32767, (byte) 0);
                }
                return new pq2(qi1.d(j) ? qi1.h(j) : 32767, lt3Var == lt3Var2 ? x75Var.j(qi1.h(j)) : x75Var.s0(qi1.h(j)), (byte) 0);
            case 1:
                i85 i85Var = (i85) r2;
                h85 h85Var = (h85) r1;
                h85 h85Var2 = h85.Y;
                if (i85Var == i85.X) {
                    return new pq2(h85Var == h85Var2 ? x75Var.P(qi1.g(j)) : x75Var.E(qi1.g(j)), qi1.c(j) ? qi1.g(j) : 32767, (byte) 1);
                }
                return new pq2(qi1.d(j) ? qi1.h(j) : 32767, h85Var == h85Var2 ? x75Var.j(qi1.h(j)) : x75Var.s0(qi1.h(j)), (byte) 1);
            default:
                cw5 cw5Var = (cw5) r2;
                bw5 bw5Var = (bw5) r1;
                bw5 bw5Var2 = bw5.Y;
                if (cw5Var == cw5.X) {
                    return new pq2(bw5Var == bw5Var2 ? x75Var.P(qi1.g(j)) : x75Var.E(qi1.g(j)), qi1.c(j) ? qi1.g(j) : 32767, (byte) 2);
                }
                return new pq2(qi1.d(j) ? qi1.h(j) : 32767, bw5Var == bw5Var2 ? x75Var.j(qi1.h(j)) : x75Var.s0(qi1.h(j)), (byte) 2);
        }
    }

    @Override // defpackage.x75
    public final Object Z() {
        switch (this.X) {
        }
        return this.Y.Z();
    }

    @Override // defpackage.x75
    public final int j(int i) {
        switch (this.X) {
        }
        return this.Y.j(i);
    }

    @Override // defpackage.x75
    public final int s0(int i) {
        switch (this.X) {
        }
        return this.Y.s0(i);
    }
}
