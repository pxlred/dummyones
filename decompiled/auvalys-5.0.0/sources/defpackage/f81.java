package defpackage;

import ai.onnxruntime.R;
import android.content.Context;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.os.Handler;
import android.util.Log;
import android.view.Surface;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import java.io.File;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class f81 extends vt8 implements v13 {
    public final /* synthetic */ byte i0;
    public boolean j0;
    public Object k0;
    public Object l0;
    public Object m0;
    public Object n0;
    public final /* synthetic */ Object o0;
    public final /* synthetic */ Object p0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f81(bq bqVar, String str, String str2, fk6 fk6Var, pj8 pj8Var, pj8 pj8Var2, ek1 ek1Var) {
        super(2, ek1Var);
        this.i0 = (byte) 5;
        this.l0 = bqVar;
        this.k0 = str;
        this.m0 = str2;
        this.n0 = fk6Var;
        this.o0 = pj8Var;
        this.p0 = pj8Var2;
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:62:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final Object s(Object obj) {
        Object tg7Var;
        Map map;
        l87 l87VarY;
        Object objV;
        Object next;
        boolean z = this.j0;
        try {
        } catch (Throwable th) {
            tg7Var = new tg7(th);
        }
        if (!z) {
            x32.R(obj);
            bq bqVar = (bq) this.m0;
            p97 p97Var = (p97) this.n0;
            Context context = (Context) this.o0;
            j67 j67Var = (j67) this.p0;
            ArrayList arrayList = new ArrayList();
            bz2 bz2VarO = bqVar.a().f().O();
            Object[] objArr = {new Long(p97Var.d), new Long(p97Var.e)};
            bz2VarO.getClass();
            Cursor cursorS = bz2VarO.s(new ka4("SELECT songId, startedAt, playedMs FROM play_event WHERE startedAt >= ? AND startedAt < ?", objArr, (byte) 17));
            while (cursorS.moveToNext()) {
                try {
                    String string = cursorS.getString(0);
                    string.getClass();
                    arrayList.add(new r97(cursorS.getLong(1), cursorS.getLong(2), string));
                } finally {
                }
            }
            cursorS.close();
            File file = new File(context.getFilesDir(), "song_mood.tsv");
            byte b = 3;
            if (file.exists()) {
                HashMap map2 = new HashMap();
                kp2.x0(file, cx0.a, new z00(map2, b));
                map = map2;
            } else {
                map = he2.X;
            }
            nb6 nb6Var = p97Var.f;
            int i = p97Var.g;
            long j = p97Var.d;
            long j2 = p97Var.e;
            long jCurrentTimeMillis = System.currentTimeMillis();
            ZoneId zoneIdSystemDefault = ZoneId.systemDefault();
            zoneIdSystemDefault.getClass();
            l87VarY = d6.y(arrayList, nb6Var, i, j, j2, jCurrentTimeMillis, zoneIdSystemDefault, new y41(map, b));
            String str = l87VarY.i;
            if (str != null) {
                List list = j67Var.a;
                if (list != null) {
                    Iterator it = list.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                        if (tt3.o0(((f67) next).a.a, str)) {
                            break;
                        }
                    }
                    if (((f67) next) != null) {
                    }
                }
                f2a f2aVarG = bqVar.a().G();
                this.k0 = null;
                this.l0 = l87VarY;
                this.j0 = true;
                objV = sd0.V(this, new ub8(str, (byte) 18), f2aVarG.a, true, false);
                jm1 jm1Var = jm1.X;
                if (objV == jm1Var) {
                    return jm1Var;
                }
            }
            tg7Var = new k87(l87VarY);
            return !(tg7Var instanceof tg7) ? k87.b : tg7Var;
        }
        if (!z) {
            qi0.p("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        l87 l87Var = (l87) this.l0;
        x32.R(obj);
        l87VarY = l87Var;
        objV = obj;
        tg7Var = new k87(l87VarY);
        if (!(tg7Var instanceof tg7)) {
        }
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        switch (b) {
            case 0:
                return ((f81) o((ek1) obj2, (fw6) obj)).q(dj9Var);
            case 1:
                return ((f81) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 2:
                return ((f81) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 3:
                return ((f81) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 4:
                return ((f81) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 5:
                return ((f81) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 6:
                return ((f81) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 7:
                return ((f81) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 8:
                return ((f81) o((ek1) obj2, (fw6) obj)).q(dj9Var);
            case 9:
                return ((f81) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case DictionaryEntry.BASE_FORM /* 10 */:
                return ((f81) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case DictionaryEntry.READING /* 11 */:
                return ((f81) o((ek1) obj2, (String) obj)).q(dj9Var);
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                return ((f81) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 13:
                return ((f81) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 14:
                return ((f81) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 15:
                return ((f81) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 16:
                return ((f81) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 17:
                return ((f81) o((ek1) obj2, (im1) obj)).q(dj9Var);
            default:
                return ((f81) o((ek1) obj2, (im1) obj)).q(dj9Var);
        }
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        byte b = this.i0;
        Object obj2 = this.p0;
        Object obj3 = this.o0;
        switch (b) {
            case 0:
                f81 f81Var = new f81(this.m0, this.n0, obj3, obj2, ek1Var, (byte) 0);
                f81Var.k0 = obj;
                return f81Var;
            case 1:
                f81 f81Var2 = new f81((bq) obj2, ek1Var, (Context) obj3, (List) this.n0);
                f81Var2.k0 = obj;
                return f81Var2;
            case 2:
                f81 f81Var3 = new f81((zq5) this.m0, (pj8) obj3, (zq5) this.n0, (bq) this.l0, (zq5) obj2, ek1Var);
                f81Var3.k0 = obj;
                return f81Var3;
            case 3:
                return new f81((bq) this.l0, (String) this.k0, (String) this.m0, this.n0, (String) obj2, (pj8) obj3, ek1Var, (byte) 3);
            case 4:
                return new f81((bq) this.l0, (String) this.k0, (String) this.m0, this.n0, (String) obj2, (pj8) obj3, ek1Var, (byte) 4);
            case 5:
                return new f81((bq) this.l0, (String) this.k0, (String) this.m0, (fk6) this.n0, (pj8) obj3, (pj8) obj2, ek1Var);
            case 6:
                return new f81(this.l0, this.k0, obj3, obj2, (zq5) this.m0, (zq5) this.n0, ek1Var, (byte) 6);
            case 7:
                return new f81((h13) this.l0, (f13) this.k0, (Bitmap) this.n0, (a86) obj3, (a86) obj2, (zq5) this.m0, ek1Var);
            case 8:
                f81 f81Var4 = new f81((zq5) this.m0, (pj8) obj3, (pj8) obj2, (pj8) this.n0, ek1Var);
                f81Var4.k0 = obj;
                return f81Var4;
            case 9:
                return new f81((v05) this.k0, (rc8) this.m0, (Context) this.n0, (aj0) obj2, (pj8) obj3, ek1Var);
            case DictionaryEntry.BASE_FORM /* 10 */:
                f81 f81Var5 = new f81((fc5) this.l0, (Context) obj3, (List) obj2, (zq5) this.m0, (zq5) this.n0, ek1Var);
                f81Var5.k0 = obj;
                return f81Var5;
            case DictionaryEntry.READING /* 11 */:
                f81 f81Var6 = new f81(this.l0, this.m0, this.n0, obj3, obj2, ek1Var, (byte) 11);
                f81Var6.k0 = obj;
                return f81Var6;
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                f81 f81Var7 = new f81(this.l0, this.m0, this.n0, obj3, obj2, ek1Var, (byte) 12);
                f81Var7.k0 = obj;
                return f81Var7;
            case 13:
                return new f81(this.l0, this.k0, obj3, obj2, (zq5) this.m0, (zq5) this.n0, ek1Var, (byte) 13);
            case 14:
                f81 f81Var8 = new f81(this.m0, this.n0, obj3, obj2, ek1Var, (byte) 14);
                f81Var8.k0 = obj;
                return f81Var8;
            case 15:
                return new f81(this.m0, this.n0, obj3, obj2, ek1Var, (byte) 15);
            case 16:
                return new f81((qc6) obj3, (t4) obj2, ek1Var);
            case 17:
                f81 f81Var9 = new f81(this.l0, this.m0, this.n0, obj3, obj2, ek1Var, (byte) 17);
                f81Var9.k0 = obj;
                return f81Var9;
            default:
                f81 f81Var10 = new f81(this.l0, this.m0, this.n0, obj3, obj2, ek1Var, (byte) 18);
                f81Var10.k0 = obj;
                return f81Var10;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0317  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0324 A[Catch: all -> 0x0354, TryCatch #1 {all -> 0x0354, blocks: (B:112:0x02d4, B:121:0x0311, B:130:0x0327, B:126:0x031d, B:128:0x0321, B:129:0x0324, B:117:0x0307, B:119:0x030b, B:120:0x030e), top: B:504:0x02d4 }] */
    /* JADX WARN: Removed duplicated region for block: B:132:0x033c  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x033e  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0346  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x034f  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x035d  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0366  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x04a0  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x04ec  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x0513  */
    /* JADX WARN: Removed duplicated region for block: B:301:0x05da  */
    /* JADX WARN: Removed duplicated region for block: B:312:0x0616  */
    /* JADX WARN: Removed duplicated region for block: B:319:0x0655  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x026b  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0297  */
    /* JADX WARN: Type inference failed for: r8v0, types: [ek1] */
    /* JADX WARN: Type inference failed for: r8v72 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:94:0x028f -> B:96:0x0293). Please report as a decompilation issue!!! */
    @Override // defpackage.t90
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object q(Object obj) throws Exception {
        Object objX0;
        bq bqVar;
        Iterator it;
        Object tg7Var;
        Object objC0;
        Object objJ;
        Object objX02;
        Object objX03;
        v05 v05Var;
        Object objX04;
        Object tg7Var2;
        Object objF;
        Object tg7Var3;
        Object objX05;
        ad7 ad7Var;
        ad7 ad7Var2;
        nh4 nh4Var;
        nh4 nh4Var2;
        int iOrdinal;
        nh4 nh4Var3;
        nh4 nh4Var4;
        t14 t14Var;
        zh4 zh4Var;
        t14 t14Var2;
        zh4 zh4Var2;
        ej5 ej5Var;
        Iterator it2;
        Object objB;
        byte b = 6;
        strA = null;
        String strA = null;
        obj = null;
        Object obj2 = null;
        list = null;
        List list = null;
        switch (this.i0) {
            case 0:
                dj9 dj9Var = dj9.a;
                fw6 fw6Var = (fw6) this.k0;
                jm1 jm1Var = jm1.X;
                boolean z = this.j0;
                if (!z) {
                    x32.R(obj);
                    g76 g76Var = (g76) ((zq5) this.m0).getValue();
                    if (g76Var != null) {
                        List list2 = (List) g76Var.X;
                        Map map = (Map) g76Var.Y;
                        if (((Boolean) ((zq5) this.n0).getValue()).booleanValue()) {
                            px1 px1Var = w32.a;
                            h71 h71Var = new h71(list2, (pj8) this.o0, map, (pj8) this.p0, null, (byte) 1);
                            this.k0 = null;
                            this.l0 = fw6Var;
                            this.j0 = true;
                            objX0 = rr5.x0(px1Var, h71Var, this);
                            if (objX0 == jm1Var) {
                                return jm1Var;
                            }
                        }
                    }
                    return dj9Var;
                }
                if (!z) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fw6Var = (fw6) this.l0;
                x32.R(obj);
                objX0 = obj;
                fw6Var.setValue(objX0);
                return dj9Var;
            case 1:
                List<String> list3 = (List) this.n0;
                jm1 jm1Var2 = jm1.X;
                boolean z2 = this.j0;
                try {
                    if (!z2) {
                        x32.R(obj);
                        for (String str : list3) {
                            qb8 qb8Var = qb8.a;
                            Context context = (Context) this.o0;
                            context.getClass();
                            qb8Var.h(context, str);
                        }
                        bqVar = (bq) this.p0;
                        it = i81.C0(list3, 500).iterator();
                    } else {
                        if (!z2) {
                            qi0.p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        it = (Iterator) this.m0;
                        bqVar = (bq) this.l0;
                        x32.R(obj);
                    }
                    while (it.hasNext()) {
                        List list4 = (List) it.next();
                        l52 l52VarP = bqVar.a().p();
                        this.k0 = null;
                        this.l0 = bqVar;
                        this.m0 = it;
                        this.j0 = true;
                        if (l52VarP.e(list4, this) == jm1Var2) {
                            return jm1Var2;
                        }
                    }
                } catch (Throwable unused) {
                }
                return dj9.a;
            case 2:
                zq5 zq5Var = (zq5) this.n0;
                zq5 zq5Var2 = (zq5) this.m0;
                jm1 jm1Var3 = jm1.X;
                boolean z3 = this.j0;
                try {
                } catch (Throwable th) {
                    tg7Var = new tg7(th);
                }
                if (!z3) {
                    x32.R(obj);
                    String str2 = (String) zq5Var2.getValue();
                    if (((Boolean) ((pj8) this.o0).getValue()).booleanValue() && str2 != null && !((Boolean) zq5Var.getValue()).booleanValue()) {
                        zq5Var.setValue(Boolean.TRUE);
                        aj0 aj0Var = ((bq) this.l0).f;
                        this.k0 = null;
                        this.j0 = true;
                        objC0 = aj0Var.C0(str2, null, this);
                        if (objC0 == jm1Var3) {
                            return jm1Var3;
                        }
                    }
                    return dj9.a;
                }
                if (!z3) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj);
                objC0 = obj;
                tg7Var = (gb3) objC0;
                zq5 zq5Var3 = (zq5) this.p0;
                if (!(tg7Var instanceof tg7)) {
                    gb3 gb3Var = (gb3) tg7Var;
                    Collection collection = (List) zq5Var3.getValue();
                    if (collection == null) {
                        collection = ge2.X;
                    }
                    zq5Var3.setValue(i81.b1(collection, gb3Var.a));
                    zq5Var2.setValue(gb3Var.b);
                }
                if (ug7.a(tg7Var) != null) {
                    zq5Var2.setValue(null);
                }
                zq5Var.setValue(Boolean.FALSE);
                return dj9.a;
            case 3:
                jm1 jm1Var4 = jm1.X;
                boolean z4 = this.j0;
                if (!z4) {
                    x32.R(obj);
                    js5 js5Var = js5.B0;
                    bq bqVar2 = (bq) this.l0;
                    nd6 nd6VarG = js5.G("album", (String) this.k0, (String) this.m0, (String) this.n0, (String) this.p0);
                    boolean z5 = !((Boolean) ((pj8) this.o0).getValue()).booleanValue();
                    this.j0 = true;
                    if (js5Var.Q(bqVar2, nd6VarG, z5, this) == jm1Var4) {
                        return jm1Var4;
                    }
                } else {
                    if (!z4) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                }
                return dj9.a;
            case 4:
                jm1 jm1Var5 = jm1.X;
                boolean z6 = this.j0;
                if (!z6) {
                    x32.R(obj);
                    js5 js5Var2 = js5.B0;
                    bq bqVar3 = (bq) this.l0;
                    String str3 = (String) this.k0;
                    String str4 = (String) this.m0;
                    fv fvVar = ((nj6) this.n0).c;
                    nd6 nd6VarG2 = js5.G("playlist", str3, str4, fvVar != null ? fvVar.a : 0, (String) this.p0);
                    boolean z7 = !((Boolean) ((pj8) this.o0).getValue()).booleanValue();
                    this.j0 = true;
                    if (js5Var2.Q(bqVar3, nd6VarG2, z7, this) == jm1Var5) {
                        return jm1Var5;
                    }
                } else {
                    if (!z6) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                }
                return dj9.a;
            case 5:
                jm1 jm1Var6 = jm1.X;
                boolean z8 = this.j0;
                if (!z8) {
                    x32.R(obj);
                    js5 js5Var3 = js5.B0;
                    bq bqVar4 = (bq) this.l0;
                    String str5 = (String) this.k0;
                    String str6 = (String) this.m0;
                    fk6 fk6Var = (fk6) this.n0;
                    String str7 = fk6Var.b;
                    String str8 = fk6Var.d;
                    if (str8 == null) {
                        str8 = (String) i81.L0((List) ((pj8) this.o0).getValue());
                    }
                    nd6 nd6VarG3 = js5.G(str5, str6, str7, null, str8);
                    boolean z9 = !((Boolean) ((pj8) this.p0).getValue()).booleanValue();
                    this.j0 = true;
                    if (js5Var3.Q(bqVar4, nd6VarG3, z9, this) == jm1Var6) {
                        return jm1Var6;
                    }
                } else {
                    if (!z8) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                }
                return dj9.a;
            case 6:
                jm1 jm1Var7 = jm1.X;
                boolean z10 = this.j0;
                if (!z10) {
                    x32.R(obj);
                    gs4 gs4Var = gs4.a;
                    bq bqVar5 = (bq) this.l0;
                    String str9 = (String) this.k0;
                    this.j0 = true;
                    objJ = gs4Var.j(bqVar5, str9, this);
                    if (objJ == jm1Var7) {
                        return jm1Var7;
                    }
                } else {
                    if (!z10) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                    objJ = obj;
                }
                vr4 vr4Var = (vr4) objJ;
                dt1.r((zq5) this.m0, false);
                if (vr4Var instanceof tr4) {
                    ((zq5) this.n0).setValue(Boolean.FALSE);
                    um2.t("live.room", ((wp7) this.o0).e);
                } else {
                    k02.H((Context) this.p0, vr4Var);
                }
                return dj9.a;
            case 7:
                jm1 jm1Var8 = jm1.X;
                boolean z11 = this.j0;
                if (!z11) {
                    x32.R(obj);
                    px1 px1Var2 = w32.a;
                    h71 h71Var2 = new h71((Bitmap) this.n0, (a86) this.o0, (a86) this.p0, (zq5) this.m0, null, (byte) 3);
                    this.j0 = true;
                    objX02 = rr5.x0(px1Var2, h71Var2, this);
                    if (objX02 == jm1Var8) {
                        return jm1Var8;
                    }
                } else {
                    if (!z11) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                    objX02 = obj;
                }
                byte[] bArr = (byte[]) objX02;
                if (bArr != null) {
                    ((h13) this.l0).b(bArr);
                } else {
                    ((f13) this.k0).a();
                }
                return dj9.a;
            case 8:
                dj9 dj9Var2 = dj9.a;
                fw6 fw6Var2 = (fw6) this.k0;
                jm1 jm1Var9 = jm1.X;
                boolean z12 = this.j0;
                if (!z12) {
                    x32.R(obj);
                    List list5 = (List) ((zq5) this.m0).getValue();
                    if (list5 != null) {
                        px1 px1Var3 = w32.a;
                        h71 h71Var3 = new h71(list5, (pj8) this.o0, (pj8) this.p0, (pj8) this.n0, null, (byte) 4);
                        this.k0 = null;
                        this.l0 = fw6Var2;
                        this.j0 = true;
                        objX03 = rr5.x0(px1Var3, h71Var3, this);
                        if (objX03 == jm1Var9) {
                            return jm1Var9;
                        }
                    }
                    return dj9Var2;
                }
                if (!z12) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fw6Var2 = (fw6) this.l0;
                x32.R(obj);
                objX03 = obj;
                fw6Var2.setValue(objX03);
                return dj9Var2;
            case 9:
                rc8 rc8Var = (rc8) this.m0;
                jm1 jm1Var10 = jm1.X;
                boolean z13 = this.j0;
                if (!z13) {
                    x32.R(obj);
                    v05Var = (v05) this.k0;
                    if (rc8Var.g && !((Set) ((pj8) this.o0).getValue()).isEmpty()) {
                        aj0 aj0Var2 = (aj0) this.p0;
                        List list6 = rc8Var.b.a;
                        ArrayList arrayList = new ArrayList(j81.r0(list6, 10));
                        Iterator it3 = list6.iterator();
                        while (it3.hasNext()) {
                            arrayList.add(((k05) it3.next()).a);
                        }
                        this.l0 = v05Var;
                        this.j0 = true;
                        objX04 = rr5.x0(w32.a, new ht6(aj0Var2, arrayList, (ek1) str, b), this);
                        if (objX04 == jm1Var10) {
                            return jm1Var10;
                        }
                    }
                    v05Var.I.setValue(list);
                    return dj9.a;
                }
                if (!z13) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                v05 v05Var2 = (v05) this.l0;
                x32.R(obj);
                v05Var = v05Var2;
                objX04 = obj;
                List list7 = (List) objX04;
                if (list7 == null || !list7.isEmpty()) {
                    Iterator it4 = list7.iterator();
                    while (true) {
                        if (it4.hasNext()) {
                            if (((String) it4.next()) != null) {
                                obj2 = objX04;
                            }
                        }
                    }
                }
                list = (List) obj2;
                v05Var.I.setValue(list);
                return dj9.a;
            case DictionaryEntry.BASE_FORM /* 10 */:
                jm1 jm1Var11 = jm1.X;
                boolean z14 = this.j0;
                try {
                } catch (Throwable th2) {
                    tg7Var2 = new tg7(th2);
                }
                if (!z14) {
                    x32.R(obj);
                    el2 el2Var = vh6.a;
                    el2 el2Var2 = vh6.a;
                    if (el2Var2 != null) {
                        fc5 fc5Var = (fc5) this.l0;
                        fc5 fc5VarA = el2Var2.a();
                        if (!tt3.o0(fc5VarA != null ? fc5VarA.a : null, fc5Var.a)) {
                            el2Var2 = null;
                        }
                        long jK0 = el2Var2 != null ? el2Var2.K0() : 0L;
                        Context context2 = (Context) this.o0;
                        fc5 fc5Var2 = (fc5) this.l0;
                        List list8 = (List) this.p0;
                        long j = jK0;
                        ww6 ww6Var = d18.d;
                        bq bqVarD = y76.D(context2);
                        String str10 = fc5Var2.a;
                        str10.getClass();
                        this.k0 = null;
                        this.j0 = true;
                        objF = ww6Var.f(bqVarD, str10, list8, j, this);
                        if (objF == jm1Var11) {
                            return jm1Var11;
                        }
                    }
                    List list9 = (List) this.p0;
                    if (ug7.a(tg7Var2) != null) {
                        ArrayList arrayList2 = new ArrayList(j81.r0(list9, 10));
                        Iterator it5 = list9.iterator();
                        while (it5.hasNext()) {
                            arrayList2.add(new ur9((String) it5.next()));
                        }
                        ge2 ge2Var = ge2.X;
                        tg7Var2 = new d18(arrayList2, ge2Var, ge2Var);
                    }
                    d18 d18Var = (d18) tg7Var2;
                    ((zq5) this.m0).setValue(d18Var);
                    if (((pt9) ((zq5) this.n0).getValue()) == null) {
                        ((zq5) this.n0).setValue(d18Var.a() ? pt9.FOCUS : pt9.LYRICS);
                    }
                    return dj9.a;
                }
                if (!z14) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj);
                objF = obj;
                tg7Var2 = (d18) objF;
                List list92 = (List) this.p0;
                if (ug7.a(tg7Var2) != null) {
                }
                d18 d18Var2 = (d18) tg7Var2;
                ((zq5) this.m0).setValue(d18Var2);
                if (((pt9) ((zq5) this.n0).getValue()) == null) {
                }
                return dj9.a;
            case DictionaryEntry.READING /* 11 */:
                StringBuilder sb = (StringBuilder) this.m0;
                lu1 lu1Var = (lu1) this.l0;
                dj9 dj9Var3 = dj9.a;
                String str11 = (String) this.k0;
                jm1 jm1Var12 = jm1.X;
                boolean z15 = this.j0;
                if (!z15) {
                    x32.R(obj);
                    try {
                        tg7Var3 = ((p34) lu1Var.j0).d(str11);
                    } catch (Throwable th3) {
                        tg7Var3 = new tg7(th3);
                    }
                    boolean z16 = tg7Var3 instanceof tg7;
                    Object obj3 = tg7Var3;
                    if (z16) {
                        obj3 = null;
                    }
                    x34 x34Var = obj3 instanceof x34 ? (x34) obj3 : null;
                    if (x34Var != null) {
                        Object obj4 = x34Var.get("type");
                        c44 c44Var = obj4 instanceof c44 ? (c44) obj4 : null;
                        if (c44Var != null) {
                            cq3 cq3Var = i34.a;
                            String strA2 = c44Var instanceof u34 ? null : c44Var.a();
                            if (strA2 != null) {
                                int iHashCode = strA2.hashCode();
                                if (iHashCode != -1228685952) {
                                    if (iHashCode != 96784904) {
                                        if (iHashCode == 1521756864 && strA2.equals("content_block_delta")) {
                                            Object obj5 = x34Var.get("delta");
                                            x34 x34Var2 = obj5 instanceof x34 ? (x34) obj5 : null;
                                            if (x34Var2 != null) {
                                                Object obj6 = x34Var2.get("type");
                                                c44 c44Var2 = obj6 instanceof c44 ? (c44) obj6 : null;
                                                if (c44Var2 != null) {
                                                    cq3 cq3Var2 = i34.a;
                                                    String strA3 = c44Var2 instanceof u34 ? null : c44Var2.a();
                                                    if (tt3.o0(strA3, "text_delta")) {
                                                        Object obj7 = x34Var2.get("text");
                                                        c44 c44Var3 = obj7 instanceof c44 ? (c44) obj7 : null;
                                                        if (c44Var3 != null) {
                                                            cq3 cq3Var3 = i34.a;
                                                            String strA4 = c44Var3 instanceof u34 ? null : c44Var3.a();
                                                            if (strA4 == null) {
                                                                strA4 = "";
                                                            }
                                                            sb.append(strA4);
                                                            v13 v13Var = (v13) this.n0;
                                                            String string = sb.toString();
                                                            lu1Var.getClass();
                                                            ArrayList arrayListS = lu1.s(((List) this.o0).size(), lu1.u(string));
                                                            this.k0 = null;
                                                            this.j0 = true;
                                                            if (v13Var.l(arrayListS, this) == jm1Var12) {
                                                                return jm1Var12;
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    } else if (strA2.equals("error")) {
                                        ju1.q("stream error");
                                        return null;
                                    }
                                } else if (strA2.equals("message_delta")) {
                                    Object obj8 = x34Var.get("delta");
                                    x34 x34Var3 = obj8 instanceof x34 ? (x34) obj8 : null;
                                    h34 h34Var = x34Var3 != null ? (h34) x34Var3.get("stop_reason") : null;
                                    c44 c44Var4 = h34Var instanceof c44 ? (c44) h34Var : null;
                                    if (c44Var4 != null) {
                                        cq3 cq3Var4 = i34.a;
                                        if (!(c44Var4 instanceof u34)) {
                                            strA = c44Var4.a();
                                        }
                                    }
                                    if (tt3.o0(strA, "refusal")) {
                                        ((vc7) this.p0).X = true;
                                    }
                                }
                            }
                        }
                    }
                } else {
                    if (!z15) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                }
                return dj9Var3;
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                im1 im1Var = (im1) this.k0;
                jm1 jm1Var13 = jm1.X;
                boolean z17 = this.j0;
                if (z17) {
                    if (z17) {
                        x32.R(obj);
                        return obj;
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj);
                List list10 = (List) this.l0;
                bx7 bx7Var = (bx7) this.m0;
                lu1 lu1Var2 = (lu1) this.n0;
                ze9 ze9Var = (ze9) this.o0;
                yc7 yc7Var = (yc7) this.p0;
                ArrayList arrayList3 = new ArrayList(j81.r0(list10, 10));
                Iterator it6 = list10.iterator();
                while (it6.hasNext()) {
                    arrayList3.add(rr5.v(im1Var, null, new fw4(bx7Var, lu1Var2, (String) it6.next(), ze9Var, yc7Var, null), 3));
                }
                this.k0 = null;
                this.j0 = true;
                Object objY = oz.Y(arrayList3, this);
                return objY == jm1Var13 ? jm1Var13 : objY;
            case 13:
                jm1 jm1Var14 = jm1.X;
                boolean z18 = this.j0;
                if (!z18) {
                    x32.R(obj);
                    px1 px1Var4 = w32.a;
                    mw1 mw1Var = mw1.Z;
                    xn1 xn1Var = new xn1((bq) this.p0, (zq5) this.m0, (zq5) this.n0, null, (byte) 2);
                    this.j0 = true;
                    objX05 = rr5.x0(mw1Var, xn1Var, this);
                    if (objX05 == jm1Var14) {
                        return jm1Var14;
                    }
                } else {
                    if (!z18) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                    objX05 = obj;
                }
                sk6 sk6Var = (sk6) objX05;
                if (sk6Var.b) {
                    Handler handler = io5.a;
                    io5.a((Context) this.l0, R.string.playlists_sync_failed_local, new Object[0], true);
                }
                ((f13) this.k0).a();
                ((h13) this.o0).b(sk6Var.a);
                return dj9.a;
            case 14:
                return s(obj);
            case 15:
                dj9 dj9Var4 = dj9.a;
                ei4 ei4Var = (ei4) this.m0;
                jm1 jm1Var15 = jm1.X;
                boolean z19 = this.j0;
                if (!z19) {
                    x32.R(obj);
                    if (ei4Var.i != oh4.X) {
                        ad7 ad7Var3 = new ad7();
                        ad7 ad7Var4 = new ad7();
                        try {
                            oh4 oh4Var = (oh4) this.n0;
                            im1 im1Var2 = (im1) this.o0;
                            v13 v13Var2 = (v13) this.p0;
                            this.l0 = ad7Var3;
                            this.k0 = ad7Var4;
                            this.j0 = true;
                            dt0 dt0Var = new dt0(1, a52.N(this));
                            dt0Var.q();
                            nh4.Companion.getClass();
                            int iOrdinal2 = oh4Var.ordinal();
                            if (iOrdinal2 == 2) {
                                nh4Var = nh4.ON_CREATE;
                            } else if (iOrdinal2 == 3) {
                                nh4Var = nh4.ON_START;
                            } else if (iOrdinal2 != 4) {
                                nh4Var2 = null;
                                iOrdinal = oh4Var.ordinal();
                                if (iOrdinal != 2) {
                                    nh4Var3 = nh4.ON_DESTROY;
                                } else if (iOrdinal == 3) {
                                    nh4Var3 = nh4.ON_STOP;
                                } else if (iOrdinal != 4) {
                                    nh4Var4 = null;
                                    we7 we7Var = new we7(nh4Var2, ad7Var3, im1Var2, nh4Var4, dt0Var, new or5(), v13Var2);
                                    ad7Var4.X = we7Var;
                                    ei4Var.a(we7Var);
                                    if (dt0Var.o() == jm1Var15) {
                                        return jm1Var15;
                                    }
                                    ad7Var = ad7Var4;
                                    ad7Var2 = ad7Var3;
                                    t14Var2 = (t14) ad7Var2.X;
                                    if (t14Var2 != null) {
                                    }
                                    zh4Var2 = (zh4) ad7Var.X;
                                    if (zh4Var2 != null) {
                                    }
                                } else {
                                    nh4Var3 = nh4.ON_PAUSE;
                                }
                                nh4Var4 = nh4Var3;
                                we7 we7Var2 = new we7(nh4Var2, ad7Var3, im1Var2, nh4Var4, dt0Var, new or5(), v13Var2);
                                ad7Var4.X = we7Var2;
                                ei4Var.a(we7Var2);
                                if (dt0Var.o() == jm1Var15) {
                                }
                            } else {
                                nh4Var = nh4.ON_RESUME;
                            }
                            nh4Var2 = nh4Var;
                            iOrdinal = oh4Var.ordinal();
                            if (iOrdinal != 2) {
                            }
                            nh4Var4 = nh4Var3;
                            we7 we7Var22 = new we7(nh4Var2, ad7Var3, im1Var2, nh4Var4, dt0Var, new or5(), v13Var2);
                            ad7Var4.X = we7Var22;
                            ei4Var.a(we7Var22);
                            if (dt0Var.o() == jm1Var15) {
                            }
                        } catch (Throwable th4) {
                            th = th4;
                            ad7Var = ad7Var4;
                            ad7Var2 = ad7Var3;
                            t14Var = (t14) ad7Var2.X;
                            if (t14Var != null) {
                                t14Var.j(null);
                            }
                            zh4Var = (zh4) ad7Var.X;
                            if (zh4Var != null) {
                                ei4Var.f(zh4Var);
                            }
                            throw th;
                        }
                    }
                } else {
                    if (!z19) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ad7Var = (ad7) this.k0;
                    ad7Var2 = (ad7) this.l0;
                    try {
                        x32.R(obj);
                        t14Var2 = (t14) ad7Var2.X;
                        if (t14Var2 != null) {
                            t14Var2.j(null);
                        }
                        zh4Var2 = (zh4) ad7Var.X;
                        if (zh4Var2 != null) {
                            ei4Var.f(zh4Var2);
                        }
                    } catch (Throwable th5) {
                        th = th5;
                        t14Var = (t14) ad7Var2.X;
                        if (t14Var != null) {
                        }
                        zh4Var = (zh4) ad7Var.X;
                        if (zh4Var != null) {
                        }
                        throw th;
                    }
                }
                return dj9Var4;
            case 16:
                bq bqVar6 = ((qc6) this.o0).a;
                jm1 jm1Var16 = jm1.X;
                boolean z20 = this.j0;
                if (!z20) {
                    x32.R(obj);
                    ArrayList arrayList4 = new ArrayList();
                    sd0.I(bqVar6, "SELECT * FROM playlist WHERE id NOT LIKE 'auto:%' AND id NOT LIKE 'stats:%' ORDER BY id", new sh(arrayList4, (byte) 9));
                    ej5 ej5VarU = bqVar6.a().u();
                    Iterator it7 = arrayList4.iterator();
                    it7.getClass();
                    ej5Var = ej5VarU;
                    it2 = it7;
                    if (it2.hasNext()) {
                    }
                } else {
                    if (!z20) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    fk6 fk6Var2 = (fk6) this.n0;
                    t4 t4Var = (t4) this.m0;
                    it2 = (Iterator) this.k0;
                    ej5Var = (ej5) this.l0;
                    x32.R(obj);
                    Object objV = obj;
                    t4Var.l(fk6Var2, objV);
                    if (it2.hasNext()) {
                        Object next = it2.next();
                        next.getClass();
                        fk6Var2 = (fk6) next;
                        t4Var = (t4) this.p0;
                        String str12 = fk6Var2.a;
                        this.l0 = ej5Var;
                        this.k0 = it2;
                        this.m0 = t4Var;
                        this.n0 = fk6Var2;
                        this.j0 = true;
                        objV = sd0.V(this, new y05(str12, b), ej5Var.a, true, false);
                        if (objV == jm1Var16) {
                            return jm1Var16;
                        }
                        t4Var.l(fk6Var2, objV);
                        if (it2.hasNext()) {
                            return dj9.a;
                        }
                    }
                }
            case 17:
                vn6 vn6Var = (vn6) this.l0;
                jm1 jm1Var17 = jm1.X;
                boolean z21 = this.j0;
                if (!z21) {
                    x32.R(obj);
                    gy8 gy8Var = new gy8((im1) this.k0, new ev6(vn6Var), (h13) this.m0, (h13) this.n0, (x13) this.o0, (h13) this.p0, null);
                    this.j0 = true;
                    if (n72.k(vn6Var, gy8Var, this) == jm1Var17) {
                        return jm1Var17;
                    }
                } else {
                    if (!z21) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                }
                return dj9.a;
            default:
                im1 im1Var3 = (im1) this.k0;
                jm1 jm1Var18 = jm1.X;
                boolean z22 = this.j0;
                try {
                    if (!z22) {
                        x32.R(obj);
                        if (!((ky7) ((ny7) this.l0).d.getValue()).c()) {
                            qi0.p("Check failed.");
                            return null;
                        }
                        qm9 qm9Var = (qm9) this.m0;
                        List list11 = (List) this.n0;
                        this.k0 = im1Var3;
                        this.j0 = true;
                        objB = qm9Var.b(list11, 5000L, this);
                        if (objB == jm1Var18) {
                            return jm1Var18;
                        }
                    } else {
                        if (!z22) {
                            qi0.p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        x32.R(obj);
                        objB = obj;
                    }
                    List list12 = (List) objB;
                    if (!r55.X(im1Var3) || list12.isEmpty()) {
                        if (o32.P(4, "CXCP")) {
                            Log.i("CXCP", "Failed to get Surfaces: isActive=" + r55.X(im1Var3) + ", surfaces=" + list12);
                        }
                        return Boolean.FALSE;
                    }
                    if (list12.isEmpty() || list12.contains(null)) {
                        if (o32.P(5, "CXCP")) {
                            Log.w("CXCP", "Surface setup failed: Some Surfaces are invalid");
                        }
                        ((ny7) this.l0).b((oz1) ((List) this.n0).get(list12.indexOf(null)));
                        return Boolean.FALSE;
                    }
                    qm9 qm9Var2 = (qm9) this.m0;
                    Object obj9 = qm9Var2.e;
                    List list13 = (List) this.n0;
                    synchronized (obj9) {
                        try {
                            int iG0 = r65.g0(j81.r0(list13, 10));
                            if (iG0 < 16) {
                                iG0 = 16;
                            }
                            LinkedHashMap linkedHashMap = new LinkedHashMap(iG0);
                            for (Object obj10 : list13) {
                                Object obj11 = list12.get(list13.indexOf((oz1) obj10));
                                if (obj11 == null) {
                                    throw new IllegalStateException("Required value was null.");
                                }
                                linkedHashMap.put((Surface) obj11, obj10);
                            }
                            qm9Var2.h = linkedHashMap;
                            qm9Var2.d();
                        } catch (Throwable th6) {
                            throw th6;
                        }
                    }
                    Map map2 = (Map) this.o0;
                    List list14 = (List) this.n0;
                    qo0 qo0Var = (qo0) this.p0;
                    qm9 qm9Var3 = (qm9) this.m0;
                    for (Map.Entry entry : map2.entrySet()) {
                        int i = ((tn8) entry.getValue()).a;
                        Surface surface = (Surface) list12.get(list14.indexOf(entry.getKey()));
                        if (o32.P(3, "CXCP")) {
                            Log.d("CXCP", "Configured " + surface + " for " + tn8.a(i));
                        }
                        qo0Var.l(i, surface);
                        qm9Var3.c.l(i, (oz1) entry.getKey(), qo0Var);
                    }
                    if (o32.P(4, "CXCP")) {
                        Log.i("CXCP", "Surface setup complete");
                    }
                    return Boolean.TRUE;
                } catch (nz1 e) {
                    if (o32.P(5, "CXCP")) {
                        Log.w("CXCP", "Failed to get Surfaces: Surfaces closed", e);
                    }
                    ((ny7) this.l0).b(e.X);
                    return Boolean.FALSE;
                } catch (pa9 unused2) {
                    if (o32.P(5, "CXCP")) {
                        Log.w("CXCP", "Failed to get Surfaces within 5000 ms");
                    }
                    return Boolean.FALSE;
                }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f81(bq bqVar, ek1 ek1Var, Context context, List list) {
        super(2, ek1Var);
        this.i0 = (byte) 1;
        this.n0 = list;
        this.o0 = context;
        this.p0 = bqVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ f81(bq bqVar, String str, String str2, Object obj, String str3, pj8 pj8Var, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.i0 = b;
        this.l0 = bqVar;
        this.k0 = str;
        this.m0 = str2;
        this.n0 = obj;
        this.p0 = str3;
        this.o0 = pj8Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f81(h13 h13Var, f13 f13Var, Bitmap bitmap, a86 a86Var, a86 a86Var2, zq5 zq5Var, ek1 ek1Var) {
        super(2, ek1Var);
        this.i0 = (byte) 7;
        this.l0 = h13Var;
        this.k0 = f13Var;
        this.n0 = bitmap;
        this.o0 = a86Var;
        this.p0 = a86Var2;
        this.m0 = zq5Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f81(v05 v05Var, rc8 rc8Var, Context context, aj0 aj0Var, pj8 pj8Var, ek1 ek1Var) {
        super(2, ek1Var);
        this.i0 = (byte) 9;
        this.k0 = v05Var;
        this.m0 = rc8Var;
        this.n0 = context;
        this.p0 = aj0Var;
        this.o0 = pj8Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f81(fc5 fc5Var, Context context, List list, zq5 zq5Var, zq5 zq5Var2, ek1 ek1Var) {
        super(2, ek1Var);
        this.i0 = (byte) 10;
        this.l0 = fc5Var;
        this.o0 = context;
        this.p0 = list;
        this.m0 = zq5Var;
        this.n0 = zq5Var2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f81(zq5 zq5Var, pj8 pj8Var, zq5 zq5Var2, bq bqVar, zq5 zq5Var3, ek1 ek1Var) {
        super(2, ek1Var);
        this.i0 = (byte) 2;
        this.m0 = zq5Var;
        this.o0 = pj8Var;
        this.n0 = zq5Var2;
        this.l0 = bqVar;
        this.p0 = zq5Var3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f81(zq5 zq5Var, pj8 pj8Var, pj8 pj8Var2, pj8 pj8Var3, ek1 ek1Var) {
        super(2, ek1Var);
        this.i0 = (byte) 8;
        this.m0 = zq5Var;
        this.o0 = pj8Var;
        this.p0 = pj8Var2;
        this.n0 = pj8Var3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f81(qc6 qc6Var, t4 t4Var, ek1 ek1Var) {
        super(2, ek1Var);
        this.i0 = (byte) 16;
        this.o0 = qc6Var;
        this.p0 = t4Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ f81(Object obj, Object obj2, Object obj3, Object obj4, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.i0 = b;
        this.m0 = obj;
        this.n0 = obj2;
        this.o0 = obj3;
        this.p0 = obj4;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ f81(Object obj, Object obj2, Object obj3, Object obj4, zq5 zq5Var, zq5 zq5Var2, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.i0 = b;
        this.l0 = obj;
        this.k0 = obj2;
        this.o0 = obj3;
        this.p0 = obj4;
        this.m0 = zq5Var;
        this.n0 = zq5Var2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ f81(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.i0 = b;
        this.l0 = obj;
        this.m0 = obj2;
        this.n0 = obj3;
        this.o0 = obj4;
        this.p0 = obj5;
    }
}
