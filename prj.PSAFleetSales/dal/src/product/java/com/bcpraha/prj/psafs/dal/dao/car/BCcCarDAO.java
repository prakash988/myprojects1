package com.bcpraha.prj.psafs.dal.dao.car;

import static com.bcpraha.common.hibernate.criterion.BCsCriteriaUtils.resolvePropertyName;
import static com.bcpraha.common.hibernate.criterion.BCsCriteriaUtils.resolveSqlPropertyName;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Collection;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.LockMode;
import org.hibernate.criterion.Conjunction;
import org.hibernate.criterion.Criterion;
import org.hibernate.criterion.DetachedCriteria;
import org.hibernate.criterion.Disjunction;
import org.hibernate.criterion.MatchMode;
import org.hibernate.criterion.Order;
import org.hibernate.criterion.ProjectionList;
import org.hibernate.criterion.Projections;
import org.hibernate.criterion.Restrictions;
import org.hibernate.criterion.Subqueries;
import org.hibernate.sql.JoinType;
import org.hibernate.transform.Transformers;
import org.hibernate.type.DateType;
import org.hibernate.type.IntegerType;
import org.hibernate.type.StringType;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.stereotype.Repository;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.hibernate.criterion.BCsCriteriaUtils;
import com.bcpraha.common.hibernate.criterion.BCsRestrictions;
import com.bcpraha.common.hibernate.criterion.BCsSqlProjections;
import com.bcpraha.common.hibernate.criterion.BCsSqlRestrictions;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.common.util.filter.BCsFilterUtils;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarBonusApplicationFaultType;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarBonusApplicationState;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelAttributeState;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelAttributeType;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelType;
import com.bcpraha.prj.psafs.bl.common.customer.BCiCustomerDealerCondition;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerContractState;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerType;
import com.bcpraha.prj.psafs.bl.common.to.admin.BCcgdCarModelFlatItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.admin.BCcgdCarModelSetItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.admin.BCiCarModelFlatItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.admin.BCiCarModelSetItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.car.BCcgdCarBonusApplicationAdvertisingSubsidyItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.car.BCcgdCarBonusApplicationExternalCarItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.car.BCcgdCarBonusApplicationItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.car.BCcgdExternalCarItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.car.BCiCarBonusApplicationAdvertisingSubsidyItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.car.BCiCarBonusApplicationExternalCarItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.car.BCiCarBonusApplicationItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.car.BCiExternalCarItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiRecordPositionInResultSetOTO;
import com.bcpraha.prj.psafs.dal.dao.common.BCcCommonDAO;
import com.bcpraha.prj.psafs.dal.dao.common.BCsCommonDaoUtils;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarBonusApplicationAdvertisingSubsidyExportEO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarBonusApplicationBankProductEO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarBonusApplicationEO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarBonusApplicationFaultEO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarBonusApplicationLogEO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarBonusApplicationNumberSequenceEO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarBonusApplicationPaymentEO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarBonusApplicationSpecialBonusEO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelAttributeEO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelNumberSequenceEO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelSetEO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelSetItemEO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcVehicleSegmentEO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCarBodyEO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCarCountryEO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCarCustomerSegmentEO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCarDesignEO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCarEO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCarEngineEO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCarFuelEO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCarGearBoxEO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCarLcdvCodeEO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCarLineEO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCarModelVersionEO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCarTaxEO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCarUtilizationEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerSalesTargetEO;
import com.bcpraha.prj.psafs.dal.eo.customer.contract.BCcCustomerContractConditionCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.customer.contract.BCcCustomerContractConditionEO;
import com.bcpraha.prj.psafs.dal.eo.customer.contract.BCcCustomerContractEO;
import com.bcpraha.prj.psafs.dal.eo.dealer.BCcDealerEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMandantEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgEntityMetadata;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcCarDAO}
 * </p>
 * <p>
 * Description: Car DAO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 378 $
 * @date 10.2.2013 14:45:03
 */
@Repository
public class BCcCarDAO extends BCcCommonDAO implements BCiCarDAO {

	/* Car model */

	@Override
	public BCcCarModelEO getCarModel(BCcDataId aCarModelId, LockMode aLockMode) {
		BCcCarModelEO carModelEO = resolveData(BCcCarModelEO.class, aCarModelId, aLockMode);
		return carModelEO;
	}

	@Override
	public BCcCarModelEO findLastCarModelByName(BCcDataId aMandantId, String aCarModelName) {

		DetachedCriteria criteria = DetachedCriteria.forClass(BCcCarModelEO.class, "cm");

		criteria.add(Restrictions.eq(
				resolvePropertyName(
						"cm",
						BCcgEntityMetadata.CAR_MODEL_EO.MANDANT,
						BCcgEntityMetadata.MANDANT_EO.MANDANT_ID),
				aMandantId));

		criteria.add(Restrictions.eq(resolvePropertyName("cm", BCcgEntityMetadata.CAR_MODEL_EO.CAR_MODEL_NAME), aCarModelName));

		List<BCcCarModelEO> list = findAll(criteria);

		BCcCarModelEO carModelEO = list.stream().max(Comparator.comparing(BCcCarModelEO::getYear)).orElse(null);
		return carModelEO;
	}

	@Override
	public BCcCarModelEO findCarModelByCode(BCcDataId aMandantId, String aCarModelCode) {

		DetachedCriteria criteria = DetachedCriteria.forClass(BCcCarModelEO.class, "cm");

		criteria.add(Restrictions.eq(
				resolvePropertyName(
						"cm",
						BCcgEntityMetadata.CAR_MODEL_EO.MANDANT,
						BCcgEntityMetadata.MANDANT_EO.MANDANT_ID),
				aMandantId));

		criteria.add(Restrictions.eq(resolvePropertyName("cm", BCcgEntityMetadata.CAR_MODEL_EO.CAR_MODEL_CODE), aCarModelCode));

		BCcCarModelEO carModelEO = findUniqueByCriteria(BCcCarModelEO.class, false, criteria);

		return carModelEO;
	}

	@Override
	public BCcCarModelEO findCarModelByName(
			BCcDataId aMandantId,
			Integer aYear,
			BCnCarModelType aCarModelType,
			String aCarModelName) {

		DetachedCriteria criteria = DetachedCriteria.forClass(BCcCarModelEO.class, "cm");
		criteria.add(Restrictions.eq(resolvePropertyName("cm", BCcgEntityMetadata.CAR_MODEL_EO.CAR_MODEL_NAME), aCarModelName));
		criteria.add(Restrictions.eq(resolvePropertyName("cm", BCcgEntityMetadata.CAR_MODEL_EO.YEAR), aYear));
		criteria.add(Restrictions.eq(resolvePropertyName("cm", BCcgEntityMetadata.CAR_MODEL_EO.CAR_MODEL_TYPE), aCarModelType));

		criteria.add(Restrictions.eq(
				resolvePropertyName(
						"cm",
						BCcgEntityMetadata.CAR_MODEL_EO.MANDANT,
						BCcgEntityMetadata.MANDANT_EO.MANDANT_ID),
				aMandantId));

		BCcCarModelEO carModelEO = findUniqueByCriteria(BCcCarModelEO.class, false, criteria);
		return carModelEO;
	}

	@Override
	public BCcCarModelEO insertCarModel(BCcCarModelEO aCarModelEO) {
		BCcCarModelEO carModelEO = insertData(aCarModelEO, true);
		return carModelEO;
	}

	@Override
	public void deleteCarModel(BCcCarModelEO aCarModelEO) {
		deleteData(aCarModelEO);
	}

	@Override
	public BCcCarModelAttributeEO insertCarModelAttribute(BCcCarModelAttributeEO aCarModelAttributeEO) {
		BCcCarModelAttributeEO carModelAttributeEO = insertData(aCarModelAttributeEO, true);
		carModelAttributeEO.getCarModel().getCarModelAttributeCollection().add(carModelAttributeEO);

		return carModelAttributeEO;
	}

	@Override
	public void deleteCarModelAttribute(BCcCarModelAttributeEO aCarModelAttributeEO) {
		aCarModelAttributeEO.getCarModel().getCarModelAttributeCollection().remove(aCarModelAttributeEO);

		deleteData(aCarModelAttributeEO);
	}

	@Override
	public boolean resolveIsCarModelReferenced(BCcDataId aCarModelId) {

		Class<?>[] entityClasses = new Class<?>[] {
				BCcCustomerContractConditionCarModelEO.class,
				BCcCarModelSetItemEO.class
		};

		String[] foreignKeyFieldNames = new String[] {
				BCcgEntityMetadata.CUSTOMER_CONTRACT_CONDITION_CAR_MODEL_EO.CAR_MODEL,
				BCcgEntityMetadata.CAR_MODEL_SET_ITEM_EO.CAR_MODEL
		};

		boolean referenced = BCsCommonDaoUtils.resolveIsDataReferenced(
				entityClasses,
				foreignKeyFieldNames,
				BCcgEntityMetadata.CAR_MODEL_EO.CAR_MODEL_ID,
				aCarModelId,
				getSafeHibernateTemplate());

		return referenced;
	}

	@Override
	public boolean resolveIsCarModelUsed(BCcDataId aCarModelId) {

		boolean isUsed = BCsCommonDaoUtils.resolveIsDataReferenced(
				BCcCarModelSetItemEO.class,
				BCcgEntityMetadata.CAR_MODEL_SET_ITEM_EO.CAR_MODEL,
				BCcgEntityMetadata.CAR_MODEL_EO.CAR_MODEL_ID,
				aCarModelId,
				getSafeHibernateTemplate());

		return isUsed;
	}

	@Override
	public String generateCarModelCode(
			BCcMandantEO aMandant,
			BCnCarModelType aCarModelType,
			Integer aYear) {

		BCcCarModelNumberSequenceEO carModelNumberSequenceEO = findOrCreateCarModelNumberSequence(
				aMandant.getMandantId(),
				aCarModelType,
				aYear);
		Integer carModelNumber = carModelNumberSequenceEO.getNextCarModelNumber();
		carModelNumberSequenceEO.setNextCarModelNumber(carModelNumber + 1);

		return String.format("%d-%s-%s%05d", aYear, aCarModelType.getItemCode(), aMandant.getMandantCode(), carModelNumber);
	}

	/**
	 * Finds car model number sequence for the mandant. This one method is used for generating carModelCode and carModelSetCode.
	 *
	 * @param aMandantId Identifier of the mandant
	 * @param aYear year
	 * @return car model number sequence
	 */
	private BCcCarModelNumberSequenceEO findOrCreateCarModelNumberSequence(
			BCcDataId aMandantId,
			BCnCarModelType aCarModelType,
			Integer aYear) {
		DetachedCriteria criteria = DetachedCriteria.forClass(BCcCarModelNumberSequenceEO.class, "cmn");

		criteria.add(Restrictions.eq(
				resolvePropertyName(
						"cmn",
						BCcgEntityMetadata.CAR_MODEL_NUMBER_SEQUENCE_EO.MANDANT,
						BCcgEntityMetadata.MANDANT_EO.MANDANT_ID),
				aMandantId));

		criteria.add(Restrictions.eq(
				resolvePropertyName("cmn", BCcgEntityMetadata.CAR_MODEL_NUMBER_SEQUENCE_EO.CAR_MODEL_TYPE),
				aCarModelType));

		criteria.add(Restrictions.eq(resolvePropertyName("cmn", BCcgEntityMetadata.CAR_MODEL_NUMBER_SEQUENCE_EO.YEAR), aYear));

		BCcCarModelNumberSequenceEO carModelNumberSequenceEO = findUniqueByCriteria(
				BCcCarModelNumberSequenceEO.class,
				false,
				criteria);
		if (carModelNumberSequenceEO == null) {
			Integer initialCarModelNumber = 1;
			BCcMandantEO mandantEO = resolveData(BCcMandantEO.class, aMandantId, LockMode.NONE);

			carModelNumberSequenceEO = new BCcCarModelNumberSequenceEO();
			carModelNumberSequenceEO.setMandant(mandantEO);
			carModelNumberSequenceEO.setCarModelType(aCarModelType);
			carModelNumberSequenceEO.setYear(aYear);
			carModelNumberSequenceEO.setNextCarModelNumber(initialCarModelNumber);
			carModelNumberSequenceEO.setNextCarModelSetNumber(initialCarModelNumber);
			carModelNumberSequenceEO = insertData(carModelNumberSequenceEO, true);
		}

		return carModelNumberSequenceEO;
	}

	@Override
	public List<BCcCarModelEO> getCarModelList(Collection<BCcDataId> aCarModelIdCollection) {

		DetachedCriteria criteria = DetachedCriteria.forClass(BCcCarModelEO.class, "cm");

		if (aCarModelIdCollection != null && !aCarModelIdCollection.isEmpty()) {
			criteria.add(BCsRestrictions.createInCriterion(
					resolvePropertyName("cm", BCcgEntityMetadata.CAR_MODEL_EO.CAR_MODEL_ID),
					aCarModelIdCollection));
		}

		List<BCcCarModelEO> carModelList = findAll(criteria);
		return carModelList;
	}

	@Override
	public List<BCcCarModelEO> getCarModelList(
			BCcDataId aMandantId,
			Integer aYear,
			BCnCarModelType aCarModelType,
			String aLcdvCodePrefix,
			String aCarUtilizationCode,
			Collection<BCcDataId> aExcludedCarModelIdCollection,
			String aSearchPattern) {

		DetachedCriteria criteria = DetachedCriteria.forClass(BCcCarModelEO.class, "cm");

		if (aMandantId != null) {
			criteria.add(Restrictions.eq(
					resolvePropertyName(
							"cm",
							BCcgEntityMetadata.CAR_MODEL_EO.MANDANT,
							BCcgEntityMetadata.MANDANT_EO.MANDANT_ID),
					aMandantId));
		}

		if (aYear != null) {
			criteria.add(Restrictions.eq(resolvePropertyName("cm", BCcgEntityMetadata.CAR_MODEL_EO.YEAR), aYear));
		}

		if (aCarModelType != null) {
			criteria.add(Restrictions.eq(resolvePropertyName("cm", BCcgEntityMetadata.CAR_MODEL_EO.CAR_MODEL_TYPE), aCarModelType));
		}

		if (StringUtils.isNotEmpty(aLcdvCodePrefix)) {
			criteria.add(Restrictions.ilike(
					resolvePropertyName("cm", BCcgEntityMetadata.CAR_MODEL_EO.LCDV_CODE),
					aLcdvCodePrefix,
					MatchMode.START));
		}

		if (aCarUtilizationCode != null) {
			DetachedCriteria subCriteria = DetachedCriteria.forClass(BCcCarModelAttributeEO.class, "cma");

			subCriteria.add(Restrictions.eqProperty(
					resolvePropertyName("cm", BCcgEntityMetadata.CAR_MODEL_EO.CAR_MODEL_ID),
					resolvePropertyName("cma", BCcgEntityMetadata.CAR_MODEL_ATTRIBUTE_EO.CAR_MODEL, BCcgEntityMetadata.CAR_MODEL_EO.CAR_MODEL_ID)
			));

			subCriteria.add(Restrictions.eq(
					resolvePropertyName("cma", BCcgEntityMetadata.CAR_MODEL_ATTRIBUTE_EO.ATTRIBUTE_TYPE),
					BCnCarModelAttributeType.UTILIZATION
			));

			subCriteria.add(Restrictions.eq(
					resolvePropertyName("cma", BCcgEntityMetadata.CAR_MODEL_ATTRIBUTE_EO.VALUE),
					aCarUtilizationCode
			));

			subCriteria.setProjection(Projections.id());
			criteria.add(Subqueries.exists(subCriteria));
		}

		if (aExcludedCarModelIdCollection != null && !aExcludedCarModelIdCollection.isEmpty()) {
			criteria.add(Restrictions.not(BCsRestrictions.createInCriterion(
					resolvePropertyName("cm", BCcgEntityMetadata.CAR_MODEL_EO.CAR_MODEL_ID),
					aExcludedCarModelIdCollection)));
		}

		if (StringUtils.isNotEmpty(aSearchPattern)) {
			criteria.add(Restrictions.ilike(
					resolvePropertyName("cm", BCcgEntityMetadata.CAR_MODEL_EO.CAR_MODEL_NAME),
					aSearchPattern,
					MatchMode.ANYWHERE));
		}

		List<BCcCarModelEO> list = findAll(criteria);

		return list;
	}

	@Override
	public List<BCcCarModelEO> getCarModelList(BCcDataId aMandantId, BCnCarModelType aCarModelType, Collection<String> aLcdvCodeCollection) {
		DetachedCriteria criteria = DetachedCriteria.forClass(BCcCarModelEO.class, "cm");

		if (aMandantId != null) {
			criteria.add(Restrictions.eq(resolvePropertyName(
					"cm",
					BCcgEntityMetadata.CAR_MODEL_EO.MANDANT,
					BCcgEntityMetadata.MANDANT_EO.MANDANT_ID), aMandantId));
		}

		if (aCarModelType != null) {
			criteria.add(Restrictions.eq(resolvePropertyName("cm", BCcgEntityMetadata.CAR_MODEL_EO.CAR_MODEL_TYPE), aCarModelType));
		}

		if (aLcdvCodeCollection != null) {
			criteria.add(BCsRestrictions.createInCriterion(
					resolvePropertyName("cm", BCcgEntityMetadata.CAR_MODEL_EO.LCDV_CODE),
					aLcdvCodeCollection,
					false));
		}

		List<BCcCarModelEO> carModelList = findAll(criteria);

		return carModelList;
	}

	@Override
	public List<BCcCarModelEO> getCarModelList(BCcDataId aCarModelSetId, Collection<String> aLcdvCodeCollection) {
		DetachedCriteria criteria = DetachedCriteria.forClass(BCcCarModelEO.class, "cm");

		if (aCarModelSetId != null) {

			criteria.createAlias(resolvePropertyName("cm", BCcgEntityMetadata.CAR_MODEL_EO.CAR_MODEL_SET_ITEM_COLLECTION), "cmsi");

			criteria.add(Restrictions.eq(resolvePropertyName(
					"cmsi",
					BCcgEntityMetadata.CAR_MODEL_SET_ITEM_EO.CAR_MODEL_SET,
					BCcgEntityMetadata.CAR_MODEL_SET_EO.CAR_MODEL_SET_ID), aCarModelSetId));
		}

		if (aLcdvCodeCollection != null) {
			criteria.add(BCsRestrictions.createInCriterion(
					resolvePropertyName("cm", BCcgEntityMetadata.CAR_MODEL_EO.LCDV_CODE),
					aLcdvCodeCollection,
					false));
		}

		List<BCcCarModelEO> carModelList = findAll(criteria);

		return carModelList;
	}

