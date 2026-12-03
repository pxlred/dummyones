package defpackage;

import android.content.Context;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class nc implements f13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ int Y;
    public final /* synthetic */ Object Z;
    public final /* synthetic */ Object h0;

    public /* synthetic */ nc(int i, Object obj, Object obj2, byte b) {
        this.X = b;
        this.Y = i;
        this.Z = obj;
        this.h0 = obj2;
    }

    @Override // defpackage.f13
    public final Object a() {
        switch (this.X) {
            case 0:
                ((mu7) this.Z).c(this.Y, (List) this.h0);
                break;
            case 1:
                int i = this.Y;
                b86 b86Var = (b86) this.Z;
                zq5 zq5Var = (zq5) this.h0;
                b86Var.i(i);
                zq5Var.setValue(Boolean.FALSE);
                break;
            case 2:
                int i2 = this.Y;
                String str = (String) this.Z;
                bg2 bg2Var = (bg2) this.h0;
                tx7[] tx7VarArr = new tx7[i2];
                for (int i3 = 0; i3 < i2; i3++) {
                    tx7VarArr[i3] = n62.r(str + '.' + bg2Var.e[i3], cq8.l, new tx7[0]);
                }
                break;
            case 3:
                ArrayList arrayList = (ArrayList) this.Z;
                int i4 = this.Y;
                va3 va3Var = (va3) this.h0;
                sp5 sp5Var = (sp5) arrayList.get(i4);
                bh5 bh5Var = new bh5(null, null, Long.valueOf(va3Var.a), false, null, 55);
                sp5Var.getClass();
                u02.G0 = new g76(sp5Var, bh5Var);
                b14.c(sp5Var);
                break;
            case 4:
                ((it6) this.Z).p0(((w69) this.h0).a, false, new hg(this.Y, (byte) 10));
                break;
            case 5:
                th6.j(((wp7) this.Z).b, (ArrayList) this.h0, this.Y, 4);
                break;
            case 6:
                aj0 aj0Var = (aj0) this.Z;
                int i5 = this.Y;
                Context context = (Context) this.h0;
                aj0Var.c1(r62.d, Integer.valueOf(i5));
                context.getClass();
                try {
                    context.getSharedPreferences("downloads_images", 0).edit().putInt("image_cache_max_mb", i5).apply();
                } catch (Throwable unused) {
                }
                break;
            default:
                bq bqVar = (bq) this.Z;
                int i6 = this.Y;
                Context context2 = (Context) this.h0;
                ck1 ck1Var = bqVar.b;
                px1 px1Var = w32.a;
                rr5.Y(ck1Var, mw1.Z, null, new pd3(i6, context2, bqVar, null), 2);
                break;
        }
        return dj9.a;
    }

    public /* synthetic */ nc(Object obj, int i, Object obj2, byte b) {
        this.X = b;
        this.Z = obj;
        this.Y = i;
        this.h0 = obj2;
    }

    public /* synthetic */ nc(Object obj, Object obj2, int i, byte b) {
        this.X = b;
        this.Z = obj;
        this.h0 = obj2;
        this.Y = i;
    }
}
