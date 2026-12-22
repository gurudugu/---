set -e
export PATH="$PWD/android-15:$PATH"
J=android-35/android.jar
if [ ! -e base.apk ]; then
aapt2 compile --dir res -o res.zip
aapt2 link -I $J --manifest AndroidManifest.xml -A assets -o base.apk res.zip
zip -q base.apk lib/*/*.so
fi
mkdir -p classes
java com.sun.tools.javac.Main -encoding UTF-8 -source 8 -target 8 -bootclasspath android-15/core-lambda-stubs.jar:$J -cp classes.jar:kotlin.jar -d classes Main.java Notes.java
d8 --lib $J --min-api 28 --output . classes.jar kotlin.jar classes/kr/malnote/personal/*.class
cp base.apk app.apk
zip -q app.apk classes.dex
zipalign -f 4 app.apk aligned.apk
apksigner sign --ks trial.p12 --ks-pass file:secret --out Malnote.apk aligned.apk
apksigner verify --verbose Malnote.apk
