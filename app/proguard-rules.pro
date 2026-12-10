# proguard-rules.pro — заглушка для app/build.gradle.kts (release minify сейчас выключен,
# но ссылка на файл в buildTypes.release.proguardFiles есть; пустой файл убирает риск
# «file not found», если minify когда-нибудь включат).