package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class pj6 implements h13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ long Y;
    public final /* synthetic */ String Z;

    public /* synthetic */ pj6(long j, String str, byte b) {
        this.X = b;
        this.Y = j;
        this.Z = str;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) throws Exception {
        rm7 rm7VarZ0;
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        String str = this.Z;
        long j = this.Y;
        pm7 pm7Var = (pm7) obj;
        switch (b) {
            case 0:
                pm7Var.getClass();
                rm7VarZ0 = pm7Var.z0("UPDATE playlist SET updatedAt = ? WHERE id = ?");
                try {
                    rm7VarZ0.g(1, j);
                    rm7VarZ0.C(2, str);
                    rm7VarZ0.u0();
                    return dj9Var;
                } finally {
                }
            case 1:
                pm7Var.getClass();
                rm7VarZ0 = pm7Var.z0("UPDATE song_remote SET positionMs = ?, episode = 1 WHERE songId = ?");
                try {
                    rm7VarZ0.g(1, j);
                    rm7VarZ0.C(2, str);
                    rm7VarZ0.u0();
                    return dj9Var;
                } finally {
                }
            case 2:
                pm7Var.getClass();
                rm7VarZ0 = pm7Var.z0("UPDATE song SET likedAt = ?, addedAt = COALESCE(addedAt, ?) WHERE id = ?");
                try {
                    rm7VarZ0.g(1, j);
                    rm7VarZ0.g(2, j);
                    rm7VarZ0.C(3, str);
                    rm7VarZ0.u0();
                    return dj9Var;
                } finally {
                }
            case 3:
                pm7Var.getClass();
                rm7VarZ0 = pm7Var.z0("UPDATE album SET savedAt = ? WHERE id = ?");
                try {
                    rm7VarZ0.g(1, j);
                    rm7VarZ0.C(2, str);
                    rm7VarZ0.u0();
                    return dj9Var;
                } finally {
                }
            case 4:
                pm7Var.getClass();
                rm7VarZ0 = pm7Var.z0("UPDATE artist SET followedAt = ? WHERE id = ?");
                try {
                    rm7VarZ0.g(1, j);
                    rm7VarZ0.C(2, str);
                    rm7VarZ0.u0();
                    return dj9Var;
                } finally {
                }
            case 5:
                pm7Var.getClass();
                rm7VarZ0 = pm7Var.z0("UPDATE playlist SET updatedAt = ? WHERE id = ?");
                try {
                    rm7VarZ0.g(1, j);
                    rm7VarZ0.C(2, str);
                    rm7VarZ0.u0();
                    return dj9Var;
                } finally {
                }
            case 6:
                pm7Var.getClass();
                rm7VarZ0 = pm7Var.z0("UPDATE song SET likedAt = ? WHERE id = ?");
                try {
                    rm7VarZ0.g(1, j);
                    rm7VarZ0.C(2, str);
                    rm7VarZ0.u0();
                    return dj9Var;
                } finally {
                }
            default:
                pm7Var.getClass();
                rm7VarZ0 = pm7Var.z0("UPDATE album SET updatedAt = ? WHERE id = ?");
                try {
                    rm7VarZ0.g(1, j);
                    rm7VarZ0.C(2, str);
                    rm7VarZ0.u0();
                    return dj9Var;
                } finally {
                }
        }
    }
}
