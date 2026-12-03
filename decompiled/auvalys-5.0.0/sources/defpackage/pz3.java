package defpackage;

import ai.onnxruntime.R;
import android.content.Context;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class pz3 implements v13 {
    public final /* synthetic */ byte X = 0;
    public final /* synthetic */ boolean Y;
    public final /* synthetic */ boolean Z;
    public final /* synthetic */ Object h0;
    public final /* synthetic */ Object i0;
    public final /* synthetic */ Object j0;
    public final /* synthetic */ Object k0;
    public final /* synthetic */ Object l0;

    public /* synthetic */ pz3(bq bqVar, String str, bc bcVar, String str2, boolean z, boolean z2, Context context) {
        this.h0 = bqVar;
        this.i0 = str;
        this.k0 = bcVar;
        this.j0 = str2;
        this.Y = z;
        this.Z = z2;
        this.l0 = context;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00e4  */
    @Override // defpackage.v13
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object l(Object obj, Object obj2) {
        boolean z;
        Integer numValueOf;
        Integer num;
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        Object obj3 = this.l0;
        Object obj4 = this.k0;
        Object obj5 = this.j0;
        Object obj6 = this.i0;
        Object obj7 = this.h0;
        switch (b) {
            case 0:
                final bq bqVar = (bq) obj7;
                final String str = (String) obj6;
                final bc bcVar = (bc) obj4;
                final String str2 = (String) obj5;
                final Context context = (Context) obj3;
                lf1 lf1Var = (lf1) obj;
                int iIntValue = ((Integer) obj2).intValue();
                b33 b33Var = (b33) lf1Var;
                if (!b33Var.S(1 & iIntValue, (iIntValue & 3) != 2)) {
                    b33Var.V();
                    break;
                } else {
                    boolean zI = b33Var.i(bqVar) | b33Var.g(str) | b33Var.i(bcVar) | b33Var.g(str2);
                    final boolean z2 = this.Y;
                    boolean zH = zI | b33Var.h(z2);
                    final boolean z3 = this.Z;
                    boolean zH2 = zH | b33Var.h(z3) | b33Var.i(context);
                    Object objP = b33Var.P();
                    if (zH2 || objP == kf1.a) {
                        f13 f13Var = new f13() { // from class: xz3
                            @Override // defpackage.f13
                            public final Object a() {
                                bq bqVar2 = bqVar;
                                rr5.Y(bqVar2.b, null, null, new f04(bqVar2, str, bcVar, str2, z2, z3, context, (ek1) null), 3);
                                return dj9.a;
                            }
                        };
                        z = z2;
                        b33Var.k0(f13Var);
                        objP = f13Var;
                    } else {
                        z = z2;
                    }
                    ah.f((f13) objP, null, false, null, null, null, rw.Y(921585404, new ap1((byte) 2, z), b33Var), b33Var, 1572864, 62);
                    break;
                }
                break;
            default:
                r12 r12Var = (r12) obj7;
                za6 za6Var = (za6) obj6;
                aj0 aj0Var = (aj0) obj5;
                List list = (List) obj4;
                pj8 pj8Var = (pj8) obj3;
                lf1 lf1Var2 = (lf1) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                Integer numValueOf2 = Integer.valueOf(R.string.perf_needs_android12);
                Integer numValueOf3 = Integer.valueOf(R.string.perf_glass_only);
                b33 b33Var2 = (b33) lf1Var2;
                if (!b33Var2.S(1 & iIntValue2, (iIntValue2 & 3) != 2)) {
                    b33Var2.V();
                    break;
                } else {
                    boolean z4 = this.Y;
                    Integer num2 = z4 ? numValueOf3 : null;
                    r12Var.getClass();
                    int i = r12Var.a;
                    Integer num3 = i >= 31 ? null : numValueOf2;
                    boolean z5 = this.Z;
                    kb6.d(aj0Var, list, z5, za6Var, 0, R.string.perf_glass_blur, num2, num3, b33Var2, 0);
                    Integer num4 = z4 ? numValueOf3 : null;
                    if (i < 33) {
                        numValueOf = Integer.valueOf(R.string.perf_needs_android13);
                    } else if (i < 33 || r12Var.b) {
                        numValueOf = Integer.valueOf(R.string.perf_not_on_phone);
                    } else if (!z5 || ((Boolean) pj8Var.getValue()).booleanValue()) {
                        num = null;
                        kb6.d(aj0Var, list, z5, za6Var, 1, R.string.perf_glass_lens, num4, num, b33Var2, 0);
                        kb6.d(aj0Var, list, z5, za6Var, 2, R.string.perf_lyric_blur, null, i < 31 ? null : numValueOf2, b33Var2, 4);
                        kb6.d(aj0Var, list, z5, za6Var, 3, R.string.perf_animated_covers, null, null, b33Var2, 12);
                        kb6.d(aj0Var, list, z5, za6Var, 4, R.string.perf_smooth_motion, null, null, b33Var2, 12);
                        kb6.d(aj0Var, list, z5, za6Var, 5, R.string.perf_high_refresh, null, r12Var.f <= 61.0f ? Integer.valueOf(R.string.perf_screen_60) : null, b33Var2, 4);
                        kb6 kb6Var = kb6.a;
                        kb6Var.a(6, R.string.perf_images, R.string.perf_images_normal, R.string.perf_images_saver, za6Var.g, z5, b33Var2, 1572870);
                        kb6.d(aj0Var, list, z5, za6Var, 7, R.string.perf_prepare, Integer.valueOf(R.string.perf_prepare_sub), null, b33Var2, 8);
                        kb6Var.a(8, R.string.perf_video, R.string.perf_video_1080, R.string.perf_video_720, za6Var.i, z5, b33Var2, 1572870);
                        break;
                    } else {
                        numValueOf = Integer.valueOf(R.string.perf_needs_blur);
                    }
                    num = numValueOf;
                    kb6.d(aj0Var, list, z5, za6Var, 1, R.string.perf_glass_lens, num4, num, b33Var2, 0);
                    kb6.d(aj0Var, list, z5, za6Var, 2, R.string.perf_lyric_blur, null, i < 31 ? null : numValueOf2, b33Var2, 4);
                    kb6.d(aj0Var, list, z5, za6Var, 3, R.string.perf_animated_covers, null, null, b33Var2, 12);
                    kb6.d(aj0Var, list, z5, za6Var, 4, R.string.perf_smooth_motion, null, null, b33Var2, 12);
                    kb6.d(aj0Var, list, z5, za6Var, 5, R.string.perf_high_refresh, null, r12Var.f <= 61.0f ? Integer.valueOf(R.string.perf_screen_60) : null, b33Var2, 4);
                    kb6 kb6Var2 = kb6.a;
                    kb6Var2.a(6, R.string.perf_images, R.string.perf_images_normal, R.string.perf_images_saver, za6Var.g, z5, b33Var2, 1572870);
                    kb6.d(aj0Var, list, z5, za6Var, 7, R.string.perf_prepare, Integer.valueOf(R.string.perf_prepare_sub), null, b33Var2, 8);
                    kb6Var2.a(8, R.string.perf_video, R.string.perf_video_1080, R.string.perf_video_720, za6Var.i, z5, b33Var2, 1572870);
                }
                break;
        }
        return dj9Var;
    }

    public /* synthetic */ pz3(boolean z, r12 r12Var, boolean z2, za6 za6Var, aj0 aj0Var, List list, pj8 pj8Var) {
        this.Y = z;
        this.h0 = r12Var;
        this.Z = z2;
        this.i0 = za6Var;
        this.j0 = aj0Var;
        this.k0 = list;
        this.l0 = pj8Var;
    }
}
