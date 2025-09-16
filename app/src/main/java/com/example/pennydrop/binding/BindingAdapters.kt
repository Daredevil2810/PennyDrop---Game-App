package com.example.pennydrop.binding

import android.view.View
import androidx.databinding.BindingAdapter

import android.widget.ImageView
import androidx.annotation.ColorInt

@BindingAdapter("isHidden")
fun bindIsHidden(view: View, isInvisible: Boolean) {
    view.visibility = if (isInvisible) View.INVISIBLE else View.VISIBLE
}

@BindingAdapter("tint")
fun setImageViewTint(view: ImageView, @ColorInt color: Int) {
    view.setColorFilter(color)
}