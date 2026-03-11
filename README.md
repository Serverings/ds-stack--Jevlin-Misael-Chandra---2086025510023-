# Data Structures Assignment

Repository ini berisi implementasi beberapa soal yang berkaitan dengan **struktur data Stack dan pemrosesan algoritma** menggunakan bahasa **Java**.

Setiap soal diimplementasikan dalam file Java yang berbeda:

- Nomor1.java
- Nomor2.java
- Nomor3.java
- Nomor4.java
- Nomor5.java

---

# Cara Compile dan Menjalankan Program

Pastikan Java sudah terinstall.

Cek dengan:

```bash
java -version
javac -version
```

---

# Question 1

Compile:
```bash
javac Nomor1.java
```

Run:
```bash
java Nomor1
```

---

# Question 2

Compile:
```bash
javac Nomor2.java
```

Run:
```bash
java Nomor2
```

---

# Question 3

Compile:
```bash
javac Nomor3.java
```

Run:
```bash
java Nomor3
```

---

# Question 4

Compile:
```bash
javac Nomor4.java
```

Run:
```bash
java Nomor4
```

---

# Question 5 — Momentum Stack

Compile:
```bash
javac Nomor5.java
```

Run:
```bash
java Nomor5
```

Program akan meminta input velocity.

Contoh:
Masukkan velocity: 10
Output: 1 2 5 10


# Format Input dan Contoh Penggunaan

## Question 1 — Bracket Checker
Program mengecek apakah tanda kurung dalam sebuah string **balanced** atau tidak.
### Input
String yang berisi karakter kurung.
Contoh: {[()]}
Output:Balanced

Jika tidak seimbang: Not Balanced

# Question 2 — Reverse Polish Notation (RPN)
Program menghitung ekspresi **Reverse Polish Notation** menggunakan stack.
### Input
Ekspresi RPN dengan spasi sebagai pemisah.

Contoh:
5 1 2 + 4 * + 3 -

Output: 14

# Question 3 — Instruction Builder

Program menghasilkan instruksi menggunakan operasi:
1  d  +


Keterangan:
1 = nilai awal
d = double (×2)
+ = tambah


### Contoh Input

5
1 5 6 3 2

### Contoh Output

1d+1+d+d+1d+d+d+1d+d+d+1d+

Program menggunakan **representasi binary** untuk menentukan urutan operasi.


# Question 4 — Security System

Program mensimulasikan sistem keamanan menggunakan operasi stack untuk memproses serangkaian perintah.
Input berupa perintah yang diproses secara berurutan untuk menentukan kondisi sistem.

# Question 5 — Momentum Stack
Program ini menggunakan **stack** untuk menghitung urutan momentum berdasarkan nilai velocity.

Algoritma:

1. Program menerima input velocity.
2. Nilai velocity dimasukkan ke dalam stack.
3. Nilai terus dibagi 2 sampai mencapai 1.
4. Semua nilai dimasukkan ke dalam stack.
5. Stack dipop untuk mencetak nilai dari kecil ke besar.

### Contoh

Input:
Masukkan velocity: 20
Proses:
20 → 10 → 5 → 2 → 1

Stack menyimpan: 20 10 5 2 1

Output setelah pop: 1 2 5 10 20

# Asumsi dan Edge Cases

### Question 1
- Input hanya berisi karakter kurung `()[]{}`.
- Jika urutan tidak benar maka dianggap tidak balanced.

### Question 2
- Token dipisahkan oleh spasi.
- Operasi yang didukung:

+
-
*
/

- Ekspresi harus valid.

### Question 3
- Semua angka target adalah bilangan bulat positif.
- Program menggunakan representasi binary untuk membangun instruksi.

### Question 4
- Input mengikuti format yang diberikan pada soal.

### Question 5
- Velocity harus berupa bilangan bulat positif.
- Jika velocity = 1 maka output hanya:
1

# Laporan

Laporan lengkap dapat ditemukan pada folder:

/report
```
File:
```
report.pdf
```
# Author

Nama: Jevlin Misael Chandra
NIM: 2086022510023