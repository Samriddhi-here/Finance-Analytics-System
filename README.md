# Financial Data Persistence & Analytics System

A professional Java-based console application designed to manage personal finances using JDBC for database connectivity and MySQL for data persistence.

## 🚀 Key Features
- **Data Management**: Full CRUD operations for financial transactions.
- **Advanced Search**: Implementation of SQL `LIKE` operators for universal keyword searching across descriptions and categories.
- **Financial Analytics**: Real-time spending trends generated using SQL `GROUP BY` and `SUM` aggregations.
- **Reporting**: Automated CSV report generation for data portability and Excel integration.

## 🛠️ Technical Stack
- **Language**: Java (JDK 8+)
- **Database**: MySQL 8.0
- **Connection**: JDBC (Java Database Connectivity)
- **Architecture**: Data Access Object (DAO) Pattern

## 📁 Project Structure
- `src/`: Contains core Java source code and business logic.
- `lib/`: Contains the MySQL Connector/J driver.
- `README.md`: Project documentation.
- `.gitignore`: Version control configuration.

## ⚙️ How to Run
1. Ensure MySQL is installed and your database is configured in `DBConnection.java`.
2. Compile from the root folder:
   ```bash
   javac -cp ".;lib/mysql-connector-j-9.6.0.jar" src/*.java