# 🖥️ راهنمای GitHub Desktop

## مرحله 1: Clone کردن با GitHub Desktop

### اگر Repository آپلود شده است:

1. **GitHub Desktop را باز کنید**
2. کلیک کنید: **File** → **Clone Repository**
3. URL را وارد کنید:
   ```
   https://github.com/YOUR-USERNAME/lunarshop-android.git
   ```
4. مکان ذخیره‌سازی را انتخاب کنید
5. **Clone** کلیک کنید

---

## مرحله 2: تنظیم Credentials

### بعد از Clone شدن:

1. **در Windows/Mac، پروژه را پیدا کنید:**
   - GitHub Desktop میں: **Show in Finder** (Mac) یا **Show in Explorer** (Windows)

2. **فایل `local.properties` را باز کنید:**
   ```
   LunarShop-GitHub/local.properties
   ```

3. **اطلاعات WooCommerce خود را جایگزین کنید:**
   ```properties
   WOOCOMMERCE_BASE_URL=https://lunarrshop.ir
   WOOCOMMERCE_CONSUMER_KEY=ck_56cf92385af7b8135ea16225e35126de9686ca2d
   WOOCOMMERCE_CONSUMER_SECRET=cs_f8ce83efce77a30b7608739cb0dc9ffa635f632b
   ```

4. **فایل را ذخیره کنید** (Ctrl+S یا Cmd+S)

---

## مرحله 3: Commit و Push

### در GitHub Desktop:

1. **تبدیلات را ببینید:**
   - GitHub Desktop خودکار فایل‌های تغیر یافته را نشان می‌دهد

2. **پیام Commit را بنویسید:**
   ```
   Initial commit - LunarShop Android App with credentials
   ```

3. **Commit کنید:**
   - **Commit to main** کلیک کنید

4. **Push کنید:**
   - **Push origin** کلیک کنید

---

## مرحله 4: GitHub Actions Build

### بعد از Push شدن:

1. **GitHub را باز کنید:**
   - https://github.com/YOUR-USERNAME/lunarshop-android

2. **تب Actions را کلیک کنید**

3. **Workflow "Build Android APK" را ببینید**

4. **اگر خودکار شروع نشد:**
   - روی workflow کلیک کنید
   - **Run workflow** کلیک کنید

5. **صبر کنید (5-10 دقیقه):**
   - Build progress را ببینید

6. **وقتی تمام شد:**
   - **Artifacts** را ببینید
   - `app-debug.apk` را دانلود کنید

---

## ⚠️ مهم: فایل `local.properties`

**این فایل حاوی اطلاعات محرمانه است:**

✅ **داخل `.gitignore` قرار دارد** - خودکار آپلود نمی‌شود  
❌ **هرگز فایل‌های اضافی اضافه نکنید** که حاوی اطلاعات حساس باشند

---

## 🚨 اگر مشکلی پیش آمد:

### مشکل: "Authentication failed"

```bash
# GitHub Desktop را ببند
# دوباره اجرا کن و دوباره کنار بگذار
```

### مشکل: ".gitignore نادیده گرفته شد"

```bash
# GitHub Desktop را باز کن
# منو: Repository → Open in Command Prompt/Terminal
# دستور بزن:
git rm --cached local.properties
git commit -m "Remove local.properties from tracking"
git push
```

---

## ✅ خلاصه سریع

```
1. Clone کنید (GitHub Desktop)
2. تنظیمات WooCommerce را درج کنید (local.properties)
3. Commit و Push کنید (GitHub Desktop)
4. GitHub Actions به صورت خودکار APK بسازد
5. APK را دانلود کنید (Artifacts)
6. روی گوشی نصب کنید
```

---

**بس! اپ شما آماده است! 🎉**
