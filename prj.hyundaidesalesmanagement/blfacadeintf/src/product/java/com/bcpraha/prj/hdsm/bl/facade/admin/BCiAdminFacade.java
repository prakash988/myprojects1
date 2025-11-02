package com.bcpraha.prj.hdsm.bl.facade.admin;

import java.util.List;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;

import org.springframework.validation.annotation.Validated;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.annotation.ValidTO;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.common.filter.exports.BCiExportDataFilterITO;
import com.bcpraha.common.common.grid.BCiGridConfigurationOTO;
import com.bcpraha.prj.hdsm.bl.common.grid.BCnBenutzerGridViewType;
import com.bcpraha.prj.hdsm.common.to.admin.BCiAdminManagementPermissionOTO;
import com.bcpraha.prj.hdsm.common.to.admin.BCiBenutzerBrowseViewOTO;
import com.bcpraha.prj.hdsm.common.to.admin.BCiBenutzerDetailOTO;
import com.bcpraha.prj.hdsm.common.to.admin.BCiChangedBenutzerITO;
import com.bcpraha.prj.hdsm.common.to.admin.BCiDistriktOTO;
import com.bcpraha.prj.hdsm.common.to.admin.BCiRegionOTO;

/**
 * <p>
 * Title: {@link BCiAdminFacade}
 * </p>
 * <p>
 * Description: Admin facade
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Richard Lipka
 * @version $Rev$
 * @date 14.01.2019 10:11
 */

@Validated
public interface BCiAdminFacade {

	/**
	 * @return admin management permission OTO
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiAdminManagementPermissionOTO getAdminViewsPermissionLevel();

	/**
	 * Modify user grid configuration according to given view type.
	 *
	 * @param aViewType wave car model view type
	 * @param aGridConfiguration grid configuration to be modified
	 * @return modified grid configuration
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiGridConfigurationOTO modifyBenutzerGridConfiguration(
			@NotNull BCnBenutzerGridViewType aViewType,
			@NotNull @Valid @ValidTO BCiGridConfigurationOTO aGridConfiguration);

	/**
	 * Gets all available user role list for user
	 *
	 * @param aIdBenutzer User id
	 * @return list of allowable user roles
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiKeyValueOTO<String, String>> getAvailableBenutzerRolleList(@NotNull Long aIdBenutzer);

	/**
	 * Gets all allowable user role list for user
	 *
	 * @param aIdBenutzer id benutzer
	 * @return list of visible user roles
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiKeyValueOTO<String, String>> getVisibleBenutzerRolleList(@NotNull Long aIdBenutzer);

	/**
	 * Gets browse view for the users
	 *
	 * @param aDataFilter Data filter
	 * @return browse view for the users
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiBenutzerBrowseViewOTO getBenutzerBrowseView(@Valid @ValidTO BCiDataFilterITO<?> aDataFilter);

	/**
	 * Gets all dealers types
	 *
	 * @return list of dealers type
	 */
	@Valid
	@NotNull
	@ValidTO
	List<BCiKeyValueOTO<Long, String>> getHaendlerArtList();


	/**
	 * Gets detail of the user
	 *
	 * @param aIdBenutzer Identifier of the user
	 * @return user detail
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiBenutzerDetailOTO getBenutzerDetail(@NotNull Long aIdBenutzer);

	/**
	 * Modifies user data
	 *
	 * @param aChangedBenutzerITO Changed user data
	 */
	void modifyBenutzer(@NotNull @Valid @ValidTO BCiChangedBenutzerITO aChangedBenutzerITO);

	/**
	 * @param aFilter data filter
	 * @return process identifier.
	 */
	@NotNull
	String getBenutzerBrowseExportAsyncProcess(@Valid @ValidTO BCiExportDataFilterITO<?> aFilter);

	/**
	 * Gets all regions list
	 *
	 * @param aIdBenutzer id benutzer
	 * @return all regions list
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiRegionOTO> getAvailableRegionList(@NotNull Long aIdBenutzer);

	/**
	 * Gets all districts list
	 *
	 * @param aIdBenutzer id benutzer
	 * @return all districts list
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiDistriktOTO> getAvailableDistrictList(@NotNull Long aIdBenutzer);

}
