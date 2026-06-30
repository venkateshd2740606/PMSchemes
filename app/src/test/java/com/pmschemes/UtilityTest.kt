package com.pmschemes

import com.pmschemes.domain.content.SchemeArticleBank
import com.pmschemes.domain.content.SchemeCategory
import org.junit.Assert.*
import org.junit.Test

class UtilityTest {
    @Test fun schemes_at_least_25() { assertTrue(SchemeArticleBank.schemes.size >= 25) }

    @Test fun each_category_has_schemes() {
        SchemeCategory.entries.forEach { assertTrue(SchemeArticleBank.byCategory(it).isNotEmpty()) }
    }

    @Test fun schemes_have_portal_links() {
        SchemeArticleBank.schemes.forEach { assertTrue(it.portalLink.startsWith("https://")) }
    }
}
