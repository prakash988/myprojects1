package com.bcpraha.prj.psafs.bl.facade.to.admin.kamdistrict;

import java.util.List;

import javax.validation.Valid;
import javax.validation.constraints.Size;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiVersionable;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;
import com.bcpraha.prj.psafs.bl.facade.to.common.BCiMarketContextAwareOTO;

/**
 * <p>
 * Title: {@link BCiKamDistrictDetailOTO}
 * </p>
 * <p>
 * Description: Kam district detail OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 02.12.2020 16:59
 */
@PlTO
@BlTO
public interface BCiKamDistrictDetailOTO extends BCiOutputDataObject, BCiMarketContextAwareOTO, BCiVersionable {

	/**
	 * Gets kam district id.
	 *
	 * @return the kam district id
	 */
	@Nullable(value = BCcgTOConstraintMetadata.LSY_KAM_DISTRICT_ENTITY.KAM_DISTRICT_ID_NULLABLE)
	BCcDataId getKamDistrictId();

	/**
	 * Gets kam district name.
	 *
	 * @return the kam district name
	 */
	@Nullable(value = BCcgTOConstraintMetadata.LSY_KAM_DISTRICT_ENTITY.KAM_DISTRICT_NAME_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.LSY_KAM_DISTRICT_ENTITY.KAM_DISTRICT_NAME_LENGTH)
	String getKamDistrictName();

	/**
	 * Gets responsible user.
	 *
	 * @return the responsible user
	 */
	@Nullable(value = true)
	BCiKeyValueOTO<BCcDataId, String> getResponsibleUser();

	/**
	 * Gets included zip rule list.
	 *
	 * @return the included zip rule list
	 */
	@Valid
	List<BCiKeyValueOTO<BCcDataId, String>> getIncludedZipRuleList();

	/**
	 * Gets excluded zip rule list.
	 *
	 * @return the excluded zip rule list
	 */
	@Valid
	List<BCiKeyValueOTO<BCcDataId, String>> getExcludedZipRuleList();

	/* Action permissions */

	/**
	 * Indicates whether kam district can be modified or not
	 *
	 * @return permission level for the kam district modification
	 */
	BCnPermissionLevel getKamDistrictModificationPermissionLevel();

	/**
	 * Indicates whether kam district be deleted or not
	 *
	 * @return permission level for the kam district deletion
	 */
	BCnPermissionLevel getKamDistrictDeletionPermissionLevel();

	/**
	 * Indicates whether zip rules can be obtained.
	 *
	 * @return permission level for zip rules actions
	 */
	BCnPermissionLevel getZipRulesPermissionLevel();
}
