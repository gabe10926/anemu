# RetroArch
-keep class com.retroarch.** { *; }

# Eden / Yuzu
-keep class org.yuzu.yuzu_emu.** { *; }
-keep class dev.eden.eden_emulator.** { *; }

# Keep Gson
-keepattributes Signature
-keepattributes *Annotation*
-keep class com.google.gson.** { *; }
-keep class * extends com.google.gson.TypeAdapter
