# راهنمای سریع 🚀

## 6 مرحله اساسی:

### 1️⃣ Repository GitHub را بسازید
- github.com → (+) → New repository
- نام: `lunarshop-android`
- کپی URL: `https://github.com/YOUR-USERNAME/lunarshop-android.git`

---

### 2️⃣ GitHub Desktop را نصب کنید
- desktop.github.com
- ورود با حساب GitHub

---

### 3️⃣ پروژه را آپلود کنید
پوشه `LunarShop-GitHub` میں **Command Prompt/Terminal** باز کنید:

```bash
git init
git add .
git config user.name "نام شما"
git config user.email "ایمیل@gmail.com"
git commit -m "Initial commit - LunarShop"
git remote add origin https://github.com/YOUR-USERNAME/lunarshop-android.git
git branch -M main
git push -u origin main
```

---

### 4️⃣ Credentials را در GitHub ذخیره کنید
GitHub → Repository → Settings → Secrets and variables → Actions → New repository secret

اینها را اضافه کنید:

| Name | Value |
|------|-------|
| `WOOCOMMERCE_BASE_URL` | `https://lunarrshop.ir` |
| `WOOCOMMERCE_CONSUMER_KEY` | `ck_56cf92385af7b8135ea16225e35126de9686ca2d` |
| `WOOCOMMERCE_CONSUMER_SECRET` | `cs_f8ce83efce77a30b7608739cb0dc9ffa635f632b` |

---

### 5️⃣ Build خودکار شروع می‌شود ✅
- GitHub Actions برای شما APK می‌سازد (5-15 دقیقه)
- Repository → Actions → وضعیت را ببینید

---

### 6️⃣ APK را دانلود کنید
- Build تمام شود (سبز ✓)
- **Artifacts** → `app-debug.apk` دانلود کنید
- به گوشی منتقل کنید و نصب کنید

---

## ⚠️ توجه:
- **local.properties** خودکار آپلود نمی‌شود (محرمانه است)
- **Secrets** محفوظ و محرمانه هستند
- هر **push** = یک **build** جدید

---

## 📱 نصب روی گوشی:
1. فایل APK را روی گوشی کپی کنید
2. درون فایل منیجر، روی فایل کلیک کنید
3. اگر "نصب از منابع نامعلوم" پیغام داد:
   - Settings → Security → Allow installation from unknown sources
4. نصب و باز کنید!

---

**برای راهنمای کامل: `COMPLETE_GUIDE_FA.md` را بخوانید**
