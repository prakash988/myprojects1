package com.bcpraha.prj.psafs.dal.dao.extsys.fpc;

import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Supplier;

import org.springframework.stereotype.Repository;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.hibernate.querydsl.query.BCcBeanTransformer;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.prj.psafs.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.psafs.bl.common.to.extsys.fpc.BCcgdExternalFpcCarModelAttributeItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.extsys.fpc.BCcgdExternalFpcCarModelOptionCategoryItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.extsys.fpc.BCcgdExternalFpcCarModelOptionItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.extsys.fpc.BCcgdExternalFpcCarModelSerieItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.extsys.fpc.BCcgdExternalFpcCarModelSpecialSerieItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.extsys.fpc.BCcgdExternalFpcCarModelVersionItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.extsys.fpc.BCcgdExternalFpcCarModelVersionOptionOTO;
import com.bcpraha.prj.psafs.bl.common.to.extsys.fpc.BCcgdExternalFpcCommercialCarModelItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.extsys.fpc.BCcgdExternalFpcCommercialCarModelVersionItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.extsys.fpc.BCcgdExternalFpcLogisticCarModelVersionItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.extsys.fpc.BCiExternalFpcCarModelAttributeItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.extsys.fpc.BCiExternalFpcCarModelOptionCategoryItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.extsys.fpc.BCiExternalFpcCarModelOptionItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.extsys.fpc.BCiExternalFpcCarModelSerieItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.extsys.fpc.BCiExternalFpcCarModelSpecialSerieItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.extsys.fpc.BCiExternalFpcCarModelVersionItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.extsys.fpc.BCiExternalFpcCarModelVersionOptionOTO;
import com.bcpraha.prj.psafs.bl.common.to.extsys.fpc.BCiExternalFpcCommercialCarModelItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.extsys.fpc.BCiExternalFpcCommercialCarModelVersionItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.extsys.fpc.BCiExternalFpcLogisticCarModelVersionItemOTO;
import com.bcpraha.prj.psafs.dal.dao.common.BCcCommonDAO;
import com.bcpraha.prj.psafs.dal.dao.common.BCsCommonDaoConsts;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcgExternalCarBodyEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcgExternalCarEngineEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcgExternalCarFuelEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcgExternalCarGearBoxEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcgExternalCarLineEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcgExternalCarModelOptionCategoryEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcgExternalCarModelOptionEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcgExternalCarModelSerieEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcgExternalCarModelSpecialSerieEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcgExternalCarModelVersionEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcgExternalCarModelVersionOptionEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcgExternalCarUtilizationEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcgExternalCommercialCarModelEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcgExternalCommercialCarModelVersionEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcgExternalLogisticCarModelVersionEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCcgExternalSystemLogEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.extsys.fpc.BCcFpcCommercialModelEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.fpc.BCcFpcCommercialVersionEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.fpc.BCcFpcExternalColorTypeEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.fpc.BCcFpcOptLinkedExteriorColorEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.fpc.BCcFpcOptionalCategoryEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.fpc.BCcFpcTechnicalDataEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.fpc.BCcFpcVehicleEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.fpc.BCcFpcVehicleExteriorColorCodeEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.fpc.BCcFpcVehicleOptEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.fpc.BCcFpcVehicleOptPriceEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.fpc.BCcFpcVehicleTechnicalSheetCodeEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.fpc.BCcFpcVehicleTypeEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.fpc.BCcgFpcCommercialModelEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.extsys.fpc.BCcgFpcCommercialVersionEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.extsys.fpc.BCcgFpcExternalColorTypeEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.extsys.fpc.BCcgFpcOptLinkedExteriorColorEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.extsys.fpc.BCcgFpcOptionalCategoryEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.extsys.fpc.BCcgFpcTechnicalDataEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.extsys.fpc.BCcgFpcVehicleEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.extsys.fpc.BCcgFpcVehicleExteriorColorCodeEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.extsys.fpc.BCcgFpcVehicleOptEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.extsys.fpc.BCcgFpcVehicleOptPriceEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.extsys.fpc.BCcgFpcVehicleTechnicalSheetCodeEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.extsys.fpc.BCcgFpcVehicleTypeEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.system.BCcgMarketMandantEOMetadata;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.Expression;
import com.querydsl.core.types.Predicate;
import com.querydsl.jpa.hibernate.HibernateQuery;

/**
 * <p>
 * Title: {@link BCcFpcDAO}
 * </p>
 * <p>
 * Description: FPC DAO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 16.01.2023 15:08
 */
@Repository
public class BCcFpcDAO extends BCcCommonDAO implements BCiFpcDAO {
	@Override
	public BCcFpcTechnicalDataEO findFpcTechnicalData(BCcDataId aMarketId, String aTechnicalDataTypeCode, String aTechnicalDataCode) {

		BCcgFpcTechnicalDataEOMetadata metadata = BCcgFpcTechnicalDataEOMetadata.fpcTechnicalData;
		BCcFpcTechnicalDataEO resultEO = findUniqueByPredicates(
				metadata,
				false,
				metadata.market.marketId.eq(aMarketId),
				metadata.technicalDataTypeCode.eq(aTechnicalDataTypeCode),
				metadata.technicalDataCode.eq(aTechnicalDataCode));
		return resultEO;
	}

	@Override
	public BCcFpcTechnicalDataEO insertFpcTechnicalData(BCcFpcTechnicalDataEO aFpcTechnicalDataEO) {
		BCcFpcTechnicalDataEO fpcTechnicalDataEO = insertData(aFpcTechnicalDataEO, true);
		return fpcTechnicalDataEO;
	}

	@Override
	public BCcFpcVehicleTypeEO findFpcVehicleType(BCcDataId aMarketId, String aVehicleTypeCode) {
		BCcgFpcVehicleTypeEOMetadata metadata = BCcgFpcVehicleTypeEOMetadata.fpcVehicleType;
		BCcFpcVehicleTypeEO resultEO = findUniqueByPredicates(
				metadata,
				false,
				metadata.market.marketId.eq(aMarketId),
				metadata.vehicleTypeCode.eq(aVehicleTypeCode));
		return resultEO;
	}

	@Override
	public BCcFpcVehicleTypeEO insertFpcVehicleType(BCcFpcVehicleTypeEO aFpcVehicleTypeEO) {
		BCcFpcVehicleTypeEO fpcVehicleTypeEO = insertData(aFpcVehicleTypeEO, true);
		return fpcVehicleTypeEO;
	}

	@Override
	public List<BCcFpcVehicleTypeEO> getFpcVehicleTypeList(
			BCcDataId aFpcMarketId,
			BCcDataId aMarketMandantId,
			Collection<BCcDataId> aExternalSystemLogIdCollection,
			String aVehicleTypeCode, Boolean aIncludeNotExistingVehicleTypes) {

		BCcgFpcVehicleTypeEOMetadata metadata = BCcgFpcVehicleTypeEOMetadata.fpcVehicleType;
		HibernateQuery<BCcFpcVehicleTypeEO> query = createDetachedQueryFrom(metadata);

		if (aFpcMarketId != null) {
			query.where(metadata.market.marketId.eq(aFpcMarketId));
		}
		if (aVehicleTypeCode != null) {
			query.where(metadata.vehicleTypeCode.eq(aVehicleTypeCode));
		}

		if (aExternalSystemLogIdCollection != null) {
			BooleanBuilder booleanBuilder = new BooleanBuilder();

			BCcgExternalSystemLogEOMetadata externalSystemLogMetadata1 = new BCcgExternalSystemLogEOMetadata("l1");
			query.leftJoin(metadata.lastExternalSystemLog, externalSystemLogMetadata1);

			booleanBuilder.or(externalSystemLogMetadata1.externalSystemLogId.in(aExternalSystemLogIdCollection, false));

			if (Boolean.TRUE.equals(aIncludeNotExistingVehicleTypes)) {
				BCcgExternalCarUtilizationEOMetadata externalCarUtilizationMetadata = BCcgExternalCarUtilizationEOMetadata.externalCarUtilization;
				HibernateQuery<Object> subQuery = createDetachedQueryFrom(externalCarUtilizationMetadata);

				subQuery.where(externalCarUtilizationMetadata.carUtilizationCode.eq(metadata.vehicleTypeCode));
				if (aMarketMandantId != null) {
					subQuery.where(externalCarUtilizationMetadata.marketMandant.marketMandantId.eq(aMarketMandantId));
				}
				else {
					subQuery.where(externalCarUtilizationMetadata.marketMandant.market.eq(metadata.market));
				}

				booleanBuilder.or(subQuery.notExists());
			}
			query.where(booleanBuilder);
		}

		List<BCcFpcVehicleTypeEO> list = findAll(query);
		return list;
	}

	@Override
	public BCcFpcVehicleEO findFpcVehicle(BCcDataId aMarketMandantId, String aBmvssCode) {
		BCcgFpcVehicleEOMetadata metadata = BCcgFpcVehicleEOMetadata.fpcVehicle;
		BCcFpcVehicleEO resultEO = findUniqueByPredicates(
				metadata,
				false,
				metadata.marketMandant.marketMandantId.eq(aMarketMandantId),
				metadata.bmvsCode.eq(aBmvssCode));
		return resultEO;
	}

	@Override
	public BCcFpcVehicleEO insertFpcVehicle(BCcFpcVehicleEO aFpcVehicleEO) {
		BCcFpcVehicleEO fpcVehicleEO = insertData(aFpcVehicleEO, true);
		return fpcVehicleEO;
	}

	@Override
	public BCcFpcCommercialVersionEO findFpcCommercialVersion(
			BCcDataId aMarketMandantId, String aCommercialModelCode, String aCommercialVersionCode) {

		BCcgFpcCommercialVersionEOMetadata metadata = BCcgFpcCommercialVersionEOMetadata.fpcCommercialVersion;
		BCcFpcCommercialVersionEO resultEO = findUniqueByPredicates(
				metadata,
				false,
				metadata.marketMandant.marketMandantId.eq(aMarketMandantId),
				metadata.commercialModelCode.eq(aCommercialModelCode),
				metadata.commercialVersionCode.eq(aCommercialVersionCode));
		return resultEO;
	}

