package com.example.skillexchange.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.skillexchange.data.models.Post
import com.example.skillexchange.data.models.PostType
import com.example.skillexchange.viewmodel.PostState
import com.example.skillexchange.viewmodel.PostViewModel
import com.google.firebase.auth.FirebaseAuth

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PostNeedScreen(
    onBack: () -> Unit,
    viewModel: PostViewModel = viewModel()
) {
    var title by remember { mutableStateOf("") }
    var description by remember { mutableStateOf("") }
    var requiredSkill by remember { mutableStateOf("") }
    var hoursNeeded by remember { mutableStateOf("") }
    
    val postState by viewModel.postState.collectAsState()

    LaunchedEffect(postState) {
        if (postState is PostState.Success) {
            onBack()
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Post a Need") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    titleContentColor = MaterialTheme.colorScheme.onPrimary,
                    navigationIconContentColor = MaterialTheme.colorScheme.onPrimary
                )
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .padding(paddingValues)
                .padding(16.dp)
                .fillMaxSize()
        ) {
            if (postState is PostState.Error) {
                Text(
                    text = (postState as PostState.Error).message,
                    color = MaterialTheme.colorScheme.error,
                    modifier = Modifier.padding(bottom = 8.dp)
                )
            }

            OutlinedTextField(
                value = title,
                onValueChange = { title = it },
                label = { Text("Title (e.g., Need roof repair)") },
                modifier = Modifier.fillMaxWidth(),
                enabled = postState !is PostState.Loading
            )
            Spacer(modifier = Modifier.height(12.dp))
            OutlinedTextField(
                value = description,
                onValueChange = { description = it },
                label = { Text("Description") },
                modifier = Modifier.fillMaxWidth(),
                minLines = 3,
                enabled = postState !is PostState.Loading
            )
            Spacer(modifier = Modifier.height(12.dp))
            OutlinedTextField(
                value = requiredSkill,
                onValueChange = { requiredSkill = it },
                label = { Text("Required Skill (e.g., Carpenter)") },
                modifier = Modifier.fillMaxWidth(),
                enabled = postState !is PostState.Loading
            )
            Spacer(modifier = Modifier.height(12.dp))
            OutlinedTextField(
                value = hoursNeeded,
                onValueChange = { hoursNeeded = it },
                label = { Text("Hours Needed") },
                modifier = Modifier.fillMaxWidth(),
                enabled = postState !is PostState.Loading
            )
            
            Spacer(modifier = Modifier.weight(1f))
            Button(
                onClick = {
                    val user = FirebaseAuth.getInstance().currentUser
                    val post = Post(
                        userId = user?.uid ?: "",
                        userName = user?.displayName ?: "Unknown User",
                        type = PostType.NEED,
                        category = requiredSkill,
                        description = "$title: $description",
                        location = "Local" // Placeholder
                    )
                    viewModel.createPost(post)
                },
                modifier = Modifier.fillMaxWidth().height(50.dp),
                enabled = postState !is PostState.Loading && title.isNotEmpty()
            ) {
                if (postState is PostState.Loading) {
                    CircularProgressIndicator(
                        modifier = Modifier.size(24.dp), 
                        strokeWidth = 2.dp,
                        color = MaterialTheme.colorScheme.onPrimary
                    )
                } else {
                    Text("Post Need")
                }
            }
        }
    }
}
