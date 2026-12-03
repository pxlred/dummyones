package com.auvalys.music.feature.widget;

import android.appwidget.AppWidgetManager;
import android.appwidget.AppWidgetProviderInfo;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.util.LruCache;
import defpackage.ce1;
import defpackage.g76;
import defpackage.ky9;
import defpackage.mc2;
import defpackage.mu8;
import defpackage.qy9;
import defpackage.ry9;
import defpackage.td1;
import defpackage.tg7;
import defpackage.ud1;
import defpackage.vy9;
import defpackage.yw8;
import defpackage.zl8;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class WidgetSettingsActivity extends td1 {
    public static final /* synthetic */ int A0 = 0;
    public int z0;

    @Override // defpackage.td1, defpackage.sd1, android.app.Activity
    public final void onCreate(Bundle bundle) {
        int intExtra;
        Object tg7Var;
        Object tg7Var2;
        g76 g76VarE;
        byte b = 10;
        byte b2 = 0;
        mc2.a(this, new yw8(0, 0, 2, new mu8(b)), new yw8(0, 0, 2, new mu8(b)));
        super.onCreate(bundle);
        Intent intent = getIntent();
        if (intent == null) {
            intExtra = 0;
        } else {
            try {
                try {
                    intExtra = intent.getIntExtra("appWidgetId", 0);
                } catch (Exception unused) {
                    intent.replaceExtras((Bundle) null).getClass();
                }
            } catch (Exception unused2) {
            }
        }
        this.z0 = intExtra;
        setResult(0, new Intent().putExtra("appWidgetId", this.z0));
        int i = this.z0;
        if (i == 0) {
            finish();
            return;
        }
        ky9 ky9VarG = zl8.g(i, this);
        AppWidgetManager appWidgetManager = AppWidgetManager.getInstance(this);
        try {
            tg7Var = appWidgetManager.getAppWidgetOptions(this.z0);
        } catch (Throwable th) {
            tg7Var = new tg7(th);
        }
        if (tg7Var instanceof tg7) {
            tg7Var = null;
        }
        Bundle bundle2 = (Bundle) tg7Var;
        if (bundle2 == null || bundle2.getInt("appWidgetMinWidth", 0) <= 0) {
            try {
                tg7Var2 = appWidgetManager.getAppWidgetInfo(this.z0);
            } catch (Throwable th2) {
                tg7Var2 = new tg7(th2);
            }
            AppWidgetProviderInfo appWidgetProviderInfo = (AppWidgetProviderInfo) (tg7Var2 instanceof tg7 ? null : tg7Var2);
            float f = getResources().getDisplayMetrics().density;
            if (appWidgetProviderInfo != null) {
                LruCache lruCache = qy9.a;
                g76VarE = qy9.e(appWidgetProviderInfo.minWidth / f, appWidgetProviderInfo.minHeight / f);
            } else {
                g76VarE = qy9.e(250.0f, 110.0f);
            }
        } else {
            Handler handler = vy9.a;
            g76VarE = vy9.e(this, bundle2);
        }
        ud1.a(this, new ce1(-176064951, true, new ry9(ky9VarG, g76VarE, this, b2)));
    }
}
