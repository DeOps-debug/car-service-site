# Electrical documentation data specification

Every circuit record should contain:
- exact vehicle variant and production range;
- system and circuit name;
- wiring diagram asset and source/licence;
- power source, fuse and rating, relay and ground points;
- connector IDs, connector location, view direction and cavity numbering;
- wire colour code exactly as documented, colour name, tracer/stripe and cross-section (mm²);
- start/end nodes and intermediate splices;
- expected voltage/resistance/continuity test conditions where supported;
- safety notes and verification status.

Connector records require a physical location description, harness name, connector family/shape, number of cavities, populated/unpopulated cavities, front mating-face view, wire-side view, locking tab orientation, pin numbering orientation and pin-by-pin function. Photos/diagrams must be tied to the exact connector revision.

Never infer wire colour from common VAZ conventions. Colour coding and pin assignments vary by year, engine, ECU and harness supplier. Use the source document for the selected vehicle.
