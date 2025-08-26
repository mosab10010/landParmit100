# نظام إدارة التصاريح - Land Permit Management System

## 📋 وصف المشروع

نظام متكامل لإدارة تصاريح استخدام الأراضي، يتكون من:
- **Backend**: Spring Boot API مع قاعدة بيانات PostgreSQL
- **Frontend**: React/Next.js مع تصميم عربي جميل
- **نظام مستخدمين**: مستخدمين عاديين ومشرفين

## 🚀 الميزات

### للمستخدمين العاديين:
- تسجيل دخول آمن
- تقديم طلبات تصاريح جديدة
- متابعة حالة الطلبات
- لوحة تحكم شخصية

### للمشرفين:
- لوحة تحكم إدارية شاملة
- مراجعة والموافقة على الطلبات
- إحصائيات مفصلة
- إدارة المستخدمين

## 🛠️ التقنيات المستخدمة

### Backend:
- **Java 17**
- **Spring Boot 3.3.2**
- **Spring Data JPA**
- **PostgreSQL**
- **Maven**

### Frontend:
- **Next.js 14**
- **React 18**
- **TypeScript**
- **Tailwind CSS**
- **Lucide Icons**

## 📁 هيكل المشروع

```
land_parmit2-main/
├── src/                    # Backend (Spring Boot)
│   ├── main/java/
│   │   └── com/landpermit/
│   │       ├── controllers/    # REST Controllers
│   │       ├── domain/         # Domain Models
│   │       ├── repositories/   # Data Access Layer
│   │       └── service/        # Business Logic
│   └── resources/
│       └── application.properties
├── frontend/              # Frontend (Next.js)
│   ├── src/
│   │   ├── app/           # App Router
│   │   ├── components/    # Reusable Components
│   │   ├── services/      # API Services
│   │   └── types/         # TypeScript Types
│   └── package.json
└── pom.xml               # Maven Configuration
```

## 🚀 كيفية التشغيل

### متطلبات النظام:
- Java 17+
- Maven 3.6+
- Node.js 18+
- PostgreSQL 12+

### 1. تشغيل Backend:
```bash
# في المجلد الرئيسي
mvn clean install
mvn spring-boot:run
```

### 2. تشغيل Frontend:
```bash
# في مجلد frontend
cd frontend
npm install
npm run dev
```

### 3. إعداد قاعدة البيانات:
- إنشاء قاعدة بيانات PostgreSQL باسم `landpermit`
- تحديث `application.properties` بمعلومات الاتصال

## 🔐 بيانات تسجيل الدخول

### المستخدم العادي:
- **اسم المستخدم**: `user`
- **كلمة المرور**: `user123`

### المشرف:
- **اسم المستخدم**: `admin`
- **كلمة المرور**: `admin123`

## 🌐 الصفحات المتاحة

- **الصفحة الرئيسية**: `/` - صفحة الترحيب
- **صفحة الاختيار**: `/auth` - اختيار نوع المستخدم
- **تسجيل دخول المستخدم**: `/login` - للمستخدمين العاديين
- **تسجيل دخول الإدارة**: `/admin/login` - للمشرفين
- **لوحة تحكم المستخدم**: `/dashboard` - بعد تسجيل دخول المستخدم
- **لوحة تحكم الإدارة**: `/admin` - بعد تسجيل دخول المشرف
- **إنشاء تصريح جديد**: `/permits/new` - نموذج إنشاء التصريح

## 🔧 إعدادات التطوير

### Backend:
- Port: 8080
- Database: PostgreSQL
- JPA/Hibernate

### Frontend:
- Port: 3000
- Next.js App Router
- Tailwind CSS
- TypeScript

## 📱 التصميم

- تصميم متجاوب (Responsive Design)
- دعم اللغة العربية
- ألوان متدرجة جميلة
- أيقونات حديثة
- تجربة مستخدم سلسة

## 🐛 استكشاف الأخطاء

### مشاكل Backend شائعة:
1. **Port 8080 مشغول**: `lsof -i :8080` ثم `kill -9 <PID>`
2. **مشاكل قاعدة البيانات**: تأكد من تشغيل PostgreSQL
3. **مشاكل Maven**: `mvn clean install`

### مشاكل Frontend شائعة:
1. **مشاكل Node modules**: `rm -rf node_modules && npm install`
2. **مشاكل Next.js**: `npm run build`

## 📞 الدعم

للمساعدة أو الاستفسارات، يرجى التواصل مع فريق التطوير.

## 📄 الترخيص

هذا المشروع مخصص للعرض والتطوير.

---

**تم التطوير بواسطة فريق تطوير نظام إدارة التصاريح** 🚀
