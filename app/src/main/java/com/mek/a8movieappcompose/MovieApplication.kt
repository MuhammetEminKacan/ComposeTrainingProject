package com.mek.a8movieappcompose

import android.app.Application
import dagger.hilt.android.HiltAndroidApp

// bu class hiçbir paketin içinde olmayacak direkt ana paketin içine oluşmalı

@HiltAndroidApp
class MovieApplication : Application() {
}