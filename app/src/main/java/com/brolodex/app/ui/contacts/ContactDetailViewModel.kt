package com.brolodex.app.ui.contacts

import android.app.Application
import androidx.lifecycle.*
import com.brolodex.app.data.local.db.BrolodexDatabase
import com.brolodex.app.data.local.model.Contact
import com.brolodex.app.data.local.model.CustomField
import com.brolodex.app.data.local.model.Event

class ContactDetailViewModel(application: Application, contactId: Long) : AndroidViewModel(application) {

    private val contactDao = BrolodexDatabase.getDatabase(application).contactDao()
    private val eventDao = BrolodexDatabase.getDatabase(application).eventDao()
    private val customFieldDao = BrolodexDatabase.getDatabase(application).customFieldDao()

    val contact: LiveData<Contact?> = contactDao.getContactById(contactId).asLiveData()
    val events: LiveData<List<Event>> = eventDao.getEventsForContact(contactId).asLiveData()
    val customFields: LiveData<List<CustomField>> = customFieldDao.getCustomFieldsForContact(contactId).asLiveData()

}

class ContactDetailViewModelFactory(private val application: Application, private val contactId: Long) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(ContactDetailViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return ContactDetailViewModel(application, contactId) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
