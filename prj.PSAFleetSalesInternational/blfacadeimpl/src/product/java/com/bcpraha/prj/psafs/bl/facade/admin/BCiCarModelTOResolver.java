package com.bcpraha.prj.psafs.bl.facade.admin;

import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.function.Function;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelAttributeType;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelType;
import com.bcpraha.prj.psafs.bl.common.system.BCnDataOriginType;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiCarModelDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiCarModelITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiCarModelModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiCarModelVersionListDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.report.BCiAffectedCarModelVersionCodesReportDataOTO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelSetEO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelTransactionEO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelVersionEO;
import com.bcpraha.prj.psafs.dal.eo.car.BCiCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCarLineEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMandantEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketMandantEO;

/**
 * <p>
 * Title: {@link BCiCarModelTOResolver}
 * </p>
 * <p>
 * Description: Car model TO resolver
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 7/23/2019 2:49 PM
 */
public interface BCiCarModelTOResolver {

	/**
	 * Gets car model detail
	 *
	 * @param aSessionUser session user
	 * @param aCarModelEO the car model
	 * @param aMarketFieldPermissionLevel permission level
	 * @param aMandantFieldPermissionLevel permission level
	 * @param aCarLineFieldPermissionLevel permission level
	 * @param aCarUtilizationFieldPermissionLevel permission level
	 * @param aYearFieldPermissionLevel permission level
	 * @param aCarModelNameFieldPermissionLevel permission level
	 * @param aActiveFieldPermissionLevel permission level
	 * @param aCarModelAttributeModificationPermissionLevel car model attribute modification permission level
	 * @param aCarModelCopyingPermissionLevel car model copying permission level
	 * @param aCarModelModificationPermissionLevel car model modification permission level
	 * @param aCarModelDeletionPermissionLevel car model deletion permission level
	 * @param aCarModelVersionListViewingPermissionLevel permission level
	 * @param aCarModelDefaultVersionModificationPermissionLevel permission level
	 * @param aAffectedCarModelVersionCodesReportGenerationPermissionLevel affected lcdv codes report generation permission level
	 * @param aCarModelHistoryListViewingPermissionLevel car model history viewing permission level
	 * @return car model detail
	 */
	BCiCarModelDetailOTO getCarModelDetail(
			BCiSessionUser aSessionUser,
			BCiCarModelEO aCarModelEO,
			BCnPermissionLevel aMarketFieldPermissionLevel,
			BCnPermissionLevel aMandantFieldPermissionLevel,
			BCnPermissionLevel aCarLineFieldPermissionLevel,
			BCnPermissionLevel aCarUtilizationFieldPermissionLevel,
			BCnPermissionLevel aYearFieldPermissionLevel,
			BCnPermissionLevel aCarModelNameFieldPermissionLevel,
			BCnPermissionLevel aActiveFieldPermissionLevel,
			BCnPermissionLevel aCarModelAttributeModificationPermissionLevel,
			BCnPermissionLevel aCarModelCopyingPermissionLevel,
			BCnPermissionLevel aCarModelModificationPermissionLevel,
			BCnPermissionLevel aCarModelDeletionPermissionLevel,
			BCnPermissionLevel aCarModelVersionListViewingPermissionLevel,
			BCnPermissionLevel aCarModelDefaultVersionModificationPermissionLevel,
			BCnPermissionLevel aAffectedCarModelVersionCodesReportGenerationPermissionLevel,
			BCnPermissionLevel aCarModelHistoryListViewingPermissionLevel);

	/**
	 * Gets car model detail
	 *
	 * @param aSessionUser session user
	 * @param aMarketEO the market
	 * @param aMandantEO the mandant
	 * @param aOriginType origin type
	 * @param aCarModelType car model type
	 * @param aCarModelEO car model (source for copying)
	 * @param aMarketFieldPermissionLevel permission level
	 * @param aMandantFieldPermissionLevel permission level
	 * @return car model detail
	 */
	BCiCarModelDetailOTO getCarModelDetailForNew(
			BCiSessionUser aSessionUser,
			BCcMarketEO aMarketEO,
			BCcMandantEO aMandantEO,
			BCnDataOriginType aOriginType,
			BCnCarModelType aCarModelType,
			BCcCarModelEO aCarModelEO,
			BCnPermissionLevel aMarketFieldPermissionLevel,
			BCnPermissionLevel aMandantFieldPermissionLevel);

