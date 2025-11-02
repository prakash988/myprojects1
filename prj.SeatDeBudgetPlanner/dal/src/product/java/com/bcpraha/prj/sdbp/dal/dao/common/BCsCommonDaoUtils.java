package com.bcpraha.prj.sdbp.dal.dao.common;

import ext.java.util.DateMetadata;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.Collection;
import java.util.Comparator;
import java.util.Date;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

import org.apache.commons.collections4.CollectionUtils;
import org.apache.commons.lang3.tuple.Pair;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCcgDataIdMetadata;
import com.bcpraha.common.hibernate.querydsl.query.BCsQueryDslFactory;
import com.bcpraha.common.hibernate.querydsl.query.BCsQueryPredicateUtils;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.common.util.BCsPackUtils;
import com.bcpraha.common.util.datatype.BCcDateRange;
import com.bcpraha.prj.sdbp.bl.common.car.BCiCarBrandCondition;
import com.bcpraha.prj.sdbp.bl.common.car.BCnCarBrand;
import com.bcpraha.prj.sdbp.bl.common.planning.parameter.BCnPlanningParameterDefinitionType;
import com.bcpraha.prj.sdbp.bl.common.planning.volume.BCiPotentialVolumePlanCarCondition;
import com.bcpraha.prj.sdbp.bl.common.planning.volume.BCiPotentialVolumePlanCondition;
import com.bcpraha.prj.sdbp.bl.common.resource.BCnResourceDataFormatType;
import com.bcpraha.prj.sdbp.dal.eo.car.BCcCarModelContextEO;
import com.bcpraha.prj.sdbp.dal.eo.car.BCcCarModelEO;
import com.bcpraha.prj.sdbp.dal.eo.car.BCcgCarEOMetadata;
import com.bcpraha.prj.sdbp.dal.eo.car.BCcgCarEquipmentEOMetadata;
import com.bcpraha.prj.sdbp.dal.eo.car.BCcgCarNadinActionEOMetadata;
import com.bcpraha.prj.sdbp.dal.eo.car.BCcgCarPlanningParameterEOMetadata;
import com.bcpraha.prj.sdbp.dal.eo.common.BCiSortableEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.volume.potential.BCcgPotentialVolumePlanningSectionCarEOMetadata;
import com.bcpraha.prj.sdbp.dal.eo.resource.BCcResourceDataEO;
import com.bcpraha.prj.sdbp.dal.eo.system.BCcgDealerEOMetadata;
import com.bcpraha.prj.sdbp.dal.eo.system.BCcgTransshipPointEOMetadata;
import com.bcpraha.prj.sdbp.dal.eo.system.BCcgUserEOMetadata;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.Expression;
import com.querydsl.core.types.Predicate;
import com.querydsl.core.types.dsl.EnumPath;
import com.querydsl.core.types.dsl.Expressions;
import com.querydsl.core.types.dsl.SimpleTemplate;
import com.querydsl.core.types.dsl.StringExpression;
import com.querydsl.jpa.hibernate.HibernateQuery;

/**
 * <p>
 * Title: {@link BCsCommonDaoUtils}
 * </p>
 * <p>
 * Description: Common DAO Utils
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 04.05.2020 12:00
 */
public final class BCsCommonDaoUtils {

	/**
	 * Constructs {@link BCsCommonDaoUtils}
	 */
	private BCsCommonDaoUtils() {
	}

	/**
	 * Decodes resource binary data
	 *
	 * @param aResourceDataEO Resource data EO
	 * @return Resource binary data
	 */
	public static byte[] decodeResourceBinaryData(BCcResourceDataEO aResourceDataEO) {

		BCnResourceDataFormatType resourceDataFormatType = aResourceDataEO.getResourceDataFormatType();
		if (BCnResourceDataFormatType.BINARY.equals(resourceDataFormatType)) {
			return aResourceDataEO.getBinaryData();
		}
		else if (BCnResourceDataFormatType.ZIP.equals(resourceDataFormatType)) {
			/* data are compressed, so decompress it */

			byte[] compressedResourceBytes = aResourceDataEO.getBinaryData();
			ByteArrayOutputStream decompressedResourceByteArrayOutputStream = new ByteArrayOutputStream(compressedResourceBytes.length);

			try {
				BCsPackUtils.unzipStream(new ByteArrayInputStream(compressedResourceBytes), decompressedResourceByteArrayOutputStream);
			}
			catch (IOException ex) {
				throw new IllegalStateException("Error in unzipping the resource data!", ex);
			}

			byte[] resourceBytes = decompressedResourceByteArrayOutputStream.toByteArray();
			return resourceBytes;
		}
		else {
			throw new IllegalStateException("Unknown resource data com.bcpraha.prj.sdbp.pl.format [" + resourceDataFormatType + "]!");
		}
	}

