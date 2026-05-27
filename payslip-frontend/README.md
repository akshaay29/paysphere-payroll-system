# Payslip Frontend

A modern, single-page web application for generating and viewing employee payslips.

## Overview

This frontend application provides a clean, user-friendly interface to query the Payslip Orchestrator Service. It displays employee payslip details fetched from the backend microservices.

## Features

- **Input Form**: Employee ID and Month selection
- **Real-time Validation**: Form input validation before API calls
- **Loading States**: Visual feedback during API requests
- **Responsive Design**: Works on desktop, tablet, and mobile devices
- **Error Handling**: User-friendly error messages for 404 and 500 errors
- **Payslip Display**: Clean card layout showing all payslip details
- **Currency Formatting**: Automatic USD currency formatting
- **Sample Data**: Quick reference guide for testing

## Project Structure

```
payslip-frontend/
├── package.json           # Node.js dependencies
├── server.js             # Express.js server
├── public/
│   ├── index.html        # Main HTML page
│   ├── styles.css        # CSS styling
│   └── script.js         # JavaScript functionality
└── README.md             # This file
```

## Running the Application

### Prerequisites
- Node.js 14.0 or higher
- npm (comes with Node.js)

### Install Dependencies

```bash
cd payslip-frontend
npm install
```

### Start the Server

```bash
npm start
```

The application will be available at `http://localhost:3000`

## How to Use

1. **Enter Employee ID**: Input a numeric employee ID (e.g., 1, 2, 3)
2. **Select Month**: Choose a month from the dropdown
3. **Click Generate Payslip**: Submit the form
4. **View Results**: The payslip details will appear below

### Sample Data

The backend is pre-seeded with sample employees and attendance records:

| Employee ID | Name | Base Salary | Available Months |
|-------------|------|-------------|-----------------|
| 1 | John Doe | $75,000 | May, June |
| 2 | Jane Smith | $65,000 | May, June |
| 3 | Bob Johnson | $70,000 | May, June |
| 4 | Alice Williams | $60,000 | May |
| 5 | Charlie Brown | $72,000 | May |

Try: **Employee ID = 1**, **Month = May**

## API Integration

The frontend communicates with the **Payslip Service** API:

```
GET http://localhost:8083/payslip?employeeId={ID}&month={MONTH}
```

### Expected Response

```json
{
  "employeeId": "1",
  "employeeName": "John Doe",
  "baseSalary": 75000.0,
  "month": "May",
  "daysAttended": 25,
  "calculatedSalary": 62500.0
}
```

## Error Handling

### 404 Not Found
Displayed when:
- Employee ID doesn't exist
- Attendance record for the month doesn't exist

**Message**: Suggests checking employee ID and month, provides sample data

### 500 Internal Server Error
Displayed when:
- Backend service encounters an error
- One of the dependent services (Employee or Attendance) is unavailable

**Message**: Instructs user to check that all services are running

### Connection Error
Displayed when:
- Payslip Service is not running
- Network connectivity issue

**Message**: Provides instructions to start all required services

## Features

### Form Section
- **Employee ID Input**: Text field for numeric employee IDs
- **Month Dropdown**: Select from all 12 months
- **Generate Button**: Submit form with loading animation

### Payslip Display
- **Card Layout**: Clean presentation of payslip data
- **Info Grid**: Responsive grid layout for all fields
- **Currency Formatting**: Automatic USD formatting with $ symbol
- **Highlight**: Net Salary field highlighted for emphasis
- **Timestamp**: Shows when the payslip was generated
- **Close Button**: Easy way to close and start a new search

### Sample Data Reference
- Quick reference showing available test data
- Employee names and base salaries
- Available months for each employee

## Styling

### Design System
- **Primary Color**: Blue (#2563eb)
- **Secondary Color**: Green (#10b981)
- **Danger Color**: Red (#ef4444)
- **Modern UI**: Card-based layout with smooth animations

### Responsive Breakpoints
- **Mobile**: < 480px
- **Tablet**: 480px - 768px
- **Desktop**: > 768px

### Animations
- Smooth slide-in animation for payslip card
- Loading spinner animation
- Hover effects on interactive elements
- Smooth scroll behavior

## Technologies Used

- **Express.js**: Lightweight Node.js web framework
- **HTML5**: Semantic markup
- **CSS3**: Modern styling with CSS Grid and Flexbox
- **Vanilla JavaScript**: No framework dependencies (lightweight)
- **Fetch API**: Modern AJAX alternative

## Browser Compatibility

- Chrome/Edge 60+
- Firefox 55+
- Safari 12+
- Mobile browsers (iOS Safari, Chrome Mobile)

## CORS Integration

The frontend on port 3000 communicates with backend services that have CORS enabled for port 3000:
- Payslip Service (port 8083)
- Employee Service (port 8081)
- Attendance Service (port 8082)

## Performance Optimizations

- Lightweight: No heavy frameworks or dependencies
- Fast Loading: Minimal CSS and JavaScript
- Responsive: CSS Grid and Flexbox for efficient layouts
- Accessible: Semantic HTML and ARIA labels

## Development

### Console Logging
The application logs API calls and responses to the browser console for debugging:
```javascript
console.log('Fetching payslip from:', apiUrl);
console.log('Payslip retrieved successfully:', payslip);
```

### Error Debugging
Check the browser console (F12) for detailed error messages and API responses.

## Future Enhancements

- Add date range filtering
- Implement payslip PDF download
- Add payslip history and archive
- Implement user authentication
- Add batch payslip generation
- Export payslips to CSV
- Add charts for salary trends
- Implement dark mode
- Add employee search with autocomplete
- Add print-friendly payslip layout

## Troubleshooting

### "Connection Error" Message
1. Verify all backend services are running:
   - Employee Service on port 8081
   - Attendance Service on port 8082
   - Payslip Service on port 8083
2. Check network connectivity
3. Clear browser cache and refresh

### "Payslip not found" Message
1. Verify employee ID exists in Employee Service
2. Verify attendance record exists for the selected month
3. Use sample data: Employee ID "1", Month "May"

### Form Not Submitting
1. Check browser console for JavaScript errors
2. Ensure both fields are filled
3. Try refreshing the page

## License

MIT License - Feel free to use and modify

## Support

For issues or questions, please check:
1. Browser console (F12) for error details
2. Backend service logs
3. Network tab in browser DevTools
