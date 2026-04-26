# 🚨 SNERROE - Smart National Emergency Response & Resource Optimization Engine

## 📌 Overview
SNERROE is a real-world inspired emergency management system built using advanced **Data Structures and Algorithms in Java**.  
It simulates national-level disaster response, ambulance routing, hospital allocation, and resource optimization.

---

## 🧠 Core Objectives
- Fast emergency request handling
- Optimal ambulance & hospital allocation
- Disaster zone monitoring
- Real-time resource management
- Efficient shortest path routing
- Performance benchmarking of algorithms

---

## 🏗️ Technologies Used
- Java (Core)
- Data Structures & Algorithms
- File Handling
- Object-Oriented Programming

---

## 📂 Project Structure
SNERROE/
│
├── main/
│ └── Main.java
│
├── system/
│ ├── SystemEngine.java
│ ├── BenchmarkEngine.java
│ └── ReportGenerator.java
│
├── models/
│ ├── Citizen.java
│ ├── Hospital.java
│ ├── Ambulance.java
│ ├── DisasterZone.java
│ ├── EmergencyRequest.java
│ ├── Resource.java
│ └── RescueTeam.java
│
├── datastructures/
│ ├── bst/
│ ├── avl/
│ ├── btree/
│ ├── graph/
│ ├── heap/
│ ├── segmenttree/
│ └── fenwicktree/
│
├── algorithms/
│ ├── sorting/
│ ├── graph/
│ ├── dp/
│ └── greedy/
│
├── utils/
│ ├── Logger.java
│ ├── InputGenerator.java
│ └── FileHandler.java
│
├── exceptions/
│ ├── EmergencyException.java
│ └── DataStructureException.java
│
├── tests/
│ ├── TestBST.java
│ ├── TestAVL.java
│ ├── TestGraph.java
│ ├── TestSegmentTree.java
│ └── TestBenchmark.java
│
├── data/
│ ├── citizens.txt
│ ├── hospitals.txt
│ ├── roads.txt
│ ├── emergency_requests.txt
│ ├── disaster_zones.txt
│ └── resources.txt
│
└── logs/
├── system.log
└── benchmark.log


---

## ⚙️ Key Features

### 🌳 Data Structures Used
- BST → Complaint / record storage
- AVL Tree → Ambulance management (balanced search)
- B-Tree → Hospital database indexing
- Graph → Road network system
- Heap / Priority Queue → Emergency prioritization
- Segment Tree → Range resource monitoring
- Fenwick Tree → Fast prefix queries

---

### 🚑 Graph Algorithms
- BFS → Emergency spread simulation
- DFS → Connectivity analysis
- Dijkstra → Shortest ambulance route
- Bellman-Ford → Negative/complex weight handling
- Floyd-Warshall → All-pairs shortest path
- MST (Prim & Kruskal) → Optimal network planning

---

### ⚡ Sorting Algorithms
- Merge Sort
- Quick Sort
- Heap Sort

---

### 🧮 Optimization
- Dynamic Programming → Rescue optimization
- Greedy Algorithms → Resource allocation

---

### 📊 Benchmarking
- Execution time comparison
- Algorithm performance analysis
- Large dataset stress testing

---

## 📁 Input Data Files
- citizens.txt → citizen registry
- hospitals.txt → hospital database
- roads.txt → city road network
- emergency_requests.txt → live emergency cases
- disaster_zones.txt → disaster tracking
- resources.txt → emergency resources

---

## 🚀 How to Run

```bash
javac -d bin src/main/Main.java
java -cp bin main.Main

📈 System Capabilities
Handles large-scale emergency simulations
Supports real-time decision making
Optimized routing and allocation
Scalable architecture using advanced DS
🎯 Future Enhancements
GUI Dashboard (JavaFX / Web)
Real-time GPS integration
Database (MySQL / MongoDB)
API-based emergency integration
Machine learning-based prediction
🧾 Author Note

This project demonstrates a real-world emergency response system modeled entirely using Data Structures & Algorithms in Java, focusing on scalability, efficiency, and practical simulation.

⚠️ Disclaimer

This is an educational simulation project designed to demonstrate advanced DSA concepts in real-world emergency scenarios.
