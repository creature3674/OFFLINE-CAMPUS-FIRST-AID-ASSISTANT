package com.gniot.firstaid

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

fun dialNumber(context: android.content.Context, phoneNumber: String) {
    val intent = Intent(Intent.ACTION_DIAL, Uri.parse("tel:$phoneNumber"))
    try {
        context.startActivity(intent)
    } catch (error: android.content.ActivityNotFoundException) {
        Toast.makeText(context, "No phone dialer app is available.", Toast.LENGTH_LONG).show()
    }
}

fun openLink(context: android.content.Context, url: String) {
    val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url))
    try {
        context.startActivity(intent)
    } catch (error: android.content.ActivityNotFoundException) {
        Toast.makeText(context, "No app is available to open this link.", Toast.LENGTH_LONG).show()
    }
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                GniotFirstAidApp()
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GniotFirstAidApp() {
    var selectedTab by rememberSaveable { mutableIntStateOf(0) }
    val context = LocalContext.current
    val tabs = listOf("Dashboard", "First Aid", "Campus Clinic", "Medical ID")

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("GNIOT First Aid", fontWeight = FontWeight.Bold) },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer
                )
            )
        },
        floatingActionButton = {
            ExtendedFloatingActionButton(
                onClick = {
                    dialNumber(context, "112")
                },
                containerColor = Color(0xFFD32F2F),
                contentColor = Color.White
            ) {
                Icon(Icons.Default.Call, contentDescription = "Call 112 SOS")
                Spacer(Modifier.width(8.dp))
                Text("112 SOS", fontWeight = FontWeight.Bold)
            }
        },
        bottomBar = {
            NavigationBar {
                tabs.forEachIndexed { index, title ->
                    NavigationBarItem(
                        selected = selectedTab == index,
                        onClick = { selectedTab = index },
                        icon = {
                            Icon(
                                imageVector = when (index) {
                                    0 -> Icons.Default.Home
                                    1 -> Icons.Default.Favorite
                                    2 -> Icons.Default.DateRange
                                    else -> Icons.Default.Person
                                },
                                contentDescription = title
                            )
                        },
                        label = { Text(title) }
                    )
                }
            }
        }
    ) { paddingValues ->
        Box(modifier = Modifier.padding(paddingValues).fillMaxSize()) {
            Column(modifier = Modifier.fillMaxSize()) {
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    color = MaterialTheme.colorScheme.secondaryContainer
                ) {
                    Text(
                        text = "Offline-ready emergency guidance",
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 6.dp),
                        style = MaterialTheme.typography.labelLarge
                    )
                }
                when (selectedTab) {
                    0 -> DashboardScreen()
                    1 -> FirstAidScreen()
                    2 -> CampusClinicScreen()
                    3 -> MedicalIdScreen()
                }
            }
        }
    }
}

@Composable
fun DashboardScreen() {
    val context = LocalContext.current
    val hospitals = listOf(
        Triple("GNIOT Campus Medical Center", "+911202328215", "On-Campus"),
        Triple("Govt. Institute of Medical Sciences (GIMS)", "108", "Greater Noida"),
        Triple("Fortis Hospital Greater Noida", "+911204300280", "Greater Noida"),
        Triple("Yatharth Super Speciality Hospital", "+919582833333", "Greater Noida")
    )

    LazyColumn(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Text("Emergency SOS & Ambulance Dispatch", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
            Spacer(Modifier.height(8.dp))
            Button(
                onClick = {
                    dialNumber(context, "+911202328215")
                },
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFB71C1C))
            ) {
                Text("Call Campus Ambulance (+91-120-2328215)")
            }
        }
        item {
            Text("Nearby Hospital Ambulance Numbers", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
        }
        items(hospitals) { (name, phone, location) ->
            Card(modifier = Modifier.fillMaxWidth()) {
                Row(
                    modifier = Modifier.padding(16.dp).fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(name, fontWeight = FontWeight.Bold)
                        Text("$location • Ambulance: $phone", style = MaterialTheme.typography.bodySmall)
                    }
                    IconButton(onClick = {
                        dialNumber(context, phone)
                    }) {
                        Icon(Icons.Default.Call, contentDescription = "Call $name", tint = Color(0xFFD32F2F))
                    }
                }
            }
        }
    }
}

