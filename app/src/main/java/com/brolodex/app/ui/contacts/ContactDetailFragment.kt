package com.brolodex.app.ui.contacts

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.navArgs
import com.brolodex.app.R

class ContactDetailFragment : Fragment() {

    private val args: ContactDetailFragmentArgs by navArgs()
    private val viewModel: ContactDetailViewModel by viewModels {
        ContactDetailViewModelFactory(requireActivity().application, args.contactId)
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_contact_detail, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val contactNameTextView = view.findViewById<TextView>(R.id.contact_name)
        val birthdayValueTextView = view.findViewById<TextView>(R.id.birthday_value)

        viewModel.contact.observe(viewLifecycleOwner) { contact ->
            contact?.let {
                contactNameTextView.text = "${it.firstName} ${it.lastName}"
            }
        }

        viewModel.events.observe(viewLifecycleOwner) { events ->
            // A simple way to find the birthday. This could be improved.
            val birthday = events.find { it.name.equals("Birthday", ignoreCase = true) }
            if (birthday != null) {
                // TODO: Format the date
                birthdayValueTextView.text = java.util.Date(birthday.date).toString()
            } else {
                birthdayValueTextView.text = "Not set"
            }
        }

        val customFieldsRecyclerView = view.findViewById<androidx.recyclerview.widget.RecyclerView>(R.id.custom_fields_recycler_view)
        val customFieldsAdapter = CustomFieldsAdapter()
        customFieldsRecyclerView.adapter = customFieldsAdapter
        customFieldsRecyclerView.layoutManager = androidx.recyclerview.widget.LinearLayoutManager(context)

        viewModel.customFields.observe(viewLifecycleOwner) { customFields ->
            customFieldsAdapter.submitList(customFields)
        }
    }
}
