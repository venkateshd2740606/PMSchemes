package com.pmschemes.domain.content

data class QuizQuestion(val text: String, val answer: Boolean, val explanation: String)

object InsuranceQuizBank {
    fun questions(category: InsuranceCategory): List<QuizQuestion> = when (category) {
        InsuranceCategory.TERM_LIFE -> listOf(
            QuizQuestion("Term plans pay maturity benefit.", false, "Term plans pay only on death during the term."),
            QuizQuestion("Nominee receives the death benefit.", true, "Nominee is paid per policy terms."),
            QuizQuestion("Higher sum assured always means same premium rate.", false, "Premium depends on age, term, and health."),
            QuizQuestion("Riders are mandatory.", false, "Riders are optional add-ons."),
            QuizQuestion("Disclosing smoking status affects premium.", true, "Lifestyle affects underwriting."),
        )
        InsuranceCategory.HEALTH -> listOf(
            QuizQuestion("Cashless works only at network hospitals.", true, "Network list is in policy documents."),
            QuizQuestion("Waiting period applies to all claims from day one.", false, "Initial waiting periods exist."),
            QuizQuestion("Family floater gives separate sum to each member.", false, "One shared sum insured."),
            QuizQuestion("Pre-existing diseases must be disclosed.", true, "Non-disclosure risks claim rejection."),
            QuizQuestion("Co-payment reduces your share of bill.", false, "Co-pay is what you pay."),
        )
        InsuranceCategory.MOTOR -> listOf(
            QuizQuestion("Third party cover is mandatory in India.", true, "Motor Vehicles Act requires TP insurance."),
            QuizQuestion("NCB increases after every claim.", false, "Claims can reduce or reset NCB."),
            QuizQuestion("IDV is the maximum own-damage payout.", true, "IDV caps OD settlement."),
            QuizQuestion("Comprehensive includes third party liability.", true, "Comprehensive bundles TP and OD."),
            QuizQuestion("Zero dep add-on removes all deductibles.", false, "It mainly covers depreciation on parts."),
        )
        InsuranceCategory.HOME -> listOf(
            QuizQuestion("Home insurance covers only the building.", false, "Contents can be covered separately."),
            QuizQuestion("Burglary claims need FIR in many cases.", true, "Police report supports theft claims."),
            QuizQuestion("Tenants can insure their belongings.", true, "Tenant policies exist."),
            QuizQuestion("Flood is always included.", false, "Check natural calamity inclusions."),
            QuizQuestion("Under-insuring reduces premium and claim.", true, "Average clause may apply."),
        )
        InsuranceCategory.TRAVEL -> listOf(
            QuizQuestion("Travel insurance is optional for all trips.", true, "Mandatory only in some countries."),
            QuizQuestion("Passport loss can be covered.", true, "Many international plans assist."),
            QuizQuestion("Adventure sports are always covered.", false, "Often excluded without rider."),
            QuizQuestion("Medical limits matter overseas.", true, "Treatment abroad is expensive."),
            QuizQuestion("Trip cancellation cover exists.", true, "Subject to policy triggers."),
        )
        else -> emptyList()
    }
}
