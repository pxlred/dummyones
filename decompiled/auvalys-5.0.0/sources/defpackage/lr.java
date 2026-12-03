package defpackage;

import java.util.ArrayList;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class lr implements f13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ Object Y;

    public /* synthetic */ lr(Object obj, byte b) {
        this.X = b;
        this.Y = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.f13
    public final Object a() {
        switch (this.X) {
            case 0:
                p81 p81Var = (p81) ((um) this.Y).e();
                long j = p81Var.a;
                break;
            case 1:
                p34 p34Var = kh2.a;
                kh2.c(rt.e1(((pg0) this.Y).b));
                break;
            case 2:
                p34 p34Var2 = kh2.a;
                kh2.c(((oh2) this.Y).b);
                break;
            case 3:
                ArrayList arrayList = ((e33) this.Y).a;
                tq5 tq5Var = new tq5(arrayList.size());
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    c54 c54Var = (c54) arrayList.get(i);
                    Object obj = c54Var.b;
                    int i2 = c54Var.a;
                    Object q24Var = obj != null ? new q24(Integer.valueOf(i2), c54Var.b) : Integer.valueOf(i2);
                    int iF = tq5Var.f(q24Var);
                    boolean z = iF < 0;
                    Object obj2 = z ? null : tq5Var.c[iF];
                    if (obj2 != null) {
                        if (obj2 instanceof lq5) {
                            lq5 lq5Var = (lq5) obj2;
                            lq5Var.a(c54Var);
                            c54Var = lq5Var;
                        } else {
                            Object[] objArr = kx5.a;
                            lq5 lq5Var2 = new lq5(2);
                            lq5Var2.a(obj2);
                            lq5Var2.a(c54Var);
                            c54Var = lq5Var2;
                        }
                    }
                    if (z) {
                        int i3 = ~iF;
                        tq5Var.b[i3] = q24Var;
                        tq5Var.c[i3] = c54Var;
                    } else {
                        tq5Var.c[iF] = c54Var;
                    }
                }
                break;
            case 4:
                break;
            case 5:
                ((aj0) this.Y).c1(cz4.B, Boolean.FALSE);
                break;
            case 6:
                if (b14.a()) {
                    b14.c(m52.T((fc5) this.Y));
                }
                break;
            case 7:
                ql7 ql7Var = (ql7) this.Y;
                nl7 nl7Var = ql7Var instanceof nl7 ? (nl7) ql7Var : null;
                if (nl7Var != null) {
                    oc9 oc9Var = nl7Var.a;
                    if (b14.a()) {
                        b14.c(oc9Var);
                    }
                }
                break;
            case 8:
                ce1 ce1Var = b14.a;
                b14.c(((f67) this.Y).f);
                break;
            default:
                ce1 ce1Var2 = b14.a;
                b14.c((yt) this.Y);
                break;
        }
        return dj9.a;
    }
}
