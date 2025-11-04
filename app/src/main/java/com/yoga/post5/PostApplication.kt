package com.yoga.post5

import android.app.Application


class PostApplication : Application() {


    val database: PostDatabase by lazy { PostDatabase.getDatabase(this) }
}
