package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class c6 implements h13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ String Y;
    public final /* synthetic */ String Z;
    public final /* synthetic */ int h0;

    public /* synthetic */ c6(byte b, int i, String str, String str2) {
        this.X = b;
        this.Y = str;
        this.Z = str2;
        this.h0 = i;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) throws Exception {
        rm7 rm7VarZ0;
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        int i = this.h0;
        String str = this.Z;
        String str2 = this.Y;
        pm7 pm7Var = (pm7) obj;
        switch (b) {
            case 0:
                pm7Var.getClass();
                rm7VarZ0 = pm7Var.z0("UPDATE playlist_song SET setVideoId = ? WHERE playlistId = ? AND position = ?");
                try {
                    rm7VarZ0.C(1, str2);
                    rm7VarZ0.C(2, str);
                    rm7VarZ0.g(3, i);
                    rm7VarZ0.u0();
                    return dj9Var;
                } finally {
                    rm7VarZ0.close();
                }
            default:
                pm7Var.getClass();
                rm7VarZ0 = pm7Var.z0("UPDATE playlist_song SET setVideoId = ? WHERE playlistId = ? AND position = ?");
                try {
                    if (str2 == null) {
                        rm7VarZ0.h(1);
                    } else {
                        rm7VarZ0.C(1, str2);
                    }
                    rm7VarZ0.C(2, str);
                    rm7VarZ0.g(3, i);
                    rm7VarZ0.u0();
                    return dj9Var;
                } catch (Throwable th) {
                    throw th;
                }
        }
    }
}
