# Singleton POC

Pattern: Singleton
Scenario: Global application configuration (AppConfig)

I studied the singleton example in iluwatar/java-design-patterns and wrote my own POC.

Key idea:
- private constructor
- one static instance
- public static getInstance()
- only one AppConfig object exists

Run:
javac AppConfig.java
java AppConfig

Output:
AppConfig instance created.
School: Shaanxi University of Technology
Same object? true
