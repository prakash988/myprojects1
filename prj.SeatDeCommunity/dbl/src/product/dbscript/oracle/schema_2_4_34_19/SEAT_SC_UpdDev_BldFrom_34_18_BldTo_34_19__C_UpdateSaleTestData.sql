/*
  update sale test data

  (c) 2019 Baader Computer, Vojtech Foret
*/

/*
    Prolonging the periods so that they will be usable as ongoing in tests
 */

declare
    procedure insertCar(aCarId IN int,
                        aCarModelCode IN nvarchar2,
                        aCarModelName IN nvarchar2,
                        aCarLineName IN nvarchar2,
                        aCustomerCategory IN nvarchar2,
                        aCarModelEquipment IN nvarchar2,
                        aIsCarDeliveredDirectly IN int,
                        aCarFuelType IN char,
                        aCatalogUpe IN int) is
    begin
        insert into TSY_CAR (CAR_ID,
                             COMMISSION_NUMBER,
                             COMMISSION_YEAR,
                             CAR_MODEL_CODE,
                             CAR_MODEL_NAME,
                             CAR_LINE_NAME,
                             CUSTOMER_CATEGORY,
                             SELLING_DATE,
                             IS_USED_CAR,
                             CAR_MODEL_EQUIPMENT,
                             SALE_REPORTING_DATE,
                             FIRST_REGISTRATION_DATE,
                             IS_CAR_DELIVERED_DIRECTLY,
                             CUST_SALE_REPORTING_DATE,
                             CAR_FUEL_TYPE,
                             CATALOG_UPE)
        values (aCarId,
                aCarId,
                2018,
                aCarModelCode,
                aCarModelName,
                aCarLineName,
                aCustomerCategory,
                to_date('2019-05-20 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
                0,
                aCarModelEquipment,
                to_date('2019-05-21 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
                to_date('2019-05-25 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
                aIsCarDeliveredDirectly,
                to_date('2019-05-22 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
                aCarFuelType,
                aCatalogUpe);
    end;

    procedure insertSaleRegistration(aSalesmanId IN int,
                                     aCarId IN int) is
    begin
        insert into DSC_SALE_REGISTRATION (SALE_REGISTRATION_ID,
                                           SALESMAN_ID,
                                           REGISTRATION_DATE,
                                           CANCELED,
                                           REGISTRATION_TYPE,
                                           UPDATE_ENABLED,
                                           COMMISSION_NUMBER,
                                           COMMISSION_YEAR,
                                           CAR_MODEL_CODE,
                                           CAR_MODEL_NAME,
                                           CAR_LINE_NAME,
                                           CUSTOMER_CATEGORY,
                                           SELLING_DATE,
                                           CAR_MODEL_EQUIPMENT,
                                           SALE_REPORTING_DATE,
                                           IS_CAR_DELIVERED_DIRECTLY,
                                           CUST_SALE_REPORTING_DATE,
                                           CAR_FUEL_TYPE,
                                           CATALOG_UPE)
        values (aCarId,
                aSalesmanId,
                to_date('2019-05-25 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
                0,
                'C',
                0,
                aCarId,
                2018,
                (SELECT c.CAR_MODEL_CODE from TSY_CAR c WHERE c.CAR_ID = aCarId),
                (SELECT c.CAR_MODEL_NAME from TSY_CAR c WHERE c.CAR_ID = aCarId),
                (SELECT c.CAR_LINE_NAME from TSY_CAR c WHERE c.CAR_ID = aCarId),
                (SELECT c.CUSTOMER_CATEGORY from TSY_CAR c WHERE c.CAR_ID = aCarId),
                to_date('2019-05-20 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
                (SELECT c.CAR_MODEL_EQUIPMENT from TSY_CAR c WHERE c.CAR_ID = aCarId),
                to_date('2019-05-21 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
                (SELECT c.IS_CAR_DELIVERED_DIRECTLY from TSY_CAR c WHERE c.CAR_ID = aCarId),
                to_date('2019-05-22 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
                (SELECT c.CAR_FUEL_TYPE from TSY_CAR c WHERE c.CAR_ID = aCarId),
                (SELECT c.CATALOG_UPE from TSY_CAR c WHERE c.CAR_ID = aCarId));
    end;

    procedure insertSaleEvaluations(aSaleEvaluationId IN int,
                                    aTrophySaleEvaluationGroup IN int,
                                    aPoints IN int) is
    begin
        insert into DSC_SALE_EVALUATION (SALE_EVALUATION_ID,
                                         SALE_EVALUATION_GROUP_ID,
                                         SALE_REGISTRATION_ID,
                                         POINTS,
                                         LOTTERY_TICKETS,
                                         CANCELED,
                                         COINS)
        values (aSaleEvaluationId,
                50001,
                aSaleEvaluationId,
                aPoints,
                1,
                0,
                1);

        insert into DSC_TROPHY_SALE_EVALUATION (TROPHY_SALE_EVALUATION_ID,
                                                TROPHY_SE_GROUP_ID,
                                                SALE_EVALUATION_ID,
                                                POINTS,
                                                LOTTERY_TICKETS,
                                                COINS)
        values (aSaleEvaluationId,
                aTrophySaleEvaluationGroup,
                aSaleEvaluationId,
                aPoints,
                1,
                1);

        insert into DSC_LOTTERY_SALE_EVALUATION (LOTTERY_SALE_EVALUATION_ID,
                                                 LOTTERY_SE_GROUP_ID,
                                                 SALE_EVALUATION_ID,
                                                 LOTTERY_TICKETS,
                                                 COINS)
        values (aSaleEvaluationId,
                7001,
                aSaleEvaluationId,
                0,
                1);

    end;

begin

    /*
        prolonging competition
     */

    UPDATE DSC_SALES_COMPETITION
    SET SALE_REGISTRATION_END_DATE = to_date('2038-08-04 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
        SALESMAN_REG_END_DATE      = to_date('2038-07-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
        SELLING_END_DATE           = to_date('2038-07-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
        SALE_REPORTING_START_DATE  = to_date('2038-03-01 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
        SALE_REPORTING_END_DATE    = to_date('2038-07-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
    WHERE COMPETITION_ID = 52;

    UPDATE DSC_COMPETITION
    SET DISPLAY_END_DATE    = to_date('2038-08-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
        EVALUATION_END_DATE = to_date('2038-08-05 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
    WHERE COMPETITION_ID = 52;

    UPDATE DSC_SALE_EVALUATION_PERIOD
    SET SALE_REGISTRATION_END_DATE = to_date('2038-08-04 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
        SELLING_END_DATE           = to_date('2038-07-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
        SALE_REPORTING_START_DATE  = to_date('2038-03-01 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
        SALE_REPORTING_END_DATE    = to_date('2038-07-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss')

    WHERE SALE_EVALUATION_PERIOD_ID = 5200101;

    UPDATE DSC_SALE_EVALUATION_PERIOD
    SET SALE_REGISTRATION_END_DATE = to_date('2038-08-04 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
        SELLING_END_DATE           = to_date('2038-07-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
        SALE_REPORTING_START_DATE  = to_date('2038-03-01 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
        SALE_REPORTING_END_DATE    = to_date('2038-07-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
    WHERE SALE_EVALUATION_PERIOD_ID = 5200201;

    /*
        inserting cars, registrations and evaluations
     */

    insertCar(
            7000,
            '5F16GX',
            '6.0 TDI ECO',
            'Ateca',
            'HDLAKTIO',
            'CUPRA',
            1,
            'D',
            24100
        );
    insertSaleRegistration(10601, 7000);
    insertSaleEvaluations(7000, 5200101, 24);

    insertCar(
            7001,
            '5F16GX',
            '6.0 SUPER',
            'Ateca',
            'HDLAKTIO',
            'CUPRA',
            1,
            'G',
            23000
        );
    insertSaleRegistration(10601, 7001);
    insertSaleEvaluations(7001, 5200101, 23);

    insertCar(
            7002,
            '5F16GX',
            '6.0 TDI ECO',
            'Mii',
            'HDLAKTIO',
            'STYLE',
            1,
            'D',
            26400
        );
    insertSaleRegistration(10601, 7002);
    insertSaleEvaluations(7002, 5200101, 26);

    insertCar(
            7003,
            '5F16GX',
            '6.0 TDI ECO',
            'Ateca',
            'HDLAKTIO',
            'STYLE',
            1,
            'D',
            26300
        );
    insertSaleRegistration(10601, 7003);
    insertSaleEvaluations(7003, 5200101, 26);

    insertCar(
            7004,
            '5F16GX',
            '6.0 TDI ECO',
            'Ateca',
            'HDLAKTIO',
            'CUPRA',
            1,
            'D',
            23000
        );
    insertSaleRegistration(10601, 7004);
    insertSaleEvaluations(7004, 5200101, 23);

    insertCar(
            7005,
            '5F16GX',
            '6.0 SUPER',
            'Alhambra',
            'EASYO',
            'CUPRA',
            1,
            'G',
            22800
        );
    insertSaleRegistration(10601, 7005);
    insertSaleEvaluations(7005, 5200101, 22);

    insertCar(
            7006,
            '5F16GX',
            '6.0 TDI ECO',
            'Ateca',
            'EASYO',
            'STYLE',
            1,
            'D',
            23700
        );
    insertSaleRegistration(10601, 7006);
    insertSaleEvaluations(7006, 5200101, 23);

    insertCar(
            7007,
            '5F16GX',
            '6.0 TDI ECO',
            'Ateca',
            'EASYO',
            'STYLE',
            1,
            'D',
            25300
        );
    insertSaleRegistration(10601, 7007);
    insertSaleEvaluations(7007, 5200101, 25);

    insertCar(
            7008,
            '5F16GX',
            '6.0 TSI ECO',
            'Mii',
            'EASYO',
            'CUPRA',
            1,
            'B',
            23400
        );
    insertSaleRegistration(10601, 7008);
    insertSaleEvaluations(7008, 5200101, 23);

    insertCar(
            7009,
            '5F16GX',
            '6.0 SUPER',
            'Ateca',
            'EASYO',
            'CUPRA',
            1,
            'G',
            23600
        );
    insertSaleRegistration(10601, 7009);
    insertSaleEvaluations(7009, 5200101, 23);

    insertCar(
            7010,
            '5F84TY',
            '6.0 TDI ECO',
            'Mii',
            'GK9000',
            'STYLE',
            0,
            'D',
            23800
        );
    insertSaleRegistration(10601, 7010);
    insertSaleEvaluations(7010, 5200102, 23);

    insertCar(
            7011,
            '5F84TY',
            '6.0 TDI ECO',
            'Ateca',
            'SA8100',
            'STYLE',
            1,
            'D',
            23900
        );
    insertSaleRegistration(10602, 7011);
    insertSaleEvaluations(7011, 5200102, 23);

    insertCar(
            7012,
            '5F84TY',
            '6.0 TDI ECO',
            'Ateca',
            'SA8100',
            'CUPRA',
            1,
            'D',
            25000
        );
    insertSaleRegistration(10602, 7012);
    insertSaleEvaluations(7012, 5200102, 25);

    insertCar(
            7013,
            '5F84TY',
            '6.0 SUPER',
            'Alhambra',
            'SA8100',
            'CUPRA',
            0,
            'G',
            25000
        );
    insertSaleRegistration(10602, 7013);
    insertSaleEvaluations(7013, 5200102, 25);

    insertCar(
            7014,
            '5F84TY',
            '6.0 TDI ECO',
            'Ateca',
            'SA8100',
            'STYLE',
            1,
            'D',
            26300
        );
    insertSaleRegistration(10602, 7014);
    insertSaleEvaluations(7014, 5200102, 26);

    insertCar(
            7015,
            '5F84TY',
            '6.0 TDI ECO',
            'Ateca',
            'SA3000',
            'STYLE',
            1,
            'D',
            26000
        );
    insertSaleRegistration(10602, 7015);
    insertSaleEvaluations(7015, 5200102, 26);

    insertCar(
            7016,
            '5F84TY',
            '6.0 TDI ECO',
            'Mii',
            'GK9000',
            'CUPRA',
            0,
            'D',
            24000
        );
    insertSaleRegistration(10602, 7016);
    insertSaleEvaluations(7016, 5200102, 24);

    insertCar(
            7017,
            '5F84TY',
            '6.0 TDI ECO',
            'Ateca',
            'GK9000',
            'CUPRA',
            1,
            'D',
            23600
        );
    insertSaleRegistration(10602, 7017);
    insertSaleEvaluations(7017, 5200102, 23);

    insertCar(
            7018,
            '5F84TY',
            '6.0 TDI ECO',
            'Alhambra',
            'GK9000',
            'STYLE',
            0,
            'D',
            23200
        );
    insertSaleRegistration(10602, 7018);
    insertSaleEvaluations(7018, 5200102, 23);

    insertCar(
            7019,
            'KF11CV',
            '6.0 TDI ECO',
            'Ateca',
            'GK9000',
            'STYLE',
            1,
            'D',
            23400
        );
    insertSaleRegistration(10602, 7019);
    insertSaleEvaluations(7019, 5200103, 23);

    insertCar(
            7020,
            'KF11CV',
            '6.0 TSI ECO',
            'Ateca',
            'GK9000',
            'CUPRA',
            1,
            'B',
            23900
        );
    insertSaleRegistration(10602, 7020);
    insertSaleEvaluations(7020, 5200103, 23);

    insertCar(
            7021,
            'KF11CV',
            '6.0 TDI ECO',
            'Ateca',
            'GK9000',
            'CUPRA',
            0,
            'D',
            23800
        );
    insertSaleRegistration(10602, 7021);
    insertSaleEvaluations(7021, 5200103, 23);

    insertCar(
            7022,
            'KF11CV',
            '6.0 SUPER',
            'Mii',
            'PRIVAT',
            'STYLE',
            1,
            'G',
            27800
        );
    insertSaleRegistration(10602, 7022);
    insertSaleEvaluations(7022, 5200103, 27);

    insertCar(
            7023,
            'KF11CV',
            '6.0 TSI ECO',
            'Ateca',
            'PRIVAT',
            'STYLE',
            1,
            'B',
            25600
        );
    insertSaleRegistration(10602, 7023);
    insertSaleEvaluations(7023, 5200103, 25);

    insertCar(
            7024,
            'KF11CV',
            '6.0 TDI ECO',
            'Alhambra',
            'PRIVAT',
            'CUPRA',
            0,
            'D',
            23500
        );
    insertSaleRegistration(10602, 7024);
    insertSaleEvaluations(7024, 5200103, 23);


   commit;
end;