	/**
	 * Creates new car model
	 *
	 * @param aSessionUser session user
	 * @param aMarketMandantEO market mandant
	 * @param aOriginType origin type
	 * @param aCarModelType car model type
	 * @param aCarModelITO car model ITO
	 * @return identifier of the new car model
	 */
	BCcDataId createCarModel(
			BCiSessionUser aSessionUser,
			BCcMarketMandantEO aMarketMandantEO,
			BCnDataOriginType aOriginType,
			BCnCarModelType aCarModelType,
			BCiCarModelITO aCarModelITO);

	/**
	 * Creates car model
	 *
	 * @param aSessionUser the session user
	 * @param aSourceCarModelEO source car model
	 * @param aCreateIdenticalCopy create identical copy (same code/create info etc.)
	 * @return car model
	 */
	BCcCarModelEO createCarModel(
			BCiSessionUser aSessionUser,
			BCiCarModelEO aSourceCarModelEO,
			boolean aCreateIdenticalCopy);

	/**
	 * Creates new car model
	 *
	 * @param aSessionUser session user
	 * @param aTransactionId transaction id
	 * @param aOriginType origin type
	 * @param aMarketMandantEO market mandant
	 * @param aCarModelType car model type
	 * @param aCarModelITO car model ITO
	 * @return identifier of the new car model
	 */
	BCcDataId createCarModelTransaction(
			BCiSessionUser aSessionUser,
			BCcDataId aTransactionId,
			BCnDataOriginType aOriginType,
			BCcMarketMandantEO aMarketMandantEO,
			BCnCarModelType aCarModelType,
			BCiCarModelITO aCarModelITO);

	/**
	 * Modifies car model
	 *
	 * @param aSessionUser session user
	 * @param aCarModelId car model id
	 * @param aCarModelITO car model ITO
	 * @param aChangeTimestamp change timestamp
	 * @param aCarModelType car model type
	 * @param aUpdateUsedCarModel update ued car model
	 * @param aCarLineModificationPermissionLevel modification permission level
	 * @param aCarUtilizationModificationPermissionLevel modification permission level
	 * @param aYearFieldPermissionLevel modification permission level
	 * @param aCarModelNameFieldPermissionLevel modification permission level
	 * @param aActiveFieldPermissionLevel modification permission level
	 * @param aCarModelAttributeModificationPermissionLevel car model attribute modification permission level
	 * @return operation result
	 */
	BCiCarModelModificationResultOTO modifyCarModel(
			BCiSessionUser aSessionUser,
			BCcDataId aCarModelId,
			BCiCarModelITO aCarModelITO,
			Long aChangeTimestamp,
			BCnCarModelType aCarModelType,
			boolean aUpdateUsedCarModel,
			BCnPermissionLevel aCarLineModificationPermissionLevel,
			BCnPermissionLevel aCarUtilizationModificationPermissionLevel,
			BCnPermissionLevel aYearFieldPermissionLevel,
			BCnPermissionLevel aCarModelNameFieldPermissionLevel,
			BCnPermissionLevel aActiveFieldPermissionLevel,
			BCnPermissionLevel aCarModelAttributeModificationPermissionLevel);

	/**
	 * Resolves whether car model lcdv code set is reduced
	 *
	 * @param aCarModelEO car model EO
	 * @param aCarModelITO car model ITO
	 * @return is car model definition reduced
	 */
	boolean resolveIsCarModelDefinitionReduced(BCcCarModelEO aCarModelEO, BCiCarModelITO aCarModelITO);

	/**
	 * Modifies car model
	 *
	 * @param aSessionUser session user
	 * @param aCarModelTransactionEO car model transaction
	 */
	void modifyCarModel(
			BCiSessionUser aSessionUser,
			BCcCarModelTransactionEO aCarModelTransactionEO);

	/**
	 * Modifies car model transaction
	 *
	 * @param aSessionUser session user
	 * @param aCarModelTransactionId car model transaction EO
	 * @param aCarModelITO car model ITO
	 * @param aChangeTimestamp change time stamp
	 * @param aCarModelType car model type
	 */
	void modifyCarModelTransaction(
			BCiSessionUser aSessionUser,
			BCcDataId aCarModelTransactionId,
			BCiCarModelITO aCarModelITO,
			Long aChangeTimestamp,
			BCnCarModelType aCarModelType);

