package defpackage;

import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class yj7 extends m74 {
    public static final yj7 c = new yj7("Undefined intrinsics block and it is required", 0);
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ yj7(String str, byte b) {
        super(str);
        this.b = b;
    }

    @Override // defpackage.b85
    public final c85 b(e85 e85Var, List list, long j) {
        switch (this.b) {
            case 0:
                int size = list.size();
                he2 he2Var = he2.X;
                if (size == 0) {
                    return e85Var.c0(qi1.j(j), qi1.i(j), he2Var, new mc7((byte) 8));
                }
                if (size == 1) {
                    ud6 ud6VarS = ((x75) list.get(0)).S(j);
                    return e85Var.c0(ri1.g(ud6VarS.X, j), ri1.f(ud6VarS.Y, j), he2Var, new z0(ud6VarS, (byte) 21));
                }
                ArrayList arrayList = new ArrayList(list.size());
                int size2 = list.size();
                int iMax = 0;
                int iMax2 = 0;
                for (int i = 0; i < size2; i++) {
                    ud6 ud6VarS2 = ((x75) list.get(i)).S(j);
                    iMax = Math.max(ud6VarS2.X, iMax);
                    iMax2 = Math.max(ud6VarS2.Y, iMax2);
                    arrayList.add(ud6VarS2);
                }
                return e85Var.c0(ri1.g(iMax, j), ri1.f(iMax2, j), he2Var, new sh(arrayList, (byte) 10));
            default:
                throw new IllegalStateException("Undefined measure and it is required");
        }
    }
}
