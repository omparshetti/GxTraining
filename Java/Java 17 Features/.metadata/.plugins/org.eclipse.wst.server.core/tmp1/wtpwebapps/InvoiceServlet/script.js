
function addInvoice() {

    const description = document.getElementById("description").value;
    const amount = document.getElementById("amount").value;
    const status = document.getElementById("status").value;

    if (!description || !amount || !status) {
        alert("Please fill out all fields!");
        return;
    }

    const newRow = document.createElement("tr");
    newRow.innerHTML = `
        <td>${description}</td>
        <td>${amount}</td>
        <td>${status}</td>
        <td>
            ${status === "Pending" ? `
                <button class="pay-btn" onclick="payInvoice(this)">Pay</button>
                <button class="delete-btn" onclick="deleteInvoice(this)">Delete</button>
            ` : ''}
        </td>
    `;


    if (status === "Pending") {
        document.getElementById("pendingTable").querySelector("tbody").appendChild(newRow);
    } else {
        document.getElementById("paidTable").querySelector("tbody").appendChild(newRow);
    }

    document.getElementById("invoiceForm").reset();
}

function deleteInvoice(button) {
    const row = button.parentElement.parentElement;
    row.remove();
}

function payInvoice(button) {
    const row = button.parentElement.parentElement;

    document.getElementById("paidTable").querySelector("tbody").appendChild(row);
    
//    row.deleteCell(3);

     window.location.href = "payPage.html";
}
