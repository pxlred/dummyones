package defpackage;

import ai.onnxruntime.R;
import android.content.Context;
import android.net.Uri;
import android.os.Handler;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class h81 extends vt8 implements v13 {
    public final /* synthetic */ zq5 A0;
    public final /* synthetic */ zq5 B0;
    public yc7 i0;
    public Context j0;
    public List k0;
    public zq5 l0;
    public zq5 m0;
    public v2a n0;
    public Iterator o0;
    public Uri p0;
    public String q0;
    public int r0;
    public int s0;
    public byte t0;
    public /* synthetic */ Object u0;
    public final /* synthetic */ List v0;
    public final /* synthetic */ Context w0;
    public final /* synthetic */ zq5 x0;
    public final /* synthetic */ zq5 y0;
    public final /* synthetic */ v2a z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h81(List list, Context context, zq5 zq5Var, zq5 zq5Var2, v2a v2aVar, zq5 zq5Var3, zq5 zq5Var4, ek1 ek1Var) {
        super(2, ek1Var);
        this.v0 = list;
        this.w0 = context;
        this.x0 = zq5Var;
        this.y0 = zq5Var2;
        this.z0 = v2aVar;
        this.A0 = zq5Var3;
        this.B0 = zq5Var4;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        return ((h81) o((ek1) obj2, (im1) obj)).q(dj9.a);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        h81 h81Var = new h81(this.v0, this.w0, this.x0, this.y0, this.z0, this.A0, this.B0, ek1Var);
        h81Var.u0 = obj;
        return h81Var;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(20:37|(1:104)|38|39|106|40|41|98|42|43|108|44|45|102|46|47|96|48|49|(1:115)(5:52|53|70|(0)(0)|76)) */
    /* JADX WARN: Can't wrap try/catch for region: R(20:37|104|38|39|106|40|41|98|42|43|108|44|45|102|46|47|96|48|49|(1:115)(5:52|53|70|(0)(0)|76)) */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0212, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x0213, code lost:
    
        r6 = r27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0215, code lost:
    
        r15 = r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0216, code lost:
    
        r10 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0218, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x0219, code lost:
    
        r6 = r27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x021d, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x021e, code lost:
    
        r6 = r27;
        r10 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0223, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0224, code lost:
    
        r6 = r27;
        r10 = r7;
        r9 = r25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x022b, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x022c, code lost:
    
        r7 = r7;
        r6 = r4;
        r8 = r10;
        r4 = r12;
        r3 = r24;
        r9 = r25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x0245, code lost:
    
        r7 = new defpackage.tg7(r0);
     */
    /* JADX WARN: Removed duplicated region for block: B:114:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x024e  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0257  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0289  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:52:0x020d -> B:53:0x020f). Please report as a decompilation issue!!! */
    @Override // defpackage.t90
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object q(Object obj) {
        dj9 dj9Var;
        yc7 yc7Var;
        List list;
        Iterator it;
        Context context;
        v2a v2aVar;
        zq5 zq5Var;
        zq5 zq5Var2;
        int i;
        zq5 zq5Var3;
        Context context2;
        v2a v2aVar2;
        zq5 zq5Var4;
        int i2;
        zq5 zq5Var5;
        Uri uri;
        Context context3;
        Iterator it2;
        List list2;
        zq5 zq5Var6;
        yc7 yc7Var2;
        jm1 jm1Var;
        Object objX0;
        int i3;
        String lowerCase;
        jm1 jm1Var2;
        zq5 zq5Var7;
        v2a v2aVar3;
        int i4;
        List list3;
        Object tg7Var;
        Context context4;
        v2a v2aVar4;
        zq5 zq5Var8;
        jm1 jm1Var3;
        im1 im1Var = (im1) this.u0;
        byte b = this.t0;
        Context context5 = this.w0;
        zq5 zq5Var9 = this.A0;
        dj9 dj9Var2 = dj9.a;
        v2a v2aVar5 = this.z0;
        zq5 zq5Var10 = this.x0;
        jm1 jm1Var4 = jm1.X;
        if (b == 0) {
            dj9Var = dj9Var2;
            x32.R(obj);
            yc7Var = new yc7();
            list = this.v0;
            it = list.iterator();
            context = context5;
            v2aVar = v2aVar5;
            zq5Var = zq5Var10;
            zq5Var2 = this.y0;
            i = 0;
            if (it.hasNext()) {
            }
        } else if (b == 1) {
            dj9Var = dj9Var2;
            int i5 = this.s0;
            int i6 = this.r0;
            Uri uri2 = this.p0;
            it2 = this.o0;
            v2aVar = this.n0;
            zq5 zq5Var11 = this.m0;
            zq5 zq5Var12 = this.l0;
            List list4 = this.k0;
            Context context6 = this.j0;
            yc7 yc7Var3 = this.i0;
            x32.R(obj);
            context2 = context5;
            zq5Var3 = zq5Var9;
            v2aVar2 = v2aVar5;
            zq5Var6 = zq5Var12;
            jm1Var = jm1Var4;
            objX0 = obj;
            uri = uri2;
            list2 = list4;
            zq5Var5 = zq5Var11;
            context3 = context6;
            i2 = i6;
            yc7Var2 = yc7Var3;
            i3 = i5;
            zq5Var4 = zq5Var10;
            v2a v2aVar6 = v2aVar;
            g76 g76Var = (g76) objX0;
            String str = (String) g76Var.X;
            long jLongValue = ((Number) g76Var.Y).longValue();
            lowerCase = rp8.v0('.', str, "").toLowerCase(Locale.ROOT);
            lowerCase.getClass();
            List list5 = list2;
            Iterator it3 = it2;
            Uri uri3 = uri;
            if (!rt.i1(new String[]{"mp3", "m4a", "wma", "flac", "ogg"}).contains(lowerCase)) {
            }
            i = i2;
            context = context3;
            zq5Var2 = zq5Var5;
            zq5Var = zq5Var7;
            jm1Var4 = jm1Var2;
            zq5Var10 = zq5Var4;
            v2aVar5 = v2aVar2;
            context5 = context2;
            zq5Var9 = zq5Var3;
            if (it.hasNext()) {
            }
        } else {
            if (b != 2) {
                if (b != 3) {
                    if (b != 4) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    try {
                        x32.R(obj);
                    } catch (Throwable unused) {
                    }
                    dj9Var = dj9Var2;
                    zq5Var8 = zq5Var10;
                    zq5Var9.setValue(Boolean.FALSE);
                    zq5Var8.setValue(null);
                    this.B0.setValue(null);
                    return dj9Var;
                }
                yc7Var = this.i0;
                x32.R(obj);
                context4 = context5;
                dj9Var = dj9Var2;
                v2aVar4 = v2aVar5;
                zq5Var8 = zq5Var10;
                jm1Var3 = jm1Var4;
                Handler handler = io5.a;
                Context context7 = context4;
                String string = context7.getString(R.string.playlists_upload_done, new Integer(yc7Var.X));
                string.getClass();
                io5.b(context7, string, false);
                try {
                    this.u0 = null;
                    this.i0 = null;
                    this.t0 = (byte) 4;
                    if (v2aVar4.i("uploads", true, this) == jm1Var3) {
                        return jm1Var3;
                    }
                } catch (Throwable unused2) {
                }
                zq5Var9.setValue(Boolean.FALSE);
                zq5Var8.setValue(null);
                this.B0.setValue(null);
                return dj9Var;
            }
            i2 = this.r0;
            String str2 = this.q0;
            Iterator it4 = this.o0;
            v2aVar = this.n0;
            zq5 zq5Var13 = this.m0;
            zq5 zq5Var14 = this.l0;
            List list6 = this.k0;
            dj9Var = dj9Var2;
            Context context8 = this.j0;
            yc7Var2 = this.i0;
            try {
                x32.R(obj);
                context2 = context5;
                zq5Var3 = zq5Var9;
                v2aVar2 = v2aVar5;
                zq5Var7 = zq5Var14;
                list3 = list6;
                jm1Var2 = jm1Var4;
                zq5Var5 = zq5Var13;
                context3 = context8;
                zq5Var4 = zq5Var10;
            } catch (Throwable th) {
                context2 = context5;
                zq5Var3 = zq5Var9;
                v2aVar2 = v2aVar5;
                zq5Var7 = zq5Var14;
                list3 = list6;
                jm1Var2 = jm1Var4;
                zq5Var5 = zq5Var13;
                context3 = context8;
                zq5Var4 = zq5Var10;
                tg7Var = new tg7(th);
            }
            tg7Var = dj9Var;
            if (!(tg7Var instanceof tg7)) {
                yc7Var2.X++;
            } else if (!(ug7.a(tg7Var) instanceof CancellationException)) {
                Handler handler2 = io5.a;
                String string2 = context3.getString(R.string.playlists_upload_failed, str2);
                string2.getClass();
                io5.b(context3, string2, false);
            }
            yc7Var = yc7Var2;
            it = it4;
            list = list3;
            i = i2;
            context = context3;
            zq5Var2 = zq5Var5;
            zq5Var = zq5Var7;
            jm1Var4 = jm1Var2;
            zq5Var10 = zq5Var4;
            v2aVar5 = v2aVar2;
            context5 = context2;
            zq5Var9 = zq5Var3;
            if (it.hasNext()) {
                Object next = it.next();
                int i7 = i + 1;
                if (i < 0) {
                    r55.l0();
                    throw null;
                }
                zq5Var4 = zq5Var10;
                Uri uri4 = (Uri) next;
                px1 px1Var = w32.a;
                v2aVar2 = v2aVar5;
                mw1 mw1Var = mw1.Z;
                context2 = context5;
                zq5Var3 = zq5Var9;
                c70 c70Var = new c70(context, uri4, null, (byte) 1);
                this.u0 = im1Var;
                this.i0 = yc7Var;
                this.j0 = context;
                this.k0 = list;
                this.l0 = zq5Var;
                this.m0 = zq5Var2;
                this.n0 = v2aVar;
                this.o0 = it;
                this.p0 = uri4;
                this.q0 = null;
                this.r0 = i7;
                this.s0 = i;
                this.t0 = (byte) 1;
                objX0 = rr5.x0(mw1Var, c70Var, this);
                jm1Var = jm1Var4;
                if (objX0 == jm1Var) {
                    return jm1Var;
                }
                List list7 = list;
                yc7Var2 = yc7Var;
                i3 = i;
                it2 = it;
                list2 = list7;
                zq5Var5 = zq5Var2;
                context3 = context;
                i2 = i7;
                zq5Var6 = zq5Var;
                uri = uri4;
                v2a v2aVar62 = v2aVar;
                g76 g76Var2 = (g76) objX0;
                String str3 = (String) g76Var2.X;
                long jLongValue2 = ((Number) g76Var2.Y).longValue();
                lowerCase = rp8.v0('.', str3, "").toLowerCase(Locale.ROOT);
                lowerCase.getClass();
                List list52 = list2;
                Iterator it32 = it2;
                Uri uri32 = uri;
                if (!rt.i1(new String[]{"mp3", "m4a", "wma", "flac", "ogg"}).contains(lowerCase)) {
                    Handler handler3 = io5.a;
                    String string3 = context3.getString(R.string.playlists_upload_unsupported, str3);
                    string3.getClass();
                    io5.b(context3, string3, false);
                    zq5 zq5Var15 = zq5Var6;
                    jm1Var2 = jm1Var;
                    zq5Var7 = zq5Var15;
                    v2aVar = v2aVar62;
                    yc7Var = yc7Var2;
                    list = list52;
                    it = it32;
                } else if (jLongValue2 >= 314572800) {
                    Handler handler4 = io5.a;
                    String string4 = context3.getString(R.string.playlists_upload_too_large, str3);
                    string4.getClass();
                    io5.b(context3, string4, false);
                    zq5 zq5Var16 = zq5Var6;
                    jm1Var2 = jm1Var;
                    zq5Var7 = zq5Var16;
                    v2aVar = v2aVar62;
                    yc7Var = yc7Var2;
                    list = list52;
                    it = it32;
                } else {
                    zq5Var6.setValue(new hg9(new Integer(i3 + 1), new Integer(list52.size()), str3));
                    zq5Var5.setValue(Float.valueOf(0.0f));
                    try {
                    } catch (Throwable th2) {
                        th = th2;
                        zq5 zq5Var17 = zq5Var6;
                        jm1Var2 = jm1Var;
                        zq5Var7 = zq5Var17;
                        v2aVar3 = v2aVar62;
                        str2 = str3;
                        i4 = i2;
                        list3 = list52;
                        it4 = it32;
                    }
                    px1 px1Var2 = w32.a;
                    mw1 mw1Var2 = mw1.Z;
                    zq5 zq5Var18 = zq5Var6;
                    int i8 = i2;
                    jm1 jm1Var5 = jm1Var;
                    str2 = str3;
                    zq5Var7 = zq5Var18;
                    v2aVar3 = v2aVar62;
                    list3 = list52;
                    g81 g81Var = new g81(v2aVar3, str2, jLongValue2, context3, uri32, zq5Var5, null, (byte) 0);
                    this.u0 = im1Var;
                    this.i0 = yc7Var2;
                    this.j0 = context3;
                    this.k0 = list3;
                    this.l0 = zq5Var7;
                    this.m0 = zq5Var5;
                    this.n0 = v2aVar3;
                    it4 = it32;
                    this.o0 = it4;
                    this.p0 = null;
                    this.q0 = str2;
                    i4 = i8;
                    this.r0 = i4;
                    this.s0 = i3;
                    this.t0 = (byte) 2;
                    Object objX02 = rr5.x0(mw1Var2, g81Var, this);
                    jm1Var2 = jm1Var5;
                    if (objX02 == jm1Var2) {
                        return jm1Var2;
                    }
                    i2 = i4;
                    v2aVar = v2aVar3;
                    tg7Var = dj9Var;
                    if (!(tg7Var instanceof tg7)) {
                    }
                    yc7Var = yc7Var2;
                    it = it4;
                    list = list3;
                }
                i = i2;
                context = context3;
                zq5Var2 = zq5Var5;
                zq5Var = zq5Var7;
                jm1Var4 = jm1Var2;
                zq5Var10 = zq5Var4;
                v2aVar5 = v2aVar2;
                context5 = context2;
                zq5Var9 = zq5Var3;
                if (it.hasNext()) {
                    context4 = context5;
                    zq5 zq5Var19 = zq5Var9;
                    v2aVar4 = v2aVar5;
                    zq5Var8 = zq5Var10;
                    jm1Var3 = jm1Var4;
                    if (yc7Var.X <= 0) {
                        zq5Var9 = zq5Var19;
                        zq5Var9.setValue(Boolean.FALSE);
                        zq5Var8.setValue(null);
                        this.B0.setValue(null);
                        return dj9Var;
                    }
                    zq5Var9 = zq5Var19;
                    zq5Var9.setValue(Boolean.TRUE);
                    this.u0 = im1Var;
                    this.i0 = yc7Var;
                    this.j0 = null;
                    this.k0 = null;
                    this.l0 = null;
                    this.m0 = null;
                    this.n0 = null;
                    this.o0 = null;
                    this.p0 = null;
                    this.q0 = null;
                    this.t0 = (byte) 3;
                    if (s38.z0(1000L, this) == jm1Var3) {
                        return jm1Var3;
                    }
                    Handler handler5 = io5.a;
                    Context context72 = context4;
                    String string5 = context72.getString(R.string.playlists_upload_done, new Integer(yc7Var.X));
                    string5.getClass();
                    io5.b(context72, string5, false);
                    this.u0 = null;
                    this.i0 = null;
                    this.t0 = (byte) 4;
                    if (v2aVar4.i("uploads", true, this) == jm1Var3) {
                    }
                    zq5Var9.setValue(Boolean.FALSE);
                    zq5Var8.setValue(null);
                    this.B0.setValue(null);
                    return dj9Var;
                }
            }
        }
    }
}