	@Override
	public BCcFpcCommercialVersionEO insertFpcCommercialVersion(BCcFpcCommercialVersionEO aCommercialVersionEO) {
		BCcFpcCommercialVersionEO fpcCommercialVersionEO = insertData(aCommercialVersionEO, true);
		return fpcCommercialVersionEO;
	}

	@Override
	public BCcFpcCommercialModelEO findFpcCommercialModel(
			BCcDataId aMarketMandantId, String aCommercialModelCode) {

		BCcgFpcCommercialModelEOMetadata metadata = BCcgFpcCommercialModelEOMetadata.fpcCommercialModel;
		BCcFpcCommercialModelEO resultEO = findUniqueByPredicates(
				metadata,
				false,
				metadata.marketMandant.marketMandantId.eq(aMarketMandantId),
				metadata.commercialModelCode.eq(aCommercialModelCode));
		return resultEO;

	}

	@Override
	public BCcFpcCommercialModelEO insertFpcCommercialModel(BCcFpcCommercialModelEO aCommercialModelEO) {
		BCcFpcCommercialModelEO fpcCommercialModelEO = insertData(aCommercialModelEO, true);
		return fpcCommercialModelEO;
	}

	@Override
	public BCcFpcVehicleTechnicalSheetCodeEO findFpcVehicleTechnicalSheetCode(
			BCcDataId aMarketMandantId,
			String aBmvssCode,
			String aTechnicalDataTypeCode) {

		BCcgFpcVehicleTechnicalSheetCodeEOMetadata metadata = BCcgFpcVehicleTechnicalSheetCodeEOMetadata.fpcVehicleTechnicalSheetCode;
		BCcFpcVehicleTechnicalSheetCodeEO resultEO = findUniqueByPredicates(
				metadata,
				false,
				metadata.marketMandant.marketMandantId.eq(aMarketMandantId),
				metadata.bmvsCode.eq(aBmvssCode),
				metadata.technicalDataTypeCode.eq(aTechnicalDataTypeCode));
		return resultEO;
	}

	@Override
	public BCcFpcVehicleTechnicalSheetCodeEO insertFpcVehicleTechnicalSheetCode(BCcFpcVehicleTechnicalSheetCodeEO aFpcVehicleTechnicalSheetCodeEO) {
		BCcFpcVehicleTechnicalSheetCodeEO fpcVehicleTechnicalSheetCodeEO = insertData(aFpcVehicleTechnicalSheetCodeEO, true);
		return fpcVehicleTechnicalSheetCodeEO;
	}

	@Override
	public BCcFpcOptionalCategoryEO findFpcOptionalCategory(BCcDataId aMarketId, String aOptionalCategoryCode) {
		BCcgFpcOptionalCategoryEOMetadata metadata = BCcgFpcOptionalCategoryEOMetadata.fpcOptionalCategory;
		BCcFpcOptionalCategoryEO fpcOptionalCategoryEO = findUniqueByPredicates(
				metadata,
				false,
				metadata.market.marketId.eq(aMarketId),
				metadata.optionalCategoryCode.eq(aOptionalCategoryCode));
		return fpcOptionalCategoryEO;
	}

	@Override
	public BCcFpcOptionalCategoryEO insertFpcOptionalCategory(BCcFpcOptionalCategoryEO aFpcOptionalCategoryEO) {
		BCcFpcOptionalCategoryEO fpcOptionalCategoryEO = insertData(aFpcOptionalCategoryEO, true);
		return fpcOptionalCategoryEO;
	}

	@Override
	public BCcFpcVehicleOptEO findFpcVehicleOpt(BCcDataId aMarketMandantId, String aBmvssCode, String aOptionalCode) {

		BCcgFpcVehicleOptEOMetadata metadata = BCcgFpcVehicleOptEOMetadata.fpcVehicleOpt;
		BCcFpcVehicleOptEO resultEO = findUniqueByPredicates(
				metadata,
				false,
				metadata.marketMandant.marketMandantId.eq(aMarketMandantId),
				metadata.bmvsCode.eq(aBmvssCode),
				metadata.optionalCode.eq(aOptionalCode));
		return resultEO;
	}

	@Override
	public BCcFpcVehicleOptEO insertFpcVehicleOpt(BCcFpcVehicleOptEO aFpcVehicleOptEO) {
		BCcFpcVehicleOptEO fpcVehicleOptEO = insertData(aFpcVehicleOptEO, true);
		return fpcVehicleOptEO;
	}

	@Override
	public BCcFpcExternalColorTypeEO findFpcExternalColorType(
			BCcDataId aMarketId, String aCodeTypeExtColor) {

		BCcgFpcExternalColorTypeEOMetadata metadata = BCcgFpcExternalColorTypeEOMetadata.fpcExternalColorType;
		BCcFpcExternalColorTypeEO resultEO = findUniqueByPredicates(
				metadata,
				false,
				metadata.market.marketId.eq(aMarketId),
				metadata.codeTypeExtColor.eq(aCodeTypeExtColor));
		return resultEO;

	}

	@Override
	public BCcFpcExternalColorTypeEO insertFpcExternalColorType(BCcFpcExternalColorTypeEO aFpcExternalColorTypeEO) {
		BCcFpcExternalColorTypeEO fpcExternalColorTypeEO = insertData(aFpcExternalColorTypeEO, true);
		return fpcExternalColorTypeEO;
	}

	@Override
	public BCcFpcVehicleOptPriceEO findFpcVehicleOptPrice(
			BCcDataId aMarketMandantId,
			String aBmvssCode,
			String aOptionalCode,
			String aPriceListsCategoriesCode) {

		BCcgFpcVehicleOptPriceEOMetadata metadata = BCcgFpcVehicleOptPriceEOMetadata.fpcVehicleOptPrice;
		BCcFpcVehicleOptPriceEO resultEO = findUniqueByPredicates(
				metadata,
				false,
				metadata.marketMandant.marketMandantId.eq(aMarketMandantId),
				metadata.bmvsCode.eq(aBmvssCode),
				metadata.optionalCode.eq(aOptionalCode),
				metadata.priceListsCategoriesCode.eq(aPriceListsCategoriesCode));
		return resultEO;
	}

	@Override
	public BCcFpcVehicleOptPriceEO insertFpcVehicleOptPrice(BCcFpcVehicleOptPriceEO aFpcVehicleOptPriceEO) {
		BCcFpcVehicleOptPriceEO fpcVehicleOptPriceEO = insertData(aFpcVehicleOptPriceEO, true);
		return fpcVehicleOptPriceEO;
	}

	@Override
	public BCcFpcOptLinkedExteriorColorEO findFpcOptLinkedExteriorColor(
			BCcDataId aMarketMandantId, String aBmvssCode, String aOptionalLinkedCode) {

		BCcgFpcOptLinkedExteriorColorEOMetadata metadata = BCcgFpcOptLinkedExteriorColorEOMetadata.fpcOptLinkedExteriorColor;
		BCcFpcOptLinkedExteriorColorEO resultEO = findUniqueByPredicates(
				metadata,
				false,
				metadata.marketMandant.marketMandantId.eq(aMarketMandantId),
				metadata.bmvsCode.eq(aBmvssCode),
				metadata.optionalLinkedCode.eq(aOptionalLinkedCode));
		return resultEO;
	}

	@Override
	public BCcFpcOptLinkedExteriorColorEO insertFpcOptLinkedExteriorColor(BCcFpcOptLinkedExteriorColorEO aFpcOptLinkedExteriorColorEO) {
		BCcFpcOptLinkedExteriorColorEO fpcOptLinkedExteriorColorEO = insertData(aFpcOptLinkedExteriorColorEO, true);
		return fpcOptLinkedExteriorColorEO;
	}

	@Override
	public BCcFpcVehicleExteriorColorCodeEO findFpcVehicleExteriorColorCode(
			BCcDataId aMarketMandantId,
			String aBmvssCode,
			String aExteriorColorCode) {
		BCcgFpcVehicleExteriorColorCodeEOMetadata metadata = BCcgFpcVehicleExteriorColorCodeEOMetadata.fpcVehicleExteriorColorCode;
		BCcFpcVehicleExteriorColorCodeEO resultEO = findUniqueByPredicates(
				metadata,
				false,
				metadata.marketMandant.marketMandantId.eq(aMarketMandantId),
				metadata.bmvsCode.eq(aBmvssCode),
				metadata.exteriorColorCode.eq(aExteriorColorCode));
		return resultEO;
	}

	@Override
	public BCcFpcVehicleExteriorColorCodeEO insertFpcVehicleExteriorColorCode(BCcFpcVehicleExteriorColorCodeEO aFpcVehicleExteriorColorCodeEO) {
		BCcFpcVehicleExteriorColorCodeEO fpcVehicleExteriorColorCodeEO = insertData(aFpcVehicleExteriorColorCodeEO, true);
		return fpcVehicleExteriorColorCodeEO;
	}

