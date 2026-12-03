package com.auvalys.music.feature.sync;

import android.content.Intent;
import android.os.Bundle;
import defpackage.ce1;
import defpackage.e86;
import defpackage.mc2;
import defpackage.mu8;
import defpackage.n62;
import defpackage.td1;
import defpackage.ud1;
import defpackage.uu8;
import defpackage.yw8;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class SyncLinkActivity extends td1 {
    public static final /* synthetic */ int B0 = 0;
    public final e86 z0 = n62.N(null);
    public final e86 A0 = n62.N(0);

    @Override // defpackage.td1, defpackage.sd1, android.app.Activity
    public final void onCreate(Bundle bundle) {
        mc2.a(this, new yw8(0, 0, 2, new mu8((byte) 10)), new yw8(0, 0, 2, new mu8((byte) 10)));
        super.onCreate(bundle);
        Intent intent = getIntent();
        this.z0.setValue(intent != null ? intent.getDataString() : null);
        ud1.a(this, new ce1(199897426, true, new uu8(this, (byte) 1)));
    }

    @Override // defpackage.td1, android.app.Activity
    public final void onNewIntent(Intent intent) {
        intent.getClass();
        super.onNewIntent(intent);
        setIntent(intent);
        this.z0.setValue(intent.getDataString());
        e86 e86Var = this.A0;
        e86Var.setValue(Integer.valueOf(((Number) e86Var.getValue()).intValue() + 1));
    }
}