	/**
	 * Encodes resource binary data
	 *
	 * @param aResourceDataEO Resource data EO to fill
	 * @param aResourceBytes Array of bytes to store
	 */
	public static void encodeBinaryData(BCcResourceDataEO aResourceDataEO, byte[] aResourceBytes) {

		if (aResourceBytes == null) {
			throw new IllegalStateException("No resource data to store!");
		}

		ByteArrayOutputStream compressedResourceByteArrayOutputStream = new ByteArrayOutputStream(aResourceBytes.length);

		try {
			BCsPackUtils.zipStream(new ByteArrayInputStream(aResourceBytes), compressedResourceByteArrayOutputStream);
		}
		catch (IOException ex) {
			throw new IllegalStateException("Error in zipping of the data!", ex);
		}

		byte[] compressedAttachmentBytes = compressedResourceByteArrayOutputStream.toByteArray();

		byte[] resourceBytesToStore;
		BCnResourceDataFormatType locResourceDataFormatType;
		if (aResourceBytes.length <= compressedAttachmentBytes.length) {
			resourceBytesToStore = aResourceBytes;
			locResourceDataFormatType = BCnResourceDataFormatType.BINARY;
		}
		else {
			resourceBytesToStore = compressedAttachmentBytes;
			locResourceDataFormatType = BCnResourceDataFormatType.ZIP;
		}

		aResourceDataEO.setBinaryData(resourceBytesToStore);
		aResourceDataEO.setDataSize(aResourceBytes.length);
		aResourceDataEO.setResourceDataFormatType(locResourceDataFormatType);
		aResourceDataEO.setStoredDataSize(resourceBytesToStore.length);
		aResourceDataEO.setTextData(null);
	}

	/**
	 * Appends car brand condition
	 *
	 * @param aQuery the query
	 * @param aCarBrandCondition car brand condition
	 * @param aCarBrandMetadata car brand metadata
	 */
	public static void appendCarBrandCondition(
			HibernateQuery<?> aQuery,
			BCiCarBrandCondition aCarBrandCondition,
			EnumPath<BCnCarBrand> aCarBrandMetadata) {

		if (aCarBrandCondition == null) {
			return;
		}
		aQuery.where(createCarBrandConditionPredicate(aCarBrandCondition, aCarBrandMetadata));
	}

	/**
	 * Creates car brand predicate
	 *
	 * @param aCarBrandCondition car brand condition
	 * @param aCarBrandMetadata car brand metadata
	 * @return car brand condition predicate
	 */
	public static Predicate createCarBrandConditionPredicate(
			BCiCarBrandCondition aCarBrandCondition,
			EnumPath<BCnCarBrand> aCarBrandMetadata) {
		return BCsQueryPredicateUtils.createInPredicate(aCarBrandMetadata, aCarBrandCondition.getCarBrandSet(), false);
	}

