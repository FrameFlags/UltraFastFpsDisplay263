# Ultra Fast Fps Display — modern port matrix

A lightweight, low-overhead FPS counter overlay. Unofficial modern port by Itamio. **Silent by design:** the mod never sends chat messages; it writes one
initialization line to the log and a single CI marker file.

All building, testing, and launcher verification happens on **GitHub Actions**.
Nothing is compiled or tested locally.

## Variant matrix (14)

| Version | Fabric | Forge | NeoForge |
|---|---|---|---|
| 1.20.1 | ✓ | ✓ | — |
| 1.21.1 | ✓ | ✓ | ✓ |
| 1.21.4 | ✓ | — | ✓ |
| 1.21.8 | ✓ | — | ✓ |
| 1.21.11 | ✓ | — | ✓ |
| 26.3 | ✓ | ✓ | ✓ |

## MANDATORY: launcher test before any change ships

No merge, release, or upload unless both workflows are green AND the launcher
test passes on **every** variant. Compilation + JUnit alone is not sufficient.

`runtime-test.yml` boots each real Minecraft version/loader headlessly with the
mod installed, joins a world, and asserts:

- exactly one marker line: `ULTRA_FAST_FPS_DISPLAY_TEST_RESULT: PASS product=true variant=<variant>`,
- exactly one init line `[Ultra Fast Fps Display] loaded` (**no chat spam / repeated messages**).

Three vanilla negative legs assert the marker is absent without the mod.

These are client-side/simple ports; their HUD, keybind, or item-stack behavior is
not asserted in headless CI. The mandatory test proves each variant **loads,
initializes, and stays silent** in the real game.

## Workflows

- `build.yml` — 14 matrix legs: compile, run JUnit pure-logic tests, verify JAR.
- `runtime-test.yml` — 14 positive launcher legs + 3 vanilla negative controls.

## Layout

One self-contained Gradle project per variant: `<version>-<loader>/`. Each has
its own wrapper, build config, source, resources, and JUnit test.

## Logic

`FpsDisplayLogic` holds pure FPS formatting/caching rules. Entrypoints only register the mod and log a single silent marker; the HUD overlay itself is not asserted in headless CI.
