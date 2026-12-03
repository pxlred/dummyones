package defpackage;

import com.auvalys.music.feature.about.CrashActivity;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class ln1 implements f13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ boolean Y;

    public /* synthetic */ ln1(boolean z) {
        this.X = (byte) 2;
        e86 e86Var = w05.a;
        this.Y = z;
    }

    @Override // defpackage.f13
    public final Object a() {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        boolean z = this.Y;
        switch (b) {
            case 0:
                int i = CrashActivity.A0;
                break;
            case 1:
                break;
            case 2:
                e86 e86Var = w05.a;
                w05.c.setValue(Boolean.valueOf(z));
                break;
            default:
                e86 e86Var2 = w05.a;
                w05.d.setValue(Boolean.valueOf(z));
                break;
        }
        return dj9Var;
    }

    public /* synthetic */ ln1(byte b, boolean z) {
        this.X = b;
        this.Y = z;
    }
}
