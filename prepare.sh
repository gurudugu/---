#!/usr/bin/env bash
set -euo pipefail
umask 077
fetch(){
 if [[ ! -f "$1" ]]; then curl -fLsS --retry 3 "$2" -o "$1"; fi
}
fetch lib.aar https://github.com/k2-fsa/sherpa-onnx/releases/download/v1.12.14/sherpa-onnx-1.12.14.aar
fetch kotlin.jar https://repo.maven.apache.org/maven2/org/jetbrains/kotlin/kotlin-stdlib/2.0.21/kotlin-stdlib-2.0.21.jar
fetch model.tar.bz2 https://github.com/k2-fsa/sherpa-onnx/releases/download/asr-models/sherpa-onnx-whisper-tiny.tar.bz2
for f in build-tools_r35_linux.zip platform-35_r02.zip; do fetch "$f" "https://dl.google.com/android/repository/$f"; done
sha256sum -c deps.sha256
unzip -qo build-tools_r35_linux.zip
unzip -qo platform-35_r02.zip
unzip -qo lib.aar classes.jar 'jni/arm64-v8a/*'
mkdir -p lib/arm64-v8a
cp jni/arm64-v8a/{libonnxruntime,libsherpa-onnx-jni}.so lib/arm64-v8a/
tar xjf model.tar.bz2
cp sherpa-onnx-whisper-tiny/{tiny-encoder.int8.onnx,tiny-decoder.int8.onnx,tiny-tokens.txt} assets/
if [[ ! -e trial.p12 ]]; then
 openssl rand -hex 16 > secret
 keytool -genkeypair -keystore trial.p12 -storepass:file secret -alias trial -dname CN=Malnote -keyalg RSA -validity 5000
fi