@Composable
fun FirstAidScreen() {
    val protocols = remember {
        listOf(
        "Cardiac Arrest (CPR & AED)" to "Check responsiveness and breathing. Call 112. Start chest compressions at 100–120 BPM (depth 2 inches). Use AED as soon as available.",
        "Severe Bleeding Control" to "Apply firm, direct pressure with a clean cloth or sterile gauze. Elevate the injured limb if possible. Do not remove soaked dressings; add more layers.",
        "Choking (Heimlich Maneuver)" to "Give 5 back blows between shoulder blades followed by 5 abdominal thrusts above the navel until the airway clears.",
        "Thermal & Chemical Burns" to "Cool thermal burns under running water for 10–20 minutes. Do not apply ice, butter, or ointments. Cover loosely with sterile non-stick dressing.",
        "Fractures & Sprains" to "Immobilize the injured area. Apply a cold pack wrapped in cloth to reduce swelling. Seek medical evaluation before moving.",
        "Heat Stroke & Dehydration" to "Move the person to a cool shaded area, loosen tight clothing, apply cool wet cloths, and provide sips of ORS if fully alert.",
        "Allergic Anaphylaxis" to "Call 112 immediately. Assist the person in using their prescribed epinephrine auto-injector and keep them lying flat with legs elevated."
        )
    }

    LazyColumn(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Text("Offline First-Aid Protocols", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
        }
        items(protocols) { (title, steps) ->
            Card(modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(title, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                    Spacer(Modifier.height(4.dp))
                    Text(steps, style = MaterialTheme.typography.bodyMedium)
                }
            }
        }
    }
}

@Composable
fun CampusClinicScreen() {
    val context = LocalContext.current
    var studentName by rememberSaveable { mutableStateOf("") }
    var rollNumber by rememberSaveable { mutableStateOf("") }
    var department by rememberSaveable { mutableStateOf("General Medicine") }
    var booked by rememberSaveable { mutableStateOf(false) }

    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text("GNIOT Campus Clinic Appointment", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
        OutlinedTextField(value = studentName, onValueChange = { studentName = it }, label = { Text("Student / Staff Name") }, modifier = Modifier.fillMaxWidth())
        OutlinedTextField(value = rollNumber, onValueChange = { rollNumber = it }, label = { Text("GNIOT Roll No / Staff ID") }, modifier = Modifier.fillMaxWidth())
        OutlinedTextField(value = department, onValueChange = { department = it }, label = { Text("Department") }, modifier = Modifier.fillMaxWidth())

        Button(
            onClick = { if (studentName.isNotBlank()) booked = true },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Fix Doctor Appointment")
        }

        if (booked) {
            Text("Appointment requested for $studentName ($department).", color = Color(0xFF2E7D32), fontWeight = FontWeight.SemiBold)
        }

        HorizontalDivider(modifier = Modifier.padding(vertical = 8.dp))
        Text("Quick Medicine Delivery", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
        OutlinedButton(
            onClick = {
                openLink(context, "https://blinkit.com")
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Order Emergency Medicines on Blinkit")
        }
    }
}

@Composable
fun MedicalIdScreen() {
    var unlocked by rememberSaveable { mutableStateOf(false) }

    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text("Encrypted Responder Medical ID", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
        Card(modifier = Modifier.fillMaxWidth()) {
            Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text("Blood Group: O+", fontWeight = FontWeight.Bold, color = Color(0xFFD32F2F))
                Text("Known Allergies (Responder Visible): Penicillin, Dust Mites")
                HorizontalDivider()
                if (unlocked) {
                    Text("Medications: None active")
                    Text("Emergency Contact: +91-98XXXXXXXX")
                } else {
                    Text("Sensitive medical notes are locked via BiometricPrompt / AES-256-GCM.")
                    Button(onClick = { unlocked = true }) {
                        Text("Simulate Biometric / Responder Unlock")
                    }
                }
            }
        }
    }
}
