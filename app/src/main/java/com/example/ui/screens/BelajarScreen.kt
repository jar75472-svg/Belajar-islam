package com.example.ui.screens

import androidx.compose.animation.*
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.IslamicData
import com.example.viewmodel.MainViewModel

@Composable
fun BelajarScreen(viewModel: MainViewModel) {
    var learningTab by remember { mutableStateOf(0) } // 0 = Hijaiyah, 1 = Ilmu Tajwid, 2 = Shalat & Adzan
    val userXP by viewModel.userXP.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .statusBarsPadding()
    ) {
        // Screen Title Board
        Text(
            text = "Edukasi Belajar Islam",
            style = MaterialTheme.typography.titleLarge.copy(
                color = MaterialTheme.colorScheme.primary,
                fontWeight = FontWeight.Bold,
                letterSpacing = 0.5.sp
            ),
            modifier = Modifier.padding(start = 20.dp, top = 20.dp, bottom = 4.dp)
        )
        Text(
            text = "Modul pembelajaran bertahap bagi anak-anak, pemula, dan mualaf",
            fontSize = 11.sp,
            color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.6f),
            modifier = Modifier.padding(start = 20.dp, bottom = 12.dp)
        )

        // Custom chip tabrow
        TabRow(
            selectedTabIndex = learningTab,
            containerColor = Color.Transparent,
            contentColor = MaterialTheme.colorScheme.primary,
            indicator = { tabPositions ->
                TabRowDefaults.SecondaryIndicator(
                    modifier = Modifier.tabIndicatorOffset(tabPositions[learningTab]),
                    color = MaterialTheme.colorScheme.primary
                )
            },
            modifier = Modifier.padding(horizontal = 20.dp)
        ) {
            Tab(
                selected = learningTab == 0,
                onClick = { learningTab = 0 },
                text = { Text("Hijaiyah", fontWeight = FontWeight.Bold) }
            )
            Tab(
                selected = learningTab == 1,
                onClick = { learningTab = 1 },
                text = { Text("Ilmu Tajwid", fontWeight = FontWeight.Bold) }
            )
            Tab(
                selected = learningTab == 2,
                onClick = { learningTab = 2 },
                text = { Text("Tuntunan", fontWeight = FontWeight.Bold) }
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        when (learningTab) {
            0 -> {
                // Soundboards Hijaiyah board
                var activeLetterDetail by remember { mutableStateOf<String?>(null) }

                Column(
                    modifier = Modifier
                        .weight(1f)
                        .padding(horizontal = 20.dp)
                ) {
                    Text(
                        text = "Ketuk Huruf untuk Melatih Pelafalan:",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.padding(bottom = 10.dp)
                    )

                    AnimatedVisibility(visible = activeLetterDetail != null) {
                        Card(
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondary.copy(alpha = 0.1f)),
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(bottom = 12.dp),
                            shape = RoundedCornerShape(12.dp)
                        ) {
                            Row(
                                modifier = Modifier.padding(14.dp),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = activeLetterDetail ?: "",
                                    fontSize = 13.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.primary
                                )
                                IconButton(onClick = { activeLetterDetail = null }, modifier = Modifier.size(24.dp)) {
                                    Icon(Icons.Default.Close, "Clear", tint = MaterialTheme.colorScheme.primary)
                                }
                            }
                        }
                    }

                    // Grid layout letters
                    LazyVerticalGrid(
                        columns = GridCells.Fixed(3),
                        verticalArrangement = Arrangement.spacedBy(10.dp),
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                        contentPadding = PaddingValues(bottom = 100.dp)
                    ) {
                        items(IslamicData.hijaiyahLetters) { letter ->
                            Box(
                                modifier = Modifier
                                    .aspectRatio(1f)
                                    .clip(RoundedCornerShape(16.dp))
                                    .background(MaterialTheme.colorScheme.surface)
                                    .testTag("hijaiyah_item_${letter.index}")
                                    .clickable {
                                        activeLetterDetail = "Huruf: ${letter.letter} • Dilafalkan: [ ${letter.phonetic} ] • Contoh kata: ${letter.sampleWord}"
                                        viewModel.addXP(2) // micro-rewards
                                    },
                                contentAlignment = Alignment.Center
                            ) {
                                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                    Text(
                                        text = letter.letter,
                                        fontSize = 28.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = MaterialTheme.colorScheme.primary
                                    )
                                    Spacer(modifier = Modifier.height(4.dp))
                                    Text(
                                        text = letter.phonetic,
                                        fontSize = 11.sp,
                                        color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f),
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                            }
                        }
                    }
                }
            }
            1 -> {
                // Secret classification guide tajwid rules
                LazyColumn(
                    modifier = Modifier
                        .weight(1f)
                        .padding(horizontal = 20.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                    contentPadding = PaddingValues(bottom = 100.dp)
                ) {
                    items(IslamicData.tajwidRules) { rule ->
                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("tajwid_rule_${rule.name.replace(" ", "_").lowercase()}"),
                            shape = RoundedCornerShape(16.dp),
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
                        ) {
                            Column(modifier = Modifier.padding(16.dp)) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text(
                                        text = rule.name,
                                        fontSize = 15.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = MaterialTheme.colorScheme.primary
                                    )

                                    Surface(
                                        color = MaterialTheme.colorScheme.primaryContainer,
                                        shape = RoundedCornerShape(8.dp)
                                    ) {
                                        Text(
                                            text = rule.category,
                                            fontSize = 9.sp,
                                            fontWeight = FontWeight.Bold,
                                            color = MaterialTheme.colorScheme.onPrimaryContainer,
                                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
                                        )
                                    }
                                }

                                Spacer(modifier = Modifier.height(8.dp))

                                Text(
                                    text = rule.description,
                                    fontSize = 12.sp,
                                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.8f),
                                    lineHeight = 16.sp
                                )

                                Spacer(modifier = Modifier.height(12.dp))

                                // Interactive example board
                                Surface(
                                    color = MaterialTheme.colorScheme.secondary.copy(alpha = 0.05f),
                                    shape = RoundedCornerShape(10.dp),
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Row(
                                        modifier = Modifier.padding(12.dp),
                                        horizontalArrangement = Arrangement.SpaceBetween,
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Column {
                                            Text(
                                                text = "Lafal Contoh:",
                                                fontSize = 10.sp,
                                                color = MaterialTheme.colorScheme.secondary,
                                                fontWeight = FontWeight.Bold
                                            )
                                            Text(
                                                text = rule.exampleTrans,
                                                fontSize = 11.sp,
                                                fontWeight = FontWeight.Bold
                                            )
                                        }

                                        Text(
                                            text = rule.exampleArabic,
                                            fontSize = 20.sp,
                                            fontWeight = FontWeight.Bold,
                                            color = MaterialTheme.colorScheme.primary
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }
            2 -> {
                // Tuntunan adzan/shalat/ Bilal modules list
                val guideLevels = listOf(
                    GuideLevel("Tuntunan Shalat Lengkap", "1", "Wajib • Niat shalat, bacaan ruku, iktidal, sampai tasyahud.", "7 Bacaan utama", Icons.Default.MenuBook, 150),
                    GuideLevel("Belajar Lafal Adzan & Iqomah", "2", "Sunnah • Pelafalan adzan dengan suara penenang hati muadzin pencerah.", "Adzan subuh & iqomah", Icons.Default.Campaign, 220),
                    GuideLevel("Tuntunan Bilal Ramadhan", "3", "Spesial • Tuntunan bagi Bilal Tarawih dan shalat Witir.", "Bilal 20 rakaat", Icons.Default.WavingHand, 300),
                    GuideLevel("Belajar Takbiran Hari Raya", "4", "Spesial • Melantunkan bacaan takbir hari raya Idul Fitri/Adha.", "Gema takbir panjang", Icons.Default.MusicNote, 400)
                )

                LazyColumn(
                    modifier = Modifier
                        .weight(1f)
                        .padding(horizontal = 20.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                    contentPadding = PaddingValues(bottom = 100.dp)
                ) {
                    items(guideLevels) { item ->
                        val unlocked = userXP >= item.requiredXP
                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("tutorial_module_${item.level}"),
                            shape = RoundedCornerShape(16.dp),
                            colors = CardDefaults.cardColors(
                                containerColor = if (unlocked) MaterialTheme.colorScheme.surface else MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.4f)
                            )
                        ) {
                            Column(modifier = Modifier.padding(16.dp)) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Box(
                                        modifier = Modifier
                                            .size(40.dp)
                                            .clip(CircleShape)
                                            .background(
                                                if (unlocked) MaterialTheme.colorScheme.primaryContainer else MaterialTheme.colorScheme.onSurface.copy(alpha = 0.08f)
                                            ),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        Icon(
                                            imageVector = item.icon,
                                            contentDescription = item.title,
                                            tint = if (unlocked) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurface.copy(alpha = 0.4f),
                                            modifier = Modifier.size(20.dp)
                                        )
                                    }

                                    Spacer(modifier = Modifier.width(16.dp))

                                    Column(modifier = Modifier.weight(1f)) {
                                        Text(
                                            text = item.title,
                                            fontWeight = FontWeight.Bold,
                                            fontSize = 15.sp,
                                            color = if (unlocked) MaterialTheme.colorScheme.onBackground else MaterialTheme.colorScheme.onBackground.copy(alpha = 0.5f)
                                        )
                                        Text(
                                            text = item.subtitle,
                                            fontSize = 11.sp,
                                            color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.6f)
                                        )
                                    }

                                    if (!unlocked) {
                                        Icon(Icons.Default.Lock, "Locked", tint = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.3f))
                                    } else {
                                        Icon(Icons.Default.CheckCircle, "Active", tint = MaterialTheme.colorScheme.secondary)
                                    }
                                }

                                if (!unlocked) {
                                    Spacer(modifier = Modifier.height(10.dp))
                                    Text(
                                        text = "Butuh ${item.requiredXP} XP untuk membuka (Selesaikan kuis untuk klaim XP)",
                                        fontSize = 10.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = MaterialTheme.colorScheme.secondary
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

data class GuideLevel(
    val title: String,
    val level: String,
    val subtitle: String,
    val details: String,
    val icon: androidx.compose.ui.graphics.vector.ImageVector,
    val requiredXP: Int
)