	@Override
	public List<BCcCarModelEO> getCarModelListInSimilarCollection(BCcDataId aMandantId, Integer aMinimalSimilarLcdvCodeCount) {

		DetachedCriteria carModelCriteria = DetachedCriteria.forClass(BCcCarModelEO.class, "cm");

		if (aMandantId != null) {
			carModelCriteria.add(Restrictions.eq(resolvePropertyName(
					"cm",
					BCcgEntityMetadata.CAR_MODEL_EO.MANDANT,
					BCcgEntityMetadata.MANDANT_EO.MANDANT_ID), aMandantId));
		}

		if (aMinimalSimilarLcdvCodeCount != null) {
			DetachedCriteria externalCarLcdvCodeCriteria1 = DetachedCriteria.forClass(BCcExternalCarLcdvCodeEO.class, "eclc1");

			DetachedCriteria externalCarLcdvCodeCriteria2 = DetachedCriteria.forClass(BCcExternalCarLcdvCodeEO.class, "eclc2");

			if (aMandantId != null) {
				externalCarLcdvCodeCriteria1.add(Restrictions.eq(resolvePropertyName(
						"eclc1",
						BCcgEntityMetadata.EXTERNAL_CAR_LCDV_CODE_EO.MANDANT,
						BCcgEntityMetadata.MANDANT_EO.MANDANT_ID), aMandantId));

				externalCarLcdvCodeCriteria2.add(Restrictions.eq(resolvePropertyName(
						"eclc2",
						BCcgEntityMetadata.EXTERNAL_CAR_LCDV_CODE_EO.MANDANT,
						BCcgEntityMetadata.MANDANT_EO.MANDANT_ID), aMandantId));
			}

			externalCarLcdvCodeCriteria2.add(Restrictions.and(
					Restrictions.eqProperty(
							resolvePropertyName("eclc1", BCcgEntityMetadata.EXTERNAL_CAR_LCDV_CODE_EO.MANDANT, BCcgEntityMetadata.MANDANT_EO.MANDANT_ID),
							resolvePropertyName("eclc2", BCcgEntityMetadata.EXTERNAL_CAR_LCDV_CODE_EO.MANDANT, BCcgEntityMetadata.MANDANT_EO.MANDANT_ID)),
					Restrictions.eqProperty(
							resolvePropertyName("eclc1", BCcgEntityMetadata.EXTERNAL_CAR_LCDV_CODE_EO.CAR_MODEL_VERSION_NAME),
							resolvePropertyName("eclc2", BCcgEntityMetadata.EXTERNAL_CAR_LCDV_CODE_EO.CAR_MODEL_VERSION_NAME))));

			externalCarLcdvCodeCriteria2.setProjection(Projections.count(resolvePropertyName(
					"eclc2",
					BCcgEntityMetadata.EXTERNAL_CAR_LCDV_CODE_EO.EXTERNAL_CAR_LCDV_CODE_ID)));

			externalCarLcdvCodeCriteria1.add(Subqueries.ge(aMinimalSimilarLcdvCodeCount.longValue(), externalCarLcdvCodeCriteria2));

			externalCarLcdvCodeCriteria1.add((Restrictions.and(
					Restrictions.eqProperty(
							resolvePropertyName("eclc1", BCcgEntityMetadata.EXTERNAL_CAR_LCDV_CODE_EO.MANDANT, BCcgEntityMetadata.MANDANT_EO.MANDANT_ID),
							resolvePropertyName("cm", BCcgEntityMetadata.CAR_MODEL_EO.MANDANT, BCcgEntityMetadata.MANDANT_EO.MANDANT_ID)),
					Restrictions.eqProperty(
							resolvePropertyName("eclc1", BCcgEntityMetadata.EXTERNAL_CAR_LCDV_CODE_EO.LCDV_CODE),
							resolvePropertyName("cm", BCcgEntityMetadata.CAR_MODEL_EO.LCDV_CODE)))));

			externalCarLcdvCodeCriteria1.setProjection(Projections.id());
			carModelCriteria.add(Subqueries.exists(externalCarLcdvCodeCriteria1));
		}

		List<BCcCarModelEO> carModelList = findAll(carModelCriteria);

		return carModelList;
	}

	@Override
	public List<BCiCarModelFlatItemOTO> getCarModelItemList(
			BCcDataId aMandantId,
			BCiDataFilterITO<?> aDataFilter) {

		BCcCarModelForGridCriteriaBuilder criteriaBuilder = createCarModelForGridCriteriaBuilder(aMandantId);
		DetachedCriteria criteria = criteriaBuilder.buildCriteria(null, aDataFilter, true, true);
		criteria.setResultTransformer(Transformers.aliasToBean(BCcgdCarModelFlatItemOTO.class));

		List<BCiCarModelFlatItemOTO> list = findByCriteria(criteria, aDataFilter);

		return list;
	}

	@Override
	public Long getCarModelItemCount(BCcDataId aMandantId, BCiDataFilterITO<?> aDataFilter) {
		BCcCarModelForGridCriteriaBuilder criteriaBuilder = createCarModelForGridCriteriaBuilder(aMandantId);
		DetachedCriteria criteria = criteriaBuilder.buildCriteria(null, aDataFilter, false, false);
		Long count = this.getCount(criteria);
		return count;
	}

	private BCcCarModelForGridCriteriaBuilder createCarModelForGridCriteriaBuilder(BCcDataId aMandantId) {
		return new BCcCarModelForGridCriteriaBuilder(aMandantId);
	}

	/* Car model set */

	@Override
	public BCcCarModelSetEO getCarModelSet(BCcDataId aCarModelSetId, LockMode aLockMode) {
		BCcCarModelSetEO carModelSetEO = resolveData(BCcCarModelSetEO.class, aCarModelSetId, aLockMode);
		return carModelSetEO;
	}

	@Override
	public BCcCarModelSetEO findCarModelSet(BCcDataId aMandantId, String aCarModelSetCode) {

		DetachedCriteria criteria = DetachedCriteria.forClass(BCcCarModelSetEO.class, "cms");

		criteria.add(Restrictions.eq(
				resolvePropertyName(
						"cms",
						BCcgEntityMetadata.CAR_MODEL_SET_EO.MANDANT,
						BCcgEntityMetadata.MANDANT_EO.MANDANT_ID),
				aMandantId));

		criteria.add(Restrictions.eq(resolvePropertyName("cms", BCcgEntityMetadata.CAR_MODEL_SET_EO.CAR_MODEL_SET_CODE), aCarModelSetCode));

		BCcCarModelSetEO carModelSetEO = findUniqueByCriteria(BCcCarModelSetEO.class, false, criteria);
		return carModelSetEO;
	}

	@Override
	public BCcCarModelSetEO findCarModelSetByName(BCcDataId aMandantId, Integer aYear, String aCarModelSetName) {
		DetachedCriteria criteria = DetachedCriteria.forClass(BCcCarModelSetEO.class, "cms");
		criteria.add(Restrictions.eq(resolvePropertyName("cms", BCcgEntityMetadata.CAR_MODEL_SET_EO.CAR_MODEL_SET_NAME), aCarModelSetName));
		criteria.add(Restrictions.eq(resolvePropertyName("cms", BCcgEntityMetadata.CAR_MODEL_SET_EO.YEAR), aYear));

		criteria.add(Restrictions.eq(
				resolvePropertyName(
						"cms",
						BCcgEntityMetadata.CAR_MODEL_SET_EO.MANDANT,
						BCcgEntityMetadata.MANDANT_EO.MANDANT_ID),
				aMandantId));

		BCcCarModelSetEO carModelSetEO = findUniqueByCriteria(BCcCarModelSetEO.class, false, criteria);
		return carModelSetEO;
	}

	@Override
	public BCcCarModelSetEO insertCarModelSet(BCcCarModelSetEO aCarModelSetEO) {
		BCcCarModelSetEO carModelSetEO = insertData(aCarModelSetEO, true);
		return carModelSetEO;
	}

	@Override
	public void deleteCarModelSet(BCcCarModelSetEO aCarModelSetEO) {
		deleteData(aCarModelSetEO);
	}

	@Override
	public boolean resolveIsCarModelSetReferenced(BCcDataId aCarModelSetId) {

		Class<?>[] entityClasses = new Class<?>[] {
				BCcCustomerContractConditionEO.class
		};

		String[] foreignKeyFieldNames = new String[] {
				BCcgEntityMetadata.CUSTOMER_CONTRACT_CONDITION_EO.CAR_MODEL_SET
		};

		boolean referenced = BCsCommonDaoUtils.resolveIsDataReferenced(
				entityClasses,
				foreignKeyFieldNames,
				BCcgEntityMetadata.CAR_MODEL_SET_EO.CAR_MODEL_SET_ID,
				aCarModelSetId,
				getHibernateTemplate());

		return referenced;
	}

	@Override
	public boolean resolveIsCarModelSetUsed(BCcDataId aCarModelSetId) {

		boolean isUsed = BCsCommonDaoUtils.resolveIsDataReferenced(
				BCcCustomerContractConditionEO.class,
				BCcgEntityMetadata.CUSTOMER_CONTRACT_CONDITION_EO.CAR_MODEL_SET,
				BCcgEntityMetadata.CAR_MODEL_SET_EO.CAR_MODEL_SET_ID,
				aCarModelSetId,
				getSafeHibernateTemplate());

		return isUsed;
	}

	@Override
	public List<BCiCarModelSetItemOTO> getCarModelSetItemList(
			BCcDataId aMandantId,
			BCiDataFilterITO<?> aDataFilter) {

		BCcCarModelSetForGridCriteriaBuilder criteriaBuilder = createCarModelSetForGridCriteriaBuilder(aMandantId);
		DetachedCriteria criteria = criteriaBuilder.buildCriteria(null, aDataFilter, true, true);
		criteria.setResultTransformer(Transformers.aliasToBean(BCcgdCarModelSetItemOTO.class));

		List<BCiCarModelSetItemOTO> list = findByCriteria(criteria, aDataFilter);

		return list;
	}

	@Override
	public Long getCarModelSetItemCount(BCcDataId aMandantId, BCiDataFilterITO<?> aDataFilter) {
		BCcCarModelSetForGridCriteriaBuilder criteriaBuilder = createCarModelSetForGridCriteriaBuilder(aMandantId);
		DetachedCriteria criteria = criteriaBuilder.buildCriteria(null, aDataFilter, false, false);
		Long count = this.getCount(criteria);
		return count;
	}

	private BCcCarModelSetForGridCriteriaBuilder createCarModelSetForGridCriteriaBuilder(BCcDataId aMandantId) {
		return new BCcCarModelSetForGridCriteriaBuilder(aMandantId);
	}

	@Override
	public String generateCarModelSetCode(
			BCcMandantEO aMandant,
			BCnCarModelType aCarModelSetType,
			Integer aYear) {

		BCcCarModelNumberSequenceEO carModelNumberSequenceEO = findOrCreateCarModelNumberSequence(
				aMandant.getMandantId(),
				aCarModelSetType,
				aYear);
		Integer carModelSetNumber = carModelNumberSequenceEO.getNextCarModelSetNumber();
		carModelNumberSequenceEO.setNextCarModelSetNumber(carModelSetNumber + 1);

		return String.format("%d-%s-%s%03d", aYear, aCarModelSetType.getItemCode(), aMandant.getMandantCode(), carModelSetNumber);
	}

	@Override
	public List<BCcCarModelSetEO> getCarModelSetList(
			BCcDataId aMandantId,
			Integer aYear,
			BCnCarModelType aCarModelSetType) {

		DetachedCriteria criteria = DetachedCriteria.forClass(BCcCarModelSetEO.class, "cms");

		if (aMandantId != null) {
			criteria.add(Restrictions.eq(
					resolvePropertyName(
							"cms",
							BCcgEntityMetadata.CAR_MODEL_SET_EO.MANDANT,
							BCcgEntityMetadata.MANDANT_EO.MANDANT_ID),
					aMandantId));
		}

		if (aYear != null) {
			criteria.add(Restrictions.eq(resolvePropertyName("cms", BCcgEntityMetadata.CAR_MODEL_SET_EO.YEAR), aYear));
		}

		if (aCarModelSetType != null) {
			criteria.add(Restrictions.eq(resolvePropertyName("cms", BCcgEntityMetadata.CAR_MODEL_SET_EO.CAR_MODEL_SET_TYPE), aCarModelSetType));
		}

		List<BCcCarModelSetEO> list = findAll(criteria);

		return list;
	}

	@Override
	public List<Integer> getCarModelSetYearList(
			BCcDataId aMandantId, BCnCarModelType aCarModelSetType, BCnCustomerContractState aCustomerContractState) {

		DetachedCriteria criteria = DetachedCriteria.forClass(BCcCarModelSetEO.class, "cms");

		if (aMandantId != null) {
			criteria.add(Restrictions.eq(
					resolvePropertyName(
							"cms",
							BCcgEntityMetadata.CAR_MODEL_SET_EO.MANDANT,
							BCcgEntityMetadata.MANDANT_EO.MANDANT_ID),
					aMandantId));
		}

		if (aCarModelSetType != null) {
			criteria.add(Restrictions.eq(resolvePropertyName("cms", BCcgEntityMetadata.CAR_MODEL_SET_EO.CAR_MODEL_SET_TYPE), aCarModelSetType));
		}

		if (aCustomerContractState != null) {
			DetachedCriteria contractCriteria = DetachedCriteria.forClass(BCcCustomerContractEO.class, "cc");
			contractCriteria.createAlias(
					resolvePropertyName("cc", BCcgEntityMetadata.CUSTOMER_CONTRACT_EO.LAST_CUSTOMER_CONTRACT_HISTORY),
					"lcch");
			contractCriteria.createAlias(
					resolvePropertyName("cc", BCcgEntityMetadata.CUSTOMER_CONTRACT_EO.CUSTOMER_CONTRACT_PERIOD_COLLECTION),
					"ccp");
			contractCriteria.createAlias(
					resolvePropertyName("ccp", BCcgEntityMetadata.CUSTOMER_CONTRACT_PERIOD_EO.CUSTOMER_CONTRACT_CONDITION),
					"ccc");

			contractCriteria.add(Restrictions.eq(
					resolvePropertyName("lcch", BCcgEntityMetadata.CUSTOMER_CONTRACT_HISTORY_EO.CONTRACT_STATE),
					aCustomerContractState));
			contractCriteria.add(Restrictions.eqProperty(
					resolvePropertyName("cms", BCcgEntityMetadata.CAR_MODEL_SET_EO.CAR_MODEL_SET_ID),
					resolvePropertyName(
							"ccc",
							BCcgEntityMetadata.CUSTOMER_CONTRACT_CONDITION_EO.CAR_MODEL_SET,
							BCcgEntityMetadata.CAR_MODEL_SET_EO.CAR_MODEL_SET_ID)));

			contractCriteria.setProjection(Projections.id());

			criteria.add(Subqueries.exists(contractCriteria));
		}

		criteria.setProjection(Projections.distinct(Projections.property(resolvePropertyName(
				"cms",
				BCcgEntityMetadata.CAR_MODEL_SET_EO.YEAR))));

		List<Integer> result = findAll(criteria);

		return result;
	}

	@Override
	public BCcCarModelSetItemEO insertCarModelSetItem(BCcCarModelSetItemEO aCarModelSetItemEO) {

		BCcCarModelSetEO carModelSetEO = aCarModelSetItemEO.getCarModelSet();
		BCcCarModelEO carModelEO = aCarModelSetItemEO.getCarModel();

		BCcCarModelSetItemEO carModelSetItemEO = insertData(aCarModelSetItemEO, true);

		carModelSetEO.getCarModelSetItemCollection().add(aCarModelSetItemEO);
		carModelEO.getCarModelSetItemCollection().add(aCarModelSetItemEO);

		return carModelSetItemEO;
	}

	@Override
	public void deleteCarModelSetItem(BCcCarModelSetItemEO aCarModelSetItemEO) {
		BCcCarModelSetEO carModelSetEO = aCarModelSetItemEO.getCarModelSet();
		BCcCarModelEO carModelEO = aCarModelSetItemEO.getCarModel();

		carModelSetEO.getCarModelSetItemCollection().remove(aCarModelSetItemEO);
		carModelEO.getCarModelSetItemCollection().remove(aCarModelSetItemEO);

		deleteData(aCarModelSetItemEO);
	}

	@Override
	public BCcVehicleSegmentEO getVehicleSegment(BCcDataId aVehicleSegmentId) {
		BCcVehicleSegmentEO vehicleSegmentEO = resolveData(BCcVehicleSegmentEO.class, aVehicleSegmentId, LockMode.NONE);
		return vehicleSegmentEO;
	}

	@Override
	public BCcVehicleSegmentEO getEstimatedTotalVehicleSegment(BCcDataId aMandantId) {
		DetachedCriteria criteria = DetachedCriteria.forClass(BCcVehicleSegmentEO.class, "vs");

		criteria.add(Restrictions.eq(
				resolvePropertyName(
						"vs",
						BCcgEntityMetadata.VEHICLE_SEGMENT_EO.MANDANT,
						BCcgEntityMetadata.MANDANT_EO.MANDANT_ID),
				aMandantId));
		criteria.add(Restrictions.eq(resolvePropertyName("vs", BCcgEntityMetadata.VEHICLE_SEGMENT_EO.IS_ESTIMATED_TOTAL), true));

		BCcVehicleSegmentEO vehicleSegmentEO = findUniqueByCriteria(BCcVehicleSegmentEO.class, true, criteria);
		return vehicleSegmentEO;
	}

	@Override
	public List<BCcVehicleSegmentEO> resolveVehicleSegmentList(BCcDataId aMandantId, boolean aOnlyActive) {
		DetachedCriteria criteria = DetachedCriteria.forClass(BCcVehicleSegmentEO.class, "vs");

		criteria.add(Restrictions.eq(
				resolvePropertyName(
						"vs",
						BCcgEntityMetadata.VEHICLE_SEGMENT_EO.MANDANT,
						BCcgEntityMetadata.MANDANT_EO.MANDANT_ID),
				aMandantId));
		if (aOnlyActive) {
			criteria.add(Restrictions.eq(resolvePropertyName("vs", BCcgEntityMetadata.VEHICLE_SEGMENT_EO.ACTIVE), true));
		}

		criteria.addOrder(Order.asc(resolvePropertyName("vs", BCcgEntityMetadata.VEHICLE_SEGMENT_EO.SORT_ORDER)));

		List<BCcVehicleSegmentEO> vehicleSegmentList = findAll(criteria);
		return vehicleSegmentList;
	}

	@Override
	public BCcCarBonusApplicationEO getCarBonusApplication(BCcDataId aCarBonusApplicationId, LockMode aLockMode) {
		BCcCarBonusApplicationEO carBonusApplicationEO = resolveData(BCcCarBonusApplicationEO.class, aCarBonusApplicationId, aLockMode);
		return carBonusApplicationEO;
	}

	@Override
	public BCcCarBonusApplicationEO findCarBonusApplication(BCcDataId aMandantId, String aCarBonusApplicationNumber) {

		DetachedCriteria criteria = DetachedCriteria.forClass(BCcCarBonusApplicationEO.class, "cba");

		criteria.add(Restrictions.eq(
				resolvePropertyName(
						"cba",
						BCcgEntityMetadata.CAR_BONUS_APPLICATION_EO.MANDANT,
						BCcgEntityMetadata.MANDANT_EO.MANDANT_ID),
				aMandantId));

		criteria.add(Restrictions.eq(
				resolvePropertyName("cba", BCcgEntityMetadata.CAR_BONUS_APPLICATION_EO.CAR_BONUS_APPLICATION_NUMBER),
				aCarBonusApplicationNumber));

		BCcCarBonusApplicationEO carBonusApplicationEO = findUniqueByCriteria(BCcCarBonusApplicationEO.class, false, criteria);
		return carBonusApplicationEO;
	}

	@Override
	public int findNextCarBonusApplicationOrderNumberIndex(BCcDataId aMandantId, String aOrderNumber) {
		DetachedCriteria criteria = DetachedCriteria.forClass(BCcCarBonusApplicationEO.class, "cba");

		criteria.add(Restrictions.eq(
				resolvePropertyName(
						"cba",
						BCcgEntityMetadata.CAR_BONUS_APPLICATION_EO.MANDANT,
						BCcgEntityMetadata.MANDANT_EO.MANDANT_ID),
				aMandantId));

		criteria.add(Restrictions.eq(
				resolvePropertyName("cba", BCcgEntityMetadata.CAR_BONUS_APPLICATION_EO.ORDER_NUMBER),
				aOrderNumber));

		criteria.setProjection(Projections.max(resolvePropertyName("cba", BCcgEntityMetadata.CAR_BONUS_APPLICATION_EO.ORDER_NUMBER_INDEX)));

		Integer orderNumberIndex = findUniqueByCriteria(Integer.class, false, criteria);
		return orderNumberIndex == null ? 1 : orderNumberIndex + 1;
	}

	@Override
	public BCcCarBonusApplicationEO insertCarBonusApplication(BCcCarBonusApplicationEO aCarBonusApplicationEO) {
		BCcCarBonusApplicationEO carBonusApplicationEO = insertData(aCarBonusApplicationEO, true);
		return carBonusApplicationEO;
	}

	@Override
	public void deleteCarBonusApplication(BCcCarBonusApplicationEO aCarBonusApplicationEO) {
		deleteData(aCarBonusApplicationEO);
	}

