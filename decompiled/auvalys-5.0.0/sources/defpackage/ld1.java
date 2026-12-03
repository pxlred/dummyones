package defpackage;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class ld1 implements f13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ td1 Y;

    public /* synthetic */ ld1(td1 td1Var, byte b) {
        this.X = b;
        this.Y = td1Var;
    }

    @Override // defpackage.f13
    public final Object a() {
        byte b = this.X;
        byte b2 = 0;
        td1 td1Var = this.Y;
        switch (b) {
            case 0:
                td1Var.reportFullyDrawn();
                return dj9.a;
            case 1:
                return new e13(td1Var.j0, new ld1(td1Var, b2));
            case 2:
                b32 b32Var = new b32();
                td1Var.a().P(b32Var);
                return b32Var;
            case 3:
                return new ro7(td1Var.getApplication(), td1Var, td1Var.getIntent() != null ? td1Var.getIntent().getExtras() : null);
            case 4:
                sz5 sz5Var = new sz5(new kd1(td1Var, (byte) 0));
                if (Build.VERSION.SDK_INT >= 33) {
                    if (tt3.o0(Looper.myLooper(), Looper.getMainLooper())) {
                        td1Var.X.a(new xm(sz5Var, td1Var, (byte) 2));
                    } else {
                        new Handler(Looper.getMainLooper()).post(new fb((Object) td1Var, (Object) sz5Var, (byte) 19));
                    }
                }
                return sz5Var;
            default:
                return sg0.U(td1Var);
        }
    }
}
