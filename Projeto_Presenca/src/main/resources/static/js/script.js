    function adicionarPresenca(){
      const presenca = {
        nome: $('#nomePresenca').val(),
        cargo:$('#cargoPresenca').val(),
		empresa:$('#empresaPresenca').val()
      };
      $.ajax({
        url:'/presenca/',
        type: 'POST',   
        contentType:'application/json',
        data: JSON.stringify(presenca),
        success:function () {
            $('#formPresenca')[0].reset();
            carregarPresenca ();
        }
      })
    }
function carregarPresenca(){
    $.ajax({
        url:'/presenca/',
        type:'GET',
        success: function (presenca) {
            let lista = '';
            presenca.forEach(presencas => {
                lista += `
				<li class="list-group-item d-flex justify-content-between aling-items-start">
            <strong id="nome-${presencas.id}">${presencas.nome}</strong><br>
             <small id="descricao-${presencas.id}">${presencas.cargo}</small>
		  <small id="descricao-${presencas.id}">${presencas.empresa}</small>
		  </div>
		  <div>
		  <button class="btn btn-sm btn-warning me-2" onclick="prepararEdicao(${presencas.id})">Editar</button>
		  <button class="btn btn-sm btn-danger" onclick="excluirPresenca(${presencas.id})">Excluir</button>
		  </div>
		  </li>`;
            });
            $('#listaPresenca').html(lista);
        }
       
    });
    
}
 //carregar a lista ao iniciar
 $(document).ready(function(){
    carregarPresenca();
 });
 function excluirPresenca(id){
 if(confirm("Tem certeza que deseja excluir esta presença?")){
 	$.ajax({
 		url:`/presenca/${id}`,
 		type: 'DELETE',
 		success:function(){
 		carregarPresenca();
 		}
 	});
 	
 }
 }
  let idEditando = null;
  function prepararEdicao(id){
 	const nome = $(`#nome-${id}`).text();
 	const cargo = $(`#cargo-${id}`).text();
	const empresa = $(`#empresa-${id}`).text();

 	$('#nomeEdicao').val(nome);
 	$('#cargoEdicao').val(cargo);
	$('#empresaEdicao').val(empresa);

 	idEditando = id;
 	
 	const modal = new bootstrap.Modal(document.getElementById('modalEdicao'));
 	modal.show();
 	}
 	function atualizarPresenca(){
 		const presencaAtualizada={
 			nome:$('#nomeEdicao').val(),
 			cargo:$('#cargoEdicao').val(),
			empresa:$('#empresaEdicao').val()

 			};
 			$.ajax({
 				 url:`/presenca/${idEditando}`,
 				type:'PUT',
 				contentType:'application/json',
 				data:JSON.stringify(presencaAtualizada),
 				success:function(){
 					carregarPresenca();
 					idEditando=null;
 					
 					//Fechar p modal após a edição
 					const modal= bootstrap.Modal.getInstance(document.getElementById('modalEdicao'));
 					modal.hide();
 				}
 		});
 		
 	}
 	
 	
  