	@Override
	public Map<String, List<BCcCarBonusApplicationEO>> getCarBonusApplicationByVinMap(
			BCcDataId aMandantId, Collection<String> aExternalCarVinCollection, Boolean aDeleted) {

		String carBonusApplicationAlias = "cba";

		DetachedCriteria criteria = DetachedCriteria.forClass(BCcCarBonusApplicationEO.class, carBonusApplicationAlias);

		if (aMandantId != null) {
			criteria.add(Restrictions.eq(
					resolvePropertyName(
							carBonusApplicationAlias,
							BCcgEntityMetadata.CAR_BONUS_APPLICATION_EO.MANDANT,
							BCcgEntityMetadata.MANDANT_EO.MANDANT_ID),
					aMandantId));
		}

		if (aDeleted != null) {
			criteria.add(Restrictions.eq(
					resolvePropertyName(carBonusApplicationAlias, BCcgEntityMetadata.CAR_BONUS_APPLICATION_EO.DELETED),
					aDeleted));
		}

		if (aExternalCarVinCollection != null && !aExternalCarVinCollection.isEmpty()) {
			String externalCarAlias = carBonusApplicationAlias + "ec";

			criteria.createAlias(
					resolvePropertyName(carBonusApplicationAlias, BCcgEntityMetadata.CAR_BONUS_APPLICATION_EO.EXTERNAL_CAR),
					externalCarAlias,
					JoinType.INNER_JOIN);

			criteria.add(BCsRestrictions.createInCriterion(
					resolvePropertyName(externalCarAlias, BCcgEntityMetadata.EXTERNAL_CAR_EO.VIN),
					aExternalCarVinCollection));
		}

		List<BCcCarBonusApplicationEO> list = findAll(criteria);

		Map<String, List<BCcCarBonusApplicationEO>> map = list.stream().collect(Collectors.groupingBy(aCarBonusApplicationEO -> aCarBonusApplicationEO.getExternalCar().getVin()));
		return map;
	}

	@Override
	public Map<String, List<BCcCarBonusApplicationEO>> getCarBonusApplicationByBankProductNumberMap(
			Collection<String> aBankProductNumberCollection, Boolean aDeleted) {
		String carBonusApplicationAlias = "cba";

		DetachedCriteria criteria = DetachedCriteria.forClass(BCcCarBonusApplicationEO.class, carBonusApplicationAlias);

		if (aDeleted != null) {
			criteria.add(Restrictions.eq(
					resolvePropertyName(carBonusApplicationAlias, BCcgEntityMetadata.CAR_BONUS_APPLICATION_EO.DELETED),
					aDeleted));
		}

		if (aBankProductNumberCollection != null && !aBankProductNumberCollection.isEmpty()) {
			criteria.add(BCsRestrictions.createInCriterion(
					resolvePropertyName(carBonusApplicationAlias, BCcgEntityMetadata.CAR_BONUS_APPLICATION_EO.BANK_PRODUCT_NUMBER),
					aBankProductNumberCollection));
		}

		List<BCcCarBonusApplicationEO> list = findAll(criteria);

		Map<String, List<BCcCarBonusApplicationEO>> map = list.stream().collect(Collectors.groupingBy(BCcCarBonusApplicationEO::getBankProductNumber));
		return map;
	}

	@Override
	public List<BCcCarBonusApplicationEO> getCarBonusApplicationList(Collection<BCcDataId> aCarBonusApplicationIdCollection) {
		DetachedCriteria criteria = DetachedCriteria.forClass(BCcCarBonusApplicationEO.class, "cba");

		if (aCarBonusApplicationIdCollection != null && !aCarBonusApplicationIdCollection.isEmpty()) {
			criteria.add(BCsRestrictions.createInCriterion(resolvePropertyName(
					"cba",
					BCcgEntityMetadata.CAR_BONUS_APPLICATION_EO.CAR_BONUS_APPLICATION_ID), aCarBonusApplicationIdCollection));
		}

		List<BCcCarBonusApplicationEO> list = findAll(criteria);

		return list;
	}

	@Override
	public List<BCcCarBonusApplicationEO> getCarBonusApplicationList(
			BCcDataId aCustomerContractId,
			BCcDataId aCustomerContractCarModelBonusId) {

		String carBonusApplicationAlias = "cba";

		DetachedCriteria criteria = appendCarBonusApplicationListConditions(
				DetachedCriteria.forClass(BCcCarBonusApplicationEO.class, carBonusApplicationAlias),
				carBonusApplicationAlias,
				null,
				null,
				aCustomerContractId,
				aCustomerContractCarModelBonusId,
				null,
				null,
				null,
				null,
				null,
				null,
				null,
				null,
				null,
				null,
				null,
				null,
				null,
				null,
				null);

		List<BCcCarBonusApplicationEO> carBonusApplicationList = findAll(criteria);
		return carBonusApplicationList;
	}

	@Override
	public List<BCcCarBonusApplicationEO> getCarBonusApplicationList(BCcDataId aMandantId, BCcDataId aExternalCarId, Boolean aDeleted) {

		String carBonusApplicationAlias = "cba";

		DetachedCriteria criteria = appendCarBonusApplicationListConditions(
				DetachedCriteria.forClass(BCcCarBonusApplicationEO.class, carBonusApplicationAlias),
				carBonusApplicationAlias,
				aMandantId,
				null,
				null,
				null,
				aExternalCarId,
				null,
				null,
				null,
				null,
				null,
				null,
				null,
				null,
				null,
				null,
				null,
				aDeleted,
				null,
				null);

		List<BCcCarBonusApplicationEO> carBonusApplicationList = findAll(criteria);
		return carBonusApplicationList;
	}

	@Override
	public List<BCcCarBonusApplicationEO> getCarBonusApplicationList(
			BCcDataId aMandantId,
			BCcDataId aCustomerId,
			Date aCreatedAtStartDate,
			Date aCreatedAtEndDate,
			String aOrderNumber,
			String aBankProductNumber,
			String aExternalCarVin,
			Boolean aWithExternalCar,
			Boolean aCarBonusApplicationExported,
			BCcDataId aCarBonusApplicationExportLogId,
			Boolean aSpecialBonusExported,
			Boolean aAdvertisingSubsidyExported,
			Boolean aAdvertisingSubsidyExportRequired,
			Boolean aDeleted,
			Date aDeletedAtStartDate,
			Date aDeletedAtEndDate,
			BCnCarBonusApplicationState... aCarBonusApplicationStates) {

		String carBonusApplicationAlias = "cba";

		DetachedCriteria criteria = appendCarBonusApplicationListConditions(
				DetachedCriteria.forClass(BCcCarBonusApplicationEO.class, carBonusApplicationAlias),
				carBonusApplicationAlias,
				aMandantId,
				aCustomerId,
				null,
				null,
				null,
				aCreatedAtStartDate,
				aCreatedAtEndDate,
				aOrderNumber,
				aBankProductNumber,
				aExternalCarVin,
				aWithExternalCar,
				aCarBonusApplicationExported,
				aCarBonusApplicationExportLogId,
				aSpecialBonusExported,
				aAdvertisingSubsidyExported,
				aAdvertisingSubsidyExportRequired,
				aDeleted,
				aDeletedAtStartDate,
				aDeletedAtEndDate,
				aCarBonusApplicationStates);

		List<BCcCarBonusApplicationEO> carBonusApplicationList = findAll(criteria);
		return carBonusApplicationList;
	}

	@Override
	public List<BCcDataId> getCarBonusApplicationIdList(
			BCcDataId aMandantId,
			Boolean aWithExternalCar,
			Boolean aCarBonusApplicationExported,
			Boolean aSpecialBonusExported,
			Boolean aAdvertisingSubsidyExported,
			Boolean aAdvertisingSubsidyExportRequired,
			Boolean aDeleted,
			BCnCarBonusApplicationState... aCarBonusApplicationStates) {

		String carBonusApplicationAlias = "cba";

		DetachedCriteria criteria = appendCarBonusApplicationListConditions(
				DetachedCriteria.forClass(BCcCarBonusApplicationEO.class, carBonusApplicationAlias),
				carBonusApplicationAlias,
				aMandantId,
				null,
				null,
				null,
				null,
				null,
				null,
				null,
				null,
				null,
				aWithExternalCar,
				aCarBonusApplicationExported,
				null,
				aSpecialBonusExported,
				aAdvertisingSubsidyExported,
				aAdvertisingSubsidyExportRequired,
				aDeleted,
				null,
				null,
				aCarBonusApplicationStates);

		criteria.setProjection(Projections.id());
		List<BCcDataId> result = findAll(criteria);

		return result;
	}

	@Override
	public Long countCarBonusApplications(
			BCcDataId aMandantId,
			BCcDataId aCustomerId,
			String aOrderNumber,
			String aExternalCarVin,
			Boolean aWithExternalCar,
			Boolean aCarBonusApplicationExported,
			Boolean aSpecialBonusExported,
			Boolean aAdvertisingSubsidyExported,
			Boolean aAdvertisingSubsidyExportRequired,
			Boolean aDeleted) {

		String carBonusApplicationAlias = "cba";

		DetachedCriteria criteria = appendCarBonusApplicationListConditions(
				DetachedCriteria.forClass(BCcCarBonusApplicationEO.class, carBonusApplicationAlias),
				carBonusApplicationAlias,
				aMandantId,
				aCustomerId,
				null,
				null,
				null,
				null,
				null,
				aOrderNumber,
				null,
				aExternalCarVin,
				aWithExternalCar,
				aCarBonusApplicationExported,
				null,
				aSpecialBonusExported,
				aAdvertisingSubsidyExported,
				aAdvertisingSubsidyExportRequired,
				aDeleted,
				null,
				null);

		Long result = this.getCount(criteria);
		return result;
	}

	@Override
	public Map<Integer, Long> countCarBonusApplicationsPerQuarter(
			BCcDataId aMandantId,
			BCcDataId aCustomerId,
			BCnCarBonusApplicationState aCarBonusApplicationState,
			Integer aYear) {

		String carBonusApplicationAlias = "cba";

		DetachedCriteria criteria = appendCarBonusApplicationListConditions(
				DetachedCriteria.forClass(BCcCarBonusApplicationEO.class, carBonusApplicationAlias),
				carBonusApplicationAlias,
				aMandantId,
				aCustomerId,
				null,
				null,
				null,
				null,
				null,
				null,
				null,
				null,
				null,
				null,
				null,
				null,
				null,
				null,
				false,
				null,
				null,
				aCarBonusApplicationState);

		if (aYear != null) {
			Calendar calendar = Calendar.getInstance(LocaleContextHolder.getTimeZone(), LocaleContextHolder.getLocale());
			calendar.set(Calendar.YEAR, aYear);

			calendar.set(Calendar.MONTH, Calendar.JANUARY);
			Date dateFrom = BCsDateTimeUtils.resolveStartOfMonth(
					calendar.getTime(),
					LocaleContextHolder.getTimeZone(),
					LocaleContextHolder.getLocale());

			calendar.set(Calendar.MONTH, Calendar.DECEMBER);
			Date dateTo = BCsDateTimeUtils.resolveEndOfMonth(
					calendar.getTime(),
					LocaleContextHolder.getTimeZone(),
					LocaleContextHolder.getLocale());

			criteria.add(Restrictions.ge(
					resolvePropertyName(carBonusApplicationAlias, BCcgEntityMetadata.CAR_BONUS_APPLICATION_EO.SALES_CONTRACT_DATE),
					dateFrom));
			criteria.add(Restrictions.le(
					resolvePropertyName(carBonusApplicationAlias, BCcgEntityMetadata.CAR_BONUS_APPLICATION_EO.SALES_CONTRACT_DATE),
					dateTo));
		}

		ProjectionList projectionList = Projections.projectionList();
		projectionList.add(BCsSqlProjections.sqlProjectionGrouped(
				"datepart(q, "
						+ BCsCriteriaUtils.resolveSqlPropertyName(
						carBonusApplicationAlias,
						BCcgEntityMetadata.CAR_BONUS_APPLICATION_EO.SALES_CONTRACT_DATE) + ")",
				"quarter",
				new IntegerType()));
		projectionList.add(Projections.count(resolvePropertyName(
				carBonusApplicationAlias,
				BCcgEntityMetadata.CAR_BONUS_APPLICATION_EO.CAR_BONUS_APPLICATION_ID)));

		criteria.setProjection(projectionList);

		List<Object[]> recordList = findAll(criteria);

		Map<Integer, Long> result = new HashMap<>();
		for (Object[] records : recordList) {
			result.put((Integer) records[0], (Long) records[1]);
		}

		return result;
	}

	private DetachedCriteria appendCarBonusApplicationListConditions(
			DetachedCriteria aCriteria,
			String aCarBonusApplicationAlias,
			BCcDataId aMandantId,
			BCcDataId aCustomerId,
			BCcDataId aCustomerContractId,
			BCcDataId aCustomerContractCarModelBonusId,
			BCcDataId aExternalCarId,
			Date aCreatedAtStartDate,
			Date aCreatedAtEndDate,
			String aOrderNumber,
			String aBankProductNumber,
			String aExternalCarVin,
			Boolean aWithExternalCar,
			Boolean aCarBonusApplicationExported,
			BCcDataId aCarBonusApplicationExportLogId,
			Boolean aSpecialBonusExported,
			Boolean aAdvertisingSubsidyExported,
			Boolean aAdvertisingSubsidyExportRequired,
			Boolean aDeleted,
			Date aDeletedAtStartDate,
			Date aDeletedAtEndDate,
			BCnCarBonusApplicationState... aCarBonusApplicationStates) {

		if (aMandantId != null) {
			aCriteria.add(Restrictions.eq(resolvePropertyName(
					aCarBonusApplicationAlias,
					BCcgEntityMetadata.CAR_BONUS_APPLICATION_EO.MANDANT,
					BCcgEntityMetadata.MANDANT_EO.MANDANT_ID), aMandantId));
		}

		if (aCustomerId != null) {
			aCriteria.add(Restrictions.eq(resolvePropertyName(
					aCarBonusApplicationAlias,
					BCcgEntityMetadata.CAR_BONUS_APPLICATION_EO.CUSTOMER,
					BCcgEntityMetadata.CUSTOMER_EO.CUSTOMER_ID), aCustomerId));
		}

		if ((aCustomerContractId != null) || (aCustomerContractCarModelBonusId != null)) {
			String customerContractCarModelBonusAlias = aCarBonusApplicationAlias + "ccmb";

			aCriteria.createAlias(
					resolvePropertyName(aCarBonusApplicationAlias, BCcgEntityMetadata.CAR_BONUS_APPLICATION_EO.CUSTOMER_CONTRACT_CAR_MODEL_BONUS),
					customerContractCarModelBonusAlias);

			if (aCustomerContractCarModelBonusId != null) {
				aCriteria.add(Restrictions.eq(
						resolvePropertyName(
								customerContractCarModelBonusAlias,
								BCcgEntityMetadata.CUSTOMER_CONTRACT_CAR_MODEL_BONUS_EO.CUSTOMER_CONTRACT_CAR_MODEL_BONUS_ID),
						aCustomerContractCarModelBonusId));
			}

			if (aCustomerContractId != null) {
				String customerContractPeriodAlias = aCarBonusApplicationAlias + "ccp";

				aCriteria.createAlias(
						resolvePropertyName(
								customerContractCarModelBonusAlias,
								BCcgEntityMetadata.CUSTOMER_CONTRACT_CAR_MODEL_BONUS_EO.CUSTOMER_CONTRACT_PERIOD),
						customerContractPeriodAlias);
				aCriteria.add(Restrictions.eq(resolvePropertyName(
						customerContractPeriodAlias,
						BCcgEntityMetadata.CUSTOMER_CONTRACT_PERIOD_EO.CUSTOMER_CONTRACT,
						BCcgEntityMetadata.CUSTOMER_CONTRACT_EO.CUSTOMER_CONTRACT_ID), aCustomerContractId));
			}
		}

		if (aCreatedAtStartDate != null || aCreatedAtEndDate != null) {
			aCriteria.add(BCsRestrictions.createBetweenCriterion(resolvePropertyName(
					aCarBonusApplicationAlias,
					BCcgEntityMetadata.CAR_BONUS_APPLICATION_EO.CREATE_DATE), aCreatedAtStartDate, aCreatedAtEndDate));
		}

		if (aBankProductNumber != null) {
			aCriteria.add(Restrictions.eq(resolvePropertyName(
					aCarBonusApplicationAlias,
					BCcgEntityMetadata.CAR_BONUS_APPLICATION_EO.BANK_PRODUCT_NUMBER), aBankProductNumber));
		}

		if (aExternalCarId != null || aOrderNumber != null || aExternalCarVin != null || aWithExternalCar != null) {
			String externalCarAlias = aCarBonusApplicationAlias + "ec";

			aCriteria.createAlias(
					resolvePropertyName(aCarBonusApplicationAlias, BCcgEntityMetadata.CAR_BONUS_APPLICATION_EO.EXTERNAL_CAR),
					externalCarAlias,
					(aExternalCarId != null || aExternalCarVin != null) ? JoinType.INNER_JOIN : JoinType.LEFT_OUTER_JOIN);

			if (aExternalCarId != null) {
				aCriteria.add(Restrictions.eq(
						resolvePropertyName(externalCarAlias, BCcgEntityMetadata.EXTERNAL_CAR_EO.EXTERNAL_CAR_ID),
						aExternalCarId));
			}

			if (aOrderNumber != null) {
				aCriteria.add(Restrictions.or(Restrictions.eq(
						resolvePropertyName(aCarBonusApplicationAlias, BCcgEntityMetadata.CAR_BONUS_APPLICATION_EO.ORDER_NUMBER),
						aOrderNumber), Restrictions.eq(
						resolvePropertyName(externalCarAlias, BCcgEntityMetadata.EXTERNAL_CAR_EO.ORDER_NUMBER),
						aOrderNumber)));
			}

			if (aExternalCarVin != null) {
				aCriteria.add(Restrictions.ilike(resolvePropertyName(externalCarAlias, BCcgEntityMetadata.EXTERNAL_CAR_EO.VIN), aExternalCarVin));
			}

			if (aWithExternalCar != null) {
				if (aWithExternalCar) {
					aCriteria.add(Restrictions.isNotNull(resolvePropertyName(externalCarAlias, BCcgEntityMetadata.EXTERNAL_CAR_EO.EXTERNAL_CAR_ID)));
				}
				else {
					aCriteria.add(Restrictions.isNull(resolvePropertyName(externalCarAlias, BCcgEntityMetadata.EXTERNAL_CAR_EO.EXTERNAL_CAR_ID)));
				}
			}
		}

		if (aCarBonusApplicationExported != null || aCarBonusApplicationExportLogId != null) {
			String carBonusApplicationExportLogAlias = aCarBonusApplicationAlias + "el";

			aCriteria.createAlias(
					resolvePropertyName(aCarBonusApplicationAlias, BCcgEntityMetadata.CAR_BONUS_APPLICATION_EO.CAR_BONUS_APPLICATION_EXPORT_LOG),
					carBonusApplicationExportLogAlias,
					JoinType.LEFT_OUTER_JOIN);

			if (aCarBonusApplicationExportLogId != null) {
				aCriteria.add(Restrictions.eq(resolvePropertyName(
						carBonusApplicationExportLogAlias,
						BCcgEntityMetadata.EXTERNAL_SYSTEM_LOG_EO.EXTERNAL_SYSTEM_LOG_ID), aCarBonusApplicationExportLogId));
			}
			else if (aCarBonusApplicationExported) {
				aCriteria.add(Restrictions.isNotNull(resolvePropertyName(
						carBonusApplicationExportLogAlias,
						BCcgEntityMetadata.EXTERNAL_SYSTEM_LOG_EO.EXTERNAL_SYSTEM_LOG_ID)));
			}
			else {
				aCriteria.add(Restrictions.isNull(resolvePropertyName(
						carBonusApplicationExportLogAlias,
						BCcgEntityMetadata.EXTERNAL_SYSTEM_LOG_EO.EXTERNAL_SYSTEM_LOG_ID)));
			}
		}

		if (aSpecialBonusExported != null) {
			String specialBonusExportLogAlias = aCarBonusApplicationAlias + "elsp";

			aCriteria.createAlias(
					resolvePropertyName(aCarBonusApplicationAlias, BCcgEntityMetadata.CAR_BONUS_APPLICATION_EO.SPECIAL_BONUS_EXPORT_LOG),
					specialBonusExportLogAlias,
					JoinType.LEFT_OUTER_JOIN);
			if (aSpecialBonusExported) {
				aCriteria.add(Restrictions.isNotNull(resolvePropertyName(
						specialBonusExportLogAlias,
						BCcgEntityMetadata.EXTERNAL_SYSTEM_LOG_EO.EXTERNAL_SYSTEM_LOG_ID)));
			}
			else {
				aCriteria.add(Restrictions.isNull(resolvePropertyName(
						specialBonusExportLogAlias,
						BCcgEntityMetadata.EXTERNAL_SYSTEM_LOG_EO.EXTERNAL_SYSTEM_LOG_ID)));
			}
		}

		if (aAdvertisingSubsidyExported != null) {
			DetachedCriteria advertisingSubsidyExportCriteria = DetachedCriteria.forClass(
					BCcCarBonusApplicationAdvertisingSubsidyExportEO.class,
					"cbaase");

			String exportCarBonusApplicationAlias = aCarBonusApplicationAlias + "cba";

			advertisingSubsidyExportCriteria.createAlias(
					resolvePropertyName("cbaase", BCcgEntityMetadata.CAR_BONUS_APPLICATION_ADVERTISING_SUBSIDY_EXPORT_EO.CAR_BONUS_APPLICATION),
					exportCarBonusApplicationAlias);

			advertisingSubsidyExportCriteria.setProjection(Projections.id());

			advertisingSubsidyExportCriteria.add(Restrictions.eqProperty(
					resolvePropertyName(exportCarBonusApplicationAlias, BCcgEntityMetadata.CAR_BONUS_APPLICATION_EO.CAR_BONUS_APPLICATION_ID),
					resolvePropertyName(aCarBonusApplicationAlias, BCcgEntityMetadata.CAR_BONUS_APPLICATION_EO.CAR_BONUS_APPLICATION_ID)));

			advertisingSubsidyExportCriteria.add(Restrictions.gt(
					resolvePropertyName("cbaase", BCcgEntityMetadata.CAR_BONUS_APPLICATION_ADVERTISING_SUBSIDY_EXPORT_EO.ADVERTISING_SUBSIDY),
					BigDecimal.ZERO));

			if (aAdvertisingSubsidyExported) {
				aCriteria.add(Subqueries.exists(advertisingSubsidyExportCriteria));
			}
			else {
				aCriteria.add(Subqueries.notExists(advertisingSubsidyExportCriteria));
			}
		}

		if (aAdvertisingSubsidyExportRequired != null) {
			aCriteria.add(Restrictions.eq(
					resolvePropertyName(aCarBonusApplicationAlias, BCcgEntityMetadata.CAR_BONUS_APPLICATION_EO.ADVERTISING_SUBSIDY_EXPORT_REQUIRED),
					aAdvertisingSubsidyExportRequired));
		}

		if (aDeleted != null) {
			if (!aDeleted && aOrderNumber != null) {
				aCriteria.add(Restrictions.eq(
						resolvePropertyName(aCarBonusApplicationAlias, BCcgEntityMetadata.CAR_BONUS_APPLICATION_EO.ORDER_NUMBER_INDEX),
						0));
			}
			aCriteria.add(Restrictions.eq(
					resolvePropertyName(aCarBonusApplicationAlias, BCcgEntityMetadata.CAR_BONUS_APPLICATION_EO.DELETED),
					aDeleted));
		}

		if (aDeletedAtStartDate != null || aDeletedAtEndDate != null) {
			aCriteria.add(BCsRestrictions.createBetweenCriterion(resolvePropertyName(
					aCarBonusApplicationAlias,
					BCcgEntityMetadata.CAR_BONUS_APPLICATION_EO.DELETED_AT), aDeletedAtStartDate, aDeletedAtEndDate));
		}

		if (aCarBonusApplicationStates != null && aCarBonusApplicationStates.length > 0) {
			aCriteria.add(BCsRestrictions.createInCriterion(resolvePropertyName(
					aCarBonusApplicationAlias,
					BCcgEntityMetadata.CAR_BONUS_APPLICATION_EO.CAR_BONUS_APPLICATION_STATE), aCarBonusApplicationStates));
		}

		return aCriteria;
	}

