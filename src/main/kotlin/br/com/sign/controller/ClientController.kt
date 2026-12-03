package br.com.sign.controller

import br.com.sign.constants.CLIENT_BASE_PATH
import br.com.sign.dto.ClientDTO
import br.com.sign.form.ClientForm
import br.com.sign.model.Client
import br.com.sign.service.ClientService
import org.springframework.http.ResponseEntity
import org.springframework.security.core.annotation.AuthenticationPrincipal
import org.springframework.web.bind.annotation.*
import javax.validation.Valid

@RestController
@RequestMapping(CLIENT_BASE_PATH)
class ClientController(val service: ClientService) {

    @PutMapping("/me")
    fun updateMyProfile(
        @RequestBody @Valid form: ClientForm,
        @AuthenticationPrincipal client: Client
    ): ClientDTO = service.updateProfile(client.id, form)

    @DeleteMapping("/me")
    fun deleteMyAccount(@AuthenticationPrincipal client: Client): ResponseEntity<Void> {
        service.deleteClient(client.id)
        return ResponseEntity.noContent().build()
    }
}