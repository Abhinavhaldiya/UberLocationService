# UberLocationService

A Spring Boot microservice designed to manage and retrieve real-time location data for drivers. This service leverages Redis Geospatial indexing to efficiently track driver coordinates and find nearby drivers within a specific radius.

## 🚀 Features

* **Update Driver Location:** Store and update the real-time geographic coordinates (latitude and longitude) of active drivers.
* **Find Nearby Drivers:** Query and retrieve a list of available drivers within a default **5km radius** of a rider's specific location.
* **High Performance:** Utilizes Redis in-memory datastore for lightning-fast geospatial queries.

## 🛠️ Tech Stack

* **Language:** Java
* **Framework:** Spring Boot
* **Data Store:** Redis
* **Libraries:** Spring Data Redis, Spring Data Geo
* **Build Tool:** Gradle

## 🧠 Core Implementation Details

The primary business logic is handled by the `LocationServiceImpl` class, which interacts with Redis using `StringRedisTemplate`. 

### Key Operations
* `saveDriverLocation(String driverId, Double latitude, Double longitude)`: Uses the Redis `GEOADD` command (via Spring's `GeoOperations`) to store or update a driver's location mapped to the key `"drivers"`.
* `getNearByDrivers(Double latitude, Double longitude)`: Uses the Redis `GEORADIUS` command to search for drivers within a `5.0 km` radius of the provided coordinates. It returns a list of `DriverLocationDto` objects containing the driver's ID and current coordinates.
