package defpackage;

import android.os.Build;
import android.view.View;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import com.auvalys.music.feature.update.UpdateService;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class bj implements ks2 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ Object Y;

    public bj(UpdateService updateService, im1 im1Var) {
        this.X = (byte) 14;
        this.Y = updateService;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object a(int i, ek1 ek1Var) {
        hp1 hp1Var;
        if (ek1Var instanceof hp1) {
            hp1Var = (hp1) ek1Var;
            int i2 = hp1Var.j0;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                hp1Var.j0 = i2 - Integer.MIN_VALUE;
            } else {
                hp1Var = new hp1(this, ek1Var);
            }
        }
        Object obj = hp1Var.h0;
        int i3 = hp1Var.j0;
        if (i3 == 0) {
            x32.R(obj);
            lq7 lq7Var = (lq7) this.Y;
            hp1Var.j0 = 1;
            Object objU = n62.U(lq7Var, i - lq7Var.a.h(), hp1Var);
            jm1 jm1Var = jm1.X;
            if (objU == jm1Var) {
                return jm1Var;
            }
        } else {
            if (i3 != 1) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            x32.R(obj);
        }
        return dj9.a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0075, code lost:
    
        if (defpackage.um.b((defpackage.um) r13, r2, r3, null, null, r6, 12) == r12) goto L22;
     */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object b(ek1 ek1Var) {
        ts4 ts4Var;
        if (ek1Var instanceof ts4) {
            ts4Var = (ts4) ek1Var;
            int i = ts4Var.j0;
            if ((i & Integer.MIN_VALUE) != 0) {
                ts4Var.j0 = i - Integer.MIN_VALUE;
            } else {
                ts4Var = new ts4(this, ek1Var);
            }
        }
        ts4 ts4Var2 = ts4Var;
        Object obj = ts4Var2.h0;
        int i2 = ts4Var2.j0;
        Object obj2 = this.Y;
        jm1 jm1Var = jm1.X;
        if (i2 == 0) {
            x32.R(obj);
            Float f = new Float(1.0f);
            zg9 zg9VarH0 = rw.h0(160, 0, null, 6);
            ts4Var2.j0 = 1;
            if (um.b((um) obj2, f, zg9VarH0, null, null, ts4Var2, 12) != jm1Var) {
            }
            return jm1Var;
        }
        if (i2 != 1) {
            if (i2 == 2) {
                x32.R(obj);
                return dj9.a;
            }
            qi0.p("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        x32.R(obj);
        Float f2 = new Float(0.0f);
        zg9 zg9VarH02 = rw.h0(1100, 0, null, 6);
        ts4Var2.j0 = 2;
    }

    @Override // defpackage.ks2
    public final Object h(Object obj, ek1 ek1Var) {
        Object objH;
        Object objF;
        int iIntValue;
        String str;
        switch (this.X) {
            case 0:
                yq3 yq3Var = (yq3) this.Y;
                if (Build.VERSION.SDK_INT >= 34) {
                    yq3Var.T().startStylusHandwriting((View) yq3Var.Y);
                }
                return dj9.a;
            case 1:
                ((Number) obj).intValue();
                dj9 dj9Var = dj9.a;
                if (((zt5) this.Y).e.h() == 2) {
                    ag4.a.i(dj9Var);
                }
                return dj9Var;
            case 2:
                ((Number) obj).intValue();
                ej6 ej6Var = (ej6) this.Y;
                if (((Number) ej6Var.b.e()).floatValue() > 0.001f) {
                    ej6Var.b();
                }
                return dj9.a;
            case 3:
                gr0 gr0Var = (gr0) obj;
                wk0 wk0Var = (wk0) this.Y;
                sj8 sj8Var = wk0Var.j0;
                dj9 dj9Var2 = dj9.a;
                if (gr0Var instanceof cr0) {
                    sj8Var.h(gr0Var, ek1Var);
                    return dj9Var2;
                }
                if (!(gr0Var instanceof er0)) {
                    return ((gr0Var instanceof dr0) && (objH = wk0Var.l0.h(dj9Var2, ek1Var)) == jm1.X) ? objH : dj9Var2;
                }
                sj8Var.h(gr0Var, ek1Var);
                return dj9Var2;
            case 4:
                return a(((Number) obj).intValue(), ek1Var);
            case 5:
                dj9 dj9Var3 = dj9.a;
                xs1 xs1Var = (xs1) this.Y;
                return ((xs1Var.k0.b() instanceof up2) || (objF = xs1Var.f(true, ek1Var)) != jm1.X) ? dj9Var3 : objF;
            case 6:
                ((ad7) this.Y).X = obj;
                throw new g(this);
            case 7:
                int iIntValue2 = ((Number) obj).intValue();
                dj9 dj9Var4 = dj9.a;
                th6 th6Var = (th6) this.Y;
                th6Var.getClass();
                Integer num = (Integer) i81.M0(iIntValue2, (List) th6Var.o.getValue());
                if (num != null && (iIntValue = num.intValue()) != th6Var.l.h() && iIntValue >= 0 && iIntValue < th6Var.d().size()) {
                    th6Var.v(4000L, new hg(iIntValue, (byte) 9));
                }
                return dj9Var4;
            case 8:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                vc7 vc7Var = (vc7) this.Y;
                if (vc7Var.X && !zBooleanValue) {
                    gs4.a.k();
                }
                vc7Var.X = zBooleanValue;
                return dj9.a;
            case 9:
                return b(ek1Var);
            case DictionaryEntry.BASE_FORM /* 10 */:
                ((nm5) this.Y).Z.i(((Number) obj).floatValue());
                return dj9.a;
            case DictionaryEntry.READING /* 11 */:
                if (((Boolean) obj).booleanValue()) {
                    ((j38) this.Y).e.a();
                }
                return dj9.a;
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                ((e86) ((aj0) this.Y).h0).setValue((qq5) obj);
                return dj9.a;
            case 13:
                ei8 ei8Var = (ei8) obj;
                String str2 = ei8Var.a;
                if (str2 != null) {
                    qh8 qh8Var = (qh8) this.Y;
                    if (rp8.e0(str2) || qh8Var.c.equals("spotify:collection:tracks")) {
                        str2 = null;
                    }
                    if (str2 != null) {
                        ((qh8) this.Y).d.setValue(str2);
                    }
                }
                String str3 = ei8Var.b;
                if (str3 != null) {
                    ((qh8) this.Y).e.setValue(str3);
                }
                if ((((String) ((qh8) this.Y).f.getValue()) == null || !((qh8) this.Y).c.equals("spotify:collection:tracks")) && (str = ei8Var.c) != null) {
                    ((qh8) this.Y).f.setValue(str);
                }
                Integer num2 = ei8Var.d;
                if (num2 != null) {
                    ((qh8) this.Y).g.setValue(new Integer(num2.intValue()));
                }
                int size = ((qh8) this.Y).o.size();
                qh8 qh8Var2 = (qh8) this.Y;
                synchronized (qh8Var2) {
                    try {
                        n81.v0(qh8Var2.o, ei8Var.e);
                        qh8Var2.p = (ql7[]) Arrays.copyOf(qh8Var2.p, qh8Var2.o.size());
                        int size2 = qh8Var2.o.size();
                        for (int i = size; i < size2; i++) {
                            jh8 jh8Var = jh8.a;
                            Object obj2 = qh8Var2.o.get(i);
                            obj2.getClass();
                            Object objA = jh8Var.a(jh8.b((di8) obj2));
                            qh8Var2.p[i] = objA instanceof oc9 ? new nl7((oc9) objA) : tt3.o0(objA, jh8.d) ? pl7.a : ol7.a;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                qh8 qh8Var3 = (qh8) this.Y;
                qh8Var3.i.setValue(i81.s1(qh8Var3.o));
                qh8 qh8Var4 = (qh8) this.Y;
                qh8Var4.h.setValue(Integer.valueOf(((Number) qh8Var4.h.getValue()).intValue() + ei8Var.g));
                ((qh8) this.Y).q = true;
                int size3 = ((qh8) this.Y).o.size();
                while (size < size3) {
                    if (tt3.o0(((qh8) this.Y).p[size], ol7.a)) {
                        ((qh8) this.Y).r.b(Integer.valueOf(size));
                    }
                    size++;
                }
                return dj9.a;
            case 14:
                zk9 zk9Var = (zk9) obj;
                UpdateService updateService = (UpdateService) this.Y;
                int i2 = UpdateService.h0;
                if ((zk9Var instanceof sk9) || ((zk9Var instanceof yk9) && !((yk9) zk9Var).c)) {
                    try {
                        new xw5(updateService).a(4211, updateService.a(zk9Var));
                    } catch (Throwable unused) {
                    }
                } else {
                    try {
                        updateService.stopForeground(1);
                    } catch (Throwable unused2) {
                    }
                    updateService.Z = false;
                    updateService.stopSelf();
                }
                return dj9.a;
            default:
                qq0 qq0Var = (qq0) obj;
                uv9 uv9Var = (uv9) this.Y;
                synchronized (uv9Var.e) {
                    try {
                        if (qq0Var instanceof vq0) {
                            ov9 ov9Var = new ov9((qf) ((vq0) qq0Var).a);
                            uv9Var.g = ov9Var;
                            uv9Var.b(new vq0(ov9Var));
                        } else {
                            uv9Var.b(qq0Var);
                        }
                    } finally {
                    }
                }
                return dj9.a;
        }
    }

    public /* synthetic */ bj(Object obj, byte b) {
        this.X = b;
        this.Y = obj;
    }
}
