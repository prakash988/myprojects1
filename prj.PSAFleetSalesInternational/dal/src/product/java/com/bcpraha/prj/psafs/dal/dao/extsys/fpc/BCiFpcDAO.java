package com.bcpraha.prj.psafs.dal.dao.extsys.fpc;

import java.util.Collection;
import java.util.List;

import com.bcpraha.common.common.datamng.BCcDataId;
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
import com.bcpraha.prj.psafs.dal.dao.common.BCiCommonDAO;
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

/**
 * <p>
 * Title: {@link BCiFpcDAO}
 * </p>
 * <p>
 * Description: Fpc DAO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 16.01.2023 12:56
 */
public interface BCiFpcDAO extends BCiCommonDAO {

	/**
	 * Finds technical data
	 *
	 * @param aMarketId market id
	 * @param aTechnicalDataTypeCode technical data type code
	 * @param aTechnicalDataCode technical data code
	 * @return technical data
	 */
	BCcFpcTechnicalDataEO findFpcTechnicalData(BCcDataId aMarketId, String aTechnicalDataTypeCode, String aTechnicalDataCode);

	/**
	 * @param aFpcTechnicalDataEO technical data
	 * @return inserted EO
	 */
	BCcFpcTechnicalDataEO insertFpcTechnicalData(BCcFpcTechnicalDataEO aFpcTechnicalDataEO);

	/**
	 * @param aMarketId market id
	 * @param aVehicleTypeCode vehicle type code vehicle type code
	 * @return vehicle type
	 */
	BCcFpcVehicleTypeEO findFpcVehicleType(BCcDataId aMarketId, String aVehicleTypeCode);

	/**
	 * @param aFpcVehicleTypeEO vehicle type
	 * @return vehicle type
	 */
	BCcFpcVehicleTypeEO insertFpcVehicleType(BCcFpcVehicleTypeEO aFpcVehicleTypeEO);

	/**
	 * @param aFpcMarketId market id
	 * @param aMarketMandantId market mandant id
	 * @param aExternalSystemLogIdCollection external system log id collection
	 * @param aVehicleTypeCode vehicle type code
	 * @param aIncludeNotExistingVehicleTypes included not existing vehicle types
	 * @return vehicle types
	 */
	List<BCcFpcVehicleTypeEO> getFpcVehicleTypeList(
			BCcDataId aFpcMarketId,
			BCcDataId aMarketMandantId,
			Collection<BCcDataId> aExternalSystemLogIdCollection,
			String aVehicleTypeCode, Boolean aIncludeNotExistingVehicleTypes);

	/**
	 * @param aMarketMandantId market mandant id
	 * @param aBmvssCode bmvss code
	 * @return vehicle
	 */
	BCcFpcVehicleEO findFpcVehicle(BCcDataId aMarketMandantId, String aBmvssCode);

	/**
	 * @param aFpcVehicleEO vehicle
	 * @return insert EO
	 */
	BCcFpcVehicleEO insertFpcVehicle(BCcFpcVehicleEO aFpcVehicleEO);

	/**
	 * @param aMarketMandantId market mandant id
	 * @param aCommercialModelCode commercial model code
	 * @param aCommercialVersionCode commercial model version code
	 * @return commercial version
	 */
	BCcFpcCommercialVersionEO findFpcCommercialVersion(
			BCcDataId aMarketMandantId,
			String aCommercialModelCode,
			String aCommercialVersionCode);

	/**
	 * @param aCommercialVersionEO commercial version
	 * @return inserted EO
	 */
	BCcFpcCommercialVersionEO insertFpcCommercialVersion(BCcFpcCommercialVersionEO aCommercialVersionEO);

	/**
	 * @param aMarketMandantId market mandant id
	 * @param aCommercialModelCode commercial model code
	 * @return commercial model
	 */
	BCcFpcCommercialModelEO findFpcCommercialModel(
			BCcDataId aMarketMandantId,
			String aCommercialModelCode);

	/**
	 * @param aCommercialModelEO commercial model
	 * @return inserted EO
	 */
	BCcFpcCommercialModelEO insertFpcCommercialModel(BCcFpcCommercialModelEO aCommercialModelEO);

