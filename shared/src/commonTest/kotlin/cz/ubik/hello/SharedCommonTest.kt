package cz.ubik.hello

import kotlin.test.Test
import kotlin.test.assertEquals

class SharedCommonTest {

    @Test
    fun greetsStandaInCzech() {
        assertEquals("Ahoj Stando, iOS 18.2!", sayHello("iOS 18.2"))
    }
}
