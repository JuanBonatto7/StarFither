plugins {
    id("java")
    id("application")
    id("jacoco")
}
application {
    mainClass.set("ar.edu.unrc.dc.starfighter.StarfighterGame") 
}

group = "ar.edu.unrc.dc"
version = "1.0-SNAPSHOT"

java {
    toolchain {
        languageVersion.set(JavaLanguageVersion.of(21))
    }
}

repositories {
    mavenCentral()
}

dependencies {
    testImplementation(platform("org.junit:junit-bom:5.10.0"))
    testImplementation("org.junit.jupiter:junit-jupiter")

    // Cucumber dependencies
    testImplementation("io.cucumber:cucumber-java:7.14.0")
    testImplementation("io.cucumber:cucumber-junit-platform-engine:7.14.0")
    testImplementation("io.cucumber:cucumber-picocontainer:7.14.0")  
    
    // EasyMock for mocking
    testImplementation("org.easymock:easymock:5.2.0")
}

tasks.test {
    useJUnitPlatform {
        includeTags("!manual")
    }
    systemProperty("cucumber.junit-platform.naming-strategy", "long")
    systemProperty("cucumber.plugin", "pretty, html:build/reports/cucumber/cucumber.html, json:build/reports/cucumber/cucumber.json")
    testLogging {
        events("passed", "skipped", "failed")
        showStandardStreams = false
    }
    finalizedBy(tasks.jacocoTestReport)
}

tasks.jacocoTestReport {
    dependsOn(tasks.test)
    reports {
        xml.required.set(true)
        html.required.set(true)
    }
    classDirectories.setFrom(
        files(classDirectories.files.map {
            fileTree(it) {
                exclude("**/view/**")
            }
        })
    )
}

tasks.named<JavaExec>("run") {
    standardInput = System.`in`
}

