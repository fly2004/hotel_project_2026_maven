# Hotel Maven Project

This folder is a new Maven version of the old IDEA/Eclipse-style hotel project.
The original folders `HotelClient`, `HotelCommon`, and `HotelServer` were not changed.

## Modules

- `cli` - console menu/input-output library from Lesson29_CLI.
- `tcp` - TCP client/server/protocol library from Lesson32_TCP.
- `hotel-common` - shared hotel models, interfaces, and API constants.
- `hotel-server` - server application.
- `hotel-client` - client application.

## Build

Run from this folder:

```bash
mvn clean install
```

## Run Order

Start the server first:

```text
hotel-server/src/main/java/hotel/app/HotelApplServer.java
```

Then start the client:

```text
hotel-client/src/main/java/hotel/HotelApplClient.java
```
