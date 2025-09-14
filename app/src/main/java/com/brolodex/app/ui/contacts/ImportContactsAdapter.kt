package com.brolodex.app.ui.contacts

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.CheckBox
import android.widget.TextView
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.brolodex.app.R

class ImportContactsAdapter(private val onContactSelected: (PhoneContact, Boolean) -> Unit) :
    ListAdapter<PhoneContact, ImportContactsAdapter.ImportContactViewHolder>(PhoneContactsComparator()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ImportContactViewHolder {
        return ImportContactViewHolder.create(parent)
    }

    override fun onBindViewHolder(holder: ImportContactViewHolder, position: Int) {
        val current = getItem(position)
        holder.bind(current, onContactSelected)
    }

    class ImportContactViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val nameTextView: TextView = itemView.findViewById(R.id.contact_name)
        private val checkBox: CheckBox = itemView.findViewById(R.id.contact_checkbox)

        fun bind(contact: PhoneContact, onContactSelected: (PhoneContact, Boolean) -> Unit) {
            nameTextView.text = contact.name
            checkBox.isChecked = contact.isSelected

            itemView.setOnClickListener {
                checkBox.isChecked = !checkBox.isChecked
                onContactSelected(contact, checkBox.isChecked)
            }
            checkBox.setOnCheckedChangeListener { _, isChecked ->
                onContactSelected(contact, isChecked)
            }
        }

        companion object {
            fun create(parent: ViewGroup): ImportContactViewHolder {
                val view: View = LayoutInflater.from(parent.context)
                    .inflate(R.layout.import_contact_list_item, parent, false)
                return ImportContactViewHolder(view)
            }
        }
    }

    class PhoneContactsComparator : DiffUtil.ItemCallback<PhoneContact>() {
        override fun areItemsTheSame(oldItem: PhoneContact, newItem: PhoneContact): Boolean {
            return oldItem.id == newItem.id
        }

        override fun areContentsTheSame(oldItem: PhoneContact, newItem: PhoneContact): Boolean {
            return oldItem == newItem
        }
    }
}
