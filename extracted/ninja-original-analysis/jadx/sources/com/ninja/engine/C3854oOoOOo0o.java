package com.ninja.engine;

import android.annotation.SuppressLint;
import android.content.res.AssetManager;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.location.Location;
import android.media.MediaDataSource;
import android.media.MediaMetadataRetriever;
import android.os.Build;
import android.system.OsConstants;
import android.util.Log;
import android.util.Pair;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInput;
import java.io.DataInputStream;
import java.io.EOFException;
import java.io.File;
import java.io.FileDescriptor;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.text.ParsePosition;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TimeZone;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.CRC32;

/* JADX INFO: renamed from: com.ninja.engine.oOoOOo0o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C3854oOoOOo0o {
    public static final String OooOo = "ImageWidth";
    public static final String OooOoO = "BitsPerSample";
    public static final String OooOoO0 = "ImageLength";
    public static final String OooOoOO = "Compression";
    public static final String OooOoo = "Orientation";
    public static final String OooOoo0 = "PhotometricInterpretation";
    public static final String OooOooO = "SamplesPerPixel";
    public static final String OooOooo = "PlanarConfiguration";
    public static final String Oooo = "TransferFunction";
    public static final String Oooo0 = "YResolution";
    public static final String Oooo000 = "YCbCrSubSampling";
    public static final String Oooo00O = "YCbCrPositioning";
    public static final String Oooo00o = "XResolution";
    public static final String Oooo0O0 = "ResolutionUnit";
    public static final String Oooo0OO = "StripOffsets";
    public static final String Oooo0o = "StripByteCounts";
    public static final String Oooo0o0 = "RowsPerStrip";
    public static final String Oooo0oO = "JPEGInterchangeFormat";
    public static final String Oooo0oo = "JPEGInterchangeFormatLength";
    public static final String OoooO = "ReferenceBlackWhite";
    public static final String OoooO0 = "PrimaryChromaticities";
    public static final String OoooO00 = "WhitePoint";
    public static final String OoooO0O = "YCbCrCoefficients";
    public static final String OoooOO0 = "DateTime";
    public static final String OoooOOO = "Make";
    public static final String OoooOOo = "Model";
    public static final String OoooOo0 = "Software";
    public static final String OoooOoO = "Artist";
    public static final String OoooOoo = "Copyright";
    public static final String Ooooo00 = "ExifVersion";
    public static final String Ooooo0o = "FlashpixVersion";
    public static final String OooooO0 = "ColorSpace";
    public static final String OooooOO = "Gamma";
    public static final String OooooOo = "PixelXDimension";
    public static final String Oooooo = "ComponentsConfiguration";
    public static final String Oooooo0 = "PixelYDimension";
    public static final String OoooooO = "CompressedBitsPerPixel";
    public static final String Ooooooo = "MakerNote";
    public static SimpleDateFormat o0 = null;
    public static final String o00 = "Xmp";
    public static final String o000 = "DeviceSettingDescription";
    public static final String o0000 = "Flash";
    public static final String o00000 = "ISOSpeedLatitudezzz";
    public static final String o000000 = "RecommendedExposureIndex";
    public static final String o000000O = "ISOSpeed";
    public static final String o000000o = "ISOSpeedLatitudeyyy";
    public static final String o00000O = "ApertureValue";
    public static final String o00000O0 = "ShutterSpeedValue";
    public static final String o00000OO = "BrightnessValue";
    public static final String o00000Oo = "ExposureBiasValue";
    public static final String o00000o0 = "MaxApertureValue";
    public static final String o00000oO = "MeteringMode";
    public static final String o00000oo = "LightSource";
    public static final String o0000O = "FocalPlaneResolutionUnit";
    public static final String o0000O0 = "SpatialFrequencyResponse";
    public static final String o0000O00 = "SubjectArea";
    public static final String o0000O0O = "FocalPlaneXResolution";
    public static final String o0000OO = "ExposureIndex";
    public static final String o0000OO0 = "SubjectLocation";
    public static final String o0000OOO = "SensingMethod";
    public static final String o0000OOo = "FileSource";
    public static final String o0000Oo = "CFAPattern";
    public static final String o0000Oo0 = "SceneType";
    public static final String o0000OoO = "CustomRendered";
    public static final String o0000Ooo = "SubjectDistance";
    public static final String o0000o = "FocalLengthIn35mmFilm";
    public static final String o0000o0 = "ExposureMode";
    public static final String o0000o0O = "WhiteBalance";
    public static final String o0000o0o = "DigitalZoomRatio";
    public static final String o0000oO = "FlashEnergy";
    public static final String o0000oO0 = "SceneCaptureType";
    public static final String o0000oOO = "GainControl";
    public static final String o0000oOo = "Contrast";
    public static final String o0000oo = "FocalLength";
    public static final String o0000oo0 = "Saturation";
    public static final String o0000ooO = "Sharpness";
    public static final String o000O = "GPSAltitude";
    public static final String o000O0 = "LensSerialNumber";
    public static final String o000O00 = "LensMake";
    public static final String o000O000 = "SubjectDistanceRange";
    public static final String o000O00O = "LensModel";
    public static final String o000O0O = "BodySerialNumber";
    public static final String o000O0O0 = "GPSLatitude";
    public static final String o000O0Oo = "GPSVersionID";

    @Deprecated
    public static final String o000O0o = "CameraOwnerName";
    public static final String o000O0o0 = "GPSLongitudeRef";
    public static final String o000O0oO = "GPSLongitude";
    public static final String o000O0oo = "GPSAltitudeRef";
    public static final String o000OO = "FocalPlaneYResolution";
    public static final String o000OO00 = "GPSTimeStamp";
    public static final String o000OO0O = "GPSLatitudeRef";
    public static final String o000OO0o = "GPSStatus";
    public static final String o000OOO = "GPSMeasureMode";
    public static final String o000OOo = "StandardOutputSensitivity";
    public static final String o000OOo0 = "GPSDOP";
    public static final String o000OOoO = "GPSSpeedRef";
    public static final String o000Oo = "GPSImgDirectionRef";
    public static final String o000Oo0 = "LensSpecification";
    public static final String o000Oo00 = "GPSSpeed";
    public static final String o000Oo0O = "GPSTrackRef";
    public static final String o000Oo0o = "GPSTrack";
    public static final String o000OoO = "ImageUniqueID";
    public static final String o000OoOO = "GPSImgDirection";
    public static final String o000OoOo = "GPSMapDatum";
    public static final String o000Ooo = "CameraOwnerName";
    public static final String o000Ooo0 = "GPSDestLatitudeRef";
    public static final String o000OooO = "GPSDestLatitude";
    public static final String o000Oooo = "GPSDestLongitudeRef";
    public static final String o000o00 = "GPSDestBearingRef";
    public static final String o000o000 = "GPSDestLongitude";
    public static final String o000o00O = "GPSDestBearing";
    public static final String o000o00o = "GPSDestDistanceRef";
    public static final String o000o0O = "GPSAreaInformation";
    public static final String o000o0O0 = "GPSProcessingMethod";
    public static final String o000o0OO = "GPSDateStamp";
    public static final String o000o0Oo = "GPSDifferential";
    public static final String o000o0o = "InteroperabilityIndex";
    public static final String o000o0o0 = "GPSHPositioningError";
    public static final String o000o0oO = "ThumbnailImageLength";
    public static final String o000o0oo = "ThumbnailImageWidth";
    public static final String o000oOoO = "ImageDescription";

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY})
    public static final String o000oOoo = "ThumbnailOrientation";
    public static final String o000oo = "PreviewImageLength";
    public static final String o000oo0 = "DefaultCropSize";
    public static final String o000oo00 = "DNGVersion";
    public static final String o000oo0O = "ThumbnailImage";
    public static final String o000oo0o = "PreviewImageStart";
    public static final String o000ooO = "SensorBottomBorder";
    public static final String o000ooO0 = "AspectFrame";
    public static final String o000ooOO = "SensorLeftBorder";
    public static final String o000ooo = "SensorTopBorder";
    public static final String o000ooo0 = "SensorRightBorder";
    public static final String o000oooO = "ISO";
    public static final String o000oooo = "JpgFromRaw";
    public static final short o00O = 4;
    public static final int o00O0 = 5;
    public static final String o00O00 = "SubIFDPointer";
    public static final String o00O000 = "GPSInfoIFDPointer";
    public static final String o00O0000 = "NewSubfileType";
    public static final String o00O000o = "InteroperabilityIFDPointer";
    public static final String o00O00O = "CameraSettingsIFDPointer";
    public static final int o00O00OO = 512;
    public static final int o00O00Oo = 0;
    public static final int o00O00o = 2;
    public static final int o00O00o0 = 1;
    public static final int o00O00oO = 3;
    public static final String o00O0O = "DateTimeOriginal";
    public static final int o00O0O0 = 7;
    public static final int o00O0O00 = 6;
    public static final int o00O0O0O = 8;
    public static final short o00O0OO = 2;
    public static final short o00O0OOO = 1;
    public static final short o00O0OOo = 2;
    public static final int o00O0Oo = 1;
    public static final short o00O0Oo0 = 2;
    public static final int o00O0OoO = 65535;
    public static final short o00O0Ooo = 0;
    public static final short o00O0o = 6;
    public static final short o00O0o0 = 3;
    public static final short o00O0o00 = 1;
    public static final short o00O0o0O = 4;
    public static final short o00O0o0o = 5;
    public static final short o00O0oO = 7;
    public static final short o00O0oOO = 8;
    public static final short o00O0oOo = 0;
    public static final short o00O0oo = 2;
    public static final short o00O0oo0 = 1;
    public static final short o00O0ooo = 3;
    public static final short o00OO = 1;
    public static final short o00OO0 = 0;
    public static final short o00OO000 = 5;
    public static final short o00OO00O = 6;
    public static final short o00OO00o = 7;
    public static final short o00OO0O = 2;
    public static final short o00OO0O0 = 1;
    public static final short o00OO0OO = 3;
    public static final short o00OO0o = 5;
    public static final short o00OO0o0 = 4;
    public static final short o00OO0oO = 6;
    public static final short o00OO0oo = 255;
    public static final short o00OOO = 10;
    public static final short o00OOO0 = 3;
    public static final short o00OOO00 = 2;
    public static final short o00OOO0O = 4;
    public static final short o00OOOO = 12;
    public static final short o00OOOO0 = 11;
    public static final short o00OOOOo = 13;
    public static final short o00OOOo = 16;
    public static final short o00OOOo0 = 15;
    public static final short o00OOOoO = 17;
    public static final short o00OOoo = 18;
    public static final short o00OOooO = 19;
    public static final short o00OOooo = 20;
    public static final short o00Oo = 64;
    public static final String o00Oo0 = "DateTimeDigitized";
    public static final short o00Oo00 = 23;
    public static final short o00Oo000 = 22;
    public static final short o00Oo00o = 24;
    public static final short o00Oo0O = 1;
    public static final short o00Oo0O0 = 255;
    public static final short o00Oo0Oo = 4;
    public static final short o00Oo0o = 8;
    public static final short o00Oo0o0 = 6;
    public static final short o00Oo0oO = 16;
    public static final short o00Oo0oo = 24;
    public static final short o00OoO = 4;
    public static final short o00OoO0 = 2;
    public static final short o00OoO00 = 1;
    public static final short o00OoO0o = 3;
    public static final short o00OoOO = 7;
    public static final short o00OoOO0 = 5;
    public static final short o00OoOOO = 8;
    public static final short o00OoOOo = 0;
    public static final short o00OoOo = 2;
    public static final short o00OoOo0 = 1;
    public static final short o00OoOoO = 21;
    public static final short o00OoOoo = 3;
    public static final String o00Ooo = "OffsetTime";
    public static final short o00Ooo0 = 0;
    public static final short o00Ooo00 = 1;
    public static final short o00Ooo0O = 1;
    public static final short o00Ooo0o = 0;
    public static final short o00OooO = 2;
    public static final short o00OooO0 = 1;

    @Deprecated
    public static final int o00OooOO = 0;

    @Deprecated
    public static final int o00OooOo = 1;
    public static final short o00OoooO = 1;
    public static final short o00Ooooo = 0;
    public static final String o00o = "M";
    public static final short o00o0 = 0;
    public static final short o00o00 = 2;
    public static final short o00o000 = 2;
    public static final short o00o0000 = 1;
    public static final short o00o000O = 3;
    public static final short o00o000o = 0;
    public static final short o00o00O0 = 3;
    public static final short o00o00Oo = 4;
    public static final short o00o00o = 1;
    public static final short o00o00o0 = 0;
    public static final short o00o00oO = 2;
    public static final short o00o00oo = 0;
    public static final String o00o0O = "OffsetTimeOriginal";
    public static final short o00o0O0 = 0;
    public static final short o00o0O00 = 0;
    public static final short o00o0O0O = 1;
    public static final short o00o0OO = 0;
    public static final short o00o0OO0 = 2;
    public static final short o00o0OOO = 1;
    public static final short o00o0OOo = 2;
    public static final String o00o0Oo = "N";
    public static final short o00o0Oo0 = 3;
    public static final String o00o0OoO = "S";
    public static final String o00o0Ooo = "E";
    public static final String o00o0o = "A";
    public static final String o00o0o00 = "W";
    public static final short o00o0o0O = 0;
    public static final short o00o0o0o = 1;
    public static final String o00o0oO = "2";
    public static final String o00o0oO0 = "V";
    public static final String o00o0oOO = "3";
    public static final String o00o0oOo = "K";
    public static final String o00o0oo = "N";
    public static final String o00o0oo0 = "M";
    public static final String o00o0ooo = "T";
    public static final int o00oO0 = 1;
    public static final String o00oO000 = "M";
    public static final String o00oO00O = "N";
    public static final short o00oO00o = 0;
    public static final String o00oO0O = "SubSecTimeDigitized";
    public static final int o00oO0O0 = 2;
    public static final String o00oO0o = "SubSecTimeOriginal";
    public static final int o00oOO = 8;
    public static final int o00oOOO0 = 32773;
    public static final int o00oOOOO = 34892;
    public static final short o00oOOo = 2;
    public static final short o00oOo = 1;
    public static final int o00oOo00 = 0;
    public static final int o00oOo0O = 2;
    public static final int o00oOo0o = 6;
    public static final int o00oOoO = 1;
    public static final int o00oOoO0 = 0;
    public static final int o00oOoOO = 0;
    public static final int o00oOoOo = 1;
    public static final String o00oOoo = "ExifIFDPointer";
    public static final int o00oOoo0 = 5000;
    public static final int o00oOooO = 1;
    public static final int o00oo = 12;
    public static final int o00oo0 = 84;
    public static final String o00oo000 = "K";
    public static final String o00oo00O = "FUJIFILMCCD-RAW";
    public static final short o00oo0Oo = 20306;
    public static final short o00oo0o0 = 21330;
    public static final String o00ooO0 = "PENTAX";
    public static final short o00ooO00 = 85;
    public static final int o00ooO0O = 6;
    public static final int o00ooOOo = 4;
    public static final int o00ooOo0 = 4;
    public static final int o00ooOoo = 4;
    public static final String o00ooo = "OffsetTimeDigitized";
    public static final byte o00ooo0O = 47;
    public static final int o00oooo = 10;
    public static final int o00ooooO = 4;
    public static final int o00ooooo = 4;
    public static final int o0O00 = 8;
    public static SimpleDateFormat o0O00000 = null;
    public static final short o0O0000O = 18761;
    public static final short o0O0000o = 19789;
    public static final int o0O000O = 8;
    public static final int o0O000Oo = 2;
    public static final int o0O000o = 5;
    public static final int o0O000o0 = 4;
    public static final int o0O000oo = 7;
    public static final int o0O00O = 12;
    public static final int o0O00O0 = 9;
    public static final int o0O00O0o = 11;
    public static final int o0O00OO = 13;
    public static final int o0O00OOO = 8192;
    public static final OooO0o[] o0O00Ooo;
    public static final OooO0o[] o0O00o;
    public static final short o0O00o0 = 0;
    public static final OooO0o[] o0O00o00;
    public static final OooO0o[] o0O00o0O;
    public static final OooO0o[] o0O00o0o;
    public static final OooO0o o0O00oO0;
    public static final String o0O0O00 = "SensitivityType";
    public static final OooO0o[] o0O0O0O;
    public static final OooO0o[] o0O0O0Oo;
    public static final int o0O0O0o = 1;
    public static final int o0O0O0o0 = 0;
    public static final int o0O0O0oO = 2;
    public static final int o0O0O0oo = 3;
    public static final int o0O0OO = 7;
    public static final int o0O0OO0 = 5;
    public static final int o0O0OO0O = 6;
    public static final int o0O0OOO = 9;
    public static final int o0O0OOO0 = 8;
    public static final OooO0o[][] o0O0OOOo;
    public static final OooO0o[] o0O0OOo;
    public static final HashMap<Integer, OooO0o>[] o0O0OOoO;
    public static final HashMap<String, OooO0o>[] o0O0OOoo;
    public static final byte[] o0O0Oo;
    public static final HashMap<Integer, Integer> o0O0Oo0;
    public static final Charset o0O0Oo0O;
    public static final byte[] o0O0Oo0o;
    public static final byte o0O0OoO = -63;
    public static final byte o0O0OoOo = -62;
    public static final byte o0O0Ooo = -59;
    public static final byte o0O0Ooo0 = -61;
    public static final byte o0O0OooO = -58;
    public static final byte o0O0Oooo = -1;
    public static final int o0O0o = 8;
    public static final byte o0O0o0 = -51;
    public static final byte o0O0o00 = -55;
    public static final byte o0O0o000 = -57;
    public static final byte o0O0o00O = -54;
    public static final byte o0O0o00o = -53;
    public static final byte o0O0o0O = -50;
    public static final byte o0O0o0OO = -49;
    public static final byte o0O0o0Oo = -38;
    public static final byte o0O0o0o = -2;
    public static final byte o0O0o0o0 = -31;
    public static final int o0O0o0oO = 0;
    public static final int o0O0o0oo = 1;
    public static final int o0O0oO = 7;
    public static final int o0O0oO0 = 4;
    public static final int o0O0oO0O = 5;
    public static final int o0O0oO0o = 6;
    public static final int o0O0oOO = 9;
    public static final int o0O0oOO0 = 8;
    public static final int o0O0oOOO = 11;
    public static final int o0O0oOo = 14;
    public static final int o0O0oOo0 = 12;
    public static final Pattern o0O0oOoO;
    public static final Pattern o0O0oOoo;
    public static final Pattern o0O0oo;
    public static final Pattern o0O0oo0;
    public static final int o0O0oo00 = 10;
    public static final int o0O0oo0O = 2;
    public static final OooO0o[] o0O0oo0o;
    public static final String o0O0ooO = "SubfileType";
    public static final int o0O0ooO0 = 19;
    public static final String o0OO00O = "PhotographicSensitivity";
    public static final String o0OOO0o = "SpectralSensitivity";

    @Deprecated
    public static final String o0Oo0oo = "ISOSpeedRatings";
    public static final int o0OoO00O = 10;
    public static final String o0OoO0o = "GPSSatellites";
    public static final String o0OoOo0 = "UserComment";
    public static final int o0OoOoOO = 3;
    public static final int o0OoOoOo = 1;
    public static final HashSet<String> o0OooO0;
    public static final short o0o0Oo = 9;
    public static final OooO0o[] o0oO0O0o;
    public static final short o0oOO = 32;
    public static final int o0oOOo = 6;
    public static final byte o0oOo0O0 = -39;
    public static final int o0ooO = 4;
    public static final int o0ooOO = 7;
    public static final String o0ooOO0 = "ExposureTime";
    public static final String o0ooOOo = "FNumber";
    public static final String o0ooOoO = "ExposureProgram";
    public static final int o0ooOoOO = 6;
    public static final String oOO00O = "ImageProcessingIFDPointer";
    public static final short oOooo0o = 14;
    public static final String oo000o = "SubSecTime";
    public static final int oo00o = 4;
    public static final short oo00oO = 1;
    public static final short oo0O = 0;
    public static final byte oo0OOoo = -64;
    public static final short oo0o0O0 = 1;
    public static final String oo0o0Oo = "OECF";
    public static final short oo0oOO0 = 3;
    public static final int oo0oOOo = 13;
    public static final String ooOO = "RelatedSoundFile";
    public static final int oooOO0 = 3;
    public static final String oooo00o = "GPSDestDistance";
    public boolean OooO;
    public String OooO00o;
    public FileDescriptor OooO0O0;
    public AssetManager.AssetInputStream OooO0OO;
    public int OooO0Oo;
    public final HashMap<String, C3855OooO0Oo>[] OooO0o;
    public boolean OooO0o0;
    public Set<Integer> OooO0oO;
    public ByteOrder OooO0oo;
    public boolean OooOO0;
    public boolean OooOO0O;
    public int OooOO0o;
    public byte[] OooOOO;
    public int OooOOO0;
    public int OooOOOO;
    public int OooOOOo;
    public int OooOOo;
    public int OooOOo0;
    public int OooOOoo;
    public boolean OooOo0;
    public boolean OooOo00;
    public static final String OooOo0O = "ExifInterface";
    public static final boolean OooOo0o = Log.isLoggable(OooOo0O, 3);
    public static final List<Integer> o00O0O0o = Arrays.asList(1, 6, 3, 8);
    public static final List<Integer> o00O0OO0 = Arrays.asList(2, 7, 4, 5);
    public static final int[] o00oOOOo = {8, 8, 8};
    public static final int[] o00oOOo0 = {4};
    public static final int[] o00oOOoO = {8};
    public static final byte o0O0OoO0 = -40;
    public static final byte[] o00oOooo = {-1, o0O0OoO0, -1};
    public static final byte[] o00oo0OO = {102, 116, 121, 112};
    public static final byte[] o00oo0O0 = {109, 105, 102, 49};
    public static final byte[] o00oo0O = {104, 101, 105, 99};
    public static final byte[] o00oo0o = {79, 76, 89, 77, 80, 0};
    public static final byte[] o00oo0oO = {79, 76, 89, 77, 80, 85, 83, 0, 73, 73};
    public static final byte[] o00ooO0o = {-119, 80, 78, 71, Xv.OooOo, 10, 26, 10};
    public static final byte[] o00ooO = {101, 88, 73, 102};
    public static final byte[] o00ooOO0 = {73, 72, 68, 82};
    public static final byte[] o00ooOO = {73, 69, 78, 68};
    public static final byte[] o00ooOo = {82, 73, 70, 70};
    public static final byte[] o00ooOoO = {87, 69, 66, 80};
    public static final byte[] o00ooo00 = {69, 88, 73, 70};
    public static final byte o0O000 = 42;
    public static final byte[] o00ooo0 = {-99, 1, o0O000};
    public static final byte[] o00ooo0o = "VP8X".getBytes(Charset.defaultCharset());
    public static final byte[] o00oooO = "VP8L".getBytes(Charset.defaultCharset());
    public static final byte[] o00oooOO = "VP8 ".getBytes(Charset.defaultCharset());
    public static final byte[] o00oooOo = "ANIM".getBytes(Charset.defaultCharset());
    public static final byte[] o00oooo0 = "ANMF".getBytes(Charset.defaultCharset());
    public static final String[] o0O00Oo = {"", "BYTE", "STRING", "USHORT", "ULONG", "URATIONAL", "SBYTE", "UNDEFINED", "SSHORT", "SLONG", "SRATIONAL", "SINGLE", "DOUBLE", "IFD"};
    public static final int[] o0oO0Ooo = {0, 1, 1, 2, 4, 8, 1, 1, 2, 4, 8, 4, 8, 1};
    public static final byte[] o0O00OoO = {65, 83, 67, 73, 73, 0, 0, 0};

    /* JADX INFO: renamed from: com.ninja.engine.oOoOOo0o$OooO */
    public static class OooO extends OooO0O0 {
        public OooO(InputStream inputStream) throws IOException {
            super(inputStream);
            if (!inputStream.markSupported()) {
                throw new IllegalArgumentException("Cannot create SeekableByteOrderedDataInputStream with stream that does not support mark/reset");
            }
            this.OooOOoo.mark(Integer.MAX_VALUE);
        }

        public void OooO0o0(long j) throws IOException {
            int i = this.OooOo0;
            if (i > j) {
                this.OooOo0 = 0;
                this.OooOOoo.reset();
            } else {
                j -= (long) i;
            }
            OooO0Oo((int) j);
        }

        public OooO(byte[] bArr) throws IOException {
            super(bArr);
            this.OooOOoo.mark(Integer.MAX_VALUE);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oOoOOo0o$OooO0O0 */
    public static class OooO0O0 extends InputStream implements DataInput {
        public final DataInputStream OooOOoo;
        public int OooOo0;
        public ByteOrder OooOo00;
        public byte[] OooOo0O;
        public static final ByteOrder OooOo0o = ByteOrder.LITTLE_ENDIAN;
        public static final ByteOrder OooOo = ByteOrder.BIG_ENDIAN;

        public OooO0O0(InputStream inputStream) throws IOException {
            this(inputStream, ByteOrder.BIG_ENDIAN);
        }

        public int OooO00o() {
            return this.OooOo0;
        }

        public long OooO0O0() throws IOException {
            return ((long) readInt()) & 4294967295L;
        }

        public void OooO0OO(ByteOrder byteOrder) {
            this.OooOo00 = byteOrder;
        }

        public void OooO0Oo(int i) throws IOException {
            int i2 = 0;
            while (i2 < i) {
                int i3 = i - i2;
                int iSkip = (int) this.OooOOoo.skip(i3);
                if (iSkip <= 0) {
                    if (this.OooOo0O == null) {
                        this.OooOo0O = new byte[8192];
                    }
                    iSkip = this.OooOOoo.read(this.OooOo0O, 0, Math.min(8192, i3));
                    if (iSkip == -1) {
                        throw new EOFException("Reached EOF while skipping " + i + " bytes.");
                    }
                }
                i2 += iSkip;
            }
            this.OooOo0 += i2;
        }

        @Override // java.io.InputStream
        public int available() throws IOException {
            return this.OooOOoo.available();
        }

        @Override // java.io.InputStream
        public void mark(int i) {
            throw new UnsupportedOperationException("Mark is currently unsupported");
        }

        @Override // java.io.InputStream
        public int read() throws IOException {
            this.OooOo0++;
            return this.OooOOoo.read();
        }

        @Override // java.io.DataInput
        public boolean readBoolean() throws IOException {
            this.OooOo0++;
            return this.OooOOoo.readBoolean();
        }

        @Override // java.io.DataInput
        public byte readByte() throws IOException {
            this.OooOo0++;
            int i = this.OooOOoo.read();
            if (i >= 0) {
                return (byte) i;
            }
            throw new EOFException();
        }

        @Override // java.io.DataInput
        public char readChar() throws IOException {
            this.OooOo0 += 2;
            return this.OooOOoo.readChar();
        }

        @Override // java.io.DataInput
        public double readDouble() throws IOException {
            return Double.longBitsToDouble(readLong());
        }

        @Override // java.io.DataInput
        public float readFloat() throws IOException {
            return Float.intBitsToFloat(readInt());
        }

        @Override // java.io.DataInput
        public void readFully(byte[] bArr) throws IOException {
            this.OooOo0 += bArr.length;
            this.OooOOoo.readFully(bArr);
        }

        @Override // java.io.DataInput
        public int readInt() throws IOException {
            this.OooOo0 += 4;
            int i = this.OooOOoo.read();
            int i2 = this.OooOOoo.read();
            int i3 = this.OooOOoo.read();
            int i4 = this.OooOOoo.read();
            if ((i | i2 | i3 | i4) < 0) {
                throw new EOFException();
            }
            ByteOrder byteOrder = this.OooOo00;
            if (byteOrder == OooOo0o) {
                return (i4 << 24) + (i3 << 16) + (i2 << 8) + i;
            }
            if (byteOrder == OooOo) {
                return (i << 24) + (i2 << 16) + (i3 << 8) + i4;
            }
            throw new IOException("Invalid byte order: " + this.OooOo00);
        }

        @Override // java.io.DataInput
        public String readLine() throws IOException {
            return null;
        }

        @Override // java.io.DataInput
        public long readLong() throws IOException {
            this.OooOo0 += 8;
            int i = this.OooOOoo.read();
            int i2 = this.OooOOoo.read();
            int i3 = this.OooOOoo.read();
            int i4 = this.OooOOoo.read();
            int i5 = this.OooOOoo.read();
            int i6 = this.OooOOoo.read();
            int i7 = this.OooOOoo.read();
            int i8 = this.OooOOoo.read();
            if ((i | i2 | i3 | i4 | i5 | i6 | i7 | i8) < 0) {
                throw new EOFException();
            }
            ByteOrder byteOrder = this.OooOo00;
            if (byteOrder == OooOo0o) {
                return (((long) i8) << 56) + (((long) i7) << 48) + (((long) i6) << 40) + (((long) i5) << 32) + (((long) i4) << 24) + (((long) i3) << 16) + (((long) i2) << 8) + ((long) i);
            }
            if (byteOrder == OooOo) {
                return (((long) i) << 56) + (((long) i2) << 48) + (((long) i3) << 40) + (((long) i4) << 32) + (((long) i5) << 24) + (((long) i6) << 16) + (((long) i7) << 8) + ((long) i8);
            }
            throw new IOException("Invalid byte order: " + this.OooOo00);
        }

        @Override // java.io.DataInput
        public short readShort() throws IOException {
            this.OooOo0 += 2;
            int i = this.OooOOoo.read();
            int i2 = this.OooOOoo.read();
            if ((i | i2) < 0) {
                throw new EOFException();
            }
            ByteOrder byteOrder = this.OooOo00;
            if (byteOrder == OooOo0o) {
                return (short) ((i2 << 8) + i);
            }
            if (byteOrder == OooOo) {
                return (short) ((i << 8) + i2);
            }
            throw new IOException("Invalid byte order: " + this.OooOo00);
        }

        @Override // java.io.DataInput
        public String readUTF() throws IOException {
            this.OooOo0 += 2;
            return this.OooOOoo.readUTF();
        }

        @Override // java.io.DataInput
        public int readUnsignedByte() throws IOException {
            this.OooOo0++;
            return this.OooOOoo.readUnsignedByte();
        }

        @Override // java.io.DataInput
        public int readUnsignedShort() throws IOException {
            this.OooOo0 += 2;
            int i = this.OooOOoo.read();
            int i2 = this.OooOOoo.read();
            if ((i | i2) < 0) {
                throw new EOFException();
            }
            ByteOrder byteOrder = this.OooOo00;
            if (byteOrder == OooOo0o) {
                return (i2 << 8) + i;
            }
            if (byteOrder == OooOo) {
                return (i << 8) + i2;
            }
            throw new IOException("Invalid byte order: " + this.OooOo00);
        }

        @Override // java.io.InputStream
        public void reset() {
            throw new UnsupportedOperationException("Reset is currently unsupported");
        }

        @Override // java.io.DataInput
        public int skipBytes(int i) throws IOException {
            throw new UnsupportedOperationException("skipBytes is currently unsupported");
        }

        public OooO0O0(InputStream inputStream, ByteOrder byteOrder) throws IOException {
            this.OooOo00 = ByteOrder.BIG_ENDIAN;
            DataInputStream dataInputStream = new DataInputStream(inputStream);
            this.OooOOoo = dataInputStream;
            dataInputStream.mark(0);
            this.OooOo0 = 0;
            this.OooOo00 = byteOrder;
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr, int i, int i2) throws IOException {
            int i3 = this.OooOOoo.read(bArr, i, i2);
            this.OooOo0 += i3;
            return i3;
        }

        @Override // java.io.DataInput
        public void readFully(byte[] bArr, int i, int i2) throws IOException {
            this.OooOo0 += i2;
            this.OooOOoo.readFully(bArr, i, i2);
        }

        public OooO0O0(byte[] bArr) throws IOException {
            this(new ByteArrayInputStream(bArr), ByteOrder.BIG_ENDIAN);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oOoOOo0o$OooO0OO */
    public static class OooO0OO extends FilterOutputStream {
        public final OutputStream OooOOoo;
        public ByteOrder OooOo00;

        public OooO0OO(OutputStream outputStream, ByteOrder byteOrder) {
            super(outputStream);
            this.OooOOoo = outputStream;
            this.OooOo00 = byteOrder;
        }

        public void OooO00o(ByteOrder byteOrder) {
            this.OooOo00 = byteOrder;
        }

        public void OooO0O0(int i) throws IOException {
            this.OooOOoo.write(i);
        }

        public void OooO0OO(int i) throws IOException {
            OutputStream outputStream;
            ByteOrder byteOrder = this.OooOo00;
            if (byteOrder == ByteOrder.LITTLE_ENDIAN) {
                this.OooOOoo.write(i & 255);
                this.OooOOoo.write((i >>> 8) & 255);
                this.OooOOoo.write((i >>> 16) & 255);
                outputStream = this.OooOOoo;
                i >>>= 24;
            } else {
                if (byteOrder != ByteOrder.BIG_ENDIAN) {
                    return;
                }
                this.OooOOoo.write((i >>> 24) & 255);
                this.OooOOoo.write((i >>> 16) & 255);
                this.OooOOoo.write((i >>> 8) & 255);
                outputStream = this.OooOOoo;
            }
            outputStream.write(i & 255);
        }

        public void OooO0Oo(short s) throws IOException {
            OutputStream outputStream;
            int i;
            ByteOrder byteOrder = this.OooOo00;
            if (byteOrder == ByteOrder.LITTLE_ENDIAN) {
                this.OooOOoo.write(s & 255);
                outputStream = this.OooOOoo;
                i = s >>> 8;
            } else {
                if (byteOrder != ByteOrder.BIG_ENDIAN) {
                    return;
                }
                this.OooOOoo.write((s >>> 8) & 255);
                outputStream = this.OooOOoo;
                i = s;
            }
            outputStream.write(i & 255);
        }

        public void OooO0o0(long j) throws IOException {
            OooO0OO((int) j);
        }

        public void OooO0oo(int i) throws IOException {
            OooO0Oo((short) i);
        }

        @Override // java.io.FilterOutputStream, java.io.OutputStream
        public void write(byte[] bArr) throws IOException {
            this.OooOOoo.write(bArr);
        }

        @Override // java.io.FilterOutputStream, java.io.OutputStream
        public void write(byte[] bArr, int i, int i2) throws IOException {
            this.OooOOoo.write(bArr, i, i2);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oOoOOo0o$OooO0Oo, reason: case insensitive filesystem */
    public static class C3855OooO0Oo {
        public static final long OooO0o0 = -1;
        public final int OooO00o;
        public final int OooO0O0;
        public final long OooO0OO;
        public final byte[] OooO0Oo;

        public C3855OooO0Oo(int i, int i2, long j, byte[] bArr) {
            this.OooO00o = i;
            this.OooO0O0 = i2;
            this.OooO0OO = j;
            this.OooO0Oo = bArr;
        }

        public static C3855OooO0Oo OooO(long j, ByteOrder byteOrder) {
            return OooOO0(new long[]{j}, byteOrder);
        }

        public static C3855OooO0Oo OooO00o(String str) {
            if (str.length() == 1 && str.charAt(0) >= '0' && str.charAt(0) <= '1') {
                return new C3855OooO0Oo(1, 1, new byte[]{(byte) (str.charAt(0) - '0')});
            }
            byte[] bytes = str.getBytes(C3854oOoOOo0o.o0O0Oo0O);
            return new C3855OooO0Oo(1, bytes.length, bytes);
        }

        public static C3855OooO0Oo OooO0O0(double d, ByteOrder byteOrder) {
            return OooO0OO(new double[]{d}, byteOrder);
        }

        public static C3855OooO0Oo OooO0OO(double[] dArr, ByteOrder byteOrder) {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[C3854oOoOOo0o.o0oO0Ooo[12] * dArr.length]);
            byteBufferWrap.order(byteOrder);
            for (double d : dArr) {
                byteBufferWrap.putDouble(d);
            }
            return new C3855OooO0Oo(12, dArr.length, byteBufferWrap.array());
        }

        public static C3855OooO0Oo OooO0Oo(int i, ByteOrder byteOrder) {
            return OooO0o0(new int[]{i}, byteOrder);
        }

        public static C3855OooO0Oo OooO0o(C3858OooO0oo c3858OooO0oo, ByteOrder byteOrder) {
            return OooO0oO(new C3858OooO0oo[]{c3858OooO0oo}, byteOrder);
        }

        public static C3855OooO0Oo OooO0o0(int[] iArr, ByteOrder byteOrder) {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[C3854oOoOOo0o.o0oO0Ooo[9] * iArr.length]);
            byteBufferWrap.order(byteOrder);
            for (int i : iArr) {
                byteBufferWrap.putInt(i);
            }
            return new C3855OooO0Oo(9, iArr.length, byteBufferWrap.array());
        }

        public static C3855OooO0Oo OooO0oO(C3858OooO0oo[] c3858OooO0ooArr, ByteOrder byteOrder) {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[C3854oOoOOo0o.o0oO0Ooo[10] * c3858OooO0ooArr.length]);
            byteBufferWrap.order(byteOrder);
            for (C3858OooO0oo c3858OooO0oo : c3858OooO0ooArr) {
                byteBufferWrap.putInt((int) c3858OooO0oo.OooO00o);
                byteBufferWrap.putInt((int) c3858OooO0oo.OooO0O0);
            }
            return new C3855OooO0Oo(10, c3858OooO0ooArr.length, byteBufferWrap.array());
        }

        public static C3855OooO0Oo OooO0oo(String str) {
            byte[] bytes = (str + (char) 0).getBytes(C3854oOoOOo0o.o0O0Oo0O);
            return new C3855OooO0Oo(2, bytes.length, bytes);
        }

        public static C3855OooO0Oo OooOO0(long[] jArr, ByteOrder byteOrder) {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[C3854oOoOOo0o.o0oO0Ooo[4] * jArr.length]);
            byteBufferWrap.order(byteOrder);
            for (long j : jArr) {
                byteBufferWrap.putInt((int) j);
            }
            return new C3855OooO0Oo(4, jArr.length, byteBufferWrap.array());
        }

        public static C3855OooO0Oo OooOO0O(C3858OooO0oo c3858OooO0oo, ByteOrder byteOrder) {
            return OooOO0o(new C3858OooO0oo[]{c3858OooO0oo}, byteOrder);
        }

        public static C3855OooO0Oo OooOO0o(C3858OooO0oo[] c3858OooO0ooArr, ByteOrder byteOrder) {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[C3854oOoOOo0o.o0oO0Ooo[5] * c3858OooO0ooArr.length]);
            byteBufferWrap.order(byteOrder);
            for (C3858OooO0oo c3858OooO0oo : c3858OooO0ooArr) {
                byteBufferWrap.putInt((int) c3858OooO0oo.OooO00o);
                byteBufferWrap.putInt((int) c3858OooO0oo.OooO0O0);
            }
            return new C3855OooO0Oo(5, c3858OooO0ooArr.length, byteBufferWrap.array());
        }

        public static C3855OooO0Oo OooOOO(int[] iArr, ByteOrder byteOrder) {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[C3854oOoOOo0o.o0oO0Ooo[3] * iArr.length]);
            byteBufferWrap.order(byteOrder);
            for (int i : iArr) {
                byteBufferWrap.putShort((short) i);
            }
            return new C3855OooO0Oo(3, iArr.length, byteBufferWrap.array());
        }

        public static C3855OooO0Oo OooOOO0(int i, ByteOrder byteOrder) {
            return OooOOO(new int[]{i}, byteOrder);
        }

        public double OooOOOO(ByteOrder byteOrder) throws Throwable {
            Object objOooOOo = OooOOo(byteOrder);
            if (objOooOOo == null) {
                throw new NumberFormatException("NULL can't be converted to a double value");
            }
            if (objOooOOo instanceof String) {
                return Double.parseDouble((String) objOooOOo);
            }
            if (objOooOOo instanceof long[]) {
                long[] jArr = (long[]) objOooOOo;
                if (jArr.length == 1) {
                    return jArr[0];
                }
                throw new NumberFormatException("There are more than one component");
            }
            if (objOooOOo instanceof int[]) {
                int[] iArr = (int[]) objOooOOo;
                if (iArr.length == 1) {
                    return iArr[0];
                }
                throw new NumberFormatException("There are more than one component");
            }
            if (objOooOOo instanceof double[]) {
                double[] dArr = (double[]) objOooOOo;
                if (dArr.length == 1) {
                    return dArr[0];
                }
                throw new NumberFormatException("There are more than one component");
            }
            if (!(objOooOOo instanceof C3858OooO0oo[])) {
                throw new NumberFormatException("Couldn't find a double value");
            }
            C3858OooO0oo[] c3858OooO0ooArr = (C3858OooO0oo[]) objOooOOo;
            if (c3858OooO0ooArr.length == 1) {
                return c3858OooO0ooArr[0].OooO00o();
            }
            throw new NumberFormatException("There are more than one component");
        }

        public int OooOOOo(ByteOrder byteOrder) throws Throwable {
            Object objOooOOo = OooOOo(byteOrder);
            if (objOooOOo == null) {
                throw new NumberFormatException("NULL can't be converted to a integer value");
            }
            if (objOooOOo instanceof String) {
                return Integer.parseInt((String) objOooOOo);
            }
            if (objOooOOo instanceof long[]) {
                long[] jArr = (long[]) objOooOOo;
                if (jArr.length == 1) {
                    return (int) jArr[0];
                }
                throw new NumberFormatException("There are more than one component");
            }
            if (!(objOooOOo instanceof int[])) {
                throw new NumberFormatException("Couldn't find a integer value");
            }
            int[] iArr = (int[]) objOooOOo;
            if (iArr.length == 1) {
                return iArr[0];
            }
            throw new NumberFormatException("There are more than one component");
        }

        public Object OooOOo(ByteOrder byteOrder) throws Throwable {
            OooO0O0 oooO0O0;
            byte b;
            byte b2;
            int length = 0;
            OooO0O0 oooO0O1 = null;
            try {
                oooO0O0 = new OooO0O0(this.OooO0Oo);
                try {
                    oooO0O0.OooO0OO(byteOrder);
                    switch (this.OooO00o) {
                        case 1:
                        case 6:
                            byte[] bArr = this.OooO0Oo;
                            if (bArr.length != 1 || (b = bArr[0]) < 0 || b > 1) {
                                String str = new String(bArr, C3854oOoOOo0o.o0O0Oo0O);
                                try {
                                    oooO0O0.close();
                                    break;
                                } catch (IOException unused) {
                                }
                                return str;
                            }
                            String str2 = new String(new char[]{(char) (b + 48)});
                            try {
                                oooO0O0.close();
                                break;
                            } catch (IOException unused2) {
                            }
                            return str2;
                        case 2:
                        case 7:
                            if (this.OooO0O0 >= C3854oOoOOo0o.o0O00OoO.length) {
                                int i = 0;
                                while (true) {
                                    byte[] bArr2 = C3854oOoOOo0o.o0O00OoO;
                                    if (i >= bArr2.length) {
                                        length = bArr2.length;
                                    } else if (this.OooO0Oo[i] == bArr2[i]) {
                                        i++;
                                    }
                                }
                            }
                            StringBuilder sb = new StringBuilder();
                            while (length < this.OooO0O0 && (b2 = this.OooO0Oo[length]) != 0) {
                                if (b2 >= 32) {
                                    sb.append((char) b2);
                                } else {
                                    sb.append('?');
                                }
                                length++;
                            }
                            String string = sb.toString();
                            try {
                                oooO0O0.close();
                                break;
                            } catch (IOException unused3) {
                            }
                            return string;
                        case 3:
                            int[] iArr = new int[this.OooO0O0];
                            while (length < this.OooO0O0) {
                                iArr[length] = oooO0O0.readUnsignedShort();
                                length++;
                            }
                            try {
                                oooO0O0.close();
                                break;
                            } catch (IOException unused4) {
                            }
                            return iArr;
                        case 4:
                            long[] jArr = new long[this.OooO0O0];
                            while (length < this.OooO0O0) {
                                jArr[length] = oooO0O0.OooO0O0();
                                length++;
                            }
                            try {
                                oooO0O0.close();
                                break;
                            } catch (IOException unused5) {
                            }
                            return jArr;
                        case 5:
                            C3858OooO0oo[] c3858OooO0ooArr = new C3858OooO0oo[this.OooO0O0];
                            while (length < this.OooO0O0) {
                                c3858OooO0ooArr[length] = new C3858OooO0oo(oooO0O0.OooO0O0(), oooO0O0.OooO0O0());
                                length++;
                            }
                            try {
                                oooO0O0.close();
                                break;
                            } catch (IOException unused6) {
                            }
                            return c3858OooO0ooArr;
                        case 8:
                            int[] iArr2 = new int[this.OooO0O0];
                            while (length < this.OooO0O0) {
                                iArr2[length] = oooO0O0.readShort();
                                length++;
                            }
                            try {
                                oooO0O0.close();
                                break;
                            } catch (IOException unused7) {
                            }
                            return iArr2;
                        case 9:
                            int[] iArr3 = new int[this.OooO0O0];
                            while (length < this.OooO0O0) {
                                iArr3[length] = oooO0O0.readInt();
                                length++;
                            }
                            try {
                                oooO0O0.close();
                                break;
                            } catch (IOException unused8) {
                            }
                            return iArr3;
                        case 10:
                            C3858OooO0oo[] c3858OooO0ooArr2 = new C3858OooO0oo[this.OooO0O0];
                            while (length < this.OooO0O0) {
                                c3858OooO0ooArr2[length] = new C3858OooO0oo(oooO0O0.readInt(), oooO0O0.readInt());
                                length++;
                            }
                            try {
                                oooO0O0.close();
                                break;
                            } catch (IOException unused9) {
                            }
                            return c3858OooO0ooArr2;
                        case 11:
                            double[] dArr = new double[this.OooO0O0];
                            while (length < this.OooO0O0) {
                                dArr[length] = oooO0O0.readFloat();
                                length++;
                            }
                            try {
                                oooO0O0.close();
                                break;
                            } catch (IOException unused10) {
                            }
                            return dArr;
                        case 12:
                            double[] dArr2 = new double[this.OooO0O0];
                            while (length < this.OooO0O0) {
                                dArr2[length] = oooO0O0.readDouble();
                                length++;
                            }
                            try {
                                oooO0O0.close();
                                break;
                            } catch (IOException unused11) {
                            }
                            return dArr2;
                        default:
                            try {
                                oooO0O0.close();
                                break;
                            } catch (IOException unused12) {
                            }
                            return null;
                    }
                } catch (IOException unused13) {
                    if (oooO0O0 != null) {
                        try {
                            oooO0O0.close();
                        } catch (IOException unused14) {
                        }
                    }
                    return null;
                } catch (Throwable th) {
                    th = th;
                    oooO0O1 = oooO0O0;
                    if (oooO0O1 != null) {
                        try {
                            oooO0O1.close();
                        } catch (IOException unused15) {
                        }
                    }
                    throw th;
                }
            } catch (IOException unused16) {
                oooO0O0 = null;
            } catch (Throwable th2) {
                th = th2;
            }
        }

        public String OooOOo0(ByteOrder byteOrder) throws Throwable {
            Object objOooOOo = OooOOo(byteOrder);
            if (objOooOOo == null) {
                return null;
            }
            if (objOooOOo instanceof String) {
                return (String) objOooOOo;
            }
            StringBuilder sb = new StringBuilder();
            int i = 0;
            if (objOooOOo instanceof long[]) {
                long[] jArr = (long[]) objOooOOo;
                while (i < jArr.length) {
                    sb.append(jArr[i]);
                    i++;
                    if (i != jArr.length) {
                        sb.append(",");
                    }
                }
                return sb.toString();
            }
            if (objOooOOo instanceof int[]) {
                int[] iArr = (int[]) objOooOOo;
                while (i < iArr.length) {
                    sb.append(iArr[i]);
                    i++;
                    if (i != iArr.length) {
                        sb.append(",");
                    }
                }
                return sb.toString();
            }
            if (objOooOOo instanceof double[]) {
                double[] dArr = (double[]) objOooOOo;
                while (i < dArr.length) {
                    sb.append(dArr[i]);
                    i++;
                    if (i != dArr.length) {
                        sb.append(",");
                    }
                }
                return sb.toString();
            }
            if (!(objOooOOo instanceof C3858OooO0oo[])) {
                return null;
            }
            C3858OooO0oo[] c3858OooO0ooArr = (C3858OooO0oo[]) objOooOOo;
            while (i < c3858OooO0ooArr.length) {
                sb.append(c3858OooO0ooArr[i].OooO00o);
                sb.append('/');
                sb.append(c3858OooO0ooArr[i].OooO0O0);
                i++;
                if (i != c3858OooO0ooArr.length) {
                    sb.append(",");
                }
            }
            return sb.toString();
        }

        public int OooOOoo() {
            return C3854oOoOOo0o.o0oO0Ooo[this.OooO00o] * this.OooO0O0;
        }

        public String toString() {
            return C5333v7.OooO0OO + C3854oOoOOo0o.o0O00Oo[this.OooO00o] + ", data length:" + this.OooO0Oo.length + C5333v7.OooO0Oo;
        }

        public C3855OooO0Oo(int i, int i2, byte[] bArr) {
            this(i, i2, -1L, bArr);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oOoOOo0o$OooO0o */
    public static class OooO0o {
        public final int OooO00o;
        public final String OooO0O0;
        public final int OooO0OO;
        public final int OooO0Oo;

        public OooO0o(String str, int i, int i2) {
            this.OooO0O0 = str;
            this.OooO00o = i;
            this.OooO0OO = i2;
            this.OooO0Oo = -1;
        }

        public boolean OooO00o(int i) {
            int i2;
            int i3 = this.OooO0OO;
            if (i3 == 7 || i == 7 || i3 == i || (i2 = this.OooO0Oo) == i) {
                return true;
            }
            if ((i3 == 4 || i2 == 4) && i == 3) {
                return true;
            }
            if ((i3 == 9 || i2 == 9) && i == 8) {
                return true;
            }
            return (i3 == 12 || i2 == 12) && i == 11;
        }

        public OooO0o(String str, int i, int i2, int i3) {
            this.OooO0O0 = str;
            this.OooO00o = i;
            this.OooO0OO = i2;
            this.OooO0Oo = i3;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oOoOOo0o$OooO0o0, reason: case insensitive filesystem */
    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY})
    @Retention(RetentionPolicy.SOURCE)
    public @interface InterfaceC3856OooO0o0 {
    }

    /* JADX INFO: renamed from: com.ninja.engine.oOoOOo0o$OooO0oO, reason: case insensitive filesystem */
    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY})
    @Retention(RetentionPolicy.SOURCE)
    public @interface InterfaceC3857OooO0oO {
    }

    /* JADX INFO: renamed from: com.ninja.engine.oOoOOo0o$OooO0oo, reason: case insensitive filesystem */
    public static class C3858OooO0oo {
        public final long OooO00o;
        public final long OooO0O0;

        public C3858OooO0oo(double d) {
            this((long) (d * 10000.0d), 10000L);
        }

        public double OooO00o() {
            return this.OooO00o / this.OooO0O0;
        }

        public String toString() {
            return this.OooO00o + "/" + this.OooO0O0;
        }

        public C3858OooO0oo(long j, long j2) {
            if (j2 == 0) {
                this.OooO00o = 0L;
                this.OooO0O0 = 1L;
            } else {
                this.OooO00o = j;
                this.OooO0O0 = j2;
            }
        }
    }

    static {
        OooO0o[] oooO0oArr = {new OooO0o(o00O0000, C4315oo0o0O0o.OooOO0o, 4), new OooO0o(o0O0ooO, 255, 4), new OooO0o(OooOo, 256, 3, 4), new OooO0o(OooOoO0, 257, 3, 4), new OooO0o(OooOoO, 258, 3), new OooO0o(OooOoOO, 259, 3), new OooO0o(OooOoo0, 262, 3), new OooO0o(o000oOoO, C2788o0Oo0O00.OooOoOO, 2), new OooO0o(OoooOOO, 271, 2), new OooO0o(OoooOOo, 272, 2), new OooO0o(Oooo0OO, 273, 3, 4), new OooO0o(OooOoo, C3475oOO00Oo0.OooOOO, 3), new OooO0o(OooOooO, 277, 3), new OooO0o(Oooo0o0, 278, 3, 4), new OooO0o(Oooo0o, 279, 3, 4), new OooO0o(Oooo00o, 282, 5), new OooO0o(Oooo0, 283, 5), new OooO0o(OooOooo, 284, 3), new OooO0o(Oooo0O0, 296, 3), new OooO0o(Oooo, 301, 3), new OooO0o(OoooOo0, 305, 2), new OooO0o(OoooOO0, 306, 2), new OooO0o(OoooOoO, 315, 2), new OooO0o(OoooO00, InterfaceC1967kC.OooO00o.OooOOoo, 5), new OooO0o(OoooO0, 319, 5), new OooO0o(o00O00, 330, 4), new OooO0o(Oooo0oO, C4638ooOoO0o.OooOO0, 4), new OooO0o(Oooo0oo, 514, 4), new OooO0o(OoooO0O, 529, 5), new OooO0o(Oooo000, 530, 3), new OooO0o(Oooo00O, 531, 3), new OooO0o(OoooO, 532, 5), new OooO0o(OoooOoo, 33432, 2), new OooO0o(o00oOoo, 34665, 4), new OooO0o(o00O000, 34853, 4), new OooO0o(o000ooo, 4, 4), new OooO0o(o000ooOO, 5, 4), new OooO0o(o000ooO, 6, 4), new OooO0o(o000ooo0, 7, 4), new OooO0o(o000oooO, 23, 3), new OooO0o(o000oooo, 46, 7), new OooO0o(o00, InterfaceC1967kC.InterfaceC1971OooO0oo.OooOO0, 1)};
        o0O00Ooo = oooO0oArr;
        OooO0o[] oooO0oArr2 = {new OooO0o(o0ooOO0, 33434, 5), new OooO0o(o0ooOOo, 33437, 5), new OooO0o(o0ooOoO, 34850, 3), new OooO0o(o0OOO0o, 34852, 2), new OooO0o(o0OO00O, 34855, 3), new OooO0o(oo0o0Oo, 34856, 7), new OooO0o(o0O0O00, 34864, 3), new OooO0o(o000OOo, 34865, 4), new OooO0o(o000000, 34866, 4), new OooO0o(o000000O, 34867, 4), new OooO0o(o000000o, 34868, 4), new OooO0o(o00000, 34869, 4), new OooO0o(Ooooo00, 36864, 2), new OooO0o(o00O0O, 36867, 2), new OooO0o(o00Oo0, 36868, 2), new OooO0o(o00Ooo, 36880, 2), new OooO0o(o00o0O, 36881, 2), new OooO0o(o00ooo, 36882, 2), new OooO0o(Oooooo, 37121, 7), new OooO0o(OoooooO, 37122, 5), new OooO0o(o00000O0, 37377, 10), new OooO0o(o00000O, 37378, 5), new OooO0o(o00000OO, 37379, 10), new OooO0o(o00000Oo, 37380, 10), new OooO0o(o00000o0, 37381, 5), new OooO0o(o0000Ooo, 37382, 5), new OooO0o(o00000oO, 37383, 3), new OooO0o(o00000oo, 37384, 3), new OooO0o(o0000, 37385, 3), new OooO0o(o0000oo, 37386, 5), new OooO0o(o0000O00, 37396, 3), new OooO0o(Ooooooo, 37500, 7), new OooO0o(o0OoOo0, 37510, 7), new OooO0o(oo000o, 37520, 2), new OooO0o(o00oO0o, 37521, 2), new OooO0o(o00oO0O, 37522, 2), new OooO0o(Ooooo0o, 40960, 7), new OooO0o(OooooO0, 40961, 3), new OooO0o(OooooOo, 40962, 3, 4), new OooO0o(Oooooo0, 40963, 3, 4), new OooO0o(ooOO, 40964, 2), new OooO0o(o00O000o, 40965, 4), new OooO0o(o0000oO, 41483, 5), new OooO0o(o0000O0, 41484, 7), new OooO0o(o0000O0O, 41486, 5), new OooO0o(o000OO, 41487, 5), new OooO0o(o0000O, 41488, 3), new OooO0o(o0000OO0, 41492, 3), new OooO0o(o0000OO, 41493, 5), new OooO0o(o0000OOO, 41495, 3), new OooO0o(o0000OOo, 41728, 7), new OooO0o(o0000Oo0, 41729, 7), new OooO0o(o0000Oo, 41730, 7), new OooO0o(o0000OoO, 41985, 3), new OooO0o(o0000o0, 41986, 3), new OooO0o(o0000o0O, 41987, 3), new OooO0o(o0000o0o, 41988, 5), new OooO0o(o0000o, 41989, 3), new OooO0o(o0000oO0, 41990, 3), new OooO0o(o0000oOO, 41991, 3), new OooO0o(o0000oOo, 41992, 3), new OooO0o(o0000oo0, 41993, 3), new OooO0o(o0000ooO, 41994, 3), new OooO0o(o000, 41995, 7), new OooO0o(o000O000, 41996, 3), new OooO0o(o000OoO, 42016, 2), new OooO0o("CameraOwnerName", 42032, 2), new OooO0o(o000O0O, 42033, 2), new OooO0o(o000Oo0, 42034, 5), new OooO0o(o000O00, 42035, 2), new OooO0o(o000O00O, 42036, 2), new OooO0o(OooooOO, 42240, 5), new OooO0o(o000oo00, 50706, 1), new OooO0o(o000oo0, 50720, 3, 4)};
        o0O00o00 = oooO0oArr2;
        OooO0o[] oooO0oArr3 = {new OooO0o(o000O0Oo, 0, 1), new OooO0o(o000OO0O, 1, 2), new OooO0o(o000O0O0, 2, 5, 10), new OooO0o(o000O0o0, 3, 2), new OooO0o(o000O0oO, 4, 5, 10), new OooO0o(o000O0oo, 5, 1), new OooO0o(o000O, 6, 5), new OooO0o(o000OO00, 7, 5), new OooO0o(o0OoO0o, 8, 2), new OooO0o(o000OO0o, 9, 2), new OooO0o(o000OOO, 10, 2), new OooO0o(o000OOo0, 11, 5), new OooO0o(o000OOoO, 12, 2), new OooO0o(o000Oo00, 13, 5), new OooO0o(o000Oo0O, 14, 2), new OooO0o(o000Oo0o, 15, 5), new OooO0o(o000Oo, 16, 2), new OooO0o(o000OoOO, 17, 5), new OooO0o(o000OoOo, 18, 2), new OooO0o(o000Ooo0, 19, 2), new OooO0o(o000OooO, 20, 5), new OooO0o(o000Oooo, 21, 2), new OooO0o(o000o000, 22, 5), new OooO0o(o000o00, 23, 2), new OooO0o(o000o00O, 24, 5), new OooO0o(o000o00o, 25, 2), new OooO0o(oooo00o, 26, 5), new OooO0o(o000o0O0, 27, 7), new OooO0o(o000o0O, 28, 7), new OooO0o(o000o0OO, 29, 2), new OooO0o(o000o0Oo, 30, 3), new OooO0o(o000o0o0, 31, 5)};
        o0O00o0O = oooO0oArr3;
        OooO0o[] oooO0oArr4 = {new OooO0o(o000o0o, 1, 2)};
        o0O00o0o = oooO0oArr4;
        OooO0o[] oooO0oArr5 = {new OooO0o(o00O0000, C4315oo0o0O0o.OooOO0o, 4), new OooO0o(o0O0ooO, 255, 4), new OooO0o(o000o0oo, 256, 3, 4), new OooO0o(o000o0oO, 257, 3, 4), new OooO0o(OooOoO, 258, 3), new OooO0o(OooOoOO, 259, 3), new OooO0o(OooOoo0, 262, 3), new OooO0o(o000oOoO, C2788o0Oo0O00.OooOoOO, 2), new OooO0o(OoooOOO, 271, 2), new OooO0o(OoooOOo, 272, 2), new OooO0o(Oooo0OO, 273, 3, 4), new OooO0o(o000oOoo, C3475oOO00Oo0.OooOOO, 3), new OooO0o(OooOooO, 277, 3), new OooO0o(Oooo0o0, 278, 3, 4), new OooO0o(Oooo0o, 279, 3, 4), new OooO0o(Oooo00o, 282, 5), new OooO0o(Oooo0, 283, 5), new OooO0o(OooOooo, 284, 3), new OooO0o(Oooo0O0, 296, 3), new OooO0o(Oooo, 301, 3), new OooO0o(OoooOo0, 305, 2), new OooO0o(OoooOO0, 306, 2), new OooO0o(OoooOoO, 315, 2), new OooO0o(OoooO00, InterfaceC1967kC.OooO00o.OooOOoo, 5), new OooO0o(OoooO0, 319, 5), new OooO0o(o00O00, 330, 4), new OooO0o(Oooo0oO, C4638ooOoO0o.OooOO0, 4), new OooO0o(Oooo0oo, 514, 4), new OooO0o(OoooO0O, 529, 5), new OooO0o(Oooo000, 530, 3), new OooO0o(Oooo00O, 531, 3), new OooO0o(OoooO, 532, 5), new OooO0o(OoooOoo, 33432, 2), new OooO0o(o00oOoo, 34665, 4), new OooO0o(o00O000, 34853, 4), new OooO0o(o000oo00, 50706, 1), new OooO0o(o000oo0, 50720, 3, 4)};
        o0O00o = oooO0oArr5;
        o0O00oO0 = new OooO0o(Oooo0OO, 273, 3);
        OooO0o[] oooO0oArr6 = {new OooO0o(o000oo0O, 256, 7), new OooO0o(o00O00O, 8224, 4), new OooO0o(oOO00O, 8256, 4)};
        o0O0O0O = oooO0oArr6;
        OooO0o[] oooO0oArr7 = {new OooO0o(o000oo0o, 257, 4), new OooO0o(o000oo, 258, 4)};
        o0oO0O0o = oooO0oArr7;
        OooO0o[] oooO0oArr8 = {new OooO0o(o000ooO0, 4371, 3)};
        o0O0oo0o = oooO0oArr8;
        OooO0o[] oooO0oArr9 = {new OooO0o(OooooO0, 55, 3)};
        o0O0O0Oo = oooO0oArr9;
        OooO0o[][] oooO0oArr10 = {oooO0oArr, oooO0oArr2, oooO0oArr3, oooO0oArr4, oooO0oArr5, oooO0oArr, oooO0oArr6, oooO0oArr7, oooO0oArr8, oooO0oArr9};
        o0O0OOOo = oooO0oArr10;
        o0O0OOo = new OooO0o[]{new OooO0o(o00O00, 330, 4), new OooO0o(o00oOoo, 34665, 4), new OooO0o(o00O000, 34853, 4), new OooO0o(o00O000o, 40965, 4), new OooO0o(o00O00O, 8224, 1), new OooO0o(oOO00O, 8256, 1)};
        o0O0OOoO = new HashMap[oooO0oArr10.length];
        o0O0OOoo = new HashMap[oooO0oArr10.length];
        o0OooO0 = new HashSet<>(Arrays.asList(o0ooOOo, o0000o0o, o0ooOO0, o0000Ooo, o000OO00));
        o0O0Oo0 = new HashMap<>();
        Charset charsetForName = Charset.forName("US-ASCII");
        o0O0Oo0O = charsetForName;
        o0O0Oo0o = C3475oOO00Oo0.OooO0oo.getBytes(charsetForName);
        o0O0Oo = "http://ns.adobe.com/xap/1.0/\u0000".getBytes(charsetForName);
        Locale locale = Locale.US;
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy:MM:dd HH:mm:ss", locale);
        o0 = simpleDateFormat;
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
        SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", locale);
        o0O00000 = simpleDateFormat2;
        simpleDateFormat2.setTimeZone(TimeZone.getTimeZone("UTC"));
        int i = 0;
        while (true) {
            OooO0o[][] oooO0oArr11 = o0O0OOOo;
            if (i >= oooO0oArr11.length) {
                HashMap<Integer, Integer> map = o0O0Oo0;
                OooO0o[] oooO0oArr12 = o0O0OOo;
                map.put(Integer.valueOf(oooO0oArr12[0].OooO00o), 5);
                map.put(Integer.valueOf(oooO0oArr12[1].OooO00o), 1);
                map.put(Integer.valueOf(oooO0oArr12[2].OooO00o), 2);
                map.put(Integer.valueOf(oooO0oArr12[3].OooO00o), 3);
                map.put(Integer.valueOf(oooO0oArr12[4].OooO00o), 7);
                map.put(Integer.valueOf(oooO0oArr12[5].OooO00o), 8);
                o0O0oOoO = Pattern.compile(".*[1-9].*");
                o0O0oOoo = Pattern.compile("^(\\d{2}):(\\d{2}):(\\d{2})$");
                o0O0oo0 = Pattern.compile("^(\\d{4}):(\\d{2}):(\\d{2})\\s(\\d{2}):(\\d{2}):(\\d{2})$");
                o0O0oo = Pattern.compile("^(\\d{4})-(\\d{2})-(\\d{2})\\s(\\d{2}):(\\d{2}):(\\d{2})$");
                return;
            }
            o0O0OOoO[i] = new HashMap<>();
            o0O0OOoo[i] = new HashMap<>();
            for (OooO0o oooO0o : oooO0oArr11[i]) {
                o0O0OOoO[i].put(Integer.valueOf(oooO0o.OooO00o), oooO0o);
                o0O0OOoo[i].put(oooO0o.OooO0O0, oooO0o);
            }
            i++;
        }
    }

    public C3854oOoOOo0o(@InterfaceC1485da File file) throws Throwable {
        OooO0o[][] oooO0oArr = o0O0OOOo;
        this.OooO0o = new HashMap[oooO0oArr.length];
        this.OooO0oO = new HashSet(oooO0oArr.length);
        this.OooO0oo = ByteOrder.BIG_ENDIAN;
        if (file == null) {
            throw new NullPointerException("file cannot be null");
        }
        Oooo0oo(file.getAbsolutePath());
    }

    public static double OooO0OO(String str, String str2) {
        try {
            String[] strArrSplit = str.split(",", -1);
            String[] strArrSplit2 = strArrSplit[0].split("/", -1);
            double d = Double.parseDouble(strArrSplit2[0].trim()) / Double.parseDouble(strArrSplit2[1].trim());
            String[] strArrSplit3 = strArrSplit[1].split("/", -1);
            double d2 = Double.parseDouble(strArrSplit3[0].trim()) / Double.parseDouble(strArrSplit3[1].trim());
            String[] strArrSplit4 = strArrSplit[2].split("/", -1);
            double d3 = d + (d2 / 60.0d) + ((Double.parseDouble(strArrSplit4[0].trim()) / Double.parseDouble(strArrSplit4[1].trim())) / 3600.0d);
            if (!str2.equals(o00o0OoO) && !str2.equals(o00o0o00)) {
                if (!str2.equals("N") && !str2.equals(o00o0Ooo)) {
                    throw new IllegalArgumentException();
                }
                return d3;
            }
            return -d3;
        } catch (ArrayIndexOutOfBoundsException | NumberFormatException unused) {
            throw new IllegalArgumentException();
        }
    }

    public static boolean Oooo(BufferedInputStream bufferedInputStream) throws IOException {
        byte[] bArr = o0O0Oo0o;
        bufferedInputStream.mark(bArr.length);
        byte[] bArr2 = new byte[bArr.length];
        bufferedInputStream.read(bArr2);
        bufferedInputStream.reset();
        int i = 0;
        while (true) {
            byte[] bArr3 = o0O0Oo0o;
            if (i >= bArr3.length) {
                return true;
            }
            if (bArr2[i] != bArr3[i]) {
                return false;
            }
            i++;
        }
    }

    public static Pair<Integer, Integer> Oooo0O0(String str) {
        if (str.contains(",")) {
            String[] strArrSplit = str.split(",", -1);
            Pair<Integer, Integer> pairOooo0O0 = Oooo0O0(strArrSplit[0]);
            if (((Integer) pairOooo0O0.first).intValue() == 2) {
                return pairOooo0O0;
            }
            for (int i = 1; i < strArrSplit.length; i++) {
                Pair<Integer, Integer> pairOooo0O1 = Oooo0O0(strArrSplit[i]);
                int iIntValue = (((Integer) pairOooo0O1.first).equals(pairOooo0O0.first) || ((Integer) pairOooo0O1.second).equals(pairOooo0O0.first)) ? ((Integer) pairOooo0O0.first).intValue() : -1;
                int iIntValue2 = (((Integer) pairOooo0O0.second).intValue() == -1 || !(((Integer) pairOooo0O1.first).equals(pairOooo0O0.second) || ((Integer) pairOooo0O1.second).equals(pairOooo0O0.second))) ? -1 : ((Integer) pairOooo0O0.second).intValue();
                if (iIntValue == -1 && iIntValue2 == -1) {
                    return new Pair<>(2, -1);
                }
                if (iIntValue == -1) {
                    pairOooo0O0 = new Pair<>(Integer.valueOf(iIntValue2), -1);
                } else if (iIntValue2 == -1) {
                    pairOooo0O0 = new Pair<>(Integer.valueOf(iIntValue), -1);
                }
            }
            return pairOooo0O0;
        }
        if (!str.contains("/")) {
            try {
                try {
                    long j = Long.parseLong(str);
                    if (j < 0 || j > 65535) {
                        return j < 0 ? new Pair<>(9, -1) : new Pair<>(4, -1);
                    }
                    return new Pair<>(3, 4);
                } catch (NumberFormatException unused) {
                    return new Pair<>(2, -1);
                }
            } catch (NumberFormatException unused2) {
                Double.parseDouble(str);
                return new Pair<>(12, -1);
            }
        }
        String[] strArrSplit2 = str.split("/", -1);
        if (strArrSplit2.length == 2) {
            try {
                long j2 = (long) Double.parseDouble(strArrSplit2[0]);
                long j3 = (long) Double.parseDouble(strArrSplit2[1]);
                if (j2 >= 0 && j3 >= 0) {
                    if (j2 <= 2147483647L && j3 <= 2147483647L) {
                        return new Pair<>(10, 5);
                    }
                    return new Pair<>(5, -1);
                }
                return new Pair<>(10, -1);
            } catch (NumberFormatException unused3) {
            }
        }
        return new Pair<>(2, -1);
    }

    public static boolean OoooO0O(byte[] bArr) throws IOException {
        int i = 0;
        while (true) {
            byte[] bArr2 = o00oOooo;
            if (i >= bArr2.length) {
                return true;
            }
            if (bArr[i] != bArr2[i]) {
                return false;
            }
            i++;
        }
    }

    public static boolean OoooOOo(FileDescriptor fileDescriptor) {
        try {
            C3859oOoOOoO0.OooO00o.OooO0OO(fileDescriptor, 0L, OsConstants.SEEK_CUR);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    public static boolean OoooOoO(int i) {
        return i == 4 || i == 13 || i == 14;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static boolean OoooOoo(@InterfaceC1485da String str) {
        if (str == null) {
            throw new NullPointerException("mimeType shouldn't be null");
        }
        String lowerCase = str.toLowerCase(Locale.ROOT);
        lowerCase.hashCode();
        byte b = -1;
        switch (lowerCase.hashCode()) {
            case -1875291391:
                if (lowerCase.equals("image/x-fuji-raf")) {
                    b = 0;
                }
                break;
            case -1635437028:
                if (lowerCase.equals("image/x-samsung-srw")) {
                    b = 1;
                }
                break;
            case -1594371159:
                if (lowerCase.equals("image/x-sony-arw")) {
                    b = 2;
                }
                break;
            case -1487464693:
                if (lowerCase.equals("image/heic")) {
                    b = 3;
                }
                break;
            case -1487464690:
                if (lowerCase.equals("image/heif")) {
                    b = 4;
                }
                break;
            case -1487394660:
                if (lowerCase.equals("image/jpeg")) {
                    b = 5;
                }
                break;
            case -1487018032:
                if (lowerCase.equals("image/webp")) {
                    b = 6;
                }
                break;
            case -1423313290:
                if (lowerCase.equals("image/x-adobe-dng")) {
                    b = 7;
                }
                break;
            case -985160897:
                if (lowerCase.equals("image/x-panasonic-rw2")) {
                    b = 8;
                }
                break;
            case -879258763:
                if (lowerCase.equals("image/png")) {
                    b = 9;
                }
                break;
            case -332763809:
                if (lowerCase.equals("image/x-pentax-pef")) {
                    b = 10;
                }
                break;
            case 1378106698:
                if (lowerCase.equals("image/x-olympus-orf")) {
                    b = 11;
                }
                break;
            case 2099152104:
                if (lowerCase.equals("image/x-nikon-nef")) {
                    b = 12;
                }
                break;
            case 2099152524:
                if (lowerCase.equals("image/x-nikon-nrw")) {
                    b = Xv.OooOo;
                }
                break;
            case 2111234748:
                if (lowerCase.equals("image/x-canon-cr2")) {
                    b = 14;
                }
                break;
        }
        switch (b) {
            case 0:
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
                return true;
            default:
                return false;
        }
    }

    public static Long OooooOo(@InterfaceC0711Ka String str, @InterfaceC0711Ka String str2, @InterfaceC0711Ka String str3) {
        if (str != null && o0O0oOoO.matcher(str).matches()) {
            ParsePosition parsePosition = new ParsePosition(0);
            try {
                Date date = o0.parse(str, parsePosition);
                if (date == null && (date = o0O00000.parse(str, parsePosition)) == null) {
                    return null;
                }
                long time = date.getTime();
                if (str3 != null) {
                    int i = 1;
                    String strSubstring = str3.substring(0, 1);
                    int i2 = Integer.parseInt(str3.substring(1, 3));
                    int i3 = Integer.parseInt(str3.substring(4, 6));
                    if ((C2676o0O0oo00.Oooo0o.equals(strSubstring) || "-".equals(strSubstring)) && ":".equals(str3.substring(3, 4)) && i2 <= 14) {
                        int i4 = ((i2 * 60) + i3) * 60000;
                        if (!"-".equals(strSubstring)) {
                            i = -1;
                        }
                        time += (long) (i4 * i);
                    }
                }
                if (str2 != null) {
                    time += C3859oOoOOoO0.OooO0oO(str2);
                }
                return Long.valueOf(time);
            } catch (IllegalArgumentException unused) {
            }
        }
        return null;
    }

    public static boolean oo0o0Oo(int i) {
        return (i == 4 || i == 9 || i == 13 || i == 14) ? false : true;
    }

    @InterfaceC0711Ka
    public String OooO(@InterfaceC1485da String str) {
        if (str == null) {
            throw new NullPointerException("tag shouldn't be null");
        }
        C3855OooO0Oo c3855OooO0OoOooOOo0 = OooOOo0(str);
        if (c3855OooO0OoOooOOo0 != null) {
            if (!o0OooO0.contains(str)) {
                return c3855OooO0OoOooOOo0.OooOOo0(this.OooO0oo);
            }
            if (str.equals(o000OO00)) {
                int i = c3855OooO0OoOooOOo0.OooO00o;
                if (i != 5 && i != 10) {
                    StringBuilder sb = new StringBuilder();
                    sb.append("GPS Timestamp format is not rational. format=");
                    sb.append(c3855OooO0OoOooOOo0.OooO00o);
                    return null;
                }
                C3858OooO0oo[] c3858OooO0ooArr = (C3858OooO0oo[]) c3855OooO0OoOooOOo0.OooOOo(this.OooO0oo);
                if (c3858OooO0ooArr == null || c3858OooO0ooArr.length != 3) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("Invalid GPS Timestamp array. array=");
                    sb2.append(Arrays.toString(c3858OooO0ooArr));
                    return null;
                }
                C3858OooO0oo c3858OooO0oo = c3858OooO0ooArr[0];
                Integer numValueOf = Integer.valueOf((int) (c3858OooO0oo.OooO00o / c3858OooO0oo.OooO0O0));
                C3858OooO0oo c3858OooO0oo2 = c3858OooO0ooArr[1];
                Integer numValueOf2 = Integer.valueOf((int) (c3858OooO0oo2.OooO00o / c3858OooO0oo2.OooO0O0));
                C3858OooO0oo c3858OooO0oo3 = c3858OooO0ooArr[2];
                return String.format("%02d:%02d:%02d", numValueOf, numValueOf2, Integer.valueOf((int) (c3858OooO0oo3.OooO00o / c3858OooO0oo3.OooO0O0)));
            }
            try {
                return Double.toString(c3855OooO0OoOooOOo0.OooOOOO(this.OooO0oo));
            } catch (NumberFormatException unused) {
            }
        }
        return null;
    }

    public final void OooO00o() {
        String strOooO = OooO(o00O0O);
        if (strOooO != null && OooO(OoooOO0) == null) {
            this.OooO0o[0].put(OoooOO0, C3855OooO0Oo.OooO0oo(strOooO));
        }
        if (OooO(OooOo) == null) {
            this.OooO0o[0].put(OooOo, C3855OooO0Oo.OooO(0L, this.OooO0oo));
        }
        if (OooO(OooOoO0) == null) {
            this.OooO0o[0].put(OooOoO0, C3855OooO0Oo.OooO(0L, this.OooO0oo));
        }
        if (OooO(OooOoo) == null) {
            this.OooO0o[0].put(OooOoo, C3855OooO0Oo.OooO(0L, this.OooO0oo));
        }
        if (OooO(o00000oo) == null) {
            this.OooO0o[1].put(o00000oo, C3855OooO0Oo.OooO(0L, this.OooO0oo));
        }
    }

    public final String OooO0O0(double d) {
        long j = (long) d;
        double d2 = d - j;
        long j2 = (long) (d2 * 60.0d);
        return j + "/1," + j2 + "/1," + Math.round((d2 - (j2 / 60.0d)) * 3600.0d * 1.0E7d) + "/10000000";
    }

    public final void OooO0Oo(OooO0O0 oooO0O0, OooO0OO oooO0OO, byte[] bArr, byte[] bArr2) throws IOException {
        String str;
        while (true) {
            byte[] bArr3 = new byte[4];
            if (oooO0O0.read(bArr3) != 4) {
                StringBuilder sb = new StringBuilder();
                sb.append("Encountered invalid length while copying WebP chunks up tochunk type ");
                Charset charset = o0O0Oo0O;
                sb.append(new String(bArr, charset));
                if (bArr2 == null) {
                    str = "";
                } else {
                    str = " or " + new String(bArr2, charset);
                }
                sb.append(str);
                throw new IOException(sb.toString());
            }
            OooO0o0(oooO0O0, oooO0OO, bArr3);
            if (Arrays.equals(bArr3, bArr)) {
                return;
            }
            if (bArr2 != null && Arrays.equals(bArr3, bArr2)) {
                return;
            }
        }
    }

    public void OooO0o() {
        int i = 1;
        switch (OooOO0o(OooOoo, 1)) {
            case 1:
                i = 2;
                break;
            case 2:
                break;
            case 3:
                i = 4;
                break;
            case 4:
                i = 3;
                break;
            case 5:
                i = 6;
                break;
            case 6:
                i = 5;
                break;
            case 7:
                i = 8;
                break;
            case 8:
                i = 7;
                break;
            default:
                i = 0;
                break;
        }
        o0ooOOo(OooOoo, Integer.toString(i));
    }

    public final void OooO0o0(OooO0O0 oooO0O0, OooO0OO oooO0OO, byte[] bArr) throws IOException {
        int i = oooO0O0.readInt();
        oooO0OO.write(bArr);
        oooO0OO.OooO0OO(i);
        if (i % 2 == 1) {
            i++;
        }
        C3859oOoOOoO0.OooO0o(oooO0O0, oooO0OO, i);
    }

    public void OooO0oO() {
        int i = 1;
        switch (OooOO0o(OooOoo, 1)) {
            case 1:
                i = 4;
                break;
            case 2:
                i = 3;
                break;
            case 3:
                i = 2;
                break;
            case 4:
                break;
            case 5:
                i = 8;
                break;
            case 6:
                i = 7;
                break;
            case 7:
                i = 6;
                break;
            case 8:
                i = 5;
                break;
            default:
                i = 0;
                break;
        }
        o0ooOOo(OooOoo, Integer.toString(i));
    }

    public double OooO0oo(double d) {
        double dOooOO0O = OooOO0O(o000O, -1.0d);
        int iOooOO0o = OooOO0o(o000O0oo, -1);
        if (dOooOO0O < 0.0d || iOooOO0o < 0) {
            return d;
        }
        return dOooOO0O * ((double) (iOooOO0o != 1 ? 1 : -1));
    }

    @InterfaceC0711Ka
    public byte[] OooOO0(@InterfaceC1485da String str) {
        if (str == null) {
            throw new NullPointerException("tag shouldn't be null");
        }
        C3855OooO0Oo c3855OooO0OoOooOOo0 = OooOOo0(str);
        if (c3855OooO0OoOooOOo0 != null) {
            return c3855OooO0OoOooOOo0.OooO0Oo;
        }
        return null;
    }

    public double OooOO0O(@InterfaceC1485da String str, double d) {
        if (str == null) {
            throw new NullPointerException("tag shouldn't be null");
        }
        C3855OooO0Oo c3855OooO0OoOooOOo0 = OooOOo0(str);
        if (c3855OooO0OoOooOOo0 == null) {
            return d;
        }
        try {
            return c3855OooO0OoOooOOo0.OooOOOO(this.OooO0oo);
        } catch (NumberFormatException unused) {
            return d;
        }
    }

    public int OooOO0o(@InterfaceC1485da String str, int i) {
        if (str == null) {
            throw new NullPointerException("tag shouldn't be null");
        }
        C3855OooO0Oo c3855OooO0OoOooOOo0 = OooOOo0(str);
        if (c3855OooO0OoOooOOo0 == null) {
            return i;
        }
        try {
            return c3855OooO0OoOooOOo0.OooOOOo(this.OooO0oo);
        } catch (NumberFormatException unused) {
            return i;
        }
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY})
    @InterfaceC0711Ka
    public Long OooOOO() {
        return OooooOo(OooO(OoooOO0), OooO(oo000o), OooO(o00Ooo));
    }

    @InterfaceC0711Ka
    public long[] OooOOO0(@InterfaceC1485da String str) {
        if (str == null) {
            throw new NullPointerException("tag shouldn't be null");
        }
        if (this.OooOo00) {
            throw new IllegalStateException("The underlying file has been modified since being parsed");
        }
        C3855OooO0Oo c3855OooO0OoOooOOo0 = OooOOo0(str);
        if (c3855OooO0OoOooOOo0 != null) {
            return new long[]{c3855OooO0OoOooOOo0.OooO0OO, c3855OooO0OoOooOOo0.OooO0Oo.length};
        }
        return null;
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY})
    @InterfaceC0711Ka
    public Long OooOOOO() {
        return OooooOo(OooO(o00Oo0), OooO(o00oO0O), OooO(o00ooo));
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY})
    @InterfaceC0711Ka
    public Long OooOOOo() {
        return OooooOo(OooO(o00O0O), OooO(o00oO0o), OooO(o00o0O));
    }

    @InterfaceC0711Ka
    @SuppressLint({"AutoBoxing"})
    public Long OooOOo() {
        String strOooO = OooO(o000o0OO);
        String strOooO2 = OooO(o000OO00);
        if (strOooO != null && strOooO2 != null) {
            Pattern pattern = o0O0oOoO;
            if (pattern.matcher(strOooO).matches() || pattern.matcher(strOooO2).matches()) {
                String str = strOooO + ' ' + strOooO2;
                ParsePosition parsePosition = new ParsePosition(0);
                try {
                    Date date = o0.parse(str, parsePosition);
                    if (date == null && (date = o0O00000.parse(str, parsePosition)) == null) {
                        return null;
                    }
                    return Long.valueOf(date.getTime());
                } catch (IllegalArgumentException unused) {
                }
            }
        }
        return null;
    }

    @InterfaceC0711Ka
    public final C3855OooO0Oo OooOOo0(@InterfaceC1485da String str) {
        if (str == null) {
            throw new NullPointerException("tag shouldn't be null");
        }
        if (o0Oo0oo.equals(str)) {
            str = o0OO00O;
        }
        for (int i = 0; i < o0O0OOOo.length; i++) {
            C3855OooO0Oo c3855OooO0Oo = this.OooO0o[i].get(str);
            if (c3855OooO0Oo != null) {
                return c3855OooO0Oo;
            }
        }
        return null;
    }

    public final void OooOOoo(OooO oooO) throws IOException {
        String strExtractMetadata;
        String strExtractMetadata2;
        String strExtractMetadata3;
        int i;
        if (Build.VERSION.SDK_INT < 28) {
            throw new UnsupportedOperationException("Reading EXIF from HEIF files is supported from SDK 28 and above");
        }
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        try {
            try {
                C3859oOoOOoO0.OooO0O0.OooO00o(mediaMetadataRetriever, new OooO00o(oooO));
                String strExtractMetadata4 = mediaMetadataRetriever.extractMetadata(33);
                String strExtractMetadata5 = mediaMetadataRetriever.extractMetadata(34);
                String strExtractMetadata6 = mediaMetadataRetriever.extractMetadata(26);
                String strExtractMetadata7 = mediaMetadataRetriever.extractMetadata(17);
                if ("yes".equals(strExtractMetadata6)) {
                    strExtractMetadata = mediaMetadataRetriever.extractMetadata(29);
                    strExtractMetadata2 = mediaMetadataRetriever.extractMetadata(30);
                    strExtractMetadata3 = mediaMetadataRetriever.extractMetadata(31);
                } else if ("yes".equals(strExtractMetadata7)) {
                    strExtractMetadata = mediaMetadataRetriever.extractMetadata(18);
                    strExtractMetadata2 = mediaMetadataRetriever.extractMetadata(19);
                    strExtractMetadata3 = mediaMetadataRetriever.extractMetadata(24);
                } else {
                    strExtractMetadata = null;
                    strExtractMetadata2 = null;
                    strExtractMetadata3 = null;
                }
                if (strExtractMetadata != null) {
                    this.OooO0o[0].put(OooOo, C3855OooO0Oo.OooOOO0(Integer.parseInt(strExtractMetadata), this.OooO0oo));
                }
                if (strExtractMetadata2 != null) {
                    this.OooO0o[0].put(OooOoO0, C3855OooO0Oo.OooOOO0(Integer.parseInt(strExtractMetadata2), this.OooO0oo));
                }
                if (strExtractMetadata3 != null) {
                    int i2 = Integer.parseInt(strExtractMetadata3);
                    if (i2 == 90) {
                        i = 6;
                    } else if (i2 != 180) {
                        i = i2 != 270 ? 1 : 8;
                    } else {
                        i = 3;
                    }
                    this.OooO0o[0].put(OooOoo, C3855OooO0Oo.OooOOO0(i, this.OooO0oo));
                }
                if (strExtractMetadata4 != null && strExtractMetadata5 != null) {
                    int i3 = Integer.parseInt(strExtractMetadata4);
                    int i4 = Integer.parseInt(strExtractMetadata5);
                    if (i4 <= 6) {
                        throw new IOException("Invalid exif length");
                    }
                    oooO.OooO0o0(i3);
                    byte[] bArr = new byte[6];
                    if (oooO.read(bArr) != 6) {
                        throw new IOException("Can't read identifier");
                    }
                    int i5 = i3 + 6;
                    int i6 = i4 - 6;
                    if (!Arrays.equals(bArr, o0O0Oo0o)) {
                        throw new IOException("Invalid identifier");
                    }
                    byte[] bArr2 = new byte[i6];
                    if (oooO.read(bArr2) != i6) {
                        throw new IOException("Can't read exif");
                    }
                    this.OooOOOo = i5;
                    Ooooooo(bArr2, 0);
                }
                if (OooOo0o) {
                    StringBuilder sb = new StringBuilder();
                    sb.append("Heif meta: ");
                    sb.append(strExtractMetadata);
                    sb.append("x");
                    sb.append(strExtractMetadata2);
                    sb.append(", rotation ");
                    sb.append(strExtractMetadata3);
                }
                mediaMetadataRetriever.release();
            } catch (RuntimeException unused) {
                throw new UnsupportedOperationException("Failed to read EXIF from HEIF file. Given stream is either malformed or unsupported.");
            }
        } catch (Throwable th) {
            mediaMetadataRetriever.release();
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x008c  */
    /* JADX WARN: Code duplicated, block: B:33:? A[RETURN, SYNTHETIC] */
    public final void OooOo(OooO oooO) throws Throwable {
        C3855OooO0Oo c3855OooO0Oo;
        C3855OooO0Oo c3855OooO0Oo2;
        C3855OooO0Oo c3855OooO0Oo3;
        int[] iArr;
        int i;
        int i2;
        long j;
        OooOoOO(oooO);
        C3855OooO0Oo c3855OooO0Oo4 = this.OooO0o[1].get(Ooooooo);
        if (c3855OooO0Oo4 != null) {
            OooO oooO2 = new OooO(c3855OooO0Oo4.OooO0Oo);
            oooO2.OooO0OO(this.OooO0oo);
            byte[] bArr = o00oo0o;
            byte[] bArr2 = new byte[bArr.length];
            oooO2.readFully(bArr2);
            oooO2.OooO0o0(0L);
            byte[] bArr3 = o00oo0oO;
            byte[] bArr4 = new byte[bArr3.length];
            oooO2.readFully(bArr4);
            if (!Arrays.equals(bArr2, bArr)) {
                j = Arrays.equals(bArr4, bArr3) ? 12L : 8L;
                o0OoOo0(oooO2, 6);
                c3855OooO0Oo = this.OooO0o[7].get(o000oo0o);
                c3855OooO0Oo2 = this.OooO0o[7].get(o000oo);
                if (c3855OooO0Oo != null && c3855OooO0Oo2 != null) {
                    this.OooO0o[5].put(Oooo0oO, c3855OooO0Oo);
                    this.OooO0o[5].put(Oooo0oo, c3855OooO0Oo2);
                }
                c3855OooO0Oo3 = this.OooO0o[8].get(o000ooO0);
                if (c3855OooO0Oo3 != null) {
                    iArr = (int[]) c3855OooO0Oo3.OooOOo(this.OooO0oo);
                    if (iArr != null || iArr.length != 4) {
                        StringBuilder sb = new StringBuilder();
                        sb.append("Invalid aspect frame values. frame=");
                        sb.append(Arrays.toString(iArr));
                    }
                    int i3 = iArr[2];
                    int i4 = iArr[0];
                    if (i3 <= i4 || (i = iArr[3]) <= (i2 = iArr[1])) {
                        return;
                    }
                    int i5 = (i3 - i4) + 1;
                    int i6 = (i - i2) + 1;
                    if (i5 < i6) {
                        int i7 = i5 + i6;
                        i6 = i7 - i6;
                        i5 = i7 - i6;
                    }
                    C3855OooO0Oo c3855OooO0OoOooOOO0 = C3855OooO0Oo.OooOOO0(i5, this.OooO0oo);
                    C3855OooO0Oo c3855OooO0OoOooOOO1 = C3855OooO0Oo.OooOOO0(i6, this.OooO0oo);
                    this.OooO0o[0].put(OooOo, c3855OooO0OoOooOOO0);
                    this.OooO0o[0].put(OooOoO0, c3855OooO0OoOooOOO1);
                    return;
                }
            }
            oooO2.OooO0o0(j);
            o0OoOo0(oooO2, 6);
            c3855OooO0Oo = this.OooO0o[7].get(o000oo0o);
            c3855OooO0Oo2 = this.OooO0o[7].get(o000oo);
            if (c3855OooO0Oo != null) {
                this.OooO0o[5].put(Oooo0oO, c3855OooO0Oo);
                this.OooO0o[5].put(Oooo0oo, c3855OooO0Oo2);
            }
            c3855OooO0Oo3 = this.OooO0o[8].get(o000ooO0);
            if (c3855OooO0Oo3 != null) {
                iArr = (int[]) c3855OooO0Oo3.OooOOo(this.OooO0oo);
                if (iArr != null) {
                }
                StringBuilder sb2 = new StringBuilder();
                sb2.append("Invalid aspect frame values. frame=");
                sb2.append(Arrays.toString(iArr));
            }
        }
    }

    @Deprecated
    public boolean OooOo0(float[] fArr) {
        double[] dArrOooOo0O = OooOo0O();
        if (dArrOooOo0O == null) {
            return false;
        }
        fArr[0] = (float) dArrOooOo0O[0];
        fArr[1] = (float) dArrOooOo0O[1];
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x009e A[FALL_THROUGH] */
    /* JADX WARN: Code duplicated, block: B:36:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:37:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:40:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:41:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:61:0x015b A[LOOP:0: B:10:0x002e->B:61:0x015b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:79:0x0161 A[SYNTHETIC] */
    /*  JADX ERROR: UnsupportedOperationException in pass: RegionMakerVisitor
        java.lang.UnsupportedOperationException
        	at java.base/java.util.Collections$UnmodifiableCollection.add(Collections.java:1093)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker$1.leaveRegion(SwitchRegionMaker.java:419)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:91)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:31)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.insertBreaksForCase(SwitchRegionMaker.java:399)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.insertBreaks(SwitchRegionMaker.java:89)
        	at jadx.core.dex.visitors.regions.PostProcessRegions.leaveRegion(PostProcessRegions.java:31)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:91)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
        	at jadx.core.dex.visitors.regions.PostProcessRegions.process(PostProcessRegions.java:21)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:31)
        */
    public final void OooOo00(com.ninja.engine.C3854oOoOOo0o.OooO0O0 r20, int r21, int r22) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 496
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ninja.engine.C3854oOoOOo0o.OooOo00(com.ninja.engine.oOoOOo0o$OooO0O0, int, int):void");
    }

    @InterfaceC0711Ka
    public double[] OooOo0O() {
        String strOooO = OooO(o000O0O0);
        String strOooO2 = OooO(o000OO0O);
        String strOooO3 = OooO(o000O0oO);
        String strOooO4 = OooO(o000O0o0);
        if (strOooO == null || strOooO2 == null || strOooO3 == null || strOooO4 == null) {
            return null;
        }
        try {
            return new double[]{OooO0OO(strOooO, strOooO2), OooO0OO(strOooO3, strOooO4)};
        } catch (IllegalArgumentException unused) {
            StringBuilder sb = new StringBuilder();
            sb.append("Latitude/longitude values are not parsable. ");
            sb.append(String.format("latValue=%s, latRef=%s, lngValue=%s, lngRef=%s", strOooO, strOooO2, strOooO3, strOooO4));
            return null;
        }
    }

    public final int OooOo0o(BufferedInputStream bufferedInputStream) throws IOException {
        bufferedInputStream.mark(5000);
        byte[] bArr = new byte[5000];
        bufferedInputStream.read(bArr);
        bufferedInputStream.reset();
        if (OoooO0O(bArr)) {
            return 4;
        }
        if (o000oOoO(bArr)) {
            return 9;
        }
        if (OoooO0(bArr)) {
            return 12;
        }
        if (OoooO(bArr)) {
            return 7;
        }
        if (OoooOOO(bArr)) {
            return 10;
        }
        if (OoooOO0(bArr)) {
            return 13;
        }
        return OooooO0(bArr) ? 14 : 0;
    }

    public final void OooOoO(OooO0O0 oooO0O0) throws Throwable {
        boolean z = OooOo0o;
        if (z) {
            StringBuilder sb = new StringBuilder();
            sb.append("getRafAttributes starting with: ");
            sb.append(oooO0O0);
        }
        oooO0O0.OooO0Oo(84);
        byte[] bArr = new byte[4];
        byte[] bArr2 = new byte[4];
        byte[] bArr3 = new byte[4];
        oooO0O0.read(bArr);
        oooO0O0.read(bArr2);
        oooO0O0.read(bArr3);
        int i = ByteBuffer.wrap(bArr).getInt();
        int i2 = ByteBuffer.wrap(bArr2).getInt();
        int i3 = ByteBuffer.wrap(bArr3).getInt();
        byte[] bArr4 = new byte[i2];
        oooO0O0.OooO0Oo(i - oooO0O0.OooO00o());
        oooO0O0.read(bArr4);
        OooOo00(new OooO0O0(bArr4), i, 5);
        oooO0O0.OooO0Oo(i3 - oooO0O0.OooO00o());
        oooO0O0.OooO0OO(ByteOrder.BIG_ENDIAN);
        int i4 = oooO0O0.readInt();
        if (z) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("numberOfDirectoryEntry: ");
            sb2.append(i4);
        }
        for (int i5 = 0; i5 < i4; i5++) {
            int unsignedShort = oooO0O0.readUnsignedShort();
            int unsignedShort2 = oooO0O0.readUnsignedShort();
            if (unsignedShort == o0O00oO0.OooO00o) {
                short s = oooO0O0.readShort();
                short s2 = oooO0O0.readShort();
                C3855OooO0Oo c3855OooO0OoOooOOO0 = C3855OooO0Oo.OooOOO0(s, this.OooO0oo);
                C3855OooO0Oo c3855OooO0OoOooOOO1 = C3855OooO0Oo.OooOOO0(s2, this.OooO0oo);
                this.OooO0o[0].put(OooOoO0, c3855OooO0OoOooOOO0);
                this.OooO0o[0].put(OooOo, c3855OooO0OoOooOOO1);
                if (OooOo0o) {
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append("Updated to length: ");
                    sb3.append((int) s);
                    sb3.append(", width: ");
                    sb3.append((int) s2);
                    return;
                }
                return;
            }
            oooO0O0.OooO0Oo(unsignedShort2);
        }
    }

    public final void OooOoO0(OooO0O0 oooO0O0) throws Throwable {
        if (OooOo0o) {
            StringBuilder sb = new StringBuilder();
            sb.append("getPngAttributes starting with: ");
            sb.append(oooO0O0);
        }
        oooO0O0.OooO0OO(ByteOrder.BIG_ENDIAN);
        byte[] bArr = o00ooO0o;
        oooO0O0.OooO0Oo(bArr.length);
        int length = bArr.length;
        while (true) {
            try {
                int i = oooO0O0.readInt();
                byte[] bArr2 = new byte[4];
                if (oooO0O0.read(bArr2) != 4) {
                    throw new IOException("Encountered invalid length while parsing PNG chunktype");
                }
                int i2 = length + 8;
                if (i2 == 16 && !Arrays.equals(bArr2, o00ooOO0)) {
                    throw new IOException("Encountered invalid PNG file--IHDR chunk should appearas the first chunk");
                }
                if (Arrays.equals(bArr2, o00ooOO)) {
                    return;
                }
                if (Arrays.equals(bArr2, o00ooO)) {
                    byte[] bArr3 = new byte[i];
                    if (oooO0O0.read(bArr3) != i) {
                        throw new IOException("Failed to read given length for given PNG chunk type: " + C3859oOoOOoO0.OooO00o(bArr2));
                    }
                    int i3 = oooO0O0.readInt();
                    CRC32 crc32 = new CRC32();
                    crc32.update(bArr2);
                    crc32.update(bArr3);
                    if (((int) crc32.getValue()) == i3) {
                        this.OooOOOo = i2;
                        Ooooooo(bArr3, 0);
                        o000000();
                        o0OO00O(new OooO0O0(bArr3));
                        return;
                    }
                    throw new IOException("Encountered invalid CRC value for PNG-EXIF chunk.\n recorded CRC value: " + i3 + ", calculated CRC value: " + crc32.getValue());
                }
                int i4 = i + 4;
                oooO0O0.OooO0Oo(i4);
                length = i2 + i4;
            } catch (EOFException unused) {
                throw new IOException("Encountered corrupt PNG file.");
            }
        }
    }

    public final void OooOoOO(OooO oooO) throws Throwable {
        C3855OooO0Oo c3855OooO0Oo;
        Oooooo0(oooO);
        o0OoOo0(oooO, 0);
        o000OOo(oooO, 0);
        o000OOo(oooO, 5);
        o000OOo(oooO, 4);
        o000000();
        if (this.OooO0Oo != 8 || (c3855OooO0Oo = this.OooO0o[1].get(Ooooooo)) == null) {
            return;
        }
        OooO oooO2 = new OooO(c3855OooO0Oo.OooO0Oo);
        oooO2.OooO0OO(this.OooO0oo);
        oooO2.OooO0Oo(6);
        o0OoOo0(oooO2, 9);
        C3855OooO0Oo c3855OooO0Oo2 = this.OooO0o[9].get(OooooO0);
        if (c3855OooO0Oo2 != null) {
            this.OooO0o[1].put(OooooO0, c3855OooO0Oo2);
        }
    }

    public final void OooOoo(OooO oooO) throws Throwable {
        if (OooOo0o) {
            StringBuilder sb = new StringBuilder();
            sb.append("getRw2Attributes starting with: ");
            sb.append(oooO);
        }
        OooOoOO(oooO);
        C3855OooO0Oo c3855OooO0Oo = this.OooO0o[0].get(o000oooo);
        if (c3855OooO0Oo != null) {
            OooOo00(new OooO0O0(c3855OooO0Oo.OooO0Oo), (int) c3855OooO0Oo.OooO0OO, 5);
        }
        C3855OooO0Oo c3855OooO0Oo2 = this.OooO0o[0].get(o000oooO);
        C3855OooO0Oo c3855OooO0Oo3 = this.OooO0o[1].get(o0OO00O);
        if (c3855OooO0Oo2 == null || c3855OooO0Oo3 != null) {
            return;
        }
        this.OooO0o[1].put(o0OO00O, c3855OooO0Oo2);
    }

    public int OooOoo0() {
        switch (OooOO0o(OooOoo, 1)) {
            case 3:
            case 4:
                return 180;
            case 5:
            case 8:
                return C2788o0Oo0O00.OooOoOO;
            case 6:
            case 7:
                return 90;
            default:
                return 0;
        }
    }

    public final void OooOooO(OooO oooO) throws IOException {
        byte[] bArr = o0O0Oo0o;
        oooO.OooO0Oo(bArr.length);
        byte[] bArr2 = new byte[oooO.available()];
        oooO.readFully(bArr2);
        this.OooOOOo = bArr.length;
        Ooooooo(bArr2, 0);
    }

    @InterfaceC0711Ka
    public byte[] OooOooo() {
        int i = this.OooOOOO;
        if (i == 6 || i == 7) {
            return Oooo00O();
        }
        return null;
    }

    public final void Oooo0(OooO0O0 oooO0O0) throws Throwable {
        if (OooOo0o) {
            StringBuilder sb = new StringBuilder();
            sb.append("getWebpAttributes starting with: ");
            sb.append(oooO0O0);
        }
        oooO0O0.OooO0OO(ByteOrder.LITTLE_ENDIAN);
        oooO0O0.OooO0Oo(o00ooOo.length);
        int i = oooO0O0.readInt() + 8;
        byte[] bArr = o00ooOoO;
        oooO0O0.OooO0Oo(bArr.length);
        int length = bArr.length + 8;
        while (true) {
            try {
                byte[] bArr2 = new byte[4];
                if (oooO0O0.read(bArr2) != 4) {
                    throw new IOException("Encountered invalid length while parsing WebP chunktype");
                }
                int i2 = oooO0O0.readInt();
                int i3 = length + 8;
                if (Arrays.equals(o00ooo00, bArr2)) {
                    byte[] bArr3 = new byte[i2];
                    if (oooO0O0.read(bArr3) == i2) {
                        this.OooOOOo = i3;
                        Ooooooo(bArr3, 0);
                        o0OO00O(new OooO0O0(bArr3));
                        return;
                    } else {
                        throw new IOException("Failed to read given length for given PNG chunk type: " + C3859oOoOOoO0.OooO00o(bArr2));
                    }
                }
                if (i2 % 2 == 1) {
                    i2++;
                }
                length = i3 + i2;
                if (length == i) {
                    return;
                }
                if (length > i) {
                    throw new IOException("Encountered WebP file with invalid chunk size");
                }
                oooO0O0.OooO0Oo(i2);
            } catch (EOFException unused) {
                throw new IOException("Encountered corrupt WebP file.");
            }
        }
    }

    @InterfaceC0711Ka
    public Bitmap Oooo000() throws Throwable {
        if (!this.OooO) {
            return null;
        }
        if (this.OooOOO == null) {
            this.OooOOO = Oooo00O();
        }
        int i = this.OooOOOO;
        if (i == 6 || i == 7) {
            return BitmapFactory.decodeByteArray(this.OooOOO, 0, this.OooOOO0);
        }
        if (i == 1) {
            int length = this.OooOOO.length / 3;
            int[] iArr = new int[length];
            for (int i2 = 0; i2 < length; i2++) {
                byte[] bArr = this.OooOOO;
                int i3 = i2 * 3;
                iArr[i2] = (bArr[i3] << 16) + (bArr[i3 + 1] << 8) + bArr[i3 + 2];
            }
            C3855OooO0Oo c3855OooO0Oo = this.OooO0o[4].get(o000o0oO);
            C3855OooO0Oo c3855OooO0Oo2 = this.OooO0o[4].get(o000o0oo);
            if (c3855OooO0Oo != null && c3855OooO0Oo2 != null) {
                return Bitmap.createBitmap(iArr, c3855OooO0Oo2.OooOOOo(this.OooO0oo), c3855OooO0Oo.OooOOOo(this.OooO0oo), Bitmap.Config.ARGB_8888);
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:51:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:63:? A[SYNTHETIC] */
    @InterfaceC0711Ka
    public byte[] Oooo00O() throws Throwable {
        Throwable th;
        FileDescriptor fileDescriptor;
        InputStream fileInputStream;
        Throwable th2;
        InputStream inputStream = null;
        if (!this.OooO) {
            return null;
        }
        byte[] bArr = this.OooOOO;
        if (bArr != null) {
            return bArr;
        }
        try {
            fileInputStream = this.OooO0OO;
            if (fileInputStream != null) {
                try {
                    if (!fileInputStream.markSupported()) {
                        C3859oOoOOoO0.OooO0OO(fileInputStream);
                        return null;
                    }
                    fileInputStream.reset();
                    fileDescriptor = null;
                } catch (Exception unused) {
                    fileDescriptor = null;
                } catch (Throwable th3) {
                    inputStream = fileInputStream;
                    th = th3;
                    fileDescriptor = null;
                    C3859oOoOOoO0.OooO0OO(inputStream);
                    if (fileDescriptor == null) {
                        throw th;
                    }
                    C3859oOoOOoO0.OooO0O0(fileDescriptor);
                    throw th;
                }
                C3859oOoOOoO0.OooO0OO(fileInputStream);
                if (fileDescriptor != null) {
                    C3859oOoOOoO0.OooO0O0(fileDescriptor);
                }
                return null;
            }
            if (this.OooO00o != null) {
                fileInputStream = new FileInputStream(this.OooO00o);
                fileDescriptor = null;
            } else {
                FileDescriptor fileDescriptorOooO0O0 = C3859oOoOOoO0.OooO00o.OooO0O0(this.OooO0O0);
                try {
                    C3859oOoOOoO0.OooO00o.OooO0OO(fileDescriptorOooO0O0, 0L, OsConstants.SEEK_SET);
                    fileDescriptor = fileDescriptorOooO0O0;
                    fileInputStream = new FileInputStream(fileDescriptorOooO0O0);
                } catch (Exception unused2) {
                    fileDescriptor = fileDescriptorOooO0O0;
                    fileInputStream = null;
                } catch (Throwable th4) {
                    th2 = th4;
                    fileDescriptor = fileDescriptorOooO0O0;
                    th = th2;
                    C3859oOoOOoO0.OooO0OO(inputStream);
                    if (fileDescriptor == null) {
                        throw th;
                    }
                    C3859oOoOOoO0.OooO0O0(fileDescriptor);
                    throw th;
                }
            }
            try {
                if (fileInputStream.skip(this.OooOO0o + this.OooOOOo) != this.OooOO0o + this.OooOOOo) {
                    throw new IOException("Corrupted image");
                }
                byte[] bArr2 = new byte[this.OooOOO0];
                if (fileInputStream.read(bArr2) != this.OooOOO0) {
                    throw new IOException("Corrupted image");
                }
                this.OooOOO = bArr2;
                C3859oOoOOoO0.OooO0OO(fileInputStream);
                if (fileDescriptor != null) {
                    C3859oOoOOoO0.OooO0O0(fileDescriptor);
                }
                return bArr2;
            } catch (Exception unused3) {
            } catch (Throwable th5) {
                th2 = th5;
                inputStream = fileInputStream;
                th = th2;
                C3859oOoOOoO0.OooO0OO(inputStream);
                if (fileDescriptor == null) {
                    throw th;
                }
                C3859oOoOOoO0.OooO0O0(fileDescriptor);
                throw th;
            }
        } catch (Exception unused4) {
            fileInputStream = null;
            fileDescriptor = null;
        } catch (Throwable th6) {
            th = th6;
            fileDescriptor = null;
        }
    }

    @InterfaceC0711Ka
    public long[] Oooo00o() {
        if (this.OooOo00) {
            throw new IllegalStateException("The underlying file has been modified since being parsed");
        }
        if (!this.OooO) {
            return null;
        }
        if (!this.OooOO0 || this.OooOO0O) {
            return new long[]{this.OooOO0o + this.OooOOOo, this.OooOOO0};
        }
        return null;
    }

    public final void Oooo0OO(OooO0O0 oooO0O0, HashMap map) throws Throwable {
        C3855OooO0Oo c3855OooO0Oo = (C3855OooO0Oo) map.get(Oooo0oO);
        C3855OooO0Oo c3855OooO0Oo2 = (C3855OooO0Oo) map.get(Oooo0oo);
        if (c3855OooO0Oo == null || c3855OooO0Oo2 == null) {
            return;
        }
        int iOooOOOo = c3855OooO0Oo.OooOOOo(this.OooO0oo);
        int iOooOOOo2 = c3855OooO0Oo2.OooOOOo(this.OooO0oo);
        if (this.OooO0Oo == 7) {
            iOooOOOo += this.OooOOo0;
        }
        if (iOooOOOo > 0 && iOooOOOo2 > 0) {
            this.OooO = true;
            if (this.OooO00o == null && this.OooO0OO == null && this.OooO0O0 == null) {
                byte[] bArr = new byte[iOooOOOo2];
                oooO0O0.skip(iOooOOOo);
                oooO0O0.read(bArr);
                this.OooOOO = bArr;
            }
            this.OooOO0o = iOooOOOo;
            this.OooOOO0 = iOooOOOo2;
        }
        if (OooOo0o) {
            StringBuilder sb = new StringBuilder();
            sb.append("Setting thumbnail attributes with offset: ");
            sb.append(iOooOOOo);
            sb.append(", length: ");
            sb.append(iOooOOOo2);
        }
    }

    public boolean Oooo0o(@InterfaceC1485da String str) {
        return OooOOo0(str) != null;
    }

    public final void Oooo0o0(OooO0O0 oooO0O0, HashMap map) throws IOException {
        StringBuilder sb;
        C3855OooO0Oo c3855OooO0Oo = (C3855OooO0Oo) map.get(Oooo0OO);
        C3855OooO0Oo c3855OooO0Oo2 = (C3855OooO0Oo) map.get(Oooo0o);
        if (c3855OooO0Oo == null || c3855OooO0Oo2 == null) {
            return;
        }
        long[] jArrOooO0Oo = C3859oOoOOoO0.OooO0Oo(c3855OooO0Oo.OooOOo(this.OooO0oo));
        long[] jArrOooO0Oo2 = C3859oOoOOoO0.OooO0Oo(c3855OooO0Oo2.OooOOo(this.OooO0oo));
        if (jArrOooO0Oo == null || jArrOooO0Oo.length == 0 || jArrOooO0Oo2 == null || jArrOooO0Oo2.length == 0 || jArrOooO0Oo.length != jArrOooO0Oo2.length) {
            return;
        }
        long j = 0;
        for (long j2 : jArrOooO0Oo2) {
            j += j2;
        }
        int i = (int) j;
        byte[] bArr = new byte[i];
        int i2 = 1;
        this.OooOO0O = true;
        this.OooOO0 = true;
        this.OooO = true;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        while (i3 < jArrOooO0Oo.length) {
            int i6 = (int) jArrOooO0Oo[i3];
            int i7 = (int) jArrOooO0Oo2[i3];
            if (i3 < jArrOooO0Oo.length - i2 && i6 + i7 != jArrOooO0Oo[i3 + 1]) {
                this.OooOO0O = false;
            }
            int i8 = i6 - i4;
            if (i8 < 0) {
                return;
            }
            long j3 = i8;
            if (oooO0O0.skip(j3) != j3) {
                sb = new StringBuilder();
                sb.append("Failed to skip ");
                sb.append(i8);
            } else {
                int i9 = i4 + i8;
                byte[] bArr2 = new byte[i7];
                if (oooO0O0.read(bArr2) != i7) {
                    sb = new StringBuilder();
                    sb.append("Failed to read ");
                    sb.append(i7);
                } else {
                    i4 = i9 + i7;
                    System.arraycopy(bArr2, 0, bArr, i5, i7);
                    i5 += i7;
                    i3++;
                    i2 = 1;
                }
            }
            sb.append(" bytes.");
            return;
        }
        this.OooOOO = bArr;
        if (this.OooOO0O) {
            this.OooOO0o = (int) jArrOooO0Oo[0];
            this.OooOOO0 = i;
        }
    }

    public boolean Oooo0oO() {
        return this.OooO;
    }

    public final void Oooo0oo(String str) throws Throwable {
        if (str == null) {
            throw new NullPointerException("filename cannot be null");
        }
        FileInputStream fileInputStream = null;
        this.OooO0OO = null;
        this.OooO00o = str;
        try {
            FileInputStream fileInputStream2 = new FileInputStream(str);
            try {
                if (OoooOOo(fileInputStream2.getFD())) {
                    this.OooO0O0 = fileInputStream2.getFD();
                } else {
                    this.OooO0O0 = null;
                }
                OooooOO(fileInputStream2);
                C3859oOoOOoO0.OooO0OO(fileInputStream2);
            } catch (Throwable th) {
                th = th;
                fileInputStream = fileInputStream2;
                C3859oOoOOoO0.OooO0OO(fileInputStream);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public final boolean OoooO(byte[] bArr) throws Throwable {
        OooO0O0 oooO0O0 = null;
        try {
            OooO0O0 oooO0O1 = new OooO0O0(bArr);
            try {
                ByteOrder byteOrderOoooooO = OoooooO(oooO0O1);
                this.OooO0oo = byteOrderOoooooO;
                oooO0O1.OooO0OO(byteOrderOoooooO);
                short s = oooO0O1.readShort();
                boolean z = s == 20306 || s == 21330;
                oooO0O1.close();
                return z;
            } catch (Exception unused) {
                oooO0O0 = oooO0O1;
                if (oooO0O0 != null) {
                    oooO0O0.close();
                }
                return false;
            } catch (Throwable th) {
                th = th;
                oooO0O0 = oooO0O1;
                if (oooO0O0 != null) {
                    oooO0O0.close();
                }
                throw th;
            }
        } catch (Exception unused2) {
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public final boolean OoooO0(byte[] bArr) throws Throwable {
        long j;
        OooO0O0 oooO0O0 = null;
        try {
            OooO0O0 oooO0O1 = new OooO0O0(bArr);
            try {
                long length = oooO0O1.readInt();
                byte[] bArr2 = new byte[4];
                oooO0O1.read(bArr2);
                if (!Arrays.equals(bArr2, o00oo0OO)) {
                    oooO0O1.close();
                    return false;
                }
                if (length == 1) {
                    length = oooO0O1.readLong();
                    j = 16;
                    if (length < 16) {
                        oooO0O1.close();
                        return false;
                    }
                } else {
                    j = 8;
                }
                if (length > bArr.length) {
                    length = bArr.length;
                }
                long j2 = length - j;
                if (j2 < 8) {
                    oooO0O1.close();
                    return false;
                }
                byte[] bArr3 = new byte[4];
                boolean z = false;
                boolean z2 = false;
                for (long j3 = 0; j3 < j2 / 4; j3++) {
                    if (oooO0O1.read(bArr3) != 4) {
                        oooO0O1.close();
                        return false;
                    }
                    if (j3 != 1) {
                        if (Arrays.equals(bArr3, o00oo0O0)) {
                            z = true;
                        } else if (Arrays.equals(bArr3, o00oo0O)) {
                            z2 = true;
                        }
                        if (z && z2) {
                            oooO0O1.close();
                            return true;
                        }
                    }
                }
                oooO0O1.close();
            } catch (Exception unused) {
                oooO0O0 = oooO0O1;
                if (oooO0O0 != null) {
                    oooO0O0.close();
                }
            } catch (Throwable th) {
                th = th;
                oooO0O0 = oooO0O1;
                if (oooO0O0 != null) {
                    oooO0O0.close();
                }
                throw th;
            }
        } catch (Exception unused2) {
        } catch (Throwable th2) {
            th = th2;
        }
        return false;
    }

    public boolean OoooO00() {
        int iOooOO0o = OooOO0o(OooOoo, 1);
        return iOooOO0o == 2 || iOooOO0o == 7 || iOooOO0o == 4 || iOooOO0o == 5;
    }

    public final boolean OoooOO0(byte[] bArr) throws IOException {
        int i = 0;
        while (true) {
            byte[] bArr2 = o00ooO0o;
            if (i >= bArr2.length) {
                return true;
            }
            if (bArr[i] != bArr2[i]) {
                return false;
            }
            i++;
        }
    }

    public final boolean OoooOOO(byte[] bArr) throws Throwable {
        OooO0O0 oooO0O0 = null;
        try {
            OooO0O0 oooO0O1 = new OooO0O0(bArr);
            try {
                ByteOrder byteOrderOoooooO = OoooooO(oooO0O1);
                this.OooO0oo = byteOrderOoooooO;
                oooO0O1.OooO0OO(byteOrderOoooooO);
                boolean z = oooO0O1.readShort() == 85;
                oooO0O1.close();
                return z;
            } catch (Exception unused) {
                oooO0O0 = oooO0O1;
                if (oooO0O0 != null) {
                    oooO0O0.close();
                }
                return false;
            } catch (Throwable th) {
                th = th;
                oooO0O0 = oooO0O1;
                if (oooO0O0 != null) {
                    oooO0O0.close();
                }
                throw th;
            }
        } catch (Exception unused2) {
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public final boolean OoooOo0(HashMap map) throws Throwable {
        C3855OooO0Oo c3855OooO0Oo;
        C3855OooO0Oo c3855OooO0Oo2 = (C3855OooO0Oo) map.get(OooOoO);
        if (c3855OooO0Oo2 == null) {
            return false;
        }
        int[] iArr = (int[]) c3855OooO0Oo2.OooOOo(this.OooO0oo);
        int[] iArr2 = o00oOOOo;
        if (Arrays.equals(iArr2, iArr)) {
            return true;
        }
        if (this.OooO0Oo != 3 || (c3855OooO0Oo = (C3855OooO0Oo) map.get(OooOoo0)) == null) {
            return false;
        }
        int iOooOOOo = c3855OooO0Oo.OooOOOo(this.OooO0oo);
        return (iOooOOOo == 1 && Arrays.equals(iArr, o00oOOoO)) || (iOooOOOo == 6 && Arrays.equals(iArr, iArr2));
    }

    public final boolean Ooooo00(HashMap map) throws IOException {
        C3855OooO0Oo c3855OooO0Oo = (C3855OooO0Oo) map.get(OooOoO0);
        C3855OooO0Oo c3855OooO0Oo2 = (C3855OooO0Oo) map.get(OooOo);
        if (c3855OooO0Oo == null || c3855OooO0Oo2 == null) {
            return false;
        }
        return c3855OooO0Oo.OooOOOo(this.OooO0oo) <= 512 && c3855OooO0Oo2.OooOOOo(this.OooO0oo) <= 512;
    }

    public boolean Ooooo0o() {
        if (!this.OooO) {
            return false;
        }
        int i = this.OooOOOO;
        return i == 6 || i == 7;
    }

    public final boolean OooooO0(byte[] bArr) throws IOException {
        int i = 0;
        while (true) {
            byte[] bArr2 = o00ooOo;
            if (i >= bArr2.length) {
                int i2 = 0;
                while (true) {
                    byte[] bArr3 = o00ooOoO;
                    if (i2 >= bArr3.length) {
                        return true;
                    }
                    if (bArr[o00ooOo.length + i2 + 4] != bArr3[i2]) {
                        return false;
                    }
                    i2++;
                }
            } else {
                if (bArr[i] != bArr2[i]) {
                    return false;
                }
                i++;
            }
        }
    }

    public final void OooooOO(@InterfaceC1485da InputStream inputStream) {
        if (inputStream == null) {
            throw new NullPointerException("inputstream shouldn't be null");
        }
        for (int i = 0; i < o0O0OOOo.length; i++) {
            try {
                try {
                    this.OooO0o[i] = new HashMap<>();
                } catch (IOException | UnsupportedOperationException unused) {
                    boolean z = OooOo0o;
                    OooO00o();
                    if (!z) {
                        return;
                    }
                }
            } catch (Throwable th) {
                OooO00o();
                if (OooOo0o) {
                    Oooooo();
                }
                throw th;
            }
        }
        if (!this.OooO0o0) {
            BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream, 5000);
            this.OooO0Oo = OooOo0o(bufferedInputStream);
            inputStream = bufferedInputStream;
        }
        if (oo0o0Oo(this.OooO0Oo)) {
            OooO oooO = new OooO(inputStream);
            if (this.OooO0o0) {
                OooOooO(oooO);
            } else {
                int i2 = this.OooO0Oo;
                if (i2 == 12) {
                    OooOOoo(oooO);
                } else if (i2 == 7) {
                    OooOo(oooO);
                } else if (i2 == 10) {
                    OooOoo(oooO);
                } else {
                    OooOoOO(oooO);
                }
            }
            oooO.OooO0o0(this.OooOOOo);
            o0OO00O(oooO);
        } else {
            OooO0O0 oooO0O0 = new OooO0O0(inputStream);
            int i3 = this.OooO0Oo;
            if (i3 == 4) {
                OooOo00(oooO0O0, 0, 0);
            } else if (i3 == 13) {
                OooOoO0(oooO0O0);
            } else if (i3 == 9) {
                OooOoO(oooO0O0);
            } else if (i3 == 14) {
                Oooo0(oooO0O0);
            }
        }
        OooO00o();
        if (!OooOo0o) {
            return;
        }
        Oooooo();
    }

    public final void Oooooo() {
        for (int i = 0; i < this.OooO0o.length; i++) {
            StringBuilder sb = new StringBuilder();
            sb.append("The size of tag group[");
            sb.append(i);
            sb.append("]: ");
            sb.append(this.OooO0o[i].size());
            for (Map.Entry<String, C3855OooO0Oo> entry : this.OooO0o[i].entrySet()) {
                C3855OooO0Oo value = entry.getValue();
                StringBuilder sb2 = new StringBuilder();
                sb2.append("tagName: ");
                sb2.append(entry.getKey());
                sb2.append(", tagType: ");
                sb2.append(value.toString());
                sb2.append(", tagValue: '");
                sb2.append(value.OooOOo0(this.OooO0oo));
                sb2.append("'");
            }
        }
    }

    public final void Oooooo0(OooO0O0 oooO0O0) throws IOException {
        ByteOrder byteOrderOoooooO = OoooooO(oooO0O0);
        this.OooO0oo = byteOrderOoooooO;
        oooO0O0.OooO0OO(byteOrderOoooooO);
        int unsignedShort = oooO0O0.readUnsignedShort();
        int i = this.OooO0Oo;
        if (i != 7 && i != 10 && unsignedShort != 42) {
            throw new IOException("Invalid start code: " + Integer.toHexString(unsignedShort));
        }
        int i2 = oooO0O0.readInt();
        if (i2 < 8) {
            throw new IOException("Invalid first Ifd offset: " + i2);
        }
        int i3 = i2 - 8;
        if (i3 > 0) {
            oooO0O0.OooO0Oo(i3);
        }
    }

    public final ByteOrder OoooooO(OooO0O0 oooO0O0) throws IOException {
        short s = oooO0O0.readShort();
        if (s == 18761) {
            return ByteOrder.LITTLE_ENDIAN;
        }
        if (s == 19789) {
            return ByteOrder.BIG_ENDIAN;
        }
        throw new IOException("Invalid byte order: " + Integer.toHexString(s));
    }

    public final void Ooooooo(byte[] bArr, int i) throws IOException {
        OooO oooO = new OooO(bArr);
        Oooooo0(oooO);
        o0OoOo0(oooO, i);
    }

    public final void o000000() throws Throwable {
        o0O0O00(0, 5);
        o0O0O00(0, 4);
        o0O0O00(5, 4);
        C3855OooO0Oo c3855OooO0Oo = this.OooO0o[1].get(OooooOo);
        C3855OooO0Oo c3855OooO0Oo2 = this.OooO0o[1].get(Oooooo0);
        if (c3855OooO0Oo != null && c3855OooO0Oo2 != null) {
            this.OooO0o[0].put(OooOo, c3855OooO0Oo);
            this.OooO0o[0].put(OooOoO0, c3855OooO0Oo2);
        }
        if (this.OooO0o[4].isEmpty() && Ooooo00(this.OooO0o[5])) {
            HashMap<String, C3855OooO0Oo>[] mapArr = this.OooO0o;
            mapArr[4] = mapArr[5];
            mapArr[5] = new HashMap<>();
        }
        Ooooo00(this.OooO0o[4]);
        o00O0O(0, o000oOoo, OooOoo);
        o00O0O(0, o000o0oO, OooOoO0);
        o00O0O(0, o000o0oo, OooOo);
        o00O0O(5, o000oOoo, OooOoo);
        o00O0O(5, o000o0oO, OooOoO0);
        o00O0O(5, o000o0oo, OooOo);
        o00O0O(4, OooOoo, o000oOoo);
        o00O0O(4, OooOoO0, o000o0oO);
        o00O0O(4, OooOo, o000o0oo);
    }

    public final int o000000O(OooO0OO oooO0OO) throws IOException {
        OooO0o[][] oooO0oArr = o0O0OOOo;
        int[] iArr = new int[oooO0oArr.length];
        int[] iArr2 = new int[oooO0oArr.length];
        for (OooO0o oooO0o : o0O0OOo) {
            ooOO(oooO0o.OooO0O0);
        }
        if (this.OooO) {
            if (this.OooOO0) {
                ooOO(Oooo0OO);
                ooOO(Oooo0o);
            } else {
                ooOO(Oooo0oO);
                ooOO(Oooo0oo);
            }
        }
        for (int i = 0; i < o0O0OOOo.length; i++) {
            for (Object obj : this.OooO0o[i].entrySet().toArray()) {
                Map.Entry entry = (Map.Entry) obj;
                if (entry.getValue() == null) {
                    this.OooO0o[i].remove(entry.getKey());
                }
            }
        }
        if (!this.OooO0o[1].isEmpty()) {
            this.OooO0o[0].put(o0O0OOo[1].OooO0O0, C3855OooO0Oo.OooO(0L, this.OooO0oo));
        }
        if (!this.OooO0o[2].isEmpty()) {
            this.OooO0o[0].put(o0O0OOo[2].OooO0O0, C3855OooO0Oo.OooO(0L, this.OooO0oo));
        }
        if (!this.OooO0o[3].isEmpty()) {
            this.OooO0o[1].put(o0O0OOo[3].OooO0O0, C3855OooO0Oo.OooO(0L, this.OooO0oo));
        }
        if (this.OooO) {
            if (this.OooOO0) {
                this.OooO0o[4].put(Oooo0OO, C3855OooO0Oo.OooOOO0(0, this.OooO0oo));
                this.OooO0o[4].put(Oooo0o, C3855OooO0Oo.OooOOO0(this.OooOOO0, this.OooO0oo));
            } else {
                this.OooO0o[4].put(Oooo0oO, C3855OooO0Oo.OooO(0L, this.OooO0oo));
                this.OooO0o[4].put(Oooo0oo, C3855OooO0Oo.OooO(this.OooOOO0, this.OooO0oo));
            }
        }
        for (int i2 = 0; i2 < o0O0OOOo.length; i2++) {
            Iterator<Map.Entry<String, C3855OooO0Oo>> it = this.OooO0o[i2].entrySet().iterator();
            int i3 = 0;
            while (it.hasNext()) {
                int iOooOOoo = it.next().getValue().OooOOoo();
                if (iOooOOoo > 4) {
                    i3 += iOooOOoo;
                }
            }
            iArr2[i2] = iArr2[i2] + i3;
        }
        int size = 8;
        for (int i4 = 0; i4 < o0O0OOOo.length; i4++) {
            if (!this.OooO0o[i4].isEmpty()) {
                iArr[i4] = size;
                size += (this.OooO0o[i4].size() * 12) + 6 + iArr2[i4];
            }
        }
        if (this.OooO) {
            if (this.OooOO0) {
                this.OooO0o[4].put(Oooo0OO, C3855OooO0Oo.OooOOO0(size, this.OooO0oo));
            } else {
                this.OooO0o[4].put(Oooo0oO, C3855OooO0Oo.OooO(size, this.OooO0oo));
            }
            this.OooOO0o = size;
            size += this.OooOOO0;
        }
        if (this.OooO0Oo == 4) {
            size += 8;
        }
        if (OooOo0o) {
            for (int i5 = 0; i5 < o0O0OOOo.length; i5++) {
                String.format("index: %d, offsets: %d, tag count: %d, data sizes: %d, total size: %d", Integer.valueOf(i5), Integer.valueOf(iArr[i5]), Integer.valueOf(this.OooO0o[i5].size()), Integer.valueOf(iArr2[i5]), Integer.valueOf(size));
            }
        }
        if (!this.OooO0o[1].isEmpty()) {
            this.OooO0o[0].put(o0O0OOo[1].OooO0O0, C3855OooO0Oo.OooO(iArr[1], this.OooO0oo));
        }
        if (!this.OooO0o[2].isEmpty()) {
            this.OooO0o[0].put(o0O0OOo[2].OooO0O0, C3855OooO0Oo.OooO(iArr[2], this.OooO0oo));
        }
        if (!this.OooO0o[3].isEmpty()) {
            this.OooO0o[1].put(o0O0OOo[3].OooO0O0, C3855OooO0Oo.OooO(iArr[3], this.OooO0oo));
        }
        int i6 = this.OooO0Oo;
        if (i6 == 4) {
            oooO0OO.OooO0oo(size);
            oooO0OO.write(o0O0Oo0o);
        } else if (i6 == 13) {
            oooO0OO.OooO0OO(size);
            oooO0OO.write(o00ooO);
        } else if (i6 == 14) {
            oooO0OO.write(o00ooo00);
            oooO0OO.OooO0OO(size);
        }
        oooO0OO.OooO0Oo(this.OooO0oo == ByteOrder.BIG_ENDIAN ? o0O0000o : o0O0000O);
        oooO0OO.OooO00o(this.OooO0oo);
        oooO0OO.OooO0oo(42);
        oooO0OO.OooO0o0(8L);
        for (int i7 = 0; i7 < o0O0OOOo.length; i7++) {
            if (!this.OooO0o[i7].isEmpty()) {
                oooO0OO.OooO0oo(this.OooO0o[i7].size());
                int size2 = iArr[i7] + 2 + (this.OooO0o[i7].size() * 12) + 4;
                for (Map.Entry<String, C3855OooO0Oo> entry2 : this.OooO0o[i7].entrySet()) {
                    int i8 = o0O0OOoo[i7].get(entry2.getKey()).OooO00o;
                    C3855OooO0Oo value = entry2.getValue();
                    int iOooOOoo2 = value.OooOOoo();
                    oooO0OO.OooO0oo(i8);
                    oooO0OO.OooO0oo(value.OooO00o);
                    oooO0OO.OooO0OO(value.OooO0O0);
                    if (iOooOOoo2 > 4) {
                        oooO0OO.OooO0o0(size2);
                        size2 += iOooOOoo2;
                    } else {
                        oooO0OO.write(value.OooO0Oo);
                        if (iOooOOoo2 < 4) {
                            while (iOooOOoo2 < 4) {
                                oooO0OO.OooO0O0(0);
                                iOooOOoo2++;
                            }
                        }
                    }
                }
                if (i7 != 0 || this.OooO0o[4].isEmpty()) {
                    oooO0OO.OooO0o0(0L);
                } else {
                    oooO0OO.OooO0o0(iArr[4]);
                }
                Iterator<Map.Entry<String, C3855OooO0Oo>> it2 = this.OooO0o[i7].entrySet().iterator();
                while (it2.hasNext()) {
                    byte[] bArr = it2.next().getValue().OooO0Oo;
                    if (bArr.length > 4) {
                        oooO0OO.write(bArr, 0, bArr.length);
                    }
                }
            }
        }
        if (this.OooO) {
            oooO0OO.write(Oooo00O());
        }
        if (this.OooO0Oo == 14 && size % 2 == 1) {
            oooO0OO.OooO0O0(0);
        }
        oooO0OO.OooO00o(ByteOrder.BIG_ENDIAN);
        return size;
    }

    public final void o000OOo(OooO oooO, int i) throws Throwable {
        StringBuilder sb;
        String string;
        C3855OooO0Oo c3855OooO0OoOooOOO0;
        C3855OooO0Oo c3855OooO0OoOooOOO1;
        C3855OooO0Oo c3855OooO0Oo = this.OooO0o[i].get(o000oo0);
        C3855OooO0Oo c3855OooO0Oo2 = this.OooO0o[i].get(o000ooo);
        C3855OooO0Oo c3855OooO0Oo3 = this.OooO0o[i].get(o000ooOO);
        C3855OooO0Oo c3855OooO0Oo4 = this.OooO0o[i].get(o000ooO);
        C3855OooO0Oo c3855OooO0Oo5 = this.OooO0o[i].get(o000ooo0);
        if (c3855OooO0Oo == null) {
            if (c3855OooO0Oo2 == null || c3855OooO0Oo3 == null || c3855OooO0Oo4 == null || c3855OooO0Oo5 == null) {
                o00Ooo(oooO, i);
                return;
            }
            int iOooOOOo = c3855OooO0Oo2.OooOOOo(this.OooO0oo);
            int iOooOOOo2 = c3855OooO0Oo4.OooOOOo(this.OooO0oo);
            int iOooOOOo3 = c3855OooO0Oo5.OooOOOo(this.OooO0oo);
            int iOooOOOo4 = c3855OooO0Oo3.OooOOOo(this.OooO0oo);
            if (iOooOOOo2 <= iOooOOOo || iOooOOOo3 <= iOooOOOo4) {
                return;
            }
            C3855OooO0Oo c3855OooO0OoOooOOO2 = C3855OooO0Oo.OooOOO0(iOooOOOo2 - iOooOOOo, this.OooO0oo);
            C3855OooO0Oo c3855OooO0OoOooOOO3 = C3855OooO0Oo.OooOOO0(iOooOOOo3 - iOooOOOo4, this.OooO0oo);
            this.OooO0o[i].put(OooOoO0, c3855OooO0OoOooOOO2);
            this.OooO0o[i].put(OooOo, c3855OooO0OoOooOOO3);
            return;
        }
        if (c3855OooO0Oo.OooO00o == 5) {
            C3858OooO0oo[] c3858OooO0ooArr = (C3858OooO0oo[]) c3855OooO0Oo.OooOOo(this.OooO0oo);
            if (c3858OooO0ooArr == null || c3858OooO0ooArr.length != 2) {
                sb = new StringBuilder();
                sb.append("Invalid crop size values. cropSize=");
                string = Arrays.toString(c3858OooO0ooArr);
                sb.append(string);
                return;
            }
            c3855OooO0OoOooOOO0 = C3855OooO0Oo.OooOO0O(c3858OooO0ooArr[0], this.OooO0oo);
            c3855OooO0OoOooOOO1 = C3855OooO0Oo.OooOO0O(c3858OooO0ooArr[1], this.OooO0oo);
            this.OooO0o[i].put(OooOo, c3855OooO0OoOooOOO0);
            this.OooO0o[i].put(OooOoO0, c3855OooO0OoOooOOO1);
        }
        int[] iArr = (int[]) c3855OooO0Oo.OooOOo(this.OooO0oo);
        if (iArr == null || iArr.length != 2) {
            sb = new StringBuilder();
            sb.append("Invalid crop size values. cropSize=");
            string = Arrays.toString(iArr);
            sb.append(string);
            return;
        }
        c3855OooO0OoOooOOO0 = C3855OooO0Oo.OooOOO0(iArr[0], this.OooO0oo);
        c3855OooO0OoOooOOO1 = C3855OooO0Oo.OooOOO0(iArr[1], this.OooO0oo);
        this.OooO0o[i].put(OooOo, c3855OooO0OoOooOOO0);
        this.OooO0o[i].put(OooOoO0, c3855OooO0OoOooOOO1);
    }

    public final boolean o000oOoO(byte[] bArr) throws IOException {
        byte[] bytes = o00oo00O.getBytes(Charset.defaultCharset());
        for (int i = 0; i < bytes.length; i++) {
            if (bArr[i] != bytes[i]) {
                return false;
            }
        }
        return true;
    }

    public final void o00O0O(int i, String str, String str2) {
        if (this.OooO0o[i].isEmpty() || this.OooO0o[i].get(str) == null) {
            return;
        }
        HashMap<String, C3855OooO0Oo> map = this.OooO0o[i];
        map.put(str2, map.get(str));
        this.OooO0o[i].remove(str);
    }

    public void o00Oo0() {
        o0ooOOo(OooOoo, Integer.toString(1));
    }

    public final void o00Ooo(OooO oooO, int i) throws Throwable {
        C3855OooO0Oo c3855OooO0Oo = this.OooO0o[i].get(OooOoO0);
        C3855OooO0Oo c3855OooO0Oo2 = this.OooO0o[i].get(OooOo);
        if (c3855OooO0Oo == null || c3855OooO0Oo2 == null) {
            C3855OooO0Oo c3855OooO0Oo3 = this.OooO0o[i].get(Oooo0oO);
            C3855OooO0Oo c3855OooO0Oo4 = this.OooO0o[i].get(Oooo0oo);
            if (c3855OooO0Oo3 == null || c3855OooO0Oo4 == null) {
                return;
            }
            int iOooOOOo = c3855OooO0Oo3.OooOOOo(this.OooO0oo);
            int iOooOOOo2 = c3855OooO0Oo3.OooOOOo(this.OooO0oo);
            oooO.OooO0o0(iOooOOOo);
            byte[] bArr = new byte[iOooOOOo2];
            oooO.read(bArr);
            OooOo00(new OooO0O0(bArr), iOooOOOo, i);
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0027 A[PHI: r0 r2
      0x0027: PHI (r0v10 int) = (r0v7 int), (r0v14 int) binds: [B:13:0x004c, B:7:0x0025] A[DONT_GENERATE, DONT_INLINE]
      0x0027: PHI (r2v3 java.util.List<java.lang.Integer>) = (r2v1 java.util.List<java.lang.Integer>), (r2v0 java.util.List<java.lang.Integer>) binds: [B:13:0x004c, B:7:0x0025] A[DONT_GENERATE, DONT_INLINE]] */
    public void o00o0O(int i) {
        int iIndexOf;
        if (i % 90 != 0) {
            throw new IllegalArgumentException("degree should be a multiple of 90");
        }
        int iOooOO0o = OooOO0o(OooOoo, 1);
        List<Integer> list = o00O0O0o;
        int iIntValue = 0;
        if (list.contains(Integer.valueOf(iOooOO0o))) {
            iIndexOf = (list.indexOf(Integer.valueOf(iOooOO0o)) + (i / 90)) % 4;
            if (iIndexOf < 0) {
                iIntValue = 4;
            }
            iIntValue = list.get(iIndexOf + iIntValue).intValue();
        } else {
            list = o00O0OO0;
            if (list.contains(Integer.valueOf(iOooOO0o))) {
                iIndexOf = (list.indexOf(Integer.valueOf(iOooOO0o)) + (i / 90)) % 4;
                if (iIndexOf < 0) {
                    iIntValue = 4;
                }
                iIntValue = list.get(iIndexOf + iIntValue).intValue();
            }
        }
        o0ooOOo(OooOoo, Integer.toString(iIntValue));
    }

    public final void o00oO0O(InputStream inputStream, OutputStream outputStream) throws Throwable {
        int i;
        int i2;
        int i3;
        if (OooOo0o) {
            StringBuilder sb = new StringBuilder();
            sb.append("saveWebpAttributes starting with (inputStream: ");
            sb.append(inputStream);
            sb.append(", outputStream: ");
            sb.append(outputStream);
            sb.append(C5333v7.OooO0Oo);
        }
        ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
        OooO0O0 oooO0O0 = new OooO0O0(inputStream, byteOrder);
        OooO0OO oooO0OO = new OooO0OO(outputStream, byteOrder);
        byte[] bArr = o00ooOo;
        C3859oOoOOoO0.OooO0o(oooO0O0, oooO0OO, bArr.length);
        byte[] bArr2 = o00ooOoO;
        oooO0O0.OooO0Oo(bArr2.length + 4);
        ByteArrayOutputStream byteArrayOutputStream = null;
        try {
            try {
                ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                try {
                    OooO0OO oooO0OO2 = new OooO0OO(byteArrayOutputStream2, byteOrder);
                    int i4 = this.OooOOOo;
                    if (i4 != 0) {
                        C3859oOoOOoO0.OooO0o(oooO0O0, oooO0OO2, (i4 - ((bArr.length + 4) + bArr2.length)) - 8);
                        oooO0O0.OooO0Oo(4);
                        int i5 = oooO0O0.readInt();
                        if (i5 % 2 != 0) {
                            i5++;
                        }
                        oooO0O0.OooO0Oo(i5);
                    } else {
                        byte[] bArr3 = new byte[4];
                        if (oooO0O0.read(bArr3) != 4) {
                            throw new IOException("Encountered invalid length while parsing WebP chunk type");
                        }
                        byte[] bArr4 = o00ooo0o;
                        boolean z = true;
                        if (!Arrays.equals(bArr3, bArr4)) {
                            byte[] bArr5 = o00oooOO;
                            if (Arrays.equals(bArr3, bArr5) || Arrays.equals(bArr3, o00oooO)) {
                                int i6 = oooO0O0.readInt();
                                int i7 = i6 % 2 == 1 ? i6 + 1 : i6;
                                byte[] bArr6 = new byte[3];
                                if (Arrays.equals(bArr3, bArr5)) {
                                    oooO0O0.read(bArr6);
                                    byte[] bArr7 = new byte[3];
                                    if (oooO0O0.read(bArr7) != 3 || !Arrays.equals(o00ooo0, bArr7)) {
                                        throw new IOException("Encountered error while checking VP8 signature");
                                    }
                                    i = oooO0O0.readInt();
                                    i7 -= 10;
                                    i3 = (i << 2) >> 18;
                                    i2 = (i << 18) >> 18;
                                    z = false;
                                } else if (!Arrays.equals(bArr3, o00oooO)) {
                                    i = 0;
                                    z = false;
                                    i2 = 0;
                                    i3 = 0;
                                } else {
                                    if (oooO0O0.readByte() != 47) {
                                        throw new IOException("Encountered error while checking VP8L signature");
                                    }
                                    i = oooO0O0.readInt();
                                    i2 = (i & 16383) + 1;
                                    i3 = ((i & 268419072) >>> 14) + 1;
                                    if ((i & 268435456) == 0) {
                                        z = false;
                                    }
                                    i7 -= 5;
                                }
                                oooO0OO2.write(bArr4);
                                oooO0OO2.OooO0OO(10);
                                byte[] bArr8 = new byte[10];
                                if (z) {
                                    bArr8[0] = (byte) (bArr8[0] | 16);
                                }
                                bArr8[0] = (byte) (bArr8[0] | 8);
                                int i8 = i2 - 1;
                                int i9 = i3 - 1;
                                bArr8[4] = (byte) i8;
                                bArr8[5] = (byte) (i8 >> 8);
                                bArr8[6] = (byte) (i8 >> 16);
                                bArr8[7] = (byte) i9;
                                bArr8[8] = (byte) (i9 >> 8);
                                bArr8[9] = (byte) (i9 >> 16);
                                oooO0OO2.write(bArr8);
                                oooO0OO2.write(bArr3);
                                oooO0OO2.OooO0OO(i6);
                                if (Arrays.equals(bArr3, bArr5)) {
                                    oooO0OO2.write(bArr6);
                                    oooO0OO2.write(o00ooo0);
                                } else {
                                    if (Arrays.equals(bArr3, o00oooO)) {
                                        oooO0OO2.write(47);
                                    }
                                    C3859oOoOOoO0.OooO0o(oooO0O0, oooO0OO2, i7);
                                }
                                oooO0OO2.OooO0OO(i);
                                C3859oOoOOoO0.OooO0o(oooO0O0, oooO0OO2, i7);
                            }
                            C3859oOoOOoO0.OooO0o0(oooO0O0, oooO0OO2);
                            int size = byteArrayOutputStream2.size();
                            byte[] bArr9 = o00ooOoO;
                            oooO0OO.OooO0OO(size + bArr9.length);
                            oooO0OO.write(bArr9);
                            byteArrayOutputStream2.writeTo(oooO0OO);
                            C3859oOoOOoO0.OooO0OO(byteArrayOutputStream2);
                        }
                        int i10 = oooO0O0.readInt();
                        byte[] bArr10 = new byte[i10 % 2 == 1 ? i10 + 1 : i10];
                        oooO0O0.read(bArr10);
                        byte b = (byte) (8 | bArr10[0]);
                        bArr10[0] = b;
                        boolean z2 = ((b >> 1) & 1) == 1;
                        oooO0OO2.write(bArr4);
                        oooO0OO2.OooO0OO(i10);
                        oooO0OO2.write(bArr10);
                        if (z2) {
                            OooO0Oo(oooO0O0, oooO0OO2, o00oooOo, null);
                            while (true) {
                                byte[] bArr11 = new byte[4];
                                inputStream.read(bArr11);
                                if (!Arrays.equals(bArr11, o00oooo0)) {
                                    break;
                                } else {
                                    OooO0o0(oooO0O0, oooO0OO2, bArr11);
                                }
                            }
                        } else {
                            OooO0Oo(oooO0O0, oooO0OO2, o00oooOO, o00oooO);
                        }
                    }
                    o000000O(oooO0OO2);
                    C3859oOoOOoO0.OooO0o0(oooO0O0, oooO0OO2);
                    int size2 = byteArrayOutputStream2.size();
                    byte[] bArr12 = o00ooOoO;
                    oooO0OO.OooO0OO(size2 + bArr12.length);
                    oooO0OO.write(bArr12);
                    byteArrayOutputStream2.writeTo(oooO0OO);
                    C3859oOoOOoO0.OooO0OO(byteArrayOutputStream2);
                } catch (Exception e) {
                    e = e;
                    byteArrayOutputStream = byteArrayOutputStream2;
                    throw new IOException("Failed to save WebP file", e);
                } catch (Throwable th) {
                    th = th;
                    byteArrayOutputStream = byteArrayOutputStream2;
                    C3859oOoOOoO0.OooO0OO(byteArrayOutputStream);
                    throw th;
                }
            } catch (Exception e2) {
                e = e2;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public final void o00oO0o(InputStream inputStream, OutputStream outputStream) throws Throwable {
        if (OooOo0o) {
            StringBuilder sb = new StringBuilder();
            sb.append("savePngAttributes starting with (inputStream: ");
            sb.append(inputStream);
            sb.append(", outputStream: ");
            sb.append(outputStream);
            sb.append(C5333v7.OooO0Oo);
        }
        OooO0O0 oooO0O0 = new OooO0O0(inputStream);
        ByteOrder byteOrder = ByteOrder.BIG_ENDIAN;
        OooO0OO oooO0OO = new OooO0OO(outputStream, byteOrder);
        byte[] bArr = o00ooO0o;
        C3859oOoOOoO0.OooO0o(oooO0O0, oooO0OO, bArr.length);
        int i = this.OooOOOo;
        if (i == 0) {
            int i2 = oooO0O0.readInt();
            oooO0OO.OooO0OO(i2);
            C3859oOoOOoO0.OooO0o(oooO0O0, oooO0OO, i2 + 8);
        } else {
            C3859oOoOOoO0.OooO0o(oooO0O0, oooO0OO, (i - bArr.length) - 8);
            oooO0O0.OooO0Oo(oooO0O0.readInt() + 8);
        }
        ByteArrayOutputStream byteArrayOutputStream = null;
        try {
            ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
            try {
                OooO0OO oooO0OO2 = new OooO0OO(byteArrayOutputStream2, byteOrder);
                o000000O(oooO0OO2);
                byte[] byteArray = ((ByteArrayOutputStream) oooO0OO2.OooOOoo).toByteArray();
                oooO0OO.write(byteArray);
                CRC32 crc32 = new CRC32();
                crc32.update(byteArray, 4, byteArray.length - 4);
                oooO0OO.OooO0OO((int) crc32.getValue());
                C3859oOoOOoO0.OooO0OO(byteArrayOutputStream2);
                C3859oOoOOoO0.OooO0o0(oooO0O0, oooO0OO);
            } catch (Throwable th) {
                th = th;
                byteArrayOutputStream = byteArrayOutputStream2;
                C3859oOoOOoO0.OooO0OO(byteArrayOutputStream);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:70:0x00f1 A[Catch: all -> 0x0101, Exception -> 0x0104, TryCatch #20 {Exception -> 0x0104, all -> 0x0101, blocks: (B:68:0x00ed, B:70:0x00f1, B:77:0x010e, B:76:0x0106), top: B:120:0x00ed }] */
    /* JADX WARN: Code duplicated, block: B:76:0x0106 A[Catch: all -> 0x0101, Exception -> 0x0104, TryCatch #20 {Exception -> 0x0104, all -> 0x0101, blocks: (B:68:0x00ed, B:70:0x00f1, B:77:0x010e, B:76:0x0106), top: B:120:0x00ed }] */
    /* JADX WARN: Code duplicated, block: B:92:0x0152  */
    public void o00ooo() throws Throwable {
        FileOutputStream fileOutputStream;
        FileInputStream fileInputStream;
        FileOutputStream fileOutputStream2;
        Exception exc;
        FileOutputStream fileOutputStream3;
        InputStream fileInputStream2;
        Exception e;
        FileOutputStream fileOutputStream4;
        if (!OoooOoO(this.OooO0Oo)) {
            throw new IOException("ExifInterface only supports saving attributes for JPEG, PNG, and WebP formats.");
        }
        if (this.OooO0O0 == null && this.OooO00o == null) {
            throw new IOException("ExifInterface does not support saving attributes for the current input.");
        }
        if (this.OooO && this.OooOO0 && !this.OooOO0O) {
            throw new IOException("ExifInterface does not support saving attributes when the image file has non-consecutive thumbnail strips");
        }
        this.OooOo00 = true;
        this.OooOOO = OooOooo();
        InputStream inputStream = null;
        try {
            File fileCreateTempFile = File.createTempFile("temp", "tmp");
            if (this.OooO00o != null) {
                fileInputStream = new FileInputStream(this.OooO00o);
            } else {
                C3859oOoOOoO0.OooO00o.OooO0OO(this.OooO0O0, 0L, OsConstants.SEEK_SET);
                fileInputStream = new FileInputStream(this.OooO0O0);
            }
            try {
                fileOutputStream = new FileOutputStream(fileCreateTempFile);
                try {
                    C3859oOoOOoO0.OooO0o0(fileInputStream, fileOutputStream);
                    C3859oOoOOoO0.OooO0OO(fileInputStream);
                    C3859oOoOOoO0.OooO0OO(fileOutputStream);
                    try {
                        try {
                            try {
                                FileInputStream fileInputStream3 = new FileInputStream(fileCreateTempFile);
                                try {
                                    if (this.OooO00o != null) {
                                        fileOutputStream3 = new FileOutputStream(this.OooO00o);
                                    } else {
                                        C3859oOoOOoO0.OooO00o.OooO0OO(this.OooO0O0, 0L, OsConstants.SEEK_SET);
                                        fileOutputStream3 = new FileOutputStream(this.OooO0O0);
                                    }
                                    try {
                                        BufferedInputStream bufferedInputStream = new BufferedInputStream(fileInputStream3);
                                        try {
                                            BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(fileOutputStream3);
                                            try {
                                                int i = this.OooO0Oo;
                                                if (i == 4) {
                                                    oo000o(bufferedInputStream, bufferedOutputStream);
                                                } else if (i == 13) {
                                                    o00oO0o(bufferedInputStream, bufferedOutputStream);
                                                } else if (i == 14) {
                                                    o00oO0O(bufferedInputStream, bufferedOutputStream);
                                                }
                                                C3859oOoOOoO0.OooO0OO(bufferedInputStream);
                                                C3859oOoOOoO0.OooO0OO(bufferedOutputStream);
                                                fileCreateTempFile.delete();
                                                this.OooOOO = null;
                                            } catch (Exception e2) {
                                                exc = e2;
                                                inputStream = fileInputStream3;
                                                try {
                                                    fileInputStream2 = new FileInputStream(fileCreateTempFile);
                                                    try {
                                                        if (this.OooO00o == null) {
                                                            C3859oOoOOoO0.OooO00o.OooO0OO(this.OooO0O0, 0L, OsConstants.SEEK_SET);
                                                            fileOutputStream4 = new FileOutputStream(this.OooO0O0);
                                                        } else {
                                                            fileOutputStream4 = new FileOutputStream(this.OooO00o);
                                                        }
                                                        fileOutputStream3 = fileOutputStream4;
                                                        C3859oOoOOoO0.OooO0o0(fileInputStream2, fileOutputStream3);
                                                        C3859oOoOOoO0.OooO0OO(fileInputStream2);
                                                        C3859oOoOOoO0.OooO0OO(fileOutputStream3);
                                                        throw new IOException("Failed to save new file", exc);
                                                    } catch (Exception e3) {
                                                        e = e3;
                                                        try {
                                                            throw new IOException("Failed to save new file. Original file is stored in " + fileCreateTempFile.getAbsolutePath(), e);
                                                        } catch (Throwable th) {
                                                            th = th;
                                                            inputStream = fileInputStream2;
                                                            C3859oOoOOoO0.OooO0OO(inputStream);
                                                            C3859oOoOOoO0.OooO0OO(fileOutputStream3);
                                                            throw th;
                                                        }
                                                    } catch (Throwable th2) {
                                                        th = th2;
                                                        inputStream = fileInputStream2;
                                                        C3859oOoOOoO0.OooO0OO(inputStream);
                                                        C3859oOoOOoO0.OooO0OO(fileOutputStream3);
                                                        throw th;
                                                    }
                                                } catch (Exception e4) {
                                                    fileInputStream2 = inputStream;
                                                    e = e4;
                                                } catch (Throwable th3) {
                                                    th = th3;
                                                }
                                            }
                                        } catch (Exception e5) {
                                            inputStream = fileInputStream3;
                                            exc = e5;
                                        } catch (Throwable th4) {
                                            th = th4;
                                            inputStream = bufferedInputStream;
                                            C3859oOoOOoO0.OooO0OO(inputStream);
                                            C3859oOoOOoO0.OooO0OO(0);
                                            if (0 == 0) {
                                                fileCreateTempFile.delete();
                                            }
                                            throw th;
                                        }
                                    } catch (Exception e6) {
                                        inputStream = fileInputStream3;
                                        exc = e6;
                                    }
                                } catch (Exception e7) {
                                    e = e7;
                                    fileOutputStream2 = null;
                                    inputStream = fileInputStream3;
                                    exc = e;
                                    fileOutputStream3 = fileOutputStream2;
                                    fileInputStream2 = new FileInputStream(fileCreateTempFile);
                                    if (this.OooO00o == null) {
                                        C3859oOoOOoO0.OooO00o.OooO0OO(this.OooO0O0, 0L, OsConstants.SEEK_SET);
                                        fileOutputStream4 = new FileOutputStream(this.OooO0O0);
                                    } else {
                                        fileOutputStream4 = new FileOutputStream(this.OooO00o);
                                    }
                                    fileOutputStream3 = fileOutputStream4;
                                    C3859oOoOOoO0.OooO0o0(fileInputStream2, fileOutputStream3);
                                    C3859oOoOOoO0.OooO0OO(fileInputStream2);
                                    C3859oOoOOoO0.OooO0OO(fileOutputStream3);
                                    throw new IOException("Failed to save new file", exc);
                                }
                            } catch (Throwable th5) {
                                th = th5;
                                C3859oOoOOoO0.OooO0OO(inputStream);
                                C3859oOoOOoO0.OooO0OO(0);
                                if (0 == 0) {
                                    fileCreateTempFile.delete();
                                }
                                throw th;
                            }
                        } catch (Exception e8) {
                            e = e8;
                            fileOutputStream2 = null;
                        }
                    } catch (Throwable th6) {
                        th = th6;
                    }
                } catch (Exception e9) {
                    e = e9;
                    inputStream = fileInputStream;
                    try {
                        throw new IOException("Failed to copy original file to temp file", e);
                    } catch (Throwable th7) {
                        th = th7;
                        C3859oOoOOoO0.OooO0OO(inputStream);
                        C3859oOoOOoO0.OooO0OO(fileOutputStream);
                        throw th;
                    }
                } catch (Throwable th8) {
                    th = th8;
                    inputStream = fileInputStream;
                    C3859oOoOOoO0.OooO0OO(inputStream);
                    C3859oOoOOoO0.OooO0OO(fileOutputStream);
                    throw th;
                }
            } catch (Exception e10) {
                e = e10;
                fileOutputStream = null;
            } catch (Throwable th9) {
                th = th9;
                fileOutputStream = null;
            }
        } catch (Exception e11) {
            e = e11;
            fileOutputStream = null;
        } catch (Throwable th10) {
            th = th10;
            fileOutputStream = null;
        }
    }

    public final void o0O0O00(int i, int i2) throws Throwable {
        if (this.OooO0o[i].isEmpty() || this.OooO0o[i2].isEmpty()) {
            return;
        }
        C3855OooO0Oo c3855OooO0Oo = this.OooO0o[i].get(OooOoO0);
        C3855OooO0Oo c3855OooO0Oo2 = this.OooO0o[i].get(OooOo);
        C3855OooO0Oo c3855OooO0Oo3 = this.OooO0o[i2].get(OooOoO0);
        C3855OooO0Oo c3855OooO0Oo4 = this.OooO0o[i2].get(OooOo);
        if (c3855OooO0Oo == null || c3855OooO0Oo2 == null || c3855OooO0Oo3 == null || c3855OooO0Oo4 == null) {
            return;
        }
        int iOooOOOo = c3855OooO0Oo.OooOOOo(this.OooO0oo);
        int iOooOOOo2 = c3855OooO0Oo2.OooOOOo(this.OooO0oo);
        int iOooOOOo3 = c3855OooO0Oo3.OooOOOo(this.OooO0oo);
        int iOooOOOo4 = c3855OooO0Oo4.OooOOOo(this.OooO0oo);
        if (iOooOOOo >= iOooOOOo3 || iOooOOOo2 >= iOooOOOo4) {
            return;
        }
        HashMap<String, C3855OooO0Oo>[] mapArr = this.OooO0o;
        HashMap<String, C3855OooO0Oo> map = mapArr[i];
        mapArr[i] = mapArr[i2];
        mapArr[i2] = map;
    }

    public final void o0OO00O(OooO0O0 oooO0O0) throws Throwable {
        HashMap<String, C3855OooO0Oo> map = this.OooO0o[4];
        C3855OooO0Oo c3855OooO0Oo = map.get(OooOoOO);
        if (c3855OooO0Oo != null) {
            int iOooOOOo = c3855OooO0Oo.OooOOOo(this.OooO0oo);
            this.OooOOOO = iOooOOOo;
            if (iOooOOOo != 1) {
                if (iOooOOOo != 6) {
                    if (iOooOOOo != 7) {
                        return;
                    }
                }
            }
            if (OoooOo0(map)) {
                Oooo0o0(oooO0O0, map);
                return;
            }
            return;
        }
        this.OooOOOO = 6;
        Oooo0OO(oooO0O0, map);
    }

    public void o0OOO0o(Location location) {
        if (location == null) {
            return;
        }
        o0ooOOo(o000o0O0, location.getProvider());
        o0Oo0oo(location.getLatitude(), location.getLongitude());
        o0ooOO0(location.getAltitude());
        o0ooOOo(o000OOoO, "K");
        o0ooOOo(o000Oo00, new C3858OooO0oo((location.getSpeed() * TimeUnit.HOURS.toSeconds(1L)) / 1000.0f).toString());
        String[] strArrSplit = o0.format(new Date(location.getTime())).split("\\s+", -1);
        o0ooOOo(o000o0OO, strArrSplit[0]);
        o0ooOOo(o000OO00, strArrSplit[1]);
    }

    public void o0Oo0oo(double d, double d2) {
        if (d < -90.0d || d > 90.0d || Double.isNaN(d)) {
            throw new IllegalArgumentException("Latitude value " + d + " is not valid.");
        }
        if (d2 < -180.0d || d2 > 180.0d || Double.isNaN(d2)) {
            throw new IllegalArgumentException("Longitude value " + d2 + " is not valid.");
        }
        o0ooOOo(o000OO0O, d >= 0.0d ? "N" : o00o0OoO);
        o0ooOOo(o000O0O0, OooO0O0(Math.abs(d)));
        o0ooOOo(o000O0o0, d2 >= 0.0d ? o00o0Ooo : o00o0o00);
        o0ooOOo(o000O0oO, OooO0O0(Math.abs(d2)));
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0285  */
    /* JADX WARN: Code duplicated, block: B:102:0x0289  */
    /* JADX WARN: Code duplicated, block: B:116:0x02ca  */
    /* JADX WARN: Code duplicated, block: B:40:0x00f0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:41:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:44:0x0104  */
    /* JADX WARN: Code duplicated, block: B:45:0x010e  */
    /* JADX WARN: Code duplicated, block: B:47:0x0114  */
    /* JADX WARN: Code duplicated, block: B:49:0x011a  */
    /* JADX WARN: Code duplicated, block: B:50:0x012a  */
    /* JADX WARN: Code duplicated, block: B:53:0x0131  */
    /* JADX WARN: Code duplicated, block: B:55:0x013b  */
    /* JADX WARN: Code duplicated, block: B:56:0x013d  */
    /* JADX WARN: Code duplicated, block: B:57:0x0142  */
    /* JADX WARN: Code duplicated, block: B:63:0x018f  */
    /* JADX WARN: Code duplicated, block: B:66:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:69:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:71:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:73:0x01c2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:74:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:81:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:82:0x01da  */
    /* JADX WARN: Code duplicated, block: B:83:0x01df  */
    /* JADX WARN: Code duplicated, block: B:85:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:87:0x01fd  */
    /* JADX WARN: Code duplicated, block: B:90:0x0203  */
    /* JADX WARN: Code duplicated, block: B:92:0x0210  */
    /* JADX WARN: Code duplicated, block: B:94:0x021d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:95:0x021f  */
    /* JADX WARN: Code duplicated, block: B:96:0x023a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:97:0x023c  */
    /* JADX WARN: Code duplicated, block: B:99:0x0251  */
    public final void o0OoOo0(OooO oooO, int i) throws IOException {
        StringBuilder sb;
        String str;
        long j;
        boolean z;
        Integer num;
        long j2;
        int unsignedShort;
        long jOooO0O0;
        int i2;
        int i3 = 5;
        char c = 0;
        char c2 = 1;
        this.OooO0oO.add(Integer.valueOf(oooO.OooOo0));
        short s = oooO.readShort();
        if (OooOo0o) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("numberOfDirectoryEntry: ");
            sb2.append((int) s);
        }
        if (s <= 0) {
            return;
        }
        short s2 = 0;
        while (s2 < s) {
            int unsignedShort2 = oooO.readUnsignedShort();
            int unsignedShort3 = oooO.readUnsignedShort();
            int i4 = oooO.readInt();
            long jOooO00o = ((long) oooO.OooO00o()) + 4;
            OooO0o oooO0o = o0O0OOoO[i].get(Integer.valueOf(unsignedShort2));
            boolean z2 = OooOo0o;
            if (z2) {
                Integer numValueOf = Integer.valueOf(i);
                Integer numValueOf2 = Integer.valueOf(unsignedShort2);
                String str2 = oooO0o != null ? oooO0o.OooO0O0 : null;
                Integer numValueOf3 = Integer.valueOf(unsignedShort3);
                Integer numValueOf4 = Integer.valueOf(i4);
                Object[] objArr = new Object[i3];
                objArr[c] = numValueOf;
                objArr[c2] = numValueOf2;
                objArr[2] = str2;
                objArr[3] = numValueOf3;
                objArr[4] = numValueOf4;
                String.format("ifdType: %d, tagNumber: %d, tagName: %s, dataFormat: %d, numberOfComponents: %d", objArr);
            }
            if (oooO0o != null) {
                if (unsignedShort3 > 0) {
                    int[] iArr = o0oO0Ooo;
                    if (unsignedShort3 >= iArr.length) {
                        if (z2) {
                            StringBuilder sb3 = new StringBuilder();
                            sb3.append("Skip the tag entry since data format is invalid: ");
                            sb3.append(unsignedShort3);
                        }
                    } else if (oooO0o.OooO00o(unsignedShort3)) {
                        if (unsignedShort3 == 7) {
                            unsignedShort3 = oooO0o.OooO0OO;
                        }
                        j = ((long) iArr[unsignedShort3]) * ((long) i4);
                        if (j < 0 || j > 2147483647L) {
                            if (z2) {
                                StringBuilder sb4 = new StringBuilder();
                                sb4.append("Skip the tag entry since the number of components is invalid: ");
                                sb4.append(i4);
                            }
                            z = false;
                        } else {
                            z = true;
                        }
                    } else if (z2) {
                        StringBuilder sb5 = new StringBuilder();
                        sb5.append("Skip the tag entry since data format (");
                        sb5.append(o0O00Oo[unsignedShort3]);
                        sb5.append(") is unexpected for tag: ");
                        sb5.append(oooO0o.OooO0O0);
                    }
                } else if (z2) {
                    StringBuilder sb6 = new StringBuilder();
                    sb6.append("Skip the tag entry since data format is invalid: ");
                    sb6.append(unsignedShort3);
                }
                if (z) {
                    if (j > 4) {
                        i2 = oooO.readInt();
                        if (z2) {
                            StringBuilder sb7 = new StringBuilder();
                            sb7.append("seek to data offset: ");
                            sb7.append(i2);
                        }
                        if (this.OooO0Oo != 7) {
                            if (Ooooooo.equals(oooO0o.OooO0O0)) {
                                this.OooOOo0 = i2;
                            } else if (i != 6 && o000oo0O.equals(oooO0o.OooO0O0)) {
                                this.OooOOo = i2;
                                this.OooOOoo = i4;
                                C3855OooO0Oo c3855OooO0OoOooOOO0 = C3855OooO0Oo.OooOOO0(6, this.OooO0oo);
                                C3855OooO0Oo c3855OooO0OoOooO = C3855OooO0Oo.OooO(this.OooOOo, this.OooO0oo);
                                C3855OooO0Oo c3855OooO0OoOooO2 = C3855OooO0Oo.OooO(this.OooOOoo, this.OooO0oo);
                                this.OooO0o[4].put(OooOoOO, c3855OooO0OoOooOOO0);
                                this.OooO0o[4].put(Oooo0oO, c3855OooO0OoOooO);
                                this.OooO0o[4].put(Oooo0oo, c3855OooO0OoOooO2);
                            }
                        }
                        oooO.OooO0o0(i2);
                    } else {
                        s2 = s2;
                        jOooO00o = jOooO00o;
                        i4 = i4;
                    }
                    num = o0O0Oo0.get(Integer.valueOf(unsignedShort2));
                    if (z2) {
                        StringBuilder sb8 = new StringBuilder();
                        sb8.append("nextIfdType: ");
                        sb8.append(num);
                        sb8.append(" byteCount: ");
                        sb8.append(j);
                    }
                    if (num != null) {
                        if (unsignedShort3 != 3) {
                            if (unsignedShort3 != 4) {
                                jOooO0O0 = oooO.OooO0O0();
                            } else if (unsignedShort3 == 8) {
                                unsignedShort = oooO.readShort();
                            } else if (unsignedShort3 != 9 || unsignedShort3 == 13) {
                                unsignedShort = oooO.readInt();
                            } else {
                                jOooO0O0 = -1;
                            }
                            if (z2) {
                                String.format("Offset: %d, tagName: %s", Long.valueOf(jOooO0O0), oooO0o.OooO0O0);
                            }
                            if (jOooO0O0 > 0) {
                                if (!this.OooO0oO.contains(Integer.valueOf((int) jOooO0O0))) {
                                    oooO.OooO0o0(jOooO0O0);
                                    o0OoOo0(oooO, num.intValue());
                                } else if (z2) {
                                    StringBuilder sb9 = new StringBuilder();
                                    sb9.append("Skip jump into the IFD since it has already been read: IfdType ");
                                    sb9.append(num);
                                    sb9.append(" (at ");
                                    sb9.append(jOooO0O0);
                                    sb9.append(C5333v7.OooO0Oo);
                                }
                            } else if (z2) {
                                StringBuilder sb10 = new StringBuilder();
                                sb10.append("Skip jump into the IFD since its offset is invalid: ");
                                sb10.append(jOooO0O0);
                            }
                            oooO.OooO0o0(jOooO00o);
                        } else {
                            unsignedShort = oooO.readUnsignedShort();
                        }
                        jOooO0O0 = unsignedShort;
                        if (z2) {
                            String.format("Offset: %d, tagName: %s", Long.valueOf(jOooO0O0), oooO0o.OooO0O0);
                        }
                        if (jOooO0O0 > 0) {
                            if (!this.OooO0oO.contains(Integer.valueOf((int) jOooO0O0))) {
                                oooO.OooO0o0(jOooO0O0);
                                o0OoOo0(oooO, num.intValue());
                            } else if (z2) {
                                StringBuilder sb11 = new StringBuilder();
                                sb11.append("Skip jump into the IFD since it has already been read: IfdType ");
                                sb11.append(num);
                                sb11.append(" (at ");
                                sb11.append(jOooO0O0);
                                sb11.append(C5333v7.OooO0Oo);
                            }
                        } else if (z2) {
                            StringBuilder sb12 = new StringBuilder();
                            sb12.append("Skip jump into the IFD since its offset is invalid: ");
                            sb12.append(jOooO0O0);
                        }
                        oooO.OooO0o0(jOooO00o);
                    } else {
                        j2 = jOooO00o;
                        int iOooO00o = oooO.OooO00o() + this.OooOOOo;
                        byte[] bArr = new byte[(int) j];
                        oooO.readFully(bArr);
                        C3855OooO0Oo c3855OooO0Oo = new C3855OooO0Oo(unsignedShort3, i4, iOooO00o, bArr);
                        this.OooO0o[i].put(oooO0o.OooO0O0, c3855OooO0Oo);
                        if (o000oo00.equals(oooO0o.OooO0O0)) {
                            this.OooO0Oo = 3;
                        }
                        if (((!OoooOOO.equals(oooO0o.OooO0O0) || OoooOOo.equals(oooO0o.OooO0O0)) && c3855OooO0Oo.OooOOo0(this.OooO0oo).contains(o00ooO0)) || (OooOoOO.equals(oooO0o.OooO0O0) && c3855OooO0Oo.OooOOOo(this.OooO0oo) == 65535)) {
                            this.OooO0Oo = 8;
                        }
                        if (oooO.OooO00o() != j2) {
                            oooO.OooO0o0(j2);
                        }
                    }
                } else {
                    oooO.OooO0o0(jOooO00o);
                    s2 = s2;
                }
                s2 = (short) (s2 + 1);
                s = s;
                i3 = 5;
                c = 0;
                c2 = 1;
            } else if (z2) {
                StringBuilder sb13 = new StringBuilder();
                sb13.append("Skip the tag entry since tag number is not defined: ");
                sb13.append(unsignedShort2);
            }
            j = 0;
            z = false;
            if (z) {
                oooO.OooO0o0(jOooO00o);
                s2 = s2;
            } else {
                if (j > 4) {
                    i2 = oooO.readInt();
                    if (z2) {
                        StringBuilder sb14 = new StringBuilder();
                        sb14.append("seek to data offset: ");
                        sb14.append(i2);
                    }
                    if (this.OooO0Oo != 7) {
                        if (Ooooooo.equals(oooO0o.OooO0O0)) {
                            this.OooOOo0 = i2;
                        } else if (i != 6) {
                        }
                    }
                    oooO.OooO0o0(i2);
                } else {
                    s2 = s2;
                    jOooO00o = jOooO00o;
                    i4 = i4;
                }
                num = o0O0Oo0.get(Integer.valueOf(unsignedShort2));
                if (z2) {
                    StringBuilder sb15 = new StringBuilder();
                    sb15.append("nextIfdType: ");
                    sb15.append(num);
                    sb15.append(" byteCount: ");
                    sb15.append(j);
                }
                if (num != null) {
                    if (unsignedShort3 != 3) {
                        if (unsignedShort3 != 4) {
                            jOooO0O0 = oooO.OooO0O0();
                        } else if (unsignedShort3 == 8) {
                            if (unsignedShort3 != 9) {
                            }
                            unsignedShort = oooO.readInt();
                        } else {
                            unsignedShort = oooO.readShort();
                        }
                        if (z2) {
                            String.format("Offset: %d, tagName: %s", Long.valueOf(jOooO0O0), oooO0o.OooO0O0);
                        }
                        if (jOooO0O0 > 0) {
                            if (!this.OooO0oO.contains(Integer.valueOf((int) jOooO0O0))) {
                                oooO.OooO0o0(jOooO0O0);
                                o0OoOo0(oooO, num.intValue());
                            } else if (z2) {
                                StringBuilder sb16 = new StringBuilder();
                                sb16.append("Skip jump into the IFD since it has already been read: IfdType ");
                                sb16.append(num);
                                sb16.append(" (at ");
                                sb16.append(jOooO0O0);
                                sb16.append(C5333v7.OooO0Oo);
                            }
                        } else if (z2) {
                            StringBuilder sb17 = new StringBuilder();
                            sb17.append("Skip jump into the IFD since its offset is invalid: ");
                            sb17.append(jOooO0O0);
                        }
                        oooO.OooO0o0(jOooO00o);
                    } else {
                        unsignedShort = oooO.readUnsignedShort();
                    }
                    jOooO0O0 = unsignedShort;
                    if (z2) {
                        String.format("Offset: %d, tagName: %s", Long.valueOf(jOooO0O0), oooO0o.OooO0O0);
                    }
                    if (jOooO0O0 > 0) {
                        if (!this.OooO0oO.contains(Integer.valueOf((int) jOooO0O0))) {
                            oooO.OooO0o0(jOooO0O0);
                            o0OoOo0(oooO, num.intValue());
                        } else if (z2) {
                            StringBuilder sb18 = new StringBuilder();
                            sb18.append("Skip jump into the IFD since it has already been read: IfdType ");
                            sb18.append(num);
                            sb18.append(" (at ");
                            sb18.append(jOooO0O0);
                            sb18.append(C5333v7.OooO0Oo);
                        }
                    } else if (z2) {
                        StringBuilder sb19 = new StringBuilder();
                        sb19.append("Skip jump into the IFD since its offset is invalid: ");
                        sb19.append(jOooO0O0);
                    }
                    oooO.OooO0o0(jOooO00o);
                } else {
                    j2 = jOooO00o;
                    int iOooO00o2 = oooO.OooO00o() + this.OooOOOo;
                    byte[] bArr2 = new byte[(int) j];
                    oooO.readFully(bArr2);
                    C3855OooO0Oo c3855OooO0Oo2 = new C3855OooO0Oo(unsignedShort3, i4, iOooO00o2, bArr2);
                    this.OooO0o[i].put(oooO0o.OooO0O0, c3855OooO0Oo2);
                    if (o000oo00.equals(oooO0o.OooO0O0)) {
                        this.OooO0Oo = 3;
                    }
                    if (!OoooOOO.equals(oooO0o.OooO0O0)) {
                    }
                    this.OooO0Oo = 8;
                    if (oooO.OooO00o() != j2) {
                        oooO.OooO0o0(j2);
                    }
                }
            }
            s2 = (short) (s2 + 1);
            s = s;
            i3 = 5;
            c = 0;
            c2 = 1;
        }
        int i5 = oooO.readInt();
        boolean z3 = OooOo0o;
        if (z3) {
            String.format("nextIfdOffset: %d", Integer.valueOf(i5));
        }
        long j3 = i5;
        if (j3 > 0) {
            if (!this.OooO0oO.contains(Integer.valueOf(i5))) {
                oooO.OooO0o0(j3);
                int i6 = 4;
                if (!this.OooO0o[4].isEmpty()) {
                    i6 = 5;
                    if (!this.OooO0o[5].isEmpty()) {
                        return;
                    }
                }
                o0OoOo0(oooO, i6);
                return;
            }
            if (!z3) {
                return;
            }
            sb = new StringBuilder();
            str = "Stop reading file since re-reading an IFD may cause an infinite loop: ";
        } else {
            if (!z3) {
                return;
            }
            sb = new StringBuilder();
            str = "Stop reading file since a wrong offset may cause an infinite loop: ";
        }
        sb.append(str);
        sb.append(i5);
    }

    public void o0ooOO0(double d) {
        String str = d >= 0.0d ? C1956k9.o0000Ooo : C3545oOO0ooOO.Oooo0OO;
        o0ooOOo(o000O, new C3858OooO0oo(Math.abs(d)).toString());
        o0ooOOo(o000O0oo, str);
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0271  */
    /* JADX WARN: Code duplicated, block: B:104:0x027c A[LOOP:4: B:102:0x0279->B:104:0x027c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:107:0x02ac  */
    /* JADX WARN: Code duplicated, block: B:110:0x02b8 A[LOOP:5: B:108:0x02b5->B:110:0x02b8, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:112:0x02ce  */
    /* JADX WARN: Code duplicated, block: B:115:0x02da A[LOOP:6: B:113:0x02d7->B:115:0x02da, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:117:0x02f0  */
    /* JADX WARN: Code duplicated, block: B:118:0x02fa  */
    /* JADX WARN: Code duplicated, block: B:123:0x00cd A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:23:0x006c  */
    /* JADX WARN: Code duplicated, block: B:30:0x0082  */
    /* JADX WARN: Code duplicated, block: B:32:0x008e  */
    /* JADX WARN: Code duplicated, block: B:33:0x0094  */
    /* JADX WARN: Code duplicated, block: B:40:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:48:0x0101  */
    /* JADX WARN: Code duplicated, block: B:49:0x0109  */
    /* JADX WARN: Code duplicated, block: B:51:0x011a  */
    /* JADX WARN: Code duplicated, block: B:79:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:82:0x01db  */
    /* JADX WARN: Code duplicated, block: B:84:0x01df  */
    /* JADX WARN: Code duplicated, block: B:85:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:88:0x01f9 A[LOOP:1: B:86:0x01f6->B:88:0x01f9, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:90:0x0213  */
    /* JADX WARN: Code duplicated, block: B:93:0x021e A[LOOP:2: B:91:0x021b->B:93:0x021e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:96:0x0250  */
    /* JADX WARN: Code duplicated, block: B:99:0x025b A[LOOP:3: B:97:0x0258->B:99:0x025b, LOOP_END] */
    /* JADX WARN: Failed to find 'out' block for switch in B:81:0x01d8. Please report as an issue. */
    /* JADX WARN: Instruction removed from duplicated block: B:33:0x0094, please report this as an issue */
    public void o0ooOOo(@InterfaceC1485da String str, @InterfaceC0711Ka String str2) {
        StringBuilder sb;
        int i;
        int i2;
        char c;
        int i3;
        OooO0o oooO0o;
        Pair<Integer, Integer> pairOooo0O0;
        int i4;
        HashMap<String, C3855OooO0Oo> map;
        C3855OooO0Oo c3855OooO0OoOooO00o;
        String[] strArrSplit;
        int[] iArr;
        int i5;
        String[] strArrSplit2;
        long[] jArr;
        int i6;
        String[] strArrSplit3;
        C3858OooO0oo[] c3858OooO0ooArr;
        int i7;
        String[] strArrSplit4;
        int[] iArr2;
        int i8;
        HashMap<String, C3855OooO0Oo> map2;
        C3855OooO0Oo c3855OooO0OoOooO0o0;
        String[] strArrSplit5;
        C3858OooO0oo[] c3858OooO0ooArr2;
        int i9;
        String[] strArrSplit6;
        double[] dArr;
        int i10;
        Matcher matcher;
        String str3 = str;
        String strReplaceAll = str2;
        if (str3 == null) {
            throw new NullPointerException("tag shouldn't be null");
        }
        if ((!OoooOO0.equals(str3) && !o00O0O.equals(str3) && !o00Oo0.equals(str3)) || strReplaceAll == null) {
            if (o0Oo0oo.equals(str3)) {
                str3 = o0OO00O;
            }
            i = 2;
            i2 = 1;
            if (strReplaceAll != null) {
                if (str3.equals(o000OO00)) {
                    matcher = o0O0oOoo.matcher(strReplaceAll);
                    if (matcher.find()) {
                        strReplaceAll = Integer.parseInt(matcher.group(1)) + "/1," + Integer.parseInt(matcher.group(2)) + "/1," + Integer.parseInt(matcher.group(3)) + "/1";
                    } else {
                        sb = new StringBuilder();
                    }
                } else {
                    strReplaceAll = new C3858OooO0oo(Double.parseDouble(strReplaceAll)).toString();
                }
            }
            c = 0;
            i3 = 0;
            while (i3 < o0O0OOOo.length) {
                if (i3 != 4) {
                    if (strReplaceAll != null) {
                        pairOooo0O0 = Oooo0O0(strReplaceAll);
                        if (oooO0o.OooO0OO != ((Integer) pairOooo0O0.first).intValue()) {
                            i4 = oooO0o.OooO0OO;
                            switch (i4) {
                                case 1:
                                    map = this.OooO0o[i3];
                                    c3855OooO0OoOooO00o = C3855OooO0Oo.OooO00o(strReplaceAll);
                                    map.put(str3, c3855OooO0OoOooO00o);
                                    break;
                                case 2:
                                case 7:
                                    map = this.OooO0o[i3];
                                    c3855OooO0OoOooO00o = C3855OooO0Oo.OooO0oo(strReplaceAll);
                                    map.put(str3, c3855OooO0OoOooO00o);
                                    break;
                                case 3:
                                    strArrSplit = strReplaceAll.split(",", -1);
                                    iArr = new int[strArrSplit.length];
                                    for (i5 = 0; i5 < strArrSplit.length; i5++) {
                                        iArr[i5] = Integer.parseInt(strArrSplit[i5]);
                                    }
                                    map = this.OooO0o[i3];
                                    c3855OooO0OoOooO00o = C3855OooO0Oo.OooOOO(iArr, this.OooO0oo);
                                    map.put(str3, c3855OooO0OoOooO00o);
                                    break;
                                case 4:
                                    strArrSplit2 = strReplaceAll.split(",", -1);
                                    jArr = new long[strArrSplit2.length];
                                    for (i6 = 0; i6 < strArrSplit2.length; i6++) {
                                        jArr[i6] = Long.parseLong(strArrSplit2[i6]);
                                    }
                                    map = this.OooO0o[i3];
                                    c3855OooO0OoOooO00o = C3855OooO0Oo.OooOO0(jArr, this.OooO0oo);
                                    map.put(str3, c3855OooO0OoOooO00o);
                                    break;
                                case 5:
                                    strArrSplit3 = strReplaceAll.split(",", -1);
                                    c3858OooO0ooArr = new C3858OooO0oo[strArrSplit3.length];
                                    i7 = 0;
                                    while (i7 < strArrSplit3.length) {
                                        String[] strArrSplit7 = strArrSplit3[i7].split("/", -1);
                                        c3858OooO0ooArr[i7] = new C3858OooO0oo((long) Double.parseDouble(strArrSplit7[c]), (long) Double.parseDouble(strArrSplit7[1]));
                                        i7++;
                                        c = 0;
                                    }
                                    map = this.OooO0o[i3];
                                    c3855OooO0OoOooO00o = C3855OooO0Oo.OooOO0o(c3858OooO0ooArr, this.OooO0oo);
                                    map.put(str3, c3855OooO0OoOooO00o);
                                    break;
                                case 6:
                                case 8:
                                case 11:
                                default:
                                    if (OooOo0o) {
                                        StringBuilder sb2 = new StringBuilder();
                                        sb2.append("Data format isn't one of expected formats: ");
                                        sb2.append(i4);
                                    }
                                    break;
                                case 9:
                                    strArrSplit4 = strReplaceAll.split(",", -1);
                                    iArr2 = new int[strArrSplit4.length];
                                    for (i8 = 0; i8 < strArrSplit4.length; i8++) {
                                        iArr2[i8] = Integer.parseInt(strArrSplit4[i8]);
                                    }
                                    map2 = this.OooO0o[i3];
                                    c3855OooO0OoOooO0o0 = C3855OooO0Oo.OooO0o0(iArr2, this.OooO0oo);
                                    map2.put(str3, c3855OooO0OoOooO0o0);
                                    break;
                                case 10:
                                    strArrSplit5 = strReplaceAll.split(",", -1);
                                    c3858OooO0ooArr2 = new C3858OooO0oo[strArrSplit5.length];
                                    i9 = 0;
                                    while (i9 < strArrSplit5.length) {
                                        String[] strArrSplit8 = strArrSplit5[i9].split("/", -1);
                                        c3858OooO0ooArr2[i9] = new C3858OooO0oo((long) Double.parseDouble(strArrSplit8[c]), (long) Double.parseDouble(strArrSplit8[i2]));
                                        i9++;
                                        strArrSplit5 = strArrSplit5;
                                        i2 = 1;
                                    }
                                    map2 = this.OooO0o[i3];
                                    c3855OooO0OoOooO0o0 = C3855OooO0Oo.OooO0oO(c3858OooO0ooArr2, this.OooO0oo);
                                    map2.put(str3, c3855OooO0OoOooO0o0);
                                    break;
                                case 12:
                                    strArrSplit6 = strReplaceAll.split(",", -1);
                                    dArr = new double[strArrSplit6.length];
                                    for (i10 = 0; i10 < strArrSplit6.length; i10++) {
                                        dArr[i10] = Double.parseDouble(strArrSplit6[i10]);
                                    }
                                    this.OooO0o[i3].put(str3, C3855OooO0Oo.OooO0OO(dArr, this.OooO0oo));
                                    break;
                            }
                        } else {
                            i4 = oooO0o.OooO0OO;
                            switch (i4) {
                                case 1:
                                    map = this.OooO0o[i3];
                                    c3855OooO0OoOooO00o = C3855OooO0Oo.OooO00o(strReplaceAll);
                                    map.put(str3, c3855OooO0OoOooO00o);
                                    break;
                                case 2:
                                case 7:
                                    map = this.OooO0o[i3];
                                    c3855OooO0OoOooO00o = C3855OooO0Oo.OooO0oo(strReplaceAll);
                                    map.put(str3, c3855OooO0OoOooO00o);
                                    break;
                                case 3:
                                    strArrSplit = strReplaceAll.split(",", -1);
                                    iArr = new int[strArrSplit.length];
                                    while (i5 < strArrSplit.length) {
                                        iArr[i5] = Integer.parseInt(strArrSplit[i5]);
                                    }
                                    map = this.OooO0o[i3];
                                    c3855OooO0OoOooO00o = C3855OooO0Oo.OooOOO(iArr, this.OooO0oo);
                                    map.put(str3, c3855OooO0OoOooO00o);
                                    break;
                                case 4:
                                    strArrSplit2 = strReplaceAll.split(",", -1);
                                    jArr = new long[strArrSplit2.length];
                                    while (i6 < strArrSplit2.length) {
                                        jArr[i6] = Long.parseLong(strArrSplit2[i6]);
                                    }
                                    map = this.OooO0o[i3];
                                    c3855OooO0OoOooO00o = C3855OooO0Oo.OooOO0(jArr, this.OooO0oo);
                                    map.put(str3, c3855OooO0OoOooO00o);
                                    break;
                                case 5:
                                    strArrSplit3 = strReplaceAll.split(",", -1);
                                    c3858OooO0ooArr = new C3858OooO0oo[strArrSplit3.length];
                                    i7 = 0;
                                    while (i7 < strArrSplit3.length) {
                                        String[] strArrSplit9 = strArrSplit3[i7].split("/", -1);
                                        c3858OooO0ooArr[i7] = new C3858OooO0oo((long) Double.parseDouble(strArrSplit9[c]), (long) Double.parseDouble(strArrSplit9[1]));
                                        i7++;
                                        c = 0;
                                    }
                                    map = this.OooO0o[i3];
                                    c3855OooO0OoOooO00o = C3855OooO0Oo.OooOO0o(c3858OooO0ooArr, this.OooO0oo);
                                    map.put(str3, c3855OooO0OoOooO00o);
                                    break;
                                case 6:
                                case 8:
                                case 11:
                                default:
                                    if (OooOo0o) {
                                        StringBuilder sb3 = new StringBuilder();
                                        sb3.append("Data format isn't one of expected formats: ");
                                        sb3.append(i4);
                                    }
                                    break;
                                case 9:
                                    strArrSplit4 = strReplaceAll.split(",", -1);
                                    iArr2 = new int[strArrSplit4.length];
                                    while (i8 < strArrSplit4.length) {
                                        iArr2[i8] = Integer.parseInt(strArrSplit4[i8]);
                                    }
                                    map2 = this.OooO0o[i3];
                                    c3855OooO0OoOooO0o0 = C3855OooO0Oo.OooO0o0(iArr2, this.OooO0oo);
                                    map2.put(str3, c3855OooO0OoOooO0o0);
                                    break;
                                case 10:
                                    strArrSplit5 = strReplaceAll.split(",", -1);
                                    c3858OooO0ooArr2 = new C3858OooO0oo[strArrSplit5.length];
                                    i9 = 0;
                                    while (i9 < strArrSplit5.length) {
                                        String[] strArrSplit10 = strArrSplit5[i9].split("/", -1);
                                        c3858OooO0ooArr2[i9] = new C3858OooO0oo((long) Double.parseDouble(strArrSplit10[c]), (long) Double.parseDouble(strArrSplit10[i2]));
                                        i9++;
                                        strArrSplit5 = strArrSplit5;
                                        i2 = 1;
                                    }
                                    map2 = this.OooO0o[i3];
                                    c3855OooO0OoOooO0o0 = C3855OooO0Oo.OooO0oO(c3858OooO0ooArr2, this.OooO0oo);
                                    map2.put(str3, c3855OooO0OoOooO0o0);
                                    break;
                                case 12:
                                    strArrSplit6 = strReplaceAll.split(",", -1);
                                    dArr = new double[strArrSplit6.length];
                                    while (i10 < strArrSplit6.length) {
                                        dArr[i10] = Double.parseDouble(strArrSplit6[i10]);
                                    }
                                    this.OooO0o[i3].put(str3, C3855OooO0Oo.OooO0OO(dArr, this.OooO0oo));
                                    break;
                            }
                        }
                    } else {
                        this.OooO0o[i3].remove(str3);
                    }
                } else if (strReplaceAll != null) {
                    pairOooo0O0 = Oooo0O0(strReplaceAll);
                    if (oooO0o.OooO0OO != ((Integer) pairOooo0O0.first).intValue()) {
                        i4 = oooO0o.OooO0OO;
                        switch (i4) {
                            case 1:
                                map = this.OooO0o[i3];
                                c3855OooO0OoOooO00o = C3855OooO0Oo.OooO00o(strReplaceAll);
                                map.put(str3, c3855OooO0OoOooO00o);
                                break;
                            case 2:
                            case 7:
                                map = this.OooO0o[i3];
                                c3855OooO0OoOooO00o = C3855OooO0Oo.OooO0oo(strReplaceAll);
                                map.put(str3, c3855OooO0OoOooO00o);
                                break;
                            case 3:
                                strArrSplit = strReplaceAll.split(",", -1);
                                iArr = new int[strArrSplit.length];
                                while (i5 < strArrSplit.length) {
                                    iArr[i5] = Integer.parseInt(strArrSplit[i5]);
                                }
                                map = this.OooO0o[i3];
                                c3855OooO0OoOooO00o = C3855OooO0Oo.OooOOO(iArr, this.OooO0oo);
                                map.put(str3, c3855OooO0OoOooO00o);
                                break;
                            case 4:
                                strArrSplit2 = strReplaceAll.split(",", -1);
                                jArr = new long[strArrSplit2.length];
                                while (i6 < strArrSplit2.length) {
                                    jArr[i6] = Long.parseLong(strArrSplit2[i6]);
                                }
                                map = this.OooO0o[i3];
                                c3855OooO0OoOooO00o = C3855OooO0Oo.OooOO0(jArr, this.OooO0oo);
                                map.put(str3, c3855OooO0OoOooO00o);
                                break;
                            case 5:
                                strArrSplit3 = strReplaceAll.split(",", -1);
                                c3858OooO0ooArr = new C3858OooO0oo[strArrSplit3.length];
                                i7 = 0;
                                while (i7 < strArrSplit3.length) {
                                    String[] strArrSplit11 = strArrSplit3[i7].split("/", -1);
                                    c3858OooO0ooArr[i7] = new C3858OooO0oo((long) Double.parseDouble(strArrSplit11[c]), (long) Double.parseDouble(strArrSplit11[1]));
                                    i7++;
                                    c = 0;
                                }
                                map = this.OooO0o[i3];
                                c3855OooO0OoOooO00o = C3855OooO0Oo.OooOO0o(c3858OooO0ooArr, this.OooO0oo);
                                map.put(str3, c3855OooO0OoOooO00o);
                                break;
                            case 6:
                            case 8:
                            case 11:
                            default:
                                if (OooOo0o) {
                                    StringBuilder sb4 = new StringBuilder();
                                    sb4.append("Data format isn't one of expected formats: ");
                                    sb4.append(i4);
                                }
                                break;
                            case 9:
                                strArrSplit4 = strReplaceAll.split(",", -1);
                                iArr2 = new int[strArrSplit4.length];
                                while (i8 < strArrSplit4.length) {
                                    iArr2[i8] = Integer.parseInt(strArrSplit4[i8]);
                                }
                                map2 = this.OooO0o[i3];
                                c3855OooO0OoOooO0o0 = C3855OooO0Oo.OooO0o0(iArr2, this.OooO0oo);
                                map2.put(str3, c3855OooO0OoOooO0o0);
                                break;
                            case 10:
                                strArrSplit5 = strReplaceAll.split(",", -1);
                                c3858OooO0ooArr2 = new C3858OooO0oo[strArrSplit5.length];
                                i9 = 0;
                                while (i9 < strArrSplit5.length) {
                                    String[] strArrSplit12 = strArrSplit5[i9].split("/", -1);
                                    c3858OooO0ooArr2[i9] = new C3858OooO0oo((long) Double.parseDouble(strArrSplit12[c]), (long) Double.parseDouble(strArrSplit12[i2]));
                                    i9++;
                                    strArrSplit5 = strArrSplit5;
                                    i2 = 1;
                                }
                                map2 = this.OooO0o[i3];
                                c3855OooO0OoOooO0o0 = C3855OooO0Oo.OooO0oO(c3858OooO0ooArr2, this.OooO0oo);
                                map2.put(str3, c3855OooO0OoOooO0o0);
                                break;
                            case 12:
                                strArrSplit6 = strReplaceAll.split(",", -1);
                                dArr = new double[strArrSplit6.length];
                                while (i10 < strArrSplit6.length) {
                                    dArr[i10] = Double.parseDouble(strArrSplit6[i10]);
                                }
                                this.OooO0o[i3].put(str3, C3855OooO0Oo.OooO0OO(dArr, this.OooO0oo));
                                break;
                        }
                    } else {
                        i4 = oooO0o.OooO0OO;
                        switch (i4) {
                            case 1:
                                map = this.OooO0o[i3];
                                c3855OooO0OoOooO00o = C3855OooO0Oo.OooO00o(strReplaceAll);
                                map.put(str3, c3855OooO0OoOooO00o);
                                break;
                            case 2:
                            case 7:
                                map = this.OooO0o[i3];
                                c3855OooO0OoOooO00o = C3855OooO0Oo.OooO0oo(strReplaceAll);
                                map.put(str3, c3855OooO0OoOooO00o);
                                break;
                            case 3:
                                strArrSplit = strReplaceAll.split(",", -1);
                                iArr = new int[strArrSplit.length];
                                while (i5 < strArrSplit.length) {
                                    iArr[i5] = Integer.parseInt(strArrSplit[i5]);
                                }
                                map = this.OooO0o[i3];
                                c3855OooO0OoOooO00o = C3855OooO0Oo.OooOOO(iArr, this.OooO0oo);
                                map.put(str3, c3855OooO0OoOooO00o);
                                break;
                            case 4:
                                strArrSplit2 = strReplaceAll.split(",", -1);
                                jArr = new long[strArrSplit2.length];
                                while (i6 < strArrSplit2.length) {
                                    jArr[i6] = Long.parseLong(strArrSplit2[i6]);
                                }
                                map = this.OooO0o[i3];
                                c3855OooO0OoOooO00o = C3855OooO0Oo.OooOO0(jArr, this.OooO0oo);
                                map.put(str3, c3855OooO0OoOooO00o);
                                break;
                            case 5:
                                strArrSplit3 = strReplaceAll.split(",", -1);
                                c3858OooO0ooArr = new C3858OooO0oo[strArrSplit3.length];
                                i7 = 0;
                                while (i7 < strArrSplit3.length) {
                                    String[] strArrSplit13 = strArrSplit3[i7].split("/", -1);
                                    c3858OooO0ooArr[i7] = new C3858OooO0oo((long) Double.parseDouble(strArrSplit13[c]), (long) Double.parseDouble(strArrSplit13[1]));
                                    i7++;
                                    c = 0;
                                }
                                map = this.OooO0o[i3];
                                c3855OooO0OoOooO00o = C3855OooO0Oo.OooOO0o(c3858OooO0ooArr, this.OooO0oo);
                                map.put(str3, c3855OooO0OoOooO00o);
                                break;
                            case 6:
                            case 8:
                            case 11:
                            default:
                                if (OooOo0o) {
                                    StringBuilder sb5 = new StringBuilder();
                                    sb5.append("Data format isn't one of expected formats: ");
                                    sb5.append(i4);
                                }
                                break;
                            case 9:
                                strArrSplit4 = strReplaceAll.split(",", -1);
                                iArr2 = new int[strArrSplit4.length];
                                while (i8 < strArrSplit4.length) {
                                    iArr2[i8] = Integer.parseInt(strArrSplit4[i8]);
                                }
                                map2 = this.OooO0o[i3];
                                c3855OooO0OoOooO0o0 = C3855OooO0Oo.OooO0o0(iArr2, this.OooO0oo);
                                map2.put(str3, c3855OooO0OoOooO0o0);
                                break;
                            case 10:
                                strArrSplit5 = strReplaceAll.split(",", -1);
                                c3858OooO0ooArr2 = new C3858OooO0oo[strArrSplit5.length];
                                i9 = 0;
                                while (i9 < strArrSplit5.length) {
                                    String[] strArrSplit14 = strArrSplit5[i9].split("/", -1);
                                    c3858OooO0ooArr2[i9] = new C3858OooO0oo((long) Double.parseDouble(strArrSplit14[c]), (long) Double.parseDouble(strArrSplit14[i2]));
                                    i9++;
                                    strArrSplit5 = strArrSplit5;
                                    i2 = 1;
                                }
                                map2 = this.OooO0o[i3];
                                c3855OooO0OoOooO0o0 = C3855OooO0Oo.OooO0oO(c3858OooO0ooArr2, this.OooO0oo);
                                map2.put(str3, c3855OooO0OoOooO0o0);
                                break;
                            case 12:
                                strArrSplit6 = strReplaceAll.split(",", -1);
                                dArr = new double[strArrSplit6.length];
                                while (i10 < strArrSplit6.length) {
                                    dArr[i10] = Double.parseDouble(strArrSplit6[i10]);
                                }
                                this.OooO0o[i3].put(str3, C3855OooO0Oo.OooO0OO(dArr, this.OooO0oo));
                                break;
                        }
                    }
                } else {
                    this.OooO0o[i3].remove(str3);
                }
                i3++;
                i = 2;
                c = 0;
                i2 = 1;
            }
            return;
        }
        boolean zFind = o0O0oo0.matcher(strReplaceAll).find();
        boolean zFind2 = o0O0oo.matcher(strReplaceAll).find();
        if (str2.length() == 19 && (zFind || zFind2)) {
            if (zFind2) {
                strReplaceAll = strReplaceAll.replaceAll("-", ":");
            }
            if (o0Oo0oo.equals(str3)) {
                str3 = o0OO00O;
            }
            i = 2;
            i2 = 1;
            if (strReplaceAll != null && o0OooO0.contains(str3)) {
                if (str3.equals(o000OO00)) {
                    matcher = o0O0oOoo.matcher(strReplaceAll);
                    if (matcher.find()) {
                        sb = new StringBuilder();
                    } else {
                        strReplaceAll = Integer.parseInt(matcher.group(1)) + "/1," + Integer.parseInt(matcher.group(2)) + "/1," + Integer.parseInt(matcher.group(3)) + "/1";
                    }
                } else {
                    try {
                        strReplaceAll = new C3858OooO0oo(Double.parseDouble(strReplaceAll)).toString();
                    } catch (NumberFormatException unused) {
                        sb = new StringBuilder();
                    }
                }
            }
            c = 0;
            i3 = 0;
            while (i3 < o0O0OOOo.length) {
                if ((i3 != 4 || this.OooO) && (oooO0o = o0O0OOoo[i3].get(str3)) != null) {
                    if (strReplaceAll != null) {
                        pairOooo0O0 = Oooo0O0(strReplaceAll);
                        if (oooO0o.OooO0OO != ((Integer) pairOooo0O0.first).intValue() || oooO0o.OooO0OO == ((Integer) pairOooo0O0.second).intValue()) {
                            i4 = oooO0o.OooO0OO;
                        } else {
                            int i11 = oooO0o.OooO0Oo;
                            if (i11 == -1 || !(i11 == ((Integer) pairOooo0O0.first).intValue() || oooO0o.OooO0Oo == ((Integer) pairOooo0O0.second).intValue())) {
                                int i12 = oooO0o.OooO0OO;
                                if (i12 == i2 || i12 == 7 || i12 == i) {
                                    i4 = i12;
                                } else if (OooOo0o) {
                                    StringBuilder sb6 = new StringBuilder();
                                    sb6.append("Given tag (");
                                    sb6.append(str3);
                                    sb6.append(") value didn't match with one of expected formats: ");
                                    String[] strArr = o0O00Oo;
                                    sb6.append(strArr[oooO0o.OooO0OO]);
                                    sb6.append(oooO0o.OooO0Oo == -1 ? "" : ", " + strArr[oooO0o.OooO0Oo]);
                                    sb6.append(" (guess: ");
                                    sb6.append(strArr[((Integer) pairOooo0O0.first).intValue()]);
                                    sb6.append(((Integer) pairOooo0O0.second).intValue() != -1 ? ", " + strArr[((Integer) pairOooo0O0.second).intValue()] : "");
                                    sb6.append(C5333v7.OooO0Oo);
                                }
                            } else {
                                i4 = oooO0o.OooO0Oo;
                            }
                        }
                        switch (i4) {
                            case 1:
                                map = this.OooO0o[i3];
                                c3855OooO0OoOooO00o = C3855OooO0Oo.OooO00o(strReplaceAll);
                                map.put(str3, c3855OooO0OoOooO00o);
                                break;
                            case 2:
                            case 7:
                                map = this.OooO0o[i3];
                                c3855OooO0OoOooO00o = C3855OooO0Oo.OooO0oo(strReplaceAll);
                                map.put(str3, c3855OooO0OoOooO00o);
                                break;
                            case 3:
                                strArrSplit = strReplaceAll.split(",", -1);
                                iArr = new int[strArrSplit.length];
                                while (i5 < strArrSplit.length) {
                                    iArr[i5] = Integer.parseInt(strArrSplit[i5]);
                                }
                                map = this.OooO0o[i3];
                                c3855OooO0OoOooO00o = C3855OooO0Oo.OooOOO(iArr, this.OooO0oo);
                                map.put(str3, c3855OooO0OoOooO00o);
                                break;
                            case 4:
                                strArrSplit2 = strReplaceAll.split(",", -1);
                                jArr = new long[strArrSplit2.length];
                                while (i6 < strArrSplit2.length) {
                                    jArr[i6] = Long.parseLong(strArrSplit2[i6]);
                                }
                                map = this.OooO0o[i3];
                                c3855OooO0OoOooO00o = C3855OooO0Oo.OooOO0(jArr, this.OooO0oo);
                                map.put(str3, c3855OooO0OoOooO00o);
                                break;
                            case 5:
                                strArrSplit3 = strReplaceAll.split(",", -1);
                                c3858OooO0ooArr = new C3858OooO0oo[strArrSplit3.length];
                                i7 = 0;
                                while (i7 < strArrSplit3.length) {
                                    String[] strArrSplit15 = strArrSplit3[i7].split("/", -1);
                                    c3858OooO0ooArr[i7] = new C3858OooO0oo((long) Double.parseDouble(strArrSplit15[c]), (long) Double.parseDouble(strArrSplit15[1]));
                                    i7++;
                                    c = 0;
                                }
                                map = this.OooO0o[i3];
                                c3855OooO0OoOooO00o = C3855OooO0Oo.OooOO0o(c3858OooO0ooArr, this.OooO0oo);
                                map.put(str3, c3855OooO0OoOooO00o);
                                break;
                            case 6:
                            case 8:
                            case 11:
                            default:
                                if (OooOo0o) {
                                    StringBuilder sb7 = new StringBuilder();
                                    sb7.append("Data format isn't one of expected formats: ");
                                    sb7.append(i4);
                                }
                                break;
                            case 9:
                                strArrSplit4 = strReplaceAll.split(",", -1);
                                iArr2 = new int[strArrSplit4.length];
                                while (i8 < strArrSplit4.length) {
                                    iArr2[i8] = Integer.parseInt(strArrSplit4[i8]);
                                }
                                map2 = this.OooO0o[i3];
                                c3855OooO0OoOooO0o0 = C3855OooO0Oo.OooO0o0(iArr2, this.OooO0oo);
                                map2.put(str3, c3855OooO0OoOooO0o0);
                                break;
                            case 10:
                                strArrSplit5 = strReplaceAll.split(",", -1);
                                c3858OooO0ooArr2 = new C3858OooO0oo[strArrSplit5.length];
                                i9 = 0;
                                while (i9 < strArrSplit5.length) {
                                    String[] strArrSplit16 = strArrSplit5[i9].split("/", -1);
                                    c3858OooO0ooArr2[i9] = new C3858OooO0oo((long) Double.parseDouble(strArrSplit16[c]), (long) Double.parseDouble(strArrSplit16[i2]));
                                    i9++;
                                    strArrSplit5 = strArrSplit5;
                                    i2 = 1;
                                }
                                map2 = this.OooO0o[i3];
                                c3855OooO0OoOooO0o0 = C3855OooO0Oo.OooO0oO(c3858OooO0ooArr2, this.OooO0oo);
                                map2.put(str3, c3855OooO0OoOooO0o0);
                                break;
                            case 12:
                                strArrSplit6 = strReplaceAll.split(",", -1);
                                dArr = new double[strArrSplit6.length];
                                while (i10 < strArrSplit6.length) {
                                    dArr[i10] = Double.parseDouble(strArrSplit6[i10]);
                                }
                                this.OooO0o[i3].put(str3, C3855OooO0Oo.OooO0OO(dArr, this.OooO0oo));
                                break;
                        }
                    } else {
                        this.OooO0o[i3].remove(str3);
                    }
                }
                i3++;
                i = 2;
                c = 0;
                i2 = 1;
            }
            return;
        }
        sb = new StringBuilder();
        sb.append("Invalid value for ");
        sb.append(str3);
        sb.append(" : ");
        sb.append(strReplaceAll);
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY})
    public void o0ooOoO(@InterfaceC1485da Long l) {
        if (l == null) {
            throw new NullPointerException("Timestamp should not be null.");
        }
        if (l.longValue() < 0) {
            throw new IllegalArgumentException("Timestamp should a positive value.");
        }
        String string = Long.toString(l.longValue() % 1000);
        for (int length = string.length(); length < 3; length++) {
            string = C1956k9.o0000Ooo + string;
        }
        o0ooOOo(OoooOO0, o0.format(new Date(l.longValue())));
        o0ooOOo(oo000o, string);
    }

    public final void oo000o(InputStream inputStream, OutputStream outputStream) throws IOException {
        if (OooOo0o) {
            StringBuilder sb = new StringBuilder();
            sb.append("saveJpegAttributes starting with (inputStream: ");
            sb.append(inputStream);
            sb.append(", outputStream: ");
            sb.append(outputStream);
            sb.append(C5333v7.OooO0Oo);
        }
        OooO0O0 oooO0O0 = new OooO0O0(inputStream);
        OooO0OO oooO0OO = new OooO0OO(outputStream, ByteOrder.BIG_ENDIAN);
        if (oooO0O0.readByte() != -1) {
            throw new IOException("Invalid marker");
        }
        oooO0OO.OooO0O0(-1);
        if (oooO0O0.readByte() != -40) {
            throw new IOException("Invalid marker");
        }
        oooO0OO.OooO0O0(-40);
        C3855OooO0Oo c3855OooO0OoRemove = (OooO(o00) == null || !this.OooOo0) ? null : this.OooO0o[0].remove(o00);
        oooO0OO.OooO0O0(-1);
        oooO0OO.OooO0O0(-31);
        o000000O(oooO0OO);
        if (c3855OooO0OoRemove != null) {
            this.OooO0o[0].put(o00, c3855OooO0OoRemove);
        }
        byte[] bArr = new byte[4096];
        while (oooO0O0.readByte() == -1) {
            byte b = oooO0O0.readByte();
            if (b == -39 || b == -38) {
                oooO0OO.OooO0O0(-1);
                oooO0OO.OooO0O0(b);
                C3859oOoOOoO0.OooO0o0(oooO0O0, oooO0OO);
                return;
            }
            if (b != -31) {
                oooO0OO.OooO0O0(-1);
                oooO0OO.OooO0O0(b);
                int unsignedShort = oooO0O0.readUnsignedShort();
                oooO0OO.OooO0oo(unsignedShort);
                int i = unsignedShort - 2;
                if (i < 0) {
                    throw new IOException("Invalid length");
                }
                while (i > 0) {
                    int i2 = oooO0O0.read(bArr, 0, Math.min(i, 4096));
                    if (i2 < 0) {
                        break;
                    }
                    oooO0OO.write(bArr, 0, i2);
                    i -= i2;
                }
            } else {
                int unsignedShort2 = oooO0O0.readUnsignedShort();
                int i3 = unsignedShort2 - 2;
                if (i3 < 0) {
                    throw new IOException("Invalid length");
                }
                byte[] bArr2 = new byte[6];
                if (i3 >= 6) {
                    if (oooO0O0.read(bArr2) != 6) {
                        throw new IOException("Invalid exif");
                    }
                    if (Arrays.equals(bArr2, o0O0Oo0o)) {
                        oooO0O0.OooO0Oo(unsignedShort2 - 8);
                    }
                }
                oooO0OO.OooO0O0(-1);
                oooO0OO.OooO0O0(b);
                oooO0OO.OooO0oo(unsignedShort2);
                if (i3 >= 6) {
                    i3 = unsignedShort2 - 8;
                    oooO0OO.write(bArr2);
                }
                while (i3 > 0) {
                    int i4 = oooO0O0.read(bArr, 0, Math.min(i3, 4096));
                    if (i4 < 0) {
                        break;
                    }
                    oooO0OO.write(bArr, 0, i4);
                    i3 -= i4;
                }
            }
        }
        throw new IOException("Invalid marker");
    }

    public final void ooOO(String str) {
        for (int i = 0; i < o0O0OOOo.length; i++) {
            this.OooO0o[i].remove(str);
        }
    }

    public C3854oOoOOo0o(@InterfaceC1485da FileDescriptor fileDescriptor) throws Throwable {
        boolean z;
        FileInputStream fileInputStream;
        Throwable th;
        OooO0o[][] oooO0oArr = o0O0OOOo;
        this.OooO0o = new HashMap[oooO0oArr.length];
        this.OooO0oO = new HashSet(oooO0oArr.length);
        this.OooO0oo = ByteOrder.BIG_ENDIAN;
        if (fileDescriptor == null) {
            throw new NullPointerException("fileDescriptor cannot be null");
        }
        this.OooO0OO = null;
        this.OooO00o = null;
        if (OoooOOo(fileDescriptor)) {
            this.OooO0O0 = fileDescriptor;
            try {
                fileDescriptor = C3859oOoOOoO0.OooO00o.OooO0O0(fileDescriptor);
                z = true;
            } catch (Exception e) {
                throw new IOException("Failed to duplicate file descriptor", e);
            }
        } else {
            this.OooO0O0 = null;
            z = false;
        }
        try {
            fileInputStream = new FileInputStream(fileDescriptor);
            try {
                OooooOO(fileInputStream);
                C3859oOoOOoO0.OooO0OO(fileInputStream);
                if (z) {
                    C3859oOoOOoO0.OooO0O0(fileDescriptor);
                }
            } catch (Throwable th2) {
                th = th2;
                C3859oOoOOoO0.OooO0OO(fileInputStream);
                if (z) {
                    C3859oOoOOoO0.OooO0O0(fileDescriptor);
                }
                throw th;
            }
        } catch (Throwable th3) {
            fileInputStream = null;
            th = th3;
        }
    }

    public C3854oOoOOo0o(@InterfaceC1485da InputStream inputStream) throws IOException {
        this(inputStream, 0);
    }

    public C3854oOoOOo0o(@InterfaceC1485da InputStream inputStream, int i) throws IOException {
        OooO0o[][] oooO0oArr = o0O0OOOo;
        this.OooO0o = new HashMap[oooO0oArr.length];
        this.OooO0oO = new HashSet(oooO0oArr.length);
        this.OooO0oo = ByteOrder.BIG_ENDIAN;
        if (inputStream == null) {
            throw new NullPointerException("inputStream cannot be null");
        }
        this.OooO00o = null;
        if (i == 1) {
            BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream, o0O0Oo0o.length);
            if (!Oooo(bufferedInputStream)) {
                return;
            }
            this.OooO0o0 = true;
            this.OooO0OO = null;
            this.OooO0O0 = null;
            inputStream = bufferedInputStream;
        } else {
            if (inputStream instanceof AssetManager.AssetInputStream) {
                this.OooO0OO = (AssetManager.AssetInputStream) inputStream;
            } else {
                if (inputStream instanceof FileInputStream) {
                    FileInputStream fileInputStream = (FileInputStream) inputStream;
                    if (OoooOOo(fileInputStream.getFD())) {
                        this.OooO0OO = null;
                        this.OooO0O0 = fileInputStream.getFD();
                    }
                }
                this.OooO0OO = null;
            }
            this.OooO0O0 = null;
        }
        OooooOO(inputStream);
    }

    public C3854oOoOOo0o(@InterfaceC1485da String str) throws Throwable {
        OooO0o[][] oooO0oArr = o0O0OOOo;
        this.OooO0o = new HashMap[oooO0oArr.length];
        this.OooO0oO = new HashSet(oooO0oArr.length);
        this.OooO0oo = ByteOrder.BIG_ENDIAN;
        if (str == null) {
            throw new NullPointerException("filename cannot be null");
        }
        Oooo0oo(str);
    }

    /* JADX INFO: renamed from: com.ninja.engine.oOoOOo0o$OooO00o */
    public class OooO00o extends MediaDataSource {
        public long OooOOoo;
        public final /* synthetic */ OooO OooOo00;

        public OooO00o(OooO oooO) {
            this.OooOo00 = oooO;
        }

        @Override // android.media.MediaDataSource
        public long getSize() throws IOException {
            return -1L;
        }

        @Override // android.media.MediaDataSource
        public int readAt(long j, byte[] bArr, int i, int i2) throws IOException {
            if (i2 == 0) {
                return 0;
            }
            if (j < 0) {
                return -1;
            }
            try {
                long j2 = this.OooOOoo;
                if (j2 != j) {
                    if (j2 >= 0 && j >= j2 + ((long) this.OooOo00.available())) {
                        return -1;
                    }
                    this.OooOo00.OooO0o0(j);
                    this.OooOOoo = j;
                }
                if (i2 > this.OooOo00.available()) {
                    i2 = this.OooOo00.available();
                }
                int i3 = this.OooOo00.read(bArr, i, i2);
                if (i3 >= 0) {
                    this.OooOOoo += (long) i3;
                    return i3;
                }
            } catch (IOException unused) {
            }
            this.OooOOoo = -1L;
            return -1;
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
        }
    }
}
