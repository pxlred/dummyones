package com.auvalys.music;

import android.content.Intent;
import android.os.Bundle;
import android.os.SystemClock;
import android.util.Log;
import com.auvalys.music.MainActivity;
import defpackage.be3;
import defpackage.ce1;
import defpackage.e86;
import defpackage.ei4;
import defpackage.ju1;
import defpackage.ko3;
import defpackage.mc2;
import defpackage.mu8;
import defpackage.o55;
import defpackage.oh4;
import defpackage.q9;
import defpackage.rd1;
import defpackage.sj8;
import defpackage.td1;
import defpackage.th6;
import defpackage.tt3;
import defpackage.u6;
import defpackage.ud1;
import defpackage.y76;
import defpackage.y9;
import defpackage.yw5;
import defpackage.yw8;
import defpackage.z9;
import defpackage.zh4;
import java.util.LinkedHashMap;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class MainActivity extends td1 {
    public static final /* synthetic */ int B0 = 0;
    public final z9 A0;
    public th6 z0;

    public MainActivity() {
        final q9 q9Var = new q9((byte) 4);
        final ju1 ju1Var = new ju1((byte) 29);
        final rd1 rd1Var = this.m0;
        rd1Var.getClass();
        final String str = "activity_rq#" + this.l0.getAndIncrement();
        LinkedHashMap linkedHashMap = rd1Var.c;
        ei4 ei4Var = this.X;
        if (ei4Var.i.compareTo(oh4.h0) >= 0) {
            StringBuilder sb = new StringBuilder("LifecycleOwner ");
            sb.append(this);
            oh4 oh4Var = ei4Var.i;
            sb.append(" is attempting to register while current state is ");
            sb.append(oh4Var);
            sb.append(". LifecycleOwners must call register before they are STARTED.");
            throw new IllegalStateException(sb.toString().toString());
        }
        rd1Var.c(str);
        y9 y9Var = (y9) linkedHashMap.get(str);
        y9Var = y9Var == null ? new y9(ei4Var) : y9Var;
        zh4 zh4Var = new zh4() { // from class: w9
            @Override // defpackage.zh4
            public final void j(bi4 bi4Var, nh4 nh4Var) {
                nh4 nh4Var2 = nh4.ON_START;
                rd1 rd1Var2 = rd1Var;
                String str2 = str;
                if (nh4Var2 != nh4Var) {
                    if (nh4.ON_STOP == nh4Var) {
                        rd1Var2.e.remove(str2);
                        return;
                    } else {
                        if (nh4.ON_DESTROY == nh4Var) {
                            rd1Var2.d(str2);
                            return;
                        }
                        return;
                    }
                }
                LinkedHashMap linkedHashMap2 = rd1Var2.e;
                Bundle bundle = rd1Var2.g;
                LinkedHashMap linkedHashMap3 = rd1Var2.f;
                ju1 ju1Var2 = ju1Var;
                q9 q9Var2 = q9Var;
                linkedHashMap2.put(str2, new x9(ju1Var2, q9Var2));
                if (linkedHashMap3.containsKey(str2)) {
                    Object obj = linkedHashMap3.get(str2);
                    linkedHashMap3.remove(str2);
                    ju1Var2.c(obj);
                }
                n9 n9Var = (n9) mj7.C0(bundle, str2, n9.class);
                if (n9Var != null) {
                    bundle.remove(str2);
                    ju1Var2.c(q9Var2.G0(n9Var.Y, n9Var.X));
                }
            }
        };
        y9Var.a.a(zh4Var);
        y9Var.b.add(zh4Var);
        linkedHashMap.put(str, y9Var);
        this.A0 = new z9(rd1Var, str, q9Var, (byte) 0);
    }

    @Override // defpackage.td1, defpackage.sd1, android.app.Activity
    public final void onCreate(Bundle bundle) {
        byte b = 10;
        byte b2 = 0;
        mc2.a(this, new yw8(0, 0, 2, new mu8(b)), new yw8(0, 0, 2, new mu8(b)));
        final long jUptimeMillis = SystemClock.uptimeMillis();
        super.onCreate(bundle);
        this.z0 = new th6(this);
        if (bundle == null) {
            sj8 sj8Var = ko3.a;
            ko3.a(getIntent());
        }
        e86 e86Var = be3.a;
        be3.k(y76.D(this));
        u6 u6Var = u6.a;
        ud1.a(this, new ce1(343120167, true, new o55(this, b2)));
        Log.i("AuvalysPerf", "activity onCreate: " + (SystemClock.uptimeMillis() - jUptimeMillis) + " ms");
        getWindow().getDecorView().post(new Runnable() { // from class: p55
            @Override // java.lang.Runnable
            public final void run() {
                int i = MainActivity.B0;
                Log.i("AuvalysPerf", "first frame posted: " + (SystemClock.uptimeMillis() - jUptimeMillis) + " ms after onCreate");
            }
        });
    }

    @Override // android.app.Activity
    public final void onDestroy() {
        th6 th6Var = this.z0;
        if (th6Var == null) {
            tt3.N0("player");
            throw null;
        }
        th6Var.o();
        th6 th6VarA = yw5.a();
        th6 th6Var2 = this.z0;
        if (th6Var2 == null) {
            tt3.N0("player");
            throw null;
        }
        if (th6VarA == th6Var2) {
            yw5.a.setValue(null);
        }
        super.onDestroy();
    }

    @Override // defpackage.td1, android.app.Activity
    public final void onNewIntent(Intent intent) {
        intent.getClass();
        super.onNewIntent(intent);
        ko3.a(intent);
    }
}
