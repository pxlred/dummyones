package com.auvalys.music.feature.recognition;

import android.content.Intent;
import android.os.Bundle;
import defpackage.b86;
import defpackage.bi1;
import defpackage.bq;
import defpackage.c07;
import defpackage.c7;
import defpackage.ce1;
import defpackage.dj9;
import defpackage.e86;
import defpackage.ei4;
import defpackage.ek1;
import defpackage.jm1;
import defpackage.js5;
import defpackage.mc2;
import defpackage.mu8;
import defpackage.n62;
import defpackage.n85;
import defpackage.px1;
import defpackage.q55;
import defpackage.qi0;
import defpackage.rr5;
import defpackage.s22;
import defpackage.td1;
import defpackage.tg7;
import defpackage.th6;
import defpackage.tr8;
import defpackage.ud1;
import defpackage.ur8;
import defpackage.va7;
import defpackage.vh4;
import defpackage.w32;
import defpackage.wa7;
import defpackage.x32;
import defpackage.y76;
import defpackage.yw8;
import defpackage.za7;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class RecognitionActivity extends td1 {
    public static final /* synthetic */ int D0 = 0;
    public final b86 A0 = new b86(0);
    public final e86 B0 = n62.N(Boolean.FALSE);
    public final e86 C0 = n62.N(null);
    public th6 z0;

    /* JADX WARN: Removed duplicated region for block: B:8:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object i(za7 za7Var, ek1 ek1Var) {
        wa7 wa7Var;
        Object tg7Var;
        RecognitionActivity recognitionActivity;
        vh4 vh4Var;
        js5 js5Var = js5.C0;
        if (ek1Var instanceof wa7) {
            wa7Var = (wa7) ek1Var;
            int i = wa7Var.j0;
            if ((i & Integer.MIN_VALUE) != 0) {
                wa7Var.j0 = i - Integer.MIN_VALUE;
            } else {
                wa7Var = new wa7(this, ek1Var);
            }
        }
        wa7 wa7Var2 = wa7Var;
        Object objH = wa7Var2.h0;
        int i2 = wa7Var2.j0;
        Object obj = dj9.a;
        byte b = 1;
        ek1 ek1Var2 = null;
        if (i2 == 0) {
            x32.R(objH);
            Intent intentO = js5.O(this, js5.J(za7Var));
            if (intentO != null) {
                try {
                    startActivity(intentO);
                    tg7Var = obj;
                } catch (Throwable th) {
                    tg7Var = new tg7(th);
                }
                if (!(tg7Var instanceof tg7)) {
                    finish();
                    return obj;
                }
            }
            th6 th6Var = this.z0;
            if (th6Var == null) {
                th6Var = new th6(this);
                this.z0 = th6Var;
            }
            bq bqVarD = y76.D(this);
            wa7Var2.j0 = 1;
            recognitionActivity = this;
            objH = js5Var.H(recognitionActivity, bqVarD, th6Var, za7Var, wa7Var2);
            jm1 jm1Var = jm1.X;
            if (objH == jm1Var) {
                return jm1Var;
            }
        } else {
            if (i2 != 1) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            x32.R(objH);
            recognitionActivity = this;
        }
        if (((Boolean) objH).booleanValue()) {
            Intent launchIntentForPackage = recognitionActivity.getPackageManager().getLaunchIntentForPackage(recognitionActivity.getPackageName());
            if (launchIntentForPackage != null) {
                try {
                    recognitionActivity.startActivity(launchIntentForPackage.addFlags(268435456));
                } catch (Throwable unused) {
                }
            }
            ei4 ei4Var = recognitionActivity.X;
            ei4Var.getClass();
            n85 n85Var = ei4Var.a;
            loop0: while (true) {
                vh4Var = (vh4) ((AtomicReference) n85Var.Y).get();
                if (vh4Var == null) {
                    tr8 tr8VarA = ur8.a();
                    px1 px1Var = w32.a;
                    vh4Var = new vh4(ei4Var, bi1.I(tr8VarA, q55.a.j0));
                    AtomicReference atomicReference = (AtomicReference) n85Var.Y;
                    while (!atomicReference.compareAndSet(null, vh4Var)) {
                        if (atomicReference.get() != null) {
                            break;
                        }
                    }
                    px1 px1Var2 = w32.a;
                    rr5.Y(vh4Var, q55.a.j0, null, new c7(vh4Var, ek1Var2, (byte) 22), 2);
                    break loop0;
                }
                break;
            }
            rr5.Y(vh4Var, null, null, new c07(recognitionActivity, ek1Var2, b), 3);
        }
        return obj;
    }

    public final void j(Intent intent) {
        boolean booleanExtra = false;
        if (intent != null) {
            try {
                try {
                    booleanExtra = intent.getBooleanExtra("autostart", false);
                } catch (Exception unused) {
                }
            } catch (Exception unused2) {
                s22.y(intent);
            }
        }
        this.B0.setValue(Boolean.valueOf(booleanExtra));
        long longExtra = -1;
        if (intent != null) {
            try {
                try {
                    longExtra = intent.getLongExtra("result_id", -1L);
                } catch (Exception unused3) {
                }
            } catch (Exception unused4) {
                intent.replaceExtras((Bundle) null).getClass();
            }
        }
        this.C0.setValue(longExtra > 0 ? Long.valueOf(longExtra) : null);
    }

    @Override // defpackage.td1, defpackage.sd1, android.app.Activity
    public final void onCreate(Bundle bundle) {
        byte b = 10;
        mc2.a(this, new yw8(0, 0, 2, new mu8(b)), new yw8(0, 0, 2, new mu8(b)));
        super.onCreate(bundle);
        this.A0.i(bundle != null ? bundle.getInt("nonce") : 0);
        j(getIntent());
        ud1.a(this, new ce1(621396590, true, new va7(this, (byte) 1)));
    }

    @Override // android.app.Activity
    public final void onDestroy() {
        th6 th6Var = this.z0;
        if (th6Var != null) {
            th6Var.o();
        }
        this.z0 = null;
        super.onDestroy();
    }

    @Override // defpackage.td1, android.app.Activity
    public final void onNewIntent(Intent intent) {
        intent.getClass();
        super.onNewIntent(intent);
        setIntent(intent);
        b86 b86Var = this.A0;
        b86Var.i(b86Var.h() + 1);
        j(intent);
    }

    @Override // defpackage.td1, defpackage.sd1, android.app.Activity
    public final void onSaveInstanceState(Bundle bundle) {
        bundle.getClass();
        super.onSaveInstanceState(bundle);
        bundle.putInt("nonce", this.A0.h());
    }
}
