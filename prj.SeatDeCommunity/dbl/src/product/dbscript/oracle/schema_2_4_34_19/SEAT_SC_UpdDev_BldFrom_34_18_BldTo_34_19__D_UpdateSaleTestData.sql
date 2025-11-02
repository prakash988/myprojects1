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

    procedure insertTrophyEvaluation(aTrophyEvaluationId IN int,
                                     aTrophyStepId IN int,
                                     aTrophySaleEvaluationGroupId IN int,
                                     aSalesmanId IN int,
                                     aPoints IN int,
                                     aLotteryTickets IN int,
                                     aCoins IN int) is
    begin
        insert into DSC_TROPHY_EVALUATION (TROPHY_EVALUATION_ID,
                                           TROPHY_STEP_ID,
                                           TROPHY_SE_GROUP_ID,
                                           SALESMAN_ID,
                                           POINTS,
                                           LOTTERY_TICKETS,
                                           COINS)
        values (aTrophyEvaluationId,
                aTrophyStepId,
                aTrophySaleEvaluationGroupId,
                aSalesmanId,
                aPoints,
                aLotteryTickets,
                aCoins);

    end;

    procedure insertLotteryEvaluation(aLotteryEvaluationId IN int,
                                      aLotterySaleEvaluationGroupId IN int,
                                      aSalesmanId IN int,
                                      aLotteryTickets IN int,
                                      aCoins IN int) is
    begin
        insert into DSC_LOTTERY_EVALUATION (LOTTERY_EVALUATION_ID,
                                            LOTTERY_SE_GROUP_ID,
                                            SALESMAN_ID,
                                            LOTTERY_TICKETS,
                                            COINS)
        values (aLotteryEvaluationId,
                aLotterySaleEvaluationGroupId,
                aSalesmanId,
                aLotteryTickets,
                aCoins);

    end;

begin

    insertTrophyEvaluation(602101, 6021, 5200101, 10601, 218, 0, 10);
    insertTrophyEvaluation(603101, 6031, 5200102, 10601, 23, 0, 1);
    insertTrophyEvaluation(603102, 6031, 5200102, 10602, 195, 0, 8);
    insertTrophyEvaluation(604102, 6041, 5200103, 10602, 144, 0, 6);

    insertLotteryEvaluation(700101, 7001, 10601, 0, 22);
    insertLotteryEvaluation(700102, 7001, 10602, 0, 28);

    insertCar(
            7025,
            'KF11CV',
            '6.0 TDI ECO',
            'Alhambra',
            'PRIVAT',
            'CUPRA',
            0,
            'D',
            23500
        );


  commit;
end;

