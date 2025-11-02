ALTER PROCEDURE [dbo].[UP_GET_BLUELINK_DATA]
@idRegion AS INT,
@idDistrikt AS INT,
@idHaendler AS INT,
@statusDatum AS DATE,
@showOnlyDelivered AS BIT,
@isSum AS BIT

AS BEGIN

IF (@isSum = 1) -- FOR one sum row (portlet)
    BEGIN
        select
        sum(CAST(bf.IST_STUFE1_ZULASSUNG AS INT)) as zul1,
        sum(CAST(bf.IST_STUFE1_AKTIVIERUNG AS INT)) as akt1,
        sum(CAST(bf.IST_STUFE2_ZULASSUNG AS INT)) as zul2,
        sum(CAST(bf.IST_STUFE2_AKTIVIERUNG AS INT)) as akt2,
        sum(CAST(bf.IST_STUFE2_NICHTAKTIVIERT AS INT)) as nichtAkt2,

        sum(CAST(bf.IST_HDLZUL_KFZ_NICHTAKTIV AS INT)) as istHdlzulKfzNichtaktiv,
        sum(CAST(bf.IST_KUNZUL_KFZ_NICHTAKTIV AS INT)) as istKunzulKfzNichtaktiv,
        sum(CAST(bf.IST_KUNZUL_APP_NICHTAKTIV AS INT)) as istKunzulAppNichtaktiv

        from BLUELINK_FAHRZEUG bf
        where
        (@idHaendler is null OR bf.ID_haupt_HAENDLER = @idHaendler) -- @idHaendler
        and (@idDistrikt is null OR bf.ID_DISTRIKT = @idDistrikt) -- @idDistrikt
        and (@idRegion is null OR bf.ID_REGION = @idRegion) -- @idRegion
        and bf.status_datum = @statusDatum -- @statusDatum
        and (@showOnlyDelivered = 0 OR bf.LIEFERDATUM is not null)
    END
    ELSE -- for the list of haendlers
    BEGIN
        select
            bf.id_haupt_haendler as id_haupt_haendler,
            bf.ID_DISTRIKT as id_distrikt,
            bf.ID_REGION as id_region,

            bf.haupt_haendler_name as haupt_haendler_name,
            bf.haupt_haendler_nummer as haupt_haendler_nummer,
            bf.distrikt_code as distikt_code,
            bf.region_name as region_name,

            sum(CAST(bf.IST_STUFE1_ZULASSUNG AS INT)) as zul1,
            sum(CAST(bf.IST_STUFE1_AKTIVIERUNG AS INT)) as akt1,
            sum(CAST(bf.IST_STUFE2_ZULASSUNG AS INT)) as zul2,
            sum(CAST(bf.IST_STUFE2_AKTIVIERUNG AS INT)) as akt2,
            sum(CAST(bf.IST_STUFE2_NICHTAKTIVIERT AS INT)) as nichtAkt2,

            sum(CAST(bf.IST_HDLZUL_KFZ_NICHTAKTIV AS INT)) as istHdlzulKfzNichtaktiv,
            sum(CAST(bf.IST_KUNZUL_KFZ_NICHTAKTIV AS INT)) as istKunzulKfzNichtaktiv,
            sum(CAST(bf.IST_KUNZUL_APP_NICHTAKTIV AS INT)) as istKunzulAppNichtaktiv

            from BLUELINK_FAHRZEUG bf
            where
            (@idHaendler is null OR bf.ID_haupt_HAENDLER = @idHaendler) -- @idHaendler
            and bf.status_datum = @statusDatum -- @statusDatum
            and (@showOnlyDelivered = 0 OR bf.LIEFERDATUM is not null)

            group by id_region, region_name, id_distrikt, DISTRIKT_CODE, id_haupt_haendler, haupt_haendler_name, haupt_haendler_nummer
            order by id_region, DISTRIKT_CODE, haupt_haendler_nummer
    END
end;