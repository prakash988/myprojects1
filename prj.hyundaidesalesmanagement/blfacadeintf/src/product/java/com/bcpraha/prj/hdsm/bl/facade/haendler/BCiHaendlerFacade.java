package com.bcpraha.prj.hdsm.bl.facade.haendler;

import java.util.List;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;

import com.bcpraha.prj.hdsm.common.to.anfrage.BCiHaendlerWithNameShortInfoOTO;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.annotation.ValidTO;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.common.filter.exports.BCiExportDataFilterITO;
import com.bcpraha.common.common.grid.BCiGridConfigurationOTO;
import com.bcpraha.prj.hdsm.bl.common.grid.BCnHaendlerGridViewType;
import com.bcpraha.prj.hdsm.common.to.haendler.BCiHaendlerBrowseViewOTO;
import com.bcpraha.prj.hdsm.common.to.haendler.BCiHaendlerDetailBasisdatenOTO;
import com.bcpraha.prj.hdsm.common.to.haendler.BCiHaendlerDetailEmailBenachrichtigungITO;
import com.bcpraha.prj.hdsm.common.to.haendler.BCiHaendlerDetailEmailBenachrichtigungOTO;
import com.bcpraha.prj.hdsm.common.to.haendler.BCiHaendlerDetailHeaderOTO;
import com.bcpraha.prj.hdsm.common.to.haendler.BCiHaendlerShortInfoOTO;
import com.sun.istack.Nullable;

/**
 * <p>
 * Title: {@link BCiHaendlerFacade}
 * </p>
 * <p>
 * Description: Interface for haendler facade
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Richard Lipka
 * @date 3/13/2019 1:18 PM
 */
@Validated
public interface BCiHaendlerFacade {

	@Valid
	@ValidTO
	@Transactional(readOnly = true)
	List<BCiHaendlerShortInfoOTO> getHaendlerListByCriteria(String aSearchHaendler);

	/**
	 * Gets browse view for the haendlers
	 *
	 * @param aDataFilter Data filter
	 * @return browse view for the haendlers
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiHaendlerBrowseViewOTO getHaendlerBrowseView(@Valid @ValidTO BCiDataFilterITO<?> aDataFilter);

	/**
	 * @return list of haendlers Arts
	 */
	@Valid
	@NotNull
	@ValidTO
	List<BCiKeyValueOTO<Long, String>> getHaendlerArtList();

	/**
	 * Modify haendler grid configuration according to given view type.
	 *
	 * @param aViewType wave car model view type
	 * @param aGridConfiguration grid configuration to be modified
	 * @return modified grid configuration
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiGridConfigurationOTO modifyHaendlerGridConfiguration(
			@NotNull BCnHaendlerGridViewType aViewType,
			@NotNull @Valid @ValidTO BCiGridConfigurationOTO aGridConfiguration);

	/**
	 * @param aFilter data filter
	 * @return process identifier.
	 */
	@NotNull
	String getHaendlerBrowseExportAsyncProcess(@Valid @ValidTO BCiExportDataFilterITO<?> aFilter);

	/**
	 * @param aIdHaendler id haendler
	 * @return header of haendler
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiHaendlerDetailHeaderOTO getHaendlerDetailHeader(@NotNull Long aIdHaendler);

	/**
	 * @param aIdHaendler id haendler
	 * @return basisdaten of haendler
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiHaendlerDetailBasisdatenOTO getHaendlerDetailBasisdaten(@NotNull Long aIdHaendler);

	/**
	 * @param aIdHaendler id haendler
	 * @return emails benachrichtigung of haendler
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiHaendlerDetailEmailBenachrichtigungOTO getHaendlerDetailEmailBenachrichtigung(@NotNull Long aIdHaendler);

	/**
	 * Modifies haendler data
	 *
	 * @param aChangedHaendlerITO Changed haendler data
	 */
	void modifyHaendlerDetailEmailBenachrichtigung(@NotNull @Valid @ValidTO BCiHaendlerDetailEmailBenachrichtigungITO aChangedHaendlerITO);


	/**
	 *
	 * @param aHaendlerLike
	 * @param aRegionRestriction
	 * @return
	 */
	@Valid
	@ValidTO
	List<BCiHaendlerWithNameShortInfoOTO> getHaendlerWithNameShortInfoForCombo(@Nullable String aHaendlerLike, boolean aRegionRestriction);
}






