package com.brolodex.app.ui.contacts

import android.app.Application
import android.provider.ContactsContract
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.viewModelScope
import com.brolodex.app.data.local.db.BrolodexDatabase
import com.brolodex.app.data.local.model.Contact
import kotlinx.coroutines.launch

data class PhoneContact(
    val id: Long,
    val name: String,
    var isSelected: Boolean = false
)

class ImportContactsViewModel(application: Application) : AndroidViewModel(application) {

    private val _phoneContacts = MutableLiveData<List<PhoneContact>>()
    val phoneContacts: LiveData<List<PhoneContact>> = _phoneContacts

    private val contactDao = BrolodexDatabase.getDatabase(application).contactDao()

    fun loadPhoneContacts() {
        viewModelScope.launch {
            val contactsList = mutableListOf<PhoneContact>()
            val contentResolver = getApplication<Application>().contentResolver
            val cursor = contentResolver.query(
                ContactsContract.Contacts.CONTENT_URI,
                null,
                null,
                null,
                ContactsContract.Contacts.DISPLAY_NAME + " ASC"
            )

            if (cursor != null && cursor.count > 0) {
                val idIndex = cursor.getColumnIndex(ContactsContract.Contacts._ID)
                val nameIndex = cursor.getColumnIndex(ContactsContract.Contacts.DISPLAY_NAME)

                while (cursor.moveToNext()) {
                    val id = cursor.getLong(idIndex)
                    val name = cursor.getString(nameIndex)
                    if (name != null) {
                        contactsList.add(PhoneContact(id, name))
                    }
                }
                cursor.close()
            }
            _phoneContacts.postValue(contactsList)
        }
    }

    fun importSelectedContacts(selectedContacts: List<PhoneContact>) {
        viewModelScope.launch {
            selectedContacts.forEach { phoneContact ->
                // A simple split of the name. This could be improved.
                val nameParts = phoneContact.name.split(" ", limit = 2)
                val firstName = nameParts.getOrNull(0) ?: ""
                val lastName = nameParts.getOrNull(1) ?: ""
                val contact = Contact(firstName = firstName, lastName = lastName)
                contactDao.insert(contact)
            }
        }
    }
}
