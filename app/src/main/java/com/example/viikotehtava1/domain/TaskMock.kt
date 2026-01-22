package com.example.viikkotehtava1.domain

import java.time.LocalDate

val mockTasks: List<Task> = listOf(
    Task(1, "Buy food", "Pizza", priority = 2, dueDate = LocalDate.of(2026, 1, 18), done = false),
    Task(2, "Gym", "Pumping muscles up", priority = 3, dueDate = LocalDate.of(2026, 1, 16), done = true),
    Task(3, "Homework", "Math", priority = 5, dueDate = LocalDate.of(2026, 1, 15), done = false),
    Task(4, "Pay rent", "Transfer to landlord", priority = 5, dueDate = LocalDate.of(2026, 1, 25), done = false),
    Task(5, "Watch YouTube", "New video", priority = 1, dueDate = LocalDate.of(2026, 2, 1), done = true),
    Task(6, "Call family", "Notify about a visit", priority = 2, dueDate = LocalDate.of(2026, 1, 19), done = false),
    Task(7, "Clean house", "Vacuum cleaner", priority = 1, dueDate = LocalDate.of(2026, 1, 20), done = false)
)