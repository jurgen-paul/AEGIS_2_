package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Download
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Memory
import androidx.compose.material.icons.filled.Security
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Divider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.AegisSessionMemory
import com.example.ui.theme.SleekBorder
import com.example.ui.theme.SleekPrimary
import com.example.ui.theme.SleekSecurityGreen
import com.example.ui.theme.SleekCardBg
import com.example.ui.theme.SleekTextPrimary
import com.example.ui.theme.SleekTextSecondary
import com.example.ui.theme.SleekThreatRed

@Composable
fun SessionMemoryScreen(
    sessionMemory: AegisSessionMemory,
    onClearLogs: () -> Unit,
    onExportLogs: (() -> Unit)? = null,
    exportStatusText: String? = null,
    modifier: Modifier = Modifier
) {
    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Encrypted Chat History Export Card
        item {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .border(1.dp, SleekSecurityGreen.copy(alpha = 0.6f), RoundedCornerShape(16.dp)),
                colors = CardDefaults.cardColors(containerColor = SleekCardBg)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                imageVector = Icons.Default.Lock,
                                contentDescription = null,
                                tint = SleekSecurityGreen
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = "ENCRYPTED CHAT EXPORT",
                                fontSize = 14.sp,
                                fontWeight = FontWeight.Bold,
                                color = SleekTextPrimary
                            )
                        }

                        Surface(
                            shape = RoundedCornerShape(10.dp),
                            color = SleekSecurityGreen.copy(alpha = 0.15f)
                        ) {
                            Text(
                                text = "AES-256 ENCRYPTED",
                                fontSize = 10.sp,
                                fontWeight = FontWeight.Bold,
                                color = SleekSecurityGreen,
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(8.dp))

                    Text(
                        text = "Exports full chat history to a local encrypted file (.enc) after scrubbing sensitive PII (Emails, Credit Cards, Phones, API Keys, Passwords, SSNs).",
                        fontSize = 12.sp,
                        color = SleekTextSecondary,
                        lineHeight = 16.sp
                    )

                    if (exportStatusText != null) {
                        Spacer(modifier = Modifier.height(10.dp))
                        Surface(
                            modifier = Modifier.fillMaxWidth(),
                            color = SleekSecurityGreen.copy(alpha = 0.12f),
                            shape = RoundedCornerShape(8.dp),
                            border = androidx.compose.foundation.BorderStroke(1.dp, SleekSecurityGreen.copy(alpha = 0.3f))
                        ) {
                            Text(
                                text = exportStatusText,
                                fontSize = 11.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = SleekSecurityGreen,
                                modifier = Modifier.padding(10.dp)
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    Button(
                        onClick = { onExportLogs?.invoke() },
                        colors = ButtonDefaults.buttonColors(containerColor = SleekSecurityGreen),
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("aegis_export_secure_chat_button")
                    ) {
                        Icon(imageVector = Icons.Default.Download, contentDescription = null, tint = Color.Black)
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("Export Scrubbed & Encrypted Chat File", color = Color.Black, fontWeight = FontWeight.Bold)
                    }
                }
            }
        }
        // Active Session State Inspector Card
        item {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .border(1.dp, SleekPrimary.copy(alpha = 0.5f), RoundedCornerShape(16.dp)),
                colors = CardDefaults.cardColors(containerColor = SleekCardBg)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                imageVector = Icons.Default.Memory,
                                contentDescription = null,
                                tint = SleekPrimary
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = "SESSION MEMORY STATE",
                                fontSize = 14.sp,
                                fontWeight = FontWeight.Bold,
                                color = SleekTextPrimary
                            )
                        }

                        Surface(
                            shape = RoundedCornerShape(10.dp),
                            color = SleekPrimary.copy(alpha = 0.15f)
                        ) {
                            Text(
                                text = "LIVE STATE",
                                fontSize = 10.sp,
                                fontWeight = FontWeight.Bold,
                                color = SleekPrimary,
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    MemoryParamRow("session_id", sessionMemory.sessionId)
                    MemoryParamRow("active_domain", sessionMemory.activeDomain)
                    MemoryParamRow("user_intent", sessionMemory.userIntent)
                    MemoryParamRow("confidence_score", "${sessionMemory.confidenceScore}")
                    MemoryParamRow("escalation_triggered", "${sessionMemory.escalationTriggered}")
                    MemoryParamRow("health_emergency_flag", "${sessionMemory.healthEmergencyFlag}")
                    MemoryParamRow("security_threat_flag", "${sessionMemory.securityThreatFlag}")
                    MemoryParamRow("task_status", sessionMemory.taskStatus)
                    MemoryParamRow("organizer_last_action", sessionMemory.organizerLastAction)
                    MemoryParamRow("sales_stage", sessionMemory.salesStage)
                    MemoryParamRow("art_request_pending", "${sessionMemory.artRequestPending}")
                    MemoryParamRow("math_result", if (sessionMemory.mathResult.isBlank()) "none" else sessionMemory.mathResult)
                    MemoryParamRow("memory_last_updated", sessionMemory.memoryLastUpdated)
                }
            }
        }

        // Configuration String Parameters Card
        item {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .border(1.dp, SleekBorder, RoundedCornerShape(16.dp)),
                colors = CardDefaults.cardColors(containerColor = SleekCardBg)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.Default.Settings,
                            contentDescription = null,
                            tint = SleekSecurityGreen
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "AEGIS SYSTEM STRING PARAMETERS",
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Bold,
                            color = SleekTextPrimary
                        )
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    MemoryParamRow("agent_name", sessionMemory.agentName)
                    MemoryParamRow("model_name", sessionMemory.modelName)
                    MemoryParamRow("default_language", sessionMemory.defaultLanguage)
                    MemoryParamRow("security_mode", sessionMemory.securityMode)
                    MemoryParamRow("art_output_format", sessionMemory.artOutputFormat)
                    MemoryParamRow("sales_tone", sessionMemory.salesTone)
                    MemoryParamRow("health_disclaimer_text", sessionMemory.healthDisclaimerText)
                    MemoryParamRow("escalation_target", sessionMemory.escalationTarget)
                    MemoryParamRow("organizer_default_view", sessionMemory.organizerDefaultView)
                    MemoryParamRow("api_endpoint", sessionMemory.apiEndpoint)
                }
            }
        }

        // Actions
        item {
            Button(
                onClick = onClearLogs,
                colors = ButtonDefaults.buttonColors(containerColor = SleekThreatRed),
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("aegis_clear_session_logs_button")
            ) {
                Icon(imageVector = Icons.Default.Delete, contentDescription = null, tint = Color.White)
                Spacer(modifier = Modifier.width(8.dp))
                Text("Clear All Session Logs", color = Color.White, fontWeight = FontWeight.Bold)
            }
        }
    }
}

@Composable
fun MemoryParamRow(key: String, value: String) {
    Column {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 4.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = key,
                fontSize = 12.sp,
                fontFamily = FontFamily.Monospace,
                color = SleekPrimary
            )
            Text(
                text = value,
                fontSize = 12.sp,
                fontWeight = FontWeight.Bold,
                color = SleekTextPrimary
            )
        }
        Divider(color = SleekBorder.copy(alpha = 0.3f), thickness = 0.5.dp)
    }
}