	/**
	 * @param aQuery query
	 * @param aMetadata car metadata
	 * @param aTransshipPointIdCollection transship point id set
	 * @param aCarIdCollection id list of the cars
	 * @param aVinCollection vin collection
	 * @param aExcludedCarStatusCodeCollection excluded car status code collection
	 * @param aOrderDate order date
	 * @param aProductionDate production date
	 * @param aSellingDealerNumber selling dealer number
	 * @param aExcludedSellingDealerNumber excluded selling dealer number
	 * @param aCarLineCodeCollection car model codes
	 * @param aCustomerCategoryCodeCollection customer category codes
	 * @param aExcludedCustomerCategoryCodeCollection excluded customer category code collection
	 * @param aPrCodeCollection pr code collection
	 * @param aNadinActionCodeCollection nadin action codes
	 * @param aExcludedNadinActionCodeCollection excluded nadin action code collection
	 * @param aSellingDealerIdCollection selling dealer id collection
	 * @param aExcludedSellingDealerIdCollection excluded selling dealer id collection
	 * @param aSupplierDealerIdCollection supplier dealer id collection
	 * @param aExcludedSupplierDealerIdCollection excluded supplier dealer id collection
	 * @param aIsReservedBySeat is reserved by seat
	 * @param aIsCustomerAssignmentDateNull is customer assignment date null
	 * @param aArrivedToImporterDate arrived to importer date
	 * @param aCurrentTransshipPointDepartureDate current transship point arrival date
	 * @param aCurrentStockArrivalDate current stock arrival date
	 * @param aCurrentCustomerDeliveryDate current customer delivery date
	 * @param aTransportPlanningParameterId transport planning parameter id
	 * @param aStockPlanningParameterId stock planning parameter id
	 * @param aCorrectionPlanningParameterId correction planning parameter id
	 */
	public static void appendCarConditions(
			HibernateQuery<?> aQuery,
			BCcgCarEOMetadata aMetadata,
			Collection<BCcDataId> aTransshipPointIdCollection,
			Collection<BCcDataId> aCarIdCollection,
			Collection<String> aVinCollection,
			Collection<String> aExcludedCarStatusCodeCollection,
			BCcDateRange aOrderDate,
			BCcDateRange aProductionDate,
			String aSellingDealerNumber,
			String aExcludedSellingDealerNumber,
			Collection<Pair<BCnCarBrand, String>> aCarLineCodeCollection,
			Collection<String> aCustomerCategoryCodeCollection,
			Collection<String> aExcludedCustomerCategoryCodeCollection,
			Collection<String> aPrCodeCollection,
			Collection<String> aNadinActionCodeCollection,
			Collection<String> aExcludedNadinActionCodeCollection,
			Collection<BCcDataId> aSellingDealerIdCollection,
			Collection<BCcDataId> aExcludedSellingDealerIdCollection,
			Collection<BCcDataId> aSupplierDealerIdCollection,
			Collection<BCcDataId> aExcludedSupplierDealerIdCollection,
			Boolean aIsReservedBySeat,
			Boolean aIsCustomerAssignmentDateNull,
			BCcDateRange aArrivedToImporterDate,
			BCcDateRange aCurrentTransshipPointDepartureDate,
			BCcDateRange aCurrentStockArrivalDate,
			BCcDateRange aCurrentCustomerDeliveryDate,
			BCcDataId aTransportPlanningParameterId,
			BCcDataId aStockPlanningParameterId,
			BCcDataId aCorrectionPlanningParameterId) {

		if (aTransshipPointIdCollection != null) {
			BCcgTransshipPointEOMetadata transshipPointMetadata = BCcgTransshipPointEOMetadata.transshipPoint;
			aQuery.innerJoin(aMetadata.transshipPoint, transshipPointMetadata);
			aQuery.where(transshipPointMetadata.transshipPointId.in(aTransshipPointIdCollection, false));
		}
		if (aCarIdCollection != null) {
			aQuery.where(aMetadata.carId.in(aCarIdCollection, false));
		}
		if (aVinCollection != null) {
			aQuery.where(aMetadata.vin.in(aVinCollection, false));
		}
		if (CollectionUtils.isNotEmpty(aExcludedCarStatusCodeCollection)) {
			aQuery.where(aMetadata.carStatusCode.notIn(aExcludedCarStatusCodeCollection));
		}
		if (aOrderDate != null) {
			aQuery.where(aMetadata.orderDate.between(aOrderDate));
		}
		if (aProductionDate != null) {
			aQuery.where(aMetadata.productionDate.between(aProductionDate));
		}
		if (aSellingDealerNumber != null || aExcludedSellingDealerNumber != null) {
			BCcgDealerEOMetadata dealerMetadata = new BCcgDealerEOMetadata("sd");
			aQuery.innerJoin(aMetadata.sellingDealer, dealerMetadata);
			if (aSellingDealerNumber != null) {
				aQuery.where(dealerMetadata.dealerNumber.equalsIgnoreCase(aSellingDealerNumber));
			}
			if (aExcludedSellingDealerNumber != null) {
				aQuery.where(dealerMetadata.dealerNumber.notEqualsIgnoreCase(aExcludedSellingDealerNumber));
			}
		}

		if (aCarLineCodeCollection != null) {
			BooleanBuilder booleanBuilder = new BooleanBuilder();

			for (Pair<BCnCarBrand, String> pair : aCarLineCodeCollection) {
				if (pair.getLeft() == null || pair.getRight() == null) {
					throw new IllegalArgumentException("Invalid car model code/brand combination!");
				}
				booleanBuilder.or(aMetadata.carBrand.eq(pair.getLeft()).and(aMetadata.carLineCode.equalsIgnoreCase(pair.getRight())));
			}
			aQuery.where(booleanBuilder);
		}
		if (aCustomerCategoryCodeCollection != null) {
			aQuery.where(aMetadata.customerCategoryCode.in(aCustomerCategoryCodeCollection, false));
		}
		if (CollectionUtils.isNotEmpty(aExcludedCustomerCategoryCodeCollection)) {
			aQuery.where(aMetadata.customerCategoryCode.notIn(aExcludedCustomerCategoryCodeCollection));
		}
		if (aPrCodeCollection != null) {
			BCcgCarEquipmentEOMetadata carEquipmentMetadata = BCcgCarEquipmentEOMetadata.carEquipment;
			HibernateQuery<BCcDataId> prCodeSubQuery = BCsQueryDslFactory.createDetachedQueryFrom(carEquipmentMetadata);

			prCodeSubQuery.where(carEquipmentMetadata.car.eq(aMetadata));
			prCodeSubQuery.where(carEquipmentMetadata.carPrCode.in(aPrCodeCollection));

			aQuery.where(prCodeSubQuery.select(carEquipmentMetadata.carEquipmentId).exists());
		}
		if (aNadinActionCodeCollection != null) {
			BCcgCarNadinActionEOMetadata carNadinActionMetadata = new BCcgCarNadinActionEOMetadata("na");
			HibernateQuery<BCcDataId> carNadinActionSubQuery = BCsQueryDslFactory.createDetachedQueryFrom(carNadinActionMetadata);

			carNadinActionSubQuery.where(carNadinActionMetadata.car.eq(aMetadata));
			carNadinActionSubQuery.where(carNadinActionMetadata.nadinActionCode.in(aNadinActionCodeCollection));

			aQuery.where(carNadinActionSubQuery.select(carNadinActionMetadata.carNadinActionId).exists());
		}
		if (aExcludedNadinActionCodeCollection != null) {
			BCcgCarNadinActionEOMetadata carNadinActionMetadata = new BCcgCarNadinActionEOMetadata("ena");
			HibernateQuery<BCcDataId> carNadinActionSubQuery = BCsQueryDslFactory.createDetachedQueryFrom(carNadinActionMetadata);

			carNadinActionSubQuery.where(carNadinActionMetadata.car.eq(aMetadata));
			carNadinActionSubQuery.where(carNadinActionMetadata.nadinActionCode.in(aExcludedNadinActionCodeCollection));

			aQuery.where(carNadinActionSubQuery.select(carNadinActionMetadata.carNadinActionId).notExists());
		}
		if (aSellingDealerIdCollection != null) {
			BCcgDealerEOMetadata dealerMetadata = new BCcgDealerEOMetadata("sellingdealer");

			aQuery.innerJoin(aMetadata.sellingDealer, dealerMetadata);
			aQuery.where(dealerMetadata.dealerId.in(aSellingDealerIdCollection));
		}
		if (CollectionUtils.isNotEmpty(aExcludedSellingDealerIdCollection)) {
			BCcgDealerEOMetadata dealerMetadata = new BCcgDealerEOMetadata("esellingdealer");

			aQuery.innerJoin(aMetadata.sellingDealer, dealerMetadata);
			aQuery.where(dealerMetadata.dealerId.notIn(aExcludedSellingDealerIdCollection));
		}
		if (aSupplierDealerIdCollection != null) {
			BCcgDealerEOMetadata dealerMetadata = new BCcgDealerEOMetadata("supplierdealer");

			aQuery.innerJoin(aMetadata.supplierDealer, dealerMetadata);
			aQuery.where(dealerMetadata.dealerId.in(aSupplierDealerIdCollection));
		}
		if (CollectionUtils.isNotEmpty(aExcludedSupplierDealerIdCollection)) {
			BCcgDealerEOMetadata dealerMetadata = new BCcgDealerEOMetadata("esupplierdealer");

			aQuery.innerJoin(aMetadata.supplierDealer, dealerMetadata);
			aQuery.where(dealerMetadata.dealerId.notIn(aExcludedSupplierDealerIdCollection));
		}
		if (aIsReservedBySeat != null) {
			aQuery.where(aMetadata.isReservedBySeat.eq(aIsReservedBySeat));
		}
		if (aIsCustomerAssignmentDateNull != null) {
			aQuery.where(aMetadata.customerAssignmentDate.isNullOrNot(aIsCustomerAssignmentDateNull));
		}
		if (aArrivedToImporterDate != null) {
			aQuery.where(aMetadata.arrivedToImporterDate.between(aArrivedToImporterDate));
		}
		if (aCurrentTransshipPointDepartureDate != null) {
			aQuery.where(aMetadata.currentTransshipPointDepartureDate.between(aCurrentTransshipPointDepartureDate));
		}
		if (aCurrentStockArrivalDate != null) {
			aQuery.where(aMetadata.currentStockArrivalDate.between(aCurrentStockArrivalDate));
		}
		if (aCurrentCustomerDeliveryDate != null) {
			aQuery.where(aMetadata.currentCustomerDeliveryDate.between(aCurrentCustomerDeliveryDate));
		}
		if (aTransportPlanningParameterId != null) {
			BCsCommonDaoUtils.appendCarPlanningParameterCondition(
					aQuery,
					aMetadata.carId,
					BCnPlanningParameterDefinitionType.TRANSPORT,
					aTransportPlanningParameterId);
		}
		if (aStockPlanningParameterId != null) {
			BCsCommonDaoUtils.appendCarPlanningParameterCondition(
					aQuery,
					aMetadata.carId,
					BCnPlanningParameterDefinitionType.STOCK,
					aStockPlanningParameterId);
		}
		if (aCorrectionPlanningParameterId != null) {
			BCsCommonDaoUtils.appendCarPlanningParameterCondition(
					aQuery,
					aMetadata.carId,
					BCnPlanningParameterDefinitionType.CORRECTION,
					aCorrectionPlanningParameterId);
		}

	}

