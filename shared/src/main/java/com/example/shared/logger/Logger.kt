package com.example.shared.logger

interface Logger {
    fun log(location: String, message: String)
    fun error(exception: Exception, message: String = "")

    companion object: Logger{
        private  var instance: Logger = DefaultLogger

        override fun log(location: String, message: String) {
            instance.log(location, message)
        }

        override fun error(exception: Exception, message: String) {
           instance.error(exception, message)
        }
        fun set(logger: Logger){
            this.instance = logger
        }
    }
}