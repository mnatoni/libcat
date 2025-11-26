![The Cat Is over the Books](lib/pict/logo.png "libcat")

# libcat

**libcat** is a small web application for managing library indexes.

## Building **libcat**

The complete project is exactly here. You can clone it with a recent version of [Git](https://git-scm.com/). To compile
it, please satisfy these requirements:

- A JDK (both the [one](https://www.oracle.com/java/) from Oracle or the [one](https://openjdk.org/) from OpenJDK)
  with a version greater than or equal to **25**,
- [Maven](https://maven.apache.org/) with a version greater than or equal to **3.9.11**, and
- A working connection to the [Maven Repository](https://mvnrepository.com/) in order to download the project
  dependencies.

When all is ready, open a terminal, reach the project directory, then invoke

```console
mvn package
```

and you will obtain a WAR to deploy in an application server.