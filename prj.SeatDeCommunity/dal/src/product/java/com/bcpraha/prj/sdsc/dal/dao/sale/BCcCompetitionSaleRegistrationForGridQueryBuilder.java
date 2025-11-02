package com.bcpraha.prj.sdsc.dal.dao.sale;

import java.util.HashMap;
import java.util.Map;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.hibernate.querydsl.query.BCsQueryDslFactory;
import com.bcpraha.prj.sdsc.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.sdsc.bl.common.to.competition.sales.BCcgdCompetitionSaleRegistrationItemOTO;
import com.bcpraha.prj.sdsc.bl.common.to.competition.sales.BCiCompetitionSaleRegistrationItemOTO;
import com.bcpraha.prj.sdsc.dal.dao.common.BCcCommonQueryBuilder;
import com.bcpraha.prj.sdsc.dal.eo.sale.BCcgCompetitionSaleRegistrationForGridEOMetadata;
import com.querydsl.core.types.Expression;
import com.querydsl.core.types.dsl.ComparableExpression;
import com.querydsl.jpa.hibernate.HibernateQuery;

/**
 * <p>
 * Title: {@link BCcCompetitionSaleRegistrationForGridQueryBuilder}
 * </p>
 * <p>
 * Description: Competition Sale Registration For Grid criteria builder.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author sergio.kriz
 * @date 1/31/2019 1:59 PM
 */
public class BCcCompetitionSaleRegistrationForGridQueryBuilder extends BCcCommonQueryBuilder<BCiCompetitionSaleRegistrationItemOTO> {

	private final BCcDataId departmentId;
	private final BCcDataId salesmanId;
	private final BCcDataId competitionId;
	private BCcgCompetitionSaleRegistrationForGridEOMetadata metadata;

	/**
	 * Constructs {@link BCcCompetitionSaleRegistrationForGridQueryBuilder}
	 *
	 * @param aDepartmentId department id
	 * @param aSalesmanId salesman id.
	 * @param aCompetitionId competition id.
	 */
	public BCcCompetitionSaleRegistrationForGridQueryBuilder(BCcDataId aDepartmentId, BCcDataId aSalesmanId, BCcDataId aCompetitionId) {
		super();
		departmentId = aDepartmentId;
		salesmanId = aSalesmanId;
		competitionId = aCompetitionId;
	}

	@Override
	protected void initBuilder(String aQueryBuilderAlias) {
		super.initBuilder(aQueryBuilderAlias);
		String entityAlias = resolveEntityAlias("csrfg", aQueryBuilderAlias);
		metadata = new BCcgCompetitionSaleRegistrationForGridEOMetadata(entityAlias);
	}

	@Override
	protected HibernateQuery<BCiCompetitionSaleRegistrationItemOTO> createQuery(BCcDataId aTransactionId) {
		HibernateQuery<BCiCompetitionSaleRegistrationItemOTO> query = BCsQueryDslFactory.createDetachedQueryFrom(metadata);

		if (departmentId != null) {
			query.where(metadata.departmentId.eq(departmentId));
		}
		if (salesmanId != null) {
			query.where(metadata.salesmanId.eq(salesmanId));
		}
		if (competitionId != null) {
			query.where(metadata.competitionId.eq(competitionId));
		}

		return query;
	}

	@Override
	protected void addSingleItemPredicate(HibernateQuery<BCiCompetitionSaleRegistrationItemOTO> aQuery, BCcDataId aItemId) {
		aQuery.where(metadata.saleEvaluationId.eq(aItemId));
	}

	@Override
	protected Class<? extends BCiCompetitionSaleRegistrationItemOTO> getResultTypeClass() {
		return BCcgdCompetitionSaleRegistrationItemOTO.class;
	}