	/**
	 * @param aMarketMandantId market mandant id
	 * @param aBmvssCode bmvss code
	 * @param aTechnicalDataTypeCode technical data type code
	 * @return vehicle technical sheet code EO
	 */
	BCcFpcVehicleTechnicalSheetCodeEO findFpcVehicleTechnicalSheetCode(
			BCcDataId aMarketMandantId,
			String aBmvssCode,
			String aTechnicalDataTypeCode);

	/**
	 * @param aFpcVehicleTechnicalSheetCodeEO vehicle technical sheet code EO
	 * @return inserted EO
	 */
	BCcFpcVehicleTechnicalSheetCodeEO insertFpcVehicleTechnicalSheetCode(BCcFpcVehicleTechnicalSheetCodeEO aFpcVehicleTechnicalSheetCodeEO);

	/**
	 * @param aMarketId market id
	 * @param aOptionalCategoryCode optional category code
	 * @return fpc optional category
	 */
	BCcFpcOptionalCategoryEO findFpcOptionalCategory(BCcDataId aMarketId, String aOptionalCategoryCode);

	/**
	 * @param aFpcOptionalCategoryEO fpc optional category
	 * @return inserted EO
	 */
	BCcFpcOptionalCategoryEO insertFpcOptionalCategory(BCcFpcOptionalCategoryEO aFpcOptionalCategoryEO);

	/**
	 * @param aMarketMandantId market mandant id
	 * @param aBmvssCode bmvss code
	 * @param aOptionalCode optional code
	 * @return fpc vehicle opt
	 */
	BCcFpcVehicleOptEO findFpcVehicleOpt(BCcDataId aMarketMandantId, String aBmvssCode, String aOptionalCode);

	/**
	 * @param aFpcVehicleOptEO fpc vehicle opt
	 * @return inserted EO
	 */
	BCcFpcVehicleOptEO insertFpcVehicleOpt(BCcFpcVehicleOptEO aFpcVehicleOptEO);

	/**
	 * @param aMarketId market id
	 * @param aCodeTypeExtColor code type ext color
	 * @return fpc external color type
	 */
	BCcFpcExternalColorTypeEO findFpcExternalColorType(BCcDataId aMarketId, String aCodeTypeExtColor);

	/**
	 * @param aFpcExternalColorTypeEO fpc external color type
	 * @return inserted EO
	 */
	BCcFpcExternalColorTypeEO insertFpcExternalColorType(BCcFpcExternalColorTypeEO aFpcExternalColorTypeEO);

	/**
	 * @param aMarketMandantId market mandant id
	 * @param aBmvssCode bmvss code
	 * @param aOptionalCode optional code
	 * @param aPriceListsCategoriesCode price lists categories code
	 * @return fpc vehicle opt price
	 */
	BCcFpcVehicleOptPriceEO findFpcVehicleOptPrice(
			BCcDataId aMarketMandantId,
			String aBmvssCode,
			String aOptionalCode,
			String aPriceListsCategoriesCode);

	/**
	 * @param aFpcVehicleOptPriceEO fpc vehicle opt price
	 * @return inserted EO
	 */
	BCcFpcVehicleOptPriceEO insertFpcVehicleOptPrice(BCcFpcVehicleOptPriceEO aFpcVehicleOptPriceEO);

	/**
	 * @param aMarketMandantId market mandant id
	 * @param aBmvssCode bmvss code
	 * @param aOptionalLinkedCode optional linked code
	 * @return fpc opt linked exterior color
	 */
	BCcFpcOptLinkedExteriorColorEO findFpcOptLinkedExteriorColor(BCcDataId aMarketMandantId, String aBmvssCode, String aOptionalLinkedCode);

	/**
	 * @param aFpcOptLinkedExteriorColorEO fpc opt linked exterior color
	 * @return inserted EO
	 */
	BCcFpcOptLinkedExteriorColorEO insertFpcOptLinkedExteriorColor(BCcFpcOptLinkedExteriorColorEO aFpcOptLinkedExteriorColorEO);

