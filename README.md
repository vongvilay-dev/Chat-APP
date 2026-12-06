Chat-APP

ໂປຣເຈັກລະບົບແຊັດ (Web Chat Apps Script) ທີ່ຈັດເກັບທັງຝັ່ງ Web (web/index.html) ແລະ ຝັ່ງ Android (android-app/) ໄວ້ໃນ Repository ດຽວກັນ ພ້ອມລະບົບຄວາມເປັນສ່ວນຕົວຫ້ອງ 1/1 ແລະ ການປ້ອງກັນການແຄັບໜ້າຈໍ (FLAG_SECURE + Privacy Curtain).

ໂຄງສ້າງໂຟເດີ (Repository Structure)

Chat-APP/
├── android-app/
│   ├── MainActivity.java      # ໂຄ້ດຝັ່ງ Android (Java) ພ້ອມ WebView & AndroidPrivacy bridge
│   ├── MainActivity.kt        # ໂຄ້ດຝັ່ງ Android (Kotlin) ພ້ອມ WebView & AndroidPrivacy bridge
│   └── activity_main.xml      # Layout ຫຼັກທີ່ມີ WebView
├── web/
│   └── index.html             # ໜ້າ Web Chat ຫຼັກ (ແຊັດ 1/1, ກຸ່ມ, Global, ສຽງ, ສະຕິກເກີ, ໂລເຄຊັນ)
├── index_2.html               # ໄຟລ໌ສຳຮອງ / ເວີຊັນເພີ່ມເຕີມ
└── README.md                  # ຄູ່ມືການໃຊ້ງານໂປຣເຈັກ


ຄຸນສົມບັດຫຼັກ (Features)

ຫ້ອງແຊັດຫຼາກຫຼາຍ: ຮອງຮັບທັງຫ້ອງແຊັດລວມ (Global), ແຊັດສ່ວນຕົວ 1/1, ແລະ ຫ້ອງກຸ່ມ.

ຄວາມເປັນສ່ວນຕົວຫ້ອງ 1/1: ຕັ້ງຄ່າປິດ/ເປີດການສະແດງ "ອ່ານແລ້ວ", ສະຖານະ "ກຳລັງພິມ", ຊ່ອນສະຖານະອອນລາຍ, ປິດການສົ່ງຂໍ້ຄວາມ, ແລະ ລຶບຂໍ້ຄວາມອັດຕະໂນມັດ.

ການສົ່ງຂໍ້ມູນຫຼາກຫຼາຍ: ຂໍ້ຄວາມ, ສະຕິກເກີ, ຮູບພາບ, ໄຟລ໌, ຂໍ້ຄວາມສຽງ (Voice Note), ແລະ ໂລເຄຊັນ.

ປ້ອງກັນການແຄັບໜ້າຈໍ (Anti-Screenshot):

ຝັ່ງ Web (web/index.html): ມີມ່ານປິດໜ້າຈໍ (#privacyCurtain) ແລະ ເອັບເຟັກປິດບັງເມື່ອມີການສູນເສຍໂຟກັສ (blur), ປ່ຽນແທັບ (visibilitychange), ຫຼື ກົດປຸ່ມແຄັບ.

ຝັ່ງ Android (android-app/): ໃຊ້ WindowManager.LayoutParams.FLAG_SECURE ໃນລະດັບລະບົບ Android ແລະ ເຊື່ອມຕໍ່ກັບ Web ຜ່ານ @JavascriptInterface ຊື່ AndroidPrivacy (setSecureScreen(boolean)).

ວິທີຕັ້ງຄ່າ ແລະ ໃຊ້ງານ

1. ຝັ່ງ Web & GitHub Pages

ກວດສອບ WEB_APP_URL (Google Apps Script Web App URL) ໃນໄຟລ໌ web/index.html.

ໄປທີ່ Settings > Pages ໃນ GitHub Repository Chat-APP.

ເລືອກ Branch main ແລະ ໂຟເດີ /web (ຫຼື / (root) ຕາມການຕັ້ງຄ່າຂອງທ່ານ) ແລ້ວບັນທຶກ.

2. ຝັ່ງ Android (Android Studio)

ຄັດລອກ MainActivity.kt (ຫຼື MainActivity.java) ແລະ activity_main.xml ຈາກໂຟເດີ android-app/ ໄປໃສ່ໃນໂປຣເຈັກ Android ຂອງທ່ານ.

ປ່ຽນ URL ໃນ webView.loadUrl("...") ໃຫ້ຊີ້ໄປຫາລິ້ງ Web App / GitHub Pages ຂອງທ່ານ.

ຕັ້ງຄ່າສິດໃນ AndroidManifest.xml ໃຫ້ຄົບຖ້ວນ:

android.permission.INTERNET

android.permission.RECORD_AUDIO

android.permission.ACCESS_FINE_LOCATION

android.permission.ACCESS_COARSE_LOCATION

android.permission.POST_NOTIFICATIONS (ສຳລັບ Android 13+)

ການເຊື່ອມຕໍ່ລະຫວ່າງ Web ແລະ Android

ໃນ web/index.html, ເມື່ອຜູ້ໃຊ້ເປີດ/ປິດການປ້ອງກັນການແຄັບໃນເມນູ 🔒 ຄວາມເປັນສ່ວນຕົວ, ລະບົບຈະເອີ້ນ:

if (window.AndroidPrivacy && typeof window.AndroidPrivacy.setSecureScreen === 'function') {
  window.AndroidPrivacy.setSecureScreen(antiScreenshotEnabled);
}


ຊຶ່ງຝັ່ງ Android ຈະຮັບຄ່າແລ້ວປ່ຽນແປງ FLAG_SECURE ຜ່ານ runOnUiThread ທັນ