	@Override
	protected Map<String, Expression<?>> getFieldProjectionMap() {
		Map<String, Expression<?>> fieldProjectionMap = new HashMap<>(16);

		fieldProjectionMap.put(
				BCcgTOMetadata.COMPETITION_SALES_COMPETITION_SALE_REGISTRATION_ITEM_OTO.SALE_REGISTRATION_ID, metadata.saleRegistrationId);
		fieldProjectionMap.put(BCcgTOMetadata.COMPETITION_SALES_COMPETITION_SALE_REGISTRATION_ITEM_OTO.CAR_TYPE, metadata.carType);
		fieldProjectionMap.put(
				BCcgTOMetadata.COMPETITION_SALES_COMPETITION_SALE_REGISTRATION_ITEM_OTO.COMMISSION_NUMBER, metadata.commissionNumber);
		fieldProjectionMap.put(
				BCcgTOMetadata.COMPETITION_SALES_COMPETITION_SALE_REGISTRATION_ITEM_OTO.COMMISSION_YEAR, metadata.commissionYear);
		fieldProjectionMap.put(BCcgTOMetadata.COMPETITION_SALES_COMPETITION_SALE_REGISTRATION_ITEM_OTO.VIN, metadata.vin);
		fieldProjectionMap.put(BCcgTOMetadata.COMPETITION_SALES_COMPETITION_SALE_REGISTRATION_ITEM_OTO.CAR_BRAND, metadata.carBrand);
		fieldProjectionMap.put(
				BCcgTOMetadata.COMPETITION_SALES_COMPETITION_SALE_REGISTRATION_ITEM_OTO.REGISTRATION_DATE, metadata.registrationDate);
		fieldProjectionMap.put(BCcgTOMetadata.COMPETITION_SALES_COMPETITION_SALE_REGISTRATION_ITEM_OTO.CUSTOMER_NAME, metadata.customerName);
		fieldProjectionMap.put(
				BCcgTOMetadata.COMPETITION_SALES_COMPETITION_SALE_REGISTRATION_ITEM_OTO.CUSTOMER_CATEGORY, metadata.customerCategory);
		fieldProjectionMap.put(BCcgTOMetadata.COMPETITION_SALES_COMPETITION_SALE_REGISTRATION_ITEM_OTO.CAR_MODEL_CODE, metadata.carModelCode);
		fieldProjectionMap.put(BCcgTOMetadata.COMPETITION_SALES_COMPETITION_SALE_REGISTRATION_ITEM_OTO.CAR_MODEL_NAME, metadata.carModelName);
		fieldProjectionMap.put(BCcgTOMetadata.COMPETITION_SALES_COMPETITION_SALE_REGISTRATION_ITEM_OTO.CAR_LINE_NAME, metadata.carLineName);
		fieldProjectionMap.put(BCcgTOMetadata.COMPETITION_SALES_COMPETITION_SALE_REGISTRATION_ITEM_OTO.SELLING_DATE, metadata.sellingDate);
		fieldProjectionMap.put(
				BCcgTOMetadata.COMPETITION_SALES_COMPETITION_SALE_REGISTRATION_ITEM_OTO.SALE_REPORTING_DATE, metadata.saleReportingDate);
		fieldProjectionMap.put(BCcgTOMetadata.COMPETITION_SALES_COMPETITION_SALE_REGISTRATION_ITEM_OTO.UPE, metadata.upe);
		fieldProjectionMap.put(BCcgTOMetadata.COMPETITION_SALES_COMPETITION_SALE_REGISTRATION_ITEM_OTO.POINTS, metadata.points);
		fieldProjectionMap.put(BCcgTOMetadata.COMPETITION_SALES_COMPETITION_SALE_REGISTRATION_ITEM_OTO.COINS, metadata.coins);

		return fieldProjectionMap;

	}

	@Override
	protected ComparableExpression<?> getIdentProjection() {
		return metadata.saleEvaluationId;
	}

	@Override
	protected void addDefaultOrder(HibernateQuery<BCiCompetitionSaleRegistrationItemOTO> aQuery) {
		aQuery.orderBy(metadata.saleEvaluationId.asc());
	}

}
