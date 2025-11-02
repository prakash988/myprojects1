package com.bcpraha.prj.psafs.bl.facade.to.admin;

import java.util.Date;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelAttributeState;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelDefinitionType;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelType;
import com.bcpraha.prj.psafs.bl.common.system.BCnDataOriginType;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiVersionable;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;
import com.bcpraha.prj.psafs.bl.facade.to.common.BCiDataOriginTypeAwareOTO;
import com.bcpraha.prj.psafs.bl.facade.to.common.BCiMarketMandantContextAwareOTO;

/**
 * <p>
 * Title: {@link BCiCarModelDetailOTO}
 * </p>
 * <p>
 * Description: Car model detail OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2018 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 31.05.2018 12:49
 */
@PlTO
public interface BCiCarModelDetailOTO
		extends BCiOutputDataObject, BCiMarketMandantContextAwareOTO, BCiDataOriginTypeAwareOTO, BCiVersionable {

	/**
	 * @return car model id
	 */
	BCcDataId getCarModelId();

	/**
	 * @return origin type
	 */
	@NotNull
	BCnDataOriginType getOriginType();

	/**
	 * @return car model definition type
	 */
	BCnCarModelDefinitionType getCarModelDefinitionType();

	/**
	 * @return car line
	 */
	@NotNull
	BCiKeyValueOTO<BCcDataId, String> getCarLine();

	/**
	 * @return car line
	 */
	@NotNull
	BCiKeyValueOTO<String, String> getCarUtilization();

	/**
	 * @return year
	 */
	@Nullable(value = false /*BCcgTOConstraintMetadata.LCA_CAR_MODEL_ENTITY.YEAR_NULLABLE*/)
	Integer getYear();
	/* HPTASK simon.kohout 02.08.2018 14:02  */

	/**
	 * @return the carModelSetCode
	 */
	@Nullable(value = BCcgTOConstraintMetadata.LCA_CAR_MODEL_ENTITY.CAR_MODEL_CODE_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.LCA_CAR_MODEL_ENTITY.CAR_MODEL_CODE_LENGTH)
	String getCarModelCode();

	/**
	 * @return the carModelSetName
	 */
	@Nullable(value = BCcgTOConstraintMetadata.LCA_CAR_MODEL_ENTITY.CAR_MODEL_NAME_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.LCA_CAR_MODEL_ENTITY.CAR_MODEL_NAME_LENGTH)
	String getCarModelName();

	/**
	 * @return the activity flag
	 */
	boolean isActive();

	/**
	 * @return is used flag
	 */
	boolean isUsed();

	/**
	 * @return is significant
	 */
	@Nullable(value = BCcgTOConstraintMetadata.LCA_CAR_MODEL_ENTITY.IS_SIGNIFICANT_NULLABLE)
	Boolean getSignificant();

	/**
	 * @return car model type
	 */
	BCnCarModelType getCarModelType();

	/**
	 * @return state
	 */
	@Nullable(value = BCcgTOConstraintMetadata.LCA_CAR_MODEL_ENTITY.STATE_NULLABLE)
	BCnCarModelAttributeState getState();

	/**
	 * @return description
	 */
	@Nullable(value = BCcgTOConstraintMetadata.LCA_CAR_MODEL_ENTITY.CAR_MODEL_DESCRIPTION_NULLABLE)
	String getDescription();

	/**
	 * @return ddefault lcdv code
	 */
	String getDefaultCarModelVersionCode();

	/**
	 * @return the created by user name
	 */
	@Nullable(value = BCcgTOConstraintMetadata.LCA_CAR_MODEL_ENTITY.CREATED_BY_NULLABLE)
	String getCreatedByUserName();

	/**
	 * @return created at
	 */
	@Nullable(value = BCcgTOConstraintMetadata.LCA_CAR_MODEL_ENTITY.CREATED_AT_NULLABLE)
	Date getCreatedAt();

	/**
	 * @return the changed by user name
	 */
	@Nullable(value = BCcgTOConstraintMetadata.LCA_CAR_MODEL_ENTITY.CHANGED_BY_NULLABLE)
	String getChangedByUserName();

	/**
	 * @return changed at
	 */
	@Nullable(value = BCcgTOConstraintMetadata.LCA_CAR_MODEL_ENTITY.CHANGED_AT_NULLABLE)
	Date getChangedAt();

	/**
	 * @return car body
	 */
	@Valid
	BCiCarModelAttributeOTO getCarBody();

	/**
	 * @return car design
	 */
	@Valid
	BCiCarModelAttributeOTO getCarDesign();

	/**
	 * @return car engine
	 */
	@Valid
	BCiCarModelAttributeOTO getCarEngine();

	/**
	 * @return car gear box
	 */
	@Valid
	BCiCarModelAttributeOTO getCarGearBox();

	/**
	 * @return car country
	 */
	@Valid
	BCiCarModelAttributeOTO getCarCountry();

	/**
	 * @return car customer segment
	 */
	@Valid
	BCiCarModelAttributeOTO getCarCustomerSegment();

	/**
	 * @return car model year
	 */
	BCiCarModelYearAttributeOTO getCarModelYear();

	/**
	 * @return car fuel
	 */
	@Valid
	BCiCarModelAttributeOTO getCarFuel();

	/**
	 * @return commercial car model
	 */
	@Valid
	BCiCarModelAttributeOTO getCommercialCarModel();

	/**
	 * @return commercial car model version
	 */
	@Valid
	BCiCarModelAttributeOTO getCommercialCarModelVersion();

	/**
	 * @return logistic car model version
	 */
	@Valid
	BCiCarModelAttributeOTO getLogisticCarModelVersion();

	/**
	 * @return car serie
	 */
	@Valid
	BCiCarModelAttributeOTO getCarSerie();

	/**
	 * @return car special serie
	 */
	@Valid
	BCiCarModelAttributeOTO getCarSpecialSerie();

	/* Field securities */

	/**
	 * @return car line permission level
	 */
	BCnPermissionLevel getCarLineFieldPermissionLevel();

	/**
	 * @return car utilization permission level
	 */
	BCnPermissionLevel getCarUtilizationFieldPermissionLevel();

	/**
	 * @return the year field permission level
	 */
	BCnPermissionLevel getYearFieldPermissionLevel();

	/**
	 * @return the car model name field permission level
	 */
	BCnPermissionLevel getCarModelNameFieldPermissionLevel();

	/**
	 * @return the active field permission level
	 */
	BCnPermissionLevel getActiveFieldPermissionLevel();

	/**
	 * @return is significant field viewing permission level
	 */
	BCnPermissionLevel getSignificantFieldPermissionLevel();

	/**
	 * @return state viewing permission level
	 */
	BCnPermissionLevel getStateFieldPermissionLevel();


	/* Action securities */

	/**
	 * Indicates whether a new "car model" can be created as copy or not
	 *
	 * @return permission level for the "car model" copying
	 */
	BCnPermissionLevel getCarModelCopyingPermissionLevel();

	/**
	 * Indicates whether "car model" can be modified or not
	 *
	 * @return permission level for the "car model" modified
	 */
	BCnPermissionLevel getCarModelModificationPermissionLevel();

	/**
	 * Indicates whether "car model" can be deleted or not
	 *
	 * @return permission level for the "car model" deletion
	 */
	BCnPermissionLevel getCarModelDeletionPermissionLevel();

	/**
	 * @return permission level for accessing car model version list detail
	 */
	BCnPermissionLevel getCarModelVersionListViewingPermissionLevel();

	/**
	 * @return car model default version modification permission level
	 */
	BCnPermissionLevel getDefaultCarModelVersionModificationPermissionLevel();

	/**
	 * Indicates whether "affected lcdv codes report" can be generated
	 *
	 * @return permission level for the "affected lcdv codes report" can be generated
	 */
	BCnPermissionLevel getAffectedCarModelVersionCodesReportGenerationPermissionLevel();

	/**
	 * Indicates whether "car model history" can be seen
	 *
	 * @return permission level for the "car model history" viewing
	 */
	BCnPermissionLevel getCarModelHistoryListViewingPermissionLevel();
}
