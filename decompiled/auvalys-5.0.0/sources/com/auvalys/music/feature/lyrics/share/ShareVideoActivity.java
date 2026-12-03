package com.auvalys.music.feature.lyrics.share;

import android.content.Intent;
import android.os.Bundle;
import defpackage.a18;
import defpackage.a28;
import defpackage.a52;
import defpackage.ce1;
import defpackage.dd7;
import defpackage.eh9;
import defpackage.el2;
import defpackage.fc5;
import defpackage.hl8;
import defpackage.j81;
import defpackage.ku9;
import defpackage.mc2;
import defpackage.mu8;
import defpackage.pt9;
import defpackage.r18;
import defpackage.rc3;
import defpackage.rr5;
import defpackage.s18;
import defpackage.t18;
import defpackage.td1;
import defpackage.tt3;
import defpackage.ud1;
import defpackage.ur9;
import defpackage.vh6;
import defpackage.y08;
import defpackage.yw8;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ShareVideoActivity extends td1 {
    public static final /* synthetic */ int A0 = 0;
    public final ku9 z0 = new ku9(dd7.a(a28.class), new t18(this, (byte) 1), new t18(this, (byte) 0), new t18(this, (byte) 2));

    /* JADX WARN: Removed duplicated region for block: B:24:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00dd  */
    @Override // defpackage.td1, defpackage.sd1, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onCreate(Bundle bundle) {
        pt9 pt9Var;
        byte b = 10;
        byte b2 = 0;
        mc2.a(this, new yw8(0, 0, 2, new mu8(b)), new yw8(0, 0, 2, new mu8(b)));
        super.onCreate(bundle);
        a28 a28Var = (a28) this.z0.getValue();
        Intent intent = getIntent();
        if (!a28Var.d) {
            a28Var.d = true;
            s18 s18VarW = a52.W(intent);
            a28Var.e = s18VarW;
            if (s18VarW.f.isEmpty()) {
                pt9Var = pt9.CARD;
            } else {
                pt9Var = a28Var.e.g;
                if (pt9Var == pt9.FOCUS) {
                    pt9Var = pt9.LYRICS;
                }
            }
            pt9Var.getClass();
            a28Var.k.setValue(pt9Var);
            List list = a28Var.e.f;
            ArrayList arrayList = new ArrayList(j81.r0(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(new ur9((String) it.next()));
            }
            a28Var.i.setValue(arrayList);
            a28Var.m = a18.a(a28Var.b);
            a28Var.l.setValue(y08.a(a28Var.g(), null, null, a28Var.m, null, null, 0, 0, 123));
            el2 el2Var = vh6.a;
            el2 el2Var2 = vh6.a;
            if (el2Var2 == null) {
                el2Var2 = null;
                if (el2Var2 == null) {
                    long duration = el2Var2.getDuration();
                    Long lValueOf = Long.valueOf(duration);
                    if (duration <= 0) {
                        lValueOf = null;
                    }
                    long jLongValue = lValueOf != null ? lValueOf.longValue() : a28Var.e.e;
                    a28Var.j.i(jLongValue);
                    long jK0 = el2Var2 != null ? el2Var2.K0() : 0L;
                    a28Var.q.i(hl8.k(jK0, a28Var.r.h(), a28Var.j.h()).a);
                    rr5.Y(eh9.l0(a28Var), null, null, new rc3(a28Var, a28Var.b, jK0, null), 3);
                }
            } else {
                fc5 fc5VarA = el2Var2.a();
                if (!tt3.o0(fc5VarA != null ? fc5VarA.a : null, a28Var.e.a)) {
                }
                if (el2Var2 == null) {
                }
            }
        }
        ud1.a(this, new ce1(-1564410200, true, new r18(this, b2)));
    }

    @Override // android.app.Activity
    public final void onStop() {
        super.onStop();
        a28 a28Var = (a28) this.z0.getValue();
        el2 el2Var = a28Var.z;
        if (el2Var != null) {
            el2Var.V(false);
        }
        a28Var.y.setValue(Boolean.FALSE);
    }
}
