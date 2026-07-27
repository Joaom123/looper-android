package com.joaorocha.looper.presentation.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.joaorocha.looper.domain.entity.StudyTopic
import com.joaorocha.looper.presentation.viewmodel.StudyViewModel
import java.time.format.DateTimeFormatter

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun StudyScreen(viewModel: StudyViewModel) {
    val uiState by viewModel.uiState.collectAsState()
    var showAddDialog by remember { mutableStateOf(false) }
    var newTopicName by remember { mutableStateOf("") }
    val dateFormatter = remember { DateTimeFormatter.ofPattern("dd/MM/yyyy") }

    Scaffold(
        topBar = {
            TopAppBar(title = { Text("Gestão de Estudos") })
        },
        floatingActionButton = {
            FloatingActionButton(onClick = { showAddDialog = true }) {
                Icon(Icons.Default.Add, contentDescription = "Adicionar Tópico")
            }
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
                .padding(16.dp)
        ) {
            Text(
                text = "Próximo tópico para revisar:",
                style = MaterialTheme.typography.titleMedium
            )
            
            val nextTopic = uiState.upcomingTopics.firstOrNull()
            if (nextTopic != null) {
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 8.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.primaryContainer
                    )
                ) {
                    Row(
                        modifier = Modifier
                            .padding(16.dp)
                            .fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(text = nextTopic.name, style = MaterialTheme.typography.headlineSmall)
                        }
                        IconButton(onClick = { viewModel.completeReview(nextTopic) }) {
                            Icon(Icons.Default.Check, contentDescription = "Concluir")
                        }
                    }
                }
            } else {
                Text(
                    text = "Nenhum tópico para revisar agora.",
                    modifier = Modifier.padding(vertical = 16.dp),
                    style = MaterialTheme.typography.bodyLarge
                )
            }

            HorizontalDivider(modifier = Modifier.padding(vertical = 16.dp))

            Text(
                text = "Todos os tópicos:",
                style = MaterialTheme.typography.titleMedium
            )

            LazyColumn(modifier = Modifier.weight(1f)) {
                items(uiState.topics) { topic ->
                    ListItem(
                        headlineContent = { Text(topic.name) },
                        supportingContent = {
                            Column {
                                Text("Revisões: ${topic.reviewCount}")
                                Text("Última Revisão: ${topic.lastReviewedAt?.format(dateFormatter) ?: "Nunca"}")
                                Text("Próxima Revisão: ${topic.nextReviewAt?.format(dateFormatter) ?: "Hoje"}")
                            }
                        },
                        trailingContent = {
                            IconButton(onClick = { viewModel.deleteTopic(topic) }) {
                                Icon(Icons.Default.Delete, contentDescription = "Excluir")
                            }
                        }
                    )
                }
            }
        }

        if (showAddDialog) {
            AlertDialog(
                onDismissRequest = { showAddDialog = false },
                title = { Text("Novo Tópico") },
                text = {
                    TextField(
                        value = newTopicName,
                        onValueChange = { newTopicName = it },
                        placeholder = { Text("Nome do tópico") }
                    )
                },
                confirmButton = {
                    Button(
                        onClick = {
                            if (newTopicName.isNotBlank()) {
                                viewModel.addTopic(newTopicName)
                                newTopicName = ""
                                showAddDialog = false
                            }
                        }
                    ) {
                        Text("Adicionar")
                    }
                },
                dismissButton = {
                    TextButton(onClick = { showAddDialog = false }) {
                        Text("Cancelar")
                    }
                }
            )
        }
    }
}
