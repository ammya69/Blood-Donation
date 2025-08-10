# -----------------------------
# Project specific ProGuard rules
# -----------------------------

# Keep line number info for stack traces
-keepattributes SourceFile,LineNumberTable
-renamesourcefileattribute SourceFile

# -----------------------------------
# Firebase & Google Play Services
# -----------------------------------
-keep class com.google.firebase.** { *; }
-keep class com.google.android.gms.** { *; }
-dontwarn com.google.firebase.**
-dontwarn com.google.android.gms.**

# Google Maps
-keep class com.google.android.gms.maps.** { *; }
-dontwarn com.google.android.gms.maps.**

# -----------------------------------
# Jetpack Compose
# -----------------------------------
-keep class androidx.compose.** { *; }
-dontwarn androidx.compose.**

# Navigation
-keep class androidx.navigation.** { *; }
-dontwarn androidx.navigation.**

# Accompanist Permissions
-keep class com.google.accompanist.permissions.** { *; }
-dontwarn com.google.accompanist.permissions.**

# -----------------------------------
# Retrofit / OkHttp / JSON
# -----------------------------------
-keepattributes Signature
-keepattributes *Annotation*
-keep class retrofit2.** { *; }
-keepclasseswithmembers class * {
    @retrofit2.http.* <methods>;
}
-dontwarn retrofit2.**
-dontwarn okhttp3.**
-dontwarn okio.**
-dontwarn javax.annotation.**
-dontwarn org.conscrypt.**
-dontwarn org.bouncycastle.**
-dontwarn org.openjsse.**
-keep class org.json.** { *; }
-dontwarn org.json.**

# -----------------------------------
# Models & Data Classes
# -----------------------------------
# Keep all models in one go to avoid updating for each new class
-keep class com.example.blooddonation.models.** { *; }

# -----------------------------------
# UI & Application Classes
# -----------------------------------
-keep class com.example.blooddonation.ui.** { *; }
-keep class com.example.blooddonation.MainActivity { *; }
-keep class com.example.blooddonation.BloodDonationApp { *; }

# Services & Helpers
-keep class com.example.blooddonation.services.** { *; }
-keep class com.example.blooddonation.FirebaseHelper { *; }

# -----------------------------------
# Coil Image Loader
# -----------------------------------
-keep class coil.** { *; }
-dontwarn coil.**

# -----------------------------------
# Logging - remove in release
# -----------------------------------
-assumenosideeffects class android.util.Log {
    public static *** d(...);
    public static *** v(...);
    public static *** i(...);
    public static *** w(...);
    public static *** e(...);
}

# -----------------------------------
# Native Methods
# -----------------------------------
-keepclasseswithmembernames class * {
    native <methods>;
}

# -----------------------------------
# Enums
# -----------------------------------
-keepclassmembers enum * {
    public static **[] values();
    public static ** valueOf(java.lang.String);
}

# -----------------------------------
# Serializable
# -----------------------------------
-keepclassmembers class * implements java.io.Serializable {
    static final long serialVersionUID;
    private static final java.io.ObjectStreamField[] serialPersistentFields;
    private void writeObject(java.io.ObjectOutputStream);
    private void readObject(java.io.ObjectInputStream);
    java.lang.Object writeReplace();
    java.lang.Object readResolve();
}

# -----------------------------------
# Parcelable
# -----------------------------------
-keepclassmembers class * implements android.os.Parcelable {
    public static final ** CREATOR;
}

# -----------------------------------
# View Constructors
# -----------------------------------
-keepclasseswithmembers class * {
    public <init>(android.content.Context, android.util.AttributeSet);
    public <init>(android.content.Context, android.util.AttributeSet, int);
}
-keep class * extends android.view.View {
    public <init>(android.content.Context);
    public <init>(android.content.Context, android.util.AttributeSet);
    public <init>(android.content.Context, android.util.AttributeSet, int);
}

# -----------------------------------
# Components
# -----------------------------------
-keep class * extends android.app.Activity { *; }
-keep class * extends android.app.Service { *; }
-keep class * extends android.content.BroadcastReceiver { *; }
-keep class * extends android.content.ContentProvider { *; }

# -----------------------------------
# Optional: Coroutines
# -----------------------------------
-dontwarn kotlinx.coroutines.**
