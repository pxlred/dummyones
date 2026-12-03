package defpackage;

import android.view.DragEvent;
import android.view.View;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class wh implements View.OnDragListener, j72 {
    public final m72 a;
    public final qt b;
    public final vh c;

    public wh() {
        m72 m72Var = new m72();
        m72Var.u0 = 0L;
        this.a = m72Var;
        this.b = new qt(0);
        this.c = new vh(this);
    }

    @Override // android.view.View.OnDragListener
    public final boolean onDrag(View view, DragEvent dragEvent) {
        or1 or1Var = new or1((Object) dragEvent, (byte) 10);
        int action = dragEvent.getAction();
        nf9 nf9Var = nf9.X;
        qt qtVar = this.b;
        m72 m72Var = this.a;
        switch (action) {
            case 1:
                vc7 vc7Var = new vc7();
                k72 k72Var = new k72(or1Var, m72Var, vc7Var);
                if (k72Var.b(m72Var) == nf9Var) {
                    zl8.k(m72Var, k72Var);
                }
                boolean z = vc7Var.X;
                kt ktVar = new kt(qtVar);
                while (ktVar.hasNext()) {
                    ((m72) ktVar.next()).v1();
                }
                break;
            case 2:
                m72Var.u1(or1Var);
                break;
            case 4:
                x41 x41Var = new x41((Object) or1Var, (byte) 9);
                if (x41Var.b(m72Var) == nf9Var) {
                    zl8.k(m72Var, x41Var);
                }
                qtVar.clear();
                break;
            case 5:
                m72Var.s1();
                break;
            case 6:
                m72Var.t1();
                break;
        }
        return false;
    }
}
