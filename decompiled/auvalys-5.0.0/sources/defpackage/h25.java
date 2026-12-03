package defpackage;

import ai.onnxruntime.R;
import android.content.Context;
import android.widget.Toast;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class h25 implements m05 {
    public final /* synthetic */ u45 a;
    public final /* synthetic */ th6 b;
    public final /* synthetic */ zq5 c;
    public final /* synthetic */ Context d;

    public h25(u45 u45Var, th6 th6Var, zq5 zq5Var, Context context) {
        this.a = u45Var;
        this.b = th6Var;
        this.c = zq5Var;
        this.d = context;
    }

    @Override // defpackage.m05
    public final void a(long j) {
        long j2 = j - this.a.e;
        th6 th6Var = this.b;
        long jH = th6Var.j.h();
        if (jH <= 0 || j2 <= jH + 30000) {
            if (j2 < 0) {
                j2 = 0;
            }
            th6Var.q(j2);
        }
    }

    @Override // defpackage.m05
    public final boolean b(long j) {
        u45 u45Var = this.a;
        if (!u45Var.f) {
            return false;
        }
        long jC = v62.C((long) (Math.rint(((j - (u45Var.a.h() - u45Var.e)) + 100) / 10.0d) * 10.0d), -15000L, 15000L);
        h13 h13Var = u45Var.g;
        if (h13Var == null) {
            return true;
        }
        h13Var.b(Long.valueOf(jC));
        return true;
    }

    @Override // defpackage.m05
    public final void c(List list) {
        list.getClass();
        this.c.setValue(list);
    }

    @Override // defpackage.m05
    public final void d() {
        Toast.makeText(this.d, R.string.lyrics_select_limit, 0).show();
    }
}
