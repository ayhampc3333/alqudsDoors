package com.mohe.qssagates17

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import kotlinx.android.synthetic.main.item_layout.view.*

class customAdapter(context: Context,private val objects: Array<out String> , private val img:Array<out Int> ) :
    ArrayAdapter<String>(context, R.layout.item_layout, objects) {

    override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
        var l:LayoutInflater = LayoutInflater.from(context)

        var costom:View =l.inflate(R.layout.item_layout,parent,false)




        costom.textViewItem.text=objects!![position]
        var p:String
        if (position <= 6) {
            p = "مفتوح"
        } else p = "مغلق"
        costom.textView2Item.text=p
        costom.imageItem.setImageResource(img!![position])
        return costom
    }
}