package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ah0 implements ks2 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ r98 Y;

    public /* synthetic */ ah0(r98 r98Var, byte b) {
        this.X = b;
        this.Y = r98Var;
    }

    @Override // defpackage.ks2
    public final Object h(Object obj, ek1 ek1Var) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        r98 r98Var = this.Y;
        switch (b) {
            case 0:
                ws3 ws3Var = (ws3) obj;
                if (!(ws3Var instanceof ff3)) {
                    if (!(ws3Var instanceof gf3)) {
                        if (!(ws3Var instanceof nu2)) {
                            if (!(ws3Var instanceof ou2)) {
                                if (!(ws3Var instanceof gv6)) {
                                    if (!(ws3Var instanceof hv6)) {
                                        if (ws3Var instanceof fv6) {
                                            r98Var.remove(((fv6) ws3Var).a);
                                            break;
                                        }
                                    } else {
                                        r98Var.remove(((hv6) ws3Var).a);
                                        break;
                                    }
                                } else {
                                    r98Var.add(ws3Var);
                                    break;
                                }
                            } else {
                                r98Var.remove(((ou2) ws3Var).a);
                                break;
                            }
                        } else {
                            r98Var.add(ws3Var);
                            break;
                        }
                    } else {
                        r98Var.remove(((gf3) ws3Var).a);
                        break;
                    }
                } else {
                    r98Var.add(ws3Var);
                    break;
                }
                break;
            default:
                ws3 ws3Var2 = (ws3) obj;
                if (!(ws3Var2 instanceof ff3)) {
                    if (!(ws3Var2 instanceof gf3)) {
                        if (!(ws3Var2 instanceof nu2)) {
                            if (!(ws3Var2 instanceof ou2)) {
                                if (!(ws3Var2 instanceof gv6)) {
                                    if (!(ws3Var2 instanceof hv6)) {
                                        if (ws3Var2 instanceof fv6) {
                                            r98Var.remove(((fv6) ws3Var2).a);
                                            break;
                                        }
                                    } else {
                                        r98Var.remove(((hv6) ws3Var2).a);
                                        break;
                                    }
                                } else {
                                    r98Var.add(ws3Var2);
                                    break;
                                }
                            } else {
                                r98Var.remove(((ou2) ws3Var2).a);
                                break;
                            }
                        } else {
                            r98Var.add(ws3Var2);
                            break;
                        }
                    } else {
                        r98Var.remove(((gf3) ws3Var2).a);
                        break;
                    }
                } else {
                    r98Var.add(ws3Var2);
                    break;
                }
                break;
        }
        return dj9Var;
    }
}