	@Override
	public List<BCiExternalFpcCarModelVersionItemOTO> getExternalFpcCarModelVersionItemList(
			BCcDataId aFpcMarketMandantId,
			BCcDataId aMarketMandantId,
			String aVehicleTypeCode,
			Collection<BCcDataId> aExternalSystemLogIdCollection,
			Boolean aIncludeNotExistingCarModelVersions,
			BCcDataId aLastFpcVehicleId,
			Integer aRecordCount) {

		BCcgFpcVehicleEOMetadata metadata = BCcgFpcVehicleEOMetadata.fpcVehicle;
		HibernateQuery<Object> query = createDetachedQueryFrom(metadata);

		if (aFpcMarketMandantId != null) {
			query.where(metadata.marketMandant.marketMandantId.eq(aFpcMarketMandantId));
		}
		if (aVehicleTypeCode != null) {
			query.where(metadata.vehicleTypeCode.eq(aVehicleTypeCode));
		}

		BCcgExternalCarModelVersionEOMetadata externalCarModelVersionMetadata = BCcgExternalCarModelVersionEOMetadata.externalCarModelVersion;
		query.leftJoin(externalCarModelVersionMetadata).on(
				createMarketMandantPredicate(
						metadata.bmvsCode.eq(externalCarModelVersionMetadata.carModelVersionCode),
						metadata.marketMandant,
						externalCarModelVersionMetadata.marketMandant,
						aFpcMarketMandantId,
						aMarketMandantId));

		BCcgExternalSystemLogEOMetadata externalSystemLogMetadata = BCcgExternalSystemLogEOMetadata.externalSystemLog;
		query.leftJoin(metadata.lastExternalSystemLog, externalSystemLogMetadata);

		BCcgFpcVehicleTechnicalSheetCodeEOMetadata bodyMetadata = appendVehicleTechnicalSheetCondition(
				metadata,
				BCsCommonDaoConsts.FPC_CAR_BODY_ATTRIBUTE_CODE,
				"body",
				query);
		BCcgExternalSystemLogEOMetadata bodyLogMetadata = appendVehicleTechnicalSheetLogItemCondition(bodyMetadata, "body", query);

		BCcgFpcVehicleTechnicalSheetCodeEOMetadata gearBoxMetadata = appendVehicleTechnicalSheetCondition(
				metadata,
				BCsCommonDaoConsts.FPC_CAR_GEAR_BOX_ATTRIBUTE_CODE,
				"gearbox",
				query);
		BCcgExternalSystemLogEOMetadata gearBoxLogMetadata = appendVehicleTechnicalSheetLogItemCondition(gearBoxMetadata, "gearbox", query);

		BCcgFpcVehicleTechnicalSheetCodeEOMetadata engineMetadata = appendVehicleTechnicalSheetCondition(
				metadata,
				BCsCommonDaoConsts.FPC_CAR_ENGINE_ATTRIBUTE_CODE,
				"engine",
				query);
		BCcgExternalSystemLogEOMetadata engineLogMetadata = appendVehicleTechnicalSheetLogItemCondition(engineMetadata, "engine", query);

		BCcgFpcVehicleTechnicalSheetCodeEOMetadata fuelTypeMetadata = appendVehicleTechnicalSheetCondition(
				metadata,
				BCsCommonDaoConsts.FPC_CAR_FUEL_ATTRIBUTE_CODE,
				"fuel",
				query);
		BCcgExternalSystemLogEOMetadata fuelTypeLogMetadata = appendVehicleTechnicalSheetLogItemCondition(fuelTypeMetadata, "fuel", query);

		if (aExternalSystemLogIdCollection != null) {
			BooleanBuilder booleanBuilder = new BooleanBuilder();
			booleanBuilder.or(externalSystemLogMetadata.externalSystemLogId.in(aExternalSystemLogIdCollection, false));
			booleanBuilder.or(bodyLogMetadata.externalSystemLogId.in(aExternalSystemLogIdCollection, false));
			booleanBuilder.or(gearBoxLogMetadata.externalSystemLogId.in(aExternalSystemLogIdCollection, false));
			booleanBuilder.or(engineLogMetadata.externalSystemLogId.in(aExternalSystemLogIdCollection, false));
			booleanBuilder.or(fuelTypeLogMetadata.externalSystemLogId.in(aExternalSystemLogIdCollection, false));

			if (Boolean.TRUE.equals(aIncludeNotExistingCarModelVersions)) {
				booleanBuilder.or(externalCarModelVersionMetadata.externalCarModelVersionId.isNull());
			}

			query.where(booleanBuilder);
		}
		else if (aIncludeNotExistingCarModelVersions != null) {
			throw new IllegalArgumentException("The parameter does not make sense withou log id!");
		}

		Map<String, Expression<?>> fieldProjectionMap = new HashMap<>();

		fieldProjectionMap.put(BCcgTOMetadata.EXTSYS_FPC_EXTERNAL_FPC_CAR_MODEL_VERSION_ITEM_OTO.FPC_VEHICLE_ID, metadata.fpcVehicleId);
		fieldProjectionMap.put(
				BCcgTOMetadata.EXTSYS_FPC_EXTERNAL_FPC_CAR_MODEL_VERSION_ITEM_OTO.EXTERNAL_CAR_MODEL_VERSION_ID,
				externalCarModelVersionMetadata.externalCarModelVersionId);
		fieldProjectionMap.put(
				BCcgTOMetadata.EXTSYS_FPC_EXTERNAL_FPC_CAR_MODEL_VERSION_ITEM_OTO.MARKET_MANDANT_ID,
				metadata.marketMandant.marketMandantId);
		fieldProjectionMap.put(BCcgTOMetadata.EXTSYS_FPC_EXTERNAL_FPC_CAR_MODEL_VERSION_ITEM_OTO.CAR_LINE_CODE, metadata.modelCode);
		fieldProjectionMap.put(BCcgTOMetadata.EXTSYS_FPC_EXTERNAL_FPC_CAR_MODEL_VERSION_ITEM_OTO.CAR_MODEL_SERIE_CODE, metadata.serieCode);
		fieldProjectionMap.put(
				BCcgTOMetadata.EXTSYS_FPC_EXTERNAL_FPC_CAR_MODEL_VERSION_ITEM_OTO.CAR_MODEL_SPECIAL_SERIE_CODE,
				metadata.specialSerieCode);
		fieldProjectionMap.put(BCcgTOMetadata.EXTSYS_FPC_EXTERNAL_FPC_CAR_MODEL_VERSION_ITEM_OTO.CAR_MODEL_VERSION_CODE, metadata.bmvsCode);
		fieldProjectionMap.put(BCcgTOMetadata.EXTSYS_FPC_EXTERNAL_FPC_CAR_MODEL_VERSION_ITEM_OTO.CAR_MODEL_VERSION_NAME, metadata.descrVehicle);
		fieldProjectionMap.put(
				BCcgTOMetadata.EXTSYS_FPC_EXTERNAL_FPC_CAR_MODEL_VERSION_ITEM_OTO.LOGISTIC_CAR_MODEL_VERSION_CODE,
				metadata.versionCode);
		fieldProjectionMap.put(
				BCcgTOMetadata.EXTSYS_FPC_EXTERNAL_FPC_CAR_MODEL_VERSION_ITEM_OTO.COMMERCIAL_CAR_MODEL_CODE,
				metadata.commercialModelCode);
		fieldProjectionMap.put(
				BCcgTOMetadata.EXTSYS_FPC_EXTERNAL_FPC_CAR_MODEL_VERSION_ITEM_OTO.COMMERCIAL_CAR_MODEL_VERSION_CODE,
				metadata.commercialVersionCode);
		fieldProjectionMap.put(
				BCcgTOMetadata.EXTSYS_FPC_EXTERNAL_FPC_CAR_MODEL_VERSION_ITEM_OTO.CAR_UTILIZATION_CODE,
				metadata.vehicleTypeCode);
		fieldProjectionMap.put(BCcgTOMetadata.EXTSYS_FPC_EXTERNAL_FPC_CAR_MODEL_VERSION_ITEM_OTO.SORT_ORDER, metadata.sortOrder);
		fieldProjectionMap.put(BCcgTOMetadata.EXTSYS_FPC_EXTERNAL_FPC_CAR_MODEL_VERSION_ITEM_OTO.START_DATE_ORDER, metadata.startDateOrder);
		fieldProjectionMap.put(BCcgTOMetadata.EXTSYS_FPC_EXTERNAL_FPC_CAR_MODEL_VERSION_ITEM_OTO.END_DATE_ORDER, metadata.endDateOrder);
		fieldProjectionMap.put(BCcgTOMetadata.EXTSYS_FPC_EXTERNAL_FPC_CAR_MODEL_VERSION_ITEM_OTO.START_DATE_SALES, metadata.startDateSales);
		fieldProjectionMap.put(BCcgTOMetadata.EXTSYS_FPC_EXTERNAL_FPC_CAR_MODEL_VERSION_ITEM_OTO.END_DATE_SALES, metadata.endDateSales);
		fieldProjectionMap.put(BCcgTOMetadata.EXTSYS_FPC_EXTERNAL_FPC_CAR_MODEL_VERSION_ITEM_OTO.CAR_BODY_CODE, bodyMetadata.technicalDataCode);
		fieldProjectionMap.put(
				BCcgTOMetadata.EXTSYS_FPC_EXTERNAL_FPC_CAR_MODEL_VERSION_ITEM_OTO.CAR_GEAR_BOX_CODE,
				gearBoxMetadata.technicalDataCode);
		fieldProjectionMap.put(
				BCcgTOMetadata.EXTSYS_FPC_EXTERNAL_FPC_CAR_MODEL_VERSION_ITEM_OTO.CAR_ENGINE_CODE,
				engineMetadata.technicalDataCode);
		fieldProjectionMap.put(
				BCcgTOMetadata.EXTSYS_FPC_EXTERNAL_FPC_CAR_MODEL_VERSION_ITEM_OTO.CAR_FUEL_CODE,
				fuelTypeMetadata.technicalDataCode);

		if (aLastFpcVehicleId != null) {
			query.where(metadata.fpcVehicleId.gt(aLastFpcVehicleId));
		}
		query.orderBy(metadata.fpcVehicleId.asc());

		List<BCiExternalFpcCarModelVersionItemOTO> list = findAll(query.select(new BCcBeanTransformer<>(
						BCcgdExternalFpcCarModelVersionItemOTO.class,
						fieldProjectionMap)),
				null, aRecordCount);

		return list;
	}

	private BCcgFpcVehicleTechnicalSheetCodeEOMetadata appendVehicleTechnicalSheetCondition(
			BCcgFpcVehicleEOMetadata aVehicleMetadata,
			String aTechnicalDataTypeCode,
			String aAlias,
			HibernateQuery<Object> aQuery) {

		BCcgFpcVehicleTechnicalSheetCodeEOMetadata metadata = new BCcgFpcVehicleTechnicalSheetCodeEOMetadata(
				aAlias + "_atribute");

		BooleanBuilder booleanBuilder = new BooleanBuilder();
		booleanBuilder.and(aVehicleMetadata.bmvsCode.eq(metadata.bmvsCode));
		booleanBuilder.and(aVehicleMetadata.marketMandant.eq(metadata.marketMandant));
		//booleanBuilder.and(metadata.deleted.eq(false));
		booleanBuilder.and(metadata.technicalDataTypeCode.eq(aTechnicalDataTypeCode));

		aQuery.leftJoin(metadata).on(booleanBuilder);

		return metadata;
	}

