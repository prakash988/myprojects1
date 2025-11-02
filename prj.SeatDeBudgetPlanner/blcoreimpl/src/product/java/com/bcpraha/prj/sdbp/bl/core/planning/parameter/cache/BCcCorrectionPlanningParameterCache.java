package com.bcpraha.prj.sdbp.bl.core.planning.parameter.cache;

import java.util.Comparator;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;

import com.bcpraha.common.common.BCcHashCodeBuilder;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.common.util.datatype.BCcDateRange;
import com.bcpraha.prj.sdbp.bl.common.planning.BCnDataSourceType;
import com.bcpraha.prj.sdbp.bl.common.planning.parameter.BCnPlanningParameterDiscriminator;
import com.bcpraha.prj.sdbp.bl.common.planning.parameter.BCnPlanningParameterType;
import com.bcpraha.prj.sdbp.bl.core.common.BCcDatedCache;
import com.bcpraha.prj.sdbp.bl.core.common.BCcDatedCache.BCcCacheValue;
import com.bcpraha.prj.sdbp.bl.core.common.BCiMultilevelCache;

/**
 * <p>
 * Title: {@link BCcCorrectionPlanningParameterCache}
 * </p>
 * <p>
 * Description: Correction Planning Parameter Cache
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 15.09.2021 16:12
 */
public class BCcCorrectionPlanningParameterCache {

	private final BCcDatedCache<BCcCustomerCategoryCacheKey, BCcCorrectionPlanningParameterCacheValue> customerCategoryDependantCache;
	private final BCcDatedCache<BCcNadinActionCacheKey, BCcCorrectionPlanningParameterCacheValue> nadinActionDependantCache;
	private final BCcDatedCache<BCcPrCodeCacheKey, BCcCorrectionPlanningParameterCacheValue> prCodeDependantCache;
	private final BCcDatedCache<BCcCarModelCacheKey, BCcCorrectionPlanningParameterCacheValue> carModelDependantCache;

	/**
	 * Instantiates a new correction planning parameter cache.
	 *
	 * @param aCustomerCategoryDateRangeList date range list
	 * @param aNadinActionDateRangeList date range list
	 * @param aPrCodeDateRangeList date range list
	 * @param aCarModelDateRangeList date range list
	 * @param aCustomerCategoryCommand the customer category command
	 * @param aNadinActionCommands the nadin action commands
	 * @param aPrCodeCommands the  pr code commands
	 * @param aCarModelCommands the car model commands
	 */
	public BCcCorrectionPlanningParameterCache(
			List<BCcDateRange> aCustomerCategoryDateRangeList,
			List<BCcDateRange> aNadinActionDateRangeList,
			List<BCcDateRange> aPrCodeDateRangeList,
			List<BCcDateRange> aCarModelDateRangeList,
			BCiMultilevelCache.BCiDataFetchCommand<BCcCustomerCategoryCacheKey, BCcCorrectionPlanningParameterCacheValue> aCustomerCategoryCommand,
			BCiMultilevelCache.BCiDataFetchCommand<BCcNadinActionCacheKey, BCcCorrectionPlanningParameterCacheValue> aNadinActionCommands,
			BCiMultilevelCache.BCiDataFetchCommand<BCcPrCodeCacheKey, BCcCorrectionPlanningParameterCacheValue> aPrCodeCommands,
			BCiMultilevelCache.BCiDataFetchCommand<BCcCarModelCacheKey, BCcCorrectionPlanningParameterCacheValue> aCarModelCommands) {

		Function<BCcCorrectionPlanningParameterCacheValue, BCcCacheValue<BCcCorrectionPlanningParameterCacheValue>> cacheValueResolver
				= value -> new BCcCacheValue<>(value.getValidSince(), value.getValidUntil(), value);

		customerCategoryDependantCache = new BCcDatedCache<>(aCustomerCategoryDateRangeList, cacheValueResolver, aCustomerCategoryCommand);
		nadinActionDependantCache = new BCcDatedCache<>(aNadinActionDateRangeList, cacheValueResolver, aNadinActionCommands);
		prCodeDependantCache = new BCcDatedCache<>(aPrCodeDateRangeList, cacheValueResolver, aPrCodeCommands);
		carModelDependantCache = new BCcDatedCache<>(aCarModelDateRangeList, cacheValueResolver, aCarModelCommands);
	}

