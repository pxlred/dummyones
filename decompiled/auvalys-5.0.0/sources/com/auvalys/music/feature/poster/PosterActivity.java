package com.auvalys.music.feature.poster;

import android.content.Intent;
import android.os.Bundle;
import defpackage.ap6;
import defpackage.bn;
import defpackage.ce1;
import defpackage.dd7;
import defpackage.eh9;
import defpackage.ek1;
import defpackage.it6;
import defpackage.kp2;
import defpackage.ku9;
import defpackage.ls9;
import defpackage.mc2;
import defpackage.mr6;
import defpackage.mu8;
import defpackage.rr5;
import defpackage.td1;
import defpackage.ud1;
import defpackage.yw8;
import defpackage.zo6;
import java.util.ArrayList;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class PosterActivity extends td1 {
    public static final /* synthetic */ int A0 = 0;
    public final ku9 z0 = new ku9(dd7.a(it6.class), new ap6(this, (byte) 1), new ap6(this, (byte) 0), new ap6(this, (byte) 2));

    public final it6 i() {
        return (it6) this.z0.getValue();
    }

    @Override // defpackage.td1, defpackage.sd1, android.app.Activity
    public final void onCreate(Bundle bundle) {
        byte b = 0;
        mc2.a(this, new yw8(0, 0, 2, new mu8((byte) 10)), new yw8(0, 0, 2, new mu8((byte) 10)));
        super.onCreate(bundle);
        ek1 ek1Var = null;
        String string = bundle != null ? bundle.getString("session") : null;
        it6 it6VarI = i();
        Intent intent = getIntent();
        ArrayList<String> stringArrayListExtra = intent != null ? intent.getStringArrayListExtra("songs") : null;
        if (!it6VarI.j0) {
            it6VarI.j0 = true;
            rr5.Y(eh9.l0(it6VarI), null, null, new bn((Object) it6VarI, (Object) string, (Object) stringArrayListExtra, ek1Var, (byte) 13), 3);
        }
        ud1.a(this, new ce1(1474868064, true, new zo6(this, b)));
    }

    @Override // android.app.Activity
    public final void onDestroy() {
        if (isFinishing()) {
            it6 it6VarI = i();
            it6VarI.m0();
            ls9 ls9Var = it6VarI.d0;
            if (ls9Var != null) {
                ls9Var.close();
            }
            it6VarI.d0 = null;
            mr6 mr6Var = it6VarI.c;
            if (mr6Var != null) {
                try {
                    kp2.w0(mr6Var.a);
                } catch (Throwable unused) {
                }
            }
            it6VarI.c = null;
        }
        super.onDestroy();
    }

    @Override // defpackage.td1, defpackage.sd1, android.app.Activity
    public final void onSaveInstanceState(Bundle bundle) {
        bundle.getClass();
        super.onSaveInstanceState(bundle);
        mr6 mr6Var = i().c;
        if (mr6Var != null) {
            String name = mr6Var.a.getName();
            name.getClass();
            bundle.putString("session", name);
        }
    }

    @Override // android.app.Activity
    public final void onStart() {
        super.onStart();
        it6 it6VarI = i();
        it6VarI.z = true;
        it6VarI.Y();
    }

    @Override // android.app.Activity
    public final void onStop() {
        it6 it6VarI = i();
        it6VarI.z = false;
        it6VarI.Y();
        super.onStop();
    }
}
