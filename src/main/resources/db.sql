-- we don't know how to generate root <with-no-name> (class Root) :(

comment on database postgres is 'default administrative connection database';

create table account
(
    id    integer generated always as identity
        constraint id
            primary key,
    name  varchar,
    value integer
);

alter table account
    owner to postgres;

create table spend
(
    id         integer generated always as identity
        constraint spend_pk
            primary key,
    account_id integer
        constraint account_id_fk
            references account,
    category   varchar,
    description   varchar,
    spend      integer
);

alter table spend
    owner to postgres;