	/**
	 * Appends car planning parameter condition
	 *
	 * @param aQuery query
	 * @param aCarIdMetadata car id metadata
	 * @param aPlanningParameterDefinitionType planning parameter definition type
	 * @param aPlanningParameterId planning parameter id
	 */
	public static void appendCarPlanningParameterCondition(
			HibernateQuery<?> aQuery,
			BCcgDataIdMetadata aCarIdMetadata,
			BCnPlanningParameterDefinitionType aPlanningParameterDefinitionType,
			BCcDataId aPlanningParameterId) {

		if (aPlanningParameterId == null) {
			return;
		}

		BCcgCarPlanningParameterEOMetadata carPlanningParameterMetadata = BCcgCarPlanningParameterEOMetadata.carPlanningParameter;
		HibernateQuery<Object> subQuery = BCsQueryDslFactory.createDetachedQueryFrom(carPlanningParameterMetadata);
		subQuery.where(carPlanningParameterMetadata.car.carId.eq(aCarIdMetadata));

		if (BCnPlanningParameterDefinitionType.TRANSPORT.equals(aPlanningParameterDefinitionType)) {
			subQuery.where(carPlanningParameterMetadata.transportPlanningParameter.transportPlanningParameterId.eq(aPlanningParameterId));
		}
		else if (BCnPlanningParameterDefinitionType.STOCK.equals(aPlanningParameterDefinitionType)) {
			subQuery.where(carPlanningParameterMetadata.stockPlanningParameter.stockPlanningParameterId.eq(aPlanningParameterId));
		}
		else if (BCnPlanningParameterDefinitionType.CORRECTION.equals(aPlanningParameterDefinitionType)) {
			subQuery.where(carPlanningParameterMetadata.correctionPlanningParameter.correctionPlanningParameterId.eq(aPlanningParameterId));
		}
		else {
			throw new IllegalArgumentException("Unsupported planning parametr type [" + aPlanningParameterDefinitionType + "]");
		}

		aQuery.where(subQuery.select(carPlanningParameterMetadata.carPlanningParameterId).exists());
	}

