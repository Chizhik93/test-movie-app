package com.example.shared.resources

import android.content.Context
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Inject

class SharedStringManger @Inject constructor(
    @ApplicationContext private val context: Context,
) : StringManager {
}