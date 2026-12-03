package defpackage;

import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class x74 implements vq8 {
    public y64 X = y64.Y;
    public float Y;
    public float Z;
    public final /* synthetic */ c84 h0;

    public x74(c84 c84Var) {
        this.h0 = c84Var;
    }

    @Override // defpackage.vq8
    public final List F(v13 v13Var, Object obj) {
        c84 c84Var = this.h0;
        c84Var.h();
        p74 p74Var = c84Var.X;
        l74 l74Var = p74Var.K0.d;
        l74 l74Var2 = l74.Z;
        l74 l74Var3 = l74.X;
        if (l74Var != l74Var3 && l74Var != l74Var2 && l74Var != l74.Y && l74Var != l74.h0) {
            gq3.b("subcompose can only be used inside the measure or layout blocks");
        }
        tq5 tq5Var = c84Var.k0;
        Object objG = tq5Var.g(obj);
        if (objG == null) {
            objG = (p74) c84Var.n0.k(obj);
            if (objG != null) {
                if (c84Var.s0 <= 0) {
                    gq3.b("Check failed.");
                }
                c84Var.s0--;
            } else {
                objG = c84Var.n(obj);
                if (objG == null) {
                    int i = c84Var.h0;
                    p74 p74Var2 = new p74(2);
                    p74Var.u0 = true;
                    p74Var.B(i, p74Var2);
                    p74Var.u0 = false;
                    objG = p74Var2;
                }
            }
            tq5Var.m(obj, objG);
        }
        p74 p74Var3 = (p74) objG;
        if (i81.M0(c84Var.h0, p74Var.o()) != p74Var3) {
            int i2 = ((dr5) ((jq5) p74Var.o()).Y).i(p74Var3);
            if (i2 < c84Var.h0) {
                gq3.a("Key \"" + obj + "\" was already used. If you are using LazyColumn/Row please make sure you provide a unique key for each item.");
            }
            int i3 = c84Var.h0;
            if (i3 != i2) {
                c84Var.j(i2, i3);
            }
        }
        c84Var.h0++;
        c84Var.m(p74Var3, obj, false, v13Var);
        return (l74Var == l74Var3 || l74Var == l74Var2) ? p74Var3.m() : p74Var3.l();
    }

    @Override // defpackage.e85
    public final c85 L0(int i, int i2, Map map, h13 h13Var, h13 h13Var2) {
        if ((i & (-16777216)) != 0 || ((-16777216) & i2) != 0) {
            gq3.b("Size(" + i + " x " + i2 + ") is out of range. Each dimension must be between 0 and 16777215.");
        }
        return new w74(i, i2, map, h13Var, this, this.h0, h13Var2);
    }

    @Override // defpackage.r02
    public final float a() {
        return this.Y;
    }

    @Override // defpackage.kt3
    public final y64 getLayoutDirection() {
        return this.X;
    }

    @Override // defpackage.r02
    public final float w0() {
        return this.Z;
    }

    @Override // defpackage.kt3
    public final boolean y0() {
        l74 l74Var = this.h0.X.K0.d;
        return l74Var == l74.h0 || l74Var == l74.Y;
    }
}
