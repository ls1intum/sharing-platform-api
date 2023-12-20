# Sharing Plugin API

The CI/CD configuration contains possibilites to automatically release the artifacts.

Just create a MR to master, merge it, and your new version will be available automatically.

If you develop a SNAPSHOT version you can trigger a manual CI pipeline from your branch to deploy the developed version
with the corresponding version to gitlab packages.

For usage see [the packages](https://sharing-codeability.uibk.ac.at/development/sharing/codeabilitysharingpluginapi/-/packages)

For deployment setup `~/.m2/settings.xml` like below and provide a token with package registry access.
Afterward run `$ mvn deploy` to deploy an artifact to the registry.

```xml
<settings xmlns="http://maven.apache.org/SETTINGS/1.0.0" xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"
	xsi:schemaLocation="http://maven.apache.org/SETTINGS/1.0.0 https://maven.apache.org/xsd/settings-1.0.0.xsd">
    <servers>
   		<server>
      		<id>sharing-codeability-maven</id>
      		<configuration><httpHeaders>
                <property>
                    <name>Private-Token</name>
                    <value>XXXXX</value>
                </property>
            </httpHeaders></configuration>
    	</server>
  	</servers>
</settings>
```