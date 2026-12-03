package com.auvalys.music.feature.ambient;

import android.os.Build;
import android.os.Bundle;
import android.view.Window;
import android.view.WindowManager;
import defpackage.c0a;
import defpackage.ce;
import defpackage.ce1;
import defpackage.e0a;
import defpackage.mc2;
import defpackage.mu8;
import defpackage.rt0;
import defpackage.sj8;
import defpackage.tc7;
import defpackage.td1;
import defpackage.th6;
import defpackage.tt3;
import defpackage.ud1;
import defpackage.yw8;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class AmbientActivity extends td1 {
    public static final /* synthetic */ int A0 = 0;
    public th6 z0;

    @Override // defpackage.td1, defpackage.sd1, android.app.Activity
    public final void onCreate(Bundle bundle) {
        byte b = 10;
        byte b2 = 0;
        mc2.a(this, new yw8(0, 0, 2, new mu8(b)), new yw8(0, 0, 2, new mu8(b)));
        super.onCreate(bundle);
        getWindow().addFlags(128);
        int i = Build.VERSION.SDK_INT;
        if (i >= 28) {
            Window window = getWindow();
            WindowManager.LayoutParams attributes = getWindow().getAttributes();
            attributes.layoutInDisplayCutoutMode = i >= 30 ? 3 : 1;
            window.setAttributes(attributes);
        }
        Window window2 = getWindow();
        tc7 tc7Var = new tc7(getWindow().getDecorView());
        int i2 = Build.VERSION.SDK_INT;
        c0a e0aVar = i2 >= 35 ? new e0a(window2, tc7Var, (byte) 1) : i2 >= 30 ? new c0a(window2, tc7Var, (byte) 1) : new c0a(window2, tc7Var, (byte) 0);
        e0aVar.r();
        e0aVar.l(519);
        this.z0 = new th6(this);
        ud1.a(this, new ce1(262007023, true, new ce(this, b2)));
    }

    @Override // android.app.Activity
    public final void onDestroy() {
        th6 th6Var = this.z0;
        if (th6Var == null) {
            tt3.N0("player");
            throw null;
        }
        th6Var.o();
        super.onDestroy();
    }

    @Override // android.app.Activity
    public final void onStart() {
        super.onStart();
        sj8 sj8Var = rt0.a;
        sj8 sj8Var2 = rt0.b;
        Boolean bool = Boolean.TRUE;
        sj8Var2.getClass();
        sj8Var2.n(null, bool);
    }

    @Override // android.app.Activity
    public final void onStop() {
        sj8 sj8Var = rt0.a;
        sj8 sj8Var2 = rt0.b;
        Boolean bool = Boolean.FALSE;
        sj8Var2.getClass();
        sj8Var2.n(null, bool);
        super.onStop();
    }
}
