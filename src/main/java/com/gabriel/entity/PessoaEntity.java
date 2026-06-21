package com.gabriel.entity;

import lombok.*;

@Builder
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class PessoaEntity {
    @Getter
    private String nome;
    @Getter
    private String cpf;
    @Getter
    private String email;
    @Getter @Setter
    private String senha;

}
