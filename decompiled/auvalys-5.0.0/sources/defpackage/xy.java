package defpackage;

import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.media.AudioDescriptor;
import android.media.AudioDeviceInfo;
import android.media.AudioFormat;
import android.media.AudioManager;
import android.media.AudioProfile;
import android.media.AudioTrack;
import android.os.Build;
import android.provider.Settings;
import android.util.Pair;
import android.util.SparseArray;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class xy {
    public static final jd7 e;
    public static final xy f;
    public static final jd7 g;
    public static final im3 h;
    public final SparseArray a = new SparseArray();
    public final int b;
    public final fm3 c;
    public final fm3 d;

    static {
        jd7 jd7VarN = fm3.n(12);
        e = jd7VarN;
        f = new xy(fm3.n(wy.d), jd7VarN, jd7.i0);
        Object[] objArr = {2, 5, 6};
        m52.l(3, objArr);
        g = fm3.i(3, objArr);
        yy2 yy2Var = new yy2(4);
        yy2Var.v(5, 6);
        yy2Var.v(17, 6);
        yy2Var.v(7, 6);
        yy2Var.v(30, 10);
        yy2Var.v(18, 6);
        yy2Var.v(6, 8);
        yy2Var.v(8, 8);
        yy2Var.v(14, 8);
        h = yy2Var.f(true);
    }

    public xy(jd7 jd7Var, fm3 fm3Var, List list) {
        for (int i = 0; i < jd7Var.h0; i++) {
            wy wyVar = (wy) jd7Var.get(i);
            this.a.put(wyVar.a, wyVar);
        }
        int iMax = 0;
        for (int i2 = 0; i2 < this.a.size(); i2++) {
            iMax = Math.max(iMax, ((wy) this.a.valueAt(i2)).b);
        }
        this.b = iMax;
        this.c = fm3.k(fm3Var);
        this.d = fm3.k(list);
    }

    public static jd7 a(int i, int[] iArr) {
        cm3 cm3VarJ = fm3.j();
        if (iArr == null) {
            iArr = new int[0];
        }
        for (int i2 : iArr) {
            cm3VarJ.c(new wy(i2, i));
        }
        return cm3VarJ.f();
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x01be  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x01ca  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x03a0  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0097 A[PHI: r6
      0x0097: PHI (r6v30 fm3) = (r6v25 fm3), (r6v27 fm3), (r6v29 fm3), (r6v32 fm3), (r6v34 fm3) binds: [B:140:0x01e5, B:44:0x00bb, B:129:0x01c6, B:34:0x0095, B:37:0x00a6] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static xy b(Context context, Intent intent, ty tyVar, AudioDeviceInfo audioDeviceInfo, List list) {
        AudioDeviceInfo audioDeviceInfo2;
        int i;
        fm3 fm3VarN;
        AudioDeviceInfo[] devices;
        int i2;
        int type;
        fm3 fm3VarA;
        fm3 fm3VarK;
        int i3;
        int speakerLayoutChannelMask;
        AudioManager audioManagerL0 = oz.l0(context);
        if (audioDeviceInfo != null) {
            audioDeviceInfo2 = audioDeviceInfo;
        } else if (Build.VERSION.SDK_INT >= 33) {
            List audioDevicesForAttributes = audioManagerL0.getAudioDevicesForAttributes(tyVar.c());
            audioDeviceInfo2 = audioDevicesForAttributes.isEmpty() ? null : (AudioDeviceInfo) audioDevicesForAttributes.get(0);
        }
        if (audioDeviceInfo2 != null) {
            fm3VarN = oe8.a;
            if (y12.l0(audioDeviceInfo2.getType())) {
                i = 0;
            } else {
                if (audioDeviceInfo2.getType() == 1) {
                    fm3VarN = fm3.n(4);
                } else if (audioDeviceInfo2.getType() != 2) {
                    int i4 = Build.VERSION.SDK_INT;
                    i = 0;
                    if (i4 >= 31 && audioDeviceInfo2.getType() == 10) {
                        fm3VarA = oe8.a(audioDeviceInfo2);
                        if (fm3VarA.isEmpty()) {
                            fm3VarA = sd0.O(audioDeviceInfo2.getAudioDescriptors());
                            if (!fm3VarA.isEmpty()) {
                            }
                        }
                    } else if (i4 >= 31) {
                        int type2 = audioDeviceInfo2.getType();
                        if (i4 >= 31 && type2 == 29) {
                            fm3VarA = oe8.a(audioDeviceInfo2);
                            if (fm3VarA.isEmpty()) {
                                List audioDescriptors = audioDeviceInfo2.getAudioDescriptors();
                                if (i4 < 34) {
                                    fm3VarA = sd0.O(audioDescriptors);
                                    if (!fm3VarA.isEmpty()) {
                                    }
                                } else {
                                    if (i4 < 34 || audioDescriptors == null) {
                                        xt2 xt2Var = fm3.Y;
                                        fm3VarK = jd7.i0;
                                    } else {
                                        ArrayList arrayList = new ArrayList();
                                        Iterator it = audioDescriptors.iterator();
                                        while (it.hasNext()) {
                                            AudioDescriptor audioDescriptorI = hb.i(it.next());
                                            if (audioDescriptorI.getStandard() == 2) {
                                                byte[] descriptor = audioDescriptorI.getDescriptor();
                                                if (descriptor.length != 3) {
                                                    r55.p0("AudioDescriptorUtil", "Invalid SADB length: " + descriptor.length);
                                                } else {
                                                    if (Build.VERSION.SDK_INT < 34 || descriptor.length != 3) {
                                                        i3 = 0;
                                                    } else {
                                                        byte b = descriptor[0];
                                                        int i5 = (b & 1) != 0 ? 12 : 0;
                                                        if ((b & 2) != 0) {
                                                            i5 |= 32;
                                                        }
                                                        if ((b & 4) != 0) {
                                                            i5 |= 16;
                                                        }
                                                        if ((b & 8) != 0) {
                                                            i5 |= 192;
                                                        }
                                                        if ((b & 16) != 0) {
                                                            i5 |= 1024;
                                                        }
                                                        if ((b & 32) != 0) {
                                                            i5 |= 768;
                                                        }
                                                        if ((b & 128) != 0) {
                                                            i5 |= 201326592;
                                                        }
                                                        byte b2 = descriptor[1];
                                                        if ((b2 & 1) != 0) {
                                                            i5 |= 81920;
                                                        }
                                                        if ((b2 & 2) != 0) {
                                                            i5 |= 8192;
                                                        }
                                                        if ((b2 & 4) != 0) {
                                                            i5 |= 32768;
                                                        }
                                                        if ((b2 & 8) != 0) {
                                                            i5 |= 6144;
                                                        }
                                                        if ((b2 & 16) != 0) {
                                                            i5 |= 33554432;
                                                        }
                                                        if ((b2 & 32) != 0) {
                                                            i5 |= 262144;
                                                        }
                                                        if ((b2 & 64) != 0) {
                                                            i5 |= 6144;
                                                        }
                                                        if ((b2 & 128) != 0) {
                                                            i5 |= 3145728;
                                                        }
                                                        byte b3 = descriptor[2];
                                                        if ((b3 & 1) != 0) {
                                                            i5 |= 655360;
                                                        }
                                                        if ((b3 & 2) != 0) {
                                                            i5 |= 8388608;
                                                        }
                                                        i3 = (b3 & 4) != 0 ? 20971520 | i5 : i5;
                                                    }
                                                    arrayList.add(Integer.valueOf(i3));
                                                }
                                            }
                                        }
                                        arrayList.sort(new tg((byte) 2));
                                        fm3VarK = fm3.k(arrayList);
                                    }
                                    if (!fm3VarK.isEmpty()) {
                                        fm3VarN = fm3VarK;
                                    }
                                }
                            }
                        } else if (i4 >= 31 && ((type = audioDeviceInfo2.getType()) == 11 || type == 12 || (i4 >= 31 && type == 22))) {
                            fm3VarA = oe8.a(audioDeviceInfo2);
                            if (!fm3VarA.isEmpty()) {
                                fm3VarN = fm3VarA;
                            }
                        }
                    }
                } else if (Build.VERSION.SDK_INT < 36 || (speakerLayoutChannelMask = audioDeviceInfo2.getSpeakerLayoutChannelMask()) == 0 || speakerLayoutChannelMask == 1) {
                    r55.p0("SpeakerLayoutUtil", "Built-in speaker's getSpeakerLayoutChannelMask not usable, defaulting to stereo.");
                } else {
                    fm3VarN = fm3.n(Integer.valueOf(speakerLayoutChannelMask));
                }
                i = 0;
            }
        } else {
            i = 0;
            fm3VarN = e;
        }
        int i6 = Build.VERSION.SDK_INT;
        im3 im3Var = h;
        if (i6 >= 33 && (ao9.H(context) || context.getPackageManager().hasSystemFeature("android.hardware.type.automotive"))) {
            List directProfilesForAttributes = audioManagerL0.getDirectProfilesForAttributes(tyVar.c());
            HashMap map = new HashMap();
            map.put(2, new HashSet(i52.i(12)));
            for (int i7 = i; i7 < directProfilesForAttributes.size(); i7++) {
                AudioProfile audioProfileJ = hb.j(directProfilesForAttributes.get(i7));
                if (audioProfileJ.getEncapsulationType() != 1) {
                    int format = audioProfileJ.getFormat();
                    if (ao9.E(format) || im3Var.containsKey(Integer.valueOf(format))) {
                        if (map.containsKey(Integer.valueOf(format))) {
                            Set set = (Set) map.get(Integer.valueOf(format));
                            set.getClass();
                            set.addAll(i52.i(audioProfileJ.getChannelMasks()));
                        } else {
                            map.put(Integer.valueOf(format), new HashSet(i52.i(audioProfileJ.getChannelMasks())));
                        }
                    }
                }
            }
            cm3 cm3VarJ = fm3.j();
            for (Map.Entry entry : map.entrySet()) {
                cm3VarJ.c(new wy(((Integer) entry.getKey()).intValue(), (Set) entry.getValue()));
            }
            return new xy(cm3VarJ.f(), fm3VarN, list);
        }
        if (audioDeviceInfo2 == null) {
            devices = audioManagerL0.getDevices(2);
        } else {
            devices = new AudioDeviceInfo[1];
            devices[i] = audioDeviceInfo2;
        }
        int length = devices.length;
        for (int i8 = i; i8 < length; i8++) {
            if (y12.l0(devices[i8].getType())) {
                return new xy(fm3.n(wy.d), fm3VarN, list);
            }
        }
        pm3 pm3Var = new pm3(4);
        pm3Var.c(2);
        if (Build.VERSION.SDK_INT >= 29 && (ao9.H(context) || context.getPackageManager().hasSystemFeature("android.hardware.type.automotive"))) {
            cm3 cm3VarJ2 = fm3.j();
            jj9 it2 = im3Var.keySet().iterator();
            while (it2.hasNext()) {
                Integer num = (Integer) it2.next();
                int iIntValue = num.intValue();
                if (Build.VERSION.SDK_INT >= ao9.p(iIntValue) && AudioTrack.isDirectPlaybackSupported(new AudioFormat.Builder().setChannelMask(12).setEncoding(iIntValue).setSampleRate(48000).build(), tyVar.c())) {
                    cm3VarJ2.c(num);
                }
            }
            cm3VarJ2.c(2);
            pm3Var.g(cm3VarJ2.f());
            return new xy(a(10, i52.Z(pm3Var.h())), fm3VarN, list);
        }
        ContentResolver contentResolver = context.getContentResolver();
        boolean z = Settings.Global.getInt(contentResolver, "use_external_surround_sound_flag", i) == 1;
        if (!z) {
            String str = Build.MANUFACTURER;
            if (str.equals("Amazon") || str.equals("Xiaomi")) {
                i2 = 0;
                if (Settings.Global.getInt(contentResolver, "external_surround_sound_enabled", 0) == 1) {
                    pm3Var.g(g);
                }
            } else {
                i2 = 0;
            }
        }
        if (intent == null || z || intent.getIntExtra("android.media.extra.AUDIO_PLUG_STATE", i2) != 1) {
            return new xy(a(10, i52.Z(pm3Var.h())), fm3VarN, list);
        }
        int[] intArrayExtra = intent.getIntArrayExtra("android.media.extra.ENCODINGS");
        if (intArrayExtra != null) {
            pm3Var.g(i52.i(intArrayExtra));
        }
        return new xy(a(intent.getIntExtra("android.media.extra.MAX_CHANNEL_COUNT", 10), i52.Z(pm3Var.h())), fm3VarN, list);
    }

    /* JADX WARN: Removed duplicated region for block: B:75:0x00f8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Pair c(jx2 jx2Var, ty tyVar) {
        String str = jx2Var.o;
        str.getClass();
        int iB = tj5.b(str, jx2Var.k);
        Integer numValueOf = Integer.valueOf(iB);
        im3 im3Var = h;
        if (!im3Var.containsKey(numValueOf)) {
            return null;
        }
        int i = 6;
        SparseArray sparseArray = this.a;
        if (iB == 18 && !ao9.j(sparseArray, 18)) {
            iB = 6;
        } else if ((iB == 8 && !ao9.j(sparseArray, 8)) || (iB == 30 && !ao9.j(sparseArray, 30))) {
            iB = 7;
        }
        if (!ao9.j(sparseArray, iB)) {
            return null;
        }
        wy wyVar = (wy) sparseArray.get(iB);
        wyVar.getClass();
        int iIntValue = wyVar.b;
        qm3 qm3Var = wyVar.c;
        int i2 = jx2Var.G;
        boolean zContains = false;
        if (i2 == -1 || iB == 18) {
            int i3 = jx2Var.H;
            if (i3 == -1) {
                i3 = 48000;
            }
            int i4 = wyVar.a;
            if (qm3Var == null) {
                if (Build.VERSION.SDK_INT >= 29) {
                    iIntValue = 10;
                    while (true) {
                        if (iIntValue <= 0) {
                            iIntValue = 0;
                            break;
                        }
                        int iQ = ao9.q(iIntValue);
                        if (iQ != 0 && AudioTrack.isDirectPlaybackSupported(new AudioFormat.Builder().setEncoding(i4).setSampleRate(i3).setChannelMask(iQ).build(), tyVar.c())) {
                            break;
                        }
                        iIntValue--;
                    }
                } else {
                    Object obj = im3Var.get(Integer.valueOf(i4));
                    iIntValue = ((Integer) (obj != null ? obj : 0)).intValue();
                }
            }
            i2 = iIntValue;
        } else if (!jx2Var.o.equals("audio/vnd.dts.uhd;profile=p2") || Build.VERSION.SDK_INT >= 33) {
            if (qm3Var != null) {
                int iQ2 = ao9.q(i2);
                if (iQ2 != 0) {
                    zContains = qm3Var.contains(Integer.valueOf(iQ2));
                }
            } else if (i2 <= iIntValue) {
                zContains = true;
            }
            if (!zContains) {
                return null;
            }
        } else if (i2 > 10) {
            return null;
        }
        int i5 = Build.VERSION.SDK_INT;
        if (i5 > 28) {
            i = i2;
        } else if (i2 == 7) {
            i = 8;
        } else if (i2 != 3 && i2 != 4 && i2 != 5) {
        }
        if (i5 <= 26 && "fugu".equals(Build.DEVICE) && i == 1) {
            i = 2;
        }
        int iQ3 = ao9.q(i);
        if (iQ3 == 0) {
            return null;
        }
        return Pair.create(Integer.valueOf(iB), Integer.valueOf(iQ3));
    }

    public final boolean equals(Object obj) {
        boolean zContentEquals;
        if (this != obj) {
            if (obj instanceof xy) {
                xy xyVar = (xy) obj;
                SparseArray sparseArray = xyVar.a;
                String str = ao9.a;
                SparseArray sparseArray2 = this.a;
                if (sparseArray2 != null) {
                    if (sparseArray != null) {
                        if (Build.VERSION.SDK_INT >= 31) {
                            zContentEquals = sparseArray2.contentEquals(sparseArray);
                        } else {
                            int size = sparseArray2.size();
                            if (size == sparseArray.size()) {
                                for (int i = 0; i < size; i++) {
                                    if (Objects.equals(sparseArray2.valueAt(i), sparseArray.get(sparseArray2.keyAt(i)))) {
                                    }
                                }
                                zContentEquals = true;
                            }
                        }
                    }
                    zContentEquals = false;
                    break;
                } else {
                    if (sparseArray != null) {
                        zContentEquals = false;
                        break;
                    }
                    zContentEquals = true;
                }
                if (!zContentEquals || this.b != xyVar.b || !Objects.equals(this.c, xyVar.c) || !Objects.equals(this.d, xyVar.d)) {
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int iHashCode;
        int i = this.b * 31;
        String str = ao9.a;
        int i2 = Build.VERSION.SDK_INT;
        SparseArray sparseArray = this.a;
        if (i2 >= 31) {
            iHashCode = sparseArray.contentHashCode();
        } else {
            iHashCode = 17;
            for (int i3 = 0; i3 < sparseArray.size(); i3++) {
                iHashCode = Objects.hashCode(sparseArray.valueAt(i3)) + ((sparseArray.keyAt(i3) + (iHashCode * 31)) * 31);
            }
        }
        return Objects.hashCode(this.d) + ((Objects.hashCode(this.c) + ((i + iHashCode) * 31)) * 31);
    }

    public final String toString() {
        return "AudioCapabilities[maxChannelCount=" + this.b + ", audioProfiles=" + this.a + ", speakerLayoutChannelMasks=" + this.c + ", spatializerChannelMasks=" + this.d + "]";
    }
}
