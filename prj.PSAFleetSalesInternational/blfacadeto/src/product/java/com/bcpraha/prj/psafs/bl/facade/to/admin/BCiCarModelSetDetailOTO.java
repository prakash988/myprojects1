package com.bcpraha.prj.psafs.bl.facade.to.admin;

import java.util.Date;
import java.util.List;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelType;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiVersionable;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;
import com.bcpraha.prj.psafs.bl.facade.to.common.BCiDataOriginTypeAwareOTO;
import com.bcpraha.prj.psafs.bl.facade.to.common.BCiMarketMandantContextAwareOTO;

/**
 * <p>
 * Title: {@link BCiCarModelSetDetailOTO}
 * </p>
 * <p>
 * Description: Car model set detail OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2018 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 31.05.2018 12:12
 */
@PlTO
@BlTO
public interface BCiCarModelSetDetailOTO
		extends BCiOutputDataObject, BCiMarketMandantContextAwareOTO, BCiDataOriginTypeAwareOTO, BCiVersionable {

	/**
	 * @return car model set id
	 */
	@Nullable(value = BCcgTOConstraintMetadata.LCA_CAR_MODEL_SET_ENTITY.CAR_MODEL_SET_ID_NULLABLE)
	BCcDataId getCarModelSetId();

	/**
	 * @return year
	 */
	@Nullable(value = BCcgTOConstraintMetadata.LCA_CAR_MODEL_SET_ENTITY.YEAR_NULLABLE)
	Integer getYear();

	/**
	 * @return the carModelSetCode
	 */
	@Nullable(value = BCcgTOConstraintMetadata.LCA_CAR_MODEL_SET_ENTITY.CAR_MODEL_SET_CODE_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.LCA_CAR_MODEL_SET_ENTITY.CAR_MODEL_SET_CODE_LENGTH)
	String getCarModelSetCode();

	/**
	 * @return the carModelSetName
	 */
	@Nullable(value = BCcgTOConstraintMetadata.LCA_CAR_MODEL_SET_ENTITY.CAR_MODEL_SET_NAME_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.LCA_CAR_MODEL_SET_ENTITY.CAR_MODEL_SET_NAME_LENGTH)
	String getCarModelSetName();

	/**
	 * @return the carModelSetType
	 */
	@Nullable(value = BCcgTOConstraintMetadata.LCA_CAR_MODEL_SET_ENTITY.CAR_MODEL_SET_TYPE_NULLABLE)
	BCnCarModelType getCarModelSetType();

	/**
	 * @return the activity flag
	 */
	boolean isActive();

	/**
	 * @return is used flag
	 */
	boolean isUsed();

	/**
	 * @return is available for dealers flag
	 */
	boolean isAvailableForDealers();

	/**
	 * @return description
	 */
	@Nullable(value = BCcgTOConstraintMetadata.LCA_CAR_MODEL_SET_ENTITY.CAR_MODEL_SET_DESCRIPTION_NULLABLE)
	String getDescription();

	/**
	 * @return the created by user name
	 */
	@Nullable(value = BCcgTOConstraintMetadata.LCA_CAR_MODEL_SET_ENTITY.CREATED_BY_NULLABLE)
	String getCreatedByUserName();

	/**
	 * @return created at
	 */
	@Nullable(value = BCcgTOConstraintMetadata.LCA_CAR_MODEL_SET_ENTITY.CREATED_AT_NULLABLE)
	Date getCreatedAt();

	/**
	 * @return the changed by user name
	 */
	@Nullable(value = BCcgTOConstraintMetadata.LCA_CAR_MODEL_SET_ENTITY.CHANGED_BY_NULLABLE)
	String getChangedByUserName();

	/**
	 * @return changed at
	 */
	@Nullable(value = BCcgTOConstraintMetadata.LCA_CAR_MODEL_SET_ENTITY.CHANGED_AT_NULLABLE)
	Date getChangedAt();

	/**
	 * @return car model list
	 */
	@Valid
	@NotNull
	List<BCiCarModelSetMemberItemOTO> getCarModelList();

	/* Field securities */

	/**
	 * @return the car model set name field permission level
	 */
	BCnPermissionLevel getCarModelSetNameFieldPermissionLevel();

	/**
	 * @return the description field permission level
	 */
	BCnPermissionLevel getDescriptionFieldPermissionLevel();

	/**
	 * @return the year field permission level
	 */
	BCnPermissionLevel getYearFieldPermissionLevel();

	/**
	 * @return the active field permission level
	 */
	BCnPermissionLevel getActiveFieldPermissionLevel();

	/**
	 * @return permission level for car model adding
	 */
	BCnPermissionLevel getCarModelAddingPermissionLevel();

	/* Car model attribute condition securities */

	/**
	 * @return carBodyPermissionLevel
	 */
	BCnPermissionLevel getCarBodyPermissionLevel();

	/**
	 * @return carDesignPermissionLevel
	 */
	BCnPermissionLevel getCarDesignPermissionLevel();

	/**
	 * @return carEnginePermissionLevel
	 */
	BCnPermissionLevel getCarEnginePermissionLevel();

	/**
	 * @return carGearBoxPermissionLevel
	 */
	BCnPermissionLevel getCarGearBoxPermissionLevel();

	/**
	 * @return countryPermissionLevel
	 */
	BCnPermissionLevel getCountryPermissionLevel();

	/**
	 * @return customerSegmentPermissionLevel
	 */
	BCnPermissionLevel getCustomerSegmentPermissionLevel();

	/**
	 * @return carModelYearPermissionLevel
	 */
	BCnPermissionLevel getCarModelYearPermissionLevel();

	/**
	 * @return carFuelTypePermissionLevel
	 */
	BCnPermissionLevel getCarFuelTypePermissionLevel();

	/**
	 * @return carUtilizationPermissionLevel
	 */
	BCnPermissionLevel getCarUtilizationPermissionLevel();

	/**
	 * @return carCommercialCarModelPermissionLevel
	 */
	BCnPermissionLevel getCommercialCarModelPermissionLevel();

	/**
	 * @return carCommercialCarModelVersionPermissionLevel
	 */
	BCnPermissionLevel getCommercialCarModelVersionPermissionLevel();

	/**
	 * @return carLogisticCarModelVersionPermissionLevel
	 */
	BCnPermissionLevel getLogisticCarModelVersionPermissionLevel();

	/**
	 * @return carSeriePermissionLevel
	 */
	BCnPermissionLevel getCarSeriePermissionLevel();

	/**
	 * @return carSpecialSeriePermissionLevel
	 */
	BCnPermissionLevel getCarSpecialSeriePermissionLevel();

	/* Action securities */

	/**
	 * Indicates whether a new "car model set" can be created as copy or not
	 *
	 * @return permission level for the "car model set" copying
	 */
	BCnPermissionLevel getCarModelSetCopyingPermissionLevel();

	/**
	 * Indicates whether "car model set" can be modified or not
	 *
	 * @return permission level for the "car model set" modified
	 */
	BCnPermissionLevel getCarModelSetModificationPermissionLevel();

	/**
	 * Indicates whether "car model set" can be deleted or not
	 *
	 * @return permission level for the "car model set" deletion
	 */
	BCnPermissionLevel getCarModelSetDeletionPermissionLevel();

	/**
	 * Indicates whether "car model set" can be published or not
	 *
	 * @return permission level for the "car model set" publish
	 */
	BCnPermissionLevel getCarModelSetPublishingPermissionLevel();

}