	/**
	 * Appends potential volume plan condition
	 *
	 * @param aQuery query
	 * @param aCarIdMetadata car id metadata
	 * @param aCarEOMetadata carEO metadata
	 * @param aPotentialVolumePlanCondition potential volume plan condition
	 */
	public static void appendPotentialVolumePlanCondition(
			HibernateQuery<?> aQuery,
			BCcgDataIdMetadata aCarIdMetadata,
			BCcgCarEOMetadata aCarEOMetadata,
			BCiPotentialVolumePlanCondition aPotentialVolumePlanCondition) {

		if (aPotentialVolumePlanCondition == null) {
			return;
		}

		if ((aCarIdMetadata == null) == (aCarEOMetadata == null)) {
			throw new IllegalArgumentException("Car id or car metadata must be defined!");
		}

		BCcgCarEOMetadata carMetadata;
		if (aCarEOMetadata == null) {
			carMetadata = BCcgCarEOMetadata.car;
			aQuery.join(carMetadata).on(aCarIdMetadata.eq(carMetadata.carId));
		}
		else {
			carMetadata = aCarEOMetadata;
		}

		BCiPotentialVolumePlanCarCondition carCondition = aPotentialVolumePlanCondition.getCarCondition();
		if (BCiPotentialVolumePlanCondition.BCnPotentialVolumePlanConditionType.SIMPLE.equals(aPotentialVolumePlanCondition.getConditionType())) {
			BCcgPotentialVolumePlanningSectionCarEOMetadata sectionCarMetadata = BCcgPotentialVolumePlanningSectionCarEOMetadata.potentialVolumePlanningSectionCar;

			HibernateQuery<?> subQuery = createPotentialVolumePlanningSectionCarQuery(
					sectionCarMetadata,
					aPotentialVolumePlanCondition);

			subQuery.where(sectionCarMetadata.car.eq(carMetadata));
			aQuery.where(subQuery.select(sectionCarMetadata.potentialVolumePlanningSectionCarId).exists());
		}
		else if (BCiPotentialVolumePlanCondition.BCnPotentialVolumePlanConditionType.NEW_OR_UPDATE_CAR_EXIST.equals(
				aPotentialVolumePlanCondition.getConditionType())) {

			BCcgPotentialVolumePlanningSectionCarEOMetadata sectionCarMetadata = BCcgPotentialVolumePlanningSectionCarEOMetadata.potentialVolumePlanningSectionCar;
			HibernateQuery<?> subQuery = createPotentialVolumePlanningSectionCarQuery(
					sectionCarMetadata,
					aPotentialVolumePlanCondition);

			subQuery.where(sectionCarMetadata.car.eq(carMetadata));

			subQuery.where(sectionCarMetadata.effectiveActualCustomerDeliveryDate.eq(carMetadata.effectiveActualCustomerDeliveryDate).or(
					sectionCarMetadata.effectiveActualCustomerDeliveryDate.isNull()
							.and(carMetadata.effectiveActualCustomerDeliveryDate.isNull())));
			subQuery.where(sectionCarMetadata.effectiveActualTransshipPointArrivalDate.eq(carMetadata.effectiveActualTransshipPointArrivalDate).or(
					sectionCarMetadata.effectiveActualTransshipPointArrivalDate.isNull()
							.and(carMetadata.effectiveActualTransshipPointArrivalDate.isNull())));

			aQuery.where(subQuery.select(sectionCarMetadata.potentialVolumePlanningSectionCarId).notExists());

		}
		else if (BCiPotentialVolumePlanCondition.BCnPotentialVolumePlanConditionType.DUPLICATES.equals(aPotentialVolumePlanCondition.getConditionType())) {
			BCcgPotentialVolumePlanningSectionCarEOMetadata sectionCarMetadata = BCcgPotentialVolumePlanningSectionCarEOMetadata.potentialVolumePlanningSectionCar;
			HibernateQuery<?> subQuery = createPotentialVolumePlanningSectionCarQuery(
					sectionCarMetadata,
					aPotentialVolumePlanCondition);

			subQuery.where(sectionCarMetadata.car.eq(carMetadata));
			aQuery.where(subQuery.select(sectionCarMetadata.potentialVolumePlanningSectionCarId.countDistinct()).gt(1L));
		}
		else if (BCiPotentialVolumePlanCondition.BCnPotentialVolumePlanConditionType.MISSING_CARS.equals(aPotentialVolumePlanCondition.getConditionType())) {
			if (!carCondition.isCarRecordUsed()) {
				throw new IllegalArgumentException("Invalid condition configuration!");
			}

			if (aPotentialVolumePlanCondition.getExcludedSellingDealerNumber() != null) {
				BCcgDealerEOMetadata dealerMetadata = new BCcgDealerEOMetadata("ppcsd");
				aQuery.leftJoin(carMetadata.sellingDealer, dealerMetadata);
				aQuery.where(dealerMetadata.dealerNumber.notEqualsIgnoreCase(aPotentialVolumePlanCondition.getExcludedSellingDealerNumber()));
			}
			if (aPotentialVolumePlanCondition.getIsCustomerAssignmentDateNull() != null) {
				if (aPotentialVolumePlanCondition.getIsCustomerAssignmentDateNull()) {
					aQuery.where(carMetadata.customerAssignmentDate.isNull());
				}
				else {
					aQuery.where(carMetadata.customerAssignmentDate.isNotNull());
				}
			}

			BCsCommonDaoUtils.appendPotentialVolumePlanningSectionCarCondition(
					aQuery,
					carMetadata,
					null,
					carCondition);

			BCcgPotentialVolumePlanningSectionCarEOMetadata sectionCarMetadata = BCcgPotentialVolumePlanningSectionCarEOMetadata.potentialVolumePlanningSectionCar;
			HibernateQuery<?> subQuery = createPotentialVolumePlanningSectionCarQuery(
					sectionCarMetadata,
					aPotentialVolumePlanCondition);

			subQuery.where(sectionCarMetadata.car.eq(carMetadata));
			aQuery.where(subQuery.notExists());
		}
	}

