package com.marzvpn.app

import org.junit.Assert.assertEquals
import org.junit.Test

/** A dead tunnel DNS chain, lost traffic and a phone without a network are three different messages. */
class TrafficStateTest {
    @Test
    fun a_dead_dns_chain_is_told_apart_from_lost_traffic_and_from_no_network() {
        assertEquals(TrafficState.Dns, failedTrafficState(dnsFailed = true, phoneOnline = true))
        assertEquals(TrafficState.Lost, failedTrafficState(dnsFailed = false, phoneOnline = true))
        assertEquals(TrafficState.NoNetwork, failedTrafficState(dnsFailed = true, phoneOnline = false))
        assertEquals(TrafficState.NoNetwork, failedTrafficState(dnsFailed = false, phoneOnline = false))
    }

    @Test
    fun only_the_three_failure_states_are_chosen() {
        assertEquals(
            setOf(TrafficState.Dns, TrafficState.Lost, TrafficState.NoNetwork),
            listOf(true, false).flatMap { dns -> listOf(true, false).map { online -> failedTrafficState(dns, online) } }.toSet(),
        )
    }
}
