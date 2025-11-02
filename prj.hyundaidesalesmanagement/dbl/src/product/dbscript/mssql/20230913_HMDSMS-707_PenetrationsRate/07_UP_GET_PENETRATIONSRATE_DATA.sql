CREATE PROCEDURE [dbo].[UP_GET_PENETRATIONSRATE_DATA]
@idRegion AS INT,
@idDistrikt AS INT,
@idHaendler AS INT,
@statusDatum AS DATE,
@isSum AS BIT

AS BEGIN

IF (@isSum = 1) -- FOR one sum row (portlet)
    BEGIN
        select
        sum((CASE WHEN bf.BANKNAME like '%Finan%' then 1 End)) as sumFin,
            sum((CASE WHEN bf.BANKNAME like '%Leas%' then 1 End)) as sumLeas,
            sum((CASE WHEN Coalesce(bf.BANKNAME,'')='' then 1 End)) as sumGesamt

        from PENETRATION_FAHRZEUG bf
        where
        (@idHaendler is null OR bf.ID_haupt_HAENDLER = @idHaendler) -- @idHaendler
        and (@idDistrikt is null OR bf.ID_DISTRIKT = @idDistrikt) -- @idDistrikt
        and (@idRegion is null OR bf.ID_REGION = @idRegion) -- @idRegion
        and bf.status_datum = @statusDatum -- @statusDatum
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

            sum((CASE WHEN bf.BANKNAME like '%Finan%' then 1 End)) as sumFin,
            sum((CASE WHEN bf.BANKNAME like '%Leas%' then 1 End)) as sumLeas,
            sum((CASE WHEN Coalesce(bf.BANKNAME,'')='' then 1 End)) as sumGesamt

            from PENETRATION_FAHRZEUG bf
            where
            (@idHaendler is null OR bf.ID_haupt_HAENDLER = @idHaendler) -- @idHaendler
            and bf.status_datum = @statusDatum -- @statusDatum

            group by id_region, region_name, id_distrikt, DISTRIKT_CODE, id_haupt_haendler, haupt_haendler_name, haupt_haendler_nummer
            order by id_region, DISTRIKT_CODE, haupt_haendler_nummer
    END
end;