	private static HibernateQuery<?> createPotentialVolumePlanningSectionCarQuery(
			BCcgPotentialVolumePlanningSectionCarEOMetadata aSectionCarMetadata,
			BCiPotentialVolumePlanCondition aPotentialVolumePlanCondition) {

		HibernateQuery<?> subQuery = BCsQueryDslFactory.createDetachedQueryFrom(aSectionCarMetadata);
		if (aPotentialVolumePlanCondition.getPotentialVolumePlanningSheetId() != null) {
			subQuery.where(aSectionCarMetadata.potentialVolumePlanningSection.potentialVolumePlanningSheet.planningSheetId.eq(
					aPotentialVolumePlanCondition.getPotentialVolumePlanningSheetId()));
		}
		if (aPotentialVolumePlanCondition.getPotentialVolumePlanningSectionIdList() != null) {
			subQuery.where(aSectionCarMetadata.potentialVolumePlanningSection.potentialVolumePlanningSectionId.in(
					aPotentialVolumePlanCondition.getPotentialVolumePlanningSectionIdList(), false));
		}
		if (aPotentialVolumePlanCondition.getCarBrand() != null) {
			subQuery.where(aSectionCarMetadata.car.carBrand.eq(aPotentialVolumePlanCondition.getCarBrand()));
		}
		if (aPotentialVolumePlanCondition.getCarModelCode() != null) {
			subQuery.where(aSectionCarMetadata.car.carLineCode.equalsIgnoreCase(aPotentialVolumePlanCondition.getCarModelCode()));
		}

		BCsCommonDaoUtils.appendPotentialVolumePlanningSectionCarCondition(
				subQuery,
				aSectionCarMetadata.car,
				aSectionCarMetadata,
				aPotentialVolumePlanCondition.getCarCondition());
		return subQuery;
	}

