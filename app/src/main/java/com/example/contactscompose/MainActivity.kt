package com.example.contactscompose

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.contactscompose.ui.theme.ContactsComposeTheme


class MainActivity : ComponentActivity() {

    val contact = Contact(
        name = "Евгений",
        surname = "Андреевич",
        familyName = "Лукашин",
        phone = "+7 495 495 95 95",
        address = "г.Москва, 3-я улица Строителей, д.25, к.12",
        email = "Elukashin@praktikum.ru",
        imageRes = null,
        isFavorite = true
    )


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ContactsComposeTheme() {
                ContactDetails(contact)
            }
        }
    }
}

@Composable
fun ContactDetails(contact: Contact) {
    Column {
        Image(contact)
        FullName(contact)
        ContactData(contact)
    }
}

@Preview("Contact1", showSystemUi = true)
@Composable
fun ContactDetailsPreview1() {
    val contact = Contact(
        name = "Евгений",
        surname = "Андреевич",
        familyName = "Лукашин",
        phone = "+7 495 495 95 95",
        address = "г.Москва, 3-я улица Строителей, д.25, к.12",
        email = "Elukashin@praktikum.ru",
        imageRes = null,
        isFavorite = true
    )

    ContactDetails(contact)
}

@Preview ("Contact2", showSystemUi = true)
@Composable
fun ContactDetailsPreview2() {
    val contact = Contact(
        name = "Евгений",
        familyName = "Лукашин",
        phone = "+7 495 495 95 95",
        address = "г.Москва, 3-я улица Строителей, д.25, к.12",
        imageRes = R.drawable.lukash,
    )

    ContactDetails(contact)
}

@Composable
fun ContactData(contact: Contact) {
    Column(Modifier.fillMaxWidth()) {

        InfoRow(stringResource(R.string.phone), contact.phone)
        InfoRow(stringResource(R.string.address), contact.address)
        contact.email?.let {
            InfoRow(stringResource(R.string.email), it)
        }
    }
}

@Composable
fun InfoRow(name: String, description: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 10.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            modifier = Modifier.weight(1f),
            textAlign = TextAlign.End,
            text = "$name:  ",
        )
        Text(
            text = description,
            Modifier.weight(1f)
        )
    }
}

@Composable
private fun FullName(contact: Contact) {

    val name = listOfNotNull(
        contact.name,
        contact.surname
    ).joinToString(" ")

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 40.dp)
    ) {
        Row(
            modifier = Modifier.align(Alignment.CenterHorizontally),
        ) {
            Text(
                text = name,
                style = TextStyle(
                    fontWeight = FontWeight.Bold,
                    fontSize = 20.sp
                )
            )
        }

        Row(
            modifier = Modifier.align(Alignment.CenterHorizontally),
        ) {
            Text(
                text = contact.familyName,
                textAlign = TextAlign.Center,
                style = TextStyle(
                    fontWeight = FontWeight.Bold,
                    fontSize = 25.sp
                )
            )

            if (contact.isFavorite)
                Icon(
                    modifier = Modifier
                        .padding(start = 6.dp)
                        .align(Alignment.CenterVertically),
                    painter = painterResource(id = android.R.drawable.star_big_on),
                    tint = Color.Unspecified,
                    contentDescription = null
                )
        }
    }
}

@Composable
private fun Image(contact: Contact) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(20.dp),
        horizontalArrangement = Arrangement.Center
    ) {
        if (contact.imageRes == null) {
            val initials = buildString {
                append(contact.name.firstOrNull()?.uppercase() ?: "")
                append(contact.familyName.firstOrNull()?.uppercase() ?: "")
            }
            Box {
                Icon(
                    painter = painterResource(id = R.drawable.circle),
                    contentDescription = null,
                    tint = Color.LightGray
                )
                Text(
                    modifier = Modifier.align(Alignment.Center),
                    text = initials,
                    style = TextStyle(
                        fontWeight = FontWeight.Bold
                    )
                )
            }
        } else {
            Image(
                modifier = Modifier.size(120.dp, 60.dp),
                painter = painterResource(contact.imageRes),
                contentDescription = null,
                contentScale = ContentScale.Crop
            )
        }
    }
}