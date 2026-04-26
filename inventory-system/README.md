# IMS - Inventory Management System (Airtel)

## 1. Project Overview
This is a **Desktop-based** application developed for **Airtel** to solve the challenge of "poor visibility of asset ownership." Built with **Spring Boot** and **JavaFX**, it provides a secure and efficient way to track IT equipment, assignments, and device health.

## 2. System Administrator (SysAdmin) Credentials
To access the system, use the following seeded credentials:
* **Username:** 24rp01840
* **Password:** 24rp00524

## 3. Key Features
* **Tabbed Interface:** Separates asset registration from inventory management for a cleaner user experience.
* **Live Search:** Filter assets instantly by serial number or assigned staff members.
* **Auto-Guide Workflow:** The app automatically navigates the user to the inventory view after a successful record save.
* **Safety Deletions:** Includes confirmation dialogs to prevent accidental loss of important data.

## 4. Audit & Management Features
To support Airtel’s business workflows and data integrity, we implemented:
* **Export to Excel (CSV):** Managers can download the entire inventory list with one click. This ensures permanent records are kept, preventing any loss of data and aiding in long-term tracking.
* **Audit Readiness:** The IT department can generate physical status reports at any time for financial or security audits.
* **Asset Counter:** A real-time label that displays the total number of items in the system, allowing managers to know the inventory size instantly without manual calculation.

## 5. Setup & Navigation Instructions
1.  **Setup:** * Extract the ZIP file.
    * Open your IDE (Eclipse preferred) and go to **File > Import > Existing Maven Projects**.
    * Select the **IMS** folder.
    * The system uses an embedded H2 database; a seed file `ims.sql` is provided in the root directory for reference.
2.  **Running the App:**
    * Locate and run `com.airtel.inventorysystem.InventorySystemApplication`.
    * Enter the SysAdmin credentials provided above to enter the dashboard.
3.  **Navigation:**
    * Use **Tab 1** to register new assets.
    * Use **Tab 2** to search, delete, or export audit reports to the project root folder.

---
**Developed by:** Divine Umurerwa (24rp01840)  
Niyomurinzi Egide (24rp00524)