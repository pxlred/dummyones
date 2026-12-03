package defpackage;

import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.SystemClock;
import android.util.Log;
import android.view.Choreographer;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import java.io.File;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class kg implements Runnable {
    public final /* synthetic */ byte X;

    public /* synthetic */ kg(gq0 gq0Var, Set set) {
        this.X = (byte) 1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        fc5 fc5VarA;
        String string;
        Object tg7Var;
        String string2;
        Object tg7Var2;
        String str = null;
        int i = 0;
        switch (this.X) {
            case 0:
                lq5 lq5Var = rg.Q1;
                synchronized (lq5Var) {
                    try {
                        int i2 = Build.VERSION.SDK_INT;
                        Object[] objArr = lq5Var.a;
                        int i3 = lq5Var.b;
                        if (i2 < 30) {
                            while (i < i3) {
                                rg rgVar = (rg) objArr[i];
                                boolean showLayoutBounds = rgVar.getShowLayoutBounds();
                                Class cls = rg.N1;
                                rgVar.setShowLayoutBounds(ah.B());
                                if (showLayoutBounds != rgVar.getShowLayoutBounds()) {
                                    rgVar.post(new ig(rgVar, (byte) 2));
                                }
                                i++;
                            }
                        } else {
                            while (i < i3) {
                                rg rgVar2 = (rg) objArr[i];
                                rgVar2.post(new ig(rgVar2, (byte) 3));
                                i++;
                            }
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return;
            case 1:
            case 2:
            case 3:
            case 4:
                return;
            case 5:
                sw3.i0 = false;
                Choreographer.getInstance().postFrameCallback(sw3.h0);
                return;
            case 6:
                try {
                    sw3.p0 = true;
                    sw3.g(sw3.k, 0);
                    if (sw3.g.M == gy4.Y) {
                        nh6 nh6Var = sw3.y;
                        if (nh6Var != null && (fc5VarA = nh6Var.a()) != null) {
                            str = fc5VarA.a;
                        }
                        sw3.A = str;
                        sw3.h(true);
                        return;
                    }
                    return;
                } catch (RuntimeException e) {
                    Log.w("AuvalysIsland", "island failed", e);
                    return;
                }
            case 7:
                try {
                    if (sw3.s.b(SystemClock.uptimeMillis()) || sw3.i.b > 0.01f) {
                        return;
                    }
                    sw3.u();
                    return;
                } catch (RuntimeException e2) {
                    Log.w("AuvalysIsland", "island failed", e2);
                    return;
                }
            case 8:
                sw3.h(true);
                return;
            case 9:
                sw3.e();
                return;
            case DictionaryEntry.BASE_FORM /* 10 */:
                try {
                    sw3.f();
                    return;
                } catch (RuntimeException e3) {
                    Log.w("AuvalysIsland", "island failed", e3);
                    return;
                }
            case DictionaryEntry.READING /* 11 */:
                File file = uk5.e;
                if (file == null) {
                    return;
                }
                synchronized (uk5.b) {
                    StringBuilder sb = new StringBuilder(65536);
                    uk5.c.h(sb);
                    string = sb.toString();
                }
                try {
                    File file2 = new File(file.getParentFile(), "mix_graph.tsv.tmp");
                    kp2.B0(file2, string, cx0.a);
                    if (!file2.renameTo(file)) {
                        file.delete();
                        file2.renameTo(file);
                    }
                    tg7Var = dj9.a;
                } catch (Throwable th2) {
                    tg7Var = new tg7(th2);
                }
                Throwable thA = ug7.a(tg7Var);
                if (thA != null) {
                    Log.w("MixBook", "graph not saved", thA);
                    return;
                }
                return;
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                File file3 = wl5.c;
                if (file3 == null) {
                    return;
                }
                LinkedHashMap linkedHashMap = wl5.b;
                synchronized (linkedHashMap) {
                    try {
                        StringBuilder sb2 = new StringBuilder(linkedHashMap.size() * 20);
                        for (Map.Entry entry : linkedHashMap.entrySet()) {
                            String str2 = (String) entry.getKey();
                            int iIntValue = ((Number) entry.getValue()).intValue();
                            sb2.append(str2);
                            sb2.append('\t');
                            sb2.append(iIntValue);
                            sb2.append('\n');
                        }
                        string2 = sb2.toString();
                    } catch (Throwable th3) {
                        throw th3;
                    }
                }
                try {
                    File file4 = new File(file3.getParentFile(), "song_mood.tsv.tmp");
                    kp2.B0(file4, string2, cx0.a);
                    if (!file4.renameTo(file3)) {
                        file3.delete();
                        file4.renameTo(file3);
                    }
                    tg7Var2 = dj9.a;
                } catch (Throwable th4) {
                    tg7Var2 = new tg7(th4);
                }
                Throwable thA2 = ug7.a(tg7Var2);
                if (thA2 != null) {
                    Log.w("MoodBook", "mood file not saved", thA2);
                    return;
                }
                return;
            case 13:
                e86 e86Var = jb9.a;
                jb9.a.setValue(null);
                return;
            case 14:
                Context context = fy9.e;
                if (context == null) {
                    return;
                }
                fy9.e();
                fy9.c(context, fy9.d);
                fy9.g(context);
                Handler handler = vy9.a;
                vy9.a(context, true);
                return;
            default:
                fy9.f();
                return;
        }
    }

    public /* synthetic */ kg(byte b) {
        this.X = b;
    }

    public /* synthetic */ kg(zt0 zt0Var) {
        this.X = (byte) 2;
    }

    public /* synthetic */ kg(zt0 zt0Var, int i) {
        this.X = (byte) 3;
    }

    private final void a() {
    }

    private final void b() {
    }

    private final void c() {
    }

    private final void d() {
    }
}