	private BCcgExternalSystemLogEOMetadata appendVehicleTechnicalSheetLogItemCondition(
			BCcgFpcVehicleTechnicalSheetCodeEOMetadata aVehicleTechnicalSheetCodeMetadata,
			String aAlias,
			HibernateQuery<Object> aQuery) {

		BCcgExternalSystemLogEOMetadata metadata = new BCcgExternalSystemLogEOMetadata(aAlias + "log");
		aQuery.leftJoin(metadata).on(aVehicleTechnicalSheetCodeMetadata.lastExternalSystemLog.eq(metadata));

		return metadata;
	}

	@Override
	public List<String> getCarModelCodeList(
			BCcDataId aFpcMarketMandantId,
			BCcDataId aMarketMandantId,
			String aVehicleTypeCode,
			Boolean aCarLineExists) {

		BCcgFpcVehicleEOMetadata metadata = BCcgFpcVehicleEOMetadata.fpcVehicle;
		HibernateQuery<Object> query = createDetachedQueryFrom(metadata);

		if (aFpcMarketMandantId != null) {
			query.where(metadata.marketMandant.marketMandantId.eq(aFpcMarketMandantId));
		}
		if (aFpcMarketMandantId != null) {
			query.where(metadata.marketMandant.marketMandantId.eq(aFpcMarketMandantId));
		}
		if (aVehicleTypeCode != null) {
			query.where(metadata.vehicleTypeCode.eq(aVehicleTypeCode));
		}

		if (aCarLineExists != null) {

			BCcgExternalCarLineEOMetadata externalCarLineMetadata = BCcgExternalCarLineEOMetadata.externalCarLine;
			HibernateQuery<Object> subQuery = createDetachedQueryFrom(externalCarLineMetadata);

			appendMarketMandantSubQueryCondition(
					subQuery,
					metadata,
					externalCarLineMetadata.marketMandant,
					aFpcMarketMandantId,
					aMarketMandantId);
			subQuery.where(metadata.modelCode.eq(externalCarLineMetadata.carLineCode));

			if (aCarLineExists) {
				query.where(subQuery.exists());
			}
			else {
				query.where(subQuery.notExists());
			}
		}

		query.groupBy(metadata.modelCode);

		List<String> list = findAll(query.select(metadata.modelCode));
		return list;
	}

	private void appendMarketMandantSubQueryCondition(
			HibernateQuery<Object> aSubQuery,
			BCcgFpcVehicleEOMetadata aFpcVehicleMetadata,
			BCcgMarketMandantEOMetadata aMarketMandantEOMetadata,
			BCcDataId aFpcMarketMandantId,
			BCcDataId aMarketMandantId) {

		if (BCsObjectUtils.objectsEqual(aFpcMarketMandantId, aMarketMandantId, true)) {
			aSubQuery.where(aFpcVehicleMetadata.marketMandant.eq(aMarketMandantEOMetadata));
			return;
		}

		BooleanBuilder booleanBuilder = new BooleanBuilder();
		if (aFpcMarketMandantId != null) {
			booleanBuilder.and(aFpcVehicleMetadata.marketMandant.marketMandantId.eq(aFpcMarketMandantId));
		}
		if (aMarketMandantId != null) {
			booleanBuilder.and(aMarketMandantEOMetadata.marketMandantId.eq(aMarketMandantId));
		}

		aSubQuery.where(booleanBuilder);
	}

	private Predicate createMarketMandantPredicate(
			Predicate aBasicPredicate,
			BCcgMarketMandantEOMetadata aFpcMarketMandantEOMetadata,
			BCcgMarketMandantEOMetadata aMarketMandantEOMetadata,
			BCcDataId aFpcMarketMandantId,
			BCcDataId aMarketMandantId) {

		BooleanBuilder booleanBuilder = new BooleanBuilder();
		if (BCsObjectUtils.objectsEqual(aFpcMarketMandantId, aMarketMandantId, true)) {
			booleanBuilder.and(aFpcMarketMandantEOMetadata.eq(aMarketMandantEOMetadata));
		}
		else if (aMarketMandantId != null) {
			booleanBuilder.and(aMarketMandantEOMetadata.marketMandantId.eq(aMarketMandantId));
		}
		else {
			booleanBuilder.and(aFpcMarketMandantEOMetadata.eq(aMarketMandantEOMetadata));
		}

		return booleanBuilder.and(aBasicPredicate);
	}

	@Override
	public List<BCiExternalFpcCarModelAttributeItemOTO> getExternalFpcCarModelAttributeItemList(
			BCcDataId aFpcMarketMandantId, BCcDataId aMarketMandantId,
			String aVehicleTypeCode, Collection<String> aTechnicalDataTypeCodeCollection,
			Collection<BCcDataId> aExternalSystemLogIdCollection,
			Boolean aIncludeNotExistingCarModelAttributes) {

		BCcgFpcVehicleTechnicalSheetCodeEOMetadata metadata = BCcgFpcVehicleTechnicalSheetCodeEOMetadata.fpcVehicleTechnicalSheetCode;
		HibernateQuery<BCiExternalFpcCarModelAttributeItemOTO> query = createDetachedQueryFrom(metadata);

		if (aFpcMarketMandantId != null) {
			query.where(metadata.marketMandant.marketMandantId.eq(aFpcMarketMandantId));
		}
		if (aTechnicalDataTypeCodeCollection != null) {
			query.where(metadata.technicalDataTypeCode.in(aTechnicalDataTypeCodeCollection, false));
		}

		BCcgFpcTechnicalDataEOMetadata fpcTechnicalDataMetadata = BCcgFpcTechnicalDataEOMetadata.fpcTechnicalData;
		query.leftJoin(fpcTechnicalDataMetadata).on(metadata.technicalDataTypeCode.eq(fpcTechnicalDataMetadata.technicalDataTypeCode).and(
				metadata.technicalDataCode.eq(fpcTechnicalDataMetadata.technicalDataCode)).and(metadata.marketMandant.market.eq(
				fpcTechnicalDataMetadata.market)));

		BCcgFpcVehicleEOMetadata fpcVehicleMetadata = BCcgFpcVehicleEOMetadata.fpcVehicle;
		query.join(fpcVehicleMetadata).on(metadata.bmvsCode.eq(fpcVehicleMetadata.bmvsCode).and(metadata.marketMandant.eq(fpcVehicleMetadata.marketMandant)));

		if (aVehicleTypeCode != null) {
			query.where(fpcVehicleMetadata.vehicleTypeCode.eq(aVehicleTypeCode));
		}

		if (aExternalSystemLogIdCollection != null) {
			BooleanBuilder booleanBuilder = new BooleanBuilder();

			BCcgExternalSystemLogEOMetadata externalSystemLogMetadata1 = new BCcgExternalSystemLogEOMetadata("l1");
			query.leftJoin(metadata.lastExternalSystemLog, externalSystemLogMetadata1);

			BCcgExternalSystemLogEOMetadata externalSystemLogMetadata2 = new BCcgExternalSystemLogEOMetadata("l2");
			query.leftJoin(fpcTechnicalDataMetadata.lastExternalSystemLog, externalSystemLogMetadata2);

			booleanBuilder.or(externalSystemLogMetadata1.externalSystemLogId.in(aExternalSystemLogIdCollection, false));
			booleanBuilder.or(externalSystemLogMetadata2.externalSystemLogId.in(aExternalSystemLogIdCollection, false));

			if (Boolean.TRUE.equals(aIncludeNotExistingCarModelAttributes)) {

				BooleanBuilder existingAttributeConditionBuilder = new BooleanBuilder();

				/* BODY */
				BCcgExternalCarBodyEOMetadata externalCarBodyMetadata = BCcgExternalCarBodyEOMetadata.externalCarBody;
				HibernateQuery<Object> externalCarBodySubQuery = createDetachedQueryFrom(externalCarBodyMetadata);

				appendMarketMandantSubQueryCondition(
						externalCarBodySubQuery,
						fpcVehicleMetadata,
						externalCarBodyMetadata.externalCarLine.marketMandant,
						aFpcMarketMandantId,
						aMarketMandantId);
				externalCarBodySubQuery.where(fpcVehicleMetadata.modelCode.eq(externalCarBodyMetadata.externalCarLine.carLineCode));
				externalCarBodySubQuery.where(metadata.technicalDataCode.eq(externalCarBodyMetadata.carBodyCode));

				existingAttributeConditionBuilder.or(metadata.technicalDataTypeCode.eq(BCsCommonDaoConsts.FPC_CAR_BODY_ATTRIBUTE_CODE).and(
						externalCarBodySubQuery.exists()));

				/* GEAR BOX */

				BCcgExternalCarGearBoxEOMetadata externalCarGearBoxMetadata = BCcgExternalCarGearBoxEOMetadata.externalCarGearBox;
				HibernateQuery<Object> externalCarGearBoxSubQuery = createDetachedQueryFrom(externalCarGearBoxMetadata);

				appendMarketMandantSubQueryCondition(
						externalCarGearBoxSubQuery,
						fpcVehicleMetadata,
						externalCarGearBoxMetadata.externalCarLine.marketMandant,
						aFpcMarketMandantId,
						aMarketMandantId);
				externalCarGearBoxSubQuery.where(fpcVehicleMetadata.modelCode.eq(externalCarGearBoxMetadata.externalCarLine.carLineCode));
				externalCarGearBoxSubQuery.where(metadata.technicalDataCode.eq(externalCarGearBoxMetadata.carGearBoxCode));

				existingAttributeConditionBuilder.or(metadata.technicalDataTypeCode.eq(BCsCommonDaoConsts.FPC_CAR_GEAR_BOX_ATTRIBUTE_CODE).or(
						externalCarGearBoxSubQuery.exists()));

				/* ENGINE */
				BCcgExternalCarEngineEOMetadata externalCarEngineMetadata = BCcgExternalCarEngineEOMetadata.externalCarEngine;
				HibernateQuery<Object> externalCarEngineSubQuery = createDetachedQueryFrom(externalCarEngineMetadata);

				appendMarketMandantSubQueryCondition(
						externalCarEngineSubQuery,
						fpcVehicleMetadata,
						externalCarEngineMetadata.externalCarLine.marketMandant,
						aFpcMarketMandantId,
						aMarketMandantId);
				externalCarEngineSubQuery.where(fpcVehicleMetadata.modelCode.eq(externalCarEngineMetadata.externalCarLine.carLineCode));
				externalCarEngineSubQuery.where(metadata.technicalDataCode.eq(externalCarEngineMetadata.carEngineCode));

				existingAttributeConditionBuilder.or(metadata.technicalDataTypeCode.eq(BCsCommonDaoConsts.FPC_CAR_ENGINE_ATTRIBUTE_CODE).and(
						externalCarEngineSubQuery.exists()));

				/* FUEL */
				BCcgExternalCarFuelEOMetadata externalCarFuelMetadata = BCcgExternalCarFuelEOMetadata.externalCarFuel;
				HibernateQuery<Object> externalCarFuelSubQuery = createDetachedQueryFrom(externalCarFuelMetadata);

				appendMarketMandantSubQueryCondition(
						externalCarFuelSubQuery,
						fpcVehicleMetadata,
						externalCarFuelMetadata.marketMandant,
						aFpcMarketMandantId,
						aMarketMandantId);
				externalCarFuelSubQuery.where(metadata.marketMandant.eq(externalCarFuelMetadata.marketMandant));
				externalCarFuelSubQuery.where(metadata.technicalDataCode.eq(externalCarFuelMetadata.carFuelCode));

				existingAttributeConditionBuilder.or(metadata.technicalDataTypeCode.eq(BCsCommonDaoConsts.FPC_CAR_FUEL_ATTRIBUTE_CODE).and(
						externalCarFuelSubQuery.exists()));

				booleanBuilder.or(existingAttributeConditionBuilder.not());
			}
			query.where(booleanBuilder);
		}

		query.groupBy(metadata.marketMandant, fpcVehicleMetadata.modelCode, fpcTechnicalDataMetadata);

		Map<String, Expression<?>> fieldProjectionMap = new HashMap<>();

		fieldProjectionMap.put(
				BCcgTOMetadata.EXTSYS_FPC_EXTERNAL_FPC_CAR_MODEL_ATTRIBUTE_ITEM_OTO.EXTERNAL_CAR_MODEL_ATTRIBUTE_ID,
				fpcTechnicalDataMetadata.fpcTechnicalDataId);
		fieldProjectionMap.put(
				BCcgTOMetadata.EXTSYS_FPC_EXTERNAL_FPC_CAR_MODEL_ATTRIBUTE_ITEM_OTO.CAR_LINE_CODE,
				fpcVehicleMetadata.modelCode);
		fieldProjectionMap.put(
				BCcgTOMetadata.EXTSYS_FPC_EXTERNAL_FPC_CAR_MODEL_ATTRIBUTE_ITEM_OTO.TECHNICAL_DATA_TYPE_CODE,
				fpcTechnicalDataMetadata.technicalDataTypeCode);
		fieldProjectionMap.put(
				BCcgTOMetadata.EXTSYS_FPC_EXTERNAL_FPC_CAR_MODEL_ATTRIBUTE_ITEM_OTO.ATTRIBUTE_CODE,
				fpcTechnicalDataMetadata.technicalDataCode);
		fieldProjectionMap.put(
				BCcgTOMetadata.EXTSYS_FPC_EXTERNAL_FPC_CAR_MODEL_ATTRIBUTE_ITEM_OTO.ATTRIBUTE_NAME,
				fpcTechnicalDataMetadata.technicalDataDescription);

		List<BCiExternalFpcCarModelAttributeItemOTO> list = findAll(
				query.select(new BCcBeanTransformer<>(
						BCcgdExternalFpcCarModelAttributeItemOTO.class,
						fieldProjectionMap)));

		return list;
	}

