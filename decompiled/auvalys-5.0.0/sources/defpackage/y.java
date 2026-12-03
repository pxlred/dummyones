package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.media.MediaPlayer;
import android.os.Build;
import android.view.TextureView;
import android.view.accessibility.AccessibilityManager;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import java.io.File;
import java.io.FileOutputStream;
import java.nio.charset.Charset;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class y implements h13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ Object Y;
    public final /* synthetic */ Object Z;

    public /* synthetic */ y(Object obj, Object obj2, byte b) {
        this.X = b;
        this.Z = obj;
        this.Y = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.h13
    public final Object b(Object obj) {
        wk4 wk4Var;
        Object[] objArr = 0;
        char c = 1;
        byte b = 0;
        switch (this.X) {
            case 0:
                ei4 ei4Var = (ei4) this.Z;
                MediaPlayer[] mediaPlayerArr = (MediaPlayer[]) this.Y;
                k42 k42Var = (k42) obj;
                k42Var.getClass();
                u uVar = new u(k42Var, mediaPlayerArr);
                ei4Var.a(uVar);
                return new d0(ei4Var, uVar, k42Var, mediaPlayerArr);
            case 1:
                Context context = (Context) this.Z;
                MediaPlayer[] mediaPlayerArr2 = (MediaPlayer[]) this.Y;
                Context context2 = (Context) obj;
                context2.getClass();
                TextureView textureView = new TextureView(context2);
                textureView.setSurfaceTextureListener(new c0(context, mediaPlayerArr2, textureView));
                return textureView;
            case 2:
                ((aq5) this.Z).b((fv6) this.Y);
                return dj9.a;
            case 3:
                zk4 zk4Var = (zk4) this.Z;
                AccessibilityManager accessibilityManager = (AccessibilityManager) this.Y;
                if (((nh4) obj) == nh4.ON_RESUME) {
                    zk4Var.getClass();
                    zk4Var.Z.setValue(Boolean.valueOf(accessibilityManager.isEnabled()));
                    accessibilityManager.addAccessibilityStateChangeListener(zk4Var);
                    xk4 xk4Var = zk4Var.h0;
                    if (xk4Var != null) {
                        xk4Var.X.setValue(Boolean.valueOf(accessibilityManager.isTouchExplorationEnabled()));
                        accessibilityManager.addTouchExplorationStateChangeListener(xk4Var);
                    }
                    if (Build.VERSION.SDK_INT >= 33 && (wk4Var = zk4Var.i0) != null) {
                        wk4Var.a.setValue(Boolean.valueOf(zk4.a(accessibilityManager)));
                        wk4Var.b.setValue(Boolean.valueOf(zk4.b(accessibilityManager)));
                        l4.b(accessibilityManager, vk4.d(wk4Var));
                    }
                }
                return dj9.a;
            case 4:
                f6 f6Var = (f6) this.Z;
                bu buVar = (bu) this.Y;
                pm7 pm7Var = (pm7) obj;
                pm7Var.getClass();
                f6Var.e.U(pm7Var, buVar);
                return dj9.a;
            case 5:
                f6 f6Var2 = (f6) this.Z;
                wm6 wm6Var = (wm6) this.Y;
                pm7 pm7Var2 = (pm7) obj;
                pm7Var2.getClass();
                f6Var2.g.U(pm7Var2, wm6Var);
                return dj9.a;
            case 6:
                f6 f6Var3 = (f6) this.Z;
                List list = (List) this.Y;
                pm7 pm7Var3 = (pm7) obj;
                pm7Var3.getClass();
                return f6Var3.b.h0(pm7Var3, list);
            case 7:
                f6 f6Var4 = (f6) this.Z;
                du duVar = (du) this.Y;
                pm7 pm7Var4 = (pm7) obj;
                pm7Var4.getClass();
                f6Var4.f.U(pm7Var4, duVar);
                return dj9.a;
            case 8:
                f6 f6Var5 = (f6) this.Z;
                dc dcVar = (dc) this.Y;
                pm7 pm7Var5 = (pm7) obj;
                pm7Var5.getClass();
                f6Var5.d.U(pm7Var5, dcVar);
                return dj9.a;
            case 9:
                f6 f6Var6 = (f6) this.Z;
                zc8 zc8Var = (zc8) this.Y;
                pm7 pm7Var6 = (pm7) obj;
                pm7Var6.getClass();
                f6Var6.c.U(pm7Var6, zc8Var);
                return dj9.a;
            case DictionaryEntry.BASE_FORM /* 10 */:
                f6 f6Var7 = (f6) this.Z;
                rk6 rk6Var = (rk6) this.Y;
                pm7 pm7Var7 = (pm7) obj;
                pm7Var7.getClass();
                f6Var7.i.U(pm7Var7, rk6Var);
                return dj9.a;
            case DictionaryEntry.READING /* 11 */:
                f6 f6Var8 = (f6) this.Z;
                fk6 fk6Var = (fk6) this.Y;
                pm7 pm7Var8 = (pm7) obj;
                pm7Var8.getClass();
                f6Var8.h.U(pm7Var8, fk6Var);
                return dj9.a;
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                cc ccVar = (cc) this.Z;
                dc dcVar2 = (dc) this.Y;
                pm7 pm7Var9 = (pm7) obj;
                pm7Var9.getClass();
                ccVar.b.U(pm7Var9, dcVar2);
                return dj9.a;
            case 13:
                cc ccVar2 = (cc) this.Z;
                List list2 = (List) this.Y;
                pm7 pm7Var10 = (pm7) obj;
                pm7Var10.getClass();
                ccVar2.b.T(pm7Var10, list2);
                return dj9.a;
            case 14:
                Resources resources = (Resources) this.Z;
                qw7 qw7Var = (qw7) obj;
                sa saVar = (sa) ((ks3) this.Y).b(qw7Var.f);
                return Boolean.valueOf(l80.b0(qw7Var, resources, saVar != null && saVar.c));
            case 15:
                return new zq3((tc4) this.Z, new x6((zj) this.Y, (byte) 4));
            case 16:
                so6 so6Var = (so6) this.Z;
                so6Var.setPositionProvider((vo6) this.Y);
                so6Var.r();
                return new ik((byte) 0);
            case 17:
                ((p74) this.Z).e0(((ll5) obj).c((ll5) this.Y));
                return dj9.a;
            case 18:
                ei4 ei4Var2 = (ei4) this.Z;
                zq5 zq5Var = (zq5) this.Y;
                ((k42) obj).getClass();
                zq5Var.setValue(Boolean.valueOf(ei4Var2.i.compareTo(oh4.h0) >= 0));
                xm xmVar = new xm(ei4Var2, zq5Var, b);
                ei4Var2.a(xmVar);
                return new e0((Object) ei4Var2, (Object) xmVar, (byte) (c == true ? 1 : 0));
            case 19:
                fj6 fj6Var = (fj6) this.Z;
                um umVar = (um) this.Y;
                z63 z63Var = (z63) obj;
                z63Var.getClass();
                z63Var.m(((Number) umVar.e()).floatValue() * (fj6Var != null ? v62.A((((Number) fj6Var.a.a()).floatValue() - 0.9f) / 0.1f, 0.0f, 1.0f) : 1.0f));
                return dj9.a;
            case 20:
                Activity activity = (Activity) this.Z;
                zt5 zt5Var = (zt5) this.Y;
                ((k42) obj).getClass();
                sq sqVar = new sq(zt5Var, b);
                td1 td1Var = activity instanceof td1 ? (td1) activity : null;
                if (td1Var != null) {
                    td1Var.p0.add(sqVar);
                }
                return new e0((Object) activity, (Object) sqVar, (byte) 3);
            case 21:
                zt5 zt5Var2 = (zt5) this.Z;
                th6 th6Var = (th6) this.Y;
                sp5 sp5Var = (sp5) obj;
                sp5Var.getClass();
                if (sp5Var instanceof bc) {
                    zt5Var2.d(new ik7(((bc) sp5Var).a));
                } else if (sp5Var instanceof yt) {
                    zt5Var2.d(new jk7(((yt) sp5Var).a));
                } else if (sp5Var instanceof nj6) {
                    zt5Var2.d(new nk7(((nj6) sp5Var).a));
                } else {
                    if (!(sp5Var instanceof oc9)) {
                        k91.d();
                        return null;
                    }
                    th6Var.l((oc9) sp5Var);
                }
                return dj9.a;
            case 22:
                a08 a08Var = (a08) this.Z;
                pj8 pj8Var = (pj8) this.Y;
                n92 n92Var = (n92) obj;
                n92Var.getClass();
                a08Var.a(n92Var, ((Number) pj8Var.getValue()).floatValue());
                return dj9.a;
            case 23:
                ej6 ej6Var = (ej6) this.Z;
                zt5 zt5Var3 = (zt5) this.Y;
                tk7 tk7Var = (tk7) obj;
                tk7Var.getClass();
                if (((Number) ej6Var.b.e()).floatValue() > 0.001f) {
                    ej6Var.b();
                }
                zt5Var3.d(tk7Var);
                return dj9.a;
            case 24:
                au auVar = (au) this.Z;
                List list3 = (List) this.Y;
                pm7 pm7Var11 = (pm7) obj;
                pm7Var11.getClass();
                auVar.b.T(pm7Var11, list3);
                return dj9.a;
            case 25:
                au auVar2 = (au) this.Z;
                bu buVar2 = (bu) this.Y;
                pm7 pm7Var12 = (pm7) obj;
                pm7Var12.getClass();
                auVar2.b.U(pm7Var12, buVar2);
                return dj9.a;
            case 26:
                w98 w98Var = (w98) this.Z;
                gj5 gj5Var = (gj5) obj;
                String str = (String) ((aj0) ((eq) this.Y).Y).Z;
                File file = w98Var.a;
                gj5Var.getClass();
                try {
                    if (!w98Var.a(str).contains(gj5Var)) {
                        File parentFile = file.getParentFile();
                        if (parentFile != null) {
                            parentFile.mkdirs();
                        }
                        String str2 = str + " " + gj5Var.name() + "\n";
                        Charset charset = cx0.a;
                        charset.getClass();
                        FileOutputStream fileOutputStream = new FileOutputStream(file, true);
                        try {
                            kp2.D0(fileOutputStream, str2, charset);
                            fileOutputStream.close();
                        } finally {
                        }
                    }
                } catch (Throwable unused) {
                }
                return dj9.a;
            case 27:
                v13 v13Var = (v13) this.Z;
                gj5 gj5Var2 = (gj5) this.Y;
                Boolean bool = (Boolean) obj;
                bool.getClass();
                v13Var.l(gj5Var2, bool);
                return dj9.a;
            case 28:
                zc7 zc7Var = (zc7) this.Z;
                h13 h13Var = (h13) this.Y;
                Long l = (Long) obj;
                zc7Var.X = l.longValue();
                h13Var.b(l);
                return dj9.a;
            default:
                bq bqVar = (bq) this.Z;
                q7 q7Var = (q7) this.Y;
                Boolean bool2 = (Boolean) obj;
                bool2.getClass();
                bqVar.e.c1(px6.a, bool2);
                sw6 sw6Var = sw6.a;
                String str3 = q7Var.a;
                str3.getClass();
                vn vnVar = sw6.b;
                synchronized (vnVar) {
                    vnVar.remove(str3);
                }
                ay6 ay6Var = ay6.a;
                ck1 ck1Var = bqVar.b;
                px1 px1Var = w32.a;
                rr5.Y(ck1Var, mw1.Z, null, new i6(bqVar, objArr == true ? 1 : 0, (byte) 26), 2);
                return dj9.a;
        }
    }
}
