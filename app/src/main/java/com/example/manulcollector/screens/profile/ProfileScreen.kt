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
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.manulcollector.viewmodel.ProfileViewModel

@Composable
fun ProfileScreen() {
    val vm: ProfileViewModel = hiltViewModel()
    val state by vm.state.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text(text = "Profile")
        OutlinedTextField(
            value = state.nickname,
            onValueChange = { vm.saveProfile(it, state.avatarUrl) },
            label = { Text(text = "Nickname") },
            modifier = Modifier.padding(top = 12.dp)
        )
        OutlinedTextField(
            value = state.avatarUrl,
            onValueChange = { vm.saveProfile(state.nickname, it) },
            label = { Text(text = "Avatar URL") },
            modifier = Modifier.padding(top = 12.dp)
        )
        Button(
            onClick = { vm.saveProfile(state.nickname, state.avatarUrl) },
            modifier = Modifier.padding(top = 12.dp)
        ) {
            Text(text = "Save profile")
        }
    }
}
