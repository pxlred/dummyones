package defpackage;

import java.util.ArrayList;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ic2 implements vi1 {
    public final /* synthetic */ byte a;
    public Object b;

    public /* synthetic */ ic2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // defpackage.vi1
    public final void accept(Object obj) {
        switch (this.a) {
            case 0:
                ((vi1) this.b).getClass();
                ((vi1) this.b).accept(obj);
                return;
            case 1:
                nw2 nw2Var = (nw2) obj;
                if (nw2Var == null) {
                    nw2Var = new nw2(-3);
                }
                ((yq3) this.b).Z(nw2Var);
                return;
            case 2:
                nw2 nw2Var2 = (nw2) obj;
                synchronized (ow2.c) {
                    try {
                        z48 z48Var = ow2.d;
                        ArrayList arrayList = (ArrayList) z48Var.get((String) this.b);
                        if (arrayList == null) {
                            return;
                        }
                        z48Var.remove((String) this.b);
                        for (int i = 0; i < arrayList.size(); i++) {
                            ((vi1) arrayList.get(i)).accept(nw2Var2);
                        }
                        return;
                    } finally {
                    }
                }
            default:
                ((dt0) this.b).u((c40) obj);
                return;
        }
    }

    public /* synthetic */ ic2() {
        this.a = (byte) 0;
    }
}
