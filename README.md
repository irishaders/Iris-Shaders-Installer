# Iris-Shaders-Installer 1.11.7 — Java 21 Shader Profile Setup

**Iris-Shaders-Installer** (`1.11.7`) configures **Iris Shaders** alongside **Sodium** for Minecraft Fabric and NeoForge profiles, keeping Complementary and Bliss shader packs ready in the launcher.
<img width="256" height="256" alt="images1" src="https://github.com/user-attachments/assets/156aef37-c5dc-4a08-b26b-b2da940f8468" />

## Fabric, NeoForge and Sodium Profile Pairing

Pick your Minecraft version and mod loader to isolate shader settings cleanly inside a dedicated instance directory without overwriting vanilla installs.

- **Minecraft 26.3 & Legacy Profiles**: Matches Iris and Sodium releases cleanly per target version.
- **Shader Pack Presets**: Ready for Complementary Reimagined, Complementary Unbound, and Bliss GLSL packs.
- **Universal JAR**: Runs cleanly on Java 21 desktop environments.
<img width="464" height="592" alt="images2" src="https://github.com/user-attachments/assets/5c93bb26-2bb2-4958-8737-82ad316d7071" /><img width="462" height="590" alt="images3" src="https://github.com/user-attachments/assets/968832a7-e82c-420c-90ba-47c8fe111750" />
<img width="596" height="335" alt="images4" src="https://github.com/user-attachments/assets/2e2f18dd-5dfa-49e0-aecf-840a979f86dd" />
<img width="350" height="197" alt="images5" src="https://github.com/user-attachments/assets/18fb81fd-f5b0-408b-9376-8c5e5e475260" />

## Java 21 Installer Plan Helper and Maven Build

Compile or inspect the bundled Java 21 manifest helper (`files/src/main/java/`) to preview Fabric/NeoForge paths and Sodium pairings.
<img width="1280" height="720" alt="images6" src="https://github.com/user-attachments/assets/789f40b8-9fc3-40e7-89f5-82e9fe307233" />

### Build & Run

```bash
javac -d out src/main/java/dev/iris/InstallerPlan.java
java -cp out dev.iris.InstallerPlan fabric 26.3
```
<img width="639" height="312" alt="images7" src="https://github.com/user-attachments/assets/017fc19e-9cd9-46d0-aaf0-1b7e7e6ca9a5" />
