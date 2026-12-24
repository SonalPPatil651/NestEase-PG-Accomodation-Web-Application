\# NestEase – Setup \& Implementation Log



\*\*Project:\*\* NestEase – PG Accommodation Discovery and Management Platform  

\*\*Document:\*\* Setup \& Implementation Log  

\*\*Version:\*\* 1.0  

\*\*Last Updated:\*\* 24 December 2026  

\*\*Status:\*\* Initial Repository Setup



\---



\## 1. Project Overview



NestEase is a PG Accommodation Discovery and Management Platform designed to simplify the process of finding, listing, booking and managing paying guest accommodations.



The platform will provide separate functionality for tenants, property owners and administrators.



\### 1.1 Project Objectives



\- Allow tenants to discover and explore PG accommodations.

\- Allow property owners to list and manage their properties.

\- Support room availability and booking management.

\- Integrate secure online payments through Razorpay.

\- Allow tenants to submit reviews and complaints.

\- Provide role-based access and administrative controls.



\### 1.2 Technology Stack



| Component | Technology |

|---|---|

| Backend | Java 21, Spring Boot 3.x |

| Backend architecture | Modular Monolith |

| ORM | Spring Data JPA / Hibernate |

| Database | MySQL |

| Security | Spring Security + JWT |

| Frontend | React.js |

| State management | Redux Toolkit |

| HTTP client | Axios |

| Payment gateway | Razorpay |

| Build tool | Maven |

| Version control | Git and GitHub |



\*\*Architecture decision:\*\* The initial implementation will use a modular monolith with one Spring Boot application, one Maven build, one deployable JAR and one MySQL database. Microservices, Eureka and API Gateway are not part of the MVP.



\---



\## 2. Development Environment



\*\*Operating System:\*\* Windows  

\*\*Terminal:\*\* Windows Command Prompt (CMD)  

\*\*Local project directory:\*\*



`D:\\Projects\\NestEase-PG-Accomodation-Web-Application`



\*\*Git version:\*\* `2.48.1.windows.1`



\*\*Git credential helper:\*\* `manager`



\---



\## 3. GitHub Repository Setup



\### Step 3.1 – Create the GitHub Repository



\- Created a public GitHub repository.

\- Repository owner: `SonalPPatil651`

\- Repository name: `NestEase-PG-Accomodation-Web-Application`

\- Initialized the repository with a README.md file.



\*\*Repository URL:\*\*



https://github.com/SonalPPatil651/NestEase-PG-Accomodation-Web-Application



\*\*Status:\*\* Completed.



\### Step 3.2 – Verify Git Installation



Executed:



`git --version`



Output:



`git version 2.48.1.windows.1`



\*\*Status:\*\* Verified.



\### Step 3.3 – Clone the Repository



Cloned the remote GitHub repository to:



`D:\\Projects\\NestEase-PG-Accomodation-Web-Application`



\*\*Status:\*\* Completed.



\### Step 3.4 – Create the Develop Branch



Executed:



`git checkout -b develop`



Created a local development branch named `develop`.



The repository uses the following branch strategy:



\- `main`: Primary branch.

\- `develop`: Shared integration and development branch.



\*\*Status:\*\* Completed.



\### Step 3.5 – Configure Git Credential Manager



The initial push attempt failed because GitHub does not support password authentication for Git operations over HTTPS.



Error encountered:



`Invalid username or token. Password authentication is not supported for Git operations.`



Configured Git Credential Manager:



`git config --global credential.helper manager`



Verified the configuration:



`git config --global --get credential.helper`



Expected output:



`manager`



Checked Windows Credential Manager under Windows Credentials > Generic Credentials. No existing GitHub credential was found. Unrelated credentials were left unchanged.



Selected browser-based authentication for GitHub.



\*\*Status:\*\* Completed.



\### Step 3.6 – Push Develop Branch to GitHub



Executed:



`git push -u origin develop`



Git requested browser authentication. Authentication was completed successfully.



The push output confirmed:



