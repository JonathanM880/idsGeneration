plugins {
    id("java")
    id("io.freefair.lombok") version "9.1.0"
}

group = "com.avanzada"
version = "unspecified"

repositories {
    mavenCentral()
}

dependencies {
    testImplementation(platform("org.junit:junit-bom:5.10.0"))
    testImplementation("org.junit.jupiter:junit-jupiter")

    // https://mvnrepository.com/artifact/org.hibernate/hibernate-core
    implementation("org.hibernate:hibernate-core:7.1.10.Final")
    implementation("org.postgresql:postgresql:42.7.8")
    // CDI (Weld SE)
    implementation("org.jboss.weld.se:weld-se-core:6.0.3.Final")
    // Opcional: Jandex (útil si haces scanning)
    implementation("io.smallrye:jandex:3.2.3")

}

tasks.test {
    useJUnitPlatform()
}