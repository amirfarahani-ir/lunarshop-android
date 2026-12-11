# 📱 راهنمای کامل: آپلود پروژه و دریافت APK از GitHub

## ✅ مرحله 1: ایجاد Repository روی GitHub

### 1.1 ورود به GitHub
- به **github.com** بروید و وارد حسابتان شوید
- اگر حساب ندارید، ثبت نام کنید

### 1.2 ایجاد Repository جدید
1. روی **+** (در گوشه سمت راست بالا) کلیک کنید
2. **New repository** را انتخاب کنید
3. اطلاعات را پر کنید:
   - **Repository name**: `lunarshop-android` (یا نام دلخواه)
   - **Description**: `LunarShop Android App`
   - **Public** یا **Private** انتخاب کنید
   - ✅ **Add a README file** را انتخاب کنید (اختیاری)
   - ❌ **.gitignore و License** را اضافه نکنید (پروژه‌تان قبلاً دارد)

4. روی **Create repository** کلیک کنید

### 1.3 کپی کردن URL Repository
- صفحه جدید Repository باز می‌شود
- دکمه سبز **Code** ◀ کلیک کنید
- **HTTPS** را انتخاب کنید (یا SSH اگر تنظیم کرده‌اید)
- لینک را کپی کنید:
  ```
  https://github.com/YOUR-USERNAME/lunarshop-android.git
  ```

---

## ✅ مرحله 2: GitHub Desktop را نصب و راه‌اندازی کنید

### 2.1 نصب GitHub Desktop
- به **desktop.github.com** بروید
- نسخه مناسب برای سیستم‌عامل خود دانلود کنید (Windows/Mac)
- نصب کنید

### 2.2 ورود به GitHub Desktop
1. GitHub Desktop را باز کنید
2. **Sign in with browser** یا **Sign in** کلیک کنید
3. حساب GitHub خود را وارد کنید

---

## ✅ مرحله 3: آپلود پروژه با GitHub Desktop

### 3.1 اولین بار: پوشه پروژه را آماده کنید
1. **پوشه `LunarShop-GitHub`** را در سیستم‌تان پیدا کنید
2. درون آن یک **Command Prompt/Terminal** باز کنید:
   - **Windows**: Shift + Right Click درون پوشه → "Open Command window here"
   - **Mac**: Right Click → "New Terminal at Folder"

3. این دستورات را وارد کنید:
   ```bash
   git init
   git add .
   git config user.name "YOUR-NAME"
   git config user.email "YOUR-EMAIL@example.com"
   git commit -m "Initial commit - LunarShop Android App"
   ```

### 3.2 ریموت را تعریف کنید
```bash
git remote add origin https://github.com/YOUR-USERNAME/lunarshop-android.git
git branch -M main
git push -u origin main
```

**نکته**: اگر خطای احراز هویت گرفتید:
- **Windows**: Git Credential Manager می‌پرسد تا حسابتان را وارد کنید
- **Mac**: دستور `git config credential.helper osxkeychain` را اجرا کنید

### 3.3 یا: با GitHub Desktop
1. GitHub Desktop را باز کنید
2. **File** → **Add Local Repository**
3. پوشه `LunarShop-GitHub` را انتخاب کنید
4. در سمت چپ، **Publish repository** کلیک کنید
5. اطلاعات را پر کنید و **Publish** کلیک کنید

---

## ✅ مرحله 4: تنظیم Secrets در GitHub

### 4.1 گذاشتن Credentials به صورت امن

**❌ هرگز نکنید**: Credentials را مستقیماً کد میں بنویسید

**✅ کنید**: از GitHub Secrets استفاده کنید

### 4.2 مراحل:
1. به **GitHub** بروید: `https://github.com/YOUR-USERNAME/lunarshop-android`
2. **Settings** (تنظیمات) کلیک کنید
3. سمت چپ: **Secrets and variables** → **Actions**
4. **New repository secret** کلیک کنید

### 4.3 اضافه کردن Secrets
3 عنوان Secret را ایجاد کنید:

#### Secret 1:
- **Name**: `WOOCOMMERCE_BASE_URL`
- **Value**: `https://lunarrshop.ir`
- **Add secret** کلیک کنید

