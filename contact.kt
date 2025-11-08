package com.example.b__60


import android.Manifest
import android.content.Intent
import android.content.pm.PackageManager
import android.net.Uri
import android.os.Bundle
import android.provider.ContactsContract
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat

class contact : AppCompatActivity() {

    private val CONTACT_PERMISSION_CODE = 1

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.contact)

        val etContactId = findViewById<EditText>(R.id.etContactId)
        val btnEditContact = findViewById<Button>(R.id.btnEditContact)

        btnEditContact.setOnClickListener {
            val contactId = etContactId.text.toString().trim()

            if (contactId.isNotEmpty()) {
                // Check permission
                if (ContextCompat.checkSelfPermission(this, Manifest.permission.READ_CONTACTS)
                    != PackageManager.PERMISSION_GRANTED) {
                    ActivityCompat.requestPermissions(
                        this,
                        arrayOf(Manifest.permission.READ_CONTACTS, Manifest.permission.WRITE_CONTACTS),
                        CONTACT_PERMISSION_CODE
                    )
                } else {
                    editContact(contactId)
                }
            } else {
                Toast.makeText(this, "Please enter a Contact ID", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun editContact(contactId: String) {
        try {
            val contactUri: Uri = Uri.withAppendedPath(
                ContactsContract.Contacts.CONTENT_URI,
                contactId
            )

            val intent = Intent(Intent.ACTION_EDIT)
            intent.setDataAndType(contactUri, ContactsContract.Contacts.CONTENT_ITEM_TYPE)
            intent.putExtra("finishActivityOnSaveCompleted", true)
            startActivity(intent)
        } catch (e: Exception) {
            Toast.makeText(this, "Error opening contact: ${e.message}", Toast.LENGTH_LONG).show()
        }
    }

    override fun onRequestPermissionsResult(
        requestCode: Int, permissions: Array<String>, grantResults: IntArray
    ) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults)
        if (requestCode == CONTACT_PERMISSION_CODE) {
            if (grantResults.isNotEmpty() && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                Toast.makeText(this, "Permission Granted. Try again.", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(this, "Permission Denied.", Toast.LENGTH_SHORT).show()
            }
        }
    }
}