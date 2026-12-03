package defpackage;

import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class ib implements h13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ boolean Y;
    public final /* synthetic */ String Z;

    public /* synthetic */ ib(String str, boolean z) {
        this.X = (byte) 0;
        this.Z = str;
        this.Y = z;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) throws Exception {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        boolean z = this.Y;
        String str = this.Z;
        switch (b) {
            case 0:
                List<qp5> list = (List) obj;
                list.getClass();
                ArrayList arrayList = new ArrayList(j81.r0(list, 10));
                for (qp5 qp5VarA : list) {
                    if (tt3.o0(qp5VarA.a, str)) {
                        qp5VarA = qp5.a(qp5VarA, 0, 0, this.Y, null, null, false, 247);
                    }
                    arrayList.add(qp5VarA);
                }
                return arrayList;
            case 1:
                pm7 pm7Var = (pm7) obj;
                pm7Var.getClass();
                rm7 rm7VarZ0 = pm7Var.z0("UPDATE lyrics SET romanize = ? WHERE songId = ?");
                try {
                    rm7VarZ0.g(1, z ? 1L : 0L);
                    rm7VarZ0.C(2, str);
                    rm7VarZ0.u0();
                    return dj9Var;
                } finally {
                }
            default:
                pm7 pm7Var2 = (pm7) obj;
                pm7Var2.getClass();
                rm7 rm7VarZ02 = pm7Var2.z0("UPDATE playlist SET pinned = ? WHERE id = ?");
                try {
                    rm7VarZ02.g(1, z ? 1L : 0L);
                    rm7VarZ02.C(2, str);
                    rm7VarZ02.u0();
                    return dj9Var;
                } finally {
                }
        }
    }

    public /* synthetic */ ib(byte b, String str, boolean z) {
        this.X = b;
        this.Y = z;
        this.Z = str;
    }
}
