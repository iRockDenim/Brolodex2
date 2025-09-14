package com.brolodex.app.ui.contacts

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import androidx.navigation.fragment.navArgs
import com.brolodex.app.R

class NotesFragment : Fragment() {

    private val args: NotesFragmentArgs by navArgs()
    private val viewModel: NotesViewModel by viewModels()
    private val detailViewModel: ContactDetailViewModel by viewModels {
        ContactDetailViewModelFactory(requireActivity().application, args.contactId)
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_notes, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val notesEditText = view.findViewById<EditText>(R.id.edit_text_notes)
        val saveButton = view.findViewById<Button>(R.id.button_save_notes)

        detailViewModel.contact.observe(viewLifecycleOwner) { contact ->
            contact?.let {
                notesEditText.setText(it.notes)
            }
        }

        saveButton.setOnClickListener {
            val contact = detailViewModel.contact.value
            if (contact != null) {
                val newNotes = notesEditText.text.toString()
                viewModel.updateNotes(contact, newNotes)
                findNavController().popBackStack()
            }
        }
    }
}
