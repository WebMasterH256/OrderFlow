CREATE TABLE produto (
                         id              BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
                         sku             VARCHAR(40)  NOT NULL UNIQUE,
                         nome            VARCHAR(120) NOT NULL,
                         preco_centavos  BIGINT       NOT NULL CHECK (preco_centavos > 0),
                         ativo           BOOLEAN      NOT NULL DEFAULT TRUE,
                         criado_em       TIMESTAMPTZ  NOT NULL DEFAULT now()
);

CREATE TABLE estoque (
                         produto_id  BIGINT PRIMARY KEY REFERENCES produto(id),
                         quantidade  INT    NOT NULL CHECK (quantidade >= 0),
                         versao      BIGINT NOT NULL DEFAULT 0
);

CREATE TABLE pedido (
                        id               UUID PRIMARY KEY,
                        status           VARCHAR(20) NOT NULL
                            CHECK (status IN ('CRIADO','RESERVADO','PAGO','ENVIADO','CANCELADO')),
                        total_centavos   BIGINT      NOT NULL CHECK (total_centavos >= 0),
                        criado_em        TIMESTAMPTZ NOT NULL DEFAULT now(),
                        atualizado_em    TIMESTAMPTZ NOT NULL DEFAULT now(),
                        versao           BIGINT      NOT NULL DEFAULT 0
);

CREATE TABLE item_pedido (
                             id                       BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
                             pedido_id                UUID   NOT NULL REFERENCES pedido(id),
                             produto_id               BIGINT NOT NULL REFERENCES produto(id),
                             quantidade               INT    NOT NULL CHECK (quantidade > 0),
                             preco_unitario_centavos  BIGINT NOT NULL CHECK (preco_unitario_centavos > 0)
);