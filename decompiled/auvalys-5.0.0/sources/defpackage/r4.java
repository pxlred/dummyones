package defpackage;

import ai.onnxruntime.R;
import android.app.Activity;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.hardware.camera2.CameraManager;
import android.net.Uri;
import android.os.Build;
import android.view.KeyEvent;
import android.view.accessibility.AccessibilityManager;
import androidx.core.content.FileProvider;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import com.auvalys.music.feature.about.CrashActivity;
import com.auvalys.music.feature.about.LookFileProvider;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class r4 implements f13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ Object Y;
    public final /* synthetic */ Object Z;

    public /* synthetic */ r4(Object obj, Object obj2, byte b) {
        this.X = b;
        this.Y = obj;
        this.Z = obj2;
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x01a9  */
    @Override // defpackage.f13
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a() {
        wk4 wk4Var;
        qw7 qw7Var;
        p74 p74Var;
        qc7 qc7Var;
        List listB1;
        Object tg7Var;
        byte b = this.X;
        Activity activity = null;
        lx5 lx5Var = null;
        byte b2 = 1;
        Object obj = dj9.a;
        Object obj2 = this.Z;
        Object obj3 = this.Y;
        switch (b) {
            case 0:
                zk4 zk4Var = (zk4) obj3;
                AccessibilityManager accessibilityManager = (AccessibilityManager) obj2;
                zk4Var.getClass();
                accessibilityManager.removeAccessibilityStateChangeListener(zk4Var);
                xk4 xk4Var = zk4Var.h0;
                if (xk4Var != null) {
                    accessibilityManager.removeTouchExplorationStateChangeListener(xk4Var);
                }
                if (Build.VERSION.SDK_INT >= 33 && (wk4Var = zk4Var.i0) != null) {
                    l4.k(accessibilityManager, vk4.d(wk4Var));
                }
                return obj;
            case 1:
                bq bqVar = (bq) obj3;
                o6 o6Var = (o6) obj2;
                u6 u6Var = u6.a;
                bqVar.getClass();
                if (u6.b() == o6Var) {
                    u6.d(null);
                }
                u6.a(bqVar, o6Var.a, o6Var.b);
                return obj;
            case 2:
                ((t0) obj3).b((k9) obj2);
                return obj;
            case 3:
                ((zq5) obj2).setValue((qp5) obj3);
                return obj;
            case 4:
                md mdVar = (md) obj3;
                Context context = (Context) obj2;
                dc dcVar = (dc) mdVar.h.getValue();
                gc gcVar = (gc) mdVar.e.getValue();
                if (dcVar != null || gcVar != null) {
                    boolean z = (dcVar != null ? dcVar.i : null) == null;
                    rr5.Y(mdVar.b.b, null, null, new ld(dcVar, gcVar, mdVar, z, (ek1) null), 3);
                    x32.P(context, z ? R.string.pages_saved : R.string.pages_removed, new Object[0]);
                }
                return obj;
            case 5:
                mu7 mu7Var = (mu7) obj3;
                ((zq5) obj2).setValue(Boolean.FALSE);
                mu7Var.a.setValue(le2.X);
                mu7Var.b = -1;
                return obj;
            case 6:
                return Boolean.valueOf(rg.f((rg) obj3, (KeyEvent) obj2));
            case 7:
                jq7 jq7Var = (jq7) obj3;
                zg zgVar = (zg) obj2;
                yp7 yp7Var = jq7Var.i0;
                yp7 yp7Var2 = jq7Var.j0;
                Float f = jq7Var.Z;
                Float f2 = jq7Var.h0;
                float fFloatValue = (yp7Var == null || f == null) ? 0.0f : ((Number) yp7Var.a.a()).floatValue() - f.floatValue();
                float fFloatValue2 = (yp7Var2 == null || f2 == null) ? 0.0f : ((Number) yp7Var2.a.a()).floatValue() - f2.floatValue();
                if (fFloatValue != 0.0f || fFloatValue2 != 0.0f) {
                    int iV = zgVar.v(jq7Var.X);
                    sa saVar = (sa) zgVar.m().b(zgVar.m0);
                    if (saVar != null) {
                        try {
                            p4 p4Var = zgVar.o0;
                            if (p4Var != null) {
                                p4Var.a.setBoundsInScreen(zgVar.e(saVar));
                            }
                        } catch (IllegalStateException unused) {
                        }
                    }
                    sa saVar2 = (sa) zgVar.m().b(zgVar.n0);
                    if (saVar2 != null) {
                        try {
                            p4 p4Var2 = zgVar.p0;
                            if (p4Var2 != null) {
                                p4Var2.a.setBoundsInScreen(zgVar.e(saVar2));
                            }
                        } catch (IllegalStateException unused2) {
                        }
                    }
                    zgVar.h0.invalidate();
                    sa saVar3 = (sa) zgVar.m().b(iV);
                    if (saVar3 != null && (qw7Var = saVar3.a) != null && (p74Var = qw7Var.c) != null) {
                        if (yp7Var != null) {
                            zgVar.r0.i(iV, yp7Var);
                        }
                        if (yp7Var2 != null) {
                            zgVar.s0.i(iV, yp7Var2);
                        }
                        zgVar.r(p74Var);
                    }
                }
                if (yp7Var != null) {
                    jq7Var.Z = (Float) yp7Var.a.a();
                }
                if (yp7Var2 != null) {
                    jq7Var.h0 = (Float) yp7Var2.a.a();
                }
                return obj;
            case 8:
                ((ad7) obj3).X = ((f13) obj2).a();
                return obj;
            case 9:
                l50 l50Var = (l50) obj2;
                Object obj4 = (Context) obj3;
                while (true) {
                    if (obj4 instanceof Activity) {
                        activity = (Activity) obj4;
                    } else if (obj4 instanceof ContextWrapper) {
                        Object baseContext = ((ContextWrapper) obj4).getBaseContext();
                        baseContext.getClass();
                        obj4 = baseContext;
                    }
                }
                if (activity != null) {
                    p50 p50Var = p50.a;
                    p50.f(activity, l50Var, f50.Z);
                }
                return obj;
            case DictionaryEntry.BASE_FORM /* 10 */:
                ((pe1) obj3).c = (f13) obj2;
                return obj;
            case DictionaryEntry.READING /* 11 */:
                m80 m80Var = (m80) obj3;
                r74 r74Var = (r74) obj2;
                m80Var.A0 = m80Var.v0.a(r74Var.X.b(), r74Var.getLayoutDirection(), r74Var);
                return obj;
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                ((zq5) obj2).setValue((Uri) obj3);
                return obj;
            case 13:
                h69 h69Var = (h69) obj3;
                zq5 zq5Var = (zq5) obj2;
                if (!q79.b(h69Var.b, ((h69) zq5Var.getValue()).b) || !tt3.o0(h69Var.c, ((h69) zq5Var.getValue()).c)) {
                    zq5Var.setValue(h69Var);
                }
                return obj;
            case 14:
                g79 g79Var = (g79) obj3;
                cp cpVar = (cp) obj2;
                if (g79Var == null) {
                    return cpVar;
                }
                r98 r98Var = g79Var.c;
                boolean zIsEmpty = r98Var.isEmpty();
                cp cpVar2 = g79Var.b;
                if (!zIsEmpty) {
                    r39 r39Var = new r39(cpVar2);
                    int size = r98Var.size();
                    for (int i = 0; i < size; i++) {
                        ((h13) r98Var.get(i)).b(r39Var);
                    }
                    cpVar2 = r39Var.b;
                }
                g79Var.b = cpVar2;
                return cpVar2 == null ? cpVar : cpVar2;
            case 15:
                f13 f13Var = (f13) obj3;
                yv5 yv5Var = (yv5) obj2;
                if (f13Var != null && (qc7Var = (qc7) f13Var.a()) != null) {
                    return qc7Var;
                }
                if (!yv5Var.A1().r0) {
                    yv5Var = null;
                }
                if (yv5Var != null) {
                    return n62.k(0L, y32.e0(yv5Var.Z));
                }
                return null;
            case 16:
                ((li0) obj3).u0.b((ni0) obj2);
                return obj;
            case 17:
                ((CameraManager) obj3).unregisterAvailabilityCallback((ck0) obj2);
                return obj;
            case 18:
                ((wk0) obj3).Z.unregisterAvailabilityCallback((vk0) obj2);
                return obj;
            case 19:
                ((CameraManager) obj3).unregisterAvailabilityCallback((vk0) obj2);
                return obj;
            case 20:
                return Boolean.valueOf(((AtomicBoolean) obj3).get() || ((Boolean) ((f13) obj2).a()).booleanValue());
            case 21:
                return new az0(bi1.E((Context) obj3, (jz0) obj2), true);
            case 22:
                ((v05) obj3).E.setValue((f01) obj2);
                return obj;
            case 23:
                u45 u45Var = (u45) obj2;
                return Integer.valueOf(((c21) obj3).a(u45Var.a.h() - u45Var.e));
            case 24:
                ArrayList arrayList = (ArrayList) obj2;
                ((ny3) obj3).a.l(i81.J0(arrayList), arrayList);
                return obj;
            case 25:
                return r55.Y(new g76((go2) obj3, (k21) obj2));
            case 26:
                b33 b33Var = ((dg1) obj3).X;
                o78 o78Var = b33Var.c;
                n78 n78VarE = o78Var.e();
                int i2 = 0;
                while (i2 < o78Var.Y) {
                    try {
                        if (n78VarE.l(i2)) {
                            Object objN = n78VarE.n(i2);
                            if (objN != obj2) {
                                he7 he7Var = objN instanceof he7 ? (he7) objN : null;
                                if ((he7Var != null ? he7Var.a() : null) == obj2) {
                                }
                            }
                            lx5 lx5Var2 = new lx5(i2, null);
                            n78VarE.c();
                            lx5Var = lx5Var2;
                            if (lx5Var != null) {
                                int i3 = lx5Var.a;
                                Integer num = lx5Var.b;
                                n78 n78VarE2 = o78Var.e();
                                try {
                                    ArrayList arrayListN0 = l80.n0(n78VarE2, i3, num);
                                    n78VarE2.c();
                                    listB1 = i81.b1(arrayListN0, b33Var.I());
                                } finally {
                                    n78VarE2.c();
                                }
                            } else {
                                listB1 = ge2.X;
                            }
                            return new cf1(listB1, b33Var.D);
                        }
                        int[] iArr = n78VarE.b;
                        int i4 = i2 + 1;
                        int iD = (i4 < n78VarE.c ? iArr[(i4 * 5) + 4] : n78VarE.e) - q78.d(i2, iArr);
                        for (int i5 = 0; i5 < iD; i5++) {
                            Object objH = n78VarE.h(i2, i5);
                            if (objH != obj2) {
                                he7 he7Var2 = objH instanceof he7 ? (he7) objH : null;
                                if ((he7Var2 != null ? he7Var2.a() : null) != obj2) {
                                }
                            }
                            lx5Var = new lx5(i2, Integer.valueOf(i5));
                            if (lx5Var != null) {
                            }
                            return new cf1(listB1, b33Var.D);
                        }
                        i2 = i4;
                    } finally {
                    }
                }
                if (lx5Var != null) {
                }
                return new cf1(listB1, b33Var.D);
            case 27:
                CrashActivity crashActivity = (CrashActivity) obj3;
                String str = (String) obj2;
                int i6 = CrashActivity.A0;
                String str2 = new SimpleDateFormat("yyyyMMdd_HHmmss", Locale.US).format(new Date());
                try {
                    File file = new File(crashActivity.getCacheDir(), "shared");
                    file.mkdirs();
                    File file2 = new File(file, "auvalys_crash_" + str2 + ".txt");
                    kp2.B0(file2, str, cx0.a);
                    int i7 = LookFileProvider.l0;
                    Intent intentAddFlags = new Intent("android.intent.action.SEND").setType("text/plain").putExtra("android.intent.extra.STREAM", FileProvider.c(crashActivity, i52.j(crashActivity), file2)).putExtra("android.intent.extra.SUBJECT", crashActivity.getString(R.string.look_crash_subject)).addFlags(1);
                    intentAddFlags.getClass();
                    crashActivity.startActivity(Intent.createChooser(intentAddFlags, crashActivity.getString(R.string.look_crash_chooser)));
                    tg7Var = obj;
                } catch (Throwable th) {
                    tg7Var = new tg7(th);
                }
                if (tg7Var instanceof tg7) {
                    try {
                        Intent intentPutExtra = new Intent("android.intent.action.SEND").setType("text/plain").putExtra("android.intent.extra.TEXT", str).putExtra("android.intent.extra.SUBJECT", crashActivity.getString(R.string.look_crash_subject));
                        intentPutExtra.getClass();
                        crashActivity.startActivity(Intent.createChooser(intentPutExtra, crashActivity.getString(R.string.look_crash_chooser)));
                    } catch (Throwable unused3) {
                    }
                }
                return obj;
            case 28:
                Context context2 = (Context) obj3;
                vo1 vo1Var = (vo1) obj2;
                Object systemService = context2.getSystemService("clipboard");
                ClipboardManager clipboardManager = systemService instanceof ClipboardManager ? (ClipboardManager) systemService : null;
                if (clipboardManager != null) {
                    clipboardManager.setPrimaryClip(ClipData.newPlainText("Auvalys", tn1.b(vo1Var) + "\n" + vo1Var.h));
                }
                e86 e86Var = jb9.a;
                wl1.x(context2, R.string.crash_admin_copied, null);
                return obj;
            default:
                ((h13) obj3).b(new il1((co1) obj2, b2));
                return obj;
        }
    }
}
