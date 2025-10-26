# ordinance and resolution management system

## 📖 chapter 1 – introduction

the **sangguniang bayan office of general mariano alvarez, cavite** handles thousands of legislative documents such as ordinances and resolutions. proper management of these documents is essential for governance, transparency, and historical record-keeping. however, the current manual process leads to inefficiencies such as difficulty locating files, long processing time, and risk of document misplacement.

---

### 🔎 background of the study

an **ordinance** is a local law enacted by a municipal legislative body, establishing permanent rules or regulations. a **resolution**, on the other hand, expresses opinions, policies, or decisions of a legislative body and is more temporary in nature.

according to tanner (1990), an ordinance acts as a legislative law, while smith (2005) explains that only another ordinance can repeal an existing ordinance—not a resolution. rushing (1979) supports this distinction by emphasizing that ordinances require formal legislative procedures.

the sangguniang bayan office of **general mariano alvarez (gma), cavite** manages:

- 📚 **100+ ordinances** (producing up to 10 new ordinances monthly)
- 📑 **2,000+ resolutions** (producing up to 100 new resolutions monthly)
- 🗂 documents classified under **7 categories** such as safety, peace and order, disaster preparedness, etc.
- 🕒 ordinance publication began in **1995**, and resolutions in **1981**

currently, producing an ordinance takes **1–2 months**, while a resolution takes **1 month** due to manual processes.

---

### 🎯 objective of the study

the aim of this project is to **develop a document management system** for ordinances and resolutions to support efficient storage, retrieval, and record tracking.

specifically, the system allows users to:

✅ print ordinance and resolution files

✅ import pdf files

✅ add, update, delete, and view records (name, classification, year, id number)

✅ search records efficiently

---

### 📌 scope and limitation of the study

this study focuses on designing a **desktop-based system** that stores and manages ordinance and resolution files digitally. the system includes:

- document classification
- basic file handling
- search and retrieval functionality
- record management

**limitations:**

- not web-based
- intended for internal office use only
- does not include automated pdf parsing or digital signatures

---

### 👥 significance of the study

this system will greatly benefit the **employees of the sangguniang bayan office** by:

- reducing document retrieval time
- minimizing risk of lost or misplaced files
- improving office productivity and workflow
- providing an organized document archive

---

### 🔗 reference

https://municipal.uslegal.com/ordinances-resolutions-and-other-legislation/

---

## ⚙️ build output description

when building this java application, all jar file dependencies are automatically copied into the `dist/lib` folder. the `manifest.mf` file includes a class-path definition for these libraries.

### ▶️ how to run

from the command line, go to the `dist` folder and run:

```
java -jar "OOPProject.jar"
```

### 📦 how to distribute

zip the entire **dist folder** (including the `lib` subfolder) and distribute the zip file.

---

### 🔧 notes

- if two jar files have the same name, only the first one is copied
- only `.jar` files are included in `lib`
- class-path entries of library manifests must be accessible at runtime
- to set the main class: right-click project → properties → run → set main class

---

### ✅ author
**justine lejana**

---

### ✅ technologies used
- java
- swing gui
- netbeans ide
- object-oriented programming

---

### 💡 project status
🚧 in development

---

### 📜 license
this project is for academic purposes.

---

*thank you for viewing this documentation!* 👨‍💻

