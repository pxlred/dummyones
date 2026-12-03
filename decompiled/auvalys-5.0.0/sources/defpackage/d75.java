package defpackage;

import java.util.Iterator;
import java.util.regex.Matcher;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class d75 extends u0 {
    public final /* synthetic */ byte X;
    public final Object Y;

    public /* synthetic */ d75(Object obj, byte b) {
        this.X = b;
        this.Y = obj;
    }

    @Override // defpackage.u0
    public final int a() {
        byte b = this.X;
        Object obj = this.Y;
        switch (b) {
            case 0:
                return ((e75) obj).a.groupCount() + 1;
            default:
                return ((tb6) obj).Y;
        }
    }

    public b75 b(int i) {
        Matcher matcher = ((e75) this.Y).a;
        ps3 ps3VarN0 = v62.n0(matcher.start(i), matcher.end(i));
        if (ps3VarN0.X < 0) {
            return null;
        }
        String strGroup = matcher.group(i);
        strGroup.getClass();
        return new b75(strGroup, ps3VarN0);
    }

    @Override // defpackage.u0, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        switch (this.X) {
            case 0:
                if (obj == null ? true : obj instanceof b75) {
                    return super.contains((b75) obj);
                }
                return false;
            default:
                return ((tb6) this.Y).containsValue(obj);
        }
    }

    @Override // defpackage.u0, java.util.Collection
    public boolean isEmpty() {
        switch (this.X) {
            case 0:
                return false;
            default:
                return super.isEmpty();
        }
    }

    @Override // java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        switch (this.X) {
            case 0:
                return new de9(new ee9(new tt(r55.Q(this), (byte) 1), new g94(this, (byte) 18)));
            default:
                uf9 uf9Var = ((tb6) this.Y).X;
                vf9[] vf9VarArr = new vf9[8];
                for (int i = 0; i < 8; i++) {
                    vf9VarArr[i] = new wf9((byte) 2);
                }
                return new bc6(uf9Var, vf9VarArr);
        }
    }
}