	@Override
	public List<BCiExternalFpcCommercialCarModelItemOTO> getExternalFpcCommercialCarModelItemList(
			BCcDataId aFpcMarketMandantId,
			BCcDataId aMarketMandantId,
			String aVehicleTypeCode,
			Collection<BCcDataId> aExternalSystemLogIdCollection,
			Boolean aIncludeNotExistingCommercialCarModels) {

		BCcgFpcCommercialModelEOMetadata metadata = BCcgFpcCommercialModelEOMetadata.fpcCommercialModel;
		HibernateQuery<BCiExternalFpcCommercialCarModelItemOTO> query = createDetachedQueryFrom(metadata);

		if (aFpcMarketMandantId != null) {
			query.where(metadata.marketMandant.marketMandantId.eq(aFpcMarketMandantId));
		}
		if (aVehicleTypeCode != null) {
			query.where(metadata.vehicleTypeCode.eq(aVehicleTypeCode));
		}

		BCcgFpcVehicleEOMetadata fpcVehicleMetadata = BCcgFpcVehicleEOMetadata.fpcVehicle;
		query.leftJoin(fpcVehicleMetadata).on(metadata.commercialModelCode.eq(fpcVehicleMetadata.commercialModelCode).and(metadata.marketMandant.eq(
				fpcVehicleMetadata.marketMandant)));

		appendExternalDataChangedDataCondition(
				query,
				aIncludeNotExistingCommercialCarModels,
				() -> {
					BCcgExternalCommercialCarModelEOMetadata externalCommercialCarModelMetadata = BCcgExternalCommercialCarModelEOMetadata.externalCommercialCarModel;
					HibernateQuery<Object> subQuery = createDetachedQueryFrom(externalCommercialCarModelMetadata);
					subQuery.where(metadata.commercialModelCode.eq(externalCommercialCarModelMetadata.commercialCarModelCode));
					subQuery.where(fpcVehicleMetadata.modelCode.eq(externalCommercialCarModelMetadata.externalCarLine.carLineCode));

					if (aMarketMandantId != null) {
						subQuery.where(externalCommercialCarModelMetadata.externalCarLine.marketMandant.marketMandantId.eq(aMarketMandantId));
					}
					else {
						subQuery.where(metadata.marketMandant.eq(externalCommercialCarModelMetadata.externalCarLine.marketMandant));
					}

					return subQuery;
				},
				aExternalSystemLogIdCollection,
				metadata.lastExternalSystemLog);

		BCcgExternalCarLineEOMetadata externalCarLineMetadata = BCcgExternalCarLineEOMetadata.externalCarLine;

		query.join(externalCarLineMetadata).on(createMarketMandantPredicate(
				fpcVehicleMetadata.modelCode.eq(externalCarLineMetadata.carLineCode),
				metadata.marketMandant,
				externalCarLineMetadata.marketMandant,
				aFpcMarketMandantId,
				aMarketMandantId));

		query.groupBy(
				metadata.marketMandant,
				externalCarLineMetadata,
				fpcVehicleMetadata.modelCode,
				metadata.commercialModelCode,
				metadata.commercialModelsCodeDescription);

		Map<String, Expression<?>> fieldProjectionMap = new HashMap<>();

		fieldProjectionMap.put(
				BCcgTOMetadata.EXTSYS_FPC_EXTERNAL_FPC_COMMERCIAL_CAR_MODEL_ITEM_OTO.EXTERNAL_CAR_LINE_ID,
				externalCarLineMetadata.externalCarLineId);
		fieldProjectionMap.put(
				BCcgTOMetadata.EXTSYS_FPC_EXTERNAL_FPC_COMMERCIAL_CAR_MODEL_ITEM_OTO.COMMERCIAL_CAR_MODEL_CODE,
				metadata.commercialModelCode);
		fieldProjectionMap.put(
				BCcgTOMetadata.EXTSYS_FPC_EXTERNAL_FPC_COMMERCIAL_CAR_MODEL_ITEM_OTO.COMMERCIAL_CAR_MODEL_NAME,
				metadata.commercialModelsCodeDescription);

		List<BCiExternalFpcCommercialCarModelItemOTO> list = findAll(
				query.select(new BCcBeanTransformer<>(
						BCcgdExternalFpcCommercialCarModelItemOTO.class,
						fieldProjectionMap)));
		return list;
	}

	@Override
	public List<BCiExternalFpcCommercialCarModelVersionItemOTO> getExternalFpcCommercialCarModelVersionItemList(
			BCcDataId aFpcMarketMandantId,
			BCcDataId aMarketMandantId, String aVehicleTypeCode, Collection<BCcDataId> aExternalSystemLogIdCollection,
			Boolean aIncludeNotExistingCommercialCarModelVersions) {

		BCcgFpcCommercialVersionEOMetadata metadata = BCcgFpcCommercialVersionEOMetadata.fpcCommercialVersion;
		HibernateQuery<BCiExternalFpcCommercialCarModelItemOTO> query = createDetachedQueryFrom(metadata);

		if (aFpcMarketMandantId != null) {
			query.where(metadata.marketMandant.marketMandantId.eq(aFpcMarketMandantId));
		}

		BCcgFpcCommercialModelEOMetadata fpcCommercialModel = BCcgFpcCommercialModelEOMetadata.fpcCommercialModel;
		query.leftJoin(fpcCommercialModel).on(metadata.marketMandant.eq(fpcCommercialModel.marketMandant).and(metadata.commercialModelCode.eq(
				fpcCommercialModel.commercialModelCode)));

		if (aVehicleTypeCode != null) {
			query.where(fpcCommercialModel.vehicleTypeCode.eq(aVehicleTypeCode));
		}

		BCcgFpcVehicleEOMetadata fpcVehicleMetadata = BCcgFpcVehicleEOMetadata.fpcVehicle;
		query.leftJoin(fpcVehicleMetadata).on(metadata.commercialModelCode.eq(fpcVehicleMetadata.commercialModelCode).and(metadata.marketMandant.eq(
				fpcVehicleMetadata.marketMandant)));

		appendExternalDataChangedDataCondition(
				query,
				aIncludeNotExistingCommercialCarModelVersions,
				() -> {
					BCcgExternalCommercialCarModelVersionEOMetadata externalCommercialCarModelVersionMetadata = BCcgExternalCommercialCarModelVersionEOMetadata.externalCommercialCarModelVersion;

					HibernateQuery<Object> subQuery = createDetachedQueryFrom(externalCommercialCarModelVersionMetadata);
					subQuery.where(metadata.commercialVersionCode.eq(externalCommercialCarModelVersionMetadata.commercialCarModelVersionCode));
					subQuery.where(fpcVehicleMetadata.modelCode.eq(externalCommercialCarModelVersionMetadata.externalCarLine.carLineCode));
					subQuery.where(metadata.marketMandant.eq(externalCommercialCarModelVersionMetadata.externalCarLine.marketMandant));

					return subQuery;
				},
				aExternalSystemLogIdCollection,
				metadata.lastExternalSystemLog);

		BCcgExternalCarLineEOMetadata externalCarLineMetadata = BCcgExternalCarLineEOMetadata.externalCarLine;
		query.leftJoin(externalCarLineMetadata).on(createMarketMandantPredicate(
				fpcVehicleMetadata.modelCode.eq(externalCarLineMetadata.carLineCode),
				metadata.marketMandant,
				externalCarLineMetadata.marketMandant,
				aFpcMarketMandantId,
				aMarketMandantId));

		query.groupBy(
				metadata.marketMandant,
				externalCarLineMetadata,
				fpcVehicleMetadata.modelCode,
				metadata.commercialVersionCode,
				metadata.commercialVersionDescription);

		Map<String, Expression<?>> fieldProjectionMap = new HashMap<>();

		fieldProjectionMap.put(
				BCcgTOMetadata.EXTSYS_FPC_EXTERNAL_FPC_COMMERCIAL_CAR_MODEL_VERSION_ITEM_OTO.EXTERNAL_CAR_LINE_ID,
				externalCarLineMetadata.externalCarLineId);
		fieldProjectionMap.put(
				BCcgTOMetadata.EXTSYS_FPC_EXTERNAL_FPC_COMMERCIAL_CAR_MODEL_VERSION_ITEM_OTO.COMMERCIAL_CAR_MODEL_VERSION_CODE,
				metadata.commercialVersionCode);
		fieldProjectionMap.put(
				BCcgTOMetadata.EXTSYS_FPC_EXTERNAL_FPC_COMMERCIAL_CAR_MODEL_VERSION_ITEM_OTO.COMMERCIAL_CAR_MODEL_VERSION_NAME,
				metadata.commercialVersionDescription);

		List<BCiExternalFpcCommercialCarModelVersionItemOTO> list = findAll(
				query.select(new BCcBeanTransformer<>(
						BCcgdExternalFpcCommercialCarModelVersionItemOTO.class,
						fieldProjectionMap)));
		return list;

	}

