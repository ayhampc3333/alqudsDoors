package com.mohe.qssagates17

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import kotlinx.android.synthetic.main.item_layout.view.*
import kotlin.math.cos

class CustomAdapter(context: Context,private var objects: Array<out String> , private var img:Array<out Int> , private var text:Array<out String>) :
    ArrayAdapter<String>(context, R.layout.item_layout  , objects) {
    override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
        var l:LayoutInflater=LayoutInflater.from(context)
        var costom:View=l.inflate(R.layout.item_layout,parent,false)
        costom.textViewItem.text=objects[position]
        costom.textView2Item.text=text[position]
        costom.imageItem.setImageResource(img[position])
        return costom
    }
}