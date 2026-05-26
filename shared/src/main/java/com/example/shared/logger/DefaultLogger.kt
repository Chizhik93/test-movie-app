package com.example.shared.logger

object DefaultLogger : Logger{
    override fun log(location: String, message: String) {
        println("DEBUG $location: $message")
    }

    override fun error(exception: Exception, message: String) {
        println("ERROR: $message")
        exception.printStackTrace()
    }
}