	/**
	 * @param aMarketMandantId market mandant id
	 * @param aBmvssCode bmvss code
	 * @param aExteriorColorCode exterior color code
	 * @return vehicle exterior color code
	 */
	BCcFpcVehicleExteriorColorCodeEO findFpcVehicleExteriorColorCode(
			BCcDataId aMarketMandantId,
			String aBmvssCode,
			String aExteriorColorCode);

	/**
	 * @param aFpcVehicleExteriorColorCodeEO vehicle exterior color code
	 * @return inserted EO
	 */
	BCcFpcVehicleExteriorColorCodeEO insertFpcVehicleExteriorColorCode(BCcFpcVehicleExteriorColorCodeEO aFpcVehicleExteriorColorCodeEO);

	/**
	 * Gets external fpc car model version item list
	 *
	 * @param aFpcMarketMandantId market mandant id - used in external fpc tables
	 * @param aMarketMandantId market mandant id
	 * @param aVehicleTypeCode vehicle type code
	 * @param aExternalSystemLogIdCollection external system log id collection
	 * @param aIncludeNotExistingCarModelVersions include not existing car model versions
	 * @param aLastFpcVehicleId last fpc vehicle id
	 * @param aRecordCount record count
	 * @return fpc car model version list
	 */
	List<BCiExternalFpcCarModelVersionItemOTO> getExternalFpcCarModelVersionItemList(
			BCcDataId aFpcMarketMandantId,
			BCcDataId aMarketMandantId, String aVehicleTypeCode, Collection<BCcDataId> aExternalSystemLogIdCollection,
			Boolean aIncludeNotExistingCarModelVersions,
			BCcDataId aLastFpcVehicleId,
			Integer aRecordCount);

	/**
	 * Gets list of car model codes
	 *
	 * @param aFpcMarketMandantId market mandant id - used in external fpc tables
	 * @param aMarketMandantId market mandant id
	 * @param aVehicleTypeCode vehicle type code
	 * @param aCarLineExists car line exists
	 * @return car model codes
	 */
	List<String> getCarModelCodeList(
			BCcDataId aFpcMarketMandantId,
			BCcDataId aMarketMandantId, String aVehicleTypeCode, Boolean aCarLineExists);

	/**
	 * @param aFpcMarketMandantId fpc market mandant id
	 * @param aMarketMandantId market mandant id
	 * @param aVehicleTypeCode vehicle type code
	 * @param aTechnicalDataTypeCodeCollection technical data type code collection
	 * @param aExternalSystemLogIdCollection external system log id collection
	 * @param aIncludeNotExistingCarModelAttributes include not existing attributes
	 * @return fpc car model attribute item collection
	 */
	List<BCiExternalFpcCarModelAttributeItemOTO> getExternalFpcCarModelAttributeItemList(
			BCcDataId aFpcMarketMandantId,
			BCcDataId aMarketMandantId,
			String aVehicleTypeCode, Collection<String> aTechnicalDataTypeCodeCollection,
			Collection<BCcDataId> aExternalSystemLogIdCollection,
			Boolean aIncludeNotExistingCarModelAttributes);

	/**
	 * @param aFpcMarketMandantId market mandant id - used in external fpc tables
	 * @param aMarketMandantId market mandant id
	 * @param aVehicleTypeCode vehicle type code
	 * @param aExternalSystemLogIdCollection external system log id collection
	 * @param aIncludeNotExistingCommercialCarModels include not existing records
	 * @return fpc commercial car model item list
	 */
	List<BCiExternalFpcCommercialCarModelItemOTO> getExternalFpcCommercialCarModelItemList(
			BCcDataId aFpcMarketMandantId,
			BCcDataId aMarketMandantId,
			String aVehicleTypeCode,
			Collection<BCcDataId> aExternalSystemLogIdCollection,
			Boolean aIncludeNotExistingCommercialCarModels);

	/**
	 * @param aFpcMarketMandantId market mandant id - used in external fpc tables
	 * @param aMarketMandantId market mandant id
	 * @param aVehicleTypeCode vehicle type code
	 * @param aExternalSystemLogIdCollection external system log id collection
	 * @param aIncludeNotExistingCommercialCarModelVersions include not existing records
	 * @return commercial car model version item list
	 */
	List<BCiExternalFpcCommercialCarModelVersionItemOTO> getExternalFpcCommercialCarModelVersionItemList(
			BCcDataId aFpcMarketMandantId,
			BCcDataId aMarketMandantId, String aVehicleTypeCode, Collection<BCcDataId> aExternalSystemLogIdCollection,
			Boolean aIncludeNotExistingCommercialCarModelVersions);

