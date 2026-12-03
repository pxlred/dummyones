package defpackage;

import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class g27 extends vt8 implements v13 {
    public final /* synthetic */ byte i0;
    public final /* synthetic */ j27 j0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ g27(j27 j27Var, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.i0 = b;
        this.j0 = j27Var;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        im1 im1Var = (im1) obj;
        ek1 ek1Var = (ek1) obj2;
        switch (b) {
        }
        return ((g27) o(ek1Var, im1Var)).q(dj9Var);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        switch (this.i0) {
            case 0:
                return new g27(this.j0, ek1Var, (byte) 0);
            default:
                return new g27(this.j0, ek1Var, (byte) 1);
        }
    }

    @Override // defpackage.t90
    public final Object q(Object obj) {
        List list;
        byte b = this.i0;
        final byte b2 = 1;
        final byte b3 = 0;
        final byte b4 = 2;
        j27 j27Var = this.j0;
        switch (b) {
            case 0:
                x32.R(obj);
                final r81 r81Var = j27Var.f;
                co7 co7Var = (co7) r81.H((File) r81Var.Z, new h13() { // from class: u47
                    @Override // defpackage.h13
                    public final Object b(Object obj2) {
                        byte b5 = b4;
                        r81 r81Var2 = r81Var;
                        String str = (String) obj2;
                        switch (b5) {
                            case 0:
                                str.getClass();
                                return (io7) ((p34) r81Var2.Y).b(io7.Companion.serializer(), str);
                            case 1:
                                str.getClass();
                                return (fo7) ((p34) r81Var2.Y).b(fo7.Companion.serializer(), str);
                            default:
                                str.getClass();
                                return (co7) ((p34) r81Var2.Y).b(co7.Companion.serializer(), str);
                        }
                    }
                });
                final r81 r81Var2 = j27Var.f;
                return new hg9(co7Var, (io7) r81.H((File) r81Var2.h0, new h13() { // from class: u47
                    @Override // defpackage.h13
                    public final Object b(Object obj2) {
                        byte b5 = b3;
                        r81 r81Var22 = r81Var2;
                        String str = (String) obj2;
                        switch (b5) {
                            case 0:
                                str.getClass();
                                return (io7) ((p34) r81Var22.Y).b(io7.Companion.serializer(), str);
                            case 1:
                                str.getClass();
                                return (fo7) ((p34) r81Var22.Y).b(fo7.Companion.serializer(), str);
                            default:
                                str.getClass();
                                return (co7) ((p34) r81Var22.Y).b(co7.Companion.serializer(), str);
                        }
                    }
                }), (fo7) r81.H((File) r81Var2.i0, new h13() { // from class: u47
                    @Override // defpackage.h13
                    public final Object b(Object obj2) {
                        byte b5 = b2;
                        r81 r81Var22 = r81Var2;
                        String str = (String) obj2;
                        switch (b5) {
                            case 0:
                                str.getClass();
                                return (io7) ((p34) r81Var22.Y).b(io7.Companion.serializer(), str);
                            case 1:
                                str.getClass();
                                return (fo7) ((p34) r81Var22.Y).b(fo7.Companion.serializer(), str);
                            default:
                                str.getClass();
                                return (co7) ((p34) r81Var22.Y).b(co7.Companion.serializer(), str);
                        }
                    }
                }));
            default:
                x32.R(obj);
                final r81 r81Var3 = j27Var.f;
                co7 co7Var2 = (co7) r81.H((File) r81Var3.Z, new h13() { // from class: u47
                    @Override // defpackage.h13
                    public final Object b(Object obj2) {
                        byte b5 = b4;
                        r81 r81Var22 = r81Var3;
                        String str = (String) obj2;
                        switch (b5) {
                            case 0:
                                str.getClass();
                                return (io7) ((p34) r81Var22.Y).b(io7.Companion.serializer(), str);
                            case 1:
                                str.getClass();
                                return (fo7) ((p34) r81Var22.Y).b(fo7.Companion.serializer(), str);
                            default:
                                str.getClass();
                                return (co7) ((p34) r81Var22.Y).b(co7.Companion.serializer(), str);
                        }
                    }
                });
                hg9 hg9Var = null;
                iArrR1 = null;
                iArrR1 = null;
                int[] iArrR1 = null;
                hg9Var = null;
                if (co7Var2 != null) {
                    List list2 = co7Var2.a;
                    if (!list2.isEmpty()) {
                        final r81 r81Var4 = j27Var.f;
                        io7 io7Var = (io7) r81.H((File) r81Var4.h0, new h13() { // from class: u47
                            @Override // defpackage.h13
                            public final Object b(Object obj2) {
                                byte b5 = b3;
                                r81 r81Var22 = r81Var4;
                                String str = (String) obj2;
                                switch (b5) {
                                    case 0:
                                        str.getClass();
                                        return (io7) ((p34) r81Var22.Y).b(io7.Companion.serializer(), str);
                                    case 1:
                                        str.getClass();
                                        return (fo7) ((p34) r81Var22.Y).b(fo7.Companion.serializer(), str);
                                    default:
                                        str.getClass();
                                        return (co7) ((p34) r81Var22.Y).b(co7.Companion.serializer(), str);
                                }
                            }
                        });
                        ArrayList arrayList = new ArrayList(j81.r0(list2, 10));
                        Iterator it = list2.iterator();
                        while (it.hasNext()) {
                            arrayList.add(n72.a0((zn7) it.next()));
                        }
                        int iE = j27.e(co7Var2, io7Var);
                        if (io7Var != null && io7Var.e && (list = co7Var2.b) != null) {
                            iArrR1 = i81.r1(list);
                        }
                        j27Var.q = iArrR1;
                        hg9Var = new hg9(arrayList, new Integer(iE), new Long(io7Var != null ? io7Var.c : 0L));
                    }
                }
                return hg9Var;
        }
    }
}
