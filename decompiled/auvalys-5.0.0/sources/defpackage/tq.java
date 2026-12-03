package defpackage;

import android.database.SQLException;
import java.util.Collections;
import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class tq implements f13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ boolean Y;
    public final /* synthetic */ Object Z;

    public /* synthetic */ tq(boolean z, dj djVar) {
        this.X = (byte) 2;
        this.Y = z;
        this.Z = djVar;
    }

    @Override // defpackage.f13
    public final Object a() {
        xq5 xq5VarI;
        kk7 kk7Var;
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        boolean z = this.Y;
        Object obj = this.Z;
        switch (b) {
            case 0:
                ((pt5) obj).d.setValue(Boolean.valueOf(z));
                break;
            case 1:
                lh1 lh1Var = (lh1) obj;
                String str = z ? "reader" : "writer";
                StringBuilder sb = new StringBuilder();
                sb.append("Timed out attempting to acquire a " + str + " connection.");
                sb.append("\n\nWriter pool:\n");
                lh1Var.Y.d(sb);
                sb.append("Reader pool:");
                sb.append('\n');
                lh1Var.X.d(sb);
                try {
                    w02.B0(5, sb.toString());
                    throw null;
                } catch (SQLException e) {
                    e.printStackTrace();
                    return dj9Var;
                }
            case 2:
                dj djVar = (dj) obj;
                if (z && (xq5VarI = djVar.i()) != null) {
                    ((f28) xq5VarI).i(dj9Var);
                    break;
                }
                break;
            case 3:
                if (((m43) obj) != m43.Y) {
                    break;
                } else {
                    break;
                }
            case 4:
                l0 l0Var = ((wp7) obj).e;
                if (z) {
                    Map mapSingletonMap = Collections.singletonMap("id", "SE");
                    mapSingletonMap.getClass();
                    kk7Var = new kk7("online_playlist", mapSingletonMap);
                } else {
                    Map mapSingletonMap2 = Collections.singletonMap("kind", "later");
                    mapSingletonMap2.getClass();
                    kk7Var = new kk7("auto_playlist", mapSingletonMap2);
                }
                l0Var.b(kk7Var);
                break;
            default:
                ((ej6) obj).t.setValue(Boolean.valueOf(z));
                break;
        }
        return dj9Var;
    }

    public /* synthetic */ tq(Object obj, boolean z, byte b) {
        this.X = b;
        this.Z = obj;
        this.Y = z;
    }
}
