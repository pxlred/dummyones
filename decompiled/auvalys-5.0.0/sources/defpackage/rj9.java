package defpackage;

import java.lang.reflect.Field;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class rj9 extends df1 {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ rj9(Unsafe unsafe, byte b) {
        super(unsafe);
        this.b = b;
    }

    @Override // defpackage.df1
    public final boolean g(long j, Object obj) {
        switch (this.b) {
            case 0:
                return sj9.g ? sj9.e(j, obj) : ((byte) ((sj9.f((-4) & j, obj) >>> ((int) ((j & 3) << 3))) & 255)) != 0;
            case 1:
                return sj9.g ? sj9.e(j, obj) : ((byte) ((sj9.f((-4) & j, obj) >>> ((int) ((j & 3) << 3))) & 255)) != 0;
            default:
                return ((Unsafe) this.a).getBoolean(obj, j);
        }
    }

    @Override // defpackage.df1
    public final double h(long j, Object obj) {
        switch (this.b) {
            case 0:
                return Double.longBitsToDouble(((Unsafe) this.a).getLong(obj, j));
            case 1:
                return Double.longBitsToDouble(((Unsafe) this.a).getLong(obj, j));
            default:
                return ((Unsafe) this.a).getDouble(obj, j);
        }
    }

    @Override // defpackage.df1
    public final float i(long j, Object obj) {
        switch (this.b) {
            case 0:
                return Float.intBitsToFloat(((Unsafe) this.a).getInt(obj, j));
            case 1:
                return Float.intBitsToFloat(((Unsafe) this.a).getInt(obj, j));
            default:
                return ((Unsafe) this.a).getFloat(obj, j);
        }
    }

    @Override // defpackage.df1
    public final void m(Object obj, long j, boolean z) {
        switch (this.b) {
            case 0:
                if (!sj9.g) {
                    sj9.l(z ? (byte) 1 : (byte) 0, j, obj);
                    break;
                } else {
                    sj9.k(z ? (byte) 1 : (byte) 0, j, obj);
                    break;
                }
            case 1:
                if (!sj9.g) {
                    sj9.l(z ? (byte) 1 : (byte) 0, j, obj);
                    break;
                } else {
                    sj9.k(z ? (byte) 1 : (byte) 0, j, obj);
                    break;
                }
            default:
                ((Unsafe) this.a).putBoolean(obj, j, z);
                break;
        }
    }

    @Override // defpackage.df1
    public final void n(byte b, long j, Object obj) {
        switch (this.b) {
            case 0:
                if (!sj9.g) {
                    sj9.l(b, j, obj);
                    break;
                } else {
                    sj9.k(b, j, obj);
                    break;
                }
            case 1:
                if (!sj9.g) {
                    sj9.l(b, j, obj);
                    break;
                } else {
                    sj9.k(b, j, obj);
                    break;
                }
            default:
                ((Unsafe) this.a).putByte(obj, j, b);
                break;
        }
    }

    @Override // defpackage.df1
    public final void o(Object obj, long j, double d) {
        switch (this.b) {
            case 0:
                ((Unsafe) this.a).putLong(obj, j, Double.doubleToLongBits(d));
                break;
            case 1:
                ((Unsafe) this.a).putLong(obj, j, Double.doubleToLongBits(d));
                break;
            default:
                ((Unsafe) this.a).putDouble(obj, j, d);
                break;
        }
    }

    @Override // defpackage.df1
    public final void p(Object obj, long j, float f) {
        switch (this.b) {
            case 0:
                ((Unsafe) this.a).putInt(obj, j, Float.floatToIntBits(f));
                break;
            case 1:
                ((Unsafe) this.a).putInt(obj, j, Float.floatToIntBits(f));
                break;
            default:
                ((Unsafe) this.a).putFloat(obj, j, f);
                break;
        }
    }

    @Override // defpackage.df1
    public boolean u() {
        switch (this.b) {
            case 2:
                if (!super.u()) {
                    return false;
                }
                try {
                    Class<?> cls = ((Unsafe) this.a).getClass();
                    Class cls2 = Long.TYPE;
                    cls.getMethod("getByte", Object.class, cls2);
                    cls.getMethod("putByte", Object.class, cls2, Byte.TYPE);
                    cls.getMethod("getBoolean", Object.class, cls2);
                    cls.getMethod("putBoolean", Object.class, cls2, Boolean.TYPE);
                    cls.getMethod("getFloat", Object.class, cls2);
                    cls.getMethod("putFloat", Object.class, cls2, Float.TYPE);
                    cls.getMethod("getDouble", Object.class, cls2);
                    cls.getMethod("putDouble", Object.class, cls2, Double.TYPE);
                    return true;
                } catch (Throwable th) {
                    sj9.i(th);
                    return false;
                }
            default:
                return super.u();
        }
    }

    @Override // defpackage.df1
    public final boolean v() {
        switch (this.b) {
            case 0:
            case 1:
                break;
            default:
                Unsafe unsafe = (Unsafe) this.a;
                if (unsafe != null) {
                    try {
                        Class<?> cls = unsafe.getClass();
                        cls.getMethod("objectFieldOffset", Field.class);
                        Class cls2 = Long.TYPE;
                        cls.getMethod("getLong", Object.class, cls2);
                        if (sj9.c() != null) {
                            try {
                                Class<?> cls3 = unsafe.getClass();
                                cls3.getMethod("getByte", cls2);
                                cls3.getMethod("putByte", cls2, Byte.TYPE);
                                cls3.getMethod("getInt", cls2);
                                cls3.getMethod("putInt", cls2, Integer.TYPE);
                                cls3.getMethod("getLong", cls2);
                                cls3.getMethod("putLong", cls2, cls2);
                                cls3.getMethod("copyMemory", cls2, cls2, cls2);
                                cls3.getMethod("copyMemory", Object.class, cls2, Object.class, cls2, cls2);
                                break;
                            } catch (Throwable th) {
                                sj9.i(th);
                                return false;
                            }
                        }
                    } catch (Throwable th2) {
                        sj9.i(th2);
                        return false;
                    }
                }
                break;
        }
        return false;
    }
}
