/**
 * Payslip Frontend - JavaScript
 * Handles form submission and API calls to Payslip Service
 */

const PAYSLIP_API_URL = 'http://localhost:8083/payslip';

// Search form elements
const payslipForm = document.getElementById('payslipForm');
const employeeIdInput = document.getElementById('employeeId');
const monthInput = document.getElementById('month');
const resultSection = document.getElementById('resultSection');
const payslipCard = document.getElementById('payslipCard');
const errorMessage = document.getElementById('errorMessage');
const loadingSpinner = document.getElementById('loadingSpinner');
const buttonText = document.getElementById('buttonText');
const submitButton = payslipForm.querySelector('button[type="submit"]');

// Add form elements
const addPayslipForm = document.getElementById('addPayslipForm');
const saveMessage = document.getElementById('saveMessage');
const saveLoadingSpinner = document.getElementById('saveLoadingSpinner');
const saveButtonText = document.getElementById('saveButtonText');
const saveButton = addPayslipForm.querySelector('button[type="submit"]');

/**
 * Format currency to USD format
 */
function formatCurrency(value) {
    if (value === null || value === undefined || Number.isNaN(value)) {
        return '-';
    }
    return new Intl.NumberFormat('en-US', {
        style: 'currency',
        currency: 'USD',
        minimumFractionDigits: 2,
        maximumFractionDigits: 2
    }).format(value);
}

/**
 * Format date and time
 */
function formatDateTime(date) {
    return new Intl.DateTimeFormat('en-US', {
        year: 'numeric',
        month: 'long',
        day: 'numeric',
        hour: '2-digit',
        minute: '2-digit'
    }).format(date);
}

/**
 * Show loading state
 */
function setLoading(isLoading) {
    submitButton.disabled = isLoading;
    if (isLoading) {
        loadingSpinner.classList.remove('hidden');
        buttonText.textContent = 'Generating...';
    } else {
        loadingSpinner.classList.add('hidden');
        buttonText.textContent = 'Generate Payslip';
    }
}

function setSaveLoading(isLoading) {
    saveButton.disabled = isLoading;
    if (isLoading) {
        saveLoadingSpinner.classList.remove('hidden');
        saveButtonText.textContent = 'Saving...';
    } else {
        saveLoadingSpinner.classList.add('hidden');
        saveButtonText.textContent = 'Save Payslip';
    }
}

/**
 * Show error message
 */
function showError(message) {
    errorMessage.textContent = message;
    errorMessage.classList.remove('hidden');
    payslipCard.classList.add('hidden');
    resultSection.classList.remove('hidden');
    window.scrollTo(0, document.querySelector('.form-section').offsetTop);
}

function showSaveMessage(message, isError = false) {
    saveMessage.textContent = message;
    saveMessage.classList.toggle('error-style', isError);
    saveMessage.classList.remove('hidden');
}

/**
 * Hide error message
 */
function hideError() {
    errorMessage.classList.add('hidden');
}

function hideSaveMessage() {
    saveMessage.classList.add('hidden');
    saveMessage.classList.remove('error-style');
}

/**
 * Display payslip data
 */
function displayPayslip(payslip) {
    document.getElementById('displayEmployeeId').textContent = payslip.employeeId || '-';
    document.getElementById('displayEmployeeName').textContent = payslip.employeeName || '-';
    document.getElementById('displayMonth').textContent = payslip.month || '-';
    document.getElementById('displayBaseSalary').textContent = formatCurrency(payslip.baseSalary);
    document.getElementById('displayDaysAttended').textContent = payslip.daysAttended ?? '-';
    document.getElementById('displayCalculatedSalary').textContent = formatCurrency(payslip.calculatedSalary);
    document.getElementById('generatedTime').textContent = formatDateTime(new Date());

    hideError();
    payslipCard.classList.remove('hidden');
    resultSection.classList.remove('hidden');

    window.scrollTo(0, resultSection.offsetTop - 100);
}

/**
 * Close payslip display
 */
function closePayslip() {
    resultSection.classList.add('hidden');
    payslipForm.reset();
    employeeIdInput.focus();
}

/**
 * Handle search form submission
 */
