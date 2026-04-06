# Avaj Launcher

An aircraft simulation program written in Java as part of the 42 curriculum. The simulator reads a scenario file describing aircrafts and weather simulation steps, then outputs the result of the simulation to `simulation.txt`.

## UML Class Diagram

![UML Class Diagram](uml.png)

## Design Patterns

- **Observer** -- Aircrafts register to the WeatherTower and get notified on weather changes.
- **Singleton** -- WeatherProvider, AircraftFactory and Logger are single-instance classes.
- **Factory** -- AircraftFactory creates Flyable objects based on a type string.

## Project Structure

```
fr/fortytwo/avaj/
    Simulator.java                 -- Entry point
    aircraft/
        Flyable.java               -- Abstract class for all flyable objects
        Aircraft.java              -- Base aircraft class
        Helicopter.java            -- Helicopter implementation
        JetPlane.java              -- JetPlane implementation
        Balloon.java               -- Balloon implementation
        AircraftFactory.java       -- Factory for creating aircrafts
        Coordinates.java           -- 3D coordinates (longitude, latitude, height)
    weather/
        Tower.java                 -- Observer base class (register/unregister)
        WeatherTower.java          -- Extends Tower, triggers weather updates
        WeatherProvider.java       -- Singleton weather generator
    util/
        Logger.java                -- Singleton logger, writes simulation.txt
        Parser.java                -- Scenario file parser and validator
```

## Compilation

```
find * -name "*.java" > sources.txt
javac @sources.txt
```

Or using the Makefile:

```
make
```

## Usage

```
java fr.fortytwo.avaj.Simulator <scenario.txt>
```

## Scenario File Format

The first line is a positive integer representing the number of weather changes to simulate. Each following line describes an aircraft:

```
TYPE NAME LONGITUDE LATITUDE HEIGHT
```

Supported types: `Balloon`, `JetPlane`, `Helicopter`.

Example (`scenarios/valid_small.txt`):
```
10
Balloon B1 2 3 20
JetPlane J1 23 44 32
Helicopter H6 223 24 24
```

## Output

The simulation writes all events to `simulation.txt`:
- Aircraft registration/unregistration messages
- Weather-dependent messages from each aircraft per simulation step
- Landing messages when an aircraft reaches height 0
