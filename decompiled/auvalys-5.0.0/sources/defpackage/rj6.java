package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class rj6 implements h13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ String Y;
    public final /* synthetic */ long Z;
    public final /* synthetic */ String h0;

    public /* synthetic */ rj6(String str, long j, String str2, byte b) {
        this.X = b;
        this.Y = str;
        this.Z = j;
        this.h0 = str2;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) throws Exception {
        rm7 rm7VarZ0;
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        String str = this.h0;
        long j = this.Z;
        String str2 = this.Y;
        pm7 pm7Var = (pm7) obj;
        switch (b) {
            case 0:
                pm7Var.getClass();
                rm7VarZ0 = pm7Var.z0("UPDATE playlist SET title = ?, updatedAt = ? WHERE id = ?");
                try {
                    rm7VarZ0.C(1, str2);
                    rm7VarZ0.g(2, j);
                    rm7VarZ0.C(3, str);
                    rm7VarZ0.u0();
                    return dj9Var;
                } finally {
                    rm7VarZ0.close();
                }
            case 1:
                pm7Var.getClass();
                rm7VarZ0 = pm7Var.z0("UPDATE playlist SET thumbnailUrl = ?, updatedAt = ? WHERE id = ?");
                try {
                    if (str2 == null) {
                        rm7VarZ0.h(1);
                    } else {
                        rm7VarZ0.C(1, str2);
                    }
                    rm7VarZ0.g(2, j);
                    rm7VarZ0.C(3, str);
                    rm7VarZ0.u0();
                    return dj9Var;
                } finally {
                }
            default:
                pm7Var.getClass();
                rm7VarZ0 = pm7Var.z0("UPDATE artist SET thumbnailUrl = ?, updatedAt = ? WHERE id = ?");
                try {
                    if (str2 == null) {
                        rm7VarZ0.h(1);
                    } else {
                        rm7VarZ0.C(1, str2);
                    }
                    rm7VarZ0.g(2, j);
                    rm7VarZ0.C(3, str);
                    rm7VarZ0.u0();
                    return dj9Var;
                } finally {
                }
        }
    }
}