	/**
	 * @param aCarModelEO car model EO
	 * @param aDefaultCarModelVersionEO default car model version
	 * @param aDefaultCarModelVersionModificationPermissionLevel permission
	 * @return car model default version assignment detail
	 */
	BCiCarModelVersionListDetailOTO getCarModelVersionListDetail(
			BCiCarModelEO aCarModelEO,
			BCcCarModelVersionEO aDefaultCarModelVersionEO,
			BCnPermissionLevel aDefaultCarModelVersionModificationPermissionLevel);

	/**
	 * Creates excluded car model version name set
	 *
	 * @param aCarModelId car model id
	 * @return excluded grid field names
	 */
	Set<String> createCarModelVersionGridExcludedFieldNameSet(BCcDataId aCarModelId);

	/**
	 * Resolves the report data for the "affected LCDV codes" report
	 *
	 * @param aCarModelId the identifier of the car model
	 * @return the report data
	 */
	BCiAffectedCarModelVersionCodesReportDataOTO resolveAffectedCarModelVersionCodesReportData(BCcDataId aCarModelId);

	/**
	 * Resolves external car line EO for a car model EO
	 *
	 * @param aCarModelEO car model EO
	 * @return external car line EO
	 */
	BCcExternalCarLineEO resolveExternalCarLine(BCiCarModelEO aCarModelEO);

	/**
	 * Resolves car model utilization code
	 *
	 * @param aCarModelEO car model EO
	 * @return car utilization code
	 */
	String resolveCarModelUtilizationCode(BCiCarModelEO aCarModelEO);

	/**
	 * Gets available car
	 *
	 * @param aMarketMandantId the market mandant
	 * @param aOriginType origin type
	 * @param aSearchPattern the search pattern
	 * @return the available car lines
	 */
	List<BCiKeyValueOTO<BCcDataId, String>> getAvailableCarLineList(
			BCcDataId aMarketMandantId,
			BCnDataOriginType aOriginType,
			String aSearchPattern);

	/**
	 * Gets available car model attribute vale list
	 *
	 * @param aMarketMandantId market mandant id
	 * @param aCarModelEO car model
	 * @param aCarModelAttributeType car model attribute type
	 * @param aOriginType origin type
	 * @param aCarLineId Identifier of the car line
	 * @param aSearchPattern the search pattern
	 * @return available car model attribute value list
	 */
	List<BCiKeyValueOTO<String, String>> getAvailableCarModelAttributeValueList(
			BCcDataId aMarketMandantId,
			BCiCarModelEO aCarModelEO,
			BCnCarModelAttributeType aCarModelAttributeType,
			BCnDataOriginType aOriginType,
			BCcDataId aCarLineId,
			String aSearchPattern);

	/**
	 * Updates car model set item collection
	 *
	 * @param aCarModelSetEO car model EO
	 * @param aCarModelIdCollection car model id collection
	 * @param aCarModelAddingPermissionLevel car model adding permission level
	 * @param aCarModelRemovingPermissionLevel car model removing permission level
	 * @param aCarModelOverlappingSupported Indicates whether the car model overlapping is supported
	 * @return collection changed
	 */
	boolean updateCarModelSetItemCollection(
			BCcCarModelSetEO aCarModelSetEO,
			Collection<BCcDataId> aCarModelIdCollection,
			BCnPermissionLevel aCarModelAddingPermissionLevel,
			Function<BCcDataId, BCnPermissionLevel> aCarModelRemovingPermissionLevel,
			boolean aCarModelOverlappingSupported);

	interface BCiCarModelContextStrategy {

		/**
		 * @param aMarketMandantId market mandant id
		 * @return supported car line market mandant ids
		 */
		List<BCcDataId> getSupportedCarLineMarketMandantIdList(BCcDataId aMarketMandantId);

		/**
		 * Resolves market mandant for car model attributes
		 *
		 * @param aMarketMandantEO market mandant EO
		 * @param aExternalCarLineEO external car line EO
		 * @return market mandant
		 */
		BCcMarketMandantEO resolveCarModelAttributeMarketMandant(BCcMarketMandantEO aMarketMandantEO, BCcExternalCarLineEO aExternalCarLineEO);

	}

}