async function handleFormSubmit(event) {
    event.preventDefault();

    const employeeId = employeeIdInput.value.trim();
    const month = monthInput.value.trim();

    if (!employeeId) {
        showError('Please enter an Employee ID');
        return;
    }

    if (!month) {
        showError('Please select a Month');
        return;
    }

    setLoading(true);
    hideError();

    try {
        const apiUrl = `${PAYSLIP_API_URL}?employeeId=${encodeURIComponent(employeeId)}&month=${encodeURIComponent(month)}`;
        const response = await fetch(apiUrl);

        if (response.ok) {
            const payslip = await response.json();
            displayPayslip(payslip);
        } else if (response.status === 404) {
            showError(
                `Payslip not found. Please check that:\n` +
                `- Employee ID "${employeeId}" exists in the system\n` +
                `- Attendance record for "${month}" exists\n\n` +
                `Tip: Try Employee ID "1" with Month "May"`
            );
        } else if (response.status === 500) {
            showError(
                'Internal Server Error (500)\n\n' +
                'The backend service encountered an error. Please try again later.\n' +
                'Make sure Employee Service (8081) and Attendance Service (8082) are running.'
            );
        } else {
            showError(
                `Error (${response.status}): Unable to generate payslip\n\n` +
                'Please check that all services are running:\n' +
                '- Payslip Service: http://localhost:8083\n' +
                '- Employee Service: http://localhost:8081\n' +
                '- Attendance Service: http://localhost:8082'
            );
        }
    } catch (error) {
        showError(
            'Connection Error\n\n' +
            'Unable to connect to the Payslip Service.\n\n' +
            'Please make sure:\n' +
            '- Payslip Service is running on port 8083\n' +
            '- Employee Service is running on port 8081\n' +
            '- Attendance Service is running on port 8082\n' +
            '- Your backend services are accessible\n\n' +
            `Error: ${error.message}`
        );
    } finally {
        setLoading(false);
    }
}

async function handleAddPayslipSubmit(event) {
    event.preventDefault();
    hideSaveMessage();

    const formData = new FormData(addPayslipForm);
    const calculatedSalaryValue = formData.get('calculatedSalary');
    const payslip = {
        employeeId: formData.get('employeeId').trim(),
        employeeName: formData.get('employeeName').trim(),
        month: formData.get('month'),
        baseSalary: Number(formData.get('baseSalary')),
        daysAttended: Number(formData.get('daysAttended')),
        calculatedSalary: calculatedSalaryValue ? Number(calculatedSalaryValue) : null
    };

    if (!payslip.employeeId || !payslip.employeeName || !payslip.month) {
        showSaveMessage('Please fill all required payslip fields.', true);
        return;
    }

    if (payslip.baseSalary < 0 || payslip.daysAttended < 0 || payslip.daysAttended > 31) {
        showSaveMessage('Base salary must be positive and days attended must be between 0 and 31.', true);
        return;
    }

    setSaveLoading(true);

    try {
        const response = await fetch(PAYSLIP_API_URL, {
            method: 'POST',
            headers: {
                'Content-Type': 'application/json'
            },
            body: JSON.stringify(payslip)
        });

        if (!response.ok) {
            throw new Error(`Service returned ${response.status}`);
        }

        const savedPayslip = await response.json();
        showSaveMessage(`Payslip saved for ${savedPayslip.employeeName} (${savedPayslip.month}).`);
        displayPayslip(savedPayslip);
        employeeIdInput.value = savedPayslip.employeeId;
        monthInput.value = savedPayslip.month;
        addPayslipForm.reset();
    } catch (error) {
        showSaveMessage(`Unable to save payslip. ${error.message}`, true);
    } finally {
        setSaveLoading(false);
    }
}

/**
 * Initialize event listeners
 */
function initializeEventListeners() {
    payslipForm.addEventListener('submit', handleFormSubmit);
    addPayslipForm.addEventListener('submit', handleAddPayslipSubmit);

    employeeIdInput.focus();
}

/**
 * Initialize the application
 */
function initializeApp() {
    console.log('Initializing Payslip Frontend...');
    console.log('Payslip API URL:', PAYSLIP_API_URL);
    initializeEventListeners();
}

if (document.readyState === 'loading') {
    document.addEventListener('DOMContentLoaded', initializeApp);
} else {
    initializeApp();
}
