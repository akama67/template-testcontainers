-- Flyway migration: create table for TransactionEntity
-- Note: table name is a reserved keyword; use quoted identifier
create table if not exists "payment" (
    id bigserial primary key,
    message_reference_number varchar(255),
    status varchar(255)
);
