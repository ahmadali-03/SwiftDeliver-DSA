# SwiftDeliver-DSA

SwiftDeliver is a robust desktop courier and delivery management application built using **JavaFX**. The project simulates a real-world logistics ecosystem featuring separate workflows for customers/users (to manage profiles and place orders) and admins (to manage routing maps and simulate deliveries).

The backend engine is built entirely from scratch to showcase the practical application of core **Data Structures and Algorithms (DSA)** to solve complex optimization and logistics problems.

---

## 🛠️ DSA Concepts Implemented

* **Graphs:** Maps out delivery routes, locations, and intersections, allowing the system to handle complex layout networks.
* **Min-Heap (Priority Queue):** Implements **Dijkstra's Algorithm** on the location graph to dynamically calculate the shortest and fastest delivery routes for the administrator.
* **Queues:** Manages the incoming order pipelines, ensuring packages are processed fairly on a First-In, First-Out (FIFO) basis.
* **Custom Linked Lists:** Built completely from scratch to manage dynamic user data and sequential order tracking efficiently without relying on standard Java array resizing.
* **HashMaps (Built-in):** Leveraged for lightning-fast, $O(1)$ lookups of user credentials, system configurations, and indexed order data.

---

## 🔑 Test Credentials

Use these pre-configured login credentials to explore the system:

### 👤 Customer Accounts
| Username | Password |
| :--- | :--- |
| `aak` | `aak` |
| `salu` | `salu` |

### Admin Account
| Username | Password |
| :--- | :--- |
| `ahmad03` | `admin` |

---

## 🚀 How to Use the Application

Follow this optimal testing workflow to see all the data structures and features in action:

### Step 1: Customer Workflow (Placing Orders & Managing Funds)
1. **Login:** Launch the application and log in using one of the customer accounts (e.g., `aak` / `aak`).
2. **Top-up Wallet:** Navigate to your **Profile** section. Customers have an account balance which you can update/top-up directly from this screen.
3. **Place an Order:** Go to the **Add Delivery** section. Choose your destination, fill out the order details, and place the order. This pushes the order directly into the system's processing **Queue**.

### Step 2: Admin Workflow (Route Optimization & Simulation)
1. **Login:** Log out of the customer account and sign in using the Admin credentials (`ahmad03` / `admin`).
2. **Manage the Network Graph:** Head to the graph management section. As an admin, you have full control over the structural layout. You can:
   * **Add Nodes** (Create new locations/hubs).
   * **Delete Nodes** (Remove existing hubs).
   * **Add Edges** (Connect two locations with a specific distance/weight).
3. **View Users:** Check the user management tab to view a comprehensive list of all registered users saved in the system.
4. **Run Delivery Simulation:** Select the pending orders from the queue and trigger the **Delivery Simulation**. The app will run Dijkstra's Algorithm through your custom Min-Heap to find and visualize the absolute shortest path across the graph nodes to deliver the package!

---

## 💻 Setup and Requirements
* **Java Development Kit (JDK):** Version 17 or higher.
* **JavaFX:** Component modules included via Maven wrapper.
* **IDE:** Developed using IntelliJ IDEA. Simply open the root directory, let Maven import the dependencies, and run `Main.java`.
