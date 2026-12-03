package defpackage;

import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class xk2 implements bl4, pf5 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ List Y;

    public /* synthetic */ xk2(jd7 jd7Var, byte b) {
        this.X = b;
        this.Y = jd7Var;
    }

    @Override // defpackage.bl4
    public void b(Object obj) {
        ((lh6) obj).K(this.Y);
    }

    @Override // defpackage.pf5
    public Object i(tc5 tc5Var, md5 md5Var, int i) {
        byte b = this.X;
        List list = this.Y;
        switch (b) {
        }
        return tc5Var.n(md5Var, list);
    }
}
