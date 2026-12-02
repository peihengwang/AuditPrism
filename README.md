# AuditPrism

**A Java-Based Audit Data Analysis Project**

AuditPrism is an open-source Java project designed to explore how programming can support financial auditing and transaction analysis.

Drawing on an auditing background, this project combines practical audit-related problems with fundamental Java programming concepts. Its long-term goal is to develop a lightweight, transparent, and extensible tool for identifying potentially unusual financial transactions.

## Current Version: v0.4

Version 0.4 builds on the existing transaction summary, duplicate detection, and audit risk scoring functionality by introducing automated audit report export.

The application now generates a comprehensive audit report in TXT format, allowing users to review, save, and share transaction statistics, duplicate detection results, and risk analysis beyond the console.

## Features
### Basic transaction summary (v0.1)
AuditPrism provides basic transaction summary statistics:
- Read transaction records from a CSV file.
- Represent individual transactions using a Java class.
- Store and process transaction data.
- Calculate the total transaction amount.
- Calculate the largest and average transaction amount.
- Count the number of transactions above $5,000.

### Duplicate Transaction Detection (v0.2)
AuditPrism identifies potential duplicate transaction pairs using three rules:
- Matching vendor, invoice number, and amount.
- Matching vendor, amount, and date.
- Matching transaction ID.
- Report flagged transaction pairs and explain which rules were triggered.

Additional improvements:
- Skip empty CSV records and records with an incorrect number of fields.
- Identify transaction pairs that trigger duplicate detection rules.
- Display the rules triggered by each pair.

### Audit Risk Scoring (v0.3)

Introduces a rule-based scoring system to prioritize transactions for further review.

Each transaction receives a risk score based on the following rules:

| Risk Indicator | Points |
|---|---:|
| Same vendor, invoice number, and amount | 40 |
| Same vendor, amount, and date | 30 |
| Same transaction ID | 20 |
| Transaction amount greater than $5,000 | 10 |

Each rule contributes points at most once per transaction, regardless of how many other transactions match.

The total risk score ranges from 0 to 100.

#### Risk Classification

| Risk Score | Risk Level |
|---|---|
| 60–100 | HIGH |
| 30–59 | MEDIUM |
| 0–29 | LOW |

#### Risk Reporting

- Calculate a risk score for each transaction.
- Classify transactions into HIGH, MEDIUM, and LOW risk levels.
- Sort transactions by risk score in descending order.
- Display a transaction-level audit risk report.
- Summarize the number of transactions in each risk category.

### Audit Report Export (v0.4)

- Automatically creates an output directory if it does not exist.
- Generates a comprehensive audit report in TXT format.
- Includes original transaction records and summary statistics.
- Includes potential duplicate transaction pairs and matching flags.
- Includes risk scores, risk rankings, and risk-level summaries.
- Supports both console display and text file output.

**Note:** The detection results indicate potential anomalies requiring further audit investigation. They do not establish confirmed duplicate payments or fraud.

## Project Structure

```text
AuditPrism/
├── src/
│   ├── AuditApp.java
│   ├── Transaction.java
│   ├── DuplicateDetector.java
│   ├── RiskScorer.java
│   ├── RiskComparator.java
│   └── ReportExporter.java
├── data/
│   └── transactions.csv
├── output/                 # Automatically generated
│   └── audit_report.txt
├── README.md
└── .gitignore
```

- **AuditApp.java** — Main application that coordinates transaction data import, summary calculations, duplicate detection, risk analysis, and report export.
- **Transaction.java** — Represents an individual financial transaction.
- **DuplicateDetector.java** — Implements rule-based duplicate transaction detection.
- **RiskScorer.java** — Calculates transaction-level risk scores and determines risk classifications based on predefined rules.
- **RiskComparator.java** — Implements `Comparator<Transaction>` to sort transactions by risk score in descending order.
- **transactions.csv** — Sample transaction data for testing.
- **ReportExporter.java** — Generates and exports a comprehensive audit report to a TXT file.

## Technologies and Main Concepts

- Java
- Object-oriented programming
- Classes and objects
- Encapsulation and getter/setter methods
- `ArrayList` and Java Collections
- Generics and `Comparator`
- File input using CSV data
- Loops and conditional statements
- Methods and Boolean logic
- Sorting and data processing
- File output using `File` and `PrintWriter`
- String manipulation using `StringBuilder`


## How to Run

1. Install a compatible Java Development Kit (JDK) and Eclipse IDE.
2. Download or clone this repository.
3. Import the project into Eclipse as a Java project.
4. Open `src/AuditApp.java`.
5. Make sure the sample CSV file is available at `data/transactions.csv`.
6. Run `AuditApp.java` as a Java Application.
7. Open `output/audit_report.txt` to review the generated audit report.

The program reads the sample transaction data, calculates summary statistics, detects potential duplicate transactions, and performs rule-based risk analysis.

The audit results are displayed in the Eclipse Console and automatically exported to:

`output/audit_report.txt`

The output directory is automatically created if it does not exist. The report is overwritten each time the application runs.

## Audit Report Output

Starting from v0.4, AuditPrism automatically generates a comprehensive audit report at:

`output/audit_report.txt`

The report contains five main sections:

1. **Original Transactions** — Displays the original transaction records.
2. **Audit Summary** — Provides summary statistics for transaction amounts and counts.
3. **Potential Duplicate Pairs** — Identifies potentially duplicate transactions and explains the matching rules.
4. **Audit Risk Reports** — Displays transactions ranked by risk score.
5. **Audit Risk Summary** — Summarizes the number of transactions in each risk category.

The generated report can be saved, shared, and reviewed independently of the application.

## Development Roadmap

| Version | Planned Features                                   		   | Status    |
| ------- | -----------------------------------------------------------| --------- |
| v0.1    | CSV import and transaction summary                         | Completed |
| v0.2    | Rule-based duplicate transaction detection                 | Completed |
| v0.3 	  | Audit risk scoring, classification, sorting, and reporting | Completed |
| v0.4 	  | Automated TXT audit report export audit report			   | Completed |

## Project Motivation

Financial auditing involves examining transaction records, identifying irregularities, and evaluating potential risks.

This project explores how fundamental programming techniques can be applied to these tasks. It also serves as a practical exercise in software development, version control, and reproducible data analysis.

AuditPrism is intended as an educational project rather than a substitute for professional audit judgment or established audit software.

## Data Disclaimer

The sample dataset is intended for educational and testing purposes. No confidential client information should be uploaded to this public repository.

## Author

Peiheng Wang

## Version History

**v0.1** — Initial working version featuring CSV data import and transaction summary calculations.
**v0.2** — This version identifies potential duplicate transaction pairs using given rules.
**v0.3** — Introduced transaction-level risk scoring and reporting.
**v0.4** – Introduced automated TXT audit report export, integrating transaction statistics, duplicate detection results, and risk analysis into a comprehensive report.