\- Remote branch `develop` was created.

\- Local branch `develop` was pushed successfully.

\- Upstream tracking was configured as `origin/develop`.



\*\*Status:\*\* Completed.



\### Step 3.7 – Verify Branch Configuration



Executed:



`git status`



Output:



`On branch develop`



`Your branch is up to date with 'origin/develop'.`



`nothing to commit, working tree clean`



Executed:



`git branch -vv`



Output:



`\* develop 8136782 \[origin/develop] Update README.md`



`  main    8136782 \[origin/main] Update README.md`



Executed:



`git branch --show-current`



Output:



`develop`



\*\*Verification result:\*\*



\- Current branch: `develop`

\- Remote tracking: `origin/develop`

\- Main branch tracking: `origin/main`

\- Working tree: Clean

\- Local and remote develop branches: Synchronized



\*\*Status:\*\* Completed and verified.



\---



\## 4. Project Directory Structure Setup



\### Step 4.1 – Inspect Existing Repository



Executed:



`dir`



Initially, the repository contained only:



`README.md`



Inspected the file using:



`type README.md`



Existing content:



`# NestEase-PG-Accommodation-Web-Application`



Verified the current branch:



`git branch --show-current`



Output:



`develop`



\*\*Status:\*\* Completed.



\### Step 4.2 – Create Main Project Directories



Executed:



`mkdir backend frontend documentation`



Successfully created:



\- `backend/`

\- `frontend/`

\- `documentation/`



Verified using:



`dir`



The directory listing confirmed that all three directories were created successfully.



\*\*Status:\*\* Completed and verified.



\---



\## 5. Current Repository Structure



At the time of this document's creation:



```text

NestEase-PG-Accomodation-Web-Application/

│

├── backend/

│

├── frontend/

│

├── documentation/

│

└── README.md

```



The detailed Spring Boot package structure and React application structure will be created during their respective initialization stages.



\---



\## 6. Git Workflow



The following workflow will be followed during development:



1\. Work on the `develop` branch or a dedicated feature branch.

2\. Implement and test the assigned functionality.

3\. Review changes before committing.

4\. Commit changes with meaningful messages.

5\. Push changes to GitHub.

6\. Integrate completed features into `develop`.

7\. Merge stable code into `main` when appropriate.



Both team members should coordinate before integrating changes into shared branches.



\---



\## 7. Pending Activities



| Step | Activity | Status |

|---|---|---|

| 1 | Create GitHub repository | Completed |

| 2 | Clone repository locally | Completed |

| 3 | Configure Git branches | Completed |

| 4 | Configure Git authentication | Completed |

| 5 | Push develop branch | Completed |

| 6 | Verify remote tracking | Completed |

| 7 | Create main project directories | Completed |

| 8 | Create backend README | Pending |

| 9 | Create frontend README | Pending |

| 10 | Create documentation README | Pending |

| 11 | Configure root .gitignore | Pending |

| 12 | Update root README | Pending |

| 13 | Commit and push directory structure | Pending |

| 14 | Initialize Spring Boot application | Pending |

| 15 | Initialize React application | Pending |



\---



\## 8. Important Implementation Decisions



\- The project will follow a modular monolith architecture.

\- Backend and frontend code will remain in separate directories.

\- The `develop` branch will be used for ongoing integration.

\- Sensitive configuration such as database passwords, JWT secrets and Razorpay credentials must not be committed to GitHub.

\- Backend APIs will use the `/api/v1` base path.

\- DTOs will be used for API request and response objects rather than exposing JPA entities directly.

\- Authentication and authorization will be enforced by the backend.



\---



\## 9. Documentation Maintenance



This file is the master implementation log.



For every future implementation milestone, update this document with:



\- Objective and step number.

\- Commands and configuration changes.

\- Files and folders created or modified.

\- Actual execution results.

\- Verification performed.

\- Problems encountered and their resolutions.

\- Pending activities and next steps.



Do not mark an activity as completed until its result has been verified.



\*\*End of initial setup log.\*\*

