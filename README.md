# 🌤 WeatherApp - Android Hava Durumu Uygulaması

Android platformu için geliştirilmiş, anlık hava durumu bilgisi sunan mobil uygulama.

## 📱 Özellikler

- 🔍 Herhangi bir şehir için anlık hava durumu sorgulama
- 🌡 Sıcaklık, hissedilen sıcaklık, nem ve rüzgar bilgisi
- ⭐ Favori şehirleri kaydetme ve listeleme
- 🔔 Arka planda çalışan servis ile sıcaklık takibi

## 🛠 Kullanılan Teknolojiler

- **Java** — Android geliştirme dili
- **Retrofit** — REST API iletişimi
- **Room (SQLite)** — Yerel veritabanı
- **OpenWeatherMap API** — Hava durumu verisi
- **Android Service** — Arka plan servisi

## 📂 Uygulama Yapısı

| Ekran | Açıklama |
|---|---|
| MainActivity | Şehir arama ve anlık hava durumu |
| DetailActivity | Detaylı hava durumu bilgileri |
| FavoritesActivity | Kaydedilen favori şehirler |

## 🚀 Kurulum

1. Projeyi klonla: `git clone https://github.com/kullaniciadin/WeatherApp.git`
2. Android Studio'da aç
3. `MainActivity.java` içindeki `API_KEY` alanına OpenWeatherMap API key'ini gir
4. Çalıştır!

