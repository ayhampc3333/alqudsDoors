package com.mohe.qssagates17

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import kotlinx.android.synthetic.main.activity_show.*

class ShowActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_show)

        var door= arrayOf("باب العمود","باب الساهرة","باب الأسباط","باب المغاربة","باب الجديد","باب الخليل","باب النبي داود","باب الرحمة","باب الجنائز","باب السكينة","باب حطة الصغير")
        var imagg= arrayOf(R.drawable.amod,R.drawable.sahra,R.drawable.asdab,R.drawable.mqarba,R.drawable.iron,R.drawable.dklel,R.drawable.dawoud,R.drawable.rahma,R.drawable.jnaazzz,R.drawable.skana,R.drawable.small)
        var alhala= arrayOf("مفتوح","مغلق")
        var tfasel = arrayOf("يُعد من أجمل وأشهر أبواب القدس","بُني في عهد السلطان سليمان القانوني","هو المدخل المؤدي مباشرة إلى المسجد الأقصى","هو أصغر أبواب القدس، ويؤدي إلى المسجد الأقصى أيضًا","فُتح في العهد العثماني","كان يُستخدم للخروج نحو مدينة يافا","بجوار قبر النبي داود حسب الموروثات","فُتح في العهد العثماني","كان يُستخدم لإخراج الجنائز إلى مقبرة باب الرحمة","مغلق منذ قرون","أحد الأبواب القديمة المغلقة")
       var moqa= arrayOf("يقع في منتصف الحائط الشمالي","يقع شمال شرق باب العمود","في الجهة الشرقية","في الجهة الجنوبية الغربية","يقع شمال غرب البلدة القديمة","في الجهة الغربية","في الجهة الجنوبية","في الجهة الشرقية","بجوار باب الرحمة","في الجهة الجنوبية الشرقية","في الجهة الشمالية")
        val myadapter = customAdapter(this,door,imagg)
listvieww.adapter=myadapter

        listvieww.setOnItemClickListener { adapterView, view, i, l ->
            var z=adapterView.getItemAtPosition(i)
            var intent=Intent(this,DetailsActivity::class.java)
            intent.putExtra("namedoor",z.toString())
            intent.putExtra("imgdoor",(imagg[i]).toString())
            intent.putExtra("alhaladoor",if (i<=6) alhala[0] else alhala[1])
            intent.putExtra("tfaseldoor",tfasel[i])
            intent.putExtra("moqadoor",moqa[i])
            startActivity(intent)




        }




    }
}