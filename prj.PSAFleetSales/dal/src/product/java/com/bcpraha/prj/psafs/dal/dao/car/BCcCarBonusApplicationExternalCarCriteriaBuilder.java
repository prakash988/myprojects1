package com.bcpraha.prj.psafs.dal.dao.car;

import static com.bcpraha.common.hibernate.criterion.BCsCriteriaUtils.resolvePropertyName;

import java.util.Date;

import org.hibernate.criterion.DetachedCriteria;
import org.hibernate.criterion.Order;
import org.hibernate.criterion.ProjectionList;
import org.hibernate.criterion.Projections;
import org.hibernate.criterion.Restrictions;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.hibernate.criterion.BCcCriteriaBuilder;
import com.bcpraha.common.hibernate.criterion.BCsRestrictions;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarBonusApplicationState;
import com.bcpraha.prj.psafs.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarBonusApplicationForGridEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgEntityMetadata;

/**
 * <p>
 * Title: {@link BCcCarBonusApplicationExternalCarCriteriaBuilder}
 * </p>
 * <p>
 * Description: Car bonus application external car criteria builder
 * </p>
 * <p>
 * Copyright: Copyright (c) 2017 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 19.12.2017 9:03
 */
public class BCcCarBonusApplicationExternalCarCriteriaBuilder extends BCcCriteriaBuilder {

	private final BCcDataId mandantId;
	private final Date salesContractDateStartDate;
	private final Date salesContractDateEndDate;

	private String carBonusApplicationForGridEntityAlias;

	/**
	 * @param aMandantId identifier of the mandant
	 * @param aSalesContractDateStartDate sales contract start date
	 * @param aSalesContractDateEndDate sales contract end date
	 */
	public BCcCarBonusApplicationExternalCarCriteriaBuilder(
			BCcDataId aMandantId,
			Date aSalesContractDateStartDate,
			Date aSalesContractDateEndDate) {
		mandantId = aMandantId;
		salesContractDateStartDate = aSalesContractDateStartDate;
		salesContractDateEndDate = aSalesContractDateEndDate;
	}

	@Override
	protected void initBuilder(String aCriteriaBuilderAlias) {
		super.initBuilder(aCriteriaBuilderAlias);
		carBonusApplicationForGridEntityAlias = resolveEntityAlias("cbaeccb", aCriteriaBuilderAlias);
	}

	@Override
	protected DetachedCriteria createCriteria(BCcDataId aTransactionId) {
		DetachedCriteria criteria = DetachedCriteria.forClass(
				BCcCarBonusApplicationForGridEO.class,
				carBonusApplicationForGridEntityAlias);

		if (mandantId != null) {
			criteria.add(Restrictions.eq(resolvePropertyName(
					carBonusApplicationForGridEntityAlias,
					BCcgEntityMetadata.CAR_BONUS_APPLICATION_FOR_GRID_EO.MANDANT,
					BCcgEntityMetadata.MANDANT_EO.MANDANT_ID), mandantId));
		}

		if (salesContractDateStartDate != null || salesContractDateEndDate != null) {
			criteria.add(BCsRestrictions.createBetweenCriterion(resolvePropertyName(
					carBonusApplicationForGridEntityAlias,
					BCcgEntityMetadata.CAR_BONUS_APPLICATION_FOR_GRID_EO.SALES_CONTRACT_DATE), salesContractDateStartDate, salesContractDateEndDate));
		}

		criteria.add(Restrictions.not(Restrictions.eq(resolvePropertyName(
				carBonusApplicationForGridEntityAlias,
				BCcgEntityMetadata.CAR_BONUS_APPLICATION_FOR_GRID_EO.APPLICATION_STATE), BCnCarBonusApplicationState.DELETED)));

		return criteria;
	}

	@Override
	protected void addSingleItemCriterion(DetachedCriteria aCriteria, BCcDataId aItemId) {

	}

