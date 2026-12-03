package defpackage;

import android.graphics.Path;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class w41 implements h13 {
    public final /* synthetic */ byte X = 0;
    public final /* synthetic */ int Y;
    public final /* synthetic */ int Z;
    public final /* synthetic */ Object h0;

    public /* synthetic */ w41(int i, long[] jArr, int i2) {
        this.Y = i;
        this.h0 = jArr;
        this.Z = i2;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        int i = this.Z;
        int i2 = this.Y;
        Object obj2 = this.h0;
        switch (b) {
            case 0:
                gc7 gc7Var = (gc7) obj;
                gc7Var.getClass();
                gc7Var.b(Integer.valueOf(i2), "s");
                gc7Var.d("p", (long[]) obj2, i);
                break;
            default:
                sj sjVar = (sj) obj2;
                o76 o76Var = (o76) obj;
                nj njVar = o76Var.a;
                int iD = o76Var.d(i2);
                int iD2 = o76Var.d(i);
                CharSequence charSequence = njVar.e;
                if (iD < 0 || iD > iD2 || iD2 > charSequence.length()) {
                    int length = charSequence.length();
                    StringBuilder sbU = u06.u("start(", iD, ") or end(", iD2, ") is out of range [0..");
                    sbU.append(length);
                    sbU.append("], or start > end!");
                    hq3.a(sbU.toString());
                }
                Path path = new Path();
                a79 a79Var = njVar.d;
                a79Var.f.getSelectionPath(iD, iD2, path);
                int i3 = a79Var.h;
                if (i3 != 0 && !path.isEmpty()) {
                    path.offset(0.0f, i3);
                }
                if (0.0f != 0.0f && !path.isEmpty()) {
                    path.offset(0.0f, 0.0f);
                }
                sj sjVar2 = new sj(path);
                float f = o76Var.f;
                sjVar2.m((Float.floatToRawIntBits(0.0f) << 32) | (Float.floatToRawIntBits(f) & 4294967295L));
                sj.a(sjVar, sjVar2);
                break;
        }
        return dj9Var;
    }

    public /* synthetic */ w41(sj sjVar, int i, int i2) {
        this.h0 = sjVar;
        this.Y = i;
        this.Z = i2;
    }
}
