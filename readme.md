# Hastane Otomasyon Sistemi

Bu proje, Java Swing ve MySQL kullanılarak geliştirilmiş kapsamlı bir hastane yönetim sistemi prototipidir. Nesne Yönelimli Programlama (OOP) prensipleri üzerine inşa edilmiştir.

## 🚀 Özellikler

Sistem üç ana kullanıcı rolü üzerinden yönetilmektedir:

### 1. Başhekim Paneli
* **Doktor Yönetimi:** Sisteme yeni doktor ekleme, mevcut doktorları silme ve listeleme.
* **Poliklinik Yönetimi:** Hastane bünyesindeki poliklinikleri (klinik) tanımlama ve yönetme.

### 2. Doktor Paneli
* **Çalışma Saatleri:** Doktorların kendi takvimlerini oluşturması, randevu için uygun oldukları tarih ve saatleri sisteme girmesi.
* **Randevu Takibi:** Kendisine alınan randevuları görüntüleme.

### 3. Hasta Paneli
* **Üyelik Sistemi:** Yeni hastaların sisteme kayıt olabilmesi.
* **Randevu Alma:** Poliklinik seçimi yaparak uygun doktorların boş saatlerine randevu oluşturma.
* **Randevularım:** Alınan aktif randevuların takibi.

## 🛠 Kullanılan Teknolojiler

* **Dil:** Java
* **Arayüz:** Java Swing & AWT
* **Veritabanı:** MySQL
* **Bağlantı:** JDBC (MySQL Connector/J)
* **Sunucu:** XAMPP (Apache & MySQL)

## 📋 Kurulum ve Çalıştırma

1. **Veritabanı Hazırlığı:** * XAMPP üzerinden MySQL'i başlatın.
   * `phpMyAdmin` üzerinden `hastane` adında bir veritabanı oluşturun.
   * Proje içindeki `.sql` dosyasını içeri aktarın (Import).

2. **Kütüphane:**
   * Projenin "Libraries" kısmına `mysql-connector-j` jar dosyasını ekleyin.

3. **Çalıştırma:**
   * `GirisGUI.java` dosyasını çalıştırarak sistemi başlatın.

## 👤 İletişim
**Yazılım Mühendisi Adayı:** Yiğit Özbodur  
**Üniversite:** Kahramanmaraş İstiklal Üniversitesi