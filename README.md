# learnTrack
# LearnTrack – Student & Course Management System

## Project Description

LearnTrack is a console-based Student & Course Management System.
It allows an admin to manage:

- Students
- Courses
- Enrollments

The system supports:
- Adding and viewing students
- Creating and managing courses
- Enrolling students into courses
- Updating course and enrollment statuses

The project follows a layered architecture:

- Menu Layer – handles user input and menu navigation
- Service Layer – contains business logic
- Repository Layer – stores objects
- Model Layer – contains entities and enums

## 🔧 Environment

- The application is written in **Java** and runs completely in the **console**.
- **JDK 17** is used for development.
- **Any JDK version 11 or above** is compatible with this project.

---

## ▶ How to Set Up and Run the Project

- Download the project **ZIP file**
- Extract the ZIP file
- Move the extracted folder to your desired location
- Open your preferred **IDE** (IntelliJ IDEA, Eclipse, or VS Code)
- Open the project from the extracted folder
- Navigate to: src/com/airtribe/learntrack/Main.java
- Run the `Main` class


After running, the **console menu** will appear and you can start using **LearnTrack**.

> - For more details navigate to the **docs folder**

## Class diagram


[![](https://mermaid.ink/img/pako:eNqtV2Fv2jAQ_SuRpU3t1iJQoaxRV6kFNiFBW42ulaZ8cZMrWAsOsh1W1vW_z3aME5OkZNL4Qnzvzn53fr44LyhMIkA-CmPM-ZDgOcPLgAb03Tvvc_VPY1MZFXsTvAH2tm9A9czeLTCeUO8loJ78fSRUeCQyg5lghM69J8K4uMZLcM0yvMIKS0zigL7mK8xEGoGc9sV1fMQiXBjTY5LEgKmHQ0HW4EQPkpRxeJNfqF3KVCLgISMrQRJaiI5ShpVpTB8AfnKDZMvMBBYp97j-c2iMKEvieFnMw6GiBjxLdFy0ZdysaZKEOB5iAR7YCdXQwPkqVUz2bP2IpkvebNOdbE0-5-cgJ4CsOBcXmfFycDe-H2XPg5vp7WR0Nxqa4eX1YDSZqGFlnf7v7Hty_y5ITMTGGygS0LAKY7pKxT2OSYRFwuy-Sp6PwFzw4NCAXEurBtTar4pRlaiJMdKvQeUIaiAq9e5YC7swjr4CVcUupOUoVAqACtUiSkItI7lSC2gjQT6HYE5fk-0YUSG38DoRX-QikQ22CdTgtiB1uOkGS-Acz-GwGfcZsDUJmyrJtDgTZBnjKDLIAxGLkVKHZetiSSp2YNUJ5ebfsCFsn42_9XkC2UGN8WozjiwQEy6MnRdUqA1DEHIdviMY0xDK_DPgTVo7LmrxzMRdppnRIZqJrppSoZOUaeWgnWtN4JdJOkdzCulKnaXd9uQyzNGrzWx7VPLTnXfsHcJ7tPQNVgkn8iySf9STDdzY3Dlew4GBq7awLiRD6ypcF5V7NEx1Kru8996bYtLw0CvPy9XKDmX8jT62vFFhY_0-4Quy2ltZc9E5_3N8vK2vMm9vJwHqBMg7Pr6QTx_kU556QM0d5C2XgBZuCMrFLrFjz-ZSAYVcNeL2-QK3rf5brYsKZfheyEBfIdxDrLxLmsidy8dLBVRKIg-ylAqok2xpwWLKlZMrB7eQ2x3RNclfZHYbSvadCjtYfVVm5mq1rxBbv8rtqHnnVK1a61pHoMZdCic7MzpZ58DsKsolXMYdkmW4RCyg6AjNGYmQ_4RjDkdI3ujka0uOke4bARILkNdw5MvHCJ5wGosAydYh41aY_kiSJfIFS2UkS9L5ws6TdWfzmWNdgEbA9JUD-Sedvp4D-S_oGfmdTrvV6Z2e9Hvd3tnpWbcr0Q3yu_1Wr91un_R6p72z_tlJ9_T1CP3Wy7Zbn_q9IwSR0t3UfFypv9e_YZKAlA?type=png)](https://mermaid.live/edit#pako:eNqtV2Fv2jAQ_SuRpU3t1iJQoaxRV6kFNiFBW42ulaZ8cZMrWAsOsh1W1vW_z3aME5OkZNL4Qnzvzn53fr44LyhMIkA-CmPM-ZDgOcPLgAb03Tvvc_VPY1MZFXsTvAH2tm9A9czeLTCeUO8loJ78fSRUeCQyg5lghM69J8K4uMZLcM0yvMIKS0zigL7mK8xEGoGc9sV1fMQiXBjTY5LEgKmHQ0HW4EQPkpRxeJNfqF3KVCLgISMrQRJaiI5ShpVpTB8AfnKDZMvMBBYp97j-c2iMKEvieFnMw6GiBjxLdFy0ZdysaZKEOB5iAR7YCdXQwPkqVUz2bP2IpkvebNOdbE0-5-cgJ4CsOBcXmfFycDe-H2XPg5vp7WR0Nxqa4eX1YDSZqGFlnf7v7Hty_y5ITMTGGygS0LAKY7pKxT2OSYRFwuy-Sp6PwFzw4NCAXEurBtTar4pRlaiJMdKvQeUIaiAq9e5YC7swjr4CVcUupOUoVAqACtUiSkItI7lSC2gjQT6HYE5fk-0YUSG38DoRX-QikQ22CdTgtiB1uOkGS-Acz-GwGfcZsDUJmyrJtDgTZBnjKDLIAxGLkVKHZetiSSp2YNUJ5ebfsCFsn42_9XkC2UGN8WozjiwQEy6MnRdUqA1DEHIdviMY0xDK_DPgTVo7LmrxzMRdppnRIZqJrppSoZOUaeWgnWtN4JdJOkdzCulKnaXd9uQyzNGrzWx7VPLTnXfsHcJ7tPQNVgkn8iySf9STDdzY3Dlew4GBq7awLiRD6ypcF5V7NEx1Kru8996bYtLw0CvPy9XKDmX8jT62vFFhY_0-4Quy2ltZc9E5_3N8vK2vMm9vJwHqBMg7Pr6QTx_kU556QM0d5C2XgBZuCMrFLrFjz-ZSAYVcNeL2-QK3rf5brYsKZfheyEBfIdxDrLxLmsidy8dLBVRKIg-ylAqok2xpwWLKlZMrB7eQ2x3RNclfZHYbSvadCjtYfVVm5mq1rxBbv8rtqHnnVK1a61pHoMZdCic7MzpZ58DsKsolXMYdkmW4RCyg6AjNGYmQ_4RjDkdI3ujka0uOke4bARILkNdw5MvHCJ5wGosAydYh41aY_kiSJfIFS2UkS9L5ws6TdWfzmWNdgEbA9JUD-Sedvp4D-S_oGfmdTrvV6Z2e9Hvd3tnpWbcr0Q3yu_1Wr91un_R6p72z_tlJ9_T1CP3Wy7Zbn_q9IwSR0t3UfFypv9e_YZKAlA)