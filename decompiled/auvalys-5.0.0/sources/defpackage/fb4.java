package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class fb4 implements h13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ hb4 Y;

    public /* synthetic */ fb4(hb4 hb4Var, byte b) {
        this.X = b;
        this.Y = hb4Var;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        byte b = this.X;
        hb4 hb4Var = this.Y;
        switch (b) {
            case 0:
                ja4 ja4Var = (ja4) hb4Var.s0.a();
                int iA = ja4Var.a();
                int i = 0;
                while (true) {
                    if (i >= iA) {
                        i = -1;
                    } else if (!ja4Var.c(i).equals(obj)) {
                        i++;
                    }
                }
                return Integer.valueOf(i);
            default:
                int iIntValue = ((Integer) obj).intValue();
                ja4 ja4Var2 = (ja4) hb4Var.s0.a();
                if (iIntValue < 0 || iIntValue >= ja4Var2.a()) {
                    jq3.a("Can't scroll to index " + iIntValue + ", it is out of bounds [0, " + ja4Var2.a() + ")");
                }
                rr5.Y(hb4Var.f1(), null, null, new ea0((byte) 2, iIntValue, null, hb4Var), 3);
                return Boolean.TRUE;
        }
    }
}
