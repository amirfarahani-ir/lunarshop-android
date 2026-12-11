# 🌙 LunarShop - Android App

فروشگاه اینترنتی لونارشاپ برای سیستم عامل Android

**توسعه‌یافته با:** Kotlin + Jetpack Compose + WooCommerce REST API

---

## 📱 ویژگی‌های اپلیکیشن

✅ مرور محصولات و دسته‌بندی‌ها  
✅ سبد خرید (ذخیره محلی)  
✅ ثبت نام و ورود کاربر  
✅ چک‌آوت و سفارش  
✅ تاریخچه سفارش‌ها  
✅ پشتیبانی کامل فارسی (RTL)  
✅ تم نارنجی/صورتی (برند)

---

## 🚀 شروع سریع

### 1️⃣ با GitHub Desktop

```
1. این Repository را Clone کنید
2. منتظر دانلود فایل‌ها بمانید
3. بروید به "Show in Finder" (یا Explorer در Windows)
```

### 2️⃣ تنظیم WooCommerce Credentials

فایل `local.properties` را باز کنید و اطلاعات خود را وارد کنید:

```properties
WOOCOMMERCE_BASE_URL=https://your-site.com
WOOCOMMERCE_CONSUMER_KEY=ck_xxxxx
WOOCOMMERCE_CONSUMER_SECRET=cs_xxxxx
```

### 3️⃣ Build کنید

**گزینه A: GitHub Actions (پیشنهادی)**
- به تب `Actions` بروید
- Workflow `Build Android APK` را اجرا کنید
- APK را از Artifacts دانلود کنید

**گزینه B: Android Studio**
- پروژه را در Android Studio باز کنید
- صبر کنید تا Gradle Sync شود
- `Build > Build Bundle(s) / APK(s)` کلیک کنید

---

## 📂 ساختار پروژه

```
LunarShop-GitHub/
├── app/                          # کد منبع اندروید
│   ├── src/main/java/           # فایل‌های Kotlin
│   │   └── com/lunarshop/app/
│   │       ├── data/            # API + Database
│   │       ├── ui/              # Screens + ViewModels
│   │       └── di/              # Dependency Injection
│   └── build.gradle.kts         # Dependencies
│
├── .github/workflows/           # GitHub Actions
│   └── build.yml               # Automatic APK Build
│
├── build.gradle.kts            # Root Build Config
├── settings.gradle.kts         # Gradle Settings
├── local.properties            # WooCommerce Config ⚠️ Don't commit!
└── README.md                   # This file
```

---

## 🔐 اطلاعات محرمانه

⚠️ **مهم:** فایل `local.properties` شامل اطلاعات حساس است:
- در `.gitignore` قرار دارد (خودکار آپلود نمی‌شود)
- هرگز کلیدهای API را در کد قرار ندهید
- از GitHub Secrets برای build خودکار استفاده کنید

---

## 📖 مستندات کامل

- 📄 `README_FA.md` - راهنمای فارسی کامل
- 📄 `GITHUB_BUILD_GUIDE.md` - GitHub Actions Setup
- 📄 `BUILD_GUIDE.md` - تمام گزینه‌های Build
- 📄 `PROJECT_SUMMARY.md` - جزئیات معماری

---

## 🛠️ نیازمندی‌ها

- Android SDK 34+
- Kotlin 1.9+
- Gradle 8.0+
- Java 17+

---

## 📧 پشتیبانی

برای سوال‌ها و مشکلات، Issues را باز کنید.

---

**ساخته شده با ❤️ برای LunarShop**
