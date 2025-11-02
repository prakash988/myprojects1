package com.bcpraha.prj.hdsm.bl.facade.vbmonitor;

import java.util.List;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;

import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.ValidTO;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.common.filter.exports.BCiExportDataFilterITO;
import com.bcpraha.common.common.grid.BCiGridConfigurationOTO;
import com.bcpraha.prj.hdsm.bl.common.grid.BCnVbMonitorGridViewType;
import com.bcpraha.prj.hdsm.common.to.vbmonitor.BCiVbMonitorBasicInfoOTO;
import com.bcpraha.prj.hdsm.common.to.vbmonitor.BCiVbMonitorBrowseOTO;
import com.bcpraha.prj.hdsm.common.to.vbmonitor.BCiVbMonitorJvzEinstufungHistorieOTO;
import com.bcpraha.prj.hdsm.common.to.vbmonitor.BCiVbMonitorModifyJvzITO;
import com.bcpraha.prj.hdsm.common.to.vbmonitor.BCiVbMonitorRequestITO;

/**
 * <p>
 * Title: {@link BCiVbMonitorFacade}
 * </p>
 * <p>
 * Description: VB-Monitor facade interface
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Richard Lipka
 * @date 7/15/2019 2:51 PM
 */
@Validated
public interface BCiVbMonitorFacade {

	/**
	 * Get browse view for VB-Monitor
	 *
	 * @param aDataFilter Data filter
	 * @return browse view for Haendlers
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiVbMonitorBrowseOTO getVbMonitorBrowseDataOTO(@Valid @ValidTO BCiDataFilterITO<?> aDataFilter);

	/**
	 * Modify VB-Monitor grid configuration according to given view type.
	 *
	 * @param aViewType wave car model view type
	 * @param aGridConfiguration grid configuration to be modified
	 * @return modified grid configuration
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiGridConfigurationOTO modifyVbMonitorGridConfiguration(
			@NotNull BCnVbMonitorGridViewType aViewType, @NotNull @Valid @ValidTO BCiGridConfigurationOTO aGridConfiguration);

	/**
	 * Get VB-Monitor Browse export
	 *
	 * @param aFilter filter
	 * @return process identifier
	 */
	@NotNull
	String getVbMonitorBrowseExportAsyncProcess(@Valid @ValidTO BCiExportDataFilterITO<?> aFilter);

	/**
	 * Gets all Haendler types
	 *
	 * @return list of Haendler type
	 */
	@Valid
	@NotNull
	@ValidTO
	List<BCiKeyValueOTO<Long, String>> getHaendlerArtList();

	/**
	 * Get VB Monitor Data
	 *
	 * @param aVbMonitorRequestITO request ITO
	 * @return BCiVbMonitorOTO
	 */
	@Valid
	@NotNull
	@ValidTO
	BCiOutputDataObject getVbMonitorData(@Valid @ValidTO BCiVbMonitorRequestITO aVbMonitorRequestITO);

	/**
	 * Get VB monitor basic data
	 *
	 * @param aRequest request ITO
	 * @return BCiVbMonitorBasicInfoOTO
	 */
	@Valid
	@NotNull
	@ValidTO
	BCiVbMonitorBasicInfoOTO getVbMonitorBasicInfo(@Valid @ValidTO BCiVbMonitorRequestITO aRequest);

	/**
	 * Modify VB monitor JVZ einstufung
	 *
	 * @param aVbMonitorModifyJvzITO {@link BCiVbMonitorModifyJvzITO}
	 */
	void modifyVbMonitorJvzEinstufung(@Valid @ValidTO BCiVbMonitorModifyJvzITO aVbMonitorModifyJvzITO);

	/**
	 * Gets supported jahre
	 *
	 * @return list of supported Jahre
	 */
	@Valid
	@ValidTO
	@Transactional(readOnly = true)
	List<Integer> getSupportedJahre();

	/**
	 * List of VB monitor Jvz Einstufung Historie OTO objects
	 *
	 * @param aIdHaendler id haendler
	 * @param aJahr jahr
	 * @return List of {@link BCiVbMonitorJvzEinstufungHistorieOTO}
	 */
	@Valid
	@ValidTO
	List<BCiVbMonitorJvzEinstufungHistorieOTO> getVbMonitorJvzEinstufungHistorie(
			@NotNull Long aIdHaendler,@NotNull Integer aJahr);
}
