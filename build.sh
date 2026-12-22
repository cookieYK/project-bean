#!/usr/bin/env bash
# Builds project-bean.apk. Needs a JDK plus these Ubuntu packages:
#   aapt apksigner zipalign dalvik-exchange libandroid-23-java
set -euo pipefail
cd "$(dirname "$0")"
JAR=/usr/lib/android-sdk/platforms/android-23/android.jar
KEY=bean.keystore   # keep this file: updates must be signed with the same key
rm -rf build && mkdir -p build/gen build/classes
aapt package -f -m -0 arsc -M AndroidManifest.xml -S res -I "$JAR" -J build/gen -F build/app.apk
javac -nowarn -source 8 -target 8 -bootclasspath "$JAR" -d build/classes \
    $(find src build/gen -name '*.java')
dalvik-exchange --dex --output=build/classes.dex build/classes
(cd build && aapt add app.apk classes.dex)
zipalign -f 4 build/app.apk build/aligned.apk
[ -f "$KEY" ] || keytool -genkeypair -keystore "$KEY" -storepass android -keypass android \
    -alias bean -keyalg RSA -keysize 2048 -validity 10000 -dname "CN=Project Bean"
apksigner sign --ks "$KEY" --ks-pass pass:android --out project-bean.apk build/aligned.apk
