# COMP302/303 Artefact - Java ME
## Overview of the artefact
This artefact is an application programmed in Java Micro Edition targetting the [MIDP 2.0](https://docs.oracle.com/javame/config/cldc/ref-impl/midp2.0/jsr118/overview-summary.html) platform. It consists of four games designed to assess the useability of Java-capable feature phones. 

The application is comprised of two major components: a simple framework consisting of various functions required for the games to function such as input handling and rendering to the screen. The other major component will be two games, making use of this framework. 

UML Class Diagram for the basic framework. ExampleGame represents a game interacting with this system that uses both TextObjects and SpriteObjects.
![UML Class Diagram](./media/uml.png)

This program is designed for Java-capable mobile phones with a 240x320 screen and will be tested using the DefaultColorPhone device profile using the [Sun Wireless Toolkit](https://www.oracle.com/java/technologies/sun-java-wireless-toolkit.html) and using a Sony Ericsson Zylo.

### Games present in the artefact
* Falling Block Game
* TIle Puzzle Game

![An image of the falling block game](./media/completed_falling.png)
![An image of the tile puzzle game](./media/completed_tile.png)


**Running the artefact on Windows is highly reccommended as the development environment has multiple stability issues on modern Linux distributions**
## Running the artefact without installing a full development environment
### Running a precompiled release (reccommended)
#### Emulator
* Download the [Latest Release](https://github.falmouth.ac.uk/GA-Undergrad-Student-Work-25-26/comp302-303-artefact-2304897/releases)
* Download [KEmulator nnmod](https://nnproject.cc/kem/)
* In KEmulator nnmod, navigate to Midlet -> Load jar
* Select Dissertation.jar
#### Real Hardware
The Process on installing a Java application will likely differ from device to device so specific instructions on installing the application cannot be included here.

Running this application requires a device with a colour screen and a resolution of 240x320. Other resolutions  and screen types are untested.
This application was developed for a Sony Ericsson Zylo, performance issues may be encountered when running it on anm older or lower end device
### Running from source code
#### Windows
* Download and extract [Temurin OpenJDK 8 32-bit]()
* Download and install [Sun Wireless Toolkit 2.5.2](https://www.oracle.com/java/technologies/sun-java-wireless-toolkit.html). Set the jdk directory to your exctracted 32bit Java
* Launch Sun Wireless Toolkit, select "New Project"
* Name the project Dissertation and set the MIDlet class name to `uk.ac.falmouth.tr299738.dissertation.Main`
* Navigate to %USERPROFILE%\j2mewtk\apps\Dissertation and paste the files from this repository into the folder
* The program can now be run using the "Run" button in Sun Wireless Toolkit
## Setting up a Java ME development environment
### Windows
* Download and extract [Temurin OpenJDK 8 32-bit]()
* Download and install [Sun Wireless Toolkit 2.5.2](https://www.oracle.com/java/technologies/sun-java-wireless-toolkit.html). Set the jdk directory to your exctracted 32bit Java
* Download [Eclipse Kepler SR2 32-bit](https://www.eclipse.org/downloads/packages/release/kepler/sr2)
* Download [EclipseME](https://sourceforge.net/projects/eclipseme/)
* In eclipse.ini add the line -vm <path to 32-bit openjdk>
* In Eclipse, go to Help -> Install New Software... -> Add... and add EclipseME as a local site and go throught the steps to install it
* Enter Eclipse preferences (Window -> Preferences) and go to the J2ME Device Management page. Select import and select the Sun WTK directory as the search directory. Refresh the device list and then finish. Ensure the default device is DefaultColorPhone
* In Eclipse settings, go to Java -> Installed JREs and add the 32-bit openjdk and set it as default

All images and artwork created as part of the artefact are licensed under CC BY-NC-SA 4.0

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
