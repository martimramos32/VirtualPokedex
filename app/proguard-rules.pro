# Add project specific ProGuard rules here.
# By default, the flags in this file are appended to flags specified
# in the SDK tools proguard-defaults.txt file.

# Retrofit
-keepattributes Signature
-keepattributes *Annotation*
-keep class com.pokemon.virtualpokedex.data.model.** { *; }
-dontwarn retrofit2.**
-keep class retrofit2.** { *; }
