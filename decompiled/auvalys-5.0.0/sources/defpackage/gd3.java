package defpackage;

import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class gd3 implements h13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ String Y;
    public final /* synthetic */ String Z;

    public /* synthetic */ gd3(String str, String str2, byte b) {
        this.X = b;
        this.Y = str;
        this.Z = str2;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) throws Exception {
        rm7 rm7VarZ0;
        byte b = this.X;
        boolean z = true;
        dj9 dj9Var = dj9.a;
        String str = this.Z;
        String str2 = this.Y;
        switch (b) {
            case 0:
                pm7 pm7Var = (pm7) obj;
                pm7Var.getClass();
                rm7VarZ0 = pm7Var.z0("UPDATE artist SET thumbnailUrl = ? WHERE id = ? AND (thumbnailUrl IS NULL OR thumbnailUrl = '')");
                try {
                    rm7VarZ0.C(1, str2);
                    rm7VarZ0.C(2, str);
                    rm7VarZ0.u0();
                    return dj9Var;
                } finally {
                }
            case 1:
                String str3 = (String) obj;
                str3.getClass();
                gd7 gd7Var = fq4.a;
                str2.getClass();
                str.getClass();
                y34 y34Var = new y34();
                s22.b0(y34Var, "t", "chat.report");
                s22.b0(y34Var, "id", str2);
                s22.b0(y34Var, "reason", str);
                s22.b0(y34Var, "n", rp8.A0(32, str3));
                return y34Var.a().toString();
            case 2:
                js4 js4Var = (js4) obj;
                js4Var.getClass();
                str.getClass();
                if (tt3.o0(js4Var.a, str2) && !tt3.o0(js4Var.b, str)) {
                    z = false;
                }
                return Boolean.valueOf(z);
            case 3:
                fp6 fp6Var = (fp6) obj;
                List list = fp6Var.j;
                fm8 fm8Var = fm8.h0;
                or6 or6Var = fp6Var.a;
                return fp6.a(fp6Var, null, null, null, null, null, null, 0.0f, null, null, i81.a1(new dm8(this.Y, fm8Var, this.Z, or6Var.X / 2.0f, or6Var.Y * 0.42f, 1.0f, 0.0f, false), list), null, null, 0, null, null, 32255);
            case 4:
                pm7 pm7Var2 = (pm7) obj;
                pm7Var2.getClass();
                rm7VarZ0 = pm7Var2.z0("UPDATE song SET localUri = ? WHERE id = ?");
                try {
                    if (str2 == null) {
                        rm7VarZ0.h(1);
                    } else {
                        rm7VarZ0.C(1, str2);
                    }
                    rm7VarZ0.C(2, str);
                    rm7VarZ0.u0();
                    return dj9Var;
                } catch (Throwable th) {
                    throw th;
                }
            case 5:
                pm7 pm7Var3 = (pm7) obj;
                pm7Var3.getClass();
                rm7VarZ0 = pm7Var3.z0("UPDATE play_event SET songId = ? WHERE songId = ?");
                try {
                    rm7VarZ0.C(1, str2);
                    rm7VarZ0.C(2, str);
                    rm7VarZ0.u0();
                    return dj9Var;
                } finally {
                }
            case 6:
                y34 y34Var2 = (y34) obj;
                y34Var2.getClass();
                s22.b0(y34Var2, "continuation", str2);
                if (str != null) {
                    s22.b0(y34Var2, "playlistId", str);
                }
                Boolean bool = Boolean.TRUE;
                s22.Z(y34Var2, "isAudioOnly", bool);
                s22.Z(y34Var2, "enablePersistentPlaylistPanel", bool);
                return dj9Var;
            default:
                y34 y34Var3 = (y34) obj;
                y34Var3.getClass();
                s22.b0(y34Var3, "browseId", str2);
                if (str != null) {
                    s22.b0(y34Var3, "params", str);
                }
                return dj9Var;
        }
    }
}
