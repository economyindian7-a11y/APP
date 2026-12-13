# Keep kotlinx.serialization models & serializers
-keepattributes *Annotation*, InnerClasses
-dontnote kotlinx.serialization.AnnotationsKt

-keepclassmembers class kotlinx.serialization.json.** {
    *** Companion;
}
-keepclasseswithmembers class kotlinx.serialization.json.** {
    kotlinx.serialization.KSerializer serializer(...);
}

-keep,includedescriptorclasses class com.rafin.revengers.data.**$$serializer { *; }
-keepclassmembers class com.rafin.revengers.data.** {
    *** Companion;
}
-keepclasseswithmembers class com.rafin.revengers.data.** {
    kotlinx.serialization.KSerializer serializer(...);
}

# Ktor & Supabase
-keep class io.ktor.** { *; }
-dontwarn io.ktor.**
-dontwarn kotlinx.atomicfu.**