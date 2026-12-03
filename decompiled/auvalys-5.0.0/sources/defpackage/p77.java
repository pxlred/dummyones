package defpackage;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.view.View;
import android.widget.ImageView;
import java.io.File;
import java.lang.ref.WeakReference;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class p77 {
    public static final /* synthetic */ int f = 0;
    public final m77 a;
    public final ck1 b;
    public final xd5 c;
    public final zd1 d;
    public volatile /* synthetic */ int e;

    static {
        AtomicIntegerFieldUpdater.newUpdater(p77.class, "e");
    }

    public p77(m77 m77Var) {
        final byte b;
        this.a = m77Var;
        final byte b2 = 1;
        this.b = r55.h(bi1.I(ur8.a(), new fw2(t.W0, b2)));
        fl flVar = new fl();
        flVar.Y = new WeakReference(this);
        flVar.Z = new dl(flVar, this);
        flVar.h0 = new el(flVar);
        xd5 xd5Var = new xd5(this);
        this.c = xd5Var;
        zd1 zd1Var = m77Var.f;
        r81 r81Var = new r81();
        r81Var.Z = i81.u1(zd1Var.a);
        r81Var.X = i81.u1(zd1Var.b);
        r81Var.Y = i81.u1(zd1Var.c);
        List list = (List) zd1Var.f.getValue();
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new x6((g76) it.next(), (byte) 26));
        }
        r81Var.h0 = arrayList;
        List list2 = (List) zd1Var.g.getValue();
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = list2.iterator();
        while (true) {
            b = 0;
            if (!it2.hasNext()) {
                break;
            }
            final ot1 ot1Var = (ot1) it2.next();
            arrayList2.add(new f13() { // from class: yd1
                @Override // defpackage.f13
                public final Object a() {
                    byte b3 = b;
                    ot1 ot1Var2 = ot1Var;
                    switch (b3) {
                    }
                    return r55.Y(ot1Var2);
                }
            });
        }
        r81Var.i0 = arrayList2;
        ArrayList arrayList3 = (ArrayList) r81Var.Z;
        ArrayList arrayList4 = (ArrayList) r81Var.h0;
        ArrayList arrayList5 = (ArrayList) r81Var.Y;
        ArrayList arrayList6 = (ArrayList) r81Var.i0;
        wk3 wk3Var = m77Var.b;
        Object obj = wk3Var.n.a.get(oz.t);
        byte b3 = 29;
        if (((Boolean) (obj == null ? Boolean.TRUE : obj)).booleanValue()) {
            arrayList4.add(new yi6((byte) 28));
            arrayList6.add(new yi6(b3));
        }
        r81Var.d(new cm(b), dd7.a(Uri.class));
        r81Var.d(new cm((byte) 3), dd7.a(Integer.class));
        arrayList5.add(new g76(new qk((byte) 0), dd7.a(el9.class)));
        r81Var.e(new cx(b), dd7.a(el9.class));
        byte b4 = 4;
        r81Var.e(new cx(b4), dd7.a(el9.class));
        r81Var.e(new cx((byte) 9), dd7.a(el9.class));
        r81Var.e(new cx((byte) 6), dd7.a(Drawable.class));
        o4 o4Var = ek3.a;
        Object obj2 = wk3Var.n.a.get(ek3.a);
        int iIntValue = ((Number) (obj2 == null ? 4 : obj2)).intValue();
        int i = cx7.a;
        bx7 bx7Var = new bx7(iIntValue);
        int i2 = Build.VERSION.SDK_INT;
        Object obj3 = xj2.a;
        if (i2 >= 29) {
            Object obj4 = wk3Var.n.a.get(ek3.c);
            if (((Boolean) (obj4 == null ? Boolean.TRUE : obj4)).booleanValue()) {
                Object obj5 = wk3Var.n.a.get(ek3.b);
                if (((xj2) (obj5 == null ? obj3 : obj5)).equals(obj3)) {
                    final dk8 dk8Var = new dk8(bx7Var);
                    arrayList6.add(new f13() { // from class: yd1
                        @Override // defpackage.f13
                        public final Object a() {
                            byte b32 = b2;
                            ot1 ot1Var2 = dk8Var;
                            switch (b32) {
                            }
                            return r55.Y(ot1Var2);
                        }
                    });
                }
            }
        }
        Object obj6 = wk3Var.n.a.get(ek3.b);
        final dc0 dc0Var = new dc0(bx7Var, (xj2) (obj6 != null ? obj6 : obj3));
        arrayList6.add(new f13() { // from class: yd1
            @Override // defpackage.f13
            public final Object a() {
                byte b32 = b2;
                ot1 ot1Var2 = dc0Var;
                switch (b32) {
                }
                return r55.Y(ot1Var2);
            }
        });
        r81Var.d(new cm(b2), dd7.a(File.class));
        r81Var.e(new cx((byte) 8), dd7.a(el9.class));
        r81Var.e(new cx((byte) 3), dd7.a(ByteBuffer.class));
        r81Var.d(new cm(b4), dd7.a(String.class));
        byte b5 = 2;
        r81Var.d(new cm(b5), dd7.a(v86.class));
        arrayList5.add(new g76(new qk((byte) 1), dd7.a(el9.class)));
        arrayList5.add(new g76(new qk((byte) 2), dd7.a(el9.class)));
        r81Var.e(new cx((byte) 7), dd7.a(el9.class));
        r81Var.e(new cx(b5), dd7.a(byte[].class));
        r81Var.e(new cx((byte) 5), dd7.a(el9.class));
        r81Var.e(new cx(b2), dd7.a(Bitmap.class));
        arrayList3.add(new ye2(this, flVar, xd5Var));
        this.d = new zd1(s55.Q(arrayList3), s55.Q((ArrayList) r81Var.X), s55.Q(arrayList5), s55.Q(arrayList4), s55.Q(arrayList6));
    }

    /* JADX WARN: Code restructure failed: missing block: B:114:0x01a5, code lost:
    
        if (r1.a(r9) == r14) goto L133;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:121:0x01b5 A[Catch: all -> 0x003f, TryCatch #5 {all -> 0x003f, blocks: (B:15:0x003a, B:135:0x0217, B:137:0x021d, B:138:0x0226, B:140:0x022a, B:143:0x0236, B:144:0x023b, B:28:0x006a, B:119:0x01ae, B:121:0x01b5, B:123:0x01bf, B:124:0x01c9, B:125:0x01cc), top: B:170:0x002c }] */
    /* JADX WARN: Removed duplicated region for block: B:128:0x01e5  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0213  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x021d A[Catch: all -> 0x003f, TryCatch #5 {all -> 0x003f, blocks: (B:15:0x003a, B:135:0x0217, B:137:0x021d, B:138:0x0226, B:140:0x022a, B:143:0x0236, B:144:0x023b, B:28:0x006a, B:119:0x01ae, B:121:0x01b5, B:123:0x01bf, B:124:0x01c9, B:125:0x01cc), top: B:170:0x002c }] */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0226 A[Catch: all -> 0x003f, TryCatch #5 {all -> 0x003f, blocks: (B:15:0x003a, B:135:0x0217, B:137:0x021d, B:138:0x0226, B:140:0x022a, B:143:0x0236, B:144:0x023b, B:28:0x006a, B:119:0x01ae, B:121:0x01b5, B:123:0x01bf, B:124:0x01c9, B:125:0x01cc), top: B:170:0x002c }] */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0250 A[Catch: all -> 0x025d, TRY_LEAVE, TryCatch #4 {all -> 0x025d, blocks: (B:151:0x024c, B:153:0x0250, B:158:0x025f, B:159:0x0265), top: B:169:0x024c }] */
    /* JADX WARN: Removed duplicated region for block: B:158:0x025f A[Catch: all -> 0x025d, TRY_ENTER, TryCatch #4 {all -> 0x025d, blocks: (B:151:0x024c, B:153:0x0250, B:158:0x025f, B:159:0x0265), top: B:169:0x024c }] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001c  */
    /* JADX WARN: Type inference failed for: r17v0, types: [java.lang.Object, p77] */
    /* JADX WARN: Type inference failed for: r3v15, types: [u02] */
    /* JADX WARN: Type inference failed for: r3v19 */
    /* JADX WARN: Type inference failed for: r3v25 */
    /* JADX WARN: Type inference failed for: r3v3, types: [int] */
    /* JADX WARN: Type inference failed for: r3v4, types: [java.lang.Object, u02] */
    /* JADX WARN: Type inference failed for: r4v23, types: [int] */
    /* JADX WARN: Type inference failed for: r4v24, types: [int] */
    /* JADX WARN: Type inference failed for: r5v0, types: [yk3] */
    /* JADX WARN: Type inference failed for: r5v1, types: [lf7] */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v28 */
    /* JADX WARN: Type inference failed for: r5v33 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(yk3 yk3Var, int i, fk1 fk1Var) {
        o77 o77Var;
        yk3 yk3VarA;
        lf7 fi4Var;
        n68 w77Var;
        lf7 lf7Var;
        zo7 zo7Var;
        ImageView.ScaleType scaleType;
        yk3 yk3Var2;
        u02 u02Var;
        py8 py8Var;
        yk3 yk3Var3;
        u02 u02Var2;
        lf7 lf7Var2;
        ti3 ti3Var;
        yk3 yk3Var4;
        yk3 yk3Var5;
        Object objX0;
        u02 u02Var3;
        lf7 lf7Var3;
        yk3 yk3Var6;
        cl3 cl3Var;
        ?? r5 = yk3Var;
        int i2 = i;
        if (fk1Var instanceof o77) {
            o77Var = (o77) fk1Var;
            ?? r4 = o77Var.o0;
            if ((r4 & Integer.MIN_VALUE) != 0) {
                ?? r42 = r4 - Integer.MIN_VALUE;
                o77Var.o0 = r42;
                yk3VarA = r42;
            } else {
                o77Var = new o77(this, fk1Var);
                yk3VarA = r4;
            }
        }
        o77 o77Var2 = o77Var;
        Object objE = o77Var2.m0;
        ?? r3 = o77Var2.o0;
        jm1 jm1Var = jm1.X;
        try {
            if (r3 == 0) {
                x32.R(objE);
                zl1 zl1Var = o77Var2.Y;
                zl1Var.getClass();
                t14 t14VarZ = y12.Z(zl1Var);
                boolean z = i2 == 0;
                xd5 xd5Var = this.c;
                xd5Var.getClass();
                p77 p77Var = (p77) xd5Var.Y;
                py8 py8Var2 = r5.c;
                if (py8Var2 instanceof r33) {
                    ei4 ei4VarK = (ei4) y12.W(r5, bl3.e);
                    if (ei4VarK == null) {
                        ei4VarK = xd5.k(r5);
                    }
                    fi4Var = new su9(p77Var, r5, (r33) py8Var2, ei4VarK, t14VarZ);
                } else {
                    ei4 ei4VarK2 = (ei4) y12.W(r5, bl3.e);
                    if (ei4VarK2 == null) {
                        ei4VarK2 = z ? xd5.k(r5) : null;
                    }
                    fi4Var = ei4VarK2 != null ? new fi4(ei4VarK2, t14VarZ) : new ia0(t14VarZ);
                }
                fi4Var.b();
                vk3 vk3VarA = yk3.a(r5);
                py8 py8Var3 = r5.c;
                vk3VarA.b = p77Var.a.b;
                xk3 xk3Var = r5.s;
                n68 n68Var = xk3Var.g;
                if (n68Var == null) {
                    if (py8Var3 instanceof r33) {
                        View view = ((r33) py8Var3).getView();
                        w77Var = ((view instanceof ImageView) && ((scaleType = ((ImageView) view).getScaleType()) == ImageView.ScaleType.CENTER || scaleType == ImageView.ScaleType.MATRIX)) ? n68.a : new w77(view);
                    } else {
                        w77Var = n68.a;
                    }
                    vk3VarA.l = w77Var;
                } else {
                    w77Var = n68Var;
                }
                if (xk3Var.h == null) {
                    r33 r33Var = py8Var3 instanceof r33 ? (r33) py8Var3 : null;
                    View view2 = r33Var != null ? r33Var.getView() : null;
                    ImageView imageView = view2 instanceof ImageView ? (ImageView) view2 : null;
                    if (imageView != null) {
                        Bitmap.Config[] configArr = fo9.a;
                        ImageView.ScaleType scaleType2 = imageView.getScaleType();
                        int i3 = scaleType2 == null ? -1 : eo9.a[scaleType2.ordinal()];
                        zo7Var = (i3 == 1 || i3 == 2 || i3 == 3 || i3 == 4) ? zo7.Y : zo7.X;
                    } else {
                        zo7Var = r5.p;
                    }
                    vk3VarA.m = zo7Var;
                }
                if (xk3Var.i == null) {
                    nt6 nt6Var = nt6.Y;
                    if (n68Var != null || !tt3.o0(w77Var, n68.a)) {
                        if ((py8Var3 instanceof r33) && (w77Var instanceof w77)) {
                            r33 r33Var2 = (r33) py8Var3;
                            if (!(r33Var2.getView() instanceof ImageView) || r33Var2.getView() != ((w77) w77Var).b) {
                            }
                        }
                        nt6Var = nt6.X;
                    }
                    vk3VarA.n = nt6Var;
                }
                yk3VarA = vk3VarA.a();
                r3 = u02.l0;
                try {
                    if (yk3VarA.b.equals(cx5.a)) {
                        throw new dx5("The request's data is null.");
                    }
                    fi4Var.start();
                    if (i2 == 0) {
                        o77Var2.h0 = fi4Var;
                        o77Var2.i0 = yk3VarA;
                        o77Var2.j0 = r3;
                        o77Var2.l0 = i2;
                        o77Var2.o0 = 1;
                    }
                    lf7Var = fi4Var;
                    u02Var = r3;
                    yk3Var2 = yk3VarA;
                    yk3Var2.getClass();
                    py8Var = yk3Var2.c;
                    if (py8Var != null) {
                    }
                    u02Var.getClass();
                    n68 n68Var2 = yk3Var2.o;
                    o77Var2.h0 = lf7Var;
                    o77Var2.i0 = yk3Var2;
                    o77Var2.j0 = u02Var;
                    o77Var2.k0 = null;
                    o77Var2.l0 = i2;
                    o77Var2.o0 = 2;
                    objE = n68Var2.e(o77Var2);
                    if (objE != jm1Var) {
                    }
                    return jm1Var;
                } catch (Throwable th) {
                    th = th;
                    r5 = fi4Var;
                    if (th instanceof CancellationException) {
                        r3.getClass();
                        yk3VarA.getClass();
                        throw th;
                    }
                    pi2 pi2VarA = qp8.a(yk3VarA, th);
                    d(pi2VarA, yk3VarA.c, r3);
                    return pi2VarA;
                }
            }
            if (r3 == 1) {
                i2 = o77Var2.l0;
                u02 u02Var4 = o77Var2.j0;
                yk3 yk3Var7 = o77Var2.i0;
                lf7Var = o77Var2.h0;
                x32.R(objE);
                u02Var = u02Var4;
                yk3Var2 = yk3Var7;
                yk3Var2.getClass();
                py8Var = yk3Var2.c;
                if (py8Var != null) {
                    ti3 ti3Var2 = (ti3) yk3Var2.l.b(yk3Var2);
                    if (ti3Var2 == null) {
                        ti3Var2 = (ti3) yk3Var2.t.h.b(yk3Var2);
                    }
                    py8Var.onStart(ti3Var2);
                }
                u02Var.getClass();
                n68 n68Var22 = yk3Var2.o;
                o77Var2.h0 = lf7Var;
                o77Var2.i0 = yk3Var2;
                o77Var2.j0 = u02Var;
                o77Var2.k0 = null;
                o77Var2.l0 = i2;
                o77Var2.o0 = 2;
                objE = n68Var22.e(o77Var2);
                if (objE != jm1Var) {
                    yk3Var3 = yk3Var2;
                    u02Var2 = u02Var;
                    lf7Var2 = lf7Var;
                    ti3Var = null;
                    yk3Var4 = yk3Var3;
                    int i4 = i2;
                    e68 e68Var = (e68) objE;
                    u02Var2.getClass();
                    zl1 zl1Var2 = yk3Var4.f;
                    yk3Var5 = yk3Var4;
                    cj cjVar = new cj((Object) yk3Var5, (Object) this, (Object) e68Var, (Object) u02Var2, (Object) ti3Var, (ek1) null, (byte) 20);
                    o77Var2.h0 = lf7Var2;
                    o77Var2.i0 = yk3Var5;
                    o77Var2.j0 = u02Var2;
                    o77Var2.k0 = null;
                    o77Var2.l0 = i4;
                    o77Var2.o0 = 3;
                    objX0 = rr5.x0(zl1Var2, cjVar, o77Var2);
                    if (objX0 != jm1Var) {
                    }
                }
                return jm1Var;
            }
            if (r3 != 2) {
                if (r3 != 3) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                u02Var3 = o77Var2.j0;
                yk3Var6 = o77Var2.i0;
                lf7Var3 = o77Var2.h0;
                x32.R(objE);
                cl3Var = (cl3) objE;
                if (!(cl3Var instanceof lr8)) {
                    e((lr8) cl3Var, yk3Var6.c, u02Var3);
                } else {
                    if (!(cl3Var instanceof pi2)) {
                        throw new id1();
                    }
                    d((pi2) cl3Var, yk3Var6.c, u02Var3);
                }
                lf7Var3.c();
                return cl3Var;
            }
            i2 = o77Var2.l0;
            ti3 ti3Var3 = o77Var2.k0;
            u02Var2 = o77Var2.j0;
            yk3 yk3Var8 = o77Var2.i0;
            lf7 lf7Var4 = o77Var2.h0;
            try {
                x32.R(objE);
                yk3Var3 = yk3Var8;
                ti3Var = ti3Var3;
                lf7Var2 = lf7Var4;
                yk3Var4 = yk3Var3;
                int i42 = i2;
                try {
                    e68 e68Var2 = (e68) objE;
                    u02Var2.getClass();
                    zl1 zl1Var22 = yk3Var4.f;
                    yk3Var5 = yk3Var4;
                } catch (Throwable th2) {
                    th = th2;
                    yk3Var5 = yk3Var4;
                }
                try {
                    cj cjVar2 = new cj((Object) yk3Var5, (Object) this, (Object) e68Var2, (Object) u02Var2, (Object) ti3Var, (ek1) null, (byte) 20);
                    o77Var2.h0 = lf7Var2;
                    o77Var2.i0 = yk3Var5;
                    o77Var2.j0 = u02Var2;
                    o77Var2.k0 = null;
                    o77Var2.l0 = i42;
                    o77Var2.o0 = 3;
                    objX0 = rr5.x0(zl1Var22, cjVar2, o77Var2);
                    if (objX0 != jm1Var) {
                        u02Var3 = u02Var2;
                        lf7Var3 = lf7Var2;
                        yk3Var6 = yk3Var5;
                        objE = objX0;
                        cl3Var = (cl3) objE;
                        if (!(cl3Var instanceof lr8)) {
                        }
                        lf7Var3.c();
                        return cl3Var;
                    }
                    return jm1Var;
                } catch (Throwable th3) {
                    th = th3;
                    r3 = u02Var2;
                    r5 = lf7Var2;
                    yk3VarA = yk3Var5;
                    try {
                        if (th instanceof CancellationException) {
                        }
                    } finally {
                        r5.c();
                    }
                }
            } catch (Throwable th4) {
                th = th4;
                r3 = u02Var2;
                yk3VarA = yk3Var8;
                r5 = lf7Var4;
                if (th instanceof CancellationException) {
                }
            }
        } catch (Throwable th5) {
            th = th5;
        }
    }

    public final Object b(yk3 yk3Var, fk1 fk1Var) {
        return ((yk3Var.c instanceof r33) || (yk3Var.o instanceof w77) || ((ei4) y12.W(yk3Var, bl3.e)) != null) ? r55.G(new ys5((Object) this, (Object) yk3Var, (ek1) null, (byte) 16), fk1Var) : a(yk3Var, 1, fk1Var);
    }

    public final s77 c() {
        return (s77) this.a.d.getValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x001e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d(pi2 pi2Var, py8 py8Var, u02 u02Var) {
        yk3 yk3Var = pi2Var.b;
        ti3 ti3Var = pi2Var.a;
        if (py8Var instanceof pe9) {
            me9 me9VarA = ((ie9) y12.W(yk3Var, bl3.a)).a((pe9) py8Var, pi2Var);
            if (!(me9VarA instanceof kw5)) {
                u02Var.getClass();
                me9VarA.a();
            }
        } else if (py8Var != null) {
            py8Var.onError(ti3Var);
        }
        u02Var.getClass();
        yk3Var.getClass();
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x001e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void e(lr8 lr8Var, py8 py8Var, u02 u02Var) {
        yk3 yk3Var = lr8Var.b;
        ti3 ti3Var = lr8Var.a;
        if (py8Var instanceof pe9) {
            me9 me9VarA = ((ie9) y12.W(yk3Var, bl3.a)).a((pe9) py8Var, lr8Var);
            if (!(me9VarA instanceof kw5)) {
                u02Var.getClass();
                me9VarA.a();
            }
        } else if (py8Var != null) {
            py8Var.onSuccess(ti3Var);
        }
        u02Var.getClass();
        yk3Var.getClass();
    }
}
