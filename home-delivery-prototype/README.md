# Home-to-Home On-Demand Delivery System (Java 8 + SQL Prototype)

## 1. Setup SQL Database (PostgreSQL)
1. Create a database named `home_delivery`:
   ```sql
   CREATE DATABASE home_delivery;
   ```
2. Run `sql/schema.sql` to create tables (`users`, `riders`, `orders`) and insert sample seed data.

## 2. Configure & Run Java 8 Prototype
1. Update credentials in `src/main/java/com/homedelivery/DatabaseConfig.java` if needed.
2. Add the PostgreSQL JDBC driver (`postgresql-42.x.x.jar`) to your classpath.
3. Compile and run:
   ```bash
   javac -cp .:postgresql-42.7.3.jar -d out src/main/java/com/homedelivery/*.java
   java -cp out:postgresql-42.7.3.jar com.homedelivery.MainPrototype
   ```
