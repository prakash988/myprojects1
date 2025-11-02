#create dump
FROM postgres:15 AS dumper

#input
ARG DB_USER=postgres
ARG DB_PASS=postgres
ARG DB_HOST=localhost
ARG DB_PORT=5432
ARG DB_NAME=postgres

#dump
ENV PGPASSWORD=$DB_PASS
RUN /usr/bin/pg_dump -h $DB_HOST -p $DB_PORT -d $DB_NAME -U $DB_USER --format=plain --no-owner -f /home/db_dump.sql
# dump build stage
FROM postgres:15 AS initializer

COPY --from=dumper /home/db_dump.sql /docker-entrypoint-initdb.d/

RUN ["sed", "-i", "s/exec \"$@\"/echo \"skipping...\"/", "/usr/local/bin/docker-entrypoint.sh"]

ENV POSTGRES_USER=postgres
ENV POSTGRES_PASSWORD=postgres
ENV PGDATA=/data

RUN ["/usr/local/bin/docker-entrypoint.sh", "postgres"]

# final build stage
FROM postgres:15

COPY --from=initializer /data $PGDATA