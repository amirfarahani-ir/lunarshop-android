# راهنمای Build کردن APK برای LunarShop

چون Android SDK روی این سیستم نصب نیست، چند راه حل دارید:

---

## ✅ روش 1: استفاده از GitHub Actions (پیشنهادی)

### مراحل:
1. **پروژه رو روی GitHub بذارید:**
   ```bash
   cd LunarShopApp
   git init
   git add .
   git commit -m "Initial commit"
   git remote add origin https://github.com/YOUR_USERNAME/lunarshop.git
   git push -u origin master
   ```

2. **API credentials رو به Secrets اضافه کنید:**
   - برید به: `Settings > Secrets and variables > Actions`
   - 3 تا Secret اضافه کنید:
     - `WOOCOMMERCE_BASE_URL` = آدرس سایت شما
     - `WOOCOMMERCE_CONSUMER_KEY` = کلید consumer
     - `WOOCOMMERCE_CONSUMER_SECRET` = کلید secret

3. **Workflow اجرا میشه:**
   - رفته به تب `Actions`
   - روی `Build Android APK` کلیک کنید
   - بعد از build، APK رو از `Artifacts` دانلود کنید

**مزیت**: رایگان و خودکار  
**زمان**: حدود 5-10 دقیقه

---

## ✅ روش 2: نصب Android Studio روی سیستم خودتون

### سیستم‌های Windows/Mac/Linux:
1. دانلود از: https://developer.android.com/studio
2. نصب و باز کردن پروژه
3. تنظیم credentials در `app/build.gradle.kts`
4. کلیک روی `Build > Build Bundle(s) / APK(s) > Build APK(s)`

**زمان**: 20-30 دقیقه (شامل دانلود)

---

## ✅ روش 3: Build آنلاین بدون GitHub

### سرویس‌های آنلاین:
- **Codemagic** (رایگان تا 500 دقیقه/ماه): https://codemagic.io
- **Bitrise** (رایگان محدود): https://www.bitrise.io
- **AppCenter** (Microsoft): https://appcenter.ms

---

## ✅ روش 4: دادن پروژه به یک دوست که Android Studio داره

فایل ZIP پروژه رو بهش بدید، credentials رو تنظیم کنه و APK رو build کنه.

---

## 🔑 اطلاعاتی که باید تنظیم بشه:

بعد از اینکه URL و کلیدها رو بهم بدید، من این فایل‌ها رو برای شما آماده می‌کنم:

### فایل 1: `app/build.gradle.kts`
```kotlin
buildConfigField("String", "BASE_URL", "\"https://your-site.com\"")
buildConfigField("String", "CONSUMER_KEY", "\"ck_xxxxx\"")
buildConfigField("String", "CONSUMER_SECRET", "\"cs_xxxxx\"")
```

### فایل 2: `local.properties` (برای Android Studio)
```properties
WOOCOMMERCE_BASE_URL=https://your-site.com
WOOCOMMERCE_CONSUMER_KEY=ck_xxxxx
WOOCOMMERCE_CONSUMER_SECRET=cs_xxxxx
```

---

## 📱 بعد از Build:

فایل APK در این مسیر خواهد بود:
```
app/build/outputs/apk/debug/app-debug.apk
```

این فایل رو می‌تونید مستقیم روی گوشی Android نصب کنید.

---

## ❓ کدوم روش رو ترجیح میدید؟

1. **روش 1** (GitHub Actions) → سریع، رایگان، خودکار
2. **روش 2** (Android Studio) → کنترل کامل، آفلاین
3. **روش 3** (سرویس آنلاین) → بدون نیاز به نصب
4. **روش 4** (کمک دوست) → سریع اگر کسی نزدیک باشه

اطلاعات WooCommerce خودتون رو بهم بدید تا فایل‌ها رو آماده کنم! 🚀
