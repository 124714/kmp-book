package ru.azharkova.newsappkmp

import androidx.compose.runtime.Composable
import androidx.compose.ui.viewinterop.UIKitView
import androidx.compose.ui.window.ComposeUIViewController
import platform.UIKit.UIView

fun MainViewController() = ComposeUIViewController { App() }

@Composable
fun a() = UIView()