	@Override
	public Long countCarBonusApplications(
			BCcDataId aMandantId,
			BCcDataId[] aDealerIds,
			Boolean aIsDealerBroker,
			BCcDataId[] aExcludedCustomerIds,
			BCiCustomerDealerCondition[] aCustomerDealerConditions,
			BCcDataId[] aCreatedByDealerIds,
			BCcDataId aCustomerId,
			BCcDataId aSalesAreaResponsibleKamUserId,
			BCnCustomerType[] aCustomerTypes,
			BCcDataId aCustomerClassificationId,
			Boolean aIsNewCustomer,
			BCcDataId aCustomerContractTypeId,
			Date aLastCustomerContractMinimalDate,
			Boolean aCustomerWithSalesTarget,
			Integer aCustomerSalesTargetYear,
			Integer[] aCustomerSalesTargetMonths,
			Date aSalesContractStartDate,
			Date aSalesContractEndDate,
			boolean aPreferExternalCarSalesContractDate,
			Date aFirstRegistrationStartDate,
			Date aFirstRegistrationEndDate,
			Boolean aDeleted,
			BCnCarBonusApplicationState aCarBonusApplicationState) {

		DetachedCriteria criteria = DetachedCriteria.forClass(BCcCarBonusApplicationEO.class, "cba");

		criteria.createAlias(resolvePropertyName("cba", BCcgEntityMetadata.CAR_BONUS_APPLICATION_EO.CUSTOMER), "c");

		BCsCommonDaoUtils.appendCustomerConditions(
				criteria,
				aMandantId,
				aCustomerId,
				aDealerIds,
				aIsDealerBroker,
				aExcludedCustomerIds,
				aCustomerDealerConditions,
				"c");

		if (aCreatedByDealerIds != null) {

			if (aCreatedByDealerIds.length == 0) {
				/* It leads always to FALSE */
				criteria.add(Restrictions.isNull(resolvePropertyName(
						"cba",
						BCcgEntityMetadata.CAR_BONUS_APPLICATION_EO.CAR_BONUS_APPLICATION_ID)));
			}
			else {
				criteria.add(BCsRestrictions.createInCriterion(resolvePropertyName(
						"cba",
						BCcgEntityMetadata.CAR_BONUS_APPLICATION_EO.DEALER,
						BCcgEntityMetadata.DEALER_EO.DEALER_ID), aCreatedByDealerIds));
			}
		}

		if (aSalesAreaResponsibleKamUserId != null) {
			BCsCommonDaoUtils.appendCustomerSalesAreaResponsibleKamUserCondition(criteria, "c", aMandantId, aSalesAreaResponsibleKamUserId);
		}

		if ((aCustomerTypes != null) && (aCustomerTypes.length > 0)) {
			criteria.add(BCsRestrictions.createInCriterion(
					resolvePropertyName("c", BCcgEntityMetadata.CUSTOMER_EO.CUSTOMER_TYPE),
					aCustomerTypes));
		}

		if (aCustomerClassificationId != null) {
			criteria.add(Restrictions.eq(resolvePropertyName(
					"c",
					BCcgEntityMetadata.CUSTOMER_EO.CUSTOMER_CLASSIFICATION,
					BCcgEntityMetadata.CUSTOMER_CLASSIFICATION_EO.CUSTOMER_CLASSIFICATION_ID), aCustomerClassificationId));
		}

		if (aIsNewCustomer != null) {
			criteria.add(Restrictions.eq(resolvePropertyName("c", BCcgEntityMetadata.CUSTOMER_EO.IS_NEW_CUSTOMER), aIsNewCustomer));
		}

		if (aCustomerContractTypeId != null || aLastCustomerContractMinimalDate != null) {

			criteria.createAlias(resolvePropertyName("c", BCcgEntityMetadata.CUSTOMER_EO.LAST_CUSTOMER_CONTRACT), "lcc");
			if (aCustomerContractTypeId != null) {
				criteria.createAlias(resolvePropertyName("lcc", BCcgEntityMetadata.CUSTOMER_CONTRACT_EO.LAST_CUSTOMER_CONTRACT_HISTORY), "lcch");
				criteria.add(Restrictions.eq(resolvePropertyName(
						"lcch",
						BCcgEntityMetadata.CUSTOMER_CONTRACT_HISTORY_EO.CONTRACT_TYPE,
						BCcgEntityMetadata.CUSTOMER_CONTRACT_TYPE_EO.CUSTOMER_CONTRACT_TYPE_ID), aCustomerContractTypeId));
			}
			if (aLastCustomerContractMinimalDate != null) {
				Disjunction disjunction = Restrictions.disjunction();
				disjunction.add(Restrictions.ge(
						resolvePropertyName("lcc", BCcgEntityMetadata.CUSTOMER_CONTRACT_EO.VALID_SINCE),
						aLastCustomerContractMinimalDate));
				disjunction.add(Restrictions.ge(
						resolvePropertyName("lcc", BCcgEntityMetadata.CUSTOMER_CONTRACT_EO.VALID_UNTIL),
						aLastCustomerContractMinimalDate));

				criteria.add(disjunction);
			}
		}

		if (aCustomerWithSalesTarget != null) {

			DetachedCriteria targetCriteria = DetachedCriteria.forClass(BCcCustomerSalesTargetEO.class, "cst");

			if (aCustomerSalesTargetYear != null) {
				targetCriteria.add(Restrictions.eq(
						resolvePropertyName("cst", BCcgEntityMetadata.CUSTOMER_SALES_TARGET_EO.YEAR),
						aCustomerSalesTargetYear));
			}
			if ((aCustomerSalesTargetMonths != null) && (aCustomerSalesTargetMonths.length > 0)) {
				targetCriteria.add(BCsRestrictions.createInCriterion(
						resolvePropertyName("cst", BCcgEntityMetadata.CUSTOMER_SALES_TARGET_EO.MONTH),
						aCustomerSalesTargetMonths));
			}

			targetCriteria.setProjection(Projections.id());

			targetCriteria.add(Restrictions.eqProperty(
					resolvePropertyName("c", BCcgEntityMetadata.CUSTOMER_EO.CUSTOMER_ID),
					resolvePropertyName("cst", BCcgEntityMetadata.CUSTOMER_SALES_TARGET_EO.CUSTOMER, BCcgEntityMetadata.CUSTOMER_EO.CUSTOMER_ID)));

			if (aCustomerWithSalesTarget) {
				criteria.add(Subqueries.exists(targetCriteria));
			}
			else {
				criteria.add(Subqueries.notExists(targetCriteria));
			}
		}

		if (aSalesContractStartDate != null || aSalesContractEndDate != null || aFirstRegistrationStartDate != null
				|| aFirstRegistrationEndDate != null) {
			criteria.createAlias(
					resolvePropertyName("cba", BCcgEntityMetadata.CAR_BONUS_APPLICATION_EO.EXTERNAL_CAR),
					"ec",
					aPreferExternalCarSalesContractDate ? JoinType.LEFT_OUTER_JOIN : JoinType.FULL_JOIN);

			if (aSalesContractStartDate != null) {
				if (aPreferExternalCarSalesContractDate) {
					String sql = "coalesce(" + resolveSqlPropertyName("ec", BCcgEntityMetadata.EXTERNAL_CAR_EO.SALES_CONTRACT_DATE) + ", "
							+ resolveSqlPropertyName("cba", BCcgEntityMetadata.CAR_BONUS_APPLICATION_EO.SALES_CONTRACT_DATE) + ") >= ?";

					criteria.add(BCsSqlRestrictions.sqlRestriction(sql, aSalesContractStartDate, new DateType()));
				}
				else {
					criteria.add(Restrictions.ge(
							resolvePropertyName("cba", BCcgEntityMetadata.CAR_BONUS_APPLICATION_EO.SALES_CONTRACT_DATE),
							aSalesContractStartDate));
				}
			}

			if (aSalesContractEndDate != null) {
				if (aPreferExternalCarSalesContractDate) {
					String sql = "coalesce(" + resolveSqlPropertyName("ec", BCcgEntityMetadata.EXTERNAL_CAR_EO.SALES_CONTRACT_DATE) + ", "
							+ resolveSqlPropertyName("cba", BCcgEntityMetadata.CAR_BONUS_APPLICATION_EO.SALES_CONTRACT_DATE) + ") <= ?";

					criteria.add(BCsSqlRestrictions.sqlRestriction(sql, aSalesContractEndDate, new DateType()));
				}
				else {
					criteria.add(Restrictions.le(
							resolvePropertyName("cba", BCcgEntityMetadata.CAR_BONUS_APPLICATION_EO.SALES_CONTRACT_DATE),
							aSalesContractEndDate));
				}
			}

			if (aFirstRegistrationStartDate != null) {
				criteria.add(Restrictions.ge(
						resolvePropertyName("ec", BCcgEntityMetadata.EXTERNAL_CAR_EO.REGISTRATION_DATE),
						aFirstRegistrationStartDate));
			}

			if (aFirstRegistrationEndDate != null) {
				criteria.add(Restrictions.le(
						resolvePropertyName("ec", BCcgEntityMetadata.EXTERNAL_CAR_EO.REGISTRATION_DATE),
						aFirstRegistrationEndDate));
			}
		}

		if (aDeleted != null) {
			criteria.add(Restrictions.eq(resolvePropertyName("cba", BCcgEntityMetadata.CAR_BONUS_APPLICATION_EO.DELETED), aDeleted));
		}

		if (aCarBonusApplicationState != null) {
			criteria.add(Restrictions.eq(
					resolvePropertyName("cba", BCcgEntityMetadata.CAR_BONUS_APPLICATION_EO.CAR_BONUS_APPLICATION_STATE),
					aCarBonusApplicationState));
		}

		Long count = this.getCount(criteria);

		return count;
	}

	@Override
	public Map<BCnCarBonusApplicationFaultType, Long> getCarBonusApplicationFaultMap(
			BCcDataId aMandantId,
			BCcDataId[] aDealerIds,
			Boolean aIsDealerBroker,
			BCcDataId[] aExcludedCustomerIds,
			BCiCustomerDealerCondition[] aCustomerDealerConditions,
			BCcDataId[] aCreatedByDealerIds) {

		DetachedCriteria criteria = DetachedCriteria.forClass(BCcCarBonusApplicationFaultEO.class, "f");

		criteria.createAlias(resolvePropertyName("f", BCcgEntityMetadata.CAR_BONUS_APPLICATION_FAULT_EO.CAR_BONUS_APPLICATION), "cba");

		criteria.createAlias(resolvePropertyName("cba", BCcgEntityMetadata.CAR_BONUS_APPLICATION_EO.CUSTOMER), "c");

		BCsCommonDaoUtils.appendCustomerConditions(
				criteria,
				aMandantId,
				null,
				aDealerIds,
				aIsDealerBroker,
				aExcludedCustomerIds,
				aCustomerDealerConditions,
				"c");

		if (aCreatedByDealerIds != null) {

			criteria.add(BCsRestrictions.createInCriterion(
					resolvePropertyName(
							"cba",
							BCcgEntityMetadata.CAR_BONUS_APPLICATION_EO.DEALER,
							BCcgEntityMetadata.DEALER_EO.DEALER_ID),
					aCreatedByDealerIds,
					false));
		}

		Map<BCnCarBonusApplicationFaultType, Long> carBonusApplicationFaultMap = getAsKeyValueProjection(
				criteria,
				Projections.groupProperty(resolvePropertyName("f", BCcgEntityMetadata.CAR_BONUS_APPLICATION_FAULT_EO.APPLICATION_FAULT_TYPE)),
				Projections.count(resolvePropertyName("f", BCcgEntityMetadata.CAR_BONUS_APPLICATION_FAULT_EO.CAR_BONUS_APPLICATION_FAULT_ID)));

		return carBonusApplicationFaultMap;
	}

	@Override
	public BCiRecordPositionInResultSetOTO getCarBonusApplicationPositionByFilter(
			BCcDataId aMandantId,
			BCcDataId aCustomerId,
			BCcDataId[] aDealerIds,
			Boolean aIsDealerBroker,
			BCcDataId[] aExcludedCustomerIds,
			BCiCustomerDealerCondition[] aCustomerDealerConditions,
			BCcDataId[] aCreatedByDealerIds,
			BCcDataId aCarBonusApplicationId,
			BCiDataFilterITO<?> aDataFilter) {

		BCcCarBonusApplicationCriteriaBuilder criteriaBuilder = createCarBonusApplicationCriteriaBuilder(
				aMandantId,
				aCustomerId,
				aDealerIds,
				aIsDealerBroker,
				aExcludedCustomerIds,
				aCustomerDealerConditions,
				aCreatedByDealerIds);

		DetachedCriteria criteria = criteriaBuilder.buildCriteria(null, aDataFilter, false, true);
		String entityAlias = criteriaBuilder.getCarBonusApplicationForGridEntityAlias();

		BCiRecordPositionInResultSetOTO recordPositionInResultSetOTO = resolveRecordPositionInResultSet(
				criteria,
				resolvePropertyName(entityAlias, BCcgEntityMetadata.CAR_BONUS_APPLICATION_FOR_GRID_EO.CAR_BONUS_APPLICATION_ID),
				aCarBonusApplicationId,
				aDataFilter.getRecordCount());

		return recordPositionInResultSetOTO;
	}

	@Override
	public List<BCiCarBonusApplicationItemOTO> getCarBonusApplicationItemList(
			BCcDataId aMandantId,
			BCcDataId aCustomerId,
			BCcDataId[] aDealerIds,
			Boolean aIsDealerBroker,
			BCcDataId[] aExcludedCustomerIds,
			BCiCustomerDealerCondition[] aCustomerDealerConditions,
			BCcDataId[] aCreatedByDealerIds,
			BCiDataFilterITO<?> aDataFilter) {

		BCcCarBonusApplicationCriteriaBuilder criteriaBuilder = createCarBonusApplicationCriteriaBuilder(
				aMandantId,
				aCustomerId,
				aDealerIds,
				aIsDealerBroker,
				aExcludedCustomerIds,
				aCustomerDealerConditions,
				aCreatedByDealerIds);

		DetachedCriteria criteria = criteriaBuilder.buildCriteria(null, aDataFilter, true, true);
		criteria.setResultTransformer(Transformers.aliasToBean(BCcgdCarBonusApplicationItemOTO.class));

		List<BCiCarBonusApplicationItemOTO> list = findByCriteria(criteria, aDataFilter);

		return list;

	}

	@Override
	public Long getCarBonusApplicationItemCount(
			BCcDataId aMandantId,
			BCcDataId aCustomerId,
			BCcDataId[] aDealerIds,
			Boolean aIsDealerBroker,
			BCcDataId[] aExcludedCustomerIds,
			BCiCustomerDealerCondition[] aCustomerDealerConditions,
			BCcDataId[] aCreatedByDealerIds,
			BCiDataFilterITO<?> aDataFilter) {

		BCcCarBonusApplicationCriteriaBuilder criteriaBuilder = createCarBonusApplicationCriteriaBuilder(
				aMandantId,
				aCustomerId,
				aDealerIds,
				aIsDealerBroker,
				aExcludedCustomerIds,
				aCustomerDealerConditions,
				aCreatedByDealerIds);
		DetachedCriteria criteria = criteriaBuilder.buildCriteria(null, aDataFilter, false, false);

		Long count = this.getCount(criteria);

		return count;
	}

	private BCcCarBonusApplicationCriteriaBuilder createCarBonusApplicationCriteriaBuilder(
			BCcDataId aMandantId,
			BCcDataId aCustomerId,
			BCcDataId[] aDealerIds,
			Boolean aIsDealerBroker,
			BCcDataId[] aExcludedCustomerIds,
			BCiCustomerDealerCondition[] aCustomerDealerConditions,
			BCcDataId[] aCreatedByDealerIds) {

		return new BCcCarBonusApplicationCriteriaBuilder(
				aMandantId,
				aCustomerId,
				aDealerIds,
				aIsDealerBroker,
				aExcludedCustomerIds,
				aCustomerDealerConditions,
				aCreatedByDealerIds);
	}