	@Override
	public List<BCiExternalFpcLogisticCarModelVersionItemOTO> getExternalFpcLogisticCarModelVersionItemList(
			BCcDataId aFpcMarketMandantId,
			BCcDataId aMarketMandantId, String aVehicleTypeCode, Boolean aExternalLogisticCarModelVersionExists) {

		BCcgFpcVehicleEOMetadata metadata = BCcgFpcVehicleEOMetadata.fpcVehicle;
		HibernateQuery<Object> query = createDetachedQueryFrom(metadata);

		if (aFpcMarketMandantId != null) {
			query.where(metadata.marketMandant.marketMandantId.eq(aFpcMarketMandantId));
		}
		if (aVehicleTypeCode != null) {
			query.where(metadata.vehicleTypeCode.eq(aVehicleTypeCode));
		}

		if (aExternalLogisticCarModelVersionExists != null) {

			BCcgExternalLogisticCarModelVersionEOMetadata externalLogisticCarModelVersionMetadata = BCcgExternalLogisticCarModelVersionEOMetadata.externalLogisticCarModelVersion;
			HibernateQuery<Object> subQuery = createDetachedQueryFrom(externalLogisticCarModelVersionMetadata);

			subQuery.where(metadata.modelCode.eq(externalLogisticCarModelVersionMetadata.externalCarLine.carLineCode));
			appendMarketMandantSubQueryCondition(
					subQuery,
					metadata,
					externalLogisticCarModelVersionMetadata.externalCarLine.marketMandant,
					aFpcMarketMandantId,
					aMarketMandantId);
			subQuery.where(metadata.versionCode.eq(externalLogisticCarModelVersionMetadata.logisticCarModelVersionCode));

			if (aExternalLogisticCarModelVersionExists) {
				query.where(subQuery.exists());
			}
			else {
				query.where(subQuery.notExists());
			}
		}

		BCcgExternalCarLineEOMetadata externalCarLineMetadata = BCcgExternalCarLineEOMetadata.externalCarLine;
		query.join(externalCarLineMetadata).on(createMarketMandantPredicate(metadata.modelCode.eq(externalCarLineMetadata.carLineCode),
				metadata.marketMandant, externalCarLineMetadata.marketMandant, aFpcMarketMandantId, aMarketMandantId));

		query.groupBy(metadata.marketMandant, externalCarLineMetadata, metadata.modelCode, metadata.versionCode);

		Map<String, Expression<?>> fieldProjectionMap = new HashMap<>();

		fieldProjectionMap.put(
				BCcgTOMetadata.EXTSYS_FPC_EXTERNAL_FPC_LOGISTIC_CAR_MODEL_VERSION_ITEM_OTO.EXTERNAL_CAR_LINE_ID,
				externalCarLineMetadata.externalCarLineId);
		fieldProjectionMap.put(
				BCcgTOMetadata.EXTSYS_FPC_EXTERNAL_FPC_LOGISTIC_CAR_MODEL_VERSION_ITEM_OTO.LOGISTIC_CAR_MODEL_VERSION_CODE,
				metadata.versionCode);

		List<BCiExternalFpcLogisticCarModelVersionItemOTO> list = findAll(
				query.select(new BCcBeanTransformer<>(
						BCcgdExternalFpcLogisticCarModelVersionItemOTO.class,
						fieldProjectionMap)));
		return list;
	}

	@Override
	public List<BCiExternalFpcCarModelSerieItemOTO> getExternalFpcCarModelSerieItemList(
			BCcDataId aFpcMarketMandantId, BCcDataId aMarketMandantId, String aVehicleTypeCode, Boolean aExternalCarModelSerieExists) {

		BCcgFpcVehicleEOMetadata metadata = BCcgFpcVehicleEOMetadata.fpcVehicle;
		HibernateQuery<Object> query = createDetachedQueryFrom(metadata);

		if (aFpcMarketMandantId != null) {
			query.where(metadata.marketMandant.marketMandantId.eq(aFpcMarketMandantId));
		}
		if (aVehicleTypeCode != null) {
			query.where(metadata.vehicleTypeCode.eq(aVehicleTypeCode));
		}

		if (aExternalCarModelSerieExists != null) {

			BCcgExternalCarModelSerieEOMetadata externalCarModelSerieMetadata = BCcgExternalCarModelSerieEOMetadata.externalCarModelSerie;
			HibernateQuery<Object> subQuery = createDetachedQueryFrom(externalCarModelSerieMetadata);

			subQuery.where(metadata.modelCode.eq(externalCarModelSerieMetadata.externalCarLine.carLineCode));
			subQuery.where(metadata.serieCode.eq(externalCarModelSerieMetadata.carModelSerieCode));
			appendMarketMandantSubQueryCondition(
					subQuery,
					metadata,
					externalCarModelSerieMetadata.externalCarLine.marketMandant,
					aFpcMarketMandantId,
					aMarketMandantId);

			if (aExternalCarModelSerieExists) {
				query.where(subQuery.exists());
			}
			else {
				query.where(subQuery.notExists());
			}
		}

		BCcgExternalCarLineEOMetadata externalCarLineMetadata = BCcgExternalCarLineEOMetadata.externalCarLine;
		query.join(externalCarLineMetadata).on(createMarketMandantPredicate(
				metadata.modelCode.eq(externalCarLineMetadata.carLineCode),
				metadata.marketMandant,
				externalCarLineMetadata.marketMandant,
				aFpcMarketMandantId,
				aMarketMandantId));

		query.groupBy(metadata.marketMandant, externalCarLineMetadata, metadata.modelCode, metadata.serieCode);

		Map<String, Expression<?>> fieldProjectionMap = new HashMap<>();

		fieldProjectionMap.put(
				BCcgTOMetadata.EXTSYS_FPC_EXTERNAL_FPC_CAR_MODEL_SERIE_ITEM_OTO.EXTERNAL_CAR_LINE_ID,
				externalCarLineMetadata.externalCarLineId);
		fieldProjectionMap.put(
				BCcgTOMetadata.EXTSYS_FPC_EXTERNAL_FPC_CAR_MODEL_SERIE_ITEM_OTO.CAR_MODEL_SERIE_CODE,
				metadata.serieCode);

		List<BCiExternalFpcCarModelSerieItemOTO> list = findAll(
				query.select(new BCcBeanTransformer<>(
						BCcgdExternalFpcCarModelSerieItemOTO.class,
						fieldProjectionMap)));
		return list;
	}

