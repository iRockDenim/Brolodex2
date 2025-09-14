package com.brolodex.app.ui.contacts

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.asLiveData
import com.brolodex.app.data.local.db.BrolodexDatabase
import com.brolodex.app.data.local.model.Contact

class ContactsViewModel(application: Application) : AndroidViewModel(application) {

    private val contactDao = BrolodexDatabase.getDatabase(application).contactDao()

    val allContacts: LiveData<List<Contact>> = contactDao.getAllContacts().asLiveData()
}