	@Override
	public List<BCiCarBonusApplicationExternalCarItemOTO> getCarBonusApplicationExternalCarItemList(
			BCcDataId aMandantId, Date aSaleRegistrationStartDate, Date aSaleRegistrationEndDate) {

		BCcCarBonusApplicationExternalCarCriteriaBuilder criteriaBuilder = new BCcCarBonusApplicationExternalCarCriteriaBuilder(
				aMandantId,
				aSaleRegistrationStartDate,
				aSaleRegistrationEndDate);

		DetachedCriteria criteria = criteriaBuilder.buildCriteria(null, BCsFilterUtils.createFilter(), true, true);
		criteria.setResultTransformer(Transformers.aliasToBean(BCcgdCarBonusApplicationExternalCarItemOTO.class));

		List<BCiCarBonusApplicationExternalCarItemOTO> list = findByCriteria(criteria, -1, -1);

		return list;
	}

	@Override
	public List<BCiCarBonusApplicationAdvertisingSubsidyItemOTO> getCarBonusApplicationAdvertisingSubsidyItemList(
			BCcDataId aMandantId,
			BCcDataId aCustomerId,
			BCcDataId[] aDealerIds,
			Boolean aIsDealerBroker,
			BCcDataId[] aExcludedCustomerIds,
			BCiCustomerDealerCondition[] aCustomerDealerConditions,
			BCcDataId[] aCreatedByDealerIds,
			BCiDataFilterITO<?> aDataFilter) {

		BCcCarBonusApplicationAdvertisingSubsidyCriteriaBuilder criteriaBuilder = createCarBonusApplicationAdvertisingSubsidyCriteriaBuilder(
				aMandantId,
				aCustomerId,
				aDealerIds,
				aIsDealerBroker,
				aExcludedCustomerIds,
				aCustomerDealerConditions,
				aCreatedByDealerIds);

		DetachedCriteria criteria = criteriaBuilder.buildCriteria(null, aDataFilter, true, true);
		criteria.setResultTransformer(Transformers.aliasToBean(BCcgdCarBonusApplicationAdvertisingSubsidyItemOTO.class));

		List<BCiCarBonusApplicationAdvertisingSubsidyItemOTO> list = findByCriteria(criteria, aDataFilter);

		return list;
	}

	@Override
	public Long getCarBonusApplicationAdvertisingSubsidyItemCount(
			BCcDataId aMandantId,
			BCcDataId aCustomerId,
			BCcDataId[] aDealerIds,
			Boolean aIsDealerBroker,
			BCcDataId[] aExcludedCustomerIds,
			BCiCustomerDealerCondition[] aCustomerDealerConditions,
			BCcDataId[] aCreatedByDealerIds,
			BCiDataFilterITO<?> aDataFilter) {

		BCcCarBonusApplicationAdvertisingSubsidyCriteriaBuilder criteriaBuilder = createCarBonusApplicationAdvertisingSubsidyCriteriaBuilder(
				aMandantId,
				aCustomerId,
				aDealerIds,
				aIsDealerBroker,
				aExcludedCustomerIds,
				aCustomerDealerConditions,
				aCreatedByDealerIds);

		DetachedCriteria criteria = criteriaBuilder.buildCriteria(null, aDataFilter, false, false);

		Long count = this.getCount(criteria);

		return count;
	}

	private BCcCarBonusApplicationAdvertisingSubsidyCriteriaBuilder createCarBonusApplicationAdvertisingSubsidyCriteriaBuilder(
			BCcDataId aMandantId,
			BCcDataId aCustomerId,
			BCcDataId[] aDealerIds,
			Boolean aIsDealerBroker,
			BCcDataId[] aExcludedCustomerIds,
			BCiCustomerDealerCondition[] aCustomerDealerConditions,
			BCcDataId[] aCreatedByDealerIds) {

		return new BCcCarBonusApplicationAdvertisingSubsidyCriteriaBuilder(
				aMandantId,
				aCustomerId,
				aDealerIds,
				aIsDealerBroker,
				aExcludedCustomerIds,
				aCustomerDealerConditions,
				aCreatedByDealerIds);
	}

	@Override
	public String generateCarBonusApplicationNumber(BCcDataId aMandantId) {
		final int size = 8;

		BCcCarBonusApplicationNumberSequenceEO carBonusApplicationNumberSequenceEO = findCarBonusApplicationNumberSequenceEO(aMandantId);
		if (carBonusApplicationNumberSequenceEO == null) {
			BCcMandantEO mandantEO = resolveData(BCcMandantEO.class, aMandantId, LockMode.NONE);

			String initialCarBonusApplicationNumber = "00000001";

			carBonusApplicationNumberSequenceEO = new BCcCarBonusApplicationNumberSequenceEO();
			carBonusApplicationNumberSequenceEO.setMandant(mandantEO);
			carBonusApplicationNumberSequenceEO.setNextCarBonusApplicationNumber(initialCarBonusApplicationNumber);

			carBonusApplicationNumberSequenceEO = insertData(carBonusApplicationNumberSequenceEO, true);
		}

		String carBonusApplicationNumber = carBonusApplicationNumberSequenceEO.getNextCarBonusApplicationNumber();

		BCcCarBonusApplicationEO foundCarBonusApplicationEO = findCarBonusApplication(aMandantId, carBonusApplicationNumber);
		while (foundCarBonusApplicationEO != null) {
			carBonusApplicationNumber = BCsCommonDaoUtils.resolveNextSequenceNumber(carBonusApplicationNumber, size);
			foundCarBonusApplicationEO = findCarBonusApplication(aMandantId, carBonusApplicationNumber);
		}

		String nextCarBonusApplicationNumber = BCsCommonDaoUtils.resolveNextSequenceNumber(carBonusApplicationNumber, size);
		carBonusApplicationNumberSequenceEO.setNextCarBonusApplicationNumber(nextCarBonusApplicationNumber);

		return carBonusApplicationNumber;
	}

	/**
	 * Finds car bonus application number sequence for the mandant
	 *
	 * @param aMandantId Identifier of the mandant
	 * @return car bonus application sequence
	 */
	private BCcCarBonusApplicationNumberSequenceEO findCarBonusApplicationNumberSequenceEO(BCcDataId aMandantId) {
		DetachedCriteria criteria = DetachedCriteria.forClass(BCcCarBonusApplicationNumberSequenceEO.class, "cbans");

		criteria.add(Restrictions.eq(
				resolvePropertyName(
						"cbans",
						BCcgEntityMetadata.CAR_BONUS_APPLICATION_NUMBER_SEQUENCE_EO.MANDANT,
						BCcgEntityMetadata.MANDANT_EO.MANDANT_ID),
				aMandantId));

		BCcCarBonusApplicationNumberSequenceEO carBonusApplicationNumberSequenceEO = findUniqueByCriteria(
				BCcCarBonusApplicationNumberSequenceEO.class,
				false,
				criteria);
		return carBonusApplicationNumberSequenceEO;
	}

	@Override
	public BCcCarBonusApplicationBankProductEO findCarBonusApplicationBankProduct(BCcDataId aExternalBankProductId) {

		DetachedCriteria criteria = DetachedCriteria.forClass(BCcCarBonusApplicationBankProductEO.class, "cbabp");

		criteria.add(Restrictions.eq(
				resolvePropertyName(
						"cbabp",
						BCcgEntityMetadata.CAR_BONUS_APPLICATION_BANK_PRODUCT_EO.EXTERNAL_BANK_PRODUCT,
						BCcgEntityMetadata.EXTERNAL_BANK_PRODUCT_EO.EXTERNAL_BANK_PRODUCT_ID),
				aExternalBankProductId));

		BCcCarBonusApplicationBankProductEO carBonusApplicationBankProductEO = findUniqueByCriteria(
				BCcCarBonusApplicationBankProductEO.class,
				false,
				criteria);

		return carBonusApplicationBankProductEO;
	}

	@Override
	public BCcCarBonusApplicationBankProductEO insertCarBonusApplicationBankProduct(BCcCarBonusApplicationBankProductEO aCarBonusApplicationBankProductEO) {

		BCcCarBonusApplicationBankProductEO carBonusApplicationBankProductEO = insertData(aCarBonusApplicationBankProductEO, true);

		BCcCarBonusApplicationEO carBonusApplicationEO = aCarBonusApplicationBankProductEO.getCarBonusApplication();
		carBonusApplicationEO.getCarBonusApplicationBankProductCollection().add(aCarBonusApplicationBankProductEO);

		return carBonusApplicationBankProductEO;
	}

	@Override
	public void deleteCarBonusApplicationBankProduct(BCcCarBonusApplicationBankProductEO aCarBonusApplicationBankProductEO) {

		BCcCarBonusApplicationEO carBonusApplicationEO = aCarBonusApplicationBankProductEO.getCarBonusApplication();

		carBonusApplicationEO.getCarBonusApplicationBankProductCollection().remove(aCarBonusApplicationBankProductEO);

		deleteData(aCarBonusApplicationBankProductEO);
	}

	@Override
	public Map<BCcDataId, BCcCarBonusApplicationBankProductEO> getCarBonusApplicationBankProductMap(Collection<BCcDataId> aExternalBankProductIdCollection) {

		DetachedCriteria criteria = DetachedCriteria.forClass(BCcCarBonusApplicationBankProductEO.class, "cbabp");

		if (aExternalBankProductIdCollection != null && !aExternalBankProductIdCollection.isEmpty()) {
			criteria.add(BCsRestrictions.createInCriterion(resolvePropertyName(
					"cbabp",
					BCcgEntityMetadata.CAR_BONUS_APPLICATION_BANK_PRODUCT_EO.EXTERNAL_BANK_PRODUCT,
					BCcgEntityMetadata.EXTERNAL_BANK_PRODUCT_EO.EXTERNAL_BANK_PRODUCT_ID), aExternalBankProductIdCollection));
		}

		List<BCcCarBonusApplicationBankProductEO> list = findAll(criteria);

		return list.stream().collect(Collectors.toMap(cbabp -> cbabp.getExternalBankProduct().getExternalBankProductId(), cbabp -> cbabp));
	}

	@Override
	public BCcCarBonusApplicationFaultEO insertCarBonusApplicationFault(BCcCarBonusApplicationFaultEO aCarBonusApplicationFaultEO) {
		BCcCarBonusApplicationFaultEO carBonusApplicationFaultEO = insertData(aCarBonusApplicationFaultEO, true);
		carBonusApplicationFaultEO.getCarBonusApplication().getCarBonusApplicationFaultCollection().add(carBonusApplicationFaultEO);

		return carBonusApplicationFaultEO;
	}

	@Override
	public void deleteCarBonusApplicationFault(BCcCarBonusApplicationFaultEO aCarBonusApplicationFaultEO) {
		BCcCarBonusApplicationEO carBonusApplicationEO = aCarBonusApplicationFaultEO.getCarBonusApplication();
		carBonusApplicationEO.getCarBonusApplicationFaultCollection().remove(aCarBonusApplicationFaultEO);

		deleteData(aCarBonusApplicationFaultEO);
	}

	@Override
	public BCcCarBonusApplicationPaymentEO findCarBonusApplicationPayment(String aExternalPaymentIdent) {

		DetachedCriteria criteria = DetachedCriteria.forClass(BCcCarBonusApplicationPaymentEO.class, "cbap");
		criteria.add(Restrictions.eq(
				resolvePropertyName("cbap", BCcgEntityMetadata.CAR_BONUS_APPLICATION_PAYMENT_EO.EXTERNAL_PAYMENT_IDENT),
				aExternalPaymentIdent));

		BCcCarBonusApplicationPaymentEO result = findUniqueByCriteria(BCcCarBonusApplicationPaymentEO.class, false, criteria);
		return result;
	}

	@Override
	public BCcCarBonusApplicationPaymentEO insertCarBonusApplicationPayment(BCcCarBonusApplicationPaymentEO aCarBonusApplicationPaymentEO) {
		BCcCarBonusApplicationPaymentEO carBonusApplicationPaymentEO = insertData(aCarBonusApplicationPaymentEO, true);
		carBonusApplicationPaymentEO.getCarBonusApplication().getCarBonusApplicationPaymentCollection().add(carBonusApplicationPaymentEO);

		return carBonusApplicationPaymentEO;
	}

	@Override
	public void deleteCarBonusApplicationPayment(BCcCarBonusApplicationPaymentEO aCarBonusApplicationPaymentEO) {
		BCcCarBonusApplicationEO carBonusApplicationEO = aCarBonusApplicationPaymentEO.getCarBonusApplication();
		carBonusApplicationEO.getCarBonusApplicationPaymentCollection().remove(aCarBonusApplicationPaymentEO);

		deleteData(aCarBonusApplicationPaymentEO);
	}

	@Override
	public Map<String, BCcCarBonusApplicationPaymentEO> getCarBonusApplicationPaymentMap(String[] aExternalPaymentIdents) {

		DetachedCriteria criteria = DetachedCriteria.forClass(BCcCarBonusApplicationPaymentEO.class, "cbap");

		if (aExternalPaymentIdents != null && aExternalPaymentIdents.length > 0) {
			criteria.add(BCsRestrictions.createInCriterion(resolvePropertyName(
					"cbap",
					BCcgEntityMetadata.CAR_BONUS_APPLICATION_PAYMENT_EO.EXTERNAL_PAYMENT_IDENT), aExternalPaymentIdents));
		}

		List<BCcCarBonusApplicationPaymentEO> paymentList = findAll(criteria);

		Map<String, BCcCarBonusApplicationPaymentEO> map = paymentList.stream().collect(Collectors.toMap(
				BCcCarBonusApplicationPaymentEO::getExternalPaymentIdent,
				aCarBonusApplicationPaymentEO -> aCarBonusApplicationPaymentEO));
		return map;
	}

	@Override
	public BCcCarBonusApplicationAdvertisingSubsidyExportEO insertCarBonusApplicationAdvertisingSubsidyExport(
			BCcCarBonusApplicationAdvertisingSubsidyExportEO aCarBonusApplicationAdvertisingSubsidyExportEO) {
		BCcCarBonusApplicationAdvertisingSubsidyExportEO carBonusApplicationAdvertisingSubsidyExportEO = insertData(
				aCarBonusApplicationAdvertisingSubsidyExportEO,
				true);
		carBonusApplicationAdvertisingSubsidyExportEO.getCarBonusApplication().getCarBonusApplicationAdvertisingSubsidyExportCollection().add(
				carBonusApplicationAdvertisingSubsidyExportEO);

		return carBonusApplicationAdvertisingSubsidyExportEO;
	}

	@Override
	public void deleteCarBonusApplicationAdvertisingSubsidyExport(
			BCcCarBonusApplicationAdvertisingSubsidyExportEO aCarBonusApplicationAdvertisingSubsidyExportEO) {
		BCcCarBonusApplicationEO carBonusApplicationEO = aCarBonusApplicationAdvertisingSubsidyExportEO.getCarBonusApplication();
		carBonusApplicationEO.getCarBonusApplicationAdvertisingSubsidyExportCollection().remove(aCarBonusApplicationAdvertisingSubsidyExportEO);

		deleteData(aCarBonusApplicationAdvertisingSubsidyExportEO);
	}

	@Override
	public BCcCarBonusApplicationSpecialBonusEO insertCarBonusApplicationSpecialBonus(
			BCcCarBonusApplicationSpecialBonusEO aCarBonusApplicationSpecialBonusEO) {

		BCcCarBonusApplicationSpecialBonusEO carBonusApplicationSpecialBonusEO = insertData(aCarBonusApplicationSpecialBonusEO, true);

		BCcCarBonusApplicationEO carBonusApplicationEO = carBonusApplicationSpecialBonusEO.getCarBonusApplication();
		carBonusApplicationEO.getCarBonusApplicationSpecialBonusCollection().add(carBonusApplicationSpecialBonusEO);

		return carBonusApplicationSpecialBonusEO;
	}

	@Override
	public void deleteCarBonusApplicationSpecialBonus(BCcCarBonusApplicationSpecialBonusEO aCarBonusApplicationSpecialBonusEO) {

		BCcCarBonusApplicationEO carBonusApplicationEO = aCarBonusApplicationSpecialBonusEO.getCarBonusApplication();
		carBonusApplicationEO.getCarBonusApplicationSpecialBonusCollection().remove(aCarBonusApplicationSpecialBonusEO);

		deleteData(aCarBonusApplicationSpecialBonusEO);
	}

	@Override
	public BCcCarBonusApplicationLogEO insertCarBonusApplicationLog(BCcCarBonusApplicationLogEO aCarBonusApplicationLogEO) {
		BCcCarBonusApplicationLogEO carBonusApplicationLogEO = insertData(aCarBonusApplicationLogEO, true);
		carBonusApplicationLogEO.getCarBonusApplication().getCarBonusApplicationLogCollection().add(carBonusApplicationLogEO);

		return carBonusApplicationLogEO;
	}

	@Override
	public void deleteCarBonusApplicationLog(BCcCarBonusApplicationLogEO aCarBonusApplicationLogEO) {
		BCcCarBonusApplicationEO carBonusApplicationEO = aCarBonusApplicationLogEO.getCarBonusApplication();
		carBonusApplicationEO.getCarBonusApplicationLogCollection().remove(aCarBonusApplicationLogEO);

		deleteData(aCarBonusApplicationLogEO);
	}

	@Override
	public BCcExternalCarEO findExternalCar(
			BCcDataId aMandantId,
			String aVin,
			String aOrderNumber,
			String aProductionOrderNumber,
			String aSalesContractNumber) {

		DetachedCriteria criteria = DetachedCriteria.forClass(BCcExternalCarEO.class, "ec");

		criteria.add(Restrictions.eq(
				resolvePropertyName(
						"ec",
						BCcgEntityMetadata.EXTERNAL_CAR_EO.MANDANT,
						BCcgEntityMetadata.MANDANT_EO.MANDANT_ID),
				aMandantId));

		if (aVin != null) {
			if (aVin.length() == 17) {
				criteria.add(Restrictions.eq(resolvePropertyName("ec", BCcgEntityMetadata.EXTERNAL_CAR_EO.VIN), aVin));
			}
			else {
				criteria.add(Restrictions.ilike(resolvePropertyName("ec", BCcgEntityMetadata.EXTERNAL_CAR_EO.VIN), aVin, MatchMode.END));
			}
		}
		if (aOrderNumber != null) {
			criteria.add(Restrictions.eq(resolvePropertyName("ec", BCcgEntityMetadata.EXTERNAL_CAR_EO.ORDER_NUMBER), aOrderNumber));
		}
		if (aProductionOrderNumber != null) {
			criteria.add(Restrictions.eq(
					resolvePropertyName("ec", BCcgEntityMetadata.EXTERNAL_CAR_EO.PRODUCTION_ORDER_NUMBER),
					aProductionOrderNumber));
		}
		if (aSalesContractNumber != null) {
			criteria.add(Restrictions.eq(
					resolvePropertyName("ec", BCcgEntityMetadata.EXTERNAL_CAR_EO.SALES_CONTRACT_NUMBER),
					aSalesContractNumber));
		}

		List<BCcExternalCarEO> recordList = findAll(criteria);
		if (recordList.isEmpty()) {
			return null;
		}
		else if (recordList.size() > 1) {
			throw createDataNotFoundException("Unique record was not found for mandant [" + aMandantId + "], VIN [" + aVin + "], order number ["
					+ aOrderNumber + "], production order number [" + aProductionOrderNumber + "], sales contract number [" + aSalesContractNumber
					+ "]. There have been found more records [" + recordList.size() + "]!");
		}
		else {
			return recordList.get(0);
		}
	}

	@Override
	public BCcExternalCarEO getExternalCar(BCcDataId aExternalCarId, LockMode aLockMode) {
		BCcExternalCarEO externalCarEO = resolveData(BCcExternalCarEO.class, aExternalCarId, aLockMode);
		return externalCarEO;
	}