	@Override
	public List<BCiExternalFpcCarModelSpecialSerieItemOTO> getExternalFpcCarModelSpecialSerieItemList(
			BCcDataId aFpcMarketMandantId,
			BCcDataId aMarketMandantId,
			String aVehicleTypeCode,
			Boolean aExternalCarModelSpecialSerieExists) {

		BCcgFpcVehicleEOMetadata metadata = BCcgFpcVehicleEOMetadata.fpcVehicle;
		HibernateQuery<Object> query = createDetachedQueryFrom(metadata);

		if (aFpcMarketMandantId != null) {
			query.where(metadata.marketMandant.marketMandantId.eq(aFpcMarketMandantId));
		}
		if (aVehicleTypeCode != null) {
			query.where(metadata.vehicleTypeCode.eq(aVehicleTypeCode));
		}

		if (aExternalCarModelSpecialSerieExists != null) {

			BCcgExternalCarModelSpecialSerieEOMetadata externalCarModelSpecialSerieMetadata = BCcgExternalCarModelSpecialSerieEOMetadata.externalCarModelSpecialSerie;
			HibernateQuery<Object> subQuery = createDetachedQueryFrom(externalCarModelSpecialSerieMetadata);

			appendMarketMandantSubQueryCondition(
					subQuery,
					metadata,
					externalCarModelSpecialSerieMetadata.externalCarLine.marketMandant,
					aFpcMarketMandantId,
					aMarketMandantId);
			subQuery.where(metadata.modelCode.eq(externalCarModelSpecialSerieMetadata.externalCarLine.carLineCode));
			subQuery.where(metadata.specialSerieCode.eq(externalCarModelSpecialSerieMetadata.carModelSpecialSerieCode));

			if (aExternalCarModelSpecialSerieExists) {
				query.where(subQuery.exists());
			}
			else {
				query.where(subQuery.notExists());
			}
		}

		BCcgExternalCarLineEOMetadata externalCarLineMetadata = BCcgExternalCarLineEOMetadata.externalCarLine;
		query.join(externalCarLineMetadata).on(createMarketMandantPredicate(
				metadata.modelCode.eq(externalCarLineMetadata.carLineCode),
				metadata.marketMandant,
				externalCarLineMetadata.marketMandant,
				aFpcMarketMandantId,
				aMarketMandantId));

		query.groupBy(metadata.marketMandant, externalCarLineMetadata, metadata.modelCode, metadata.specialSerieCode);

		Map<String, Expression<?>> fieldProjectionMap = new HashMap<>();

		fieldProjectionMap.put(
				BCcgTOMetadata.EXTSYS_FPC_EXTERNAL_FPC_CAR_MODEL_SPECIAL_SERIE_ITEM_OTO.EXTERNAL_CAR_LINE_ID,
				externalCarLineMetadata.externalCarLineId);
		fieldProjectionMap.put(
				BCcgTOMetadata.EXTSYS_FPC_EXTERNAL_FPC_CAR_MODEL_SPECIAL_SERIE_ITEM_OTO.CAR_MODEL_SPECIAL_SERIE_CODE,
				metadata.specialSerieCode);

		List<BCiExternalFpcCarModelSpecialSerieItemOTO> list = findAll(
				query.select(new BCcBeanTransformer<>(
						BCcgdExternalFpcCarModelSpecialSerieItemOTO.class,
						fieldProjectionMap)));
		return list;
	}

	@Override
	public List<BCiExternalFpcCarModelOptionCategoryItemOTO> getExternalFpcCarModelOptionCategoryItemList(
			BCcDataId aFpcMarketId,
			BCcDataId aMarketMandantId,
			Collection<BCcDataId> aExternalSystemLogIdCollection,
			Boolean aIncludeNotExistingOptionCategories) {

		BCcgFpcOptionalCategoryEOMetadata metadata = BCcgFpcOptionalCategoryEOMetadata.fpcOptionalCategory;
		HibernateQuery<BCiExternalFpcCarModelOptionCategoryItemOTO> query = createDetachedQueryFrom(metadata);

		if (aFpcMarketId != null) {
			query.where(metadata.market.marketId.eq(aFpcMarketId));
		}

		appendExternalDataChangedDataCondition(
				query,
				aIncludeNotExistingOptionCategories,
				() -> {

					BCcgExternalCarModelOptionCategoryEOMetadata externalCarModelOptionCategoryMetadata = BCcgExternalCarModelOptionCategoryEOMetadata.externalCarModelOptionCategory;
					HibernateQuery<Object> subQuery = createDetachedQueryFrom(externalCarModelOptionCategoryMetadata);

					subQuery.where(externalCarModelOptionCategoryMetadata.carModelOptionCategoryCode.eq(metadata.optionalCategoryCode));
					if (aMarketMandantId != null) {
						subQuery.where(externalCarModelOptionCategoryMetadata.marketMandant.marketMandantId.eq(aMarketMandantId));
					}
					else {
						subQuery.where(externalCarModelOptionCategoryMetadata.marketMandant.market.eq(metadata.market));
					}
					return subQuery;
				},
				aExternalSystemLogIdCollection,
				metadata.lastExternalSystemLog);

		Map<String, Expression<?>> fieldProjectionMap = new HashMap<>();

		fieldProjectionMap.put(
				BCcgTOMetadata.EXTSYS_FPC_EXTERNAL_FPC_CAR_MODEL_OPTION_CATEGORY_ITEM_OTO.CAR_MODEL_OPTION_CATEGORY_CODE,
				metadata.optionalCategoryCode);
		fieldProjectionMap.put(
				BCcgTOMetadata.EXTSYS_FPC_EXTERNAL_FPC_CAR_MODEL_OPTION_CATEGORY_ITEM_OTO.CAR_MODEL_OPTION_CATEGORY_NAME,
				metadata.optionalCategoryDescription);

		List<BCiExternalFpcCarModelOptionCategoryItemOTO> list = findAll(
				query.select(new BCcBeanTransformer<>(
						BCcgdExternalFpcCarModelOptionCategoryItemOTO.class,
						fieldProjectionMap)));
		return list;
	}

	@Override
	public List<BCiExternalFpcCarModelOptionItemOTO> getExternalFpcCarModelOptionItemList(
			BCcDataId aFpcMarketMandantId,
			BCcDataId aMarketMandantId,
			Boolean aGrids,
			Boolean aMandatory,
			Boolean aPriceExists,
			Collection<BCcDataId> aExternalSystemLogIdCollection,
			Boolean aIncludeNotExistingOptions) {

		BCcgFpcVehicleOptEOMetadata metadata = BCcgFpcVehicleOptEOMetadata.fpcVehicleOpt;
		HibernateQuery<Object> query = createDetachedQueryFrom(metadata);

		if (aFpcMarketMandantId != null) {
			query.where(metadata.marketMandant.marketMandantId.eq(aFpcMarketMandantId));
		}

		if (aGrids != null) {
			query.where(metadata.grids.eq(aGrids));
		}
		if (aMandatory != null) {
			query.where(metadata.mandatory.eq(aMandatory));
		}
		if (aPriceExists != null) {
			BCcgFpcVehicleOptPriceEOMetadata fpcVehicleOptPriceMetadata = BCcgFpcVehicleOptPriceEOMetadata.fpcVehicleOptPrice;
			HibernateQuery<Object> subQuery = createDetachedQueryFrom(fpcVehicleOptPriceMetadata);

			subQuery.where(fpcVehicleOptPriceMetadata.marketMandant.eq(metadata.marketMandant).and(fpcVehicleOptPriceMetadata.bmvsCode.eq(metadata.bmvsCode)).and(
					fpcVehicleOptPriceMetadata.optionalCode.eq(metadata.optionalCode)));
			subQuery.where(fpcVehicleOptPriceMetadata.basePrice.isNotNull().and(fpcVehicleOptPriceMetadata.basePrice.gt(0)));

			if (aPriceExists) {
				query.where(subQuery.exists());
			}
			else {
				query.where(subQuery.notExists());
			}
		}

		BCcgFpcOptionalCategoryEOMetadata fpcOptionalCategoryMetadata = BCcgFpcOptionalCategoryEOMetadata.fpcOptionalCategory;
		query.leftJoin(fpcOptionalCategoryMetadata).on(metadata.marketMandant.market.eq(fpcOptionalCategoryMetadata.market).and(metadata.optionalCategoriesCode.eq(
				fpcOptionalCategoryMetadata.optionalCategoryCode)));

		BCcgFpcOptLinkedExteriorColorEOMetadata fpcOptLinkedExteriorColorMetadata = BCcgFpcOptLinkedExteriorColorEOMetadata.fpcOptLinkedExteriorColor;
		query.leftJoin(fpcOptLinkedExteriorColorMetadata)
				.on(fpcOptLinkedExteriorColorMetadata.marketMandant.eq(metadata.marketMandant)
						.and(fpcOptLinkedExteriorColorMetadata.bmvsCode.eq(metadata.bmvsCode)
								.and(fpcOptLinkedExteriorColorMetadata.optionalLinkedCode.eq(metadata.optionalCode)))
						.and(metadata.optionalCategoriesCode.eq(BCsCommonDaoConsts.FPC_OPTION_COLOR_CODE)));

		BCcgFpcVehicleExteriorColorCodeEOMetadata fpcVehicleExteriorColorCodeMetadata = BCcgFpcVehicleExteriorColorCodeEOMetadata.fpcVehicleExteriorColorCode;
		query.leftJoin(fpcVehicleExteriorColorCodeMetadata).on(fpcVehicleExteriorColorCodeMetadata.marketMandant.eq(
						fpcOptLinkedExteriorColorMetadata.marketMandant).and(fpcVehicleExteriorColorCodeMetadata.bmvsCode.eq(
						fpcOptLinkedExteriorColorMetadata.bmvsCode))
				.and(fpcVehicleExteriorColorCodeMetadata.exteriorColorCode.eq(fpcOptLinkedExteriorColorMetadata.exteriorColorCode)));

		BCcgFpcExternalColorTypeEOMetadata fpcExternalColorTypeMetadata = BCcgFpcExternalColorTypeEOMetadata.fpcExternalColorType;
		query.leftJoin(fpcExternalColorTypeMetadata).on(fpcExternalColorTypeMetadata.market.eq(metadata.marketMandant.market).and(
				fpcExternalColorTypeMetadata.codeTypeExtColor.eq(fpcVehicleExteriorColorCodeMetadata.colorTypeCode)));

		appendExternalDataChangedDataCondition(
				query,
				aIncludeNotExistingOptions,
				() -> {
					BCcgExternalCarModelOptionEOMetadata externalCarModelOptionMetadata = BCcgExternalCarModelOptionEOMetadata.externalCarModelOption;
					HibernateQuery<Object> subQuery = createDetachedQueryFrom(externalCarModelOptionMetadata);

					if (aMarketMandantId != null) {
						subQuery.where(externalCarModelOptionMetadata.marketMandant.marketMandantId.eq(aMarketMandantId));
					}
					else {
						subQuery.where(externalCarModelOptionMetadata.marketMandant.eq(metadata.marketMandant));
					}
					subQuery.where(externalCarModelOptionMetadata.carModelOptionCode.eq(metadata.optionalCode));
					return subQuery;
				},
				aExternalSystemLogIdCollection,
				metadata.lastExternalSystemLog,
				fpcOptLinkedExteriorColorMetadata.lastExternalSystemLog,
				fpcVehicleExteriorColorCodeMetadata.lastExternalSystemLog,
				fpcExternalColorTypeMetadata.lastExternalSystemLog,
				fpcOptionalCategoryMetadata.lastExternalSystemLog);

		BCcgExternalCarModelOptionCategoryEOMetadata externalCarModelOptionCategoryMetadata = BCcgExternalCarModelOptionCategoryEOMetadata.externalCarModelOptionCategory;

		Predicate externalCarModelOptionCategoryMarketMandantCondition;
		if (aMarketMandantId != null) {
			externalCarModelOptionCategoryMarketMandantCondition = externalCarModelOptionCategoryMetadata.marketMandant.marketMandantId.eq(
					aMarketMandantId);
		}
		else {
			externalCarModelOptionCategoryMarketMandantCondition = externalCarModelOptionCategoryMetadata.marketMandant.eq(metadata.marketMandant);
		}

		query.leftJoin(externalCarModelOptionCategoryMetadata).on(metadata.optionalCategoriesCode.eq(externalCarModelOptionCategoryMetadata.carModelOptionCategoryCode).and(
				externalCarModelOptionCategoryMarketMandantCondition));
		if (Boolean.TRUE.equals(aIncludeNotExistingOptions)) {
			query.where(externalCarModelOptionCategoryMetadata.carModelOptionCategoryCode.isNotNull());
		}

		query.groupBy(
				metadata.marketMandant,
				metadata.optionalCode,
				metadata.optionalDescription,
				metadata.optionalCategoriesCode,
				externalCarModelOptionCategoryMetadata,
				fpcExternalColorTypeMetadata.descriptionTypeExtColor);

		Map<String, Expression<?>> fieldProjectionMap = new HashMap<>();

		fieldProjectionMap.put(
				BCcgTOMetadata.EXTSYS_FPC_EXTERNAL_FPC_CAR_MODEL_OPTION_ITEM_OTO.CAR_MODEL_OPTION_CODE,
				metadata.optionalCode);
		fieldProjectionMap.put(
				BCcgTOMetadata.EXTSYS_FPC_EXTERNAL_FPC_CAR_MODEL_OPTION_ITEM_OTO.CAR_MODEL_OPTION_NAME,
				metadata.optionalDescription);
		fieldProjectionMap.put(
				BCcgTOMetadata.EXTSYS_FPC_EXTERNAL_FPC_CAR_MODEL_OPTION_ITEM_OTO.EXTERNAL_OPTION_CATEGORY_ID,
				externalCarModelOptionCategoryMetadata.externalCarModelOptionCategoryId);
		fieldProjectionMap.put(
				BCcgTOMetadata.EXTSYS_FPC_EXTERNAL_FPC_CAR_MODEL_OPTION_ITEM_OTO.OPTIONAL_CATEGORY_CODE,
				metadata.optionalCategoriesCode);
		fieldProjectionMap.put(
				BCcgTOMetadata.EXTSYS_FPC_EXTERNAL_FPC_CAR_MODEL_OPTION_ITEM_OTO.DESCRIPTION_TYPE_EXT_COLOR,
				fpcExternalColorTypeMetadata.descriptionTypeExtColor);

		List<BCiExternalFpcCarModelOptionItemOTO> list = findAll(
				query.select(new BCcBeanTransformer<>(
						BCcgdExternalFpcCarModelOptionItemOTO.class,
						fieldProjectionMap)));
		return list;
	}

