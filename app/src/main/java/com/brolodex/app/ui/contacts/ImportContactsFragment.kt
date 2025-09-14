package com.brolodex.app.ui.contacts

import android.Manifest
import android.content.pm.PackageManager
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.activity.result.contract.ActivityResultContracts
import androidx.core.content.ContextCompat
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.RecyclerView
import com.brolodex.app.R

class ImportContactsFragment : Fragment() {

    private val viewModel: ImportContactsViewModel by viewModels()
    private lateinit var adapter: ImportContactsAdapter
    private val selectedContacts = mutableListOf<PhoneContact>()

    private val requestPermissionLauncher =
        registerForActivityResult(ActivityResultContracts.RequestPermission()) { isGranted: Boolean ->
            if (isGranted) {
                viewModel.loadPhoneContacts()
            } else {
                // Handle the case where the user denies the permission.
                // You might want to show a message and pop back.
                findNavController().popBackStack()
            }
        }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        setHasOptionsMenu(true)
        return inflater.inflate(R.layout.fragment_import_contacts, container, false)
    }

    override fun onCreateOptionsMenu(menu: android.view.Menu, inflater: android.view.MenuInflater) {
        inflater.inflate(R.menu.import_menu, menu)
    }

    override fun onOptionsItemSelected(item: android.view.MenuItem): Boolean {
        return when (item.itemId) {
            R.id.action_import -> {
                onImportClicked()
                true
            }
            else -> super.onOptionsItemSelected(item)
        }
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        adapter = ImportContactsAdapter { contact, isSelected ->
            if (isSelected) {
                selectedContacts.add(contact)
            } else {
                selectedContacts.remove(contact)
            }
        }

        val recyclerView = view.findViewById<RecyclerView>(R.id.import_contacts_recycler_view)
        recyclerView.adapter = adapter

        viewModel.phoneContacts.observe(viewLifecycleOwner) { contacts ->
            adapter.submitList(contacts)
        }

        checkAndRequestPermission()
    }

    private fun checkAndRequestPermission() {
        when {
            ContextCompat.checkSelfPermission(
                requireContext(),
                Manifest.permission.READ_CONTACTS
            ) == PackageManager.PERMISSION_GRANTED -> {
                viewModel.loadPhoneContacts()
            }
            else -> {
                requestPermissionLauncher.launch(Manifest.permission.READ_CONTACTS)
            }
        }
    }

    private fun onImportClicked() {
        viewModel.importSelectedContacts(selectedContacts)
        findNavController().popBackStack()
    }
}
