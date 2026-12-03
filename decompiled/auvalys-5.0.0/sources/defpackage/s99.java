package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class s99 implements h13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ ca9 Y;

    public /* synthetic */ s99(ca9 ca9Var, byte b) {
        this.X = b;
        this.Y = ca9Var;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        ca9 ca9Var = this.Y;
        switch (b) {
            case 0:
                if (((ov2) obj).b() && (ca9Var instanceof xe)) {
                    ((xe) ca9Var).q(false);
                    break;
                }
                break;
            case 1:
                if (((ov2) obj).b() && (ca9Var instanceof xe)) {
                    ((xe) ca9Var).q(false);
                    break;
                }
                break;
            case 2:
                ev2 ev2Var = (ev2) obj;
                if (ca9Var instanceof xe) {
                    xe xeVar = (xe) ca9Var;
                    if (((Boolean) xeVar.h0.getValue()).booleanValue()) {
                        ev2Var.h(xeVar.i0);
                        break;
                    }
                }
                break;
            default:
                if (((ov2) obj).b() && (ca9Var instanceof xe)) {
                    ((xe) ca9Var).q(false);
                    break;
                }
                break;
        }
        return dj9Var;
    }
}
