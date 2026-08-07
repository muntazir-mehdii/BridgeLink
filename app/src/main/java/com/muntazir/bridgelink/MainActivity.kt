package com.muntazir.bridgelink

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.muntazir.bridgelink.navigation.BridgeLinkNavGraph
import com.muntazir.bridgelink.ui.theme.BridgeLinkTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            BridgeLinkTheme {
                BridgeLinkNavGraph()
            }
        }
    }
}
