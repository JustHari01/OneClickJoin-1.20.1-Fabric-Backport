# One Click Join (UNOFFICIAL)

A Fabric 1.20.1 backport of [One Click Join by Caoimhe Byrne](https://github.com/caoimhebyrne/one-click-join/tree/47329e4d99324801c8d7a88fad09298acdf04d89), distributed under MIT. This release is independent of the upstream developer.

Save a server in Multiplayer and join it once. On returning to the title screen, the shortcut beside Multiplayer lets you reconnect. Direct connections to unsaved servers and singleplayer worlds do not replace the saved preference. The address is stored locally in config/one-click-join.

Install Fabric Loader 0.16.14 or later and Fabric API for Minecraft 1.20.1 on the client. Use Java 17 or newer. Custom menu layouts may move or overlap the button.

Build with Gradle 8.14.3 and JDK 21 using `gradle build`. The Fabric sources target Java 17 and use the Minecraft 1.20.1 connection screen, button rendering and texture APIs.

AI tools assisted with porting, testing and documentation.
