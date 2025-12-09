$(document).ready(function() {
loadReservations();

$("#reservationForm").submit(function(event) {
event.preventDefault();
const id = $("#reservationId").val();
if (id) {
updateGuest(id);
} else {
addGuest();
}
});
});

function loadReservation() {
$.getJSON("/reservas", function(data) {
$("#reservationTableBody").empty();
data.forEach((reservation) => {
$("#reservationTableBody").append(
`<tr>
<td>${reservation.hospede.name}</td>
<td>${reservation.quarto.num}</td>
<td>${reservation.chechInData}</td>
<td>${reservation.checkOutData}</td>
<td>
<button class="btn btn-sm btn-warning" onclick="showEditReservationForm(${reservation.id})">Edit</button>
<button class="btn btn-sm btn-danger" onclick="deleteReservation(${reservation.id})">Delete</button>
</td>
</tr>`
);
});
});
}
function carregarHospedes() {
$.ajax({
url: "/hospede",
type: "GET",
success: function (data) {
var reservationGuest = $("#reservationGuest");
reservationGuest.empty();
data.forEach(function (hospede) {
var option = "<option value='" + hospede.id + "'>" + hospede.name + "</option>";
reservationGuest.append(option);
});
},
error: function (error) {
console.log("Erro ao carregar hóspedes:", error);
}
});
}
function carregarQuartos() {
$.ajax({
url: "/quarto",
type: "GET",
success: function (data) {
var reservationRoom = $("#reservationRoom");
reservationRoom.empty();
data.forEach(function (quarto) {
var option = "<option value='" + quarto.id + "'>" + quarto.num + "</option>";
reservationRoom.append(option);
});
},
error: function (error) {
console.log("Erro ao carregar quartos:", error);
}
});
}


function showAddGuestForm() {
$("#formTitle").text("Add Reserva");
$("#reservationtId").val("");
$("#reservationGuest").val("");
$("#reservationRoom").val("");
$("#reservationCheckIn").val("");
$("#reservationCheckOut").val("");
$("#reservationFormModal").show();
// Carregar hóspedes e quartos quando o formulário for exibido
carregarHospedes();
carregarQuartos();
}

function loadReservationForEdit(id) {
$.getJSON(`/reserva/${id}`, function(reservation) {
showEditReservationForm(
reservation.id,
reservation.hospede.id,
reservation.quarto.id,
reservation.checkInData,
reservation.checkOutData
);
});
}


function showEditGuestForm(id, guestId, roomId, checkInDate, checkOutDate) {
$("#formTitle").text("Edit Reserva");
$("#reservationtId").val(id);
$("#reservationGuest").val(guestId);
$("#reservationRoom").val(roomId);
$("#reservationCheckIn").val(checkInDate);
$("#reservationCheckOut").val(checkOutDate);
$("#reservationFormModal").show();
}

function closeReservationtForm() {
$("#reservationFormModal").hide();
}
function addReservation() {
const reservation = {
hospede: $("#reservationGuest").val(),
quarto: $("#reservationRoom").val(),
checkInData: $("#reservationCheckIn").val(),
checkOutData: $("#reservationCheckOut").val(),
};
$.ajax({
url: "/quarto",
type: "POST",
contentType: "application/json",
data: JSON.stringify(reservation),
success: function() {
closeReservationForm();
loadReservation();
},
});
}

function updateReservation(id) {
const reservation = {
hospede: {id :$("#reservationGuest").val()},
quarto: {id: $("#reservationRoom").val()},
checkInData: $("#reservationCheckIn").val(),
checkOutData: $("#reservationCheckOut").val(),
};
$.ajax({
url: `/reserva/${id}`,
type: "PUT",
contentType: "application/json",
data: JSON.stringify(reservation),
success: function() {
closeReservationForm();
loadReservation();
},
});
}

function deleteReservation(id) {
if (confirm("Realmente vai deletar?")) {
$.ajax({
url: `/reserva/${id}`,
type: "DELETE",
success: function() {
loadReservation();
},
});
}
}