	@Override
	protected ProjectionList buildProjectionList() {
		ProjectionList projectionList = Projections.projectionList();

		projectionList.add(
				Projections.property(resolvePropertyName(
						carBonusApplicationForGridEntityAlias,
						BCcgEntityMetadata.CAR_BONUS_APPLICATION_FOR_GRID_EO.CAR_BONUS_APPLICATION_ID)),
				BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_EXTERNAL_CAR_ITEM_OTO.CAR_BONUS_APPLICATION_ID);
		projectionList.add(
				Projections.property(resolvePropertyName(
						carBonusApplicationForGridEntityAlias,
						BCcgEntityMetadata.CAR_BONUS_APPLICATION_FOR_GRID_EO.CUSTOMER_ID)),
				BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_EXTERNAL_CAR_ITEM_OTO.CUSTOMER_ID);
		projectionList.add(
				Projections.property(resolvePropertyName(
						carBonusApplicationForGridEntityAlias,
						BCcgEntityMetadata.CAR_BONUS_APPLICATION_FOR_GRID_EO.BUSINESS_CUSTOMER_NUMBER)),
				BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_EXTERNAL_CAR_ITEM_OTO.BUSINESS_CUSTOMER_NUMBER);
		projectionList.add(
				Projections.property(resolvePropertyName(
						carBonusApplicationForGridEntityAlias,
						BCcgEntityMetadata.CAR_BONUS_APPLICATION_FOR_GRID_EO.CUSTOMER_NAME)),
				BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_EXTERNAL_CAR_ITEM_OTO.CUSTOMER_NAME);
		projectionList.add(
				Projections.property(resolvePropertyName(
						carBonusApplicationForGridEntityAlias,
						BCcgEntityMetadata.CAR_BONUS_APPLICATION_FOR_GRID_EO.DEALER_NUMBER)),
				BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_EXTERNAL_CAR_ITEM_OTO.DEALER_NUMBER);
		projectionList.add(
				Projections.property(resolvePropertyName(
						carBonusApplicationForGridEntityAlias,
						BCcgEntityMetadata.CAR_BONUS_APPLICATION_FOR_GRID_EO.DEALER_NAME)),
				BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_EXTERNAL_CAR_ITEM_OTO.DEALER_NAME);
		projectionList.add(
				Projections.property(resolvePropertyName(
						carBonusApplicationForGridEntityAlias,
						BCcgEntityMetadata.CAR_BONUS_APPLICATION_FOR_GRID_EO.RESPONSIBLE_SALES_AREA_KAM_USER_NAME)),
				BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_EXTERNAL_CAR_ITEM_OTO.RESPONSIBLE_SALES_AREA_KAM_USER_NAME);
		projectionList.add(
				Projections.property(resolvePropertyName(
						carBonusApplicationForGridEntityAlias,
						BCcgEntityMetadata.CAR_BONUS_APPLICATION_FOR_GRID_EO.APPLICATION_NUMBER)),
				BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_EXTERNAL_CAR_ITEM_OTO.APPLICATION_NUMBER);
		projectionList.add(
				Projections.property(resolvePropertyName(
						carBonusApplicationForGridEntityAlias,
						BCcgEntityMetadata.CAR_BONUS_APPLICATION_FOR_GRID_EO.APPLICATION_STATE)),
				BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_EXTERNAL_CAR_ITEM_OTO.APPLICATION_STATE);
		projectionList.add(
				Projections.property(resolvePropertyName(
						carBonusApplicationForGridEntityAlias,
						BCcgEntityMetadata.CAR_BONUS_APPLICATION_FOR_GRID_EO.APPLICATION_CREATED_AT)),
				BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_EXTERNAL_CAR_ITEM_OTO.APPLICATION_CREATED_AT);
		projectionList.add(
				Projections.property(resolvePropertyName(
						carBonusApplicationForGridEntityAlias,
						BCcgEntityMetadata.CAR_BONUS_APPLICATION_FOR_GRID_EO.APPLICATION_CREATED_BY_USER_NAME)),
				BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_EXTERNAL_CAR_ITEM_OTO.APPLICATION_CREATED_BY_USER_NAME);
		projectionList.add(
				Projections.property(resolvePropertyName(
						carBonusApplicationForGridEntityAlias,
						BCcgEntityMetadata.CAR_BONUS_APPLICATION_FOR_GRID_EO.APPLICATION_CREATED_BY_USER_IDENT)),
				BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_EXTERNAL_CAR_ITEM_OTO.APPLICATION_CREATED_BY_USER_IDENT);
		projectionList.add(
				Projections.property(resolvePropertyName(
						carBonusApplicationForGridEntityAlias,
						BCcgEntityMetadata.CAR_BONUS_APPLICATION_FOR_GRID_EO.APPLICATION_CREATED_BY_DEALER_NUMBER)),
				BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_EXTERNAL_CAR_ITEM_OTO.APPLICATION_CREATED_BY_DEALER_NUMBER);
		projectionList.add(
				Projections.property(resolvePropertyName(
						carBonusApplicationForGridEntityAlias,
						BCcgEntityMetadata.CAR_BONUS_APPLICATION_FOR_GRID_EO.APPLICATION_CREATED_BY_SALES_AREA_NAME)),
				BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_EXTERNAL_CAR_ITEM_OTO.APPLICATION_CREATED_BY_DEALER_SALES_AREA);
		projectionList.add(
				Projections.property(resolvePropertyName(
						carBonusApplicationForGridEntityAlias,
						BCcgEntityMetadata.CAR_BONUS_APPLICATION_FOR_GRID_EO.CUSTOMER_CONTRACT_TYPE_NAME)),
				BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_EXTERNAL_CAR_ITEM_OTO.CUSTOMER_CONTRACT_TYPE_NAME);
		projectionList.add(
				Projections.property(resolvePropertyName(
						carBonusApplicationForGridEntityAlias,
						BCcgEntityMetadata.CAR_BONUS_APPLICATION_FOR_GRID_EO.SALES_CONTRACT_DATE)),
				BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_EXTERNAL_CAR_ITEM_OTO.SALES_CONTRACT_DATE);
		projectionList.add(
				Projections.property(resolvePropertyName(
						carBonusApplicationForGridEntityAlias,
						BCcgEntityMetadata.CAR_BONUS_APPLICATION_FOR_GRID_EO.SHORT_VIN)),
				BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_EXTERNAL_CAR_ITEM_OTO.SHORT_VIN);
		projectionList.add(
				Projections.property(resolvePropertyName(
						carBonusApplicationForGridEntityAlias,
						BCcgEntityMetadata.CAR_BONUS_APPLICATION_FOR_GRID_EO.ORDER_NUMBER)),
				BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_EXTERNAL_CAR_ITEM_OTO.ORDER_NUMBER);
		projectionList.add(
				Projections.property(resolvePropertyName(
						carBonusApplicationForGridEntityAlias,
						BCcgEntityMetadata.CAR_BONUS_APPLICATION_FOR_GRID_EO.CAR_MODEL_NAME)),
				BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_EXTERNAL_CAR_ITEM_OTO.CAR_MODEL_NAME);
		projectionList.add(
				Projections.property(resolvePropertyName(
						carBonusApplicationForGridEntityAlias,
						BCcgEntityMetadata.CAR_BONUS_APPLICATION_FOR_GRID_EO.DISCOUNT)),
				BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_EXTERNAL_CAR_ITEM_OTO.DISCOUNT);
		projectionList.add(
				Projections.property(resolvePropertyName(
						carBonusApplicationForGridEntityAlias,
						BCcgEntityMetadata.CAR_BONUS_APPLICATION_FOR_GRID_EO.BONUS)),
				BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_EXTERNAL_CAR_ITEM_OTO.BONUS);
		projectionList.add(
				Projections.property(resolvePropertyName(
						carBonusApplicationForGridEntityAlias,
						BCcgEntityMetadata.CAR_BONUS_APPLICATION_FOR_GRID_EO.EMPLOYEE_CERTIFICATE_NUMBER)),
				BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_EXTERNAL_CAR_ITEM_OTO.EMPLOYEE_CERTIFICATE_NUMBER);
		projectionList.add(
				Projections.property(resolvePropertyName(
						carBonusApplicationForGridEntityAlias,
						BCcgEntityMetadata.CAR_BONUS_APPLICATION_FOR_GRID_EO.AMOUNT)),
				BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_EXTERNAL_CAR_ITEM_OTO.AMOUNT);
		projectionList.add(
				Projections.property(resolvePropertyName(
						carBonusApplicationForGridEntityAlias,
						BCcgEntityMetadata.CAR_BONUS_APPLICATION_FOR_GRID_EO.PAYMENT_NUMBER)),
				BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_EXTERNAL_CAR_ITEM_OTO.PAYMENT_NUMBER);
		projectionList.add(
				Projections.property(resolvePropertyName(
						carBonusApplicationForGridEntityAlias,
						BCcgEntityMetadata.CAR_BONUS_APPLICATION_FOR_GRID_EO.PAYMENT_DATE)),
				BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_EXTERNAL_CAR_ITEM_OTO.PAYMENT_DATE);
		projectionList.add(
				Projections.property(resolvePropertyName(
						carBonusApplicationForGridEntityAlias,
						BCcgEntityMetadata.CAR_BONUS_APPLICATION_FOR_GRID_EO.IS_MORE_PAYMENTS)),
				BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_EXTERNAL_CAR_ITEM_OTO.MORE_PAYMENTS);
		projectionList.add(
				Projections.property(resolvePropertyName(
						carBonusApplicationForGridEntityAlias,
						BCcgEntityMetadata.CAR_BONUS_APPLICATION_FOR_GRID_EO.EXTERNAL_ORDER_NUMBER)),
				BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_EXTERNAL_CAR_ITEM_OTO.EXTERNAL_ORDER_NUMBER);
		projectionList.add(
				Projections.property(resolvePropertyName(
						carBonusApplicationForGridEntityAlias,
						BCcgEntityMetadata.CAR_BONUS_APPLICATION_FOR_GRID_EO.EXTERNAL_ORDER_DATE)),
				BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_EXTERNAL_CAR_ITEM_OTO.EXTERNAL_ORDER_DATE);
		projectionList.add(
				Projections.property(resolvePropertyName(
						carBonusApplicationForGridEntityAlias,
						BCcgEntityMetadata.CAR_BONUS_APPLICATION_FOR_GRID_EO.EXTERNAL_PRODUCTION_ORDER_NUMBER)),
				BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_EXTERNAL_CAR_ITEM_OTO.EXTERNAL_PRODUCTION_ORDER_NUMBER);
		projectionList.add(
				Projections.property(resolvePropertyName(
						carBonusApplicationForGridEntityAlias,
						BCcgEntityMetadata.CAR_BONUS_APPLICATION_FOR_GRID_EO.EXTERNAL_SALES_CONTRACT_NUMBER)),
				BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_EXTERNAL_CAR_ITEM_OTO.EXTERNAL_SALES_CONTRACT_NUMBER);
		projectionList.add(
				Projections.property(resolvePropertyName(
						carBonusApplicationForGridEntityAlias,
						BCcgEntityMetadata.CAR_BONUS_APPLICATION_FOR_GRID_EO.EXTERNAL_SALES_CONTRACT_DATE)),
				BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_EXTERNAL_CAR_ITEM_OTO.EXTERNAL_SALES_CONTRACT_DATE);
		projectionList.add(
				Projections.property(resolvePropertyName(
						carBonusApplicationForGridEntityAlias,
						BCcgEntityMetadata.CAR_BONUS_APPLICATION_FOR_GRID_EO.EXTERNAL_REGISTRATION_DATE)),
				BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_EXTERNAL_CAR_ITEM_OTO.EXTERNAL_REGISTRATION_DATE);
		projectionList.add(
				Projections.property(resolvePropertyName(
						carBonusApplicationForGridEntityAlias,
						BCcgEntityMetadata.CAR_BONUS_APPLICATION_FOR_GRID_EO.EXTERNAL_VIN)),
				BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_EXTERNAL_CAR_ITEM_OTO.EXTERNAL_VIN);
		projectionList.add(
				Projections.property(resolvePropertyName(
						carBonusApplicationForGridEntityAlias,
						BCcgEntityMetadata.CAR_BONUS_APPLICATION_FOR_GRID_EO.EXTERNAL_CAR_LINE_CODE)),
				BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_EXTERNAL_CAR_ITEM_OTO.EXTERNAL_CAR_LINE_CODE);
		projectionList.add(
				Projections.property(resolvePropertyName(
						carBonusApplicationForGridEntityAlias,
						BCcgEntityMetadata.CAR_BONUS_APPLICATION_FOR_GRID_EO.EXTERNAL_CAR_LINE_NAME)),
				BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_EXTERNAL_CAR_ITEM_OTO.EXTERNAL_CAR_LINE_NAME);
		projectionList.add(
				Projections.property(resolvePropertyName(
						carBonusApplicationForGridEntityAlias,
						BCcgEntityMetadata.CAR_BONUS_APPLICATION_FOR_GRID_EO.EXTERNAL_CAR_BODY_CODE)),
				BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_EXTERNAL_CAR_ITEM_OTO.EXTERNAL_CAR_BODY_CODE);
		projectionList.add(
				Projections.property(resolvePropertyName(
						carBonusApplicationForGridEntityAlias,
						BCcgEntityMetadata.CAR_BONUS_APPLICATION_FOR_GRID_EO.EXTERNAL_CAR_DESIGN_CODE)),
				BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_EXTERNAL_CAR_ITEM_OTO.EXTERNAL_CAR_DESIGN_CODE);
		projectionList.add(
				Projections.property(resolvePropertyName(
						carBonusApplicationForGridEntityAlias,
						BCcgEntityMetadata.CAR_BONUS_APPLICATION_FOR_GRID_EO.EXTERNAL_CAR_ENGINE_TYPE)),
				BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_EXTERNAL_CAR_ITEM_OTO.EXTERNAL_CAR_ENGINE_TYPE);
		projectionList.add(
				Projections.property(resolvePropertyName(
						carBonusApplicationForGridEntityAlias,
						BCcgEntityMetadata.CAR_BONUS_APPLICATION_FOR_GRID_EO.EXTERNAL_CAR_GEAR_TYPE)),
				BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_EXTERNAL_CAR_ITEM_OTO.EXTERNAL_CAR_GEAR_TYPE);
		projectionList.add(
				Projections.property(resolvePropertyName(
						carBonusApplicationForGridEntityAlias,
						BCcgEntityMetadata.CAR_BONUS_APPLICATION_FOR_GRID_EO.EXTERNAL_CAR_COUNTRY_CODE)),
				BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_EXTERNAL_CAR_ITEM_OTO.EXTERNAL_CAR_COUNTRY_CODE);
		projectionList.add(
				Projections.property(resolvePropertyName(
						carBonusApplicationForGridEntityAlias,
						BCcgEntityMetadata.CAR_BONUS_APPLICATION_FOR_GRID_EO.EXTERNAL_CAR_CUSTOMER_SEGMENT)),
				BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_EXTERNAL_CAR_ITEM_OTO.EXTERNAL_CAR_CUSTOMER_SEGMENT);
		projectionList.add(
				Projections.property(resolvePropertyName(
						carBonusApplicationForGridEntityAlias,
						BCcgEntityMetadata.CAR_BONUS_APPLICATION_FOR_GRID_EO.EXTERNAL_CAR_MODEL_YEAR)),
				BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_EXTERNAL_CAR_ITEM_OTO.EXTERNAL_CAR_MODEL_YEAR);
		projectionList.add(
				Projections.property(resolvePropertyName(
						carBonusApplicationForGridEntityAlias,
						BCcgEntityMetadata.CAR_BONUS_APPLICATION_FOR_GRID_EO.EXTERNAL_CAR_MODEL_YEAR_VERSION)),
				BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_EXTERNAL_CAR_ITEM_OTO.EXTERNAL_CAR_MODEL_YEAR_VERSION);
		projectionList.add(
				Projections.property(resolvePropertyName(
						carBonusApplicationForGridEntityAlias,
						BCcgEntityMetadata.CAR_BONUS_APPLICATION_FOR_GRID_EO.EXTERNAL_CAR_MODEL_VERSION)),
				BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_EXTERNAL_CAR_ITEM_OTO.EXTERNAL_CAR_MODEL_VERSION);
		projectionList.add(
				Projections.property(resolvePropertyName(
						carBonusApplicationForGridEntityAlias,
						BCcgEntityMetadata.CAR_BONUS_APPLICATION_FOR_GRID_EO.EXTERNAL_CAR_EXTERNAL_EQUIPMENT)),
				BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_EXTERNAL_CAR_ITEM_OTO.EXTERNAL_CAR_EXTERNAL_EQUIPMENT);
		projectionList.add(
				Projections.property(resolvePropertyName(
						carBonusApplicationForGridEntityAlias,
						BCcgEntityMetadata.CAR_BONUS_APPLICATION_FOR_GRID_EO.EXTERNAL_CAR_EXTERNAL_EQUIPMENT_NAME)),
				BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_EXTERNAL_CAR_ITEM_OTO.EXTERNAL_CAR_EXTERNAL_EQUIPMENT_NAME);
		projectionList.add(
				Projections.property(resolvePropertyName(
						carBonusApplicationForGridEntityAlias,
						BCcgEntityMetadata.CAR_BONUS_APPLICATION_FOR_GRID_EO.EXTERNAL_CAR_EXTERNAL_COLOUR_CODE)),
				BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_EXTERNAL_CAR_ITEM_OTO.EXTERNAL_CAR_EXTERNAL_COLOUR_CODE);
		projectionList.add(
				Projections.property(resolvePropertyName(
						carBonusApplicationForGridEntityAlias,
						BCcgEntityMetadata.CAR_BONUS_APPLICATION_FOR_GRID_EO.EXTERNAL_CAR_EXTERNAL_COLOUR_NAME)),
				BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_EXTERNAL_CAR_ITEM_OTO.EXTERNAL_CAR_EXTERNAL_COLOUR_NAME);
		projectionList.add(
				Projections.property(resolvePropertyName(
						carBonusApplicationForGridEntityAlias,
						BCcgEntityMetadata.CAR_BONUS_APPLICATION_FOR_GRID_EO.EXTERNAL_CAR_INTERNAL_EQUIPMENT)),
				BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_EXTERNAL_CAR_ITEM_OTO.EXTERNAL_CAR_INTERNAL_EQUIPMENT);
		projectionList.add(
				Projections.property(resolvePropertyName(
						carBonusApplicationForGridEntityAlias,
						BCcgEntityMetadata.CAR_BONUS_APPLICATION_FOR_GRID_EO.EXTERNAL_CAR_INTERNAL_EQUIPMENT_NAME)),
				BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_EXTERNAL_CAR_ITEM_OTO.EXTERNAL_CAR_INTERNAL_EQUIPMENT_NAME);
		projectionList.add(
				Projections.property(resolvePropertyName(
						carBonusApplicationForGridEntityAlias,
						BCcgEntityMetadata.CAR_BONUS_APPLICATION_FOR_GRID_EO.EXTERNAL_CAR_INTERNAL_COLOUR_CODE)),
				BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_EXTERNAL_CAR_ITEM_OTO.EXTERNAL_CAR_INTERNAL_COLOUR_CODE);
		projectionList.add(
				Projections.property(resolvePropertyName(
						carBonusApplicationForGridEntityAlias,
						BCcgEntityMetadata.CAR_BONUS_APPLICATION_FOR_GRID_EO.EXTERNAL_CAR_INTERNAL_COLOUR_NAME)),
				BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_EXTERNAL_CAR_ITEM_OTO.EXTERNAL_CAR_INTERNAL_COLOUR_NAME);
		projectionList.add(
				Projections.property(resolvePropertyName(
						carBonusApplicationForGridEntityAlias,
						BCcgEntityMetadata.CAR_BONUS_APPLICATION_FOR_GRID_EO.EXTERNAL_CAR_LICENCE_PLATE)),
				BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_EXTERNAL_CAR_ITEM_OTO.EXTERNAL_CAR_LICENCE_PLATE);
		projectionList.add(
				Projections.property(resolvePropertyName(
						carBonusApplicationForGridEntityAlias,
						BCcgEntityMetadata.CAR_BONUS_APPLICATION_FOR_GRID_EO.EXTERNAL_CAR_FUEL_CODE)),
				BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_EXTERNAL_CAR_ITEM_OTO.EXTERNAL_CAR_FUEL_CODE);
		projectionList.add(
				Projections.property(resolvePropertyName(
						carBonusApplicationForGridEntityAlias,
						BCcgEntityMetadata.CAR_BONUS_APPLICATION_FOR_GRID_EO.EXTERNAL_CUSTOMER_CONTRACT_USAGE_TYPE)),
				BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_EXTERNAL_CAR_ITEM_OTO.EXTERNAL_CUSTOMER_CONTRACT_USAGE_TYPE);
		projectionList.add(
				Projections.property(resolvePropertyName(
						carBonusApplicationForGridEntityAlias,
						BCcgEntityMetadata.CAR_BONUS_APPLICATION_FOR_GRID_EO.EXTERNAL_CUSTOMER_CARE_TYPE)),
				BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_EXTERNAL_CAR_ITEM_OTO.EXTERNAL_CUSTOMER_CARE_TYPE);
		projectionList.add(
				Projections.property(resolvePropertyName(
						carBonusApplicationForGridEntityAlias,
						BCcgEntityMetadata.CAR_BONUS_APPLICATION_FOR_GRID_EO.EXTERNAL_CUSTOMER_SALUTATION_TYPE)),
				BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_EXTERNAL_CAR_ITEM_OTO.EXTERNAL_CUSTOMER_SALUTATION_TYPE);
		projectionList.add(
				Projections.property(resolvePropertyName(
						carBonusApplicationForGridEntityAlias,
						BCcgEntityMetadata.CAR_BONUS_APPLICATION_FOR_GRID_EO.EXTERNAL_CUSTOMER_NAME1)),
				BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_EXTERNAL_CAR_ITEM_OTO.EXTERNAL_CUSTOMER_NAME1);
		projectionList.add(
				Projections.property(resolvePropertyName(
						carBonusApplicationForGridEntityAlias,
						BCcgEntityMetadata.CAR_BONUS_APPLICATION_FOR_GRID_EO.EXTERNAL_CUSTOMER_NAME2)),
				BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_EXTERNAL_CAR_ITEM_OTO.EXTERNAL_CUSTOMER_NAME2);
		projectionList.add(
				Projections.property(resolvePropertyName(
						carBonusApplicationForGridEntityAlias,
						BCcgEntityMetadata.CAR_BONUS_APPLICATION_FOR_GRID_EO.EXTERNAL_CUSTOMER_STREET_AND_NUMBER)),
				BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_EXTERNAL_CAR_ITEM_OTO.EXTERNAL_STREET_AND_NUMBER);
		projectionList.add(
				Projections.property(resolvePropertyName(
						carBonusApplicationForGridEntityAlias,
						BCcgEntityMetadata.CAR_BONUS_APPLICATION_FOR_GRID_EO.EXTERNAL_CUSTOMER_STREET_AND_NUMBER2)),
				BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_EXTERNAL_CAR_ITEM_OTO.EXTERNAL_STREET_AND_NUMBER2);
		projectionList.add(
				Projections.property(resolvePropertyName(
						carBonusApplicationForGridEntityAlias,
						BCcgEntityMetadata.CAR_BONUS_APPLICATION_FOR_GRID_EO.EXTERNAL_CUSTOMER_CITY)),
				BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_EXTERNAL_CAR_ITEM_OTO.EXTERNAL_CITY);
		projectionList.add(
				Projections.property(resolvePropertyName(
						carBonusApplicationForGridEntityAlias,
						BCcgEntityMetadata.CAR_BONUS_APPLICATION_FOR_GRID_EO.EXTERNAL_CUSTOMER_ZIP)),
				BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_EXTERNAL_CAR_ITEM_OTO.EXTERNAL_ZIP);
		projectionList.add(
				Projections.property(resolvePropertyName(
						carBonusApplicationForGridEntityAlias,
						BCcgEntityMetadata.CAR_BONUS_APPLICATION_FOR_GRID_EO.EXTERNAL_CUSTOMER_REGION)),
				BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_EXTERNAL_CAR_ITEM_OTO.EXTERNAL_REGION);
		projectionList.add(
				Projections.property(resolvePropertyName(
						carBonusApplicationForGridEntityAlias,
						BCcgEntityMetadata.CAR_BONUS_APPLICATION_FOR_GRID_EO.EXTERNAL_CUSTOMER_COUNTRY)),
				BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_EXTERNAL_CAR_ITEM_OTO.EXTERNAL_COUNTRY);
		projectionList.add(
				Projections.property(resolvePropertyName(
						carBonusApplicationForGridEntityAlias,
						BCcgEntityMetadata.CAR_BONUS_APPLICATION_FOR_GRID_EO.EXTERNAL_CUSTOMER_PHONE)),
				BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_EXTERNAL_CAR_ITEM_OTO.EXTERNAL_PHONE);
		projectionList.add(
				Projections.property(resolvePropertyName(
						carBonusApplicationForGridEntityAlias,
						BCcgEntityMetadata.CAR_BONUS_APPLICATION_FOR_GRID_EO.EXTERNAL_CUSTOMER_BIRTHDAY)),
				BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_EXTERNAL_CAR_ITEM_OTO.EXTERNAL_BIRTHDAY);
		projectionList.add(
				Projections.property(resolvePropertyName(
						carBonusApplicationForGridEntityAlias,
						BCcgEntityMetadata.CAR_BONUS_APPLICATION_FOR_GRID_EO.EXTERNAL_DEALER_NUMBER)),
				BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_EXTERNAL_CAR_ITEM_OTO.EXTERNAL_DEALER_NUMBER);
		projectionList.add(
				Projections.property(resolvePropertyName(
						carBonusApplicationForGridEntityAlias,
						BCcgEntityMetadata.CAR_BONUS_APPLICATION_FOR_GRID_EO.EXTERNAL_DEALER_SUBSIDIARY_NUMBER)),
				BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_EXTERNAL_CAR_ITEM_OTO.EXTERNAL_DEALER_SUBSIDIARY_NUMBER);
		projectionList.add(
				Projections.property(resolvePropertyName(
						carBonusApplicationForGridEntityAlias,
						BCcgEntityMetadata.CAR_BONUS_APPLICATION_FOR_GRID_EO.EXTERNAL_SALESMAN_NUMBER)),
				BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_EXTERNAL_CAR_ITEM_OTO.EXTERNAL_SALESMAN_NUMBER);

		return projectionList;
	}

	@Override
	protected void addDefaultOrder(DetachedCriteria aCriteria) {
		aCriteria.addOrder(Order.asc(resolvePropertyName(
				carBonusApplicationForGridEntityAlias,
				BCcgEntityMetadata.CAR_BONUS_APPLICATION_FOR_GRID_EO.SALES_CONTRACT_DATE)));
		aCriteria.addOrder(Order.asc(resolvePropertyName(
				carBonusApplicationForGridEntityAlias,
				BCcgEntityMetadata.CAR_BONUS_APPLICATION_FOR_GRID_EO.CAR_BONUS_APPLICATION_ID)));
	}
}
