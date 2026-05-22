package com.example.ui.screens

import androidx.compose.animation.*
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.material3.TabRowDefaults.tabIndicatorOffset
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.viewmodel.MainViewModel

@Composable
fun AmalScreen(viewModel: MainViewModel) {
    var activeSubTab by remember { mutableStateOf(0) } // 0 = Sedekah Jariyah, 1 = Kirim Doa

    // State for Doa generator
    var relativeName by remember { mutableStateOf("") }
    var relationshipType by remember { mutableStateOf("Orang Tua") }
    var userPrayerMessage by remember { mutableStateOf("") }
    var generatedPostcard by remember { mutableStateOf<PrayerPostcard?>(null) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .statusBarsPadding()
    ) {
        // Screen Header Board
        Text(
            text = "Amal Jariyah Hub",
            style = MaterialTheme.typography.titleLarge.copy(
                color = MaterialTheme.colorScheme.primary,
                fontWeight = FontWeight.Bold,
                letterSpacing = 0.5.sp
            ),
            modifier = Modifier.padding(start = 20.dp, top = 20.dp, bottom = 4.dp)
        )
        Text(
            text = "Menyimpan investasi kebaikan abadi sepanjang masa",
            fontSize = 11.sp,
            color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.6f),
            modifier = Modifier.padding(start = 20.dp, bottom = 12.dp)
        )

        // Tab indicators row
        TabRow(
            selectedTabIndex = activeSubTab,
            containerColor = Color.Transparent,
            contentColor = MaterialTheme.colorScheme.primary,
            indicator = { tabPositions ->
                TabRowDefaults.SecondaryIndicator(
                    modifier = Modifier.tabIndicatorOffset(tabPositions[activeSubTab]),
                    color = MaterialTheme.colorScheme.primary
                )
            },
            modifier = Modifier.padding(horizontal = 20.dp)
        ) {
            Tab(
                selected = activeSubTab == 0,
                onClick = { activeSubTab = 0 },
                text = { Text("Sedekah Jariyah", fontWeight = FontWeight.Bold) }
            )
            Tab(
                selected = activeSubTab == 1,
                onClick = { activeSubTab = 1 },
                text = { Text("Kirim Do'a", fontWeight = FontWeight.Bold) }
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        if (activeSubTab == 0) {
            // Sedekah programs listing
            val sedekahPrograms = listOf(
                SedekahProgram("Wakaf Mushaf Al-Qur'an", "Membagikan mushaf suci bagi santri pelosok dan mualaf.", "Rp 50.000 / Mushaf", Icons.Default.MenuBook, 550),
                SedekahProgram("Donasi Renovasi Masjid", "Pembangunan sarana air bersih wudhu bagi pemakmur masjid.", "Dana sukarela", Icons.Default.Home, 1220),
                SedekahProgram("Paket Sayur & Makanan Dhuafa", "Nutrisi berkah bagi janda tua dan kaum dhuafa miskin.", "Rp 25.000 / Paket", Icons.Default.VolunteerActivism, 810)
            )

            var selectedDonationProgram by remember { mutableStateOf<SedekahProgram?>(null) }
            var donationAmountInput by remember { mutableStateOf("25000") }
            var completedDonationName by remember { mutableStateOf<String?>(null) }

            LazyColumn(
                modifier = Modifier
                    .weight(1f)
                    .padding(horizontal = 20.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
                contentPadding = PaddingValues(bottom = 100.dp)
            ) {
                items(sedekahPrograms) { program ->
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("sedekah_program_${program.title.replace(" ", "_").lowercase()}"),
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Box(
                                    modifier = Modifier
                                        .size(38.dp)
                                        .clip(RoundedCornerShape(8.dp))
                                        .background(MaterialTheme.colorScheme.primaryContainer),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Icon(program.icon, "Icon", tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(20.dp))
                                }

                                Spacer(modifier = Modifier.width(14.dp))

                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        text = program.title,
                                        fontWeight = FontWeight.Bold,
                                        fontSize = 14.sp
                                    )
                                    Text(
                                        text = "Telah terkumpul: Rp ${program.collectedCount * 12500}",
                                        fontSize = 11.sp,
                                        color = MaterialTheme.colorScheme.secondary
                                    )
                                }
                            }

                            Spacer(modifier = Modifier.height(10.dp))
                            Text(
                                text = program.desc,
                                fontSize = 11.sp,
                                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f),
                                lineHeight = 15.sp
                            )

                            Spacer(modifier = Modifier.height(12.dp))

                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = program.price,
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.primary
                                )

                                Button(
                                    onClick = { selectedDonationProgram = program },
                                    shape = RoundedCornerShape(8.dp),
                                    contentPadding = PaddingValues(horizontal = 14.dp, vertical = 2.dp),
                                    modifier = Modifier.height(30.dp)
                                ) {
                                    Text("Donasi", fontSize = 11.sp)
                                }
                            }
                        }
                    }
                }
            }

            // Share Donation Dialog simulating success beautifully
            if (selectedDonationProgram != null) {
                AlertDialog(
                    onDismissRequest = { selectedDonationProgram = null },
                    title = { Text("Konfirmasi Niat Donasi") },
                    text = {
                        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                            Text("Saluran: ${selectedDonationProgram!!.title}")
                            OutlinedTextField(
                                value = donationAmountInput,
                                onValueChange = { donationAmountInput = it },
                                label = { Text("Jumlah Donasi (Rupiah)") },
                                modifier = Modifier.fillMaxWidth()
                            )
                        }
                    },
                    confirmButton = {
                        Button(
                            onClick = {
                                val amtStr = donationAmountInput.toIntOrNull() ?: 25000
                                completedDonationName = selectedDonationProgram!!.title
                                selectedDonationProgram = null
                                viewModel.addXP(50) // massive reward for philanthropy!
                            }
                        ) {
                            Text("Proses")
                        }
                    },
                    dismissButton = {
                        TextButton(onClick = { selectedDonationProgram = null }) {
                            Text("Batal")
                        }
                    }
                )
            }

            if (completedDonationName != null) {
                AlertDialog(
                    onDismissRequest = { completedDonationName = null },
                    title = { Text("Alhamdulillah ✨") },
                    text = {
                        Text(
                            text = "Niat kebaikan donasi Anda untuk \"$completedDonationName\" telah kami catat dalam rekam pahala kebajikan digital Anda. Semoga mendatangkan berkah jariyah berkelanjutan bagi Anda sekeluarga.",
                            textAlign = TextAlign.Center
                        )
                    },
                    confirmButton = {
                        Button(onClick = { completedDonationName = null }) {
                            Text("Selesai")
                        }
                    }
                )
            }

        } else {
            // "Kirim Do'a" Postcard Module section
            LazyColumn(
                modifier = Modifier
                    .weight(1f)
                    .padding(horizontal = 20.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp),
                contentPadding = PaddingValues(bottom = 100.dp)
            ) {
                item {
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.3f))
                    ) {
                        Column(modifier = Modifier.padding(14.dp)) {
                            Text(
                                text = "Kirim Doa Digital",
                                fontWeight = FontWeight.Bold,
                                fontSize = 14.sp,
                                color = MaterialTheme.colorScheme.primary
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = "Rancang dan kirim kartu doa berlatar belakang alam/islami menenangkan kepada kerabat keluarga tercinta.",
                                fontSize = 11.sp,
                                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f),
                                lineHeight = 15.sp
                            )
                        }
                    }
                }

                item {
                    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        OutlinedTextField(
                            value = relativeName,
                            onValueChange = { relativeName = it },
                            label = { Text("Nama yang Didoakan (misal: Ibu Maryam)") },
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("doa_input_name")
                        )

                        // Relation types selection
                        Text("Hubungan Kekerabatan:", fontSize = 11.sp, fontWeight = FontWeight.Bold)
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            listOf("Orang Tua", "Pasangan", "Saudara").forEach { relation ->
                                val active = relationshipType == relation
                                Box(
                                    modifier = Modifier
                                        .weight(1f)
                                        .clip(RoundedCornerShape(8.dp))
                                        .background(if (active) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.surface)
                                        .clickable { relationshipType = relation }
                                        .padding(vertical = 8.dp),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text(
                                        text = relation,
                                        fontSize = 11.sp,
                                        color = if (active) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurface,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                            }
                        }

                        Spacer(modifier = Modifier.height(4.dp))

                        OutlinedTextField(
                            value = userPrayerMessage,
                            onValueChange = { userPrayerMessage = it },
                            label = { Text("Pesan Doa Khusus yang kau panjatkan...") },
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("doa_input_message"),
                            minLines = 3
                        )

                        Button(
                            onClick = {
                                if (relativeName.isNotBlank() && userPrayerMessage.isNotBlank()) {
                                    generatedPostcard = PrayerPostcard(
                                        name = relativeName,
                                        relation = relationshipType,
                                        doaText = userPrayerMessage
                                    )
                                    viewModel.addXP(20)
                                }
                            },
                            enabled = relativeName.isNotBlank() && userPrayerMessage.isNotBlank(),
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(12.dp)
                        ) {
                            Icon(Icons.Default.CardGiftcard, "Generate Card")
                            Spacer(modifier = Modifier.width(6.dp))
                            Text("Rancang Postcard Doa")
                        }
                    }
                }

                if (generatedPostcard != null) {
                    item {
                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("generated_postcard"),
                            shape = RoundedCornerShape(20.dp),
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primary)
                        ) {
                            Column(
                                modifier = Modifier.padding(20.dp),
                                horizontalAlignment = Alignment.CenterHorizontally
                            ) {
                                Icon(Icons.Default.VolunteerActivism, "Love", tint = Color(0xFFF2CC8F), modifier = Modifier.size(28.dp))
                                Spacer(modifier = Modifier.height(10.dp))
                                Text(
                                    text = "POSTCARD DOA SEJATI",
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.Bold,
                                    letterSpacing = 1.sp,
                                    color = Color.White.copy(alpha = 0.7f)
                                )
                                Spacer(modifier = Modifier.height(12.dp))
                                Text(
                                    text = "Ditujukan bagi: ${generatedPostcard!!.name} (${generatedPostcard!!.relation})",
                                    fontSize = 14.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = Color.White
                                )
                                Spacer(modifier = Modifier.height(10.dp))
                                Text(
                                    text = "\"${generatedPostcard!!.doaText}\"",
                                    fontSize = 12.sp,
                                    fontStyle = FontStyle.Italic,
                                    color = Color.White.copy(alpha = 0.9f),
                                    textAlign = TextAlign.Center,
                                    modifier = Modifier.padding(horizontal = 10.dp),
                                    lineHeight = 17.sp
                                )
                                Spacer(modifier = Modifier.height(14.dp))
                                Divider(color = Color.White.copy(alpha = 0.2f))
                                Spacer(modifier = Modifier.height(10.dp))
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text(
                                        text = "Kategori: Jariyah Doa • Belajar Islam",
                                        fontSize = 9.sp,
                                        color = Color.White.copy(alpha = 0.6f)
                                    )
                                    IconButton(
                                        onClick = {
                                            // auto dismiss or simulate social share
                                            relativeName = ""
                                            userPrayerMessage = ""
                                            generatedPostcard = null
                                        }
                                    ) {
                                        Icon(Icons.Default.Share, "Share", tint = Color.White)
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

data class SedekahProgram(
    val title: String,
    val desc: String,
    val price: String,
    val icon: androidx.compose.ui.graphics.vector.ImageVector,
    val collectedCount: Int
)

data class PrayerPostcard(
    val name: String,
    val relation: String,
    val doaText: String
)
