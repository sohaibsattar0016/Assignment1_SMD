package com.example.assignment1

import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.action.ViewActions.click
import androidx.test.espresso.assertion.ViewAssertions.matches
import androidx.test.espresso.matcher.ViewMatchers.*
import androidx.test.ext.junit.rules.ActivityScenarioRule
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class SimpleEspressoTest {

    @get:Rule
    val activityRule = ActivityScenarioRule(MainActivity14::class.java)


    @Test
    fun testScreenNavigation() {

        onView(withText("jacob_w"))
            .check(matches(isDisplayed()))

        onView(withId(R.id.search))
            .perform(click())
    }


    @Test
    fun testEditProfileButton() {
        // Verify button exists and click it
        onView(withId(R.id.btnEdit))
            .check(matches(isDisplayed()))
            .check(matches(withText("Edit Profile")))
            .perform(click())
    }
}