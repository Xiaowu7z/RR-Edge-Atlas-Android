plugins {
    id("org.jetbrains.kotlin.jvm")
}

kotlin {
    jvmToolchain(17)

    sourceSets {
        main {
            kotlin.srcDirs("../app/src", "../test")
            kotlin.include(
                "com/cfoptimizer/DomainSources.kt",
                "com/cfoptimizer/DomainSubscription.kt",
                "com/cfoptimizer/CloudflareDns.kt",
                "DomainSourcesTest.kt",
                "CloudflareDnsTest.kt"
            )
        }
    }
}

dependencies {
    implementation("com.squareup.okhttp3:okhttp:4.12.0")
}

val logicRuntimeClasspath = sourceSets["main"].runtimeClasspath

val domainSourcesTest by tasks.registering(JavaExec::class) {
    group = "verification"
    description = "Runs deterministic domain-source and subscription checks."
    dependsOn(tasks.named("classes"))
    classpath = logicRuntimeClasspath
    mainClass.set("DomainSourcesTestKt")
}

val cloudflareDnsTest by tasks.registering(JavaExec::class) {
    group = "verification"
    description = "Runs deterministic Cloudflare CNAME checks."
    dependsOn(tasks.named("classes"))
    classpath = logicRuntimeClasspath
    mainClass.set("CloudflareDnsTestKt")
}

tasks.named("check") {
    dependsOn(domainSourcesTest, cloudflareDnsTest)
}
