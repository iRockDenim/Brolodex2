package com.brolodex.app.ui.contacts

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.RecyclerView
import com.brolodex.app.R

class ContactsFragment : Fragment() {

    private val viewModel: ContactsViewModel by viewModels()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        setHasOptionsMenu(true)
        return inflater.inflate(R.layout.fragment_contacts, container, false)
    }

    override fun onCreateOptionsMenu(menu: android.view.Menu, inflater: android.view.MenuInflater) {
        inflater.inflate(R.menu.contacts_menu, menu)
    }

    override fun onOptionsItemSelected(item: android.view.MenuItem): Boolean {
        return when (item.itemId) {
            R.id.action_import_contacts -> {
                findNavController().navigate(R.id.action_contactsFragment_to_importContactsFragment)
                true
            }
            else -> super.onOptionsItemSelected(item)
        }
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val recyclerView = view.findViewById<RecyclerView>(R.id.contacts_recycler_view)
        val adapter = ContactsAdapter { contact ->
            val action = ContactsFragmentDirections.actionContactsFragmentToContactDetailFragment(contact.id)
            findNavController().navigate(action)
        }
        recyclerView.adapter = adapter

        viewModel.allContacts.observe(viewLifecycleOwner) { contacts ->
            contacts?.let { adapter.submitList(it) }
        }

        val fab = view.findViewById<com.google.android.material.floatingactionbutton.FloatingActionButton>(R.id.fab_add_contact)
        fab.setOnClickListener {
            findNavController().navigate(R.id.action_contactsFragment_to_addEditContactFragment)
        }
    }
}