	@Override
	public List<BCiExternalFpcCarModelVersionOptionOTO> getExternalFpcCarModelVersionOptionItemList(
			BCcDataId aFpcMarketMandantId, BCcDataId aMarketMandantId,
			Collection<BCcDataId> aExternalSystemLogIdCollection,
			Boolean aIncludeNotExistingVersionOptions) {

		BCcgFpcVehicleOptEOMetadata metadata = BCcgFpcVehicleOptEOMetadata.fpcVehicleOpt;
		HibernateQuery<Object> query = createDetachedQueryFrom(metadata);

		if (aFpcMarketMandantId != null) {
			query.where(metadata.marketMandant.marketMandantId.eq(aFpcMarketMandantId));
		}

		BCcgFpcVehicleOptPriceEOMetadata fpcVehicleOptPriceMetadata = BCcgFpcVehicleOptPriceEOMetadata.fpcVehicleOptPrice;

		query.leftJoin(fpcVehicleOptPriceMetadata).on(fpcVehicleOptPriceMetadata.marketMandant.eq(metadata.marketMandant)
				.and(fpcVehicleOptPriceMetadata.bmvsCode.eq(metadata.bmvsCode))
				.and(fpcVehicleOptPriceMetadata.optionalCode.eq(metadata.optionalCode)));

		BCcgExternalCarModelOptionEOMetadata externalCarModelOptionMetadata = BCcgExternalCarModelOptionEOMetadata.externalCarModelOption;
		query.join(externalCarModelOptionMetadata).on(createMarketMandantPredicate(
				externalCarModelOptionMetadata.carModelOptionCode.eq(metadata.optionalCode),
				metadata.marketMandant,
				externalCarModelOptionMetadata.marketMandant,
				aFpcMarketMandantId,
				aMarketMandantId));

		BCcgExternalCarModelVersionEOMetadata externalCarModelVersionMetadata = BCcgExternalCarModelVersionEOMetadata.externalCarModelVersion;
		query.join(externalCarModelVersionMetadata).on(createMarketMandantPredicate(
				externalCarModelVersionMetadata.carModelVersionCode.eq(metadata.bmvsCode),
				metadata.marketMandant,
				externalCarModelVersionMetadata.marketMandant,
				aFpcMarketMandantId,
				aMarketMandantId));

		appendExternalDataChangedDataCondition(
				query,
				aIncludeNotExistingVersionOptions,
				() -> {
					BCcgExternalCarModelVersionOptionEOMetadata externalCarModelVersionOptionMetadata = BCcgExternalCarModelVersionOptionEOMetadata.externalCarModelVersionOption;
					HibernateQuery<Object> subQuery = createDetachedQueryFrom(externalCarModelVersionOptionMetadata);

					subQuery.where(externalCarModelVersionOptionMetadata.externalCarModelVersion.eq(externalCarModelVersionMetadata));
					subQuery.where(externalCarModelVersionOptionMetadata.externalCarModelOption.eq(externalCarModelOptionMetadata));
					return subQuery;
				},
				aExternalSystemLogIdCollection,
				metadata.lastExternalSystemLog,
				fpcVehicleOptPriceMetadata.lastExternalSystemLog);

		query.groupBy(metadata, externalCarModelOptionMetadata, externalCarModelVersionMetadata);

		Map<String, Expression<?>> fieldProjectionMap = new HashMap<>();

		fieldProjectionMap.put(
				BCcgTOMetadata.EXTSYS_FPC_EXTERNAL_FPC_CAR_MODEL_VERSION_OPTION_OTO.EXTERNAL_CAR_MODEL_VERSION_ID,
				externalCarModelVersionMetadata.externalCarModelVersionId);
		fieldProjectionMap.put(
				BCcgTOMetadata.EXTSYS_FPC_EXTERNAL_FPC_CAR_MODEL_VERSION_OPTION_OTO.EXTERNAL_CAR_MODEL_OPTION_ID,
				externalCarModelOptionMetadata.externalCarModelOptionId);
		fieldProjectionMap.put(
				BCcgTOMetadata.EXTSYS_FPC_EXTERNAL_FPC_CAR_MODEL_VERSION_OPTION_OTO.MINIMAL_PRICE,
				fpcVehicleOptPriceMetadata.basePrice.min());
		fieldProjectionMap.put(
				BCcgTOMetadata.EXTSYS_FPC_EXTERNAL_FPC_CAR_MODEL_VERSION_OPTION_OTO.MAXIMAL_PRICE,
				fpcVehicleOptPriceMetadata.basePrice.max());
		fieldProjectionMap.put(
				BCcgTOMetadata.EXTSYS_FPC_EXTERNAL_FPC_CAR_MODEL_VERSION_OPTION_OTO.START_DATE_ORDER,
				metadata.startDateOrder);
		fieldProjectionMap.put(
				BCcgTOMetadata.EXTSYS_FPC_EXTERNAL_FPC_CAR_MODEL_VERSION_OPTION_OTO.END_DATE_ORDER,
				metadata.endDateOrder);
		fieldProjectionMap.put(
				BCcgTOMetadata.EXTSYS_FPC_EXTERNAL_FPC_CAR_MODEL_VERSION_OPTION_OTO.START_DATE_SALES,
				metadata.startDateSales);
		fieldProjectionMap.put(
				BCcgTOMetadata.EXTSYS_FPC_EXTERNAL_FPC_CAR_MODEL_VERSION_OPTION_OTO.END_DATE_SALES,
				metadata.endDateSales);

		List<BCiExternalFpcCarModelVersionOptionOTO> list = findAll(
				query.select(new BCcBeanTransformer<>(
						BCcgdExternalFpcCarModelVersionOptionOTO.class,
						fieldProjectionMap)));

		return list;
	}

	private void appendExternalDataChangedDataCondition(
			HibernateQuery<?> aMainQuery,
			Boolean aIncludeNotExistingRecords,
			Supplier<HibernateQuery<?>> aExistenceQuery,
			Collection<BCcDataId> aExternalSystemLogIdCollection,
			BCcgExternalSystemLogEOMetadata... aExternalSystemLogEOMetadataArray) {

		if (aExternalSystemLogIdCollection != null) {
			BooleanBuilder booleanBuilder = new BooleanBuilder();
			if (aExternalSystemLogEOMetadataArray != null) {
				int i = 1;
				for (BCcgExternalSystemLogEOMetadata externalSystemLogEOMetadata : aExternalSystemLogEOMetadataArray) {
					BCcgExternalSystemLogEOMetadata externalSystemLogMetadata = new BCcgExternalSystemLogEOMetadata("l" + i++);
					aMainQuery.leftJoin(externalSystemLogEOMetadata, externalSystemLogMetadata);

					booleanBuilder.or(externalSystemLogMetadata.externalSystemLogId.in(aExternalSystemLogIdCollection, false));
				}
			}

			if (Boolean.TRUE.equals(aIncludeNotExistingRecords)) {
				HibernateQuery<?> subQuery = aExistenceQuery.get();
				booleanBuilder.or(subQuery.notExists());
			}
			aMainQuery.where(booleanBuilder);
		}
		else if (aIncludeNotExistingRecords != null) {
			throw new IllegalArgumentException("Parameter aIncludeNotExistingRecords can be used only with external logs ");
		}

	}

}
