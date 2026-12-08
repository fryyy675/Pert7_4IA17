# Apa itu Git dan Mengapa Git Membantu Kerja Sama Tim

## Apa itu Git?

Git adalah **sistem kontrol versi terdistribusi** (*distributed version control system*). Git mencatat setiap perubahan pada file proyek sehingga kita bisa melihat riwayat perubahan, siapa yang mengubah, kapan, dan kenapa, serta bisa kembali ke versi sebelumnya kapan saja. Git berjalan di komputer lokal. Setiap anggota tim memiliki salinan lengkap proyek beserta riwayatnya. **GitHub**, **GitLab**, dan **Bitbucket** adalah layanan hosting untuk menyimpan repository Git secara online.

## Mengapa Git Membantu Kerja Sama Tim?

1. **Banyak orang bisa mengerjakan proyek yang sama.** Setiap anggota bekerja di salinannya sendiri, lalu menggabungkan hasilnya.
2. **Branching.** Setiap fitur dikerjakan di cabang (*branch*) terpisah, jadi kode utama tetap aman sampai fitur selesai dan siap digabung (*merge*).
3. **Riwayat perubahan jelas.** Setiap *commit* mencatat siapa, kapan, dan apa yang diubah, sehingga mudah ditelusuri.
4. **Mudah memperbaiki kesalahan.** Jika ada bug atau salah ubah, kode bisa dikembalikan ke versi yang masih benar.
5. **Mengurangi konflik file.** Git menggabungkan perubahan dari beberapa orang secara otomatis. Jika ada bagian yang bentrok, Git menandainya untuk diselesaikan bersama.
6. **Backup dan kolaborasi online.** Kode tersimpan di server (misalnya GitHub), jadi tidak hilang jika komputer rusak, dan bisa diakses anggota tim dari mana saja.
7. **Code review.** Lewat *pull request*, anggota tim bisa memeriksa dan mendiskusikan kode sebelum digabung.
8. **Bisa bekerja offline.** Karena terdistribusi, commit bisa dilakukan tanpa internet dan di-*push* nanti.

## Perintah Dasar Git

| Perintah | Fungsi |
|----------|--------|
| `git init` | Membuat repository baru |
| `git clone <url>` | Menyalin repository dari server |
| `git add .` | Menandai perubahan untuk di-commit |
| `git commit -m "pesan"` | Menyimpan perubahan ke riwayat |
| `git push` | Mengirim commit ke repository online |
| `git pull` | Mengambil dan menggabungkan perubahan terbaru |
| `git branch` / `git checkout -b` | Melihat / membuat cabang |
| `git merge` | Menggabungkan cabang |
