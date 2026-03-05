# --- 1. KOTLIN & COROUTINES ---
-keepattributes *Annotation*, InnerClasses, Signature, Exception
-dontwarn kotlinx.coroutines.**
-keepnames class kotlinx.coroutines.internal.MainDispatcherFactory {}

# --- 2. COMPOSE ---
-keepclassmembers class * {
    @androidx.compose.runtime.Composable *;
}

# --- 3. KOIN ---
-keep class org.koin.** { *; }
-dontwarn org.koin.**

# --- 4. KOTLINX SERIALIZATION ---
-keepclassmembers class * {
    @kotlinx.serialization.Serializable *;
}
-keep class kotlinx.serialization.** { *; }

# --- 5. ROOM ---
-keep class * extends androidx.room.RoomDatabase
-keepclassmembers @androidx.room.Entity class * { *; }
-keepclassmembers @androidx.room.Dao class * { *; }
-dontwarn androidx.room.**

# --- 6. DATASTORE ---
-keep class androidx.datastore.** { *; }
-dontwarn androidx.datastore.**

# --- 7. COIL ---
-dontwarn coil.**
-keep class coil.** { *; }

# --- 8. MODELOS DE DOMINIO Y ENTIDADES ---
-keep class com.techun.dev.quizapp.data.local.entity.** { *; }
-keep class com.techun.dev.quizapp.domain.models.** { *; }