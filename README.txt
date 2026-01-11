TIC TAC TOE GAME - JAVA OOP

1. NAMA APLIKASI
Tic Tac Toe Game

2. DESKRIPSI
Aplikasi ini adalah permainan Tic Tac Toe berbasis console yang dibuat menggunakan bahasa Java.
Program ini memungkinkan dua pemain bermain secara bergantian dengan sistem validasi input,
penyimpanan hasil permainan ke file, serta pencatatan statistik dan riwayat game.

3. CARA MENJALANKAN
1. Buka aplikasi Eclipse
2. Buat Java Project baru
3. Buat package bernama "tictactoe"
4. Masukkan semua file .java ke dalam package tersebut
5. Jalankan file MainApp.java
6. Pilih menu yang tersedia untuk memulai permainan

4. DAFTAR CLASS DAN FUNGSINYA

MainApp
Sebagai titik awal eksekusi program.

Game
Class abstrak yang menjadi kerangka dasar semua game.

TicTacToeGame
Mengatur menu, alur permainan, dan proses bermain Tic Tac Toe.

Board
Menyimpan dan menampilkan papan permainan.

Player
Menyimpan informasi pemain seperti nama dan simbol.

HumanPlayer
Turunan dari Player untuk pemain manusia.

Move
Menyimpan data langkah yang dilakukan pemain.

InputHelper
Mengatur dan memvalidasi input dari pengguna.

ScoreManager
Menyimpan nama pemenang ke dalam file.

GameException
Menangani kesalahan input atau kesalahan permainan.

GameMenu
Menampilkan menu utama kepada pengguna.

GameStats
Menyimpan dan menampilkan statistik jumlah game dan kemenangan.

Round
Mengelola informasi ronde permainan.

Symbol
Enum yang menyimpan simbol X dan O.

GameLogger
Menyimpan catatan aktivitas game ke file log.

5. PENERAPAN KONSEP OOP

Encapsulation
Data disimpan dalam atribut private dan hanya bisa diakses melalui method.

Inheritance
Class HumanPlayer mewarisi class Player.

Polymorphism
Objek Player dapat diisi dengan objek HumanPlayer.

Abstraction
Class Game digunakan sebagai class abstrak yang diimplementasikan oleh TicTacToeGame.

6. KESIMPULAN
Program Tic Tac Toe ini telah memenuhi seluruh persyaratan tugas OOP karena menggunakan
konsep Object Oriented Programming, memiliki menu, fitur penyimpanan file, validasi input,
serta struktur class yang lengkap dan terorganisir.
