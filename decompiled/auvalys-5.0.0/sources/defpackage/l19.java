package defpackage;

import java.util.Comparator;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class l19 implements Comparator {
    public final /* synthetic */ byte X;
    public final /* synthetic */ Comparator Y;

    public /* synthetic */ l19(Comparator comparator, byte b) {
        this.X = b;
        this.Y = comparator;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        byte b = this.X;
        Comparator comparator = this.Y;
        switch (b) {
            case 0:
                int iCompare = ((sp7) comparator).compare(obj, obj2);
                if (iCompare != 0) {
                    return iCompare;
                }
                nz8 nz8Var = ((e19) obj2).b;
                nz8Var.getClass();
                Long lValueOf = Long.valueOf(nz8Var.b);
                nz8 nz8Var2 = ((e19) obj).b;
                nz8Var2.getClass();
                return lValueOf.compareTo(Long.valueOf(nz8Var2.b));
            case 1:
                int iCompare2 = ((l19) comparator).compare(obj, obj2);
                if (iCompare2 != 0) {
                    return iCompare2;
                }
                nz8 nz8Var3 = ((e19) obj2).b;
                nz8Var3.getClass();
                Integer numValueOf = Integer.valueOf(nz8Var3.c.size());
                nz8 nz8Var4 = ((e19) obj).b;
                nz8Var4.getClass();
                return numValueOf.compareTo(Integer.valueOf(nz8Var4.c.size()));
            default:
                int iCompare3 = ((sp7) comparator).compare(obj, obj2);
                return iCompare3 != 0 ? iCompare3 : Integer.valueOf(((j19) obj2).f).compareTo(Integer.valueOf(((j19) obj).f));
        }
    }
}
