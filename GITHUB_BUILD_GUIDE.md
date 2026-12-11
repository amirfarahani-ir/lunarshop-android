# 🚀 راهنمای Build با GitHub Actions

## مرحله 1: آپلود پروژه به GitHub

```bash
cd LunarShopApp
git init
git add .
git commit -m "Initial commit - LunarShop Android App"

# حساب GitHub خود را وصل کنید (USERNAME خود را جایگزین کنید)
git remote add origin https://github.com/USERNAME/lunarshop-android.git
git branch -M main
git push -u origin main
```

## مرحله 2: تنظیم Secrets در GitHub

1. به صفحه repository خود بروید
2. بروید به: **Settings** > **Secrets and variables** > **Actions**
3. روی **New repository secret** کلیک کنید
4. این 3 تا Secret را اضافه کنید:

| Name | Value |
|------|-------|
| `WOOCOMMERCE_BASE_URL` | `https://lunarrshop.ir` |
| `WOOCOMMERCE_CONSUMER_KEY` | `ck_56cf92385af7b8135ea16225e35126de9686ca2d` |
| `WOOCOMMERCE_CONSUMER_SECRET` | `cs_f8ce83efce77a30b7608739cb0dc9ffa635f632b` |

## مرحله 3: اجرای Build

1. بروید به تب **Actions**
2. روی workflow "Build Android APK" کلیک کنید
3. روی **Run workflow** کلیک کنید
4. صبر کنید تا build تمام شود (5-10 دقیقه)
5. بعد از اتمام، فایل APK را از **Artifacts** دانلود کنید

## 📱 نصب APK

فایل دانلود شده (`lunarshop-debug.apk`) را روی گوشی Android خود منتقل کنید و نصب کنید.

**نکته**: باید در تنظیمات گوشی، نصب از منابع ناشناخته را فعال کنید.

---

✅ **پروژه شما آماده است!** کافیه این مراحل رو انجام بدید.
