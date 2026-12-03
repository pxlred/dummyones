package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class e51 implements h13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ long Y;
    public final /* synthetic */ long Z;
    public final /* synthetic */ String h0;

    public /* synthetic */ e51(long j, long j2, String str) {
        this.X = (byte) 0;
        this.h0 = str;
        this.Y = j;
        this.Z = j2;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) throws Exception {
        rm7 rm7VarZ0;
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        String str = this.h0;
        long j = this.Z;
        long j2 = this.Y;
        pm7 pm7Var = (pm7) obj;
        switch (b) {
            case 0:
                pm7Var.getClass();
                rm7VarZ0 = pm7Var.z0("SELECT COUNT(*) FROM play_event WHERE songId = ? AND startedAt >= ? AND startedAt < ?");
                try {
                    rm7VarZ0.C(1, str);
                    rm7VarZ0.g(2, j2);
                    rm7VarZ0.g(3, j);
                    int i = rm7VarZ0.u0() ? (int) rm7VarZ0.getLong(0) : 0;
                    rm7VarZ0.close();
                    return Integer.valueOf(i);
                } finally {
                }
            case 1:
                pm7Var.getClass();
                rm7VarZ0 = pm7Var.z0("UPDATE download SET bytes = ?, totalBytes = ? WHERE songId = ?");
                try {
                    rm7VarZ0.g(1, j2);
                    rm7VarZ0.g(2, j);
                    rm7VarZ0.C(3, str);
                    rm7VarZ0.u0();
                    return dj9Var;
                } finally {
                }
            case 2:
                pm7Var.getClass();
                rm7VarZ0 = pm7Var.z0("UPDATE song SET playCount = playCount + 1, totalPlayMs = totalPlayMs + ?, lastPlayedAt = ? WHERE id = ?");
                try {
                    rm7VarZ0.g(1, j2);
                    rm7VarZ0.g(2, j);
                    rm7VarZ0.C(3, str);
                    rm7VarZ0.u0();
                    return dj9Var;
                } finally {
                }
            default:
                pm7Var.getClass();
                rm7VarZ0 = pm7Var.z0("UPDATE song SET playCount = playCount + 1, totalPlayMs = totalPlayMs + ?, lastPlayedAt = MAX(COALESCE(lastPlayedAt, 0), ?) WHERE id = ?");
                try {
                    rm7VarZ0.g(1, j2);
                    rm7VarZ0.g(2, j);
                    rm7VarZ0.C(3, str);
                    rm7VarZ0.u0();
                    return dj9Var;
                } finally {
                }
        }
    }

    public /* synthetic */ e51(long j, long j2, String str, byte b) {
        this.X = b;
        this.Y = j;
        this.Z = j2;
        this.h0 = str;
    }
}
