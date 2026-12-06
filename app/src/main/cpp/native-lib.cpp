#include <jni.h>
#include <string>

extern "C"
JNIEXPORT jstring JNICALL
Java_com_example_namecomposer_MainActivity_combineNames(
        JNIEnv* env,
        jobject,
        jstring first,
        jstring last) {

    const char* firstName = env->GetStringUTFChars(first, nullptr);
    const char* lastName = env->GetStringUTFChars(last, nullptr);

    std::string a(firstName);
    std::string b(lastName);

    std::string result = a + " " + b;

    env->ReleaseStringUTFChars(first, firstName);
    env->ReleaseStringUTFChars(last, lastName);

    return env->NewStringUTF(result.c_str());
}