	@Override
	public BCcExternalCarEO insertExternalCar(BCcExternalCarEO aExternalCarEO) {

		BCcExternalCarEO externalCarEO = insertData(aExternalCarEO, true);
		return externalCarEO;
	}

	@Override
	public void updateExternalCar(BCcExternalCarEO aExternalCarEO) {
		updateData(aExternalCarEO);
	}

	@Override
	public void deleteExternalCar(BCcExternalCarEO aExternalCarEO) {
		deleteData(aExternalCarEO);
	}

	@Override
	public boolean resolveIsExternalCarReferenced(BCcDataId aExternalCarId) {
		boolean referenced = BCsCommonDaoUtils.resolveIsDataReferenced(new Class<?>[] {
				BCcCarBonusApplicationEO.class,
		}, new String[] {
				BCcgEntityMetadata.CAR_BONUS_APPLICATION_EO.EXTERNAL_CAR,
		}, BCcgEntityMetadata.EXTERNAL_CAR_EO.EXTERNAL_CAR_ID, aExternalCarId, getHibernateTemplate());

		return referenced;
	}

	@Override
	public Date resolveExternalCarExportDate(BCcDataId aMandantId) {
		DetachedCriteria criteria = DetachedCriteria.forClass(BCcExternalCarEO.class, "ec");

		criteria.setProjection(Projections.max(resolvePropertyName("ec", BCcgEntityMetadata.EXTERNAL_CAR_EO.EXPORT_DATE)));

		criteria.add(Restrictions.eq(
				resolvePropertyName(
						"ec",
						BCcgEntityMetadata.EXTERNAL_CAR_EO.MANDANT,
						BCcgEntityMetadata.MANDANT_EO.MANDANT_ID),
				aMandantId));

		List<Date> recordList = findAll(criteria);
		if (recordList.isEmpty()) {
			return null;
		}

		Date exportDate = recordList.get(0);
		return exportDate;
	}

	@Override
	public List<BCcExternalCarEO> getExternalCarList(
			BCcDataId aMandantId,
			String[] aDealerNumbers,
			Date aSalesContractStartDate,
			Date aSalesContractEndDate,
			boolean aEmptySalesContractDateAllowed,
			String aSearchPattern,
			Integer aStartIndex,
			Integer aRecordCount) {

		DetachedCriteria criteria = DetachedCriteria.forClass(BCcExternalCarEO.class, "ec");

		if (aMandantId != null) {
			criteria.add(Restrictions.eq(
					resolvePropertyName(
							"ec",
							BCcgEntityMetadata.EXTERNAL_CAR_EO.MANDANT,
							BCcgEntityMetadata.MANDANT_EO.MANDANT_ID),
					aMandantId));
		}

		if (aDealerNumbers != null && aDealerNumbers.length > 0) {
			String[] dealerNumbers = BCsCommonUtils.normalizeDealerNumbers(aDealerNumbers);
			criteria.add(BCsRestrictions.createInCriterion(
					resolvePropertyName("ec", BCcgEntityMetadata.EXTERNAL_CAR_EO.DEALER_NUMBER),
					dealerNumbers));
		}

		if (aSalesContractStartDate != null || aSalesContractEndDate != null) {
			Criterion salesContractDateCriterion = BCsRestrictions.createBetweenCriterion(
					resolvePropertyName("ec", BCcgEntityMetadata.EXTERNAL_CAR_EO.SALES_CONTRACT_DATE),
					aSalesContractStartDate,
					aSalesContractEndDate);
			if (aEmptySalesContractDateAllowed) {
				criteria.add(Restrictions.or(
						salesContractDateCriterion,
						Restrictions.isNull(resolvePropertyName("ec", BCcgEntityMetadata.EXTERNAL_CAR_EO.SALES_CONTRACT_DATE))));
			}
			else {
				criteria.add(salesContractDateCriterion);
			}
		}

		if (StringUtils.isNotEmpty(aSearchPattern)) {
			Disjunction disjunction = Restrictions.disjunction();

			if (aSearchPattern.length() == BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.ORDER_NUMBER_LENGTH) {
				disjunction.add(Restrictions.eq(
						resolvePropertyName("ec", BCcgEntityMetadata.EXTERNAL_CAR_EO.ORDER_NUMBER),
						aSearchPattern));
			}
			else {
				disjunction.add(Restrictions.ilike(
						resolvePropertyName("ec", BCcgEntityMetadata.EXTERNAL_CAR_EO.ORDER_NUMBER),
						aSearchPattern,
						MatchMode.ANYWHERE));
			}

			if (aSearchPattern.length() == BCcgMetadata.ECA_EXTERNAL_CAR_ENTITY.VIN_LENGTH) {
				disjunction.add(Restrictions.eq(
						resolvePropertyName("ec", BCcgEntityMetadata.EXTERNAL_CAR_EO.VIN),
						aSearchPattern));
			}
			else {
				disjunction.add(Restrictions.ilike(
						resolvePropertyName("ec", BCcgEntityMetadata.EXTERNAL_CAR_EO.VIN),
						aSearchPattern,
						MatchMode.ANYWHERE));
			}

			criteria.add(disjunction);
		}

		List<BCcExternalCarEO> recordList = findByCriteria(criteria, aStartIndex, aRecordCount);
		return recordList;
	}

	@Override
	public List<BCiExternalCarItemOTO> getExternalCarItemList(
			BCcDataId aMandantId, BCiDataFilterITO<?> aDataFilter) {

		BCcExternalCarCriteriaBuilder criteriaBuilder = new BCcExternalCarCriteriaBuilder(aMandantId);
		DetachedCriteria criteria = criteriaBuilder.buildCriteria(null, aDataFilter, true, true);
		criteria.setResultTransformer(Transformers.aliasToBean(BCcgdExternalCarItemOTO.class));

		List<BCiExternalCarItemOTO> list = findByCriteria(criteria, aDataFilter);

		return list;
	}

	@Override
	public Long getExternalCarItemCount(BCcDataId aMandantId, BCiDataFilterITO<?> aDataFilter) {

		BCcExternalCarCriteriaBuilder criteriaBuilder = new BCcExternalCarCriteriaBuilder(aMandantId);
		DetachedCriteria criteria = criteriaBuilder.buildCriteria(null, aDataFilter, false, false);

		Long count = this.getCount(criteria);

		return count;
	}

	@Override
	public BCcExternalCarModelVersionEO findExternalCarModelVersion(BCcDataId aMandantId, String aLcdvCode) {

		DetachedCriteria criteria = DetachedCriteria.forClass(BCcExternalCarModelVersionEO.class, "ecmv");

		criteria.add(Restrictions.eq(
				resolvePropertyName("ecmv", BCcgEntityMetadata.EXTERNAL_CAR_MODEL_VERSION_EO.LCDV_CODE),
				aLcdvCode));

		criteria.add(Restrictions.eq(
				resolvePropertyName(
						"ecmv",
						BCcgEntityMetadata.EXTERNAL_CAR_MODEL_VERSION_EO.MANDANT,
						BCcgEntityMetadata.MANDANT_EO.MANDANT_ID),
				aMandantId));

		BCcExternalCarModelVersionEO externalCarModelVersionEO = findUniqueByCriteria(BCcExternalCarModelVersionEO.class, false, criteria);

		return externalCarModelVersionEO;
	}

	@Override
	public BCcExternalCarModelVersionEO insertExternalCarModelVersion(BCcExternalCarModelVersionEO aExternalCarModelVersionEO) {
		BCcExternalCarModelVersionEO externalCarModelVersionEO = insertData(aExternalCarModelVersionEO, true);

		return externalCarModelVersionEO;
	}

	@Override
	public List<BCcExternalCarModelVersionEO> getExternalCarModelVersionList(
			BCcDataId aMandantId,
			Date aImportStartDate,
			Date aImportEndDate,
			BCnCarModelAttributeState... aCarModelAttributeStates) {

		DetachedCriteria criteria = DetachedCriteria.forClass(BCcExternalCarModelVersionEO.class, "ecmv");

		if (aMandantId != null) {
			criteria.add(Restrictions.eq(
					resolvePropertyName(
							"ecmv",
							BCcgEntityMetadata.EXTERNAL_CAR_MODEL_VERSION_EO.MANDANT,
							BCcgEntityMetadata.MANDANT_EO.MANDANT_ID),
					aMandantId));
		}

		if (aImportStartDate != null || aImportEndDate != null) {
			criteria.add(BCsRestrictions.createBetweenCriterion(resolvePropertyName(
					"ecmv",
					BCcgEntityMetadata.EXTERNAL_CAR_MODEL_VERSION_EO.IMPORT_DATE), aImportStartDate, aImportEndDate));
		}

		if (aCarModelAttributeStates != null && aCarModelAttributeStates.length > 0) {
			criteria.add(BCsRestrictions.createInCriterion(
					resolvePropertyName("ecmv", BCcgEntityMetadata.EXTERNAL_CAR_MODEL_VERSION_EO.STATE),
					aCarModelAttributeStates));
		}

		criteria.addOrder(Order.asc(resolvePropertyName("ecmv", BCcgEntityMetadata.EXTERNAL_CAR_MODEL_VERSION_EO.CAR_MODEL_YEAR_CODE)));
		criteria.addOrder(Order.asc(resolvePropertyName("ecmv", BCcgEntityMetadata.EXTERNAL_CAR_MODEL_VERSION_EO.CAR_MODEL_YEAR_VERSION_CODE)));
		criteria.addOrder(Order.asc(resolvePropertyName(
				"ecmv",
				BCcgEntityMetadata.EXTERNAL_CAR_MODEL_VERSION_EO.EXTERNAL_CAR_MODEL_VERSION_ID)));

		List<BCcExternalCarModelVersionEO> list = findAll(criteria);

		return list;
	}

	@Override
	public List<BCcExternalCarModelVersionEO> getExternalCarModelVersionList(
			BCcDataId aMandantId,
			Set<String> aIncludedCarLineCodeSet,
			Set<String> aExcludedCarLineCodeSet,
			Set<String> aIncludedCarBodyCodeSet,
			Set<String> aExcludedCarBodyCodeSet,
			Set<String> aIncludedCarDesignCodeSet,
			Set<String> aExcludedCarDesignCodeSet,
			Set<String> aIncludedCarEngineCodeSet,
			Set<String> aExcludedCarEngineCodeSet,
			Set<String> aIncludedCarGearBoxCodeSet,
			Set<String> aExcludedCarGearBoxCodeSet,
			Set<String> aIncludedCarCountryCodeSet,
			Set<String> aExcludedCarCountryCodeSet,
			Set<String> aIncludedCarCustomerSegmentCodeSet,
			Set<String> aExcludedCarCustomerSegmentCodeSet,
			Set<String> aIncludedCarModelYearCodeSet,
			Set<String> aExcludedCarModelYearCodeSet,
			Set<String> aIncludedCarFuelCodeSet,
			Set<String> aExcludedCarFuelCodeSet,
			Set<String> aIncludedCarUtilizationCodeSet,
			Set<String> aExcludedCarUtilizationCodeSet,
			BCnCarModelAttributeState... aCarModelAttributeStates) {

		DetachedCriteria criteria = DetachedCriteria.forClass(BCcExternalCarModelVersionEO.class, "ecmv");

		if (aMandantId != null) {
			criteria.add(Restrictions.eq(
					resolvePropertyName(
							"ecmv",
							BCcgEntityMetadata.EXTERNAL_CAR_MODEL_VERSION_EO.MANDANT,
							BCcgEntityMetadata.MANDANT_EO.MANDANT_ID),
					aMandantId));
		}

		if (aCarModelAttributeStates != null && aCarModelAttributeStates.length > 0) {
			criteria.add(BCsRestrictions.createInCriterion(
					resolvePropertyName("ecmv", BCcgEntityMetadata.EXTERNAL_CAR_MODEL_VERSION_EO.STATE),
					aCarModelAttributeStates));
		}

		appendCarModelVersionAttributeCodeCriteria(
				criteria,
				"ecmv",
				BCcgEntityMetadata.EXTERNAL_CAR_MODEL_VERSION_EO.CAR_LINE_CODE,
				aIncludedCarLineCodeSet,
				aExcludedCarLineCodeSet);

		appendCarModelVersionAttributeCodeCriteria(
				criteria,
				"ecmv",
				BCcgEntityMetadata.EXTERNAL_CAR_MODEL_VERSION_EO.CAR_BODY_CODE,
				aIncludedCarBodyCodeSet,
				aExcludedCarBodyCodeSet);

		appendCarModelVersionAttributeCodeCriteria(
				criteria,
				"ecmv",
				BCcgEntityMetadata.EXTERNAL_CAR_MODEL_VERSION_EO.CAR_DESIGN_CODE,
				aIncludedCarDesignCodeSet,
				aExcludedCarDesignCodeSet);

		appendCarModelVersionAttributeCodeCriteria(
				criteria,
				"ecmv",
				BCcgEntityMetadata.EXTERNAL_CAR_MODEL_VERSION_EO.CAR_ENGINE_CODE,
				aIncludedCarEngineCodeSet,
				aExcludedCarEngineCodeSet);

		appendCarModelVersionAttributeCodeCriteria(
				criteria,
				"ecmv",
				BCcgEntityMetadata.EXTERNAL_CAR_MODEL_VERSION_EO.CAR_GEAR_BOX_CODE,
				aIncludedCarGearBoxCodeSet,
				aExcludedCarGearBoxCodeSet);

		appendCarModelVersionAttributeCodeCriteria(
				criteria,
				"ecmv",
				BCcgEntityMetadata.EXTERNAL_CAR_MODEL_VERSION_EO.CAR_COUNTRY_CODE,
				aIncludedCarCountryCodeSet,
				aExcludedCarCountryCodeSet);

		appendCarModelVersionAttributeCodeCriteria(
				criteria,
				"ecmv",
				BCcgEntityMetadata.EXTERNAL_CAR_MODEL_VERSION_EO.CAR_CUSTOMER_SEGMENT_CODE,
				aIncludedCarCustomerSegmentCodeSet,
				aExcludedCarCustomerSegmentCodeSet);

		if (aIncludedCarModelYearCodeSet != null && !aIncludedCarModelYearCodeSet.isEmpty()) {

			Disjunction disjunction = Restrictions.disjunction();
			for (String code : aIncludedCarModelYearCodeSet) {
				disjunction.add(createCarModelYearCodeCriterion("ecmv", code));
			}

			criteria.add(disjunction);
		}

		if (aExcludedCarModelYearCodeSet != null && !aExcludedCarModelYearCodeSet.isEmpty()) {

			Disjunction disjunction = Restrictions.disjunction();
			for (String code : aExcludedCarModelYearCodeSet) {
				disjunction.add(createCarModelYearCodeCriterion("ecmv", code));
			}

			criteria.add(Restrictions.not(disjunction));
		}

		appendCarModelVersionAttributeCodeCriteria(
				criteria,
				"ecmv",
				BCcgEntityMetadata.EXTERNAL_CAR_MODEL_VERSION_EO.CAR_FUEL_CODE,
				aIncludedCarFuelCodeSet,
				aExcludedCarFuelCodeSet);

		appendCarModelVersionAttributeCodeCriteria(
				criteria,
				"ecmv",
				BCcgEntityMetadata.EXTERNAL_CAR_MODEL_VERSION_EO.CAR_UTILIZATION_CODE,
				aIncludedCarUtilizationCodeSet,
				aExcludedCarUtilizationCodeSet);

		criteria.addOrder(Order.asc(resolvePropertyName("ecmv", BCcgEntityMetadata.EXTERNAL_CAR_MODEL_VERSION_EO.SORT_ORDER)));
		criteria.addOrder(Order.asc(resolvePropertyName(
				"ecmv",
				BCcgEntityMetadata.EXTERNAL_CAR_MODEL_VERSION_EO.EXTERNAL_CAR_MODEL_VERSION_ID)));

		List<BCcExternalCarModelVersionEO> list = findAll(criteria);

		return list;
	}

	private void appendCarModelVersionAttributeCodeCriteria(
			DetachedCriteria aCriteria,
			String aEntityAlias,
			String aPropertyName,
			Set<String> aIncludedCodeSet,
			Set<String> aExcludedCodeSet) {

		if (aIncludedCodeSet != null && !aIncludedCodeSet.isEmpty()) {
			aCriteria.add(BCsRestrictions.createInCriterion(resolvePropertyName(aEntityAlias, aPropertyName), aIncludedCodeSet, false));
		}

		if (aExcludedCodeSet != null && !aExcludedCodeSet.isEmpty()) {
			aCriteria.add(Restrictions.not(BCsRestrictions.createInCriterion(
					resolvePropertyName(aEntityAlias, aPropertyName),
					aExcludedCodeSet,
					false)));
		}
	}

	private Criterion createCarModelYearCodeCriterion(String aEntityAlias, String aCarModelYearCode) {

		if (aCarModelYearCode == null || aCarModelYearCode.length() != 2) {
			throw new IllegalArgumentException("Invalid car model year code [" + aCarModelYearCode + "]");
		}

		String carModelYearCode = aCarModelYearCode.substring(0, 1);
		String carModelYearVersionCode = aCarModelYearCode.substring(1, 2);

		Conjunction conjunction = Restrictions.conjunction();
		conjunction.add(Restrictions.eq(
				resolvePropertyName(aEntityAlias, BCcgEntityMetadata.EXTERNAL_CAR_MODEL_VERSION_EO.CAR_MODEL_YEAR_CODE),
				carModelYearCode));

		if (!StringUtils.equals(carModelYearVersionCode, "*")) {
			conjunction.add(Restrictions.eq(
					resolvePropertyName(aEntityAlias, BCcgEntityMetadata.EXTERNAL_CAR_MODEL_VERSION_EO.CAR_MODEL_YEAR_VERSION_CODE),
					carModelYearVersionCode));
		}

		return conjunction;
	}

	@Override
	public BCcExternalCarLineEO findExternalCarLine(BCcDataId aMandantId, String aCarLineCode) {

		DetachedCriteria criteria = DetachedCriteria.forClass(BCcExternalCarLineEO.class, "ecl");

		criteria.add(Restrictions.eq(
				resolvePropertyName("ecl", BCcgEntityMetadata.EXTERNAL_CAR_LINE_EO.CAR_LINE_CODE),
				aCarLineCode));

		criteria.add(Restrictions.eq(
				resolvePropertyName(
						"ecl",
						BCcgEntityMetadata.EXTERNAL_CAR_LINE_EO.MANDANT,
						BCcgEntityMetadata.MANDANT_EO.MANDANT_ID),
				aMandantId));

		BCcExternalCarLineEO externalCarLineEO = findUniqueByCriteria(BCcExternalCarLineEO.class, false, criteria);

		return externalCarLineEO;
	}

	@Override
	public BCcExternalCarLineEO getExternalCarLine(BCcDataId aCarLineId, LockMode aLockMode) {

		BCcExternalCarLineEO externalCarLineEO = resolveData(BCcExternalCarLineEO.class, aCarLineId, aLockMode);
		return externalCarLineEO;
	}

	@Override
	public BCcExternalCarLineEO insertExternalCarLine(BCcExternalCarLineEO aExternalCarLineEO) {
		BCcExternalCarLineEO externalCarLineEO = insertData(aExternalCarLineEO, true);
		return externalCarLineEO;
	}

	@Override
	public List<BCcExternalCarLineEO> getExternalCarLineList(
			BCcDataId aMandantId,
			Date aImportStartDate,
			Date aImportEndDate,
			BCnCarModelAttributeState[] aCarModelAttributeStates,
			String aSearchPattern) {

		DetachedCriteria criteria = DetachedCriteria.forClass(BCcExternalCarLineEO.class, "ecl");

		if (aMandantId != null) {
			criteria.add(Restrictions.eq(
					resolvePropertyName(
							"ecl",
							BCcgEntityMetadata.EXTERNAL_CAR_LINE_EO.MANDANT,
							BCcgEntityMetadata.MANDANT_EO.MANDANT_ID),
					aMandantId));
		}

		appendExternalCarModelAttributeCriteria(
				criteria,
				aImportStartDate,
				aImportEndDate,
				aCarModelAttributeStates,
				aSearchPattern,
				"ecl",
				BCcgEntityMetadata.EXTERNAL_CAR_LINE_EO.IMPORT_DATE,
				BCcgEntityMetadata.EXTERNAL_CAR_LINE_EO.STATE,
				BCcgEntityMetadata.EXTERNAL_CAR_LINE_EO.CAR_LINE_CODE,
				BCcgEntityMetadata.EXTERNAL_CAR_LINE_EO.CAR_LINE_NAME);

		List<BCcExternalCarLineEO> list = findAll(criteria);

		return list;
	}