	/**
	 * Appends potential volume planning section car condition
	 *
	 * @param aQuery query
	 * @param aCarEOMetadata car EO metadata
	 * @param aPotentialVolumePlanningSectionCarEOMetadata section car EO metadata
	 * @param aPotentialVolumePlanCarCondition potential plan car condition
	 */
	public static void appendPotentialVolumePlanningSectionCarCondition(
			HibernateQuery<?> aQuery,
			BCcgCarEOMetadata aCarEOMetadata,
			BCcgPotentialVolumePlanningSectionCarEOMetadata aPotentialVolumePlanningSectionCarEOMetadata,
			BCiPotentialVolumePlanCarCondition aPotentialVolumePlanCarCondition) {

		if (aPotentialVolumePlanCarCondition == null) {
			return;
		}

		if (aPotentialVolumePlanCarCondition.isCarRecordUsed()) {
			appendPotentialVolumePlanningSectionCarCondition(
					aQuery,
					aCarEOMetadata.effectiveActualCustomerDeliveryDate,
					aCarEOMetadata.effectiveActualTransshipPointArrivalDate,
					aPotentialVolumePlanCarCondition.getActualCustomerDeliveryDateNull(),
					aPotentialVolumePlanCarCondition.getActualTransshipPointDepartureDateNull(),
					aPotentialVolumePlanCarCondition.getActualCustomerDeliveryDate(),
					aPotentialVolumePlanCarCondition.getActualTransshipPointDepartureDate());
		}
		else {
			appendPotentialVolumePlanningSectionCarCondition(
					aQuery,
					aPotentialVolumePlanningSectionCarEOMetadata.effectiveActualCustomerDeliveryDate,
					aPotentialVolumePlanningSectionCarEOMetadata.effectiveActualTransshipPointArrivalDate,
					aPotentialVolumePlanCarCondition.getActualCustomerDeliveryDateNull(),
					aPotentialVolumePlanCarCondition.getActualTransshipPointDepartureDateNull(),
					aPotentialVolumePlanCarCondition.getActualCustomerDeliveryDate(),
					aPotentialVolumePlanCarCondition.getActualTransshipPointDepartureDate());
		}

	}

