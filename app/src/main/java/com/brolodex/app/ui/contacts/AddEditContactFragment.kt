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
import com.brolodex.app.R

class AddEditContactFragment : Fragment() {

    private val viewModel: AddEditContactViewModel by viewModels()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_add_edit_contact, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val firstNameEditText = view.findViewById<EditText>(R.id.edit_text_first_name)
        val lastNameEditText = view.findViewById<EditText>(R.id.edit_text_last_name)
        val saveButton = view.findViewById<Button>(R.id.button_save)

        saveButton.setOnClickListener {
            val firstName = firstNameEditText.text.toString()
            val lastName = lastNameEditText.text.toString()

            if (firstName.isNotBlank() && lastName.isNotBlank()) {
                viewModel.saveContact(firstName, lastName)
                findNavController().popBackStack()
            }
        }
    }
}
