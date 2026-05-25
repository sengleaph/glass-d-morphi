package com.sifu.myglasssi.local

import androidx.compose.runtime.remember
import com.sifu.myglasssi.R
import com.sifu.myglasssi.domain.model.QuickAction

val GriddyActions =
    listOf(
        QuickAction(R.drawable.ic_transfer, "Transfer") { /* navigate */ },
        QuickAction(R.drawable.ic_scanqr, "Scan QR") { /* navigate */ },
        QuickAction(R.drawable.ic_quickcase, "Quick Cash") { /* navigate */ },
        QuickAction(R.drawable.ic_loan, "Loan") { /* navigate */ },
        QuickAction(R.drawable.ic_deposite, "Deposit") { /* navigate */ },
        QuickAction(R.drawable.ic_card, "Card") { /* navigate */ },
    )

//QuickActionGrid(actions = GriddyActions)