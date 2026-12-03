package defpackage;

import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class u88 implements h13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ float Y;
    public final /* synthetic */ xc7 Z;
    public final /* synthetic */ kq7 h0;
    public final /* synthetic */ h13 i0;

    public /* synthetic */ u88(float f, xc7 xc7Var, kq7 kq7Var, h13 h13Var, byte b) {
        this.X = b;
        this.Y = f;
        this.Z = xc7Var;
        this.h0 = kq7Var;
        this.i0 = h13Var;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        float fA;
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        h13 h13Var = this.i0;
        kq7 kq7Var = this.h0;
        xc7 xc7Var = this.Z;
        float f = this.Y;
        po poVar = (po) obj;
        switch (b) {
            case 0:
                float fAbs = Math.abs(((Number) poVar.e.getValue()).floatValue());
                float fAbs2 = Math.abs(f);
                e86 e86Var = poVar.e;
                if (fAbs < fAbs2) {
                    y32.k(poVar, kq7Var, h13Var, ((Number) e86Var.getValue()).floatValue() - xc7Var.X);
                    xc7Var.X = ((Number) e86Var.getValue()).floatValue();
                    break;
                } else {
                    float fT = y32.t(((Number) e86Var.getValue()).floatValue(), f);
                    y32.k(poVar, kq7Var, h13Var, fT - xc7Var.X);
                    poVar.a();
                    xc7Var.X = fT;
                    break;
                }
            default:
                float fT2 = y32.t(((Number) poVar.e.getValue()).floatValue(), f);
                float f2 = fT2 - xc7Var.X;
                try {
                    fA = kq7Var.a(f2);
                } catch (CancellationException unused) {
                    poVar.a();
                    fA = 0.0f;
                }
                h13Var.b(Float.valueOf(fA));
                if (Math.abs(f2 - fA) > 0.5f || fT2 != ((Number) poVar.e.getValue()).floatValue()) {
                    poVar.a();
                }
                xc7Var.X += fA;
                break;
        }
        return dj9Var;
    }
}
