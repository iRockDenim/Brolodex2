package com.brolodex.app.ui.contacts

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.brolodex.app.data.local.db.BrolodexDatabase
import com.brolodex.app.data.local.model.Contact
import kotlinx.coroutines.launch

class NotesViewModel(application: Application) : AndroidViewModel(application) {

    private val contactDao = BrolodexDatabase.getDatabase(application).contactDao()

    fun updateNotes(contact: Contact, newNotes: String) {
        viewModelScope.launch {
            val updatedContact = contact.copy(notes = newNotes)
            contactDao.update(updatedContact)
        }
    }
}
