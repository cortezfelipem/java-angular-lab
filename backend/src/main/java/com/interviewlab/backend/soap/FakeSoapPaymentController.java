package com.interviewlab.backend.soap;

import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/soap")
public class FakeSoapPaymentController {

    // Este endpoint e "SOAP fake" para estudo: ele recebe e devolve XML no formato de Envelope.
    // SOAP real normalmente nasce de contrato WSDL/XSD e e comum em sistemas legados/corporativos.
    // Compare com os controllers REST em controller/: REST fala em recursos; SOAP fala em operacoes XML.
    @PostMapping(value = "/payment-status", consumes = MediaType.TEXT_XML_VALUE, produces = MediaType.TEXT_XML_VALUE)
    public String paymentStatus(@RequestBody String soapEnvelope) {
        // Exemplo fake e propositalmente simples: SOAP trafega XML envelopado.
        // Em projetos reais voce usaria WSDL, XSD e endpoints do Spring Web Services.
        String orderId = soapEnvelope.contains("<orderId>") ? soapEnvelope.replaceAll("(?s).*<orderId>(.*?)</orderId>.*", "$1") : "unknown";
        return """
                <soap:Envelope xmlns:soap="http://schemas.xmlsoap.org/soap/envelope/">
                  <soap:Body>
                    <PaymentStatusResponse>
                      <orderId>%s</orderId>
                      <status>APPROVED</status>
                    </PaymentStatusResponse>
                  </soap:Body>
                </soap:Envelope>
                """.formatted(orderId);
    }
}
