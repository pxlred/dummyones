package defpackage;

import android.content.Intent;
import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class sq implements vi1 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ sq(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // defpackage.vi1
    public final void accept(Object obj) {
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                zt5 zt5Var = (zt5) obj2;
                Intent intent = (Intent) obj;
                intent.getClass();
                String action = intent.getAction();
                if (action != null) {
                    int iHashCode = action.hashCode();
                    if (iHashCode != -473278653) {
                        if (iHashCode == 706111072 && action.equals("com.auvalys.music.action.LIBRARY")) {
                            zt5Var.e(2);
                            break;
                        }
                    } else if (action.equals("com.auvalys.music.action.SEARCH")) {
                        zt5Var.e(1);
                        break;
                    }
                }
                break;
            default:
                d40 d40Var = (d40) obj;
                for (Map.Entry entry : ((Map) obj2).entrySet()) {
                    int i = d40Var.b - ((u30) entry.getKey()).f;
                    if (((u30) entry.getKey()).g) {
                        i = -i;
                    }
                    int i2 = rd9.i(i);
                    at8 at8Var = (at8) entry.getValue();
                    at8Var.getClass();
                    kl8.x(new gp5((byte) 2, i2, -1, at8Var));
                }
                break;
        }
    }
}
