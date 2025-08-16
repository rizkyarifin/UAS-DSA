# Soal 4 - Binary Search Tree

## a. Diagram Binary Search Tree (Langkah demi langkah)

Berikut adalah proses pembentukan Binary Search Tree (BST) dengan urutan insert: 22, 17, 12, 19, 27, 9, 25, 20, 21, 27. (Root = 22)

### Langkah 1: Insert 22
```
22
```

### Langkah 2: Insert 17
```
   22
  /
17
```

### Langkah 3: Insert 12
```
   22
  /
17
/
12
```

### Langkah 4: Insert 19
```
   22
  /
17
/ \
12 19
```

### Langkah 5: Insert 27
```
   22
  /  \
17   27
/ \
12 19
```

### Langkah 6: Insert 9
```
   22
  /  \
17   27
/ \
12 19
/
9
```

### Langkah 7: Insert 25
```
   22
  /  \
17   27
/ \   /
12 19 25
/
9
```

### Langkah 8: Insert 20
```
   22
  /  \
17   27
/ \   /
12 19 25
/     \
9     20
```

### Langkah 9: Insert 21
```
   22
  /  \
17   27
/ \   /
12 19 25
/     \
9     20
         \
         21
```

### Langkah 10: Insert 27 (duplikat, masuk ke kanan node 27)
```
   22
  /  \
17   27
/ \   / \
12 19 25 27
/     \
9     20
         \
         21
```

## Penjelasan
- Setiap angka di-insert sesuai aturan BST: kiri < node, kanan >= node.
- Angka 27 muncul dua kali, sehingga 27 kedua di-insert sebagai anak kanan dari node 27.
- Diagram di atas menunjukkan struktur BST setelah setiap langkah insert.

## b. Implementasi program dapat dilihat pada file `BinarySearchTree.java` dan `MainApp.java`.