	/**
	 * Gets correction planning parameter list.
	 *
	 * @param aCustomerCategoryId the customer category id
	 * @param aNadinActionList the nadin action list
	 * @param aPrCodeList the pr code list
	 * @param aCarModelCode the car model code
	 * @param aCarModelExtensionCode the car mmodel extension code
	 * @param aRelevantDate the relevant date
	 * @return the correction planning parameter list
	 */
	public List<BCcCorrectionPlanningParameterCacheValue> getCorrectionPlanningParameterList(
			BCcDataId aCustomerCategoryId,
			List<String> aPrCodeList,
			List<String> aNadinActionList,
			String aCarModelCode,
			String aCarModelExtensionCode,
			Date aRelevantDate) {

		if (aRelevantDate == null) {
			throw new IllegalArgumentException("The relevant date cannot be null!");
		}

		Set<BCcCorrectionPlanningParameterCacheValue> planningParameterSet = new HashSet<>();
		for (BCnPlanningParameterType planningParameterType : BCnPlanningParameterType.values()) {

			BCcCacheValue<BCcCorrectionPlanningParameterCacheValue> customerCategoryPlanningParameterCacheValue = customerCategoryDependantCache.get(
					new BCcCustomerCategoryCacheKey(
							aCustomerCategoryId,
							planningParameterType,
							aRelevantDate));

			if (customerCategoryPlanningParameterCacheValue != null && customerCategoryPlanningParameterCacheValue.getValue() != null) {
				planningParameterSet.add(customerCategoryPlanningParameterCacheValue.getValue());
			}

			for (String nadinAction : aNadinActionList) {

				BCcCacheValue<BCcCorrectionPlanningParameterCacheValue> planningParameterCacheValue = nadinActionDependantCache.get(new BCcNadinActionCacheKey(
						nadinAction,
						planningParameterType,
						aRelevantDate));

				if (planningParameterCacheValue != null && planningParameterCacheValue.getValue() != null) {
					planningParameterSet.add(planningParameterCacheValue.getValue());
				}
			}

			for (String prCode : aPrCodeList) {

				BCcCacheValue<BCcCorrectionPlanningParameterCacheValue> planningParameterCacheValue = prCodeDependantCache.get(new BCcPrCodeCacheKey(
						prCode,
						planningParameterType,
						aRelevantDate));

				if (planningParameterCacheValue != null && planningParameterCacheValue.getValue() != null) {
					planningParameterSet.add(planningParameterCacheValue.getValue());
				}
			}

			BCcCacheValue<BCcCorrectionPlanningParameterCacheValue> carModelPlanningParameterCacheValue = carModelDependantCache.get(
					new BCcCarModelCacheKey(
							aCarModelCode,
							aCarModelExtensionCode,
							planningParameterType,
							aRelevantDate));

			if (carModelPlanningParameterCacheValue != null && carModelPlanningParameterCacheValue.getValue() != null) {
				planningParameterSet.add(carModelPlanningParameterCacheValue.getValue());
			}
		}

		List<BCcCorrectionPlanningParameterCacheValue> planningParameterList = planningParameterSet.stream()
				.sorted(Comparator.comparing(BCcCorrectionPlanningParameterCacheValue::getCorrectionPlanningParameterId).reversed())
				.collect(Collectors.toList());

		return planningParameterList;
	}

	public static class BCcCustomerCategoryCacheKey extends BCcCorrectionCacheKey {

		private final BCcDataId customerCategoryId;

		/**
		 * Instantiates a new customer category cache key.
		 *
		 * @param aCustomerCategoryId customer category id
		 * @param aType type
		 * @param aRelevantDate relevant date
		 */
		public BCcCustomerCategoryCacheKey(BCcDataId aCustomerCategoryId, BCnPlanningParameterType aType, Date aRelevantDate) {
			super(aType, aRelevantDate);
			customerCategoryId = aCustomerCategoryId;
		}

		/**
		 * Gets customer category id.
		 *
		 * @return customer category id
		 */
		public BCcDataId getCustomerCategoryId() {
			return customerCategoryId;
		}

		@Override
		public boolean equals(Object aObject) {

			if (this == aObject) {
				return true;
			}
			if (aObject == null) {
				return false;
			}
			if (!this.getClass().equals(aObject.getClass())) {
				return false;
			}

			BCcCustomerCategoryCacheKey obj = (BCcCustomerCategoryCacheKey) aObject;
			return BCsObjectUtils.objectsEqual(getType(), obj.getType())
					&& BCsObjectUtils.objectsEqual(customerCategoryId, obj.getCustomerCategoryId());
		}

		@Override
		public int hashCode() {
			BCcHashCodeBuilder builder = new BCcHashCodeBuilder();
			builder.append(getType());
			builder.append(customerCategoryId);

			return builder.toHashCode();
		}

	}

	public static class BCcNadinActionCacheKey extends BCcCorrectionCacheKey {

		private final String nadinAction;

		/**
		 * Instantiates a new nadin action cache key.
		 *
		 * @param aNadinAction nadin action
		 * @param aType type
		 * @param aRelevantDate relevant date
		 */
		public BCcNadinActionCacheKey(String aNadinAction, BCnPlanningParameterType aType, Date aRelevantDate) {
			super(aType, aRelevantDate);
			nadinAction = aNadinAction;
		}

