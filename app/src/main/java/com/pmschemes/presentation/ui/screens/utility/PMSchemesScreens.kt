package com.pmschemes.presentation.ui.screens.utility

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.pmschemes.domain.content.SchemeArticleBank
import com.pmschemes.domain.content.SchemeCategory
import com.pmschemes.domain.repository.PreferencesRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class DisclaimerViewModel @Inject constructor(private val prefs: PreferencesRepository) : ViewModel() {
    fun accept(onDone: () -> Unit) {
        viewModelScope.launch { prefs.updatePreferences { it.copy(onboardingCompleted = true) }; onDone() }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DisclaimerScreen(onAccept: () -> Unit, vm: DisclaimerViewModel = hiltViewModel()) {
    Scaffold(topBar = { TopAppBar({ Text("Important Notice") }) }) { padding ->
        Column(Modifier.padding(padding).padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Text("Information only — no government affiliation", fontWeight = FontWeight.Bold, style = MaterialTheme.typography.titleMedium)
            Text("This app provides general information about central government schemes for educational purposes only.")
            Text("We are not affiliated with, endorsed by, or connected to the Government of India or any ministry.")
            Text("Scheme details, eligibility, and links may change. Always verify on official government portals before applying.")
            Text("This is not legal, financial, or official advice.")
            Button(onClick = { vm.accept(onAccept) }, modifier = Modifier.fillMaxWidth()) { Text("I Understand") }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PMSchemesHomeScreen(
    onCategory: (SchemeCategory) -> Unit,
    onScheme: (String) -> Unit,
    onSearch: () -> Unit
) {
    Scaffold(
        topBar = { TopAppBar(title = { Text("PM Schemes India") }) },
        floatingActionButton = {
            FloatingActionButton(onClick = onSearch) { Icon(Icons.Default.Search, "Search") }
        }
    ) { padding ->
        LazyColumn(Modifier.padding(padding), contentPadding = PaddingValues(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            item { Text("Browse by category", style = MaterialTheme.typography.titleMedium) }
            items(SchemeCategory.entries) { cat ->
                val count = SchemeArticleBank.byCategory(cat).size
                Card(Modifier.fillMaxWidth().clickable { onCategory(cat) }) {
                    Row(
                        Modifier.fillMaxWidth().padding(16.dp),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(cat.label, fontWeight = FontWeight.Bold)
                        Text("$count schemes", style = MaterialTheme.typography.bodyMedium)
                    }
                }
            }
            item {
                Spacer(Modifier.height(8.dp))
                Text("Popular schemes", style = MaterialTheme.typography.titleMedium)
            }
            items(SchemeArticleBank.schemes.take(6)) { scheme ->
                Card(Modifier.fillMaxWidth().clickable { onScheme(scheme.id) }) {
                    Column(Modifier.padding(12.dp)) {
                        Text(scheme.name, fontWeight = FontWeight.Bold)
                        Text(scheme.summary, maxLines = 2, style = MaterialTheme.typography.bodyMedium)
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CategoryListScreen(category: SchemeCategory, onScheme: (String) -> Unit, onBack: () -> Unit) {
    val schemes = remember(category) { SchemeArticleBank.byCategory(category) }
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(category.label) },
                navigationIcon = { IconButton(onBack) { Icon(Icons.AutoMirrored.Filled.ArrowBack, null) } }
            )
        }
    ) { padding ->
        LazyColumn(Modifier.padding(padding), contentPadding = PaddingValues(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            items(schemes) { scheme ->
                Card(Modifier.fillMaxWidth().clickable { onScheme(scheme.id) }) {
                    Column(Modifier.padding(12.dp)) {
                        Text(scheme.name, fontWeight = FontWeight.Bold)
                        Text(scheme.summary, maxLines = 2, style = MaterialTheme.typography.bodyMedium)
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SchemeDetailScreen(id: String, onBack: () -> Unit) {
    val scheme = SchemeArticleBank.find(id) ?: return
    val clipboard = LocalClipboardManager.current
    var copied by remember { mutableStateOf(false) }
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(scheme.name) },
                navigationIcon = { IconButton(onBack) { Icon(Icons.AutoMirrored.Filled.ArrowBack, null) } }
            )
        }
    ) { padding ->
        LazyColumn(Modifier.padding(padding), contentPadding = PaddingValues(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            item { Text(scheme.summary, style = MaterialTheme.typography.bodyLarge) }
            item { Text("Eligibility", fontWeight = FontWeight.Bold, style = MaterialTheme.typography.titleMedium) }
            items(scheme.eligibility) { Text("• $it", modifier = Modifier.padding(vertical = 2.dp)) }
            item { Spacer(Modifier.height(4.dp)); Text("How to apply", fontWeight = FontWeight.Bold, style = MaterialTheme.typography.titleMedium) }
            items(scheme.applySteps.withIndex().toList()) { (i, step) -> Text("${i + 1}. $step", modifier = Modifier.padding(vertical = 2.dp)) }
            item {
                Spacer(Modifier.height(8.dp))
                Text("Official portal", fontWeight = FontWeight.Bold, style = MaterialTheme.typography.titleMedium)
                Text(scheme.portalLink, style = MaterialTheme.typography.bodyMedium, modifier = Modifier.padding(vertical = 4.dp))
                OutlinedButton(onClick = {
                    clipboard.setText(AnnotatedString(scheme.portalLink))
                    copied = true
                }, modifier = Modifier.fillMaxWidth()) {
                    Text(if (copied) "Copied!" else "Copy portal link")
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SearchScreen(onScheme: (String) -> Unit, onBack: () -> Unit) {
    var query by remember { mutableStateOf("") }
    val results = remember(query) { SchemeArticleBank.search(query) }
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Search schemes") },
                navigationIcon = { IconButton(onBack) { Icon(Icons.AutoMirrored.Filled.ArrowBack, null) } }
            )
        }
    ) { padding ->
        Column(Modifier.padding(padding).padding(16.dp)) {
            OutlinedTextField(
                value = query,
                onValueChange = { query = it },
                modifier = Modifier.fillMaxWidth(),
                placeholder = { Text("Search by name or category") },
                singleLine = true
            )
            Spacer(Modifier.height(12.dp))
            LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                items(results) { scheme ->
                    Card(Modifier.fillMaxWidth().clickable { onScheme(scheme.id) }) {
                        Column(Modifier.padding(12.dp)) {
                            Text(scheme.name, fontWeight = FontWeight.Bold)
                            Text(scheme.category.label, style = MaterialTheme.typography.labelLarge)
                            Text(scheme.summary, maxLines = 2, style = MaterialTheme.typography.bodyMedium)
                        }
                    }
                }
            }
        }
    }
}