	/**
	 * @param aFpcMarketMandantId market mandant id - used in external fpc tables
	 * @param aMarketMandantId market mandant id
	 * @param aVehicleTypeCode vehicle type code
	 * @param aExternalLogisticCarModelVersionExists include not existing records
	 * @return logistic car model version item list
	 */
	List<BCiExternalFpcLogisticCarModelVersionItemOTO> getExternalFpcLogisticCarModelVersionItemList(
			BCcDataId aFpcMarketMandantId,
			BCcDataId aMarketMandantId, String aVehicleTypeCode, Boolean aExternalLogisticCarModelVersionExists);

	/**
	 * @param aFpcMarketMandantId market mandant id - used in external fpc tables
	 * @param aMarketMandantId market mandant id
	 * @param aVehicleTypeCode vehicle type code
	 * @param aExternalCarModelSerieExists special serie exists
	 * @return car model serie item list
	 */
	List<BCiExternalFpcCarModelSerieItemOTO> getExternalFpcCarModelSerieItemList(
			BCcDataId aFpcMarketMandantId,
			BCcDataId aMarketMandantId, String aVehicleTypeCode, Boolean aExternalCarModelSerieExists);

	/**
	 * @param aFpcMarketMandantId market mandant id - used in external fpc tables
	 * @param aMarketMandantId market mandant id
	 * @param aVehicleTypeCode vehicle type code
	 * @param aExternalCarModelSpecialSerieExists serie exists
	 * @return car model special serie item list
	 */
	List<BCiExternalFpcCarModelSpecialSerieItemOTO> getExternalFpcCarModelSpecialSerieItemList(
			BCcDataId aFpcMarketMandantId,
			BCcDataId aMarketMandantId, String aVehicleTypeCode, Boolean aExternalCarModelSpecialSerieExists);

	/**
	 * @param aFpcMarketId market id
	 * @param aMarketMandantId market mandant id
	 * @param aExternalSystemLogIdCollection external system log id collection
	 * @param aIncludeNotExistingOptionCategories include not existing records
	 * @return car model option list
	 */
	List<BCiExternalFpcCarModelOptionCategoryItemOTO> getExternalFpcCarModelOptionCategoryItemList(
			BCcDataId aFpcMarketId,
			BCcDataId aMarketMandantId,
			Collection<BCcDataId> aExternalSystemLogIdCollection,
			Boolean aIncludeNotExistingOptionCategories);

	/**
	 * @param aFpcMarketMandantId market mandant id - used in external fpc tables
	 * @param aMarketMandantId market mandant id
	 * @param aGrids grids
	 * @param aMandatory mandatory
	 * @param aPriceExists price record exist
	 * @param aExternalSystemLogIdCollection external system log id collection
	 * @param aIncludeNotExistingOptions include not existing records
	 * @return car model option list
	 */
	List<BCiExternalFpcCarModelOptionItemOTO> getExternalFpcCarModelOptionItemList(
			BCcDataId aFpcMarketMandantId,
			BCcDataId aMarketMandantId, Boolean aGrids,
			Boolean aMandatory,
			Boolean aPriceExists,
			Collection<BCcDataId> aExternalSystemLogIdCollection,
			Boolean aIncludeNotExistingOptions);

	/**
	 * @param aFpcMarketMandantId fpc market mandant id
	 * @param aMarketMandantId market mandant id
	 * @param aExternalSystemLogIdCollection external system log id collection
	 * @param aIncludeNotExistingVersionOptions include not existing records
	 * @return car model version option item list
	 */
	List<BCiExternalFpcCarModelVersionOptionOTO> getExternalFpcCarModelVersionOptionItemList(
			BCcDataId aFpcMarketMandantId,
			BCcDataId aMarketMandantId,
			Collection<BCcDataId> aExternalSystemLogIdCollection,
			Boolean aIncludeNotExistingVersionOptions);

}
