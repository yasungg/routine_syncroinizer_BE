package com.damduck.flowral.routine_syncronizer

import org.springframework.boot.fromApplication
import org.springframework.boot.with


fun main(args: Array<String>) {
	fromApplication<RoutineSyncronizerApplication>().with(TestcontainersConfiguration::class).run(*args)
}
