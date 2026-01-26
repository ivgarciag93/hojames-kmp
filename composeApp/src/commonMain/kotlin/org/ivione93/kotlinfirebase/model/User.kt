package org.ivione93.kotlinfirebase.model

import kotlin.time.ExperimentalTime
import kotlin.time.Instant

class User @OptIn(ExperimentalTime::class) constructor(
    var name: String,
    var surname: String,
    var birth: String,
    var email: String,
    var creationDate: Instant
) {
}