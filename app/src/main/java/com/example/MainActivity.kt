package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.unit.LayoutDirection
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.ui.components.Cast4KPlayer
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.SettingsScreen
import com.example.ui.theme.Cast4KSportsTheme
import com.example.ui.theme.DarkBg
import com.example.ui.viewmodel.MainViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Cast4KSportsTheme {
                // Force RTL Layout Direction for Arabic UI
                CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Rtl) {
                    Cast4KApp()
                }
            }
        }
    }
}

@Composable
fun Cast4KApp() {
    val navController = rememberNavController()
    val viewModel: MainViewModel = viewModel()

    val currentMatch by viewModel.currentPlayingMatch.collectAsState()
    val currentChannel by viewModel.currentPlayingChannel.collectAsState()
    val selectedServerIndex by viewModel.selectedServerIndex.collectAsState()
    val selectedAudioTrackIndex by viewModel.selectedAudioTrackIndex.collectAsState()
    val activeMatchComments by viewModel.activeMatchComments.collectAsState()
    val userProfile by viewModel.userProfile.collectAsState()

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(DarkBg)
    ) {
        NavHost(
            navController = navController,
            startDestination = "home"
        ) {
            composable("home") {
                HomeScreen(
                    viewModel = viewModel,
                    onNavigateToSettings = { navController.navigate("settings") }
                )
            }
            composable("settings") {
                SettingsScreen(
                    viewModel = viewModel,
                    onNavigateBack = { navController.popBackStack() }
                )
            }
        }

        // Fullscreen Active Player Overlay (When match or channel is playing)
        val activeMatch = currentMatch
        val activeChannel = currentChannel

        if (activeMatch != null) {
            Cast4KPlayer(
                title = "${activeMatch.homeTeam} 🆚 ${activeMatch.awayTeam}",
                subtitle = "${activeMatch.league} • ${activeMatch.channelName} • المعلق: ${activeMatch.commentator}",
                servers = activeMatch.servers,
                selectedServerIndex = selectedServerIndex,
                audioTracks = activeMatch.audioTracks,
                selectedAudioIndex = selectedAudioTrackIndex,
                liveComments = activeMatchComments,
                userProfile = userProfile,
                onServerSelect = { viewModel.selectServer(it) },
                onAudioTrackSelect = { viewModel.selectAudioTrack(it) },
                onPostComment = { viewModel.postLiveComment(it) },
                onLikeComment = { viewModel.toggleCommentLike(it) },
                onOpenAuth = { viewModel.openAuthDialog() },
                onOpenProfile = { viewModel.openProfileDialog() },
                onClosePlayer = { viewModel.closePlayer() }
            )
        } else if (activeChannel != null) {
            Cast4KPlayer(
                title = activeChannel.name,
                subtitle = "${activeChannel.category} • ${activeChannel.currentProgram}",
                servers = activeChannel.servers,
                selectedServerIndex = selectedServerIndex,
                audioTracks = emptyList(),
                selectedAudioIndex = 0,
                liveComments = activeMatchComments,
                userProfile = userProfile,
                onServerSelect = { viewModel.selectServer(it) },
                onAudioTrackSelect = { viewModel.selectAudioTrack(it) },
                onPostComment = { viewModel.postLiveComment(it) },
                onLikeComment = { viewModel.toggleCommentLike(it) },
                onOpenAuth = { viewModel.openAuthDialog() },
                onOpenProfile = { viewModel.openProfileDialog() },
                onClosePlayer = { viewModel.closePlayer() }
            )
        }
    }
}