	private static void appendPotentialVolumePlanningSectionCarCondition(
			HibernateQuery<?> aQuery,
			DateMetadata aActualCustomerDeliveryDateMetadata,
			DateMetadata aActualTransshipPointDepartureDateMetadata,
			Boolean aIsActualCustomerDeliveryDateNull,
			Boolean aIsActualTransshipPointDepartureDateNull,
			BCcDateRange aActualCustomerDeliveryDate,
			BCcDateRange aActualTransshipPointDepartureDate) {

		if (aIsActualCustomerDeliveryDateNull != null) {
			if (aIsActualCustomerDeliveryDateNull) {
				aQuery.where(aActualCustomerDeliveryDateMetadata.isNull());
			}
			else {
				aQuery.where(aActualCustomerDeliveryDateMetadata.isNotNull());
			}
		}
		if (aIsActualTransshipPointDepartureDateNull != null) {
			if (aIsActualTransshipPointDepartureDateNull) {
				aQuery.where(aActualTransshipPointDepartureDateMetadata.isNull());
			}
			else {
				aQuery.where(aActualTransshipPointDepartureDateMetadata.isNotNull());
			}
		}

		if (aActualCustomerDeliveryDate != null) {
			aQuery.where(aActualCustomerDeliveryDateMetadata.between(aActualCustomerDeliveryDate));
		}
		if (aActualTransshipPointDepartureDate != null) {
			aQuery.where(aActualTransshipPointDepartureDateMetadata.between(aActualTransshipPointDepartureDate));
		}
	}

	/**
	 * Sorts the car model list in the context of the car model set
	 *
	 * @param aCarModelSetId car model set
	 * @param aCarModelList car model list
	 * @return car model list sorted according to the car model set definition
	 */
	public static List<BCcCarModelEO> sortCarModelList(BCcDataId aCarModelSetId, List<BCcCarModelEO> aCarModelList) {

		List<BCcCarModelEO> sortedCarModelList = aCarModelList.stream()
				.sorted(Comparator.comparing(e -> {
					BCcCarModelContextEO carModelContextEO = e.getCarModelContextCollection().stream()
							.filter(cmc -> BCsObjectUtils.objectsEqual(aCarModelSetId, cmc.getCarModelSet().getCarModelSetId()))
							.findAny()
							.orElseThrow();
					return carModelContextEO.getSortOrder();
				}))
				.collect(Collectors.toList());

		return sortedCarModelList;
	}

	/**
	 * Resolve max sort order
	 *
	 * @param aSortableCollection {@link BCiSortableEO} Collection
	 * @return max sort order
	 */
	public static int resolveMaxSortOrder(Collection<? extends BCiSortableEO> aSortableCollection) {
		return aSortableCollection.stream().map(BCiSortableEO::getSortOrder).filter(Objects::nonNull).max(Integer::compare).orElse(0);
	}

	/**
	 * Resolve min and max sort order
	 *
	 * @param aSortableCollection {@link BCiSortableEO} Collection
	 * @return array of two integer values. First is minimum, second is maximum sor order. If entering collection is empty,
	 * 		[0,0] is returned
	 */
	public static int[] resolveMinAndMaxSortOrder(Collection<? extends BCiSortableEO> aSortableCollection) {
		int[] result = { 0, 0 };

		for (BCiSortableEO sortableEO : aSortableCollection) {
			Integer sortOrder = sortableEO.getSortOrder();
			if (sortOrder == null) {
				continue;
			}

			if (result[0] == 0 && result[1] == 0) { //first element, result was not already set
				result[0] = sortOrder;
				result[1] = sortOrder;
			}
			if (result[0] > sortOrder) {
				result[0] = sortOrder;
			}
			if (result[1] < sortOrder) {
				result[1] = sortOrder;
			}
		}
		return result;
	}

	/**
	 * Resolves display name
	 *
	 * @param aUserMetadata user metadata
	 * @return display name
	 */
	public static StringExpression resolveDisplayName(BCcgUserEOMetadata aUserMetadata) {
		return Expressions.stringTemplate(
				"cast(function('resolveDisplayName', {0}, {1}) as java.lang.String)",
				aUserMetadata.firstName,
				aUserMetadata.lastName);
	}

	/**
	 * Creates NULL expression for particular type
	 *
	 * @param <T> The data type
	 * @param aClass the data type
	 * @return the NULL expression
	 */
	public static <T> Expression<T> createNullExpression(Class<T> aClass) {

		String value;
		if (Date.class.equals(aClass)) {
			value = "TO_DATE('20170103','YYYYMMDD')";
		}
		else {
			value = "1";
		}

		SimpleTemplate<T> nullExpression = Expressions.template(aClass, "NULLIF(" + value + "," + value + ")");
		return nullExpression;
	}

}
