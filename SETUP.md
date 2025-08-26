# 🚀 دليل إعداد النظام

## المتطلبات الأساسية

- **Java 17+**
- **Node.js 18+**
- **PostgreSQL 12+**
- **Maven 3.6+**

## خطوات الإعداد

### 1. إعداد قاعدة البيانات

1. **إنشاء قاعدة بيانات PostgreSQL:**

   ```sql
   CREATE DATABASE permits;
   ```

2. **تحديث إعدادات قاعدة البيانات** في `src/main/resources/application.properties`:
   ```properties
   spring.datasource.url=jdbc:postgresql://localhost:5432/permits
   spring.datasource.username=your_username
   spring.datasource.password=your_password
   ```

### 2. تشغيل الباك إند (Spring Boot)

```bash
# من المجلد الرئيسي
mvn spring-boot:run
```

أو

```bash
# من المجلد الرئيسي
npm run dev:backend
```

### 3. تشغيل الفرونت إند (Next.js)

```bash
# من مجلد frontend
cd frontend
npm run dev
```

أو

```bash
# من المجلد الرئيسي
npm run dev:frontend
```

### 4. تشغيل النظام كاملاً

```bash
# من المجلد الرئيسي
npm run dev
```

## بيانات تسجيل الدخول الافتراضية

- **اسم المستخدم:** `admin`
- **كلمة المرور:** `admin`

## الوصول للنظام

- **الفرونت إند:** http://localhost:3000
- **الباك إند API:** http://localhost:8080/api
- **وثائق API:** http://localhost:8080/swagger-ui.html

## استكشاف الأخطاء

### مشكلة CORS

إذا واجهت مشكلة CORS، تأكد من:

1. تحديث `app.cors.allowed-origin` في `application.properties`
2. تحديث `SecurityConfig.java` للسماح بـ `localhost:3000`

### مشكلة قاعدة البيانات

1. تأكد من تشغيل PostgreSQL
2. تحقق من صحة بيانات الاتصال
3. تأكد من وجود قاعدة البيانات

### مشكلة المنافذ

1. تأكد من أن المنفذ 8080 متاح للباك إند
2. تأكد من أن المنفذ 3000 متاح للفرونت إند

## إعادة تشغيل النظام

```bash
# إيقاف النظام
Ctrl + C

# إعادة التشغيل
npm run dev
```

## تحديث النظام

```bash
# تحديث الفرونت إند
cd frontend
npm install
npm run build

# تحديث الباك إند
mvn clean install
```

