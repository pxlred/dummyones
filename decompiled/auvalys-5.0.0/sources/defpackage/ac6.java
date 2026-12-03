package defpackage;

import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ac6 extends l3 implements rm3 {
    public final /* synthetic */ byte X;
    public final tb6 Y;

    public /* synthetic */ ac6(tb6 tb6Var, byte b) {
        this.X = b;
        this.Y = tb6Var;
    }

    @Override // defpackage.u0
    public final int a() {
        byte b = this.X;
        tb6 tb6Var = this.Y;
        switch (b) {
        }
        return tb6Var.Y;
    }

    @Override // defpackage.u0, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        byte b = this.X;
        tb6 tb6Var = this.Y;
        switch (b) {
            case 0:
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    Object obj2 = tb6Var.get(entry.getKey());
                    if (obj2 != null) {
                        return obj2.equals(entry.getValue());
                    }
                    if (entry.getValue() == null && tb6Var.containsKey(entry.getKey())) {
                        return true;
                    }
                }
                return false;
            default:
                return tb6Var.containsKey(obj);
        }
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        byte b = this.X;
        tb6 tb6Var = this.Y;
        switch (b) {
            case 0:
                uf9 uf9Var = tb6Var.X;
                vf9[] vf9VarArr = new vf9[8];
                for (int i = 0; i < 8; i++) {
                    vf9VarArr[i] = new wf9((byte) 0);
                }
                return new bc6(uf9Var, vf9VarArr);
            default:
                uf9 uf9Var2 = tb6Var.X;
                vf9[] vf9VarArr2 = new vf9[8];
                for (int i2 = 0; i2 < 8; i2++) {
                    vf9VarArr2[i2] = new wf9((byte) 1);
                }
                return new bc6(uf9Var2, vf9VarArr2);
        }
    }
}
