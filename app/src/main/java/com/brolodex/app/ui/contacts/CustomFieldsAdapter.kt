package com.brolodex.app.ui.contacts

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.brolodex.app.R
import com.brolodex.app.data.local.model.CustomField

class CustomFieldsAdapter : ListAdapter<CustomField, CustomFieldsAdapter.CustomFieldViewHolder>(CustomFieldsComparator()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CustomFieldViewHolder {
        return CustomFieldViewHolder.create(parent)
    }

    override fun onBindViewHolder(holder: CustomFieldViewHolder, position: Int) {
        val current = getItem(position)
        holder.bind(current)
    }

    class CustomFieldViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val nameTextView: TextView = itemView.findViewById(R.id.custom_field_name)
        private val valueTextView: TextView = itemView.findViewById(R.id.custom_field_value)

        fun bind(customField: CustomField) {
            nameTextView.text = customField.name
            valueTextView.text = customField.value
        }

        companion object {
            fun create(parent: ViewGroup): CustomFieldViewHolder {
                val view: View = LayoutInflater.from(parent.context)
                    .inflate(R.layout.custom_field_list_item, parent, false)
                return CustomFieldViewHolder(view)
            }
        }
    }

    class CustomFieldsComparator : DiffUtil.ItemCallback<CustomField>() {
        override fun areItemsTheSame(oldItem: CustomField, newItem: CustomField): Boolean {
            return oldItem.id == newItem.id
        }

        override fun areContentsTheSame(oldItem: CustomField, newItem: CustomField): Boolean {
            return oldItem == newItem
        }
    }
}
