package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class z05 implements h13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ String Y;
    public final /* synthetic */ String Z;
    public final /* synthetic */ String h0;
    public final /* synthetic */ String i0;

    public /* synthetic */ z05(String str, String str2, String str3, String str4, byte b) {
        this.X = b;
        this.Y = str;
        this.Z = str2;
        this.h0 = str3;
        this.i0 = str4;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) throws Exception {
        rm7 rm7VarZ0;
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        String str = this.i0;
        String str2 = this.h0;
        String str3 = this.Z;
        String str4 = this.Y;
        pm7 pm7Var = (pm7) obj;
        switch (b) {
            case 0:
                pm7Var.getClass();
                rm7VarZ0 = pm7Var.z0("UPDATE lyrics SET translation = ?, translationLang = ?, translationMode = ? WHERE songId = ?");
                try {
                    if (str4 == null) {
                        rm7VarZ0.h(1);
                    } else {
                        rm7VarZ0.C(1, str4);
                    }
                    if (str3 == null) {
                        rm7VarZ0.h(2);
                    } else {
                        rm7VarZ0.C(2, str3);
                    }
                    if (str2 == null) {
                        rm7VarZ0.h(3);
                    } else {
                        rm7VarZ0.C(3, str2);
                    }
                    rm7VarZ0.C(4, str);
                    rm7VarZ0.u0();
                    return dj9Var;
                } catch (Throwable th) {
                    throw th;
                }
            default:
                pm7Var.getClass();
                rm7VarZ0 = pm7Var.z0("UPDATE song SET title = ?, artistNames = ?, artistIds = ? WHERE id = ?");
                try {
                    rm7VarZ0.C(1, str4);
                    rm7VarZ0.C(2, str3);
                    rm7VarZ0.C(3, str2);
                    rm7VarZ0.C(4, str);
                    rm7VarZ0.u0();
                    return dj9Var;
                } finally {
                    rm7VarZ0.close();
                }
        }
    }
}
