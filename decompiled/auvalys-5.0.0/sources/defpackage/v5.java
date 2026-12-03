package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class v5 implements h13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ int Y;
    public final /* synthetic */ long Z;
    public final /* synthetic */ long h0;
    public final /* synthetic */ String i0;

    public /* synthetic */ v5(long j, int i, String str, long j2) {
        this.X = (byte) 1;
        this.Y = i;
        this.Z = j;
        this.h0 = j2;
        this.i0 = str;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) throws Exception {
        rm7 rm7VarZ0;
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        String str = this.i0;
        long j = this.h0;
        int i = this.Y;
        long j2 = this.Z;
        pm7 pm7Var = (pm7) obj;
        switch (b) {
            case 0:
                pm7Var.getClass();
                rm7VarZ0 = pm7Var.z0("UPDATE song SET totalPlayMs = totalPlayMs + ?, playCount = playCount + ?, lastPlayedAt = MAX(COALESCE(lastPlayedAt, 0), ?) WHERE id = ?");
                try {
                    rm7VarZ0.g(1, j2);
                    rm7VarZ0.g(2, i);
                    rm7VarZ0.g(3, j);
                    rm7VarZ0.C(4, str);
                    rm7VarZ0.u0();
                    return dj9Var;
                } finally {
                }
            case 1:
                pm7Var.getClass();
                rm7VarZ0 = pm7Var.z0("UPDATE song SET playCount = playCount + ?, totalPlayMs = totalPlayMs + ?, lastPlayedAt = MAX(COALESCE(lastPlayedAt, 0), ?) WHERE id = ?");
                try {
                    rm7VarZ0.g(1, i);
                    rm7VarZ0.g(2, j2);
                    rm7VarZ0.g(3, j);
                    rm7VarZ0.C(4, str);
                    rm7VarZ0.u0();
                    return dj9Var;
                } finally {
                }
            default:
                pm7Var.getClass();
                rm7VarZ0 = pm7Var.z0("UPDATE song SET totalPlayMs = totalPlayMs + ?, playCount = playCount + ?, lastPlayedAt = MAX(IFNULL(lastPlayedAt, 0), ?) WHERE id = ?");
                try {
                    rm7VarZ0.g(1, j2);
                    rm7VarZ0.g(2, i);
                    rm7VarZ0.g(3, j);
                    rm7VarZ0.C(4, str);
                    rm7VarZ0.u0();
                    return dj9Var;
                } finally {
                }
        }
    }

    public /* synthetic */ v5(long j, int i, long j2, String str, byte b) {
        this.X = b;
        this.Z = j;
        this.Y = i;
        this.h0 = j2;
        this.i0 = str;
    }
}
