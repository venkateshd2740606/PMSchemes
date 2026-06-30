package com.pmschemes.domain.content

enum class InsuranceCategory(val label: String) {
    TERM_LIFE("Term Life"), HEALTH("Health"), MOTOR("Motor"), HOME("Home"), TRAVEL("Travel")
}

data class InsuranceArticle(
    val id: String,
    val category: InsuranceCategory,
    val title: String,
    val summary: String,
    val bulletPoints: List<String>,
    val glossaryTerms: List<String>
)

object InsuranceArticleBank {
    val articles: List<InsuranceArticle> = listOf(
        InsuranceArticle("a0", InsuranceCategory.TERM_LIFE, "What is Term Life Insurance?", "Pure protection for a fixed period.", listOf("Covers death benefit only", "No maturity payout", "Lowest premium per lakh", "Ideal for income replacement"), listOf("Sum Assured", "Premium", "Nominee")),
        InsuranceArticle("a1", InsuranceCategory.TERM_LIFE, "How Much Cover Do You Need?", "Estimate cover using income multiplier.", listOf("10–15x annual income rule", "Include outstanding loans", "Factor children's education", "Review every 3–5 years"), listOf("Human Life Value", "Income Replacement")),
        InsuranceArticle("a2", InsuranceCategory.TERM_LIFE, "Riders on Term Plans", "Optional add-ons for extra protection.", listOf("Critical illness rider", "Accidental death benefit", "Waiver of premium", "Check rider cost vs standalone"), listOf("Rider", "Rider Premium")),
        InsuranceArticle("a3", InsuranceCategory.TERM_LIFE, "Claim Process for Term Life", "Steps nominees follow after death.", listOf("Inform insurer within timeline", "Submit death certificate", "Fill claim form with KYC", "Insurer settles per policy terms"), listOf("Claim", "Death Certificate", "Nominee")),
        InsuranceArticle("a4", InsuranceCategory.TERM_LIFE, "Tax Benefits on Term Life", "Section 80C and 10(10D) basics.", listOf("Premium eligible under 80C", "Death benefit usually tax-free", "Keep premium receipts", "Consult CA for your slab"), listOf("Section 80C", "Section 10(10D)")),
        InsuranceArticle("a5", InsuranceCategory.HEALTH, "Understanding Health Insurance", "Covers hospitalisation and related costs.", listOf("Cashless at network hospitals", "Pre and post hospitalisation", "Room rent limits may apply", "Waiting periods for illnesses"), listOf("Sum Insured", "Cashless", "Network Hospital")),
        InsuranceArticle("a6", InsuranceCategory.HEALTH, "Individual vs Family Floater", "Choose based on family size and age.", listOf("Floater shares one sum insured", "Individual plans per person", "Floater suits young families", "Seniors may need separate cover"), listOf("Family Floater", "Individual Policy")),
        InsuranceArticle("a7", InsuranceCategory.HEALTH, "Pre-existing Disease Waiting", "Conditions disclosed at purchase.", listOf("Typically 2–4 year wait", "Full disclosure required", "Non-disclosure can void claims", "Check policy wording"), listOf("PED", "Waiting Period")),
        InsuranceArticle("a8", InsuranceCategory.HEALTH, "Co-payment and Sub-limits", "Your share of the bill.", listOf("Co-pay is % you pay per claim", "Sub-limits cap room rent", "Lower premium often means higher co-pay", "Read schedule of benefits"), listOf("Co-payment", "Sub-limit")),
        InsuranceArticle("a9", InsuranceCategory.HEALTH, "Preventive Health Check-ups", "Annual wellness benefits.", listOf("Often bundled in plans", "May not affect claim bonus", "Use empanelled labs", "Keep reports for records"), listOf("Preventive Care", "No-claim Bonus")),
        InsuranceArticle("a10", InsuranceCategory.MOTOR, "Third Party vs Comprehensive", "Legal minimum vs full cover.", listOf("Third party is mandatory by law", "Comprehensive covers own damage", "TP covers injury to others", "OD covers theft and accident"), listOf("Third Party", "Own Damage", "IDV")),
        InsuranceArticle("a11", InsuranceCategory.MOTOR, "What is IDV?", "Insured Declared Value of vehicle.", listOf("Market value minus depreciation", "Affects premium and claim", "Do not under-insure", "Adjust at renewal"), listOf("IDV", "Depreciation")),
        InsuranceArticle("a12", InsuranceCategory.MOTOR, "No Claim Bonus (NCB)", "Reward for claim-free years.", listOf("Discount on own-damage premium", "Transfers to new insurer", "Lost if you claim OD", "Can protect NCB with add-on"), listOf("NCB", "Own Damage")),
        InsuranceArticle("a13", InsuranceCategory.MOTOR, "Add-ons for Car Insurance", "Optional covers for better protection.", listOf("Zero depreciation", "Engine protect", "Roadside assistance", "Consumables cover"), listOf("Add-on", "Zero Dep")),
        InsuranceArticle("a14", InsuranceCategory.MOTOR, "Claim After an Accident", "Immediate steps after a mishap.", listOf("Note details and photos", "File FIR if required", "Inform insurer promptly", "Use network garage when possible"), listOf("FIR", "Survey", "Garage")),
        InsuranceArticle("a15", InsuranceCategory.HOME, "Home Insurance Basics", "Protects structure and contents.", listOf("Covers fire and natural calamities", "Contents cover is separate", "Tenant vs owner policies differ", "Declare valuables accurately"), listOf("Structure", "Contents", "Sum Insured")),
        InsuranceArticle("a16", InsuranceCategory.HOME, "Burglary and Theft Cover", "Protection for household items.", listOf("Requires proof of break-in", "Police report often needed", "List high-value items", "Check exclusions"), listOf("Burglary", "Theft")),
        InsuranceArticle("a17", InsuranceCategory.HOME, "Natural Calamity Cover", "Floods, earthquakes, cyclones.", listOf("Not always default", "Zone-based pricing", "Understand sub-limits", "Government relief separate"), listOf("Act of God", "Flood Cover")),
        InsuranceArticle("a18", InsuranceCategory.HOME, "Tenant Insurance", "Renters protecting belongings.", listOf("Landlord insures building", "Tenant covers personal items", "Affordable for students", "Liability may be included"), listOf("Tenant Policy", "Liability")),
        InsuranceArticle("a19", InsuranceCategory.HOME, "Valuing Home Contents", "Avoid under-insurance at claim.", listOf("Room-wise inventory", "Update after purchases", "Receipts and photos help", "Replacement cost vs market"), listOf("Under-insurance", "Replacement Cost")),
        InsuranceArticle("a20", InsuranceCategory.TRAVEL, "Domestic Travel Insurance", "Trips within India.", listOf("Trip cancellation cover", "Medical emergencies", "Baggage loss", "Adventure sports need add-on"), listOf("Trip Cancellation", "Medical Evacuation")),
        InsuranceArticle("a21", InsuranceCategory.TRAVEL, "International Travel Cover", "Essential for overseas trips.", listOf("Passport loss assistance", "Currency and documents", "Higher medical limits", "Schengen may mandate cover"), listOf("Schengen", "Medical Limit")),
        InsuranceArticle("a22", InsuranceCategory.TRAVEL, "Student Travel Insurance", "Long stays abroad for study.", listOf("Multi-month policies", "Mental health may be included", "Sponsor requirements vary", "Compare university norms"), listOf("Student Plan", "Sponsor")),
        InsuranceArticle("a23", InsuranceCategory.TRAVEL, "Adventure Sports Exclusion", "Trekking, diving, skiing.", listOf("Standard plans often exclude", "Buy adventure rider", "Disclose activities", "Helicopter rescue costly"), listOf("Adventure Sports", "Exclusion")),
        InsuranceArticle("a24", InsuranceCategory.TRAVEL, "COVID and Travel Claims", "Pandemic-related coverage evolved.", listOf("Check epidemic clauses", "Trip curtailment rules", "Quarantine costs vary", "Read latest policy wordings"), listOf("Epidemic", "Curtailment")),
    )

    fun byCategory(cat: InsuranceCategory) = articles.filter { it.category == cat }
    fun find(id: String) = articles.find { it.id == id }

    val allGlossary: Map<String, String> = mapOf(
        "Sum Assured" to "Maximum payout under the policy.",
        "Premium" to "Amount paid to keep policy active.",
        "Nominee" to "Person who receives benefits.",
        "Cashless" to "Hospital bills settled directly by insurer.",
        "IDV" to "Insured declared value of a vehicle.",
        "NCB" to "No-claim bonus discount.",
        "Co-payment" to "Your share of each approved claim.",
        "Waiting Period" to "Time before certain covers begin.",
        "Rider" to "Optional add-on to base policy.",
        "Claim" to "Request for payment under policy.",
    )
}