#### Secret 2:
- **Name**: `WOOCOMMERCE_CONSUMER_KEY`
- **Value**: `ck_56cf92385af7b8135ea16225e35126de9686ca2d`
- **Add secret** کلیک کنید

#### Secret 3:
- **Name**: `WOOCOMMERCE_CONSUMER_SECRET`
- **Value**: `cs_f8ce83efce77a30b7608739cb0dc9ffa635f632b`
- **Add secret** کلیک کنید

---

## ✅ مرحله 5: اجرای Build با GitHub Actions

### 5.1 صبر کنید تا Build خودکار شروع شود
- بعد از push کردن، GitHub Actions **خودکار** شروع می‌شود
- به تب **Actions** بروید
- آخرین workflow را ببینید: "Build Android APK"

### 5.2 اگر خودکار شروع نشد:
1. تب **Actions** کلیک کنید
2. سمت چپ: **Build Android APK** انتخاب کنید
3. **Run workflow** کلیک کنید
4. **Run workflow** دوباره کلیک کنید

### 5.3 صبر کنید
- Build **5-15 دقیقه** طول می‌کشد
- وضعیت را ببینید (زرد = در حال، سبز = موفق، قرمز = خطا)

---

## ✅ مرحله 6: دانلود APK

### 6.1 وقتی Build تمام شد (سبز ✓)
1. روی workflow کلیک کنید
2. **Artifacts** بخش را ببینید
3. `app-debug.apk` را دانلود کنید

### 6.2 نصب روی گوشی
1. فایل `app-debug.apk` را به گوشی منتقل کنید
2. درون فایل منیجر، روی فایل کلیک کنید
3. اگر پیغام "نصب از منابع نامعلوم" ظاهر شد:
   - **تنظیمات** → **امنیت** → **نصب از منابع ناشناخته** را فعال کنید
   - دوباره نصب کنید
4. **نصب کنید** و **باز کنید**

---

## 🐛 حل مشکلات

### مشکل: Build ناموفق (قرمز ✗)
1. تب **Actions** بروید
2. روی workflow ناموفق کلیک کنید
3. لاگ خطا را ببینید
4. سوالات متداول زیر را بررسی کنید:

#### ❌ Secrets درست نیستند:
```
Error: Credentials not found
```
✅ **حل**: Secrets را درست وارد کرده‌اید؟ دوباره بررسی کنید

#### ❌ Gradle build fail:
```
Error: Gradle build failed
```
✅ **حل**: پروژه‌تان درست تنظیم‌شده؟ Build files صحیح هستند؟

#### ❌ SDK version مشکل دارد:
```
Error: Installed Build Tools revision X.X.X is too old
```
✅ **حل**: Build tools به صورت خودکار دانلود می‌شوند

---

## 📝 مرجع دستورات Terminal

### اگر می‌خواهید مجدداً شروع کنید:

```bash
# حذف git history
cd LunarShop-GitHub
rm -rf .git

# دوباره شروع:
git init
git add .
git config user.name "YOUR-NAME"
git config user.email "YOUR-EMAIL"
git commit -m "Initial commit"
git remote add origin https://github.com/YOUR-USERNAME/lunarshop-android.git
git branch -M main
git push -u origin main
```

---

## ✅ خلاصه سریع (5 مرحله)

```
1️⃣  Repository جدید در GitHub ایجاد کنید
2️⃣  GitHub Desktop را نصب کنید
3️⃣  پروژه را آپلود کنید (git push)
4️⃣  3 تا Secret در GitHub تنظیم کنید
5️⃣  APK را از Artifacts دانلود کنید
```

---

## 🎉 تمام!

اپلیکیشن شما اکنون بر روی GitHub است و GitHub Actions به صورت خودکار APK می‌سازد!

**هر بار که کد را تغییر دهید و push کنید، APK جدید ساخته می‌شود.**

---

## 📞 نکات مهم

- ✅ **local.properties** خودکار آپلود نمی‌شود (محرمانه)
- ✅ **Credentials** در Secrets محفوظ هستند
- ✅ هر push = یک build جدید
- ✅ APK‌ها **30 روز** ذخیره می‌شوند

**اگر سوالی دارید، بپرسید!** 🚀
