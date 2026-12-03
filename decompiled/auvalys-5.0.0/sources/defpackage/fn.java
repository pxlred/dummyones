package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class fn implements h13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ Object Y;

    public /* synthetic */ fn(Object obj, byte b) {
        this.X = b;
        this.Y = obj;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        byte b = this.X;
        Object obj2 = this.Y;
        switch (b) {
            case 0:
                return Boolean.valueOf(tt3.o0(obj, obj2));
            case 1:
                return Boolean.valueOf(!tt3.o0(obj, obj2));
            case 2:
                ((Integer) obj).getClass();
                return obj2;
            case 3:
                ((Integer) obj).getClass();
                return obj2;
            default:
                ((k42) obj).getClass();
                rf6 rf6Var = rf6.a;
                e86 e86Var = rf6.c;
                if (e86Var.getValue() == null) {
                    e86Var.setValue(obj2);
                }
                return new ca(obj2, (byte) 14);
        }
    }
}
