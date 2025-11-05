# Library Folder

This folder should contain the required JDBC driver for SQLite database connectivity.

## Required File

**SQLite JDBC Driver**
- Filename: `sqlite-jdbc-3.43.0.0.jar`
- Download from: https://github.com/xerial/sqlite-jdbc/releases

## Download Instructions

1. Visit: https://github.com/xerial/sqlite-jdbc/releases
2. Scroll down to Assets section
3. Download: `sqlite-jdbc-3.43.0.0.jar`
4. Place the downloaded JAR file in this `lib` folder

## Alternative Download Link

You can also download directly from Maven Central:
https://repo1.maven.org/maven2/org/xerial/sqlite-jdbc/3.43.0.0/sqlite-jdbc-3.43.0.0.jar

## Verification

After downloading, your `lib` folder should contain:
```
lib/
├── README.md (this file)
└── sqlite-jdbc-3.43.0.0.jar
```

## Using Maven/Gradle (Alternative)

If you prefer using a build tool, you can add this dependency:

### Maven
```xml
<dependency>
    <groupId>org.xerial</groupId>
    <artifactId>sqlite-jdbc</artifactId>
    <version>3.43.0.0</version>
</dependency>
```

### Gradle
```gradle
implementation 'org.xerial:sqlite-jdbc:3.43.0.0'
```

---

**Note:** The application will not compile or run without this JDBC driver!


