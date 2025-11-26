# comp302-303-artefact-2304897

## Setting up a Java ME development environment
### Linux
**Running this in an Ubuntu 24.04 container is highly reccommended as I've encountered issues running this in other distributions**

* Enable i386 sources:
`sudo dpkg --add-architecture i386`
* Install the required dependencies:
`sudo apt install libc6:i386 libxext6:i386 libxrender1:i386 libxtst6:i386 libxi6:i386 libxt6t64:i386 libstdc++6:i386 openjdk-8-jdk`
* Download and extract [Java 8u202 i586](https://repo.huaweicloud.com/java/jdk/8u202-b08/jdk-8u202-linux-i586.tar.gz)
* Download and install [Sun Wireless Toolkit 2.5.2](https://www.oracle.com/java/technologies/sun-java-wireless-toolkit.html). Set the jdk directory to your exctracted Java 8u202 i586
* Download [Eclipse Kepler SR2 x86_64](https://www.eclipse.org/downloads/packages/release/kepler/sr2)
* Download [EclipseME](https://sourceforge.net/projects/eclipseme/)
* In Eclipse, go to Help -> Install New Software... -> Add... and add EclipseME as a local site and go throught the steps to install it
* Enter Eclipse preferences (Window -> Preferences) and go to the J2ME Device Management page. Select import and select the Sun WTK directory as the search directory. Refresh the device list and then finish. Ensure the default device is DefaultColorPhone
* In Eclipse settings, go to Java -> Installed JREs and add the Java 8u202 i586 and set it as default

### Windows
* Download and extract [Temurin OpenJDK 8 32-bit]()
* Download and install [Sun Wireless Toolkit 2.5.2](https://www.oracle.com/java/technologies/sun-java-wireless-toolkit.html). Set the jdk directory to your exctracted 32bit Java
* Download [Eclipse Kepler SR2 32-bit](https://www.eclipse.org/downloads/packages/release/kepler/sr2)
* Download [EclipseME](https://sourceforge.net/projects/eclipseme/)
* In eclipse.ini add the line -vm <path to 32-bit openjdk>
* In Eclipse, go to Help -> Install New Software... -> Add... and add EclipseME as a local site and go throught the steps to install it
* Enter Eclipse preferences (Window -> Preferences) and go to the J2ME Device Management page. Select import and select the Sun WTK directory as the search directory. Refresh the device list and then finish. Ensure the default device is DefaultColorPhone
* In Eclipse settings, go to Java -> Installed JREs and add the 32-bit openjdk and set it as default
