package com.brolodex.app.ui.contacts

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.brolodex.app.data.local.db.BrolodexDatabase
import com.brolodex.app.data.local.model.Contact
import kotlinx.coroutines.launch

class AddEditContactViewModel(application: Application) : AndroidViewModel(application) {

    private val contactDao = BrolodexDatabase.getDatabase(application).contactDao()

    fun saveContact(firstName: String, lastName: String) {
        viewModelScope.launch {
            val contact = Contact(firstName = firstName, lastName = lastName)
            contactDao.insert(contact)
        }
    }
}
