package com.bcpraha.prj.sdsc.dal.dao.sale;

import java.util.HashMap;
import java.util.Map;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.hibernate.querydsl.query.BCsQueryDslFactory;
import com.bcpraha.prj.sdsc.bl.common.sale.BCnSaleRegistrationFilterType;
import com.bcpraha.prj.sdsc.bl.common.sale.BCnSaleRegistrationState;
import com.bcpraha.prj.sdsc.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.sdsc.bl.common.to.sales.BCcgdSaleRegistrationItemOTO;
import com.bcpraha.prj.sdsc.bl.common.to.sales.BCiSaleRegistrationItemOTO;
import com.bcpraha.prj.sdsc.dal.dao.common.BCcCommonQueryBuilder;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.BCcSaleEvaluationEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.BCcgSaleEvaluationEOMetadata;
import com.bcpraha.prj.sdsc.dal.eo.sale.BCcgSaleRegistrationForGridEOMetadata;
import com.querydsl.core.types.Expression;
import com.querydsl.core.types.dsl.ComparableExpression;
import com.querydsl.jpa.hibernate.HibernateQuery;

/**
 * <p>
 * Title: {@link BCcSaleRegistrationForGridQueryBuilder}
 * </p>
 * <p>
 * Description: Sale Registration For Grid Criteria Builder.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author sergio.kriz
 * @date 1/28/2019 1:59 PM
 */
public class BCcSaleRegistrationForGridQueryBuilder extends BCcCommonQueryBuilder<BCiSaleRegistrationItemOTO> {

	private final BCcDataId departmentId;
	private final BCcDataId salesmanId;
	private final Integer year;
	private final BCnSaleRegistrationFilterType saleRegistrationFilterType;
	private BCcgSaleRegistrationForGridEOMetadata metadata;

	/**
	 * @param aDepartmentId department id
	 * @param aSalesmanId the identifier of the Salesman.
	 * @param aYear year.
	 * @param aSaleRegistrationFilterType sale registration filter type.
	 */
	public BCcSaleRegistrationForGridQueryBuilder(
			BCcDataId aDepartmentId, BCcDataId aSalesmanId, Integer aYear, BCnSaleRegistrationFilterType aSaleRegistrationFilterType) {

		super();
		departmentId = aDepartmentId;
		salesmanId = aSalesmanId;
		year = aYear;
		saleRegistrationFilterType = aSaleRegistrationFilterType;
	}

	@Override
	protected void initBuilder(String aQueryBuilderAlias) {
		super.initBuilder(aQueryBuilderAlias);
		String entityAlias = resolveEntityAlias("srfg", aQueryBuilderAlias);
		metadata = new BCcgSaleRegistrationForGridEOMetadata(entityAlias);
	}

	@Override
	protected HibernateQuery<BCiSaleRegistrationItemOTO> createQuery(BCcDataId aTransactionId) {
		HibernateQuery<BCiSaleRegistrationItemOTO> query = BCsQueryDslFactory.createDetachedQueryFrom(metadata);

		if (departmentId != null) {
			query.where(metadata.departmentId.eq(departmentId));
		}
		if (salesmanId != null) {
			query.where(metadata.salesmanId.eq(salesmanId));
		}
		if (year != null) {
			query.where(metadata.year.eq(year));
		}
		if (saleRegistrationFilterType != null && !BCnSaleRegistrationFilterType.ALL_SALES.equals(saleRegistrationFilterType)) {
			if (BCnSaleRegistrationFilterType.INVALID_SALES.equals(saleRegistrationFilterType)) {
				query.where(metadata.registrationState.eq(BCnSaleRegistrationState.INVALID));
			}
			else {
				BCcgSaleEvaluationEOMetadata saleEvaluationMetadata = BCcgSaleEvaluationEOMetadata.saleEvaluation;
				HibernateQuery<BCcSaleEvaluationEO> subQuery = BCsQueryDslFactory.createDetachedQueryFrom(saleEvaluationMetadata);

				subQuery.where(saleEvaluationMetadata.saleRegistration.saleRegistrationId.eq(metadata.saleRegistrationId));

				subQuery.select(saleEvaluationMetadata.saleEvaluationId);

				if (BCnSaleRegistrationFilterType.RATED_SALES.equals(saleRegistrationFilterType)) {
					query.where(subQuery.exists());
				}
				else if (BCnSaleRegistrationFilterType.UNRATED_SALES.equals(saleRegistrationFilterType)) {
					query.where(subQuery.notExists());
				}
				else {
					throw new IllegalArgumentException("Unsupported filter type [" + saleRegistrationFilterType + "]");
				}
			}
		}

		return query;
	}

