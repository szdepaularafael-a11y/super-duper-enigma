# NEXUS SUPERPHONE X — Implementation & Validation Matrix

## Implemented in this package

| Feature | Implementation | Scope | Validation status |
|---|---|---|---|
| Floating control panel | Existing `OrbService` and `PanelController` | Overlay panel | Must be verified on device |
| Pocket Mini PC mode | `ExperienceMode.POCKET_PC` | NEXUS panel + existing tint controls | Unit tests added |
| Retro handheld mode | `ExperienceMode.RETRO_HANDHELD` | NEXUS panel + existing tint controls | Unit tests added |
| Gamer Neon mode | `ExperienceMode.GAMER_NEON` | NEXUS panel + vignette + tint | Unit tests added |
| Cinema Vision mode | `ExperienceMode.CINEMA` | NEXUS panel + tint | Unit tests added |
| Creator Studio mode | `ExperienceMode.CREATOR` | NEXUS panel + tint | Unit tests added |
| Battery Calm mode | `ExperienceMode.BATTERY` | Turns off tint and reduces orb size/opacity | Unit tests added |
| Natural mode | `ExperienceMode.NATURAL` | Turns off tint and restores neutral panel theme | Unit tests added |
| Persistent selected mode | `NexusStore.experienceMode` | Local SharedPreferences | Requires Android test/build |
| Extra settings shortcuts | `Shortcuts` | Opens supported Android settings screens | Device-dependent availability |
| CI APK build | `.github/workflows/build.yml` | GitHub-hosted runner | Must be run on GitHub |

## Explicitly outside this release

- Replacing the entire Android launcher or system UI automatically.
- Modifying status/navigation bars across every third-party app.
- Global color transformation of every app's rendered pixels.
- Universal system-wide equalizer or audio capture/processing.
- Physical 100K resolution, GPU overclock, guaranteed FPS increases or guaranteed lower network ping.
- Root-only changes or hidden APIs.

## Manual acceptance checklist (Moto E40)

- [ ] Install APK and open the app.
- [ ] Grant overlay permission only when prompted.
- [ ] Start the floating orb and open the panel.
- [ ] Switch through all seven experience modes.
- [ ] Verify the panel surface/accent changes for each mode.
- [ ] Verify tint/preset and intensity change as described.
- [ ] Close and reopen the panel; selected mode remains saved.
- [ ] Verify the underlying app remains touchable when the tint layer is active.
- [ ] Open each Android settings shortcut and return to NEXUS.
- [ ] Revoke overlay permission and confirm the service exits safely.
- [ ] Test portrait and landscape orientation.
- [ ] Check battery usage and thermal behavior during a 15-minute session.

## Build verification

The project environment used to prepare this archive did not have network access to download the Gradle 8.7 distribution, so a complete Android build could not be run locally. Use the included GitHub Actions workflow to perform the actual compile/test and inspect the resulting artifact. Do not treat the archive creation itself as proof of a successful APK build.
