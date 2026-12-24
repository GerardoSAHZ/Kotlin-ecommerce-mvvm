# Add project specific ProGuard rules here.
# You can control the set of applied configuration files using the
# proguardFiles setting in build.gradle.
#
# For more details, see
#   http://developer.android.com/guide/developing/tools/proguard.html

# If your project uses WebView with JS, uncomment the following
# and specify the fully qualified class name to the JavaScript interface
# class:
#-keepclassmembers class fqcn.of.javascript.interface.for.webview {
#   public *;
#}

# Uncomment this to preserve the line number information for
# debugging stack traces.
#-keepattributes SourceFile,LineNumberTable

# If you keep the line number information, uncomment this to
# hide the original source file name.
#-renamesourcefileattribute SourceFile

# ---------------------------------------------------------------------------
# Reglas de la app para R8 (release con isMinifyEnabled=true, Sonar kotlin:S7204).
# Sin ellas R8 elimina o renombra las clases que Gson/Moshi instancian por
# reflexión y el parseo de la API falla en runtime.
# ---------------------------------------------------------------------------

# Gson: conservar la firma de los tipos genéricos y las anotaciones.
-keepattributes Signature
-keepattributes *Annotation*
-keep class com.google.gson.** { *; }
-dontwarn com.google.gson.**
-keep class com.google.gson.reflect.TypeToken { *; }
-keep class * extends com.google.gson.reflect.TypeToken

# Modelos de red y de dominio serializados con @SerializedName.
-keep class com.gerardo.ecommerceappmvvm.data.dataSource.remote.model.** { *; }
-keep class com.gerardo.ecommerceappmvvm.domain.model.** { *; }

# Moshi trabaja por reflexión sobre los mismos modelos.
-keep class com.squareup.moshi.** { *; }
-dontwarn com.squareup.moshi.**

# kotlinx.serialization: conservar los serializers generados por el plugin.
-keepattributes InnerClasses,EnclosingMethod
-keepclassmembers @kotlinx.serialization.Serializable class com.gerardo.ecommerceappmvvm.** {
    *** Companion;
    kotlinx.serialization.KSerializer serializer(...);
}

# Avisos de dependencias transitivas (Retrofit/OkHttp publican sus propias reglas).
-dontwarn okhttp3.**
-dontwarn okio.**
-dontwarn javax.annotation.**
-dontwarn org.conscrypt.**