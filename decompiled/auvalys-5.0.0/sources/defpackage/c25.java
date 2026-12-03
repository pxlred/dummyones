package defpackage;

import android.content.Context;
import android.content.pm.ResolveInfo;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class c25 implements h13 {
    public final /* synthetic */ byte X = 1;
    public final /* synthetic */ boolean Y;
    public final /* synthetic */ long Z;
    public final /* synthetic */ Object h0;
    public final /* synthetic */ Object i0;
    public final /* synthetic */ Object j0;

    public /* synthetic */ c25(up3 up3Var, float[] fArr, q15 q15Var, long j, boolean z) {
        this.h0 = up3Var;
        this.i0 = fArr;
        this.j0 = q15Var;
        this.Z = j;
        this.Y = z;
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x014c, code lost:
    
        if (r6 == false) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x014e, code lost:
    
        r3 = r32;
        defpackage.n92.T0(r8, defpackage.n69.G(new defpackage.g76[]{new defpackage.g76(java.lang.Float.valueOf(r32), new defpackage.p81(-72057594037927936L)), new defpackage.g76(java.lang.Float.valueOf(1.0f), new defpackage.p81(0))}, r3, r3, 14), 0, 0, 0.0f, null, 6, 62);
     */
    @Override // defpackage.h13
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) {
        float f;
        float fB;
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        long j = this.Z;
        Object obj2 = this.j0;
        boolean z = this.Y;
        Object obj3 = this.i0;
        Object obj4 = this.h0;
        switch (b) {
            case 0:
                float[] fArr = (float[]) obj3;
                q15 q15Var = (q15) obj2;
                n92 n92Var = (n92) obj;
                n92Var.getClass();
                float fD0 = n92Var.D0(24.0f);
                float f2 = 8.0f;
                float fD02 = n92Var.D0(8.0f) + n92Var.D0(16.0f);
                float fD03 = n92Var.D0(16.0f);
                float f3 = 2.0f;
                float fIntBitsToFloat = Float.intBitsToFloat((int) (n92Var.b() >> 32)) - (2.0f * fD0);
                float fAbs = (Math.abs((float) Math.sin(((Number) ((pj8) obj4).getValue()).floatValue() * 3.1415927f)) * 0.4f) + 0.6f;
                int length = fArr.length;
                int i = 0;
                while (true) {
                    if (i >= length) {
                        f = 0.0f;
                        break;
                    } else {
                        f = 0.0f;
                        if (n92Var.D0(4.0f) + ((n92Var.D0(f2) + fD02) * i) > Float.intBitsToFloat((int) (n92Var.b() & 4294967295L))) {
                            break;
                        } else {
                            float f4 = fArr[i] * fIntBitsToFloat;
                            int iOrdinal = q15Var.a.ordinal();
                            if (iOrdinal == 0) {
                                fB = fD0;
                            } else if (iOrdinal == 1) {
                                fB = wl1.B(fIntBitsToFloat, f4, f3, fD0);
                            } else if (iOrdinal != 2) {
                                k91.d();
                                break;
                            } else {
                                fB = (fD0 + fIntBitsToFloat) - f4;
                            }
                            long jC = p81.c(j, p81.d(j) * fAbs);
                            float f5 = fAbs;
                            float f6 = fD0;
                            long jFloatToRawIntBits = (Float.floatToRawIntBits(r15) & 4294967295L) | (Float.floatToRawIntBits(fB) << 32);
                            long jFloatToRawIntBits2 = (Float.floatToRawIntBits(f4) << 32) | (Float.floatToRawIntBits(fD03) & 4294967295L);
                            float fD04 = z ? n92Var.D0(8.0f) : 0.0f;
                            n92.M(n92Var, jC, jFloatToRawIntBits, jFloatToRawIntBits2, (Float.floatToRawIntBits(fD04) << 32) | (Float.floatToRawIntBits(fD04) & 4294967295L), null, 0.0f, 240);
                            i++;
                            fIntBitsToFloat = fIntBitsToFloat;
                            length = length;
                            f2 = 8.0f;
                            fAbs = f5;
                            f3 = 2.0f;
                            fD0 = f6;
                        }
                    }
                }
            default:
                r55.p.m((Context) obj4, (ResolveInfo) obj3, Boolean.valueOf(z), (CharSequence) obj2, new q79(j));
                ((h49) obj).close();
                break;
        }
        return dj9Var;
    }

    public /* synthetic */ c25(Context context, ResolveInfo resolveInfo, boolean z, CharSequence charSequence, long j) {
        this.h0 = context;
        this.i0 = resolveInfo;
        this.Y = z;
        this.j0 = charSequence;
        this.Z = j;
    }
}