	@Override
	protected void addSingleItemPredicate(HibernateQuery<BCiSaleRegistrationItemOTO> aQuery, BCcDataId aItemId) {
		aQuery.where(metadata.saleRegistrationId.eq(aItemId));
	}

	@Override
	protected Class<? extends BCiSaleRegistrationItemOTO> getResultTypeClass() {
		return BCcgdSaleRegistrationItemOTO.class;
	}

	@Override
	protected Map<String, Expression<?>> getFieldProjectionMap() {
		Map<String, Expression<?>> fieldProjectionMap = new HashMap<>(15);

		fieldProjectionMap.put(BCcgTOMetadata.SALES_SALE_REGISTRATION_ITEM_OTO.SELLING_DATE, metadata.sellingDate);
		fieldProjectionMap.put(BCcgTOMetadata.SALES_SALE_REGISTRATION_ITEM_OTO.CAR_TYPE, metadata.carType);
		fieldProjectionMap.put(BCcgTOMetadata.SALES_SALE_REGISTRATION_ITEM_OTO.VIN, metadata.vin);
		fieldProjectionMap.put(BCcgTOMetadata.SALES_SALE_REGISTRATION_ITEM_OTO.CAR_BRAND, metadata.carBrand);
		fieldProjectionMap.put(BCcgTOMetadata.SALES_SALE_REGISTRATION_ITEM_OTO.CAR_MODEL_NAME, metadata.carModelName);
		fieldProjectionMap.put(BCcgTOMetadata.SALES_SALE_REGISTRATION_ITEM_OTO.UPE, metadata.upe);
		fieldProjectionMap.put(BCcgTOMetadata.SALES_SALE_REGISTRATION_ITEM_OTO.CUSTOMER_NAME, metadata.customerName);
		fieldProjectionMap.put(BCcgTOMetadata.SALES_SALE_REGISTRATION_ITEM_OTO.CAR_MODEL_CODE, metadata.carModelCode);
		fieldProjectionMap.put(BCcgTOMetadata.SALES_SALE_REGISTRATION_ITEM_OTO.CAR_LINE_NAME, metadata.carLineName);
		fieldProjectionMap.put(BCcgTOMetadata.SALES_SALE_REGISTRATION_ITEM_OTO.SALE_REGISTRATION_ID, metadata.saleRegistrationId);
		fieldProjectionMap.put(BCcgTOMetadata.SALES_SALE_REGISTRATION_ITEM_OTO.COMMISSION_YEAR, metadata.commissionYear);
		fieldProjectionMap.put(BCcgTOMetadata.SALES_SALE_REGISTRATION_ITEM_OTO.SALE_REPORTING_DATE, metadata.saleReportingDate);
		fieldProjectionMap.put(BCcgTOMetadata.SALES_SALE_REGISTRATION_ITEM_OTO.REGISTRATION_DATE, metadata.registrationDate);
		fieldProjectionMap.put(BCcgTOMetadata.SALES_SALE_REGISTRATION_ITEM_OTO.CUSTOMER_CATEGORY, metadata.customerCategory);
		fieldProjectionMap.put(BCcgTOMetadata.SALES_SALE_REGISTRATION_ITEM_OTO.COMMISSION_NUMBER, metadata.commissionNumber);

		return fieldProjectionMap;
	}

	@Override
	protected ComparableExpression<?> getIdentProjection() {
		return metadata.saleRegistrationId;
	}

	@Override
	protected void addDefaultOrder(HibernateQuery<BCiSaleRegistrationItemOTO> aQuery) {
		aQuery.orderBy(metadata.saleRegistrationId.asc());
	}

	/**
	 * @return sale registration for grid metadata
	 */
	public BCcgSaleRegistrationForGridEOMetadata getSaleRegistrationForGridMetadata() {
		return metadata;
	}

}
