## commands to build the jar files

- mvn clean package -U -e
- mvn clean generate-sources

### how to skip tests
**-Dmaven.test.skip=true**

### to resume just the module in the command

**mvn clean package -U -e -rf :pix-soap-api**

### to run test in one package
**mvn test -pl shared**

### to run test compiling the module
**mvn clean test -pl pix-application -am**

**mvn clean install -DskipTests**

### to see the dependencies of a module
**mvn dependency:analyze**
**mvn clean compile dependency:analyze**

### this command will build all the modules so the dependencies will between modules will work and the command will put the jars in .m2 in the local machine
**mvn clean install -DskipTests**