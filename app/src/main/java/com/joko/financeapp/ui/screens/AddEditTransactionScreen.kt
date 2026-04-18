package com.joko.financeapp.ui.screens

import android.content.res.Configuration
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.rounded.Delete
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.DatePicker
import androidx.compose.material3.DatePickerDialog
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SegmentedButton
import androidx.compose.material3.SegmentedButtonDefaults
import androidx.compose.material3.SingleChoiceSegmentedButtonRow
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.rememberDatePickerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.joko.financeapp.data.entities.Category
import com.joko.financeapp.data.entities.TransactionType
import com.joko.financeapp.data.repository.FinanceRepository
import com.joko.financeapp.ui.components.CategoryPickerDialog
import com.joko.financeapp.ui.components.ConfirmDeleteDialog
import com.joko.financeapp.ui.theme.DangerRed
import com.joko.financeapp.ui.theme.SuccessGreen
import com.joko.financeapp.ui.viewmodel.TransactionViewModel
import com.joko.financeapp.utils.CategoryIconMapping
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddEditTransactionScreen(
    repository: FinanceRepository,
    transactionId: Long? = null,
    onNavigateBack: () -> Unit,
    viewModel: TransactionViewModel = viewModel(factory = TransactionViewModel.Factory(repository))
) {
    val categories by viewModel.categories.collectAsState()
    var amount by remember { mutableStateOf("") }
    var selectedType by remember { mutableStateOf(TransactionType.EXPENSE) }
    var selectedCategory by remember { mutableStateOf<Category?>(null) }
    var note by remember { mutableStateOf("") }
    var date by remember { mutableStateOf(Date()) }
    var showDatePicker by remember { mutableStateOf(false) }
    var showCategoryPicker by remember { mutableStateOf(false) }
    var showDeleteDialog by remember { mutableStateOf(false) }

    val scope = rememberCoroutineScope()
    val isEditMode = transactionId != null

    val configuration = LocalConfiguration.current
    val isLandscape = configuration.orientation == Configuration.ORIENTATION_LANDSCAPE

    // Load transaction for edit mode
    LaunchedEffect(transactionId, categories) {
        if (isEditMode && categories.isNotEmpty()) {
            viewModel.loadTransaction(transactionId!!)?.let { transaction ->
                amount = transaction.amount.toLong().let {
                    if (transaction.amount == it.toDouble()) it.toString()
                    else transaction.amount.toString()
                }
                selectedType = transaction.type
                selectedCategory = categories.find { it.id == transaction.categoryId }
                note = transaction.note
                date = Date(transaction.date)
            }
        }
    }

    val isFormValid = amount.toDoubleOrNull() != null &&
            (amount.toDoubleOrNull() ?: 0.0) > 0 &&
            selectedCategory != null

    Scaffold(
        containerColor = MaterialTheme.colorScheme.background
    ) { paddingValues ->
        if (isLandscape) {
            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues)
                    .padding(horizontal = 20.dp),
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Column(
                    modifier = Modifier
                        .weight(1f)
                        .verticalScroll(rememberScrollState()),
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    Spacer(modifier = Modifier.height(8.dp))
                    AddEditHeader(isEditMode, onNavigateBack)
                    Text(
                        text = "Tipe Transaksi",
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.SemiBold,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                    TransactionTypeSelector(selectedType) { selectedType = it }
                    AmountInputField(amount) {
                         if (it.isEmpty() || it.matches(Regex("^\\d*\\.?\\d*$"))) {
                             amount = it
                         }
                    }
                    CategorySelectorBlock(selectedCategory) { showCategoryPicker = true }
                    Spacer(modifier = Modifier.height(32.dp))
                }
                Column(
                    modifier = Modifier
                        .weight(1f)
                        .verticalScroll(rememberScrollState()),
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    Spacer(modifier = Modifier.height(4.dp))
                    DatePickerBlock(date) { showDatePicker = true }
                    NoteInputField(note) { note = it }
                    Spacer(modifier = Modifier.height(8.dp))
                    SaveButton(isEditMode, isFormValid) {
                        scope.launch {
                            val amountValue = amount.toDoubleOrNull() ?: 0.0
                            if (amountValue > 0 && selectedCategory != null) {
                                if (isEditMode) {
                                    viewModel.updateTransaction(
                                        transactionId!!, amountValue, selectedType,
                                        selectedCategory!!.id, note, date.time
                                    )
                                } else {
                                    viewModel.saveTransaction(
                                        amountValue, selectedType,
                                        selectedCategory!!.id, note, date.time
                                    )
                                }
                                onNavigateBack()
                            }
                        }
                    }
                    if (isEditMode) {
                        DeleteButton { showDeleteDialog = true }
                    }
                    Spacer(modifier = Modifier.height(32.dp))
                }
            }
        } else {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues)
                    .padding(horizontal = 20.dp)
                    .verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Spacer(modifier = Modifier.height(8.dp))
                AddEditHeader(isEditMode, onNavigateBack)
                Text(
                    text = "Tipe Transaksi",
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.SemiBold,
                    color = MaterialTheme.colorScheme.onBackground
                )
                TransactionTypeSelector(selectedType) { selectedType = it }
                AmountInputField(amount) {
                     if (it.isEmpty() || it.matches(Regex("^\\d*\\.?\\d*$"))) {
                         amount = it
                     }
                }
                CategorySelectorBlock(selectedCategory) { showCategoryPicker = true }
                DatePickerBlock(date) { showDatePicker = true }
                NoteInputField(note) { note = it }
                Spacer(modifier = Modifier.height(8.dp))
                SaveButton(isEditMode, isFormValid) {
                    scope.launch {
                        val amountValue = amount.toDoubleOrNull() ?: 0.0
                        if (amountValue > 0 && selectedCategory != null) {
                            if (isEditMode) {
                                viewModel.updateTransaction(
                                    transactionId!!, amountValue, selectedType,
                                    selectedCategory!!.id, note, date.time
                                )
                            } else {
                                viewModel.saveTransaction(
                                    amountValue, selectedType,
                                    selectedCategory!!.id, note, date.time
                                )
                            }
                            onNavigateBack()
                        }
                    }
                }
                if (isEditMode) {
                    DeleteButton { showDeleteDialog = true }
                }
                Spacer(modifier = Modifier.height(32.dp))
            }
        }
    }

    // Date Picker Dialog
    if (showDatePicker) {
        val datePickerState = rememberDatePickerState(initialSelectedDateMillis = date.time)
        DatePickerDialog(
            onDismissRequest = { showDatePicker = false },
            confirmButton = {
                TextButton(
                    onClick = {
                        datePickerState.selectedDateMillis?.let {
                            date = Date(it)
                        }
                        showDatePicker = false
                    }
                ) {
                    Text("Pilih", fontWeight = FontWeight.SemiBold)
                }
            },
            dismissButton = {
                TextButton(onClick = { showDatePicker = false }) {
                    Text("Batal")
                }
            }
        ) {
            DatePicker(state = datePickerState)
        }
    }

    // Category Picker Dialog
    if (showCategoryPicker) {
        CategoryPickerDialog(
            categories = categories,
            onDismiss = { showCategoryPicker = false },
            onCategorySelected = {
                selectedCategory = it
                showCategoryPicker = false
            }
        )
    }

    // Delete Confirmation Dialog
    if (showDeleteDialog && isEditMode) {
        ConfirmDeleteDialog(
            title = "Hapus Transaksi",
            message = "Apakah Anda yakin ingin menghapus transaksi ini? Tindakan ini tidak dapat dibatalkan.",
            onConfirm = {
                scope.launch {
                    viewModel.deleteTransaction(transactionId!!)
                    onNavigateBack()
                }
                showDeleteDialog = false
            },
            onDismiss = { showDeleteDialog = false }
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TransactionTypeSelector(selectedType: TransactionType, onSelect: (TransactionType) -> Unit) {
    SingleChoiceSegmentedButtonRow(modifier = Modifier.fillMaxWidth()) {
        SegmentedButton(
            selected = selectedType == TransactionType.EXPENSE,
            onClick = { onSelect(TransactionType.EXPENSE) },
            shape = SegmentedButtonDefaults.itemShape(index = 0, count = 2),
            colors = SegmentedButtonDefaults.colors(
                activeContainerColor = DangerRed.copy(alpha = 0.12f),
                activeContentColor = DangerRed,
                activeBorderColor = DangerRed
            )
        ) {
            Text("Pengeluaran", fontWeight = FontWeight.SemiBold)
        }
        SegmentedButton(
            selected = selectedType == TransactionType.INCOME,
            onClick = { onSelect(TransactionType.INCOME) },
            shape = SegmentedButtonDefaults.itemShape(index = 1, count = 2),
            colors = SegmentedButtonDefaults.colors(
                activeContainerColor = SuccessGreen.copy(alpha = 0.12f),
                activeContentColor = SuccessGreen,
                activeBorderColor = SuccessGreen
            )
        ) {
            Text("Pemasukan", fontWeight = FontWeight.SemiBold)
        }
    }
}

@Composable
fun AmountInputField(amount: String, onValueChange: (String) -> Unit) {
    OutlinedTextField(
        value = amount,
        onValueChange = onValueChange,
        label = { Text("Jumlah") },
        leadingIcon = {
            Text(
                "Rp",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary
            )
        },
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        textStyle = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold),
        colors = OutlinedTextFieldDefaults.colors(
            focusedBorderColor = MaterialTheme.colorScheme.primary,
            unfocusedBorderColor = MaterialTheme.colorScheme.outline
        ),
        singleLine = true
    )
}

@Composable
fun CategorySelectorBlock(selectedCategory: Category?, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() },
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                if (selectedCategory != null) {
                    Box(
                        modifier = Modifier
                            .size(40.dp)
                            .background(
                                MaterialTheme.colorScheme.primaryContainer,
                                RoundedCornerShape(12.dp)
                            ),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = CategoryIconMapping.getIconByName(selectedCategory.icon),
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(20.dp)
                        )
                    }
                    Spacer(modifier = Modifier.width(12.dp))
                }
                Column {
                    Text(
                        text = "Kategori",
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Text(
                        text = selectedCategory?.name ?: "Pilih Kategori",
                        style = MaterialTheme.typography.bodyLarge,
                        fontWeight = if (selectedCategory != null) FontWeight.SemiBold else FontWeight.Normal,
                        color = if (selectedCategory != null)
                            MaterialTheme.colorScheme.onSurface
                        else
                            MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
            Icon(
                imageVector = Icons.Default.ArrowDropDown,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
fun DatePickerBlock(date: Date, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() },
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column {
                Text(
                    text = "Tanggal",
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Text(
                    text = SimpleDateFormat("dd MMMM yyyy", Locale.forLanguageTag("id")).format(date),
                    style = MaterialTheme.typography.bodyLarge,
                    fontWeight = FontWeight.SemiBold
                )
            }
            Icon(
                imageVector = Icons.Default.DateRange,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.primary
            )
        }
    }
}

@Composable
fun NoteInputField(note: String, onValueChange: (String) -> Unit) {
    OutlinedTextField(
        value = note,
        onValueChange = onValueChange,
        label = { Text("Catatan (Opsional)") },
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        maxLines = 3,
        colors = OutlinedTextFieldDefaults.colors(
            focusedBorderColor = MaterialTheme.colorScheme.primary,
            unfocusedBorderColor = MaterialTheme.colorScheme.outline
        )
    )
}

@Composable
fun SaveButton(isEditMode: Boolean, isFormValid: Boolean, onClick: () -> Unit) {
    Button(
        onClick = onClick,
        modifier = Modifier
            .fillMaxWidth()
            .height(56.dp),
        shape = RoundedCornerShape(16.dp),
        enabled = isFormValid,
        colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary)
    ) {
        Text(
            text = if (isEditMode) "Simpan Perubahan" else "Simpan Transaksi",
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold
        )
    }
}

@Composable
fun DeleteButton(onClick: () -> Unit) {
    OutlinedButton(
        onClick = onClick,
        modifier = Modifier
            .fillMaxWidth()
            .height(56.dp),
        shape = RoundedCornerShape(16.dp),
        colors = ButtonDefaults.outlinedButtonColors(contentColor = DangerRed),
        border = ButtonDefaults.outlinedButtonBorder(enabled = true).copy(
            brush = androidx.compose.ui.graphics.SolidColor(DangerRed.copy(alpha = 0.5f))
        )
    ) {
        Icon(
            Icons.Rounded.Delete,
            contentDescription = null,
            modifier = Modifier.size(20.dp)
        )
        Spacer(modifier = Modifier.width(8.dp))
        Text(
            text = "Hapus Transaksi",
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.SemiBold
        )
    }
}

@Composable
fun AddEditHeader(isEditMode: Boolean, onNavigateBack: () -> Unit) {
    Row(
        modifier = Modifier.fillMaxWidth().padding(horizontal = 4.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        IconButton(onClick = onNavigateBack) {
            Icon(
                Icons.AutoMirrored.Filled.ArrowBack,
                contentDescription = "Kembali",
                tint = MaterialTheme.colorScheme.onBackground
            )
        }
        Spacer(modifier = Modifier.width(8.dp))
        Column {
            Text(
                text = "Transaksi",
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.7f)
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = if (isEditMode) "Edit Transaksi" else "Tambah Transaksi",
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onBackground
            )
        }
    }
}