		/**
		 * Gets nadin action.
		 *
		 * @return nadin action
		 */
		public String getNadinAction() {
			return nadinAction;
		}

		@Override
		public boolean equals(Object aObject) {

			if (this == aObject) {
				return true;
			}
			if (aObject == null) {
				return false;
			}
			if (!this.getClass().equals(aObject.getClass())) {
				return false;
			}

			BCcNadinActionCacheKey obj = (BCcNadinActionCacheKey) aObject;
			return BCsObjectUtils.objectsEqual(getType(), obj.getType())
					&& BCsObjectUtils.objectsEqual(nadinAction, obj.getNadinAction());
		}

		@Override
		public int hashCode() {
			BCcHashCodeBuilder builder = new BCcHashCodeBuilder();
			builder.append(getType());
			builder.append(nadinAction);

			return builder.toHashCode();
		}

	}

	public static class BCcPrCodeCacheKey extends BCcCorrectionCacheKey {

		private final String prCode;

		/**
		 * Instantiates a new pr code cache key.
		 *
		 * @param aPrCode pr code
		 * @param aType type
		 * @param aRelevantDate relevant date
		 */
		public BCcPrCodeCacheKey(String aPrCode, BCnPlanningParameterType aType, Date aRelevantDate) {
			super(aType, aRelevantDate);
			prCode = aPrCode;
		}

		/**
		 * Gets pr code.
		 *
		 * @return pr code
		 */
		public String getPrCode() {
			return prCode;
		}

		@Override
		public boolean equals(Object aObject) {

			if (this == aObject) {
				return true;
			}
			if (aObject == null) {
				return false;
			}
			if (!this.getClass().equals(aObject.getClass())) {
				return false;
			}

			BCcPrCodeCacheKey obj = (BCcPrCodeCacheKey) aObject;
			return BCsObjectUtils.objectsEqual(getType(), obj.getType())
					&& BCsObjectUtils.objectsEqual(prCode, obj.getPrCode());
		}

		@Override
		public int hashCode() {
			BCcHashCodeBuilder builder = new BCcHashCodeBuilder();
			builder.append(getType());
			builder.append(prCode);

			return builder.toHashCode();
		}

	}

	public static class BCcCarModelCacheKey extends BCcCorrectionCacheKey {

		private final String carModelCode;
		private final String carModelExtensionCode;

		/**
		 * Instantiates a new car model cache key.
		 *
		 * @param aCarModelCode the car model code
		 * @param aCarModelExtensionCode the car model extension code
		 * @param aType type
		 * @param aRelevantDate relevant date
		 */
		public BCcCarModelCacheKey(String aCarModelCode, String aCarModelExtensionCode, BCnPlanningParameterType aType, Date aRelevantDate) {
			super(aType, aRelevantDate);
			carModelCode = aCarModelCode;
			carModelExtensionCode = aCarModelExtensionCode;
		}

		/**
		 * @return the carModelCode
		 */
		public String getCarModelCode() {
			return carModelCode;
		}

		/**
		 * @return the carModelExtensionCode
		 */
		public String getCarModelExtensionCode() {
			return carModelExtensionCode;
		}

		@Override
		public boolean equals(Object aObject) {

			if (this == aObject) {
				return true;
			}
			if (aObject == null) {
				return false;
			}
			if (!this.getClass().equals(aObject.getClass())) {
				return false;
			}

			BCcCarModelCacheKey obj = (BCcCarModelCacheKey) aObject;
			return BCsObjectUtils.objectsEqual(getType(), obj.getType())
					&& BCsObjectUtils.objectsEqual(carModelCode, obj.getCarModelCode())
					&& BCsObjectUtils.objectsEqual(carModelExtensionCode, obj.getCarModelExtensionCode());
		}

		@Override
		public int hashCode() {
			BCcHashCodeBuilder builder = new BCcHashCodeBuilder();
			builder.append(getType());
			builder.append(carModelCode);
			builder.append(carModelExtensionCode);

			return builder.toHashCode();
		}

	}

	public abstract static class BCcCorrectionCacheKey implements BCcDatedCache.BCiCacheKey {

		private final BCnPlanningParameterType type;
		private final Date relevantDate;

		/**
		 * Instantiates a new correction cache key.
		 *
		 * @param aType the type
		 * @param aRelevantDate the relevant date
		 */
		protected BCcCorrectionCacheKey(BCnPlanningParameterType aType, Date aRelevantDate) {
			type = aType;
			relevantDate = aRelevantDate;
		}

		@Override
		public Date getRelevantDate() {
			return relevantDate;
		}

		/**
		 * Gets type.
		 *
		 * @return the type
		 */
		public BCnPlanningParameterType getType() {
			return type;
		}
	}

}
