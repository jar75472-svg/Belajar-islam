package com.example.ui.screens

import androidx.compose.animation.*
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.viewmodel.MainViewModel
import com.example.data.TadabburNote

@Composable
fun SleepScreen(viewModel: MainViewModel) {
    val rainAmbianceOn by viewModel.rainAmbianceIsOn.collectAsState()
    val remainingSeconds by viewModel.sleepTimerRemainingSeconds.collectAsState()
    val minutesSet by viewModel.selectedSleepMinutes.collectAsState()

    val journalNotes by viewModel.tadabburNotes.collectAsState()

    var syukurJournalTitle by remember { mutableStateOf("") }
    var syukurJournalText by remember { mutableStateOf("") }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .statusBarsPadding()
            .padding(horizontal = 20.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
        contentPadding = PaddingValues(top = 20.dp, bottom = 100.dp)
    ) {
        // Core Title Board
        item {
            Text(
                text = "Medital & Jurnal Syukur",
                style = MaterialTheme.typography.titleLarge.copy(
                    color = MaterialTheme.colorScheme.primary,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 0.5.sp
                )
            )
            Text(
                text = "Suasana tidur Islami menenangkan dan wadah catatan syukur harian",
                fontSize = 11.sp,
                color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.6f)
            )
        }

        // Night Ambient Sound Players
        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
            ) {
                Column(modifier = Modifier.padding(18.dp)) {
                    Text(
                        text = "Suara Latar Penenang Sesi",
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.primary
                    )
                    Text(
                        text = "Gabungkan lantunan murottal Qur'an dengan gemercik hujan sejuk.",
                        fontSize = 11.sp,
                        color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Box(
                                modifier = Modifier
                                    .size(38.dp)
                                    .clip(CircleShape)
                                    .background(
                                        if (rainAmbianceOn) MaterialTheme.colorScheme.primaryContainer else MaterialTheme.colorScheme.onSurface.copy(alpha = 0.05f)
                                    ),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    imageVector = Icons.Default.WaterDrop,
                                    contentDescription = "Rain Drop",
                                    tint = if (rainAmbianceOn) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurface.copy(alpha = 0.4f)
                                )
                            }
                            Spacer(modifier = Modifier.width(12.dp))
                            Column {
                                Text(
                                    text = "Rintik Hujan Syahdu",
                                    fontSize = 13.sp,
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    text = if (rainAmbianceOn) "Aktif memutar" else "Nonaktif",
                                    fontSize = 11.sp,
                                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f)
                                )
                            }
                        }

                        Switch(
                            checked = rainAmbianceOn,
                            onCheckedChange = { viewModel.toggleRainAmbiance() },
                            modifier = Modifier.testTag("switch_rain_ambiance")
                        )
                    }
                }
            }
        }

        // Timer board
        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
            ) {
                Column(modifier = Modifier.padding(18.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "Timer Layar Tidur (Sleep Timer)",
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.primary
                        )
                        Icon(Icons.Default.HourglassEmpty, "Timer", tint = MaterialTheme.colorScheme.secondary)
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    if (remainingSeconds > 0) {
                        val m = remainingSeconds / 60
                        val s = remainingSeconds % 60
                        Surface(
                            color = MaterialTheme.colorScheme.primaryContainer,
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Row(
                                modifier = Modifier.padding(12.dp),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = String.format("Media akan mandek dalam %02d:%02d", m, s),
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.onPrimaryContainer
                                )
                                TextButton(onClick = { viewModel.stopSleepTimer() }) {
                                    Text("Batal", color = MaterialTheme.colorScheme.primary)
                                }
                            }
                        }
                    } else {
                        // Slider setting minutes selector
                        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            Text(
                                text = "Matikan audio otomatis dalam: $minutesSet menit",
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.secondary
                            )
                            
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                listOf(5, 15, 30, 45).forEach { mins ->
                                    val checked = minutesSet == mins
                                    Box(
                                        modifier = Modifier
                                            .weight(1f)
                                            .clip(RoundedCornerShape(8.dp))
                                            .background(
                                                if (checked) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.4f)
                                            )
                                            .clickable { viewModel.selectedSleepMinutes.value = mins }
                                            .padding(vertical = 10.dp),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        Text(
                                            text = "$mins Min",
                                            fontSize = 12.sp,
                                            fontWeight = FontWeight.Bold,
                                            color = if (checked) Color.White else MaterialTheme.colorScheme.onSurface
                                        )
                                    }
                                }
                            }

                            Spacer(modifier = Modifier.height(4.dp))

                            Button(
                                onClick = { viewModel.startSleepTimer() },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .testTag("sleep_timer_start"),
                                shape = RoundedCornerShape(10.dp)
                            ) {
                                Text("Mulai Hitung Mundur")
                            }
                        }
                    }
                }
            }
        }

        // Gratitude Journal (Gratitude/Syukur)
        item {
            Text(
                text = "Buku Refleksi & Syukur Harian",
                fontSize = 15.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary,
                modifier = Modifier.padding(top = 8.dp)
            )
        }

        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Text(
                        text = "Tuliskan 3 hal yang paling Anda syukuri hari ini:",
                        fontSize = 11.sp,
                        color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f)
                    )

                    OutlinedTextField(
                        value = syukurJournalTitle,
                        onValueChange = { syukurJournalTitle = it },
                        label = { Text("Judul Pengingat (misal: Sembuh dari sakit)") },
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("syukur_title_input")
                    )

                    OutlinedTextField(
                        value = syukurJournalText,
                        onValueChange = { syukurJournalText = it },
                        label = { Text("Hari ini alhamdulillah...") },
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("syukur_content_input"),
                        minLines = 3
                    )

                    Button(
                        onClick = {
                            if (syukurJournalTitle.isNotBlank() && syukurJournalText.isNotBlank()) {
                                viewModel.addTadabburNote(
                                    surahName = "Jurnal Syukur Harian",
                                    ayatNum = 0,
                                    title = syukurJournalTitle,
                                    content = syukurJournalText
                                )
                                syukurJournalTitle = ""
                                syukurJournalText = ""
                                viewModel.addXP(30)
                            }
                        },
                        enabled = syukurJournalTitle.isNotBlank() && syukurJournalText.isNotBlank(),
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(10.dp)
                    ) {
                        Icon(Icons.Default.BorderColor, "Save Journal")
                        Spacer(modifier = Modifier.width(6.dp))
                        Text("Simpan Lembar Syukur")
                    }
                }
            }
        }

        // Syukur notes listings
        val sortedNotes = journalNotes.filter { it.surahName == "Jurnal Syukur Harian" }
        if (sortedNotes.isNotEmpty()) {
            item {
                Text(
                    text = "Arsip Lembar Syukurmu:",
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary
                )
            }

            items(sortedNotes) { note ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("journal_note_${note.id}"),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.3f)),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Column(modifier = Modifier.padding(14.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = note.title,
                                fontWeight = FontWeight.Bold,
                                fontSize = 13.sp,
                                color = MaterialTheme.colorScheme.primary
                            )
                            IconButton(
                                onClick = { viewModel.deleteTadabburNote(note) },
                                modifier = Modifier.size(24.dp)
                            ) {
                                Icon(Icons.Default.Delete, "Delete", tint = MaterialTheme.colorScheme.error, modifier = Modifier.size(16.dp))
                            }
                        }
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = note.content,
                            fontSize = 11.sp,
                            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.8f),
                            lineHeight = 15.sp
                        )
                    }
                }
            }
        }
    }
}
