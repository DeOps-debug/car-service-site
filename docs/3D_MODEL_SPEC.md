# 3D vehicle and harness model specification

The viewer uses glTF 2.0 (.glb) for vehicle geometry and Three.js OrbitControls for touch rotation, zoom and pan. The current viewer is a UI/interaction prototype with a deliberately schematic chassis and illustrative cable routes. It is NOT a factory-accurate VAZ body or harness and must never be used to identify a real wire.

## Required model package per exact vehicle variant
- vehicle identity: model, body, model year/build range, engine code, ECU, ABS/air-conditioning/trim options and wiring-harness revision;
- accurate exterior/body shell, underbody, engine bay, cabin, dashboard, seats/trim and removable panels;
- each harness as independently selectable 3D geometry with named segments;
- connectors, splice joints, grounds, fuse/relay boxes and control units as separately selectable objects;
- connector coordinate/orientation and cavity numbering;
- mapping between every 3D wire segment and the matching verified wiring-diagram net;
- source, licence/permission, revision, review status and confidence.

## Viewer interactions
- orbit 360 degrees, zoom, pan; preset front/rear/left/right/top/bottom views;
- hide/show body panels and assemblies;
- isolate one harness or electrical system;
- tap a wire to highlight the complete circuit and open its technical record;
- tap a connector to show front/rear views, cavity numbering, pin functions and wire details;
- toggle wire colour overlays and show labels/route direction.

## Accuracy gates
No placeholder geometry, guessed wire colours, guessed pinouts or generic year ranges may be labelled as factory data. A model pack is marked VERIFIED only after cross-checking its source drawings and the exact vehicle variant. Differences between production years and ECU/harness revisions must be represented as separate variants.

## Current prototype status
The Android app contains a touch-enabled 3D viewer tab. The currently committed scene is an illustrative chassis/wiring mock-up for interaction testing only. Real vehicle body meshes and harness routes are not yet integrated. Do not use prototype paths, colours or connector positions for repairs.