	@Override
	public BCcExternalCarBodyEO findExternalCarBody(
			BCcDataId aCarLineId,
			String aCarBodyCode) {

		DetachedCriteria criteria = DetachedCriteria.forClass(BCcExternalCarBodyEO.class, "ecb");

		criteria.add(Restrictions.eq(
				resolvePropertyName(
						"ecb",
						BCcgEntityMetadata.EXTERNAL_CAR_BODY_EO.EXTERNAL_CAR_LINE,
						BCcgEntityMetadata.EXTERNAL_CAR_LINE_EO.EXTERNAL_CAR_LINE_ID),
				aCarLineId));

		criteria.add(Restrictions.eq(resolvePropertyName("ecb", BCcgEntityMetadata.EXTERNAL_CAR_BODY_EO.CAR_BODY_CODE), aCarBodyCode));

		BCcExternalCarBodyEO externalCarBodyEO = findUniqueByCriteria(BCcExternalCarBodyEO.class, false, criteria);

		return externalCarBodyEO;
	}

	@Override
	public BCcExternalCarBodyEO insertExternalCarBody(BCcExternalCarBodyEO aExternalCarBodyEO) {
		BCcExternalCarBodyEO externalCarBodyEO = insertData(aExternalCarBodyEO, true);

		return externalCarBodyEO;
	}

	@Override
	public List<BCcExternalCarBodyEO> getExternalCarBodyList(
			BCcDataId aMandantId,
			BCcDataId aCarLineId,
			Date aImportStartDate,
			Date aImportEndDate,
			BCnCarModelAttributeState[] aCarModelAttributeStates, String aSearchPattern) {

		DetachedCriteria criteria = DetachedCriteria.forClass(BCcExternalCarBodyEO.class, "ecb");

		if (aMandantId != null || aCarLineId != null) {
			criteria.createAlias(resolvePropertyName("ecb", BCcgEntityMetadata.EXTERNAL_CAR_BODY_EO.EXTERNAL_CAR_LINE), "ecl");

			appendExternalCarLineCriteria(criteria, aMandantId, aCarLineId, "ecl");
		}

		appendExternalCarModelAttributeCriteria(
				criteria,
				aImportStartDate,
				aImportEndDate,
				aCarModelAttributeStates, aSearchPattern,
				"ecb",
				BCcgEntityMetadata.EXTERNAL_CAR_BODY_EO.IMPORT_DATE,
				BCcgEntityMetadata.EXTERNAL_CAR_BODY_EO.STATE,
				BCcgEntityMetadata.EXTERNAL_CAR_BODY_EO.CAR_BODY_CODE,
				BCcgEntityMetadata.EXTERNAL_CAR_BODY_EO.CAR_BODY_NAME);

		List<BCcExternalCarBodyEO> list = findAll(criteria);

		return list;
	}

	@Override
	public BCcExternalCarCountryEO findExternalCarCountry(
			BCcDataId aCarLineId,
			String aCarCountryCode) {

		DetachedCriteria criteria = DetachedCriteria.forClass(BCcExternalCarCountryEO.class, "ecc");

		criteria.add(Restrictions.eq(
				resolvePropertyName(
						"ecc",
						BCcgEntityMetadata.EXTERNAL_CAR_COUNTRY_EO.EXTERNAL_CAR_LINE,
						BCcgEntityMetadata.EXTERNAL_CAR_LINE_EO.EXTERNAL_CAR_LINE_ID),
				aCarLineId));

		criteria.add(Restrictions.eq(resolvePropertyName("ecc", BCcgEntityMetadata.EXTERNAL_CAR_COUNTRY_EO.CAR_COUNTRY_CODE), aCarCountryCode));

		BCcExternalCarCountryEO externalCarCountryEO = findUniqueByCriteria(BCcExternalCarCountryEO.class, false, criteria);

		return externalCarCountryEO;
	}

	@Override
	public BCcExternalCarCountryEO insertExternalCarCountry(BCcExternalCarCountryEO aExternalCarCountryEO) {
		BCcExternalCarCountryEO externalCarCountryEO = insertData(aExternalCarCountryEO, true);

		return externalCarCountryEO;
	}

	@Override
	public List<BCcExternalCarCountryEO> getExternalCarCountryList(
			BCcDataId aMandantId,
			BCcDataId aCarLineId,
			Date aImportStartDate,
			Date aImportEndDate,
			BCnCarModelAttributeState[] aCarModelAttributeStates, String aSearchPattern) {

		DetachedCriteria criteria = DetachedCriteria.forClass(BCcExternalCarCountryEO.class, "ecc");

		if (aMandantId != null || aCarLineId != null) {
			criteria.createAlias(resolvePropertyName("ecc", BCcgEntityMetadata.EXTERNAL_CAR_COUNTRY_EO.EXTERNAL_CAR_LINE), "ecl");

			appendExternalCarLineCriteria(criteria, aMandantId, aCarLineId, "ecl");
		}

		appendExternalCarModelAttributeCriteria(
				criteria,
				aImportStartDate,
				aImportEndDate,
				aCarModelAttributeStates, aSearchPattern,
				"ecc",
				BCcgEntityMetadata.EXTERNAL_CAR_COUNTRY_EO.IMPORT_DATE,
				BCcgEntityMetadata.EXTERNAL_CAR_COUNTRY_EO.STATE,
				BCcgEntityMetadata.EXTERNAL_CAR_COUNTRY_EO.CAR_COUNTRY_CODE,
				BCcgEntityMetadata.EXTERNAL_CAR_COUNTRY_EO.CAR_COUNTRY_NAME);

		List<BCcExternalCarCountryEO> list = findAll(criteria);

		return list;
	}

	@Override
	public Integer resolveExternalCarCountryMaxSortOrder(BCcDataId aMandantId) {

		DetachedCriteria criteria = DetachedCriteria.forClass(BCcExternalCarCountryEO.class, "ecc");

		if (aMandantId != null) {
			criteria.createAlias(resolvePropertyName("ecc", BCcgEntityMetadata.EXTERNAL_CAR_COUNTRY_EO.EXTERNAL_CAR_LINE), "ecl");

			criteria.add(Restrictions.eq(resolvePropertyName(
					"ecl",
					BCcgEntityMetadata.EXTERNAL_CAR_LINE_EO.MANDANT,
					BCcgEntityMetadata.MANDANT_EO.MANDANT_ID), aMandantId));
		}

		criteria.setProjection(Projections.max(resolvePropertyName("ecc", BCcgEntityMetadata.EXTERNAL_CAR_COUNTRY_EO.SORT_ORDER)));

		List<Integer> recordList = findAll(criteria);
		if (recordList.isEmpty()) {
			return null;
		}

		Integer sortOrder = recordList.get(0);
		return sortOrder;
	}

	@Override
	public BCcExternalCarCustomerSegmentEO findExternalCarCustomerSegment(
			BCcDataId aCarLineId,
			String aCarCustomerSegmentCode) {

		DetachedCriteria criteria = DetachedCriteria.forClass(BCcExternalCarCustomerSegmentEO.class, "eccs");

		criteria.add(Restrictions.eq(
				resolvePropertyName(
						"eccs",
						BCcgEntityMetadata.EXTERNAL_CAR_CUSTOMER_SEGMENT_EO.EXTERNAL_CAR_LINE,
						BCcgEntityMetadata.EXTERNAL_CAR_LINE_EO.EXTERNAL_CAR_LINE_ID),
				aCarLineId));

		criteria.add(Restrictions.eq(
				resolvePropertyName("eccs", BCcgEntityMetadata.EXTERNAL_CAR_CUSTOMER_SEGMENT_EO.CAR_CUSTOMER_SEGMENT_CODE),
				aCarCustomerSegmentCode));

		BCcExternalCarCustomerSegmentEO externalCarCustomerSegmentEO = findUniqueByCriteria(
				BCcExternalCarCustomerSegmentEO.class,
				false,
				criteria);

		return externalCarCustomerSegmentEO;

	}

	@Override
	public BCcExternalCarCustomerSegmentEO insertExternalCarCustomerSegment(BCcExternalCarCustomerSegmentEO aExternalCarCustomerSegmentEO) {

		BCcExternalCarCustomerSegmentEO externalCarCustomerSegmentEO = insertData(aExternalCarCustomerSegmentEO, true);
		return externalCarCustomerSegmentEO;
	}

	@Override
	public List<BCcExternalCarCustomerSegmentEO> getExternalCarCustomerSegmentList(
			BCcDataId aMandantId,
			BCcDataId aCarLineId,
			Date aImportStartDate,
			Date aImportEndDate,
			BCnCarModelAttributeState[] aCarModelAttributeStates, String aSearchPattern) {

		DetachedCriteria criteria = DetachedCriteria.forClass(BCcExternalCarCustomerSegmentEO.class, "eccs");

		if (aMandantId != null || aCarLineId != null) {
			criteria.createAlias(resolvePropertyName("eccs", BCcgEntityMetadata.EXTERNAL_CAR_CUSTOMER_SEGMENT_EO.EXTERNAL_CAR_LINE), "ecl");

			appendExternalCarLineCriteria(criteria, aMandantId, aCarLineId, "ecl");
		}

		appendExternalCarModelAttributeCriteria(
				criteria,
				aImportStartDate,
				aImportEndDate,
				aCarModelAttributeStates, aSearchPattern,
				"eccs",
				BCcgEntityMetadata.EXTERNAL_CAR_CUSTOMER_SEGMENT_EO.IMPORT_DATE,
				BCcgEntityMetadata.EXTERNAL_CAR_CUSTOMER_SEGMENT_EO.STATE,
				BCcgEntityMetadata.EXTERNAL_CAR_CUSTOMER_SEGMENT_EO.CAR_CUSTOMER_SEGMENT_CODE,
				BCcgEntityMetadata.EXTERNAL_CAR_CUSTOMER_SEGMENT_EO.CAR_CUSTOMER_SEGMENT_NAME);

		List<BCcExternalCarCustomerSegmentEO> list = findAll(criteria);

		return list;
	}

	@Override
	public Integer resolveExternalCarCustomerSegmentMaxSortOrder(BCcDataId aMandantId) {

		DetachedCriteria criteria = DetachedCriteria.forClass(BCcExternalCarCustomerSegmentEO.class, "eccs");

		if (aMandantId != null) {
			criteria.createAlias(resolvePropertyName("eccs", BCcgEntityMetadata.EXTERNAL_CAR_CUSTOMER_SEGMENT_EO.EXTERNAL_CAR_LINE), "ecl");

			criteria.add(Restrictions.eq(resolvePropertyName(
					"ecl",
					BCcgEntityMetadata.EXTERNAL_CAR_LINE_EO.MANDANT,
					BCcgEntityMetadata.MANDANT_EO.MANDANT_ID), aMandantId));
		}

		criteria.setProjection(Projections.max(resolvePropertyName("eccs", BCcgEntityMetadata.EXTERNAL_CAR_CUSTOMER_SEGMENT_EO.SORT_ORDER)));

		List<Integer> recordList = findAll(criteria);
		if (recordList.isEmpty()) {
			return null;
		}

		Integer sortOrder = recordList.get(0);
		return sortOrder;

	}

	@Override
	public BCcExternalCarDesignEO findExternalCarDesign(
			BCcDataId aCarLineId,
			String aCarDesignCode) {

		DetachedCriteria criteria = DetachedCriteria.forClass(BCcExternalCarDesignEO.class, "ecd");

		criteria.add(Restrictions.eq(
				resolvePropertyName(
						"ecd",
						BCcgEntityMetadata.EXTERNAL_CAR_DESIGN_EO.EXTERNAL_CAR_LINE,
						BCcgEntityMetadata.EXTERNAL_CAR_LINE_EO.EXTERNAL_CAR_LINE_ID),
				aCarLineId));

		criteria.add(Restrictions.eq(resolvePropertyName("ecd", BCcgEntityMetadata.EXTERNAL_CAR_DESIGN_EO.CAR_DESIGN_CODE), aCarDesignCode));

		BCcExternalCarDesignEO externalCarDesignEO = findUniqueByCriteria(BCcExternalCarDesignEO.class, false, criteria);

		return externalCarDesignEO;
	}

	@Override
	public BCcExternalCarDesignEO insertExternalCarDesign(BCcExternalCarDesignEO aExternalCarDesignEO) {
		BCcExternalCarDesignEO externalCarDesignEO = insertData(aExternalCarDesignEO, true);

		return externalCarDesignEO;
	}

	@Override
	public List<BCcExternalCarDesignEO> getExternalCarDesignList(
			BCcDataId aMandantId,
			BCcDataId aCarLineId,
			Date aImportStartDate,
			Date aImportEndDate,
			BCnCarModelAttributeState[] aCarModelAttributeStates, String aSearchPattern) {

		DetachedCriteria criteria = DetachedCriteria.forClass(BCcExternalCarDesignEO.class, "ecd");

		if (aMandantId != null || aCarLineId != null) {
			criteria.createAlias(resolvePropertyName("ecd", BCcgEntityMetadata.EXTERNAL_CAR_DESIGN_EO.EXTERNAL_CAR_LINE), "ecl");

			appendExternalCarLineCriteria(criteria, aMandantId, aCarLineId, "ecl");
		}

		appendExternalCarModelAttributeCriteria(
				criteria,
				aImportStartDate,
				aImportEndDate,
				aCarModelAttributeStates, aSearchPattern,
				"ecd",
				BCcgEntityMetadata.EXTERNAL_CAR_DESIGN_EO.IMPORT_DATE,
				BCcgEntityMetadata.EXTERNAL_CAR_DESIGN_EO.STATE,
				BCcgEntityMetadata.EXTERNAL_CAR_DESIGN_EO.CAR_DESIGN_CODE,
				BCcgEntityMetadata.EXTERNAL_CAR_DESIGN_EO.CAR_DESIGN_NAME);

		List<BCcExternalCarDesignEO> list = findAll(criteria);

		return list;
	}

	@Override
	public BCcExternalCarEngineEO findExternalCarEngine(
			BCcDataId aCarLineId,
			String aCarEngineCode) {

		DetachedCriteria criteria = DetachedCriteria.forClass(BCcExternalCarEngineEO.class, "ece");

		criteria.add(Restrictions.eq(
				resolvePropertyName(
						"ece",
						BCcgEntityMetadata.EXTERNAL_CAR_ENGINE_EO.EXTERNAL_CAR_LINE,
						BCcgEntityMetadata.EXTERNAL_CAR_LINE_EO.EXTERNAL_CAR_LINE_ID),
				aCarLineId));

		criteria.add(Restrictions.eq(resolvePropertyName("ece", BCcgEntityMetadata.EXTERNAL_CAR_ENGINE_EO.CAR_ENGINE_CODE), aCarEngineCode));

		BCcExternalCarEngineEO externalCarEngineEO = findUniqueByCriteria(BCcExternalCarEngineEO.class, false, criteria);

		return externalCarEngineEO;
	}

	@Override
	public BCcExternalCarEngineEO insertExternalCarEngine(BCcExternalCarEngineEO aExternalCarEngineEO) {
		BCcExternalCarEngineEO externalCarEngineEO = insertData(aExternalCarEngineEO, true);

		return externalCarEngineEO;
	}

	@Override
	public List<BCcExternalCarEngineEO> getExternalCarEngineList(
			BCcDataId aMandantId,
			BCcDataId aCarLineId,
			Date aImportStartDate,
			Date aImportEndDate,
			BCnCarModelAttributeState[] aCarModelAttributeStates, String aSearchPattern) {

		DetachedCriteria criteria = DetachedCriteria.forClass(BCcExternalCarEngineEO.class, "ece");

		if (aMandantId != null || aCarLineId != null) {
			criteria.createAlias(resolvePropertyName("ece", BCcgEntityMetadata.EXTERNAL_CAR_ENGINE_EO.EXTERNAL_CAR_LINE), "ecl");

			appendExternalCarLineCriteria(criteria, aMandantId, aCarLineId, "ecl");
		}

		appendExternalCarModelAttributeCriteria(
				criteria,
				aImportStartDate,
				aImportEndDate,
				aCarModelAttributeStates, aSearchPattern,
				"ece",
				BCcgEntityMetadata.EXTERNAL_CAR_ENGINE_EO.IMPORT_DATE,
				BCcgEntityMetadata.EXTERNAL_CAR_ENGINE_EO.STATE,
				BCcgEntityMetadata.EXTERNAL_CAR_ENGINE_EO.CAR_ENGINE_CODE,
				BCcgEntityMetadata.EXTERNAL_CAR_ENGINE_EO.CAR_ENGINE_NAME);

		List<BCcExternalCarEngineEO> list = findAll(criteria);

		return list;
	}

	@Override
	public BCcExternalCarFuelEO findExternalCarFuel(BCcDataId aMandantId, String aCarFuelCode) {

		DetachedCriteria criteria = DetachedCriteria.forClass(BCcExternalCarFuelEO.class, "ecf");

		criteria.add(Restrictions.eq(
				resolvePropertyName(
						"ecf",
						BCcgEntityMetadata.EXTERNAL_CAR_FUEL_EO.MANDANT,
						BCcgEntityMetadata.MANDANT_EO.MANDANT_ID),
				aMandantId));

		criteria.add(Restrictions.eq(resolvePropertyName("ecf", BCcgEntityMetadata.EXTERNAL_CAR_FUEL_EO.CAR_FUEL_CODE), aCarFuelCode));

		BCcExternalCarFuelEO externalCarFuelEO = findUniqueByCriteria(BCcExternalCarFuelEO.class, false, criteria);

		return externalCarFuelEO;
	}

	@Override
	public BCcExternalCarFuelEO insertExternalCarFuel(BCcExternalCarFuelEO aExternalCarFuelEO) {
		BCcExternalCarFuelEO externalCarFuelEO = insertData(aExternalCarFuelEO, true);

		return externalCarFuelEO;
	}

	@Override
	public List<BCcExternalCarFuelEO> getExternalCarFuelList(
			BCcDataId aMandantId,
			Date aImportStartDate,
			Date aImportEndDate,
			BCnCarModelAttributeState[] aCarModelAttributeStates, String aSearchPattern) {

		DetachedCriteria criteria = DetachedCriteria.forClass(BCcExternalCarFuelEO.class, "ecf");

		if (aMandantId != null) {
			criteria.add(Restrictions.eq(
					resolvePropertyName(
							"ecf",
							BCcgEntityMetadata.EXTERNAL_CAR_FUEL_EO.MANDANT,
							BCcgEntityMetadata.MANDANT_EO.MANDANT_ID),
					aMandantId));
		}

		appendExternalCarModelAttributeCriteria(
				criteria,
				aImportStartDate,
				aImportEndDate,
				aCarModelAttributeStates, aSearchPattern,
				"ecf",
				BCcgEntityMetadata.EXTERNAL_CAR_FUEL_EO.IMPORT_DATE,
				BCcgEntityMetadata.EXTERNAL_CAR_FUEL_EO.STATE,
				BCcgEntityMetadata.EXTERNAL_CAR_FUEL_EO.CAR_FUEL_CODE,
				BCcgEntityMetadata.EXTERNAL_CAR_FUEL_EO.CAR_FUEL_NAME);

		List<BCcExternalCarFuelEO> list = findAll(criteria);

		return list;
	}

