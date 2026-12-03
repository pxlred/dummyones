package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class u05 implements f13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ v05 Y;

    public /* synthetic */ u05(v05 v05Var, byte b) {
        this.X = b;
        this.Y = v05Var;
    }

    @Override // defpackage.f13
    public final Object a() {
        long jH;
        int iC;
        byte b = this.X;
        v05 v05Var = this.Y;
        switch (b) {
            case 0:
                boolean z = v05Var.h;
                v45 v45Var = v05Var.f;
                l9 l9Var = l9.b;
                if (!z || (iC = v45Var.c((jH = v05Var.c.a.h()))) < 0) {
                    return l9Var;
                }
                if (v05Var.i) {
                    return jH < v45Var.e[iC] ? new l9(new int[]{iC}) : l9Var;
                }
                int i = -1;
                int i2 = -1;
                int i3 = 0;
                int i4 = -1;
                while (iC >= 0 && i3 < 6) {
                    k05 k05Var = (k05) v05Var.g.get(iC);
                    if (!k05Var.f && !rp8.e0(k05Var.a)) {
                        i3++;
                        if (v45Var.b(iC, jH)) {
                            if (i < 0) {
                                i = iC;
                            } else if (i4 < 0) {
                                i4 = iC;
                            } else if (i2 < 0) {
                                i2 = iC;
                            }
                        }
                    }
                    iC--;
                }
                return i < 0 ? l9Var : i4 < 0 ? new l9(new int[]{i}) : i2 < 0 ? new l9(new int[]{i4, i}) : new l9(new int[]{i2, i4, i});
            default:
                v05Var.E.setValue(null);
                return dj9.a;
        }
    }
}
