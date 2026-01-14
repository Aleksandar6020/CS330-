package com.example.manulcollector.screens.profile

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.manulcollector.viewmodel.ProfileViewModel

@Composable
fun ProfileScreen() {
    val vm: ProfileViewModel = hiltViewModel()
    val state by vm.state.collectAsState()
    var nickname by rememberSaveable { mutableStateOf("") }
    var avatarUrl by rememberSaveable { mutableStateOf("") }

    LaunchedEffect(state.nickname, state.avatarUrl) {
        if (nickname.isBlank()) {
            nickname = state.nickname
        }
        if (avatarUrl.isBlank()) {
            avatarUrl = state.avatarUrl
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text(text = "Profile")
        OutlinedTextField(
            value = nickname,
            onValueChange = { nickname = it },
            label = { Text(text = "Nickname") },
            modifier = Modifier.padding(top = 12.dp)
        )
        OutlinedTextField(
            value = avatarUrl,
            onValueChange = { avatarUrl = it },
            label = { Text(text = "Avatar URL") },
            modifier = Modifier.padding(top = 12.dp)
        )
        Button(
            onClick = { vm.saveProfile(nickname, avatarUrl) },
            modifier = Modifier.padding(top = 12.dp)
        ) {
            Text(text = "Save profile")
        }
    }
}