	@Override
	public BCcExternalCarGearBoxEO findExternalCarGearBox(
			BCcDataId aCarLineId,
			String aCarGearBoxCode) {

		DetachedCriteria criteria = DetachedCriteria.forClass(BCcExternalCarGearBoxEO.class, "ecgb");

		criteria.add(Restrictions.eq(
				resolvePropertyName(
						"ecgb",
						BCcgEntityMetadata.EXTERNAL_CAR_GEAR_BOX_EO.EXTERNAL_CAR_LINE,
						BCcgEntityMetadata.EXTERNAL_CAR_LINE_EO.EXTERNAL_CAR_LINE_ID),
				aCarLineId));

		criteria.add(Restrictions.eq(
				resolvePropertyName("ecgb", BCcgEntityMetadata.EXTERNAL_CAR_GEAR_BOX_EO.CAR_GEAR_BOX_CODE),
				aCarGearBoxCode));

		BCcExternalCarGearBoxEO externalCarGearBoxEO = findUniqueByCriteria(
				BCcExternalCarGearBoxEO.class,
				false,
				criteria);

		return externalCarGearBoxEO;

	}

	@Override
	public BCcExternalCarGearBoxEO insertExternalCarGearBox(BCcExternalCarGearBoxEO aExternalCarGearBoxEO) {

		BCcExternalCarGearBoxEO externalCarGearBoxEO = insertData(aExternalCarGearBoxEO, true);
		return externalCarGearBoxEO;
	}

	@Override
	public List<BCcExternalCarGearBoxEO> getExternalCarGearBoxList(
			BCcDataId aMandantId,
			BCcDataId aCarLineId,
			Date aImportStartDate,
			Date aImportEndDate,
			BCnCarModelAttributeState[] aCarModelAttributeStates, String aSearchPattern) {

		DetachedCriteria criteria = DetachedCriteria.forClass(BCcExternalCarGearBoxEO.class, "ecgb");

		if (aMandantId != null || aCarLineId != null) {
			criteria.createAlias(resolvePropertyName("ecgb", BCcgEntityMetadata.EXTERNAL_CAR_GEAR_BOX_EO.EXTERNAL_CAR_LINE), "ecl");

			appendExternalCarLineCriteria(criteria, aMandantId, aCarLineId, "ecl");
		}

		appendExternalCarModelAttributeCriteria(
				criteria,
				aImportStartDate,
				aImportEndDate,
				aCarModelAttributeStates, aSearchPattern,
				"ecgb",
				BCcgEntityMetadata.EXTERNAL_CAR_GEAR_BOX_EO.IMPORT_DATE,
				BCcgEntityMetadata.EXTERNAL_CAR_GEAR_BOX_EO.STATE,
				BCcgEntityMetadata.EXTERNAL_CAR_GEAR_BOX_EO.CAR_GEAR_BOX_CODE,
				BCcgEntityMetadata.EXTERNAL_CAR_GEAR_BOX_EO.CAR_GEAR_BOX_NAME);

		List<BCcExternalCarGearBoxEO> list = findAll(criteria);

		return list;
	}

	@Override
	public BCcExternalCarTaxEO findExternalCarTax(BCcDataId aMandantId, String aCarTaxCode) {

		DetachedCriteria criteria = DetachedCriteria.forClass(BCcExternalCarTaxEO.class, "ect");

		criteria.add(Restrictions.eq(
				resolvePropertyName(
						"ect",
						BCcgEntityMetadata.EXTERNAL_CAR_TAX_EO.MANDANT,
						BCcgEntityMetadata.MANDANT_EO.MANDANT_ID),
				aMandantId));

		criteria.add(Restrictions.eq(resolvePropertyName("ect", BCcgEntityMetadata.EXTERNAL_CAR_TAX_EO.CAR_TAX_CODE), aCarTaxCode));

		BCcExternalCarTaxEO externalCarTaxEO = findUniqueByCriteria(BCcExternalCarTaxEO.class, false, criteria);

		return externalCarTaxEO;
	}

	@Override
	public BCcExternalCarTaxEO insertExternalCarTax(BCcExternalCarTaxEO aExternalCarTaxEO) {
		BCcExternalCarTaxEO externalCarTaxEO = insertData(aExternalCarTaxEO, true);

		return externalCarTaxEO;
	}

	@Override
	public List<BCcExternalCarTaxEO> getExternalCarTaxList(
			BCcDataId aMandantId,
			Date aImportStartDate,
			Date aImportEndDate,
			BCnCarModelAttributeState[] aCarModelAttributeStates, String aSearchPattern) {

		DetachedCriteria criteria = DetachedCriteria.forClass(BCcExternalCarTaxEO.class, "ect");

		if (aMandantId != null) {
			criteria.add(Restrictions.eq(
					resolvePropertyName(
							"ect",
							BCcgEntityMetadata.EXTERNAL_CAR_TAX_EO.MANDANT,
							BCcgEntityMetadata.MANDANT_EO.MANDANT_ID),
					aMandantId));
		}

		appendExternalCarModelAttributeCriteria(
				criteria,
				aImportStartDate,
				aImportEndDate,
				aCarModelAttributeStates, aSearchPattern,
				"ect",
				BCcgEntityMetadata.EXTERNAL_CAR_TAX_EO.IMPORT_DATE,
				BCcgEntityMetadata.EXTERNAL_CAR_TAX_EO.STATE,
				BCcgEntityMetadata.EXTERNAL_CAR_TAX_EO.CAR_TAX_CODE,
				BCcgEntityMetadata.EXTERNAL_CAR_TAX_EO.CAR_TAX_NAME
		);

		List<BCcExternalCarTaxEO> list = findAll(criteria);

		return list;
	}

	@Override
	public Integer resolveExternalCarTaxMaxSortOrder(BCcDataId aMandantId) {

		DetachedCriteria criteria = DetachedCriteria.forClass(BCcExternalCarTaxEO.class, "ect");

		if (aMandantId != null) {
			criteria.add(Restrictions.eq(
					resolvePropertyName(
							"ect",
							BCcgEntityMetadata.EXTERNAL_CAR_TAX_EO.MANDANT,
							BCcgEntityMetadata.MANDANT_EO.MANDANT_ID),
					aMandantId));
		}

		criteria.setProjection(Projections.max(resolvePropertyName("ect", BCcgEntityMetadata.EXTERNAL_CAR_TAX_EO.SORT_ORDER)));

		List<Integer> recordList = findAll(criteria);
		if (recordList.isEmpty()) {
			return null;
		}

		Integer sortOrder = recordList.get(0);
		return sortOrder;
	}

	@Override
	public BCcExternalCarUtilizationEO findExternalCarUtilization(BCcDataId aMandantId, String aCarUtilizationCode) {

		DetachedCriteria criteria = DetachedCriteria.forClass(BCcExternalCarUtilizationEO.class, "ecu");

		criteria.add(Restrictions.eq(
				resolvePropertyName(
						"ecu",
						BCcgEntityMetadata.EXTERNAL_CAR_UTILIZATION_EO.MANDANT,
						BCcgEntityMetadata.MANDANT_EO.MANDANT_ID),
				aMandantId));

		criteria.add(Restrictions.eq(
				resolvePropertyName("ecu", BCcgEntityMetadata.EXTERNAL_CAR_UTILIZATION_EO.CAR_UTILIZATION_CODE),
				aCarUtilizationCode));

		BCcExternalCarUtilizationEO externalCarUtilizationEO = findUniqueByCriteria(BCcExternalCarUtilizationEO.class, false, criteria);

		return externalCarUtilizationEO;
	}

	@Override
	public BCcExternalCarUtilizationEO insertExternalCarUtilization(BCcExternalCarUtilizationEO aExternalCarUtilizationEO) {
		BCcExternalCarUtilizationEO externalCarUtilizationEO = insertData(aExternalCarUtilizationEO, true);

		return externalCarUtilizationEO;
	}

	@Override
	public List<BCcExternalCarUtilizationEO> getExternalCarUtilizationList(
			BCcDataId aMandantId,
			Date aImportStartDate,
			Date aImportEndDate,
			BCnCarModelAttributeState[] aCarModelAttributeStates, String aSearchPattern) {

		DetachedCriteria criteria = DetachedCriteria.forClass(BCcExternalCarUtilizationEO.class, "ecu");

		if (aMandantId != null) {
			criteria.add(Restrictions.eq(
					resolvePropertyName(
							"ecu",
							BCcgEntityMetadata.EXTERNAL_CAR_UTILIZATION_EO.MANDANT,
							BCcgEntityMetadata.MANDANT_EO.MANDANT_ID),
					aMandantId));
		}

		appendExternalCarModelAttributeCriteria(
				criteria,
				aImportStartDate,
				aImportEndDate,
				aCarModelAttributeStates, aSearchPattern,
				"ecu",
				BCcgEntityMetadata.EXTERNAL_CAR_UTILIZATION_EO.IMPORT_DATE,
				BCcgEntityMetadata.EXTERNAL_CAR_UTILIZATION_EO.STATE,
				BCcgEntityMetadata.EXTERNAL_CAR_UTILIZATION_EO.CAR_UTILIZATION_CODE,
				BCcgEntityMetadata.EXTERNAL_CAR_UTILIZATION_EO.CAR_UTILIZATION_NAME
		);

		List<BCcExternalCarUtilizationEO> list = findAll(criteria);

		return list;
	}

	private void appendExternalCarLineCriteria(
			DetachedCriteria aCriteria,
			BCcDataId aMandantId,
			BCcDataId aExternalCarLineId,
			String aExternalCarLineAlias) {

		if (aMandantId != null) {
			aCriteria.add(Restrictions.eq(resolvePropertyName(
					aExternalCarLineAlias,
					BCcgEntityMetadata.EXTERNAL_CAR_LINE_EO.MANDANT,
					BCcgEntityMetadata.MANDANT_EO.MANDANT_ID), aMandantId));
		}

		if (aExternalCarLineId != null) {
			aCriteria.add(Restrictions.eq(resolvePropertyName(
					aExternalCarLineAlias,
					BCcgEntityMetadata.EXTERNAL_CAR_LINE_EO.EXTERNAL_CAR_LINE_ID), aExternalCarLineId));
		}

	}

	private void appendExternalCarModelAttributeCriteria(
			DetachedCriteria aCriteria,
			Date aImportStartDate,
			Date aImportEndDate,
			BCnCarModelAttributeState[] aCarModelAttributeStates,
			String aSearchPattern,
			String aEntityAlias,
			String aImportDateField,
			String aStateField,
			String aAttributeCodeField,
			String aAttributeNameField) {

		if (aImportStartDate != null || aImportEndDate != null) {
			aCriteria.add(BCsRestrictions.createBetweenCriterion(resolvePropertyName(
					aEntityAlias,
					aImportDateField), aImportStartDate, aImportEndDate));
		}

		if (StringUtils.isNotEmpty(aSearchPattern)) {
			Disjunction disjunction = Restrictions.disjunction();

			disjunction.add(Restrictions.ilike(
					resolvePropertyName(aEntityAlias, aAttributeCodeField),
					aSearchPattern,
					MatchMode.ANYWHERE));
			disjunction.add(Restrictions.ilike(
					resolvePropertyName(aEntityAlias, aAttributeNameField),
					aSearchPattern,
					MatchMode.ANYWHERE));

			aCriteria.add(disjunction);
		}

		if (aCarModelAttributeStates != null && aCarModelAttributeStates.length > 0) {
			aCriteria.add(BCsRestrictions.createInCriterion(resolvePropertyName(aEntityAlias, aStateField), aCarModelAttributeStates, false));
		}

	}

	@Override
	public BCcExternalCarLcdvCodeEO insertExternalCarLcdvCode(BCcExternalCarLcdvCodeEO aExternalCarLcdvCodeEO) {
		BCcExternalCarLcdvCodeEO externalCarLcdvCodeEO = insertData(aExternalCarLcdvCodeEO, true);
		return externalCarLcdvCodeEO;
	}

	@Override
	public void deleteExternalCarLcdvCode(BCcExternalCarLcdvCodeEO aExternalCarLcdvCodeEO) {
		deleteData(aExternalCarLcdvCodeEO);
	}

	@Override
	public List<BCcExternalCarLcdvCodeEO> getExternalCarLcdvCodeList(BCcDataId aMandantId, String aCarModelVersionName, String aLcdvCode) {
		DetachedCriteria criteria = DetachedCriteria.forClass(BCcExternalCarLcdvCodeEO.class, "eclc");

		if (aMandantId != null) {
			criteria.add(Restrictions.eq(resolvePropertyName(
					"eclc",
					BCcgEntityMetadata.EXTERNAL_CAR_LCDV_CODE_EO.MANDANT,
					BCcgEntityMetadata.MANDANT_EO.MANDANT_ID), aMandantId));
		}

		if (aCarModelVersionName != null) {
			criteria.add(Restrictions.eq(resolvePropertyName(
					"eclc",
					BCcgEntityMetadata.EXTERNAL_CAR_LCDV_CODE_EO.CAR_MODEL_VERSION_NAME), aCarModelVersionName));
		}

		if (aLcdvCode != null) {
			criteria.add(Restrictions.eq(resolvePropertyName(
					"eclc",
					BCcgEntityMetadata.EXTERNAL_CAR_LCDV_CODE_EO.LCDV_CODE), aLcdvCode));
		}

		List<BCcExternalCarLcdvCodeEO> externalCarLcdvCodeList = findAll(criteria);
		return externalCarLcdvCodeList;
	}

	@Override
	public Map<String, List<String>> getExternalCarModelVersionMap(BCcDataId aMandantId, Date aStartChangeDate, Date aEndChangeDate) {
		DetachedCriteria criteria = DetachedCriteria.forClass(BCcExternalCarEO.class, "ec");

		List<String> lcdvCodeElementList = new ArrayList<>(Arrays.asList(
				BCcgEntityMetadata.EXTERNAL_CAR_EO.CAR_BODY_CODE,
				BCcgEntityMetadata.EXTERNAL_CAR_EO.CAR_DESIGN_CODE,
				BCcgEntityMetadata.EXTERNAL_CAR_EO.CAR_ENGINE_TYPE,
				BCcgEntityMetadata.EXTERNAL_CAR_EO.CAR_GEAR_TYPE,
				BCcgEntityMetadata.EXTERNAL_CAR_EO.CAR_COUNTRY_CODE,
				BCcgEntityMetadata.EXTERNAL_CAR_EO.CAR_CUSTOMER_SEGMENT
		));

		ProjectionList projectionList = Projections.projectionList();
		projectionList.add(Projections.groupProperty(resolvePropertyName("ec", BCcgEntityMetadata.EXTERNAL_CAR_EO.CAR_MODEL_VERSION)));
		projectionList.add(BCsSqlProjections.sqlProjectionGrouped(
				lcdvCodeElementList.stream().reduce(
						resolveSqlPropertyName("ec", BCcgEntityMetadata.EXTERNAL_CAR_EO.CAR_LINE_CODE),
						(aResult, aElement) -> aResult + " + " + resolveSqlPropertyName("ec", aElement)),
				"lcdvCode", new StringType()));

		criteria.setProjection(projectionList);

		if (aMandantId != null) {
			criteria.add(Restrictions.eq(resolvePropertyName(
					"ec",
					BCcgEntityMetadata.EXTERNAL_CAR_EO.MANDANT,
					BCcgEntityMetadata.MANDANT_EO.MANDANT_ID), aMandantId));
		}

		if (aStartChangeDate != null || aEndChangeDate != null) {
			criteria.add(BCsRestrictions.createBetweenCriterion(
					resolvePropertyName("ec", BCcgEntityMetadata.EXTERNAL_CAR_EO.CHANGE_DATE),
					aStartChangeDate,
					aEndChangeDate));
		}

		criteria.add(Restrictions.isNotNull(resolvePropertyName("ec", BCcgEntityMetadata.EXTERNAL_CAR_EO.CAR_MODEL_VERSION)));

		List<Object[]> recordList = findAll(criteria);

		Map<String, List<String>> lcdvCodeMap = recordList.stream()
				.filter(e -> StringUtils.isNotEmpty((String) e[0]))
				.collect(Collectors.groupingBy(e -> (String) e[0], Collectors.mapping(e -> (String) e[1], Collectors.toList())));

		return lcdvCodeMap;
	}

	@Override
	public Integer resolveRetailCarCount(
			BCcDataId aMandantId,
			BCcDataId aRegionId,
			BCcDataId aDealerId,
			Date aStartSalesContractDate,
			Date aEndSalesContractDate,
			String... aCustomerContractUsageTypes) {

		DetachedCriteria criteria = DetachedCriteria.forClass(BCcExternalCarEO.class, "ec");

		if (aMandantId != null) {
			criteria.add(Restrictions.eq(
					resolvePropertyName(
							"ec",
							BCcgEntityMetadata.EXTERNAL_CAR_EO.MANDANT,
							BCcgEntityMetadata.MANDANT_EO.MANDANT_ID),
					aMandantId));
		}

		/* Only the cars which are matching with existing dealers are considered */
		DetachedCriteria dealerCriteria = DetachedCriteria.forClass(BCcDealerEO.class, "d");

		dealerCriteria.setProjection(Projections.id());

		dealerCriteria.add(BCsCommonDaoUtils.createDealerNumbersEqualCriterion(
				"d",
				BCcgEntityMetadata.DEALER_EO.DEALER_NUMBER,
				"ec",
				BCcgEntityMetadata.EXTERNAL_CAR_EO.DEALER_NUMBER));

		if (aMandantId != null) {
			dealerCriteria.add(Restrictions.eq(
					resolvePropertyName(
							"d",
							BCcgEntityMetadata.DEALER_EO.MANDANT,
							BCcgEntityMetadata.MANDANT_EO.MANDANT_ID),
					aMandantId));
		}

		if ((aRegionId != null) || (aDealerId != null)) {

			if (aRegionId != null) {

				dealerCriteria.createAlias(
						resolvePropertyName("d", BCcgEntityMetadata.DEALER_EO.SALES_AREA),
						"sa",
						JoinType.LEFT_OUTER_JOIN);
				dealerCriteria.createAlias(
						resolvePropertyName("sa", BCcgEntityMetadata.SALES_AREA_EO.REGION),
						"r",
						JoinType.LEFT_OUTER_JOIN);

				dealerCriteria.createAlias(
						resolvePropertyName("d", BCcgEntityMetadata.DEALER_EO.PREFERRED_SALES_AREA),
						"psa",
						JoinType.LEFT_OUTER_JOIN);
				dealerCriteria.createAlias(
						resolvePropertyName("psa", BCcgEntityMetadata.SALES_AREA_EO.REGION),
						"pr",
						JoinType.LEFT_OUTER_JOIN);

				dealerCriteria.add(Restrictions.or(
						Restrictions.and(
								Restrictions.eq(resolvePropertyName("r", BCcgEntityMetadata.REGION_EO.REGION_ID), aRegionId),
								Restrictions.isNull(resolvePropertyName("psa", BCcgEntityMetadata.SALES_AREA_EO.SALES_AREA_ID))),
						Restrictions.and(
								Restrictions.eq(resolvePropertyName("pr", BCcgEntityMetadata.REGION_EO.REGION_ID), aRegionId),
								Restrictions.isNotNull(resolvePropertyName("psa", BCcgEntityMetadata.SALES_AREA_EO.SALES_AREA_ID))
						)));

			}
			if (aDealerId != null) {
				dealerCriteria.add(Restrictions.eq(resolvePropertyName("d", BCcgEntityMetadata.DEALER_EO.DEALER_ID), aDealerId));
			}

		}
		criteria.add(Subqueries.exists(dealerCriteria));

		if (aStartSalesContractDate != null) {
			criteria.add(Restrictions.ge(
					resolvePropertyName("ec", BCcgEntityMetadata.EXTERNAL_CAR_EO.SALES_CONTRACT_DATE),
					aStartSalesContractDate));
		}

		if (aEndSalesContractDate != null) {
			criteria.add(Restrictions.le(
					resolvePropertyName("ec", BCcgEntityMetadata.EXTERNAL_CAR_EO.SALES_CONTRACT_DATE),
					aEndSalesContractDate));
		}

		if ((aCustomerContractUsageTypes != null) && (aCustomerContractUsageTypes.length > 0)) {
			criteria.add(BCsRestrictions.createInCriterion(
					resolvePropertyName("ec", BCcgEntityMetadata.EXTERNAL_CAR_EO.CUSTOMER_CONTRACT_USAGE_TYPE),
					aCustomerContractUsageTypes));
		}

		Long count = getCount(criteria);
		return count == null ? 0 : count.intValue();
	}

}
