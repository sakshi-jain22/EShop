create table product (
                         id bigserial primary key,
                         name varchar(200) not null,
                         price numeric(10,2) not null,
                         stock int not null check (stock >= 0)
);

create table orders (
                        id bigserial primary key,
                        idempotency_key varchar(100) not null unique,
                        status varchar(20) not null,
                        created_at timestamptz not null default now()
);

create table order_item (
                            id bigserial primary key,
                            order_id bigint not null references orders(id),
                            product_id bigint not null references product(id),
                            quantity int not null check (quantity > 0)
);