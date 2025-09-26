package com.academiadedesenvolvedores.project_street_wear.mercadopago;
import com.academiadedesenvolvedores.project_street_wear.enums.PedidoStatus;
import com.academiadedesenvolvedores.project_street_wear.excetions.NotFoundException;
import com.academiadedesenvolvedores.project_street_wear.pedido.PedidoRespository;
import com.academiadedesenvolvedores.project_street_wear.pedido.entitys.Pedido;
import com.mercadopago.MercadoPagoConfig;
import com.mercadopago.client.payment.PaymentClient;
import com.mercadopago.client.preference.PreferenceBackUrlsRequest;
import com.mercadopago.client.preference.PreferenceClient;
import com.mercadopago.client.preference.PreferenceItemRequest;
import com.mercadopago.client.preference.PreferenceRequest;
import com.mercadopago.exceptions.MPApiException;
import com.mercadopago.exceptions.MPException;
import com.mercadopago.resources.payment.Payment;
import com.mercadopago.resources.preference.Preference;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Map;

@Service
public class MercadoPagoService {

    @Autowired
    private PedidoRespository respository;

    public Preference create(Integer pedido_id ,List<PreferenceItemRequest> items) {
        try {
            PreferenceBackUrlsRequest backUrls =
                    PreferenceBackUrlsRequest.builder()
                            .success("https://catapultic-jericho-supermarvelous.ngrok-free.app")
                            .pending("https://catapultic-jericho-supermarvelous.ngrok-free.app")
                            .failure("https://catapultic-jericho-supermarvelous.ngrok-free.app")
                            .build();
            PreferenceRequest preferenceRequest = PreferenceRequest.builder()
                    .externalReference(pedido_id.toString())
                    .backUrls(backUrls)
                    .autoReturn("approved")
                    .notificationUrl("https://catapultic-jericho-supermarvelous.ngrok-free.app/mercadopago/")
                    .items(items).build();
            PreferenceClient client = new PreferenceClient();
            Preference preference = client.create(preferenceRequest);
            return preference;
        } catch (MPApiException ex) {
            System.out.println("Status Code: " + ex.getApiResponse().getStatusCode());
            System.out.println("Content: " + ex.getApiResponse().getContent());
            throw new RuntimeException(ex);
        } catch (MPException ex) {
            ex.printStackTrace();
            throw new RuntimeException(ex);
        }
    }

    public void webhook(Object body){
        if (!(body instanceof Map<?,?> map))
            throw new NotFoundException("Webhook inválido.");

        Object dataObjeto = map.get("data");
        if(!(dataObjeto instanceof Map<?,?> data))
            throw new NotFoundException("Data inválido ou nulo.");

        Object pagamentoObjeto = data.get("id");
                if(pagamentoObjeto == null)
                    throw new NotFoundException("Id do pagamento não encontrado.");
                String pagamentoId = pagamentoObjeto.toString();
        Payment payment = this.buscarPagamento(Long.valueOf(pagamentoId));
        Pedido pedido = respository.findById(Integer.valueOf(payment.getExternalReference()))
                .orElseThrow(() -> new NotFoundException(
                        "Pedido nao encontrado."
                ));

        switch (payment.getStatus()){
            case "approved":
                pedido.setStatus(PedidoStatus.PAGO);
                pedido.setPagamentId(payment.getId().toString());
                break;
            case "prending":
                pedido.setStatus(PedidoStatus.AGUARDANDO);
                pedido.setPagamentId(payment.getId().toString());
                break;
            case "rejected":
                pedido.setStatus(PedidoStatus.CANCELADO);
                pedido.setPagamentId(payment.getId().toString());
                break;
            default:
                pedido.setStatus(PedidoStatus.AGUARDANDO);
        }
        respository.save(pedido);
    }
    public Payment buscarPagamento(Long pagamentoId){
        try {
            PaymentClient paymentClient = new PaymentClient();
            Payment payment = paymentClient.get(pagamentoId);
            return payment;
        } catch (Exception e) {
            throw new RuntimeException("Erro ao buscar pagamento: " + pagamentoId, e);
        }
    }
}
