# V2RAYNETIR — Mobile Build Starter

این نسخه برای مدیریت سورس از گوشی و ساخت APK در GitHub Actions آماده شده است.

## ساخت APK بدون کامپیوتر
1. یک حساب GitHub بسازید یا وارد حساب خود شوید.
2. یک مخزن جدید با نام `V2RAYNETIR` بسازید.
3. فایل‌های این ZIP را در ریشه مخزن بارگذاری کنید؛ فایل مخفی `.github` و محتوای آن نیز باید بارگذاری شود.
4. از تب Actions اجرای `Build V2RAYNETIR APK` را باز کنید و در صورت نیاز `Run workflow` را بزنید.
5. پس از پایان موفق، از بخش Artifacts فایل `V2RAYNETIR-debug-apk` را دریافت کنید.

## پیش‌نیازهای ساخت
- JDK 17
- Gradle 8.9
- Android Gradle Plugin 8.7.3
- Android SDK 35

## وضعیت فنی
این سورس یک نمونه رابط کاربری اولیه با Kotlin و Jetpack Compose است.
دکمه اتصال فعلاً نمایشی است و هنوز به Xray core، Android VpnService، parser کانفیگ‌ها، QR scanner یا subscription متصل نیست. بنابراین APK احتمالی این مرحله VPN واقعی برقرار نمی‌کند.

## مجوزها
این اسکلت نمونه تحت MIT است. این موضوع مجوز اجزای ثالث را تغییر نمی‌دهد. در صورت استفاده یا مشتق‌سازی از V2RayNG/Xray، مجوز و تعهدات هر جزء باید جداگانه بررسی و رعایت شود.
