package defpackage;

import android.view.View;
import android.view.accessibility.AccessibilityEvent;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class sg implements h13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ zg Y;

    public /* synthetic */ sg(zg zgVar, byte b) {
        this.X = b;
        this.Y = zgVar;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        byte b = this.X;
        zg zgVar = this.Y;
        switch (b) {
            case 0:
                View view = zgVar.h0;
                return Boolean.valueOf(view.getParent().requestSendAccessibilityEvent(view, (AccessibilityEvent) obj));
            default:
                jq7 jq7Var = (jq7) obj;
                if (jq7Var.Y.contains(jq7Var)) {
                    s46 snapshotObserver = zgVar.h0.getSnapshotObserver();
                    snapshotObserver.a.c(jq7Var, zgVar.O0, new r4(jq7Var, zgVar, (byte) 7));
                }
                return dj9.a;
        }
    }
}
