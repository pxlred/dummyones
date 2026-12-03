package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class h12 implements h13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ int Y;
    public final /* synthetic */ Object Z;
    public final /* synthetic */ Object h0;
    public final /* synthetic */ Object i0;

    public /* synthetic */ h12(ud6[] ud6VarArr, el7 el7Var, int i, int[] iArr) {
        this.X = (byte) 3;
        this.Z = ud6VarArr;
        this.h0 = el7Var;
        this.Y = i;
        this.i0 = iArr;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        byte b = this.X;
        int i = 0;
        dj9 dj9Var = dj9.a;
        Object obj2 = this.i0;
        int i2 = this.Y;
        Object obj3 = this.h0;
        Object obj4 = this.Z;
        switch (b) {
            case 0:
                rs3 rs3Var = (rs3) obj3;
                hq5 hq5Var = (hq5) obj2;
                if (obj == ((j12) obj4)) {
                    qi0.p("A derived state calculation cannot read itself");
                    break;
                } else {
                    if (obj instanceof yj8) {
                        int i3 = rs3Var.a - i2;
                        int iD = hq5Var.d(obj);
                        hq5Var.g(Math.min(i3, iD >= 0 ? hq5Var.c[iD] : Integer.MAX_VALUE), obj);
                    }
                    break;
                }
            case 1:
                af3 af3Var = (af3) obj4;
                e85 e85Var = (e85) obj3;
                ud6 ud6Var = (ud6) obj2;
                td6 td6Var = (td6) obj;
                int i4 = af3Var.c;
                t59 t59Var = af3Var.b;
                wd9 wd9Var = af3Var.d;
                d79 d79Var = (d79) af3Var.e.a();
                t59Var.a(q26.Y, ym8.m(td6Var, i4, wd9Var, d79Var != null ? d79Var.a : null, e85Var.getLayoutDirection() == y64.Y, ud6Var.X), i2, ud6Var.X);
                td6.C(td6Var, ud6Var, Math.round(-t59Var.a.h()), 0);
                break;
            case 2:
                ((no5) obj4).h((xi0) obj3, ((yc7) obj2).X, i2, ((Integer) obj).intValue());
                break;
            default:
                ud6[] ud6VarArr = (ud6[]) obj4;
                el7 el7Var = (el7) obj3;
                int[] iArr = (int[]) obj2;
                td6 td6Var2 = (td6) obj;
                int length = ud6VarArr.length;
                int i5 = 0;
                while (i < length) {
                    ud6 ud6Var2 = ud6VarArr[i];
                    int i6 = i5 + 1;
                    ud6Var2.getClass();
                    Object objZ = ud6Var2.Z();
                    al7 al7Var = objZ instanceof al7 ? (al7) objZ : null;
                    tp1 tp1Var = al7Var != null ? al7Var.c : null;
                    td6Var2.x(ud6Var2, iArr[i5], tp1Var != null ? tp1Var.O(i2, ud6Var2.Y, y64.X) : el7Var.b.a(ud6Var2.Y, i2), 0.0f);
                    i++;
                    i5 = i6;
                }
                break;
        }
        return dj9Var;
    }

    public /* synthetic */ h12(byte b, int i, Object obj, Object obj2, Object obj3) {
        this.X = b;
        this.Z = obj;
        this.h0 = obj2;
        this.i0 = obj3;
        this.Y = i;
    }